###
# Based Om Nom's jinja parser
# rilSharma/Battlecode2025/blob/main/jinja.py
###

import argparse
from jinja2 import Environment, FileSystemLoader, nodes
from jinja2.ext import Extension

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
        'slots': 2,
        'bits': {
            'loc': 12, # ver, hor, rot
        }
    },
    'symmetry': {
        'slots': 1,
        'bits': {
            'sym': 3, # ver, hor, rot
        }
    }
}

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
                            f"dirty{start_int} = true;"
                        )
                    else:
                        read_expr = f"(buf{start_int} >>> {rem}) & {mask}"
                        write_expr = (
                            f"buf{start_int} = (buf{start_int} & {(~w_mask) & (buffer_mask)}) | (value << {rem});"
                            f"dirty{start_int} = true;"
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
                        f"dirty{start_int} = true;"
                        f"dirty{end_int} = true;"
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
    return model



# Describes a path that covers a given distance squared in a spiral, the paths are reversed
# https://github.com/IvanGeffner/BC25/blob/master/visionmanager/Main.java#L338

dir_path = [None] * 36
dir_path[0] = []
dir_path[1] = ["NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dir_path[2] = ["NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[3] = ["NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[4] = ["NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dir_path[5] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[6] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[7] = ["NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[8] = ["NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[9] = ["NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dir_path[10] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[11] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[12] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[13] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[14] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[15] = ["NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[16] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dir_path[17] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[18] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[19] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[20] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[21] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[22] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[23] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[24] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[25] = ["NORTHWEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "WEST", "WEST", "NORTH", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "NORTH", "EAST", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTHWEST", "SOUTH", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHEAST", "NORTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHEAST", "SOUTHEAST", "WEST"]
dir_path[26] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[27] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[28] = ["NORTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "NORTHEAST", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "SOUTHWEST", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[29] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[30] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[31] = ["NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[32] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[33] = ["NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTH", "EAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "EAST", "SOUTH", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTH", "WEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[34] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]
dir_path[35] = ["NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTHEAST", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTHEAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTHWEST", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTHWEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "EAST", "EAST", "SOUTH", "SOUTH", "SOUTH", "SOUTH", "WEST", "WEST", "WEST", "NORTH", "NORTH", "NORTH", "EAST", "EAST", "SOUTH", "SOUTH", "WEST", "NORTH"]

visited = {}
VISION_QUADRANT_SIZE = 6
KING_VISION_RANGE_SQ = 25
loc_index = 0



def getLocation(i, j):
    """
    Returns a dict representing a Location at coordinates (i,j).
    """
    global visited, loc_index

    if i not in visited:
        visited[i] = {}

    if j not in visited[i]:
        visited[i][j] = {
            "id": loc_index,
            "loc": (i + VISION_QUADRANT_SIZE, j + VISION_QUADRANT_SIZE),
            "loc_var": f"loc{loc_index}",
            "value_var": f"value{loc_index}",
            "dir_var": f"dir{loc_index}",
            "pass_var": f"pass{loc_index}",
            "map_var": f"map{loc_index}",
            "dist_origin": i * i + j * j
        }
        loc_index += 1

    return visited[i][j]


def generateVisible(quadrant_size, vision_range_sq):
    """
    Generates a 2D dict of visible locations within the given vision range.
    """
    result = {}

    for i in range(-quadrant_size, quadrant_size + 1):
        for j in range(-quadrant_size, quadrant_size + 1):
            loc = getLocation(i, j)
            if loc["dist_origin"] <= vision_range_sq:
                result[(i, j)] = loc

    return result

def bitLeftShift(value1, value2):
    return value1 << value2

def bitRightShift(value1, value2):
    return value1 >> value2

def writeFile(rendered_content, out_path):
    # Remove file
    if os.path.exists(out_path):
        os.chmod(out_path, 0o200)
        os.remove(out_path)
    # Write
    with open(out_path, 'w') as output_file:
        output_file.write(rendered_content)

    # Set to read-only
    os.chmod(out_path, 0o444)

def main():
    parser = argparse.ArgumentParser(description="Generate a .java file from a .java.j2 template.")
    parser.add_argument("--input", required=True, help="Path to the input .java.j2 template file.")
    parser.add_argument("--output", required=True, help="Path to the output .java file.")
    parser.add_argument("--prod", required=True, help="Mode of generation (e.g., 'True' for production, 'False' for debug).")
    args = parser.parse_args()

    print(args.input)
    print(args.output)
    env = Environment(loader=FileSystemLoader(searchpath='./'))
    env.add_extension(DebugExtension)


    # Generate variables
    visible25 = generateVisible(VISION_QUADRANT_SIZE, KING_VISION_RANGE_SQ)

    # Generate comms model
    commsModel = build_comms_model(SCHEMA)

    
    # Add global utility functions.
    env.globals['len'] = len
    env.globals['reversed'] = reversed
    env.globals['getLocation'] = getLocation
    env.globals['visible25'] = visible25
    env.globals['MAP_SIZE'] = VISION_QUADRANT_SIZE
    env.globals['KING_VISION_RANGE_SQ'] = KING_VISION_RANGE_SQ
    env.globals['infty'] = 1000000
    env.globals['bitLeftShift'] = bitLeftShift
    env.globals['bitRightShift'] = bitRightShift
    env.globals['commsModel'] = commsModel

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

    env.globals['shortDirections'] = [
        'N','NE','E','SE','S','SW','W','NW','C'
    ]

    template_name = os.path.basename(args.input)

    template = env.get_template(args.input)
    if template_name == "Pathing.java.j2":
        output_dir = os.path.dirname(args.output)
        print(output_dir)
        papa_path = os.path.join(output_dir, "PapaPathing.java")
        rendered_content = template.render(
            pathingClassName="Papa",
            baby=False,
            prod=(args.prod == 'True')
        )
        writeFile(rendered_content, papa_path)

        baby_path = os.path.join(output_dir, "BabyPathing.java")
        rendered_content = template.render(
            pathingClassName="Baby",
            baby=True,
            prod=(args.prod == 'True')
        )
        writeFile(rendered_content, baby_path)
    else:
        rendered_content = template.render(
            prod=(args.prod == 'True')
        )
        writeFile(rendered_content, args.output)

if __name__ == "__main__":
    main()