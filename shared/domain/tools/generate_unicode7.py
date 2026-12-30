"""Reproduce frozen identity tables. Source files remain outside the build."""
import argparse, hashlib, pathlib, re

parser = argparse.ArgumentParser()
parser.add_argument('--input-dir', type=pathlib.Path, required=True)
parser.add_argument('--check', action='store_true')
args = parser.parse_args()
root = pathlib.Path(__file__).resolve().parents[1]
brief = (root.parents[1]/'docs/platforms/android/phases/PHASE_03.md').read_text(encoding='utf8')
pins = dict(re.findall(r'\| (\w+.txt) \| `([a-f0-9]{64})`', brief))
if len(pins) != 6:
    raise ValueError('missing pins')
for name, digest in pins.items():
    if hashlib.sha256((args.input_dir/name).read_bytes()).hexdigest() != digest:
        raise ValueError(name)

def rows(name):
    for line in (args.input_dir/(name+'.txt')).read_text(encoding='utf8').splitlines():
        line = line.split('#')[0].strip()
        if line:
            yield [v.strip() for v in line.split(';')]

def ranges(pairs):
    flat = []
    for a,b in sorted(pairs):
        if flat and flat[-1]+1 >= a:
            flat[-1] = max(flat[-1], b)
        else:
            flat.extend([a,b])
    return flat

def prop(file, kind=None):
    for key,value in rows(file):
        if kind is None or value == kind:
            ends = key.split('..')
            yield int(ends[0],16),int(ends[-1],16)

cats = [(int(k,16),c) for k,_,c,*rest in rows('UnicodeData')]
folds = {}
for k,status,values,*rest in rows('CaseFolding'):
    if status == 'F' or status == 'C' and k not in folds:
        folds[k] = [int(x,16) for x in values.split()]
keys, offsets, values = [], [], []
for k in sorted(folds,key=lambda x:int(x,16)):
    keys.append(int(k,16))
    offsets.append(len(values))
    values.extend(folds[k])
offsets.append(len(values))
tables = dict(assigned=ranges(prop('DerivedAge')), space=ranges(prop('PropList','White_Space')),
              latin=ranges(prop('Scripts','Latin')), keys=keys, offsets=offsets, values=values)
for name, category in [('decimal','Nd'),('punct','P'),('mark','M')]:
    tables[name] = ranges((k,k) for k,c in cats if c.startswith(category))
lines = ['package org.mantra.domain.identity;', '// Generated Unicode 7.0.0. See NOTICE-unicode.txt.',
         'final class Unicode7Tables {']
for name, nums in tables.items():
    lines += [f'    static final int[] {name} = {name}();', f'    private static int[] {name}() {{ return new int[] {{']
    for i in range(0,len(nums),16):
        lines.append('        '+','.join(map(str,nums[i:i+16]))+',')
    lines.append('    }; }')
data = ('\n'.join(lines)+'\n}\n').encode()
path = root/'src/main/java/org/mantra/domain/identity/Unicode7Tables.java'
if args.check:
    if path.read_bytes() != data:
        raise ValueError('tables differ')
else:
    path.write_bytes(data)
print('Verified six Unicode inputs and',len(keys),'folds')
