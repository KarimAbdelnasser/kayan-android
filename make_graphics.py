from PIL import Image, ImageDraw, ImageFont
import glob, os

FONTS = 'app/src/main/assets/fonts/'
fraunces600 = FONTS + 'fraunces-600.ttf'
inter400 = FONTS + 'inter-400.ttf'
inter600 = FONTS + 'inter-600.ttf'
INK = (20, 18, 15)
PAPER = (241, 235, 225)
ACCENT = (208, 69, 31)
SOFT = (85, 80, 74)

os.makedirs('docs/play/graphics/en', exist_ok=True)
os.makedirs('docs/play/graphics/ar', exist_ok=True)
os.makedirs('docs/play/graphics/evidence', exist_ok=True)

# ---------- 512 icon: full-bleed ink square, cream serif K ----------
S = 512
icon = Image.new('RGBA', (S, S), INK + (255,))
d = ImageDraw.Draw(icon)
size = 460
f = ImageFont.truetype(fraunces600, size)
while True:
    bbox = d.textbbox((0, 0), 'K', font=f)
    h = bbox[3] - bbox[1]
    if h <= int(S * 0.62):
        break
    size -= 4
    f = ImageFont.truetype(fraunces600, size)
bbox = d.textbbox((0, 0), 'K', font=f)
w = bbox[2] - bbox[0]
h = bbox[3] - bbox[1]
d.text(((S - w) / 2 - bbox[0], (S - h) / 2 - bbox[1]), 'K', font=f, fill=PAPER + (255,))
icon.save('docs/play/graphics/icon-512.png')
print('icon', icon.size, icon.mode, os.path.getsize('docs/play/graphics/icon-512.png'))

# ---------- 1024x500 feature graphic ----------
W, H = 1024, 500
photo = Image.open('app/src/main/assets/img/kayan-01-headphones.webp').convert('RGB')
scale = W / photo.width
pw, ph = int(photo.width * scale), int(photo.height * scale)
photo = photo.resize((pw, ph), Image.LANCZOS)
top = max(0, (ph - H) // 2 - 60)
photo = photo.crop((0, top, W, top + H)).resize((W, H), Image.LANCZOS)
fg = photo.copy()

veil = Image.new('RGBA', (W, H), (0, 0, 0, 0))
vd = ImageDraw.Draw(veil)
solid = 730
for x in range(W):
    if x <= solid - 210:
        a = 255
    elif x >= solid:
        a = 0
    else:
        a = int(255 * (solid - x) / 210)
    vd.line([(x, 0), (x, H)], fill=PAPER + (a,))
fg = Image.alpha_composite(fg.convert('RGBA'), veil).convert('RGB')
d = ImageDraw.Draw(fg)
fmark = ImageFont.truetype(fraunces600, 78)
tag = ImageFont.truetype(inter400, 25)
kicker = ImageFont.truetype(inter600, 19)
x0, y0 = 92, 150
cx = x0
for ch in 'KAYAN':
    d.text((cx, y0), ch, font=fmark, fill=INK)
    cx += d.textlength(ch, font=fmark) + 14
d.rectangle([x0, y0 + 104, x0 + 72, y0 + 108], fill=ACCENT)
d.text((x0, y0 + 136), 'Everyday objects, chosen well', font=tag, fill=SOFT)
d.text((x0, y0 - 42), 'BENI SUEF  \u00b7  EGYPT', font=kicker, fill=ACCENT)
fg.save('docs/play/graphics/feature-graphic-1024x500.png')
print('feature', fg.size, os.path.getsize('docs/play/graphics/feature-graphic-1024x500.png'))

# ---------- screenshots: 24-bit PNG, no alpha ----------
for lang in ('en', 'ar'):
    for src in sorted(glob.glob('app/build/shots/play/%s/*.png' % lang)):
        im = Image.open(src).convert('RGB')
        assert im.size == (1080, 1920), im.size
        out = 'docs/play/graphics/%s/%s' % (lang, os.path.basename(src))
        im.save(out, optimize=True)
        print(out, im.size, im.mode, round(os.path.getsize(out) / 1024), 'KB')

im = Image.open('app/build/shots/play/evidence/account-delete-confirm.png').convert('RGB')
im.save('docs/play/graphics/evidence/account-delete-confirm.png', optimize=True)
print('evidence', im.size, round(os.path.getsize('docs/play/graphics/evidence/account-delete-confirm.png') / 1024), 'KB')
