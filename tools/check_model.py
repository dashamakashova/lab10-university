"""Compare the class declarations and members of the design and reverse model."""
from pathlib import Path
import re

root = Path(__file__).resolve().parents[1]

def classes(path):
    text = path.read_text(encoding="utf-8-sig")
    return {
        (kind, name): {line.strip() for line in body.splitlines() if line.strip()}
        for kind, name, body in re.findall(
            r"(?m)^(abstract )?class (\w+) \{\n(.*?)^\}", text, re.S | re.M
        )
    }

design = classes(root / "uml" / "class-diagram.puml")
reverse = classes(root / "uml" / "class-reverse.puml")
assert design == reverse, "The declarations or members of the models differ."
print(f"OK: {len(design)} classes match, including attributes, constructors and methods.")
