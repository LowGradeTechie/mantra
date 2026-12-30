"""Rebuild the lab artwork entirely in memory. Check mode never updates sources."""
import argparse
import hashlib
import io
import json
import math
import xml.etree.ElementTree as ET
from pathlib import Path

import uharfbuzz as hb
from PIL import Image, ImageDraw, PngImagePlugin
from fontTools.ttLib import TTFont
from fontTools.varLib.instancer import instantiateVariableFont
from fontTools.pens.svgPathPen import SVGPathPen
from fontTools.pens.transformPen import TransformPen
from fontTools.pens.recordingPen import RecordingPen
from fontTools.svgLib.path import parse_path

p = argparse.ArgumentParser()
p.add_argument('--input-dir', type=Path, required=True)
p.add_argument('--evidence-dir', type=Path, required=True)
mode = p.add_mutually_exclusive_group(required=True)
mode.add_argument('--write', action='store_true')
mode.add_argument('--check', action='store_true')
args = p.parse_args()
root = Path(__file__).resolve().parents[4]
brand = root/'docs/shared/branding'
prod = brand/'production'
app = root/'platforms/android/app/src/main/res'
ui = root/'platforms/android/ui-android/src/main'
outputs = {}


def digest(data):
    return hashlib.sha256(data).hexdigest()


def emit(path, data):
    outputs[path] = data.encode() if isinstance(data, str) else data


inputs = [args.input_dir/'InterTight[wght].ttf', args.input_dir/'OFL.txt', brand/'mantra-mark.svg']
hashes = {f.name: digest(f.read_bytes()) for f in inputs}
if list(hashes.values()) != [
    'b81b73dcb64df3c230cabade7df6c5773bf863233f24c9ee51087519f1f88b6f',
    '50240ab035cf1b6b3307940235481d515c4b6de3ab1fa843dbe59e7892cb9d58',
    '7a0302f59226b7a72fc8ac93da8baf08600803ec23959631ae253d428f30efb2']:
    raise ValueError('Unqualified publisher input or master')
emit(ui/'assets/notices/inter-tight-ofl.txt', inputs[1].read_bytes())
faces = {}
for weight in (400, 700):
    font = instantiateVariableFont(TTFont(inputs[0], recalcTimestamp=False), {'wght': weight})
    names = font['name']
    if weight == 700:
        for record in names.names:
            label = {1:'Mantra Display', 2:'Bold', 3:'3.004;MantraDisplay-Bold',
                     4:'Mantra Display Bold', 6:'MantraDisplay-Bold', 16:'Mantra Display',
                     17:'Bold', 25:'MantraDisplay'}.get(record.nameID)
            if label:
                record.string = label.encode(record.getEncoding())
        font['head'].macStyle |= 1
        font['OS/2'].fsSelection = (font['OS/2'].fsSelection & ~64) | 32
    buf = io.BytesIO()
    font.save(buf)
    faces[weight] = font, hb.Font(hb.Face(buf.getvalue()))
emit(ui/'res/font/mantra_display_bold.ttf', buf.getvalue())
samples = 'Mantra Stories without boundaries. Việt Ελληνικά Русский é'
assert all(ord(c) in font.getBestCmap() for c in samples)
assert '3.004' in names.getDebugName(5)


def outline(text, x, y, size, color, center=False):
    tt, face = faces[700 if size == 34 else 400]
    b = hb.Buffer()
    b.add_str(text)
    b.guess_segment_properties()
    hb.shape(face, b)
    scale = size / face.face.upem
    track = -0.03 * size if size == 34 else 0
    if center:
        x -= (sum(g.x_advance * scale + track for g in b.glyph_positions) - track) / 2
    glyphs = tt.getGlyphSet()
    pen = SVGPathPen(glyphs, ntos=lambda n: str(round(n, 4)))
    for info, pos in zip(b.glyph_infos, b.glyph_positions):
        assert info.codepoint
        transform = (scale, 0, 0, -scale, x + scale*pos.x_offset, y - scale*pos.y_offset)
        glyphs[tt.getGlyphName(info.codepoint)].draw(TransformPen(pen, transform))
        x += scale*pos.x_advance + track
    return f'<path fill="{color}" d="{pen.getCommands()}"/>'


paths = [el.attrib['d'] for el in ET.parse(inputs[2]).getroot().findall('{*}path')]
polys = []
for d in paths:
    pen = RecordingPen()
    parse_path(d, pen)
    points = []
    for op, pts in pen.value:
        if op == 'qCurveTo':
            a, b, c = points[-1], *pts
            for i in range(1, 33):
                t = i/32
                points.append(tuple((1-t)**2*u + 2*t*(1-t)*v + t*t*w for u,v,w in zip(a,b,c)))
        else:
            points.extend(pts)
    polys.append(points)
xs, ys = zip(*sum(polys, []))
assert (min(xs), max(xs), min(ys), max(ys)) == (6,58,15,50)
radius = max(math.hypot(x-32,y-32.5) for x,y in zip(xs,ys))
assert radius <= 31.35
dark = ['#FDFDFD','#FF8294']


def svg(w,h,body):
    return f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {w} {h}">{body}</svg>\n'


def vector(size, body):
    return (f'<vector xmlns:android="http://schemas.android.com/apk/res/android" '
            f'android:width="{size}dp" android:height="{size}dp" '
            f'android:viewportWidth="{size}" android:viewportHeight="{size}">{body}</vector>\n')


for variant, inks, secondary in [('light',['#12121A','#B91C3A'],'#4A4857'),
                                  ('dark',dark,'#BBB8C4'), ('mono',['#12121A']*2,'#12121A')]:
    mark = ''.join(f'<path fill="{c}" d="{d}"/>' for c,d in zip(inks,paths))
    word = outline('Mantra',72,43,34,inks[0])
    tag = outline('Stories without boundaries.',72,62,12,secondary)
    stack = (f'<g transform="translate(32 0)">{mark}</g>' +
             outline('Mantra',64,90,34,inks[0],True) +
             outline('Stories without',64,112,12,secondary,True) +
             outline('boundaries.',64,127,12,secondary,True))
    for kind,w,h,data in [('mark',64,64,mark), ('wordmark',224,64,mark+word),
                          ('tagline-lockup',224,80,mark+word+tag), ('stacked-lockup',128,136,stack)]:
        emit(prod/f'{kind}-{variant}.svg',svg(w,h,data))

for name, inks in [('foreground',dark),('mono',['#000000']*2)]:
    body = ''.join(f'<path android:fillColor="{c}" android:pathData="{d}"/>' for c,d in zip(inks,paths))
    emit(app/f'drawable/ic_mantra_{name}.xml', vector(108,
        f'<group android:translateX="22" android:translateY="21.5">{body}</group>'))


def raster(size, rounded=False, proof=False):
    n = size*8
    base = '#0A0A0C'
    image = Image.new('RGBA',(n,n),base if size == 512 else (0,0,0,0))
    draw = ImageDraw.Draw(image)
    if size == 512:
        scale = 290*8/52
    elif proof:
        scale = n/64
    else:
        unit = n/48
        draw.rounded_rectangle((2*unit,2*unit,n-2*unit-1,n-2*unit-1),
                               radius=(22 if rounded else 10)*unit, fill=base)
        scale = .58*unit
    for poly,ink in zip(polys,dark if size != 16 else ['white']*2):
        draw.polygon([(n/2+(x-32)*scale,n/2+(y-32.5)*scale) for x,y in poly],fill=ink)
    small = image.resize((size,size),Image.Resampling.BOX if rounded else Image.Resampling.LANCZOS)
    buf = io.BytesIO()
    meta = PngImagePlugin.PngInfo()
    meta.add(b'sRGB',b'\0')
    small.save(buf,'PNG',pnginfo=meta)
    return buf.getvalue()


emit(prod/'store-icon-512.png',raster(512))
assert len(outputs[prod/'store-icon-512.png']) <= 1024**2
for suffix in ('','_round'):
    for density,size in zip(('mdpi','hdpi','xhdpi','xxhdpi','xxxhdpi'),(48,72,96,144,192)):
        emit(app/f'mipmap-{density}/ic_launcher{suffix}.png',raster(size,bool(suffix)))
    for api in (26,33):
        mono = '<monochrome android:drawable="@drawable/ic_mantra_mono"/>' if api == 33 else ''
        emit(app/f'mipmap-anydpi-v{api}/ic_launcher{suffix}.xml',
             '<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">'
             '<background android:drawable="@color/launcher_base"/>'
             f'<foreground android:drawable="@drawable/ic_mantra_foreground"/>{mono}</adaptive-icon>\n')

icons = dict(
    book_open='M12 6Q7 3 3 5V19Q7 17 12 20Q17 17 21 19V5Q17 3 12 6V20',
    book_spine='M6 20V5Q6 3 8 3H18V21H8Q4 19 8 17H18M10 4V16',
    bookmark='M6 3H18V21L12 16L6 21Z', menu='M3 6H21M3 12H16M3 18H21',
    back='M11 4L3 12L11 20M3 12H21', filter='M3 5H21L14 13V19L10 21V13Z',
    search='M17 10A7 7 0 1 1 3 10A7 7 0 1 1 17 10M15 15L21 21',
    download='M12 3V15M6 10L12 16L18 10M3 17V21H21V17',
    source='M3 7L12 3L21 7L12 11ZM3 12L12 16L21 12M3 17L12 21L21 17',
    sort='M3 5H15M3 11H11M3 17H8M18 4V20M14 16L18 20L22 16',
    check='M4 12L10 18L21 5', status='M4 20V12M12 20V4M20 20V8',
    clock='M21 12A9 9 0 1 1 3 12A9 9 0 1 1 21 12M12 6V12L16 14',
    shield='M12 3L21 6Q21 17 12 21Q3 17 3 6Z',
    more='M5 11V13M12 11V13M19 11V13', storage='M3 4H21V20H3ZM3 12H21M7 8H9M7 16H9',
    heart='M12 21L4 13C-2 6 7 0 12 7C17 0 26 6 20 13Z',
    star='M12 2L15 9L22 10L17 15L18 22L12 18L6 22L7 15L2 10L9 9Z')
