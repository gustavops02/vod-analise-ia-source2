import sys
import json
from demoparser2 import DemoParser

EVENTOS_MAIN = [
    "player_death",
    "player_hurt",
    "round_start",
    "round_end",
    "player_spawn",
    "bomb_planted",
    "bomb_defused"
]

def main():
    if len(sys.argv) != 3:
        print("HELP -> python3 parse_demo.py <demo.dem> <output.json>")
        sys.exit(1)

    demo_path = sys.argv[1]
    output_path = sys.argv[2]

    parser = DemoParser(demo_path)

    parsed = parser.parse_events(EVENTOS_MAIN)

    eventos = []

    for event_name, df in parsed:
        records = df.to_dict(orient="records")
        for r in records:
            r["type"] = event_name
            eventos.append(r)

    output = {
        "eventCount": len(eventos),
        "events": eventos
    }

    with open(output_path, "w") as f:
        json.dump(output, f)

    print(f"OK: {len(eventos)} eventos extraídos")

if __name__ == "__main__":
    main()
