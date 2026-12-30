from pathlib import Path
import re
D=Path(__file__).resolve().parents[2]
A=D/'platforms/android'
P=D/'planning'
R=P/'research'
def read(f): return f.read_text(encoding='utf-8-sig')
def find(p,s): return re.findall(p,s,re.M)
src={}
def add(k,f,n,s):
    assert k not in src,k
    src[k]=(f,n,s)
u=P/'USER_REQUIREMENTS.md'
lines=read(u).splitlines()
for n,s in enumerate(lines,1):
    m=re.search(r'<a id="u-.*?</a> \*\*(U-[A-Z]+-\d+)\*\*',s)
    if m:
        b=[s[m.end():].strip()]
        for t in lines[n:]:
            if '<a id=' in t or t.startswith('#'):break
            if t.startswith('For [U-PLT-010]'):break  # cross-reference outside identity wording
            if t:b.append(t.strip())
        if m[1]=='U-PLT-007' and b[-1]=='Optimize:':
            b.pop()
        if m[1]=='U-PLT-010':
            [(note_line,note)]=[(i,t) for i,t in enumerate(lines,1) if t.startswith('For [U-PLT-010]')]
            assert 'secure storage and interruption recovery' in note
            b.append(note)
        add(m[1],u,n,' '.join(b))
for f in sorted(R.glob('*.md')):
    for n,s in enumerate(read(f).splitlines(),1):
        m=re.match(r'(?:\| |### )?(REF-F-\w+-\d{3})[ |]',s)
        if m or (f.name=='OFFICIAL_PROVIDERS.md' and s.startswith('| OFF-P-')):
            add(m[1] if m else s.split()[1],f,n,s)
f=D/'shared/contracts/SOURCES.md'
for n,s in enumerate(read(f).splitlines(),1):
    if s.startswith('| OFF-S-'):
        for k in find(r'OFF-S-\d+',s.split('|')[1]): add(k,f,n,s)
matrix=read(D/'shared/REQUIREMENTS_MATRIX.md').split('## Stage 08 Android delivery assignments')[1]
task=r'P\d\d-[A-Z]'
delivery={}
for s in matrix.splitlines():
    if re.match(r'^\| [\w-]+ \| P\d\d-',s):
        k,t,*cases=s.strip('| ').split(' | ')
        assert k not in delivery
        delivery[k]=(find(task,s),' / '.join(cases))
print(len(src),len(delivery),src.keys()-delivery.keys(),delivery.keys()-src.keys())
road=read(A/'ROADMAP.md')
deps=dict(find(r'phase-(\d\d)".*? \| (.*?) \|',road))
print(deps)
edges=set()
tests={}
for f in sorted((A/'phases').glob('PHASE_*.md')):
    s=read(f).split('## Acceptance and requirement IDs')[1].split('\n## ')[0]
    for t,ids,c in find(r'^\| ('+task+r') \| (.*?) \| (.*?) \|',s):
        assert t not in tests
        tests[t]=c
        ids=re.sub(r'OFF-P-(\d+)–(\d+)',lambda m:', '.join('OFF-P-%03d'%i for i in range(int(m[1]),int(m[2])+1)),ids)
        for k in find(r'(?:U-[A-Z]+|REF-F-[A-Z]+|OFF-[PS])-\d+',ids):edges.add((k,t))
expected={(k,t) for k,(ts,c) in delivery.items() for t in ts}
print(len(tests),len(edges),len(expected),sorted(expected-edges)[:10],sorted(edges-expected)[:10])
for s,pat in [(road,r'\*\*('+task+r')\*\*'),(read(A/'PROGRESS.md'),r'^- \[[ x]\] ('+task+')')]:
    ids=find(task," ".join(find(pat,s))); print(len(ids),tests.keys()-set(ids))

    assert set(ids)==tests.keys()
assert src.keys()==delivery.keys() and edges==expected and len(edges)==771
assert len(deps)==24 and len(tests)==75 and len(src)==287
import csv,sys
from collections import Counter
print(Counter(k.split('-')[0] for k in src))
out=Path(__file__).with_name('STAGE_09_TRACE.csv')
rows=[['ID','Origin','Source wording and behavior','Phase and task','Direct phase prerequisites','Case and conditional scope','Brief acceptance evidence required','Structural verification']]
for k,(f,n,s) in src.items():
    ts,c=delivery[k]
    rows.append([k,str(f.relative_to(D).as_posix())+'#L'+str(n)+(f' / {u.relative_to(D).as_posix()}#L{note_line}' if k=='U-PLT-010' else ''),s,' '.join(ts),' / '.join(p+' requires '+deps[p] for p in dict.fromkeys(t[1:3] for t in ts)),c,' / '.join(t+' '+tests[t] for t in ts),'Assignment matched only'])
if '--generate' in sys.argv:
    with out.open('w',encoding='utf-8',newline='') as w: csv.writer(w).writerows(rows)
with out.open(encoding='utf-8',newline='') as r: assert list(csv.reader(r))==rows

# A03 semantic decisions are human-authored. Check completeness and phase bindings.
batch=read(P/'audits/STAGE_09_A03.md')
reviewed={}
for line in batch.splitlines():
    if line.startswith(('| U-', '| REF-F-')):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in reviewed and status in ('Fully specified and planned','Partially specified','Missing','Conflicting','Externally blocked')
        assert owners.split()==delivery[k][0] and criteria.strip(),k
        reviewed[k]=status
        for owner in owners.split():
            brief=read(A/'phases'/('PHASE_'+owner[1:3]+'.md'))
            assert 'planning/audits/STAGE_09_A03.md' in brief and (k,owner) in edges
assert set(reviewed)=={k for k in src if k.startswith(('U-REF-', 'REF-F-')) or k=='U-IDN-004'}
assert len(reviewed)==56 and 'U-PLT-010' not in src['U-IDN-004'][2]
assert 'For [U-PLT-010]' in read(u)
for f in [D/'shared/PRODUCT_SPEC.md',D/'shared/REQUIREMENTS_MATRIX.md',D/'shared/DECISIONS.md',A/'UI_ACCEPTANCE.md',A/'phases/PHASE_17.md',R/'Zangetsu.md']:
    assert 'DEC-041' in read(f),f
print('A03',Counter(reviewed.values()))

# A04 supplemental criteria must reach every assigned brief.
platform={}
for line in read(P/'audits/STAGE_09_A04.md').splitlines():
    if line.startswith('| U-PLT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in platform and criteria and status=='Fully specified and planned'
        assert owners.split()==delivery[k][0],k
        platform[k]=status
        for t in owners.split():
            brief=read(A/'phases'/('PHASE_'+t[1:3]+'.md'))
            assert 'planning/audits/STAGE_09_A04.md' in brief and (k,t) in edges
assert set(platform)=={f'U-PLT-{i:03}' for i in range(1,12)}
assert [k for k,v in src.items() if note in v[2]]==['U-PLT-010']
assert 'Optimize:' not in src['U-PLT-007'][2]
assert 'secure storage and interruption recovery' in delivery['U-PLT-010'][1]
print('A04',Counter(platform.values()),sum(len(delivery[k][0]) for k in platform))

# A05 verifies bindings, not device or interoperability results.
a05={}
amendment=read(P/'prompts/01-project-foundation-amendment-2026-12-08.md')
for line in read(P/'audits/STAGE_09_A05.md').splitlines():
    if line.startswith('| U-PLT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in a05 and criteria and status=='Fully specified and planned'
        assert src[k][2] in amendment and owners.split()==delivery[k][0],k
        assert 'planning/audits/STAGE_09_A05.md' in delivery[k][1],k
        a05[k]=status
        for t in owners.split():
            brief=read(A/'phases'/('PHASE_'+t[1:3]+'.md'))
            assert (k,t) in edges and any('planning/audits/STAGE_09_A05.md' in l and t in l for l in brief.splitlines()),t
assert set(a05)=={f'U-PLT-{i:03}' for i in range(12,16)}
print('A05',Counter(a05.values()),sum(len(delivery[k][0]) for k in a05))

# Performance planning bindings only.
for batch,first in [('A06',1),('A07',8)]:
    verdicts={}
    for line in read(P/f'audits/STAGE_09_{batch}.md').splitlines():
        if line.startswith('| U-PER-'):
            k,status,owners,criteria=line.strip('| ').split(' | ')
            assert k not in verdicts and criteria and status=='Fully specified and planned'
            assert src[k][2] in amendment and owners.split()==delivery[k][0],k
            assert f'planning/audits/STAGE_09_{batch}.md' in delivery[k][1],k
            assert any(l.startswith('- '+k+' ·') for l in read(A/'PERFORMANCE.md').splitlines())
            assert set(find(task,criteria))==set(owners.split())
            verdicts[k]=status
            for t in owners.split():
                brief=read(A/'phases'/('PHASE_'+t[1:3]+'.md'))
                assert (k,t) in edges and any(f'planning/audits/STAGE_09_{batch}.md' in l and t in l for l in brief.splitlines()),t
    assert set(verdicts)=={f'U-PER-{i:03}' for i in range(first,first+7)}
    print(batch,Counter(verdicts.values()),sum(len(delivery[k][0]) for k in verdicts))

media={}
for line in read(P/'audits/STAGE_09_A08.md').splitlines():
    if line.startswith('| U-MED-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in media and status=='Fully specified and planned'
        assert src[k][2] in amendment and owners.split()==delivery[k][0]
        assert set(find(task,criteria))==set(owners.split())
        assert 'planning/audits/STAGE_09_A08.md#acceptance' in delivery[k][1]
        if k!='U-MED-003':
            assert src[k][2].split(':** ')[1].rstrip('.').lower() in criteria.lower()
        for t in owners.split():
            assert (k,t) in edges and 'planning/audits/STAGE_09_A08.md#acceptance' in tests[t]
        media[k]=status
assert set(media)=={f'U-MED-{i:03}' for i in range(1,4)}
print('A08',Counter(media.values()),sum(len(delivery[k][0]) for k in media))

catalog={}
link='planning/audits/STAGE_09_A09.md#acceptance'
for line in read(P/'audits/STAGE_09_A09.md').splitlines():
    if line.startswith('| U-CAT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-CAT-{i:03}' for i in (1,2,3,4,5,20)}
print('A09',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

catalog={}
link='planning/audits/STAGE_09_A10.md#acceptance'
for line in read(P/'audits/STAGE_09_A10.md').splitlines():
    if line.startswith('| U-CAT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-CAT-{i:03}' for i in (6,7,8,9,10,11,12,13,21)}
print('A10',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

for path,n in [(P.parent/'shared/REQUIREMENTS_MATRIX.md',9)]+[(A/'phases'/f'PHASE_{i:02}.md',1) for i in (2,3,5,7)]:
    cases=[line.split('[Details cases](')[1].split('#')[0] for line in read(path).splitlines() if '[Details cases](' in line and link in line]
    assert len(cases)==n and all((path.parent/c).resolve()==(P/'audits/STAGE_09_A10.md').resolve() for c in cases),path

catalog={}
link='planning/audits/STAGE_09_A11.md#acceptance'
for line in read(P/'audits/STAGE_09_A11.md').splitlines():
    if line.startswith('| U-CAT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-CAT-{i:03}' for i in (14,15,16,17,22)}
print('A11',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

assert sum(len(delivery[k][0]) for k in catalog)==15
for path,n in [(P.parent/'shared/REQUIREMENTS_MATRIX.md',5)]+[(A/'phases'/f'PHASE_{i:02}.md',1) for i in (3,7,11,12)]:
    links=find(r'\[Continuity cases\]\((.*?)#acceptance\)',read(path))
    assert len(links)==n and all((path.parent/x).resolve()==P/'audits/STAGE_09_A11.md' for x in links)
assert '## Acceptance' in read(P/'audits/STAGE_09_A11.md')

catalog={}
link='planning/audits/STAGE_09_A12.md#acceptance'
for line in read(P/'audits/STAGE_09_A12.md').splitlines():
    if line.startswith('| U-CAT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-CAT-{i:03}' for i in (18,19,23)}
print('A12',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

assert sum(len(delivery[k][0]) for k in catalog)==8
for path,n in [(P.parent/'shared/REQUIREMENTS_MATRIX.md',3)]+[(A/'phases'/f'PHASE_{i:02}.md',n) for i,n in ((2,1),(5,3),(17,1))]:
    links=find(r'\[Extension cases\]\((.*?)#acceptance\)',read(path))
    assert len(links)==n and all((path.parent/x).resolve()==P/'audits/STAGE_09_A12.md' for x in links)
assert '## Acceptance' in read(P/'audits/STAGE_09_A12.md')

catalog={}
link='planning/audits/STAGE_09_A13.md#acceptance'
for line in read(P/'audits/STAGE_09_A13.md').splitlines():
    if line.startswith('| U-CAT-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-CAT-{i:03}' for i in (24,)}
print('A13',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

assert sum(len(delivery[k][0]) for k in catalog)==3
for path,n in [(P.parent/'shared/REQUIREMENTS_MATRIX.md',1)]+[(A/'phases'/f'PHASE_{i:02}.md',n) for i,n in ((2,1),(5,2))]:
    links=find(r'\[Protection cases\]\((.*?)#acceptance\)',read(path))
    assert len(links)==n and all((path.parent/x).resolve()==P/'audits/STAGE_09_A13.md' for x in links)
assert '## Acceptance' in read(P/'audits/STAGE_09_A13.md')

catalog={}
link='planning/audits/STAGE_09_A14.md#acceptance'
for line in read(P/'audits/STAGE_09_A14.md').splitlines():
    if line.startswith('| U-OFF-'):
        k,status,owners,criteria=line.strip('| ').split(' | ')
        assert k not in catalog and status=='Fully specified and planned'
        assert src[k][2] in ' '.join(amendment.split()),k
        assert owners.split()==delivery[k][0] and link in delivery[k][1],k
        assert set(find(task,criteria))==set(owners.split()),k
        for t in owners.split():
            assert (k,t) in edges and link in tests[t],t
        catalog[k]=status
assert set(catalog)=={f'U-OFF-{i:03}' for i in (1,)}
print('A14',Counter(catalog.values()),sum(len(delivery[k][0]) for k in catalog))

assert sum(len(delivery[k][0]) for k in catalog)==3
for path,n in [(P.parent/'shared/REQUIREMENTS_MATRIX.md',1)]+[(A/'phases'/f'PHASE_{i:02}.md',n) for i,n in ((8,2),(21,1))]:
    links=find(r'\[Discovery cases\]\((.*?)#acceptance\)',read(path))
    assert len(links)==n and all((path.parent/x).resolve()==P/'audits/STAGE_09_A14.md' for x in links)
assert '## Acceptance' in read(P/'audits/STAGE_09_A14.md')

# A15 planning cases, source profiles, phase bindings and launch reconciliation
audit15=read(P/'audits/STAGE_09_A15.md')
ids15=[f'U-OFF-{i:03}' for i in (2,3,9,4,5,6,7,8)]+[f'OFF-S-{i:03}' for i in range(1,10)]+[f'OFF-P-{i:03}' for i in range(1,52)]
assert find(r'^## Check (\d+) ',audit15)==list(map(str,range(1,16)))
cases15=find(r'^\| ((?:U-OFF|OFF-[SP])-\d{3}) \| Fully specified and planned \| ([^|]+) \| (.+) \|$',audit15)
assert [k for k,_,_ in cases15]==ids15
classes={}
link15='planning/audits/STAGE_09_A15.md#acceptance'
for k,ts,note in cases15:
    assert ts.split()==delivery[k][0] and link15 in delivery[k][1],k
    assert all((k,t) in edges and link15 in tests[t] for t in ts.split()),k
    if not k.startswith('OFF-P'): continue
    (profile,num),=find(r'\]\(\.\./research/([A-Z_0-9]+\.md)#L(\d+)\)',note)
    assert read(R/profile).splitlines()[int(num)-1].lstrip('# ').startswith(k+' '),k
    row,=[x for x in read(R/'OFFICIAL_PROVIDER_MATRIX.md').splitlines() if re.match(r'^\| \[?'+k,x)]
    cls=row.split('|')[3].strip()
    assert ' · '+cls+'.' in note and len(row.split('|'))>=9,k
    assert ('P23-C' in ts)==(k!='OFF-P-014') and all(t in ts for t in ('P08-B','P08-C'))
    classes[k]=cls.split()[0]
assert 'migration only' in audit15 and delivery['OFF-P-014'][0]==['P08-B','P08-C']
assert {k for k,v in classes.items() if v=='Partial'}=={'OFF-P-002','OFF-P-004','OFF-P-045'}
assert Counter(v for k,v in classes.items() if k!='OFF-P-014')=={'External':47,'Partial':3}
for f in [D/'shared/REQUIREMENTS_MATRIX.md',*sorted((A/'phases').glob('PHASE_*.md'))]:
    for path in find(r'\[A15 cases\]\((.*?)#acceptance\)',read(f)):
        assert (f.parent/path).resolve()==P/'audits/STAGE_09_A15.md'
print('A15',len(cases15),sum(len(delivery[k][0]) for k in ids15),'50 active, 1 migration')

# A16 individual acceptance cases and actual phase links
audit16=read(P/'audits/STAGE_09_A16.md')
schedule16=read(P/'audits/STAGE_09_BATCHES.md').split('## Checkpoint 16')[1].split('## Checkpoint 17')[0]
groups16=re.split(r'^## Check (\d+) ',audit16,flags=re.M)
assert groups16[1::2]==list(map(str,range(1,16)))
ids16=set()
tasks16=set()
notes16=set()
for i,body in enumerate(groups16[2::2],1):
    (prefix,ranges),=find(r'^'+str(i)+r'\. (U-[A-Z]+-)(\S+)',schedule16)
    wanted=[prefix+str(n).zfill(3) for part in ranges.split(',') for n in range(int(part[:3]),int(part[-3:])+1)]
    entries=find(r'^\| (U-\w+-\d+) \| Fully specified and planned \| ([^|]+) \| ([^|]+) \|$',body)
    assert [k for k,_,_ in entries]==wanted,i
    for k,owners,note in entries:
        assert k not in ids16 and note not in notes16 and owners.split()==delivery[k][0],k
        ids16.add(k)
        notes16.add(note)
        for t in owners.split():
            assert (k,t) in edges and 'STAGE_09_A16.md#acceptance' in tests[t],t
            tasks16.add(t)
        assert 'STAGE_09_A16.md#acceptance' in delivery[k][1],k
assert len(ids16)==70 and ids16=={k for k in src if re.match('U-(RDR|DLD|LIB|UPD|STA|INC|SYN|MIG)-',k)}
for path in find(r'\]\(([^)]+)\)',audit16):
    assert (P/'audits'/path.split('#')[0]).is_file(),path
for f in [D/'shared/REQUIREMENTS_MATRIX.md',*sorted((A/'phases').glob('PHASE_*.md'))]:
    links=find(r'\[A16 cases\]\((.*?)#acceptance\)',read(f))
    assert len(links)==(70 if f.name=='REQUIREMENTS_MATRIX.md' else sum(t[1:3]==f.stem[-2:] for t in tasks16)),f
    assert all((f.parent/x).resolve()==P/'audits/STAGE_09_A16.md' for x in links)
print('A16',len(ids16),sum(len(delivery[k][0]) for k in ids16),len(tasks16),len({t[1:3] for t in tasks16}))

# A17 consolidated decisions and phase workflow
final=read(P/'audits/STAGE_09_A17.md')
assert find(r'^## Check (\d+) ',final)==[str(i) for i in range(1,16)]
assert find(r'^### \[Phase (\d+)\]',final)==list(deps)
decisions={}
for i in range(2,18):
    file=P/'audits'/('STAGE_09_READINESS.md' if i==2 else f'STAGE_09_A{i:02}.md')
    for n,line in enumerate(read(file).splitlines(),1):
        k=line.strip('| ').split(' | ')[0]
        if k not in src or (i==2 and k not in ['U-IDN-001','U-IDN-002','U-IDN-003']):continue
        if i<17:assert 'Fully specified and planned' in line,k
        else:assert line.split(' | ')[1].split()==delivery[k][0],k
        assert k not in decisions,k
        decisions[k]=[f'{file.name}#L{n}','Fully specified and planned',line.split(' | ')[-1].rstrip(' |'),'Unimplemented / unverified']
assert decisions.keys()==src.keys(),src.keys()-decisions.keys()
coverage=[rows[0]+['Verdict source','Planning','Case and limitations','Android']]+[row+decisions[row[0]] for row in rows[1:]]
for q,dep in deps.items():
    assert all(x<q for x in find(r'\d\d',dep)),q
    brief=read(A/f'phases/PHASE_{q}.md')
    for section in ['Prerequisites','File scope','Ordered tasks','Verification commands','Interruption recovery']:
        assert brief.count('## '+section)==1,(q,section)
    assert f'Run all of Phase {q} in one chat.' in brief,q
    assert not re.search(r'Implementation Model Recommendation|MODEL_RECOMMENDATIONS|GPT-|Astra |Sol (Medium|High|Max)',brief),q
path=out.with_name('STAGE_09_COVERAGE.csv')
if '--generate' in sys.argv:
    with path.open('w',encoding='utf8',newline='') as h:csv.writer(h).writerows(coverage)
with path.open(encoding='utf8',newline='') as h:assert list(csv.reader(h))==coverage
print('A17',len(decisions),'requirements',len(deps),'whole phases',len(tests),'internal tasks')

import sqlite3
ddl=re.findall(r'```sql\n(.*?)```',read(A/'STORAGE.md'),re.S)
assert len(ddl)==12
for chain in [(0,2,3,4,5,8,9,10,11),(1,6),(7,)]:
    db=sqlite3.connect(':memory:')
    db.execute('pragma foreign_keys=ON')
    for i in chain:
        db.executescript(ddl[i])
        names={x[0] for x in db.execute("select name from sqlite_master where type='table'")}
        for table in names:
            for fk in db.execute(f'pragma foreign_key_list("{table}")'):
                assert fk[2] in names,(i,table,fk)
            db.execute(f'EXPLAIN DELETE FROM "{table}"')
        assert db.execute('pragma integrity_check').fetchall()==[('ok',)]
    print('Host DDL',chain,len(names))
    db.close()

assert (sum(len(delivery[k][0]) for k in ids16),len(tasks16),len({t[1:3] for t in tasks16}))==(181,44,18)
assert sum(v[0].startswith('STAGE_09_A17.md') for v in decisions.values())==33
for q in deps:
    brief=read(A/f'phases/PHASE_{q}.md')
    assert find(r'^### (P\d\d-.) ',brief)==sorted(t for t in tests if t[1:3]==q),q
