import argparse
import subprocess
import sys
import os

def main():
    parser = argparse.ArgumentParser(description="Run Battlecode tests locally or via modal.")
    parser.add_argument("--mode", choices=["local", "modal"], default="local",
                        help="Which tester to run: 'local' or 'modal'")
    parser.add_argument("--team1", default="current", help="First team name")
    parser.add_argument("--team2", default=None, help="Second team name (baseline)")
    parser.add_argument("--mapfile", default="maps.txt", help="Map file to use")
    parser.add_argument("--extra", nargs=argparse.REMAINDER,
                        help="Extra arguments to pass to the tester script")

    args = parser.parse_args()

    team2 = args.team2 if args.team2 else "baseline"

    if args.mode == "modal":
        # Modal tester
        tester_script = "tester/modal_tester.py"
        cmd = [
            "uv", "run", "modal", "run", tester_script,
            "--team1", args.team1,
            "--team2", team2,
            "--mapfile", args.mapfile
        ]
    else:
        # Local tester
        tester_script = "tester/local_tester.py"
        cmd = [
            sys.executable, tester_script, args.team1, team2, args.mapfile
        ]

    # Append any extra arguments (Maybe seeds later on)
    if args.extra:
        cmd += args.extra

    print("Running command:", " ".join(cmd))
    result = subprocess.run(cmd)
    sys.exit(result.returncode)

if __name__ == "__main__":
    main()