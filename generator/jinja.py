###
# Based Om Nom's jinja parser
# rilSharma/Battlecode2025/blob/main/jinja.py
###

import argparse
from jinja2 import Environment, FileSystemLoader, nodes
from jinja2.ext import Extension

from collections import OrderedDict

import math

import os
from direction import Direction
from location import Location

# Define the DebugExtension class
class DebugExtension(Extension):
    # Register the custom tag
    tags = {"debug"}

    def parse(self, parser):
        # Get the line number where the `debug` tag is used
        lineno = next(parser.stream).lineno

        # Parse the arguments (this will handle multiple expressions)
        args = [nodes.Const(lineno)]

        # Check if more expressions follow
        while parser.stream.current.type != 'block_end':
            args.append(parser.parse_expression())

        # Return a CallBlock node for the `debug` function
        return nodes.CallBlock(
            self.call_method("_debug", args), [], [], [], lineno=lineno
        )

    def _debug(self, lineno, *args, caller):
        flattened_args = []
        for arg in args:
            # Weird quirk, sometimes args is a tuple of tuples, sometimes it's a tuple.
            if isinstance(arg, tuple): flattened_args.extend(arg)
            else: flattened_args.append(arg)
        message = ' + ", " + '.join(f'"{str(arg)} = " + {str(arg)}' for arg in flattened_args)
        return f'System.out.println("[{lineno}] " + {message});'

# Comms Schema, for 64 shorts we have 64*16=1024 bits to fill.
SCHEMA = {
    'wall': {
        'slots': 8, # Upload at most 8 walls each turn
        'bits': {
            'loc': 12, # 6-bits x, 6-bits y
        }
    },
    'ratking': {
        'slots': 5,
        'bits': {
            'loc': 12,
            'heartbeat': 2,
            'rush': 12,
            'lowhp': 1
        }
    },
    'upgrade': {
        'slots': 1,
        'bits': {
            'loc': 12
        }
    },
    'enemyking': {
        'slots': 2,
        'bits': {
            'loc': 12,
        }
    },
    'symmetry': {
        'slots': 1,
        'bits': {
            'sym': 3, # ver, hor, rot
        }
    },
}

SQUEAK_SCHEMA = {
    'baitcat': {
        'bits': 0
    },
    'enemyking': {
        'bits': 12
    },
    'buildking': {
        'bits': 0
    },
    'cheesemine': {
        'bits': 13
    },
    'nearenemy': {
        'bits': 29
    }
}

def build_squeak_comms_model(schema):
    model = []

    packet_index = 0 # Tracks which packet we are on

    # Count how many packets we have
    numpackets = 0
    for datatype, spec in schema.items():
        numpackets = numpackets + 1

    allocated_prefix_bits = math.ceil(math.log2(numpackets))
    prefix_mask = (1 << allocated_prefix_bits) - 1
    for datatype, spec in schema.items():
        datatype_bits = spec["bits"]

        assert(allocated_prefix_bits + datatype_bits <= 32)
        
        read_expr = []

        model.append({
            "datatype": datatype,
            "datatype_bits": datatype_bits,
            "packet_index": packet_index,
            "prefix_bits": allocated_prefix_bits,
            "prefix_mask": prefix_mask,
            "read_expr": read_expr,
        })
        packet_index = packet_index + 1

    return model

def build_comms_model(SCHEMA):
    model = []
    bits_so_far = 0  # global bit offset

    buffersize = 10

    buffer_mask = (1 << buffersize) - 1

    for datatype, spec in SCHEMA.items():
        slots = spec["slots"]
        fields = spec["bits"]

        datatype_bits = sum(fields.values())
        prefix_bits = 0
        for field, field_bits in fields.items():
            read_exprs = []
            write_exprs = []
            for slot in range(slots):
                # LSB packing
                start_bit = bits_so_far + slot * datatype_bits + prefix_bits

                start_int = start_bit // buffersize
                rem = start_bit % buffersize # Starting bit inside start_int
                end_int = (start_bit + field_bits - 1) // buffersize
                mask = (1 << field_bits) - 1
                write_assert = f"(0<= value) && (value <= {mask})"
                if start_int == end_int:
                    # Field entirely inside k-bit buffer
                    w_mask = (mask << rem)
                    if rem == 0:
                        read_expr = f"(buf{start_int} & {mask})"
                        write_expr = (
                            f"buf{start_int} = (buf{start_int} & {(~w_mask) & (buffer_mask)}) | value;"
                            f"dirty{start_int} = 1;"
                        )
                    else:
                        read_expr = f"(buf{start_int} >>> {rem}) & {mask}"
                        write_expr = (
                            f"buf{start_int} = (buf{start_int} & {(~w_mask) & (buffer_mask)}) | (value << {rem});"
                            f"dirty{start_int} = 1;"
                        )
                    
                elif end_int - start_int == 1: # Two buffers
                    
                    # Field spans two buffers
                    high_bits = buffersize - rem               # bits in first buffer
                    low_bits = field_bits - high_bits  # bits in second buffer

                    read_expr = (
                        f"((buf{start_int} >>> {rem}))"
                        f" | ((buf{end_int} & {(1 << low_bits) - 1}) << {high_bits})"
                    )

                    first_mask = (1 << rem)-1               # Mask in first buffer
                    left_mask = (~((1 << low_bits)-1)) & (buffer_mask) # Mask in second buffer
                    write_expr = (
                        f"buf{start_int} = (buf{start_int} & {first_mask}) | ((value << {rem}) & {buffer_mask});"
                        f"buf{end_int} = (buf{end_int} & {left_mask}) | ((value >> {high_bits}) & {buffer_mask});"
                        f"dirty{start_int} = 1;"
                        f"dirty{end_int} = 1;"
                    )
                else:
                    raise NotImplementedError("No support for more than two buffers!") # Probably won't need this anyway
                
                read_exprs.append(read_expr)
                write_exprs.append(write_expr)
            model.append({
                "datatype": datatype,
                "field": field,
                "slots": slots,
                "bits": field_bits,
                "write_assert": write_assert,
                "read_expr": read_exprs,
                "write_expr": write_exprs,
            })

            prefix_bits += field_bits

        bits_so_far += datatype_bits * slots
    return model, math.ceil(bits_so_far/buffersize)



# Describes a path that covers a given distance squared in a spiral, the paths are reversed
# https://github.com/IvanGeffner/BC25/blob/master/visionmanager/Main.java#L338

dirPath = [None] * 36
dirPath[0] = []
dirPath[1] = ["NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dirPath[2] = ["NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[3] = ["NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[4] = ["NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dirPath[5] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[6] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[7] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[8] = ["NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[9] = ["NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dirPath[10] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[11] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[12] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[13] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[14] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[15] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[16] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dirPath[17] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[18] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[19] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[20] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[21] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[22] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[23] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[24] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[25] = ["NORTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "WEST", "WEST", "NORTH", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTH", "EAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dirPath[26] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[27] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[28] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[29] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[30] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[31] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[32] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[33] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[34] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dirPath[35] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]

KING_QUADRANT_SIZE = 6
KING_VISION_RANGE_SQ = 25
BABY_QUADRANT_SIZE = 5
BABY_VISION_RANGE_SQ = 20
CAT_VISION_RANGE_SQ = 17
CAT_QUADRANT_SIZE  = 5






def getLocation(i, j, quadSize, visited, loc_index):
    """
    Returns a dict representing a Location at coordinates (i,j).
    """

    if i not in visited:
        visited[i] = {}

    if j not in visited[i]:
        idx = loc_index["index"]
        visited[i][j] = {
            "id": idx,
            "loc": (i + quadSize, j + quadSize),
            "x": (i + quadSize-1),
            "y": (j + quadSize-1),
            "loc_var": f"loc{idx}",
            "value_var": f"value{idx}",
            "dir_var": f"dir{idx}",
            "pass_var": f"pass{idx}",
            "map_var": f"map{idx}",
            "dist_origin": i * i + j * j,
            "bfsNext": False
        }
        loc_index["index"] += 1

    return visited[i][j]

deltaDirection = [
    ("NORTH",  0,  1),
    ("NORTHEAST", 1,  1),
    ("EAST",  1,  0),
    ("SOUTHEAST", 1, -1),
    ("SOUTH",  0, -1),
    ("SOUTHWEST", -1, -1),
    ("WEST", -1,  0),
    ("NORTHWEST", -1,  1),
]

directions = ['NORTH','NORTHEAST','EAST','SOUTHEAST','SOUTH','SOUTHWEST','WEST','NORTHWEST']
shortDirections = [ 'N','NE','E','SE','S','SW','W','NW' ]


# opposite_direction("NORTH") = SOUTH
def oppositeDirection(name):
    idx = directions.index(name)
    return directions[(idx + 4) % 8]

def getSortedDirs(loc):
    """
    Returns directions sorted by distance of loc + dir to origin (0,0).
    """
    x, y = loc["x"], loc["y"]

    return sorted(
        deltaDirection,
        key=lambda d: -(x + d[1])**2 + (y + d[2])**2
    )

babyVisited = {}
babyLocIndex = {"index": 0} ## Send reference
def getBabyLocation(i, j):
    return getLocation(i,j, BABY_QUADRANT_SIZE, babyVisited, babyLocIndex)

papaVisited = {}
papaLocIndex = {"index": 0}
def getPapaLocation(i, j):
    return getLocation(i,j, KING_QUADRANT_SIZE, papaVisited, papaLocIndex)

kittyVisited = {}
kittyLocIndex = {"index": 0}
def getKittyLocation(i, j):
    return getLocation(i,j, KING_QUADRANT_SIZE, kittyVisited, kittyLocIndex)


directionAngles = {
    "E": 0,
    "NE": math.pi / 4,
    "N": math.pi / 2,
    "NW": 3 * math.pi / 4,
    "W": math.pi,
    "SW": -3 * math.pi / 4,
    "S": -math.pi / 2,
    "SE": -math.pi / 4,
}

def angleDiff(a, b):
    """Smallest difference between angles a and b"""
    d = a - b
    while d > math.pi:
        d -= 2 * math.pi
    while d < -math.pi:
        d += 2 * math.pi
    return d



# Now that I think of it, this could just the opposite direction and 360 - angle for the cone
def generateAntiCone(getLocationFunc, quadrantSize, visionRangeSq, direction, coneAngleDeg):
    """
    Generates a 2D dict of locations behind the cone within the given vision range and cone_angle.
    """
    result = {}

    dirAngle = directionAngles[direction]
    halfConeRad = math.radians(coneAngleDeg / 2)

    width = quadrantSize*2 - 1
    bitmaps = [0] * width

    for row, y in enumerate(range(quadrantSize-1, -quadrantSize, -1)):
        mask = 0
        for col, x in enumerate(range(-quadrantSize+1, quadrantSize)):
            loc = getLocationFunc(x, y)
            if loc["dist_origin"] > visionRangeSq: 
                continue

            if coneAngleDeg < 360:
                point_angle = math.atan2(y, x)
                if abs(angleDiff(point_angle, dirAngle)) <= halfConeRad:
                    continue
            result[(x, y)] = loc
            mask |= (1 << (col))

    sorted_result = OrderedDict(
        sorted(result.items(), key=lambda item: item[1]["dist_origin"])
    )

    return sorted_result


def generateVisibleCone(getLocationFunc, quadrantSize, visionRangeSq, direction, coneAngleDeg):
    """
    Generates a 2D dict of visible locations within the given vision range and cone_angle.
    """
    result = {}

    dirAngle = directionAngles[direction]
    halfConeRad = math.radians(coneAngleDeg / 2)

    width = quadrantSize*2 - 1
    bitmaps = [0] * width

    for row, y in enumerate(range(quadrantSize-1, -quadrantSize, -1)):
        mask = 0
        for col, x in enumerate(range(-quadrantSize+1, quadrantSize)):
            loc = getLocationFunc(x, y)
            if loc["dist_origin"] > visionRangeSq: 
                continue

            if coneAngleDeg < 360:
                point_angle = math.atan2(y, x)
                if abs(angleDiff(point_angle, dirAngle)) > halfConeRad and not (x == 0 and y == 0):
                    continue
            result[(x, y)] = loc
            mask |= (1 << (quadrantSize*2-2-col))
        bitmaps[row] = mask

    sorted_result = OrderedDict(
        sorted(result.items(), key=lambda item: item[1]["dist_origin"])
    )

    return sorted_result, bitmaps


def generateVisible(getLocationFunc, quadrantSize, visionRangeSq):
    return generateVisibleCone(getLocationFunc, quadrantSize, visionRangeSq, "N", 360)



def bitLeftShift(value1, value2):
    return value1 << value2

def bitRightShift(value1, value2):
    return value1 >> value2

def intDiv(value1, value2):
    return value1 // value2

def writeFile(template, output, rName = ""):
    template_name = os.path.basename(output)
    template_name = rName + template_name # Add prefix name

    output_dir = os.path.dirname(output)
    output_path = os.path.join(output_dir, template_name)

    if(rName == "Baby"):
        bb = True
    else:
        bb = False
    
    rendered_content = template.render(
        robotName=rName,
        baby=bb,
    )

    # Remove file
    if os.path.exists(output_path):
        os.chmod(output_path, 0o200)
        os.remove(output_path)

    # Write
    with open(output_path, 'w') as output_file:
        output_file.write(rendered_content)

    # Set to read-only
    os.chmod(output_path, 0o444)

def main():
    parser = argparse.ArgumentParser(description="Generate a .java file from a .java.j2 template.")
    parser.add_argument("--input", required=True, help="Path to the input .java.j2 template file.")
    parser.add_argument("--output", required=True, help="Path to the output .java file.")
    parser.add_argument("--prod", required=True, help="Mode of generation (e.g., 'True' for production, 'False' for debug).")
    parser.add_argument("--seed", type=int, default=1, required=False, help="Seed of the robot (default: 1)")
    args = parser.parse_args()

    print(args.input)
    print(args.output)

    env = Environment(loader=FileSystemLoader(searchpath='./'))
    env.add_extension(DebugExtension)

    # Generate comms model
    commsModel, numBufs = build_comms_model(SCHEMA)

    squeakComms = build_squeak_comms_model(SQUEAK_SCHEMA)
    
    # Add global utility functions.
    env.globals['len'] = len
    env.globals['reversed'] = reversed
    env.globals['infty'] = 1000000
    env.globals['bitLeftShift'] = bitLeftShift
    env.globals['bitRightShift'] = bitRightShift
    env.globals['intDiv'] = intDiv
    env.globals['commsModel'] = commsModel
    env.globals['NUM_BUFFERS'] = numBufs
    env.globals['squeakComms'] = squeakComms
    env.globals['MAX_RAT_KING'] = 5
    env.globals['getSortedDirs'] = getSortedDirs
    env.globals['oppositeDirection'] = oppositeDirection
    env.globals['deltaDirection'] = deltaDirection
    env.globals['directions'] = [
        'Direction.NORTH',
        'Direction.NORTHEAST',
        'Direction.EAST',
        'Direction.SOUTHEAST',
        'Direction.SOUTH',
        'Direction.SOUTHWEST',
        'Direction.WEST',
        'Direction.NORTHWEST',
        'Direction.CENTER'
    ]

    env.globals['moveDirections'] = [
        'Direction.NORTH',
        'Direction.NORTHEAST',
        'Direction.EAST',
        'Direction.SOUTHEAST',
        'Direction.SOUTH',
        'Direction.SOUTHWEST',
        'Direction.WEST',
        'Direction.NORTHWEST'
    ]

    env.globals['shortDirections'] = shortDirections
    env.globals['microDirections'] = [ 'N','NE','E','SE','S','SW','W','NW', 'C' ]

    catCones = [None] * 8
    catBitmapCone = [None] * 8
    for i, direction in enumerate(shortDirections):
        catCones[i], catBitmapCone[i] = generateVisibleCone(getKittyLocation,
            CAT_QUADRANT_SIZE,
            CAT_VISION_RANGE_SQ,
            direction,
            180
        )

    env.globals['CAT_RADIUS'] = CAT_QUADRANT_SIZE-1
    env.globals['BABY_RADIUS'] = BABY_QUADRANT_SIZE-1
    env.globals['BABY_VISION_WIDTH'] = BABY_QUADRANT_SIZE*2-1

    env.globals['catCones'] = catCones

    env.globals['prod'] = (args.prod == 'True')
    env.globals['SEED'] = args.seed

    template_name = os.path.basename(args.input)

    if template_name == "Pathing.java.j2" or template_name == "Vision.java.j2":
        visible25, bitmap25 = generateVisible(getPapaLocation, KING_QUADRANT_SIZE, KING_VISION_RANGE_SQ)
        env.globals['visible25'] = visible25
        env.globals['bitmap25'] = bitmap25
        env.globals['getLocation'] = getPapaLocation
        env.globals['QUAD_SIZE'] = KING_QUADRANT_SIZE
        env.globals['VISION_WIDTH'] = KING_QUADRANT_SIZE*2-1
        env.globals['VISION_RANGE_SQ'] = KING_VISION_RANGE_SQ
        template = env.get_template(args.input)
        writeFile(template, args.output, "Papa")

        visibleCones = [None] * 8
        antiCones = [None] * 8
        bitmapCones = [None] * 8

        visible20, bitmap20 = generateVisible(getBabyLocation, BABY_QUADRANT_SIZE, BABY_VISION_RANGE_SQ)
        env.globals['visible20'] = visible20
        for i, direction in enumerate(shortDirections):
            visibleCones[i], bitmapCones[i] = generateVisibleCone(getBabyLocation,
                BABY_QUADRANT_SIZE,
                BABY_VISION_RANGE_SQ,
                direction,
                90
            )
        env.globals['visibleCones'] = visibleCones

        for i, direction in enumerate(shortDirections):
            antiCones[i] = generateAntiCone(getBabyLocation, 2, 2, direction, 90)
        env.globals['antiCones'] = antiCones
        env.globals['bitmapCones'] = bitmapCones
        env.globals['getLocation'] = getBabyLocation
        env.globals['QUAD_SIZE'] = BABY_QUADRANT_SIZE
        env.globals['VISION_WIDTH'] = BABY_QUADRANT_SIZE*2-1
        env.globals['VISION_RANGE_SQ'] = BABY_VISION_RANGE_SQ
        template = env.get_template(args.input)
        writeFile(template, args.output, "Baby")
    elif template_name == "Utils.java.j2":
        visibleCones = [None] * 8
        bitmapCones = [None] * 8

        visible20, bitmap20 = generateVisible(getBabyLocation, BABY_QUADRANT_SIZE, BABY_VISION_RANGE_SQ)
        env.globals['visible20'] = visible20
        for i, direction in enumerate(shortDirections):
            visibleCones[i], bitmapCones[i] = generateVisibleCone(getBabyLocation,
                BABY_QUADRANT_SIZE,
                BABY_VISION_RANGE_SQ,
                direction,
                90
            )
        env.globals['visibleCones'] = visibleCones
        template = env.get_template(args.input)
        writeFile(template, args.output)
    else:
        template = env.get_template(args.input)
        writeFile(template, args.output)

if __name__ == "__main__":
    main()