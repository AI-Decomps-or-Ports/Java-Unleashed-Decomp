#!/usr/bin/env python3
"""Source fixes the decompiler can't produce on its own, applied after every decompile.

Each rule names code by its ORIGINAL (obfuscated) names and looks up the current readable
names in mappings/names.txt, so the rules keep working as things get renamed.

Usage: scripts/fixups.py <repo-root>
"""
import re
import sys
from pathlib import Path

PRIMS = {"V": "void", "Z": "boolean", "B": "byte", "C": "char", "S": "short",
         "I": "int", "J": "long", "F": "float", "D": "double"}


def load_mapping(path):
    classes, members, owner = {}, {}, None
    if not path.exists():
        return classes, members
    for line in path.read_text().splitlines():
        if not line.strip() or line.lstrip().startswith("#"):
            continue
        m = re.match(r"^(\S+) -> (\S+):$", line)
        if m:
            owner = m.group(2).replace(".", "/")
            classes[owner] = m.group(1).replace(".", "/")
            continue
        m = re.match(r"^\s+(?:\d+:\d+:)?(\S+) (\S+?)(\(([^)]*)\))? -> (\S+)$", line)
        if m and owner:
            ret, readable, _, args, orig = m.groups()
            key = (owner, orig, ret if args is None else ret + "(" + args + ")")
            members[key] = readable
    return classes, members


def java_type(desc, classes, i=0):
    dims = 0
    while desc[i] == "[":
        dims += 1
        i += 1
    if desc[i] == "L":
        end = desc.index(";", i)
        name = desc[i + 1:end]
        t = classes.get(name, name).replace("/", ".")
        i = end + 1
    else:
        t = PRIMS[desc[i]]
        i += 1
    return t + "[]" * dims, i


def member(owner, name, desc, classes, members):
    """Readable name of an original member; desc is a JVM descriptor."""
    if desc.startswith("("):
        args, i = [], 1
        while desc[i] != ")":
            t, i = java_type(desc, classes, i)
            args.append(t)
        ret, _ = java_type(desc, classes, i + 1)
        sig = ret + "(" + ",".join(args) + ")"
    else:
        sig, _ = java_type(desc, classes)
    return members.get((owner, name, sig), name)


def simple(cls):
    return cls.split("/")[-1]


def main(root):
    root = Path(root)
    classes, members = load_mapping(root / "mappings" / "names.txt")
    cls = lambda o: classes.get(o, o)

    def edit(orig_class, fn):
        f = root / "src" / (cls(orig_class) + ".java")
        text = f.read_text(encoding="utf-8")
        new = fn(text)
        if new == text:
            sys.exit(f"fixups: a rule no longer applies in {f.name}; update scripts/fixups.py")
        f.write_text(new, encoding="utf-8")

    # 1. The optimizer inlined a null char[] into text drawing; Java needs the array type.
    edit("b", lambda t: t.replace("((Object[])null)", "((char[])null)"))

    # 2. Passing null to an overloaded method is ambiguous; the original calls the Graphics one.
    draw = member("b", "a", "(Ljavax/microedition/lcdui/Graphics;IIII)V", classes, members)
    edit("b", lambda t: re.sub(rf"this\.{re.escape(draw)}\(null((?:, [^,()]+){{4}})\)",
                               rf"this.{draw}((Graphics)null\1)", t))

    # 3. A private method is called through a field typed as the subclass; Java needs an upcast.
    field = member("e", "y", "Lg;", classes, members)
    method = member("e", "b", "([I)V", classes, members)
    arg = member("e", "G", "[I", classes, members)
    owner = simple(cls("e"))
    edit("e", lambda t: re.sub(rf"(?<![\w.]){re.escape(field)}\.{re.escape(method)}\({re.escape(arg)}\)",
                               f"(({owner}){field}).{method}({arg})", t))

    # 4. Same for a private Actor method called on Player-typed values: Player has its own
    #    method with the same original name, so without the upcast Java would pick that one.
    bounds = member("e", "y", "(I)V", classes, members)
    edit("e", lambda t: re.sub(rf"(?<![\w.)])(?!this\.)(\w+)\.{re.escape(bounds)}\(",
                               rf"(({owner})\1).{bounds}(", t))


if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1 else ".")
