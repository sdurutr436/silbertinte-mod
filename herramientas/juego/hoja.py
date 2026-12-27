# hoja.py salida.png ancho_columnas foto1 foto2 ...  -> hoja de contactos con nombre
import sys
from PIL import Image, ImageDraw
sal, col, fs = sys.argv[1], int(sys.argv[2]), sys.argv[3:]
W, H = 1440 // col, 810 // col
h = Image.new("RGB", (W * col, H * -(-len(fs) // col)))
d = ImageDraw.Draw(h)
for i, f in enumerate(fs):
    x, y = i % col * W, i // col * H
    h.paste(Image.open(f).convert("RGB").resize((W, H)), (x, y)); d.text((x + 6, y + 6), f.replace("\\", "/").split("/")[-1][:-4], fill="yellow", stroke_width=2, stroke_fill="black")
h.save(sal)
