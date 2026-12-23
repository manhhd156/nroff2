#!/usr/bin/env python3
"""Rewrite CFR case-collision renames (X_0) back to the real JAR class names.

CFR on a case-insensitive filesystem keeps one class of each colliding pair
under its own name (e.g. a/a/H.java declares `H`) and renames the other to
`X_0` (a/a/h_0.java is really `a.a.h`). Patch sources decompiled the same way
reference `h_0`, which does not exist in the JAR. Which case got renamed differs
per package, so the mapping is resolved per fully-qualified name:

  1. For every <pkg>/X_0.java, the real name is the JAR class in <pkg> that
     equals X ignoring case and is NOT the class kept under its own .java file.
  2. In each patch source, fully-qualified references (a.a.h_0) are rewritten,
     and simple names are rewritten according to that file's imports.

Rewritten copies go to OUT_DIR/patch/; the originals are not touched.

Usage: fix_cfr_names.py REPO_DIR SRC_JAR OUT_DIR NAME [NAME ...]
"""
import os
import re
import subprocess
import sys
import tempfile
import zipfile


def _javap_methods(z, entry):
    """Method names declared in a JAR class (via javap)."""
    with tempfile.TemporaryDirectory() as td:
        fn = os.path.join(td, 'C.class')
        with open(fn, 'wb') as fh:
            fh.write(z.read(entry + '.class'))
        out = subprocess.run(['javap', '-p', fn], capture_output=True, text=True).stdout
    return set(re.findall(r'(\w+)\(', out))


def _source_methods(path):
    with open(path, encoding='utf-8', errors='replace') as fh:
        src = fh.read()
    return set(re.findall(r'^\s+(?:public|private|protected|static|final|synchronized|native|\s)+'
                          r'[\w<>\[\],. ]+\s+(\w+)\s*\(', src, re.M))


def _pick_by_methods(z, rel, cands, path):
    want = _source_methods(path)
    scores = sorted(((len(want & _javap_methods(z, f"{rel}/{c}")), c) for c in cands), reverse=True)
    if scores[0][0] > 0 and scores[0][0] > scores[1][0]:
        return scores[0][1]
    return None


def build_mapping(repo, jar):
    """Return {'a.a.h_0': 'a.a.h', ...}."""
    z = zipfile.ZipFile(jar)
    entries = {n[:-6] for n in z.namelist() if n.endswith('.class')}
    by_dir = {}
    for e in entries:
        by_dir.setdefault(os.path.dirname(e), set()).add(os.path.basename(e))
    mapping = {}
    for root in ('a', 'p', 'main'):
        for d, _, files in os.walk(os.path.join(repo, root)):
            rel = os.path.relpath(d, repo)
            # os.listdir returns the on-disk case, even on a case-insensitive FS
            kept = {f[:-5] for f in files if f.endswith('.java') and not f.endswith('_0.java')}
            for f in files:
                if not f.endswith('_0.java'):
                    continue
                x = f[:-7]
                cands = [c for c in by_dir.get(rel, ())
                         if c.lower() == x.lower() and c not in kept]
                if len(cands) > 1:
                    # Sibling class not decompiled to its own file: pick by method names
                    best = _pick_by_methods(z, rel, cands, os.path.join(d, f))
                    if best:
                        cands = [best]
                if len(cands) != 1:
                    sys.exit(f"[fix_cfr_names] cannot map {rel}/{x}_0: candidates={cands}")
                pkg = rel.replace(os.sep, '.')
                mapping[f"{pkg}.{x}_0"] = f"{pkg}.{cands[0]}"
    return mapping


IMPORT_RE = re.compile(r'^\s*import\s+([\w.]+)\s*;', re.M)


def rewrite(src, mapping, fq_re):
    count = 0
    # simple-name map from this file's imports (before rewriting them)
    # If the real simple name is already used as an identifier in this file
    # (e.g. a local `H h = ...` while h_0 -> h), a simple name would be
    # shadowed by the variable: use the fully-qualified name in the body instead.
    simple = {}
    for imp in IMPORT_RE.findall(src):
        if imp in mapping:
            real_fq = mapping[imp]
            real_simple = real_fq.rsplit('.', 1)[1]
            if re.search(r'(?<![\w.])' + re.escape(real_simple) + r'\b', src):
                simple[imp.rsplit('.', 1)[1]] = real_fq
            else:
                simple[imp.rsplit('.', 1)[1]] = real_simple
    src, k = fq_re.subn(lambda m: mapping[m.group(0)], src)
    count += k
    if simple:
        sre = re.compile(r'(?<![\w.])(' + '|'.join(map(re.escape, simple)) + r')\b')
        src, k = sre.subn(lambda m: simple[m.group(1)], src)
        count += k
    return src, count


def main():
    repo, jar, out = sys.argv[1:4]
    names = sys.argv[4:]
    mapping = build_mapping(repo, jar)
    fq_re = re.compile(r'(?<![\w.])(' + '|'.join(
        map(re.escape, sorted(mapping, key=len, reverse=True))) + r')\b') if mapping else None
    dst = os.path.join(out, 'patch')
    os.makedirs(dst, exist_ok=True)
    total = 0
    for n in names:
        with open(os.path.join(repo, 'patch', n + '.java'), encoding='utf-8') as fh:
            src = fh.read()
        if fq_re:
            src, k = rewrite(src, mapping, fq_re)
            total += k
        with open(os.path.join(dst, n + '.java'), 'w', encoding='utf-8') as fh:
            fh.write(src)
    print(f"[fix_cfr_names] {len(mapping)} mapping(s), {total} reference(s) rewritten in {len(names)} file(s)")


if __name__ == '__main__':
    main()
