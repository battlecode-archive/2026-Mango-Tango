import asyncio
import re
import os
import platform
import subprocess
import random
import sys
from datetime import datetime
from multiprocessing import Pool, Value
from typing import Any

from common import read_maps, parse_results_text

a_wins, b_wins = 0, 0

TOTAL_CORES = os.cpu_count()
NUM_CORES = TOTAL_CORES // 2
if NUM_CORES % 2 == 1:
    NUM_CORES = NUM_CORES + 1

NUM_CORES_PER_SIDE = NUM_CORES // 2

global counter
counter = Value("i", 0)

def partition_list(maps, n):
    if n <= 0:
        raise ValueError("Number of partitions must be greater than 0")

    # The length of each partition
    partition_length, remainder = divmod(len(maps), n)

    # Create the partitions
    partitions = []
    start = 0
    for i in range(n):
        # Add an extra element to some of the partitions to distribute the remainder
        end = start + partition_length + (1 if i < remainder else 0)
        partitions.append(maps[start:end])
        start = end

    return partitions

def parse_results(path: str):
    a_won, b_won = 0, 0
    with open(path, "r") as f:
        i = iter(f)
        a_won, b_won = parse_results_text(i)
    return (a_won, b_won)


def run_games(player1: str, player2: str, maps: list[str], timestamp: str) -> dict[str, Any]:
    result = {
        "player1": player1,
        "player2": player2
    }

    winners_by_map = {}
    current_map = None
    current_result = None

    gradle_cmd = "gradlew" if platform.system() == "Windows" else "./gradlew"

    port = random.randint(20000, 40000)

    build_dir = f"build_{port}"

    command = (
            f"{gradle_cmd} run"
            + f" -PteamA={player1}"
            + f" -PteamB={player2}"
            + f" -Pmaps={','.join(maps)}"
            + f" -Psource=src"
            + f" -PprofilerEnabled=false"
            + f" -PoutputVerbose=false"
            + f" -Pport={port}"
            + f" -PcustomBuildDir={build_dir}"
        )
    proc = subprocess.Popen(
        command, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, cwd="java", shell=True
    )

    lines = []
    while True:
        line = proc.stdout.readline()
        if not line:
            break

        line = line.decode("utf-8").rstrip()
        lines.append(line)

        map_match = re.search(r"[^ ]+ vs\. [^ ]+ on ([^ ]+)", line)
        if map_match is not None:
            current_map = map_match[1]
        result_match = re.search(r"([^ ]+) \([AB]\) wins \(round (\d+)\)", line)
        if result_match is not None:
            current_result = result_match
        reason = re.search(r"Reason: (.*)", line)
        if reason is not None:
            reason = reason[1]
            if 'resigned' in reason:
                reason = 'resign!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!'
                print('\n'.join(lines))
            global counter
            with counter.get_lock():
                counter.value += 1
                current_match = counter.value

            total_matches = len(maps) * NUM_CORES_PER_SIDE
            prefix = f"[{str(current_match).rjust(len(str(total_matches)))}/{total_matches}]"

            winner_color = "red" if current_result[1] == player1 else "blue"

            print(f"{prefix} {current_result[1]} wins in {current_result[2]} rounds as {winner_color} on {current_map}: {reason}")
            winners_by_map[current_map] = current_result[1]
            lines = []

    if proc.wait() != 0:
        result["type"] = "error"
        result["message"] = "\n".join(lines)
        return result

    result["type"] = "success"
    result["winners"] = winners_by_map
    return result

def main():
    random.seed(42)
    if len(sys.argv) < 3:
        print("Usage: python3 local_tester.py [Player1] [Player2] [Mapfile]")
        exit(1)
    player1, player2 = sys.argv[1:3]
    
    maps = read_maps(f"./tester/{sys.argv[3:][0]}")

    timestamp = datetime.now().strftime("%Y-%m-%d_%H-%M-%S")
    print(f"Running {len(maps) * 2} matches")

    maps_partition = partition_list(maps, NUM_CORES_PER_SIDE)
    pool_args = [(player1, player2, m, timestamp) for m in maps_partition] + [(player2, player1, m, timestamp) for m in maps_partition]
    with Pool(NUM_CORES) as pool:
        results = pool.starmap(run_games, pool_args)

    if any(r["type"] == "error" for r in results):
        for r in results:
            if r["type"] == "error":
                print(f"{r['player1']} versus {r['player2']} failed with the following error:")
                print(r["message"])
        sys.exit(1)

    map_winners = {}

    player1_wins = 0
    player2_wins = 0

    for r in results:
        for map, winner in r["winners"].items():
            if map in map_winners and map_winners[map] != winner:
                map_winners[map] = "Tied"
            else:
                map_winners[map] = winner

            if winner == player1:
                player1_wins += 1
            else:
                player2_wins += 1

    tied_maps = [k for k, v in map_winners.items() if v == "Tied"]
    player1_superior_maps = [k for k, v in map_winners.items() if v == player1]
    player2_superior_maps = [k for k, v in map_winners.items() if v == player2]

    if len(tied_maps) > 0:
        print(f"Tied maps ({len(tied_maps)}):")
        for map in tied_maps:
            print(f"- {map}")
    else:
        print(f"There are no tied maps")

    if len(player1_superior_maps) > 0:
        print(f"Maps {player1} wins on as both red and blue ({len(player1_superior_maps)}):")
        for map in player1_superior_maps:
            print(f"- {map}")
    else:
        print(f"There are no maps {player1} wins on as both red and blue")

    if len(player2_superior_maps) > 0:
        print(f"Maps {player2} wins on as both red and blue ({len(player2_superior_maps)}):")
        for map in player2_superior_maps:
            print(f"- {map}")
    else:
        print(f"There are no maps {player2} wins on as both red and blue")

    print(f"{player1} wins: {player1_wins} ({player1_wins / (player1_wins + player2_wins) * 100:,.2f}% win rate)")
    print(f"{player2} wins: {player2_wins} ({player2_wins / (player1_wins + player2_wins) * 100:,.2f}% win rate)")



if __name__ == "__main__":
    main()