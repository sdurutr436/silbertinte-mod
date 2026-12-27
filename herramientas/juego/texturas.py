# Hoja de texturas de bloque ampliadas (repetidas 2x2) con su numero de tonos y su contraste entre pixeles vecinos; al final, referencias de Minecraft
import sys, glob, os
from PIL import Image, ImageDraw
sal, van = sys.argv[1], sys.argv[2]
def lum(p): return .3 * p[0] + .59 * p[1] + .11 * p[2]
def medir(i):
    px = i.load(); w, h = i.size; d = []; t = set()
    for y in range(h):
        for x in range(w):
            if px[x, y][3] < 128: continue
            t.add(px[x, y][:3])
            for a, b in ((x + 1, y), (x, y + 1)):
                if a < w and b < h and px[a, b][3] >= 128: d.append(abs(lum(px[x, y]) - lum(px[a, b])))
    return len(t), sum(d) / max(1, len(d))
fs = sorted(f for r in sys.argv[3:] for f in glob.glob(r + "/src/main/resources/assets/silbertinte/textures/block/*.png")) + [f"{van}/{n}.png" for n in ("stone", "dirt", "grass_block_top", "oak_planks", "oak_log", "oak_leaves", "copper_block", "stone_bricks", "deepslate_bricks")]
C = 11; L = 100
h = Image.new("RGB", (C * L, -(-len(fs) // C) * (L + 24)), (40, 40, 48)); d = ImageDraw.Draw(h)
for n, f in enumerate(fs):
    i = Image.open(f).convert("RGBA").crop((0, 0, 16, 16)) if Image.open(f).size[0] == 16 else Image.open(f).convert("RGBA").resize((16, 16), 0)
    m = Image.new("RGBA", (32, 32)); [m.paste(i, (a, b)) for a in (0, 16) for b in (0, 16)]
    m = m.resize((96, 96), 0); x, y = n % C * L, n // C * (L + 24); h.paste(m, (x + 2, y + 2), m); t, c = medir(i)
    nom = os.path.basename(f)[:-4]; d.text((x + 2, y + 98), nom[:16], fill="white"); d.text((x + 2, y + 109), f"{t} tonos {c:.0f}", fill="red" if c > 14 else "lightgreen")
h.save(sal); print(h.size)
