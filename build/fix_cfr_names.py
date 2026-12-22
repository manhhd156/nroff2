#!/usr/bin/env python3
"""Rewrite CFR case-collision renames (X_0) back to the real JAR class names.

CFR on a case-insensitive filesystem renames one class of each colliding pair
(e.g. a/a/M vs a/a/m) to `m_0`. Patch sources decompiled the same way therefore
reference `m_0`, which does not exist in the JAR. This script derives the
mapping X_0 -> real name from the decompiled tree + the JAR and writes rewritten
copies of the given patch sources to OUT_DIR/patch/.

Usage: fix_cfr_names.py REPO_DIR SRC_JAR OUT_DIR NAME [NAME ...]
"""
import os
import re
import sys
import zipfile


def build_mapping(repo, jar):
    with zipfile.ZipFile(jar) as z:
        entries = {n[:-6] for n in z.namelist() if n.endswith('.class')}
    by_dir = {}
    for e in entries:
        by_dir.setdefault(os.path.dirname(e), []).append(os.path.basename(e))
    mapping = {}
    for root in ('a', 'p', 'main'):
        top = os.path.join(repo, root)
        for d, _, files in os.walk(top):
            rel = os.path.relpath(d, repo)
            for f in files:
                if not f.endswith('_0.java'):
                    continue
                x = f[:-7]
                cands = [c for c in by_dir.get(rel, [])
                         if c.lower() == x.lower() and c != x]
                if len(cands) != 1:
                    sys.exit(f"[fix_cfr_names] cannot map {rel}/{x}_0: {cands}")
                real = cands[0]
                prev = mapping.get(x + '_0')
                if prev and prev != real:
                    sys.exit(f"[fix_cfr_names] inconsistent mapping for {x}_0: {prev} vs {real}")
                mapping[x + '_0'] = real
    return mapping


def main():
    repo, jar, out = sys.argv[1:4]
    names = sys.argv[4:]
    mapping = build_mapping(repo, jar)
    pat = re.compile(r'\b(' + '|'.join(map(re.escape, mapping)) + r')\b') if mapping else None
    dst = os.path.join(out, 'patch')
    os.makedirs(dst, exist_ok=True)
    total = 0
    for n in names:
        with open(os.path.join(repo, 'patch', n + '.java'), encoding='utf-8') as fh:
            src = fh.read()
        if pat:
            src, k = pat.subn(lambda m: mapping[m.group(1)], src)
            total += k
        with open(os.path.join(dst, n + '.java'), 'w', encoding='utf-8') as fh:
            fh.write(src)
    print(f"[fix_cfr_names] {len(mapping)} mapping(s), {total} reference(s) rewritten in {len(names)} file(s)")


if __name__ == '__main__':
    main()
