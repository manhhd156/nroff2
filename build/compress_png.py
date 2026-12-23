#!/usr/bin/env python3
"""Lossy-compress every PNG inside a JAR with pngquant (+ oxipng), in place.

- pngquant --quality MIN-MAX: palette (<=256 colours + alpha). If an image can't
  reach MIN quality, pngquant refuses and the original is kept (oxipng only).
- oxipng: lossless recompress + strip metadata on the result.
- Never keeps a result larger than the original.
- Results are cached by content hash in CACHE_DIR, so rebuilds are fast.
- Non-PNG entries are copied byte-for-byte (same compression, same order).

Usage: compress_png.py JAR CACHE_DIR [--quality 80-98] [--exclude PREFIX ...] [--jobs N]
"""
import argparse
import concurrent.futures as cf
import hashlib
import os
import shutil
import subprocess
import sys
import tempfile
import zipfile

PNG_SIG = b'\x89PNG\r\n\x1a\n'
CACHE_VER = 'v1'


def compress(data, quality, tmpdir):
    fd, src = tempfile.mkstemp(suffix='.png', dir=tmpdir)
    with os.fdopen(fd, 'wb') as fh:
        fh.write(data)
    out = src[:-4] + '-q.png'
    try:
        r = subprocess.run(['pngquant', '--quality', quality, '--speed', '3', '--strip',
                            '--skip-if-larger', '--force', '--output', out, src],
                           capture_output=True)
        work = out if r.returncode == 0 and os.path.exists(out) else src
        subprocess.run(['oxipng', '-q', '-o', '3', '--strip', 'safe', work],
                       capture_output=True, check=False)
        with open(work, 'rb') as fh:
            res = fh.read()
        if not res.startswith(PNG_SIG) or len(res) >= len(data):
            return data, False
        return res, work == out
    finally:
        for p in (src, out):
            if os.path.exists(p):
                os.remove(p)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('jar')
    ap.add_argument('cache')
    ap.add_argument('--quality', default='80-98')
    ap.add_argument('--exclude', action='append', default=[])
    ap.add_argument('--jobs', type=int, default=os.cpu_count() or 4)
    a = ap.parse_args()
    for tool in ('pngquant', 'oxipng'):
        if not shutil.which(tool):
            sys.exit(f'[compress_png] thiếu {tool} (brew install {tool})')

    cache = os.path.join(a.cache, CACHE_VER + '-q' + a.quality)
    os.makedirs(cache, exist_ok=True)
    zin = zipfile.ZipFile(a.jar)
    infos = zin.infolist()

    # Collect unique PNG contents to process
    todo = {}
    for i in infos:
        if i.is_dir() or not i.filename.lower().endswith('.png'):
            continue
        if any(i.filename.startswith(p) for p in a.exclude):
            continue
        data = zin.read(i)
        if not data.startswith(PNG_SIG):
            continue
        h = hashlib.sha256(data).hexdigest()
        if not os.path.exists(os.path.join(cache, h)):
            todo[h] = data

    tmpdir = tempfile.mkdtemp(prefix='cpng-')
    quant = 0
    try:
        if todo:
            print(f'[compress_png] nén {len(todo)} ảnh mới ({a.jobs} luồng)...', flush=True)
            with cf.ThreadPoolExecutor(a.jobs) as ex:
                futs = {ex.submit(compress, d, a.quality, tmpdir): h for h, d in todo.items()}
                for n, f in enumerate(cf.as_completed(futs), 1):
                    h = futs[f]
                    res, q = f.result()
                    quant += q
                    with open(os.path.join(cache, h + '.tmp'), 'wb') as fh:
                        fh.write(res)
                    os.replace(os.path.join(cache, h + '.tmp'), os.path.join(cache, h))
                    if n % 1000 == 0:
                        print(f'[compress_png]   {n}/{len(todo)}', flush=True)
    finally:
        shutil.rmtree(tmpdir, ignore_errors=True)

    # Rewrite JAR
    out_path = a.jar + '.tmp'
    before = after = changed = 0
    with zipfile.ZipFile(out_path, 'w') as zout:
        for i in infos:
            data = zin.read(i)
            new = data
            if (not i.is_dir() and i.filename.lower().endswith('.png') and data.startswith(PNG_SIG)
                    and not any(i.filename.startswith(p) for p in a.exclude)):
                with open(os.path.join(cache, hashlib.sha256(data).hexdigest()), 'rb') as fh:
                    new = fh.read()
                before += len(data)
                after += len(new)
                changed += new != data
            zi = zipfile.ZipInfo(i.filename, i.date_time)
            zi.compress_type = i.compress_type
            zi.external_attr = i.external_attr
            zi.comment = i.comment
            zi.extra = i.extra
            zout.writestr(zi, new, compress_type=i.compress_type, compresslevel=9)
    zin.close()
    os.replace(out_path, a.jar)
    print(f'[compress_png] PNG: {before/1e6:.1f} MB → {after/1e6:.1f} MB '
          f'({changed} ảnh đổi, {quant} ảnh mới qua pngquant)')


if __name__ == '__main__':
    main()
