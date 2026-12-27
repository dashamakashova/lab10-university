"""Generate Java class skeletons from the UML model (PlantUML)."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1]
MODEL = ROOT / "uml" / "class-diagram.puml"
DEST = Path(sys.argv[1]) if len(sys.argv) > 1 else ROOT / "generated"
DEST.mkdir(parents=True, exist_ok=True)
source = MODEL.read_text(encoding="utf-8")
blocks = re.findall(r"(?m)^(abstract )?class (\w+) \{\n(.*?)^\}", source, re.S | re.M)
parents = {child: parent for parent, child in re.findall(r"(?m)^(\w+) <\|-- (\w+)$", source)}
vis = {"+": "public", "-": "private", "#": "protected"}
constructor_args = {}

for _, name, body in blocks:
    match = re.search(r"(?m)^\s*[+#-]\s+" + name + r"\((.*?)\)", body)
    constructor_args[name] = (
        [item.split(":")[0].strip() for item in match.group(1).split(",") if item.strip()]
        if match else []
    )

for abstract, name, body in blocks:
    parent = parents.get(name)
    lines = ["import java.util.*;", "import java.time.*;", "",
             f"public {abstract}class {name}" + (f" extends {parent}" if parent else "") + " {"]
    for member in body.strip().splitlines():
        m = re.fullmatch(r"\s*([+#-])\s+(\{static\}\s+)?(\w+)(.*)", member)
        if not m:
            raise ValueError(f"Unknown member: {member}")
        visibility, static, member_name, tail = m.groups()
        prefix = "    " + vis[visibility] + (" static" if static else "")
        if tail.lstrip().startswith(":"):
            lines.append(f"{prefix} {tail.split(':', 1)[1].strip()} {member_name};")
            continue
        args, result = tail[1:].split(")", 1)
        parameters = []
        for parameter in args.split(","):
            if parameter.strip():
                var, typ = (v.strip() for v in parameter.split(":"))
                parameters.append(f"{typ} {var}")
        return_type = result.strip().removeprefix(":").strip()
        signature = prefix + " " + (return_type + " " if return_type else "") + member_name
        lines.append(f"{signature}({', '.join(parameters)}) {{")
        if member_name == name and parent:
            lines.append("        super(" + ", ".join(constructor_args[parent]) + ");")
        lines.extend(['        throw new UnsupportedOperationException("TODO");', "    }"])
    lines.append("}")
    (DEST / f"{name}.java").write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"Generated {len(blocks)} Java classes in {DEST}")