for name,d in icons.items():
    emit(prod/f'icons/{name}.svg',svg(24,24,
         f'<path fill="none" stroke="#12121A" stroke-width="2" stroke-linejoin="round" stroke-linecap="round" d="{d}"/>'))
    emit(ui/f'res/drawable/ic_{name}.xml',vector(24,
         '<path android:strokeColor="#12121A" android:strokeWidth="2" android:strokeLineJoin="round" '
         f'android:strokeLineCap="round" android:pathData="{d}"/>'))

receipt = dict(source='https://github.com/google/fonts/tree/fac60545cc0de9d4eff6eb5b1ab88bcdfc9ecc69/ofl/intertight',
               inputs=hashes, approval=None, status='Lab only, publisher clearance pending',
               font='Inter Tight 3.004 static 700 renamed Mantra Display Bold', license='OFL-1.1',
               copyright=names.getDebugName(0), samples=samples, glyphs=len(font.getBestCmap()),
               tools=Path(__file__).with_name('requirements.txt').read_text().splitlines(),
               color='sRGB', radius=radius, store='512x512, 290px ink',
               files={f.relative_to(root).as_posix():dict(bytes=len(data),sha256=digest(data))
                      for f,data in outputs.items()})
emit(prod/'asset-manifest.json',json.dumps(receipt,indent=2,sort_keys=True)+'\n')
for f,data in outputs.items():
    if args.write:
        f.parent.mkdir(parents=True,exist_ok=True)
        f.write_bytes(data)
    elif not f.exists() or f.read_bytes()!=data:
        raise ValueError(f'Asset mismatch: {f}')
args.evidence_dir.mkdir(parents=True,exist_ok=True)
for size in (16,20):
    (args.evidence_dir/f'mark-{size}.png').write_bytes(raster(size,proof=True))
(args.evidence_dir/'receipt.json').write_bytes(outputs[prod/'asset-manifest.json'])



def luminance(rgb):
    channels = [int(rgb[i:i+2],16)/255 for i in (1,3,5)]
    return sum(k*(v/12.92 if v<=.04045 else ((v+.055)/1.055)**2.4)
               for v,k in zip(channels,(.2126,.7152,.0722)))


def contrast(a,b):
    low,high = sorted((luminance(a),luminance(b)))
    return (high+.05)/(low+.05)


ratios = {}
for theme in ['values','values-night']:
    palette = {el.get('name'):el.text for el in ET.parse(ui/f'res/{theme}/colors.xml').getroot()}
    for surface in ['surface_page','surface_panel','surface_raised','selection_bg']:
        for role in ['text_primary','text_secondary','text_quiet','accent_ink','outline_control','focus_ring']:
            score = contrast(palette[role],palette[surface])
            assert score >= (3 if role in ['outline_control','focus_ring'] else 4.5), (surface,role,score)
            ratios[f'{theme}/{role}/{surface}'] = round(score,3)
    for surface in ['accent_fill','accent_pressed']:
        assert contrast(palette['accent_onfill'],palette[surface])>=4.5
(args.evidence_dir/'contrast.json').write_text(json.dumps(ratios,indent=2))

# Each launcher mask must contain the 66 dp safe disk. Check the ink separately
# against the inscribed disk and the 44 dp legacy base, including its corners.
assert radius < 33 and radius*.58 < 22
for size in [16,20]:
    image = Image.open(args.evidence_dir/f'mark-{size}.png')
    pixels = {(x,y) for y in range(size) for x in range(size) if image.getpixel((x,y))[3]>=128}
    parts = []
    while pixels:
        stack = [pixels.pop()]
        count = 0
        while stack:
            x,y = stack.pop()
            count += 1
            for point in ((x-1,y),(x+1,y),(x,y-1),(x,y+1)):
                if point in pixels:
                    pixels.remove(point)
                    stack.append(point)
        parts.append(count)
    assert len(parts)==2 and min(parts)>=8, (size,parts)

print(len(outputs),'assets verified',radius,len(buf.getvalue()))
