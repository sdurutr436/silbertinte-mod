"""Ayudas para modelos hechos con cajas y texturas de 16x16 (tuberias y piezas de cobre)."""
from PIL import Image, ImageDraw
from base import *

DIRS = ["north", "south", "east", "west", "up", "down"]
DESDE_NORTE = {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}
# cobre: brillo, medio, sombra y junta
CLARO, MEDIO, OSCURO, JUNTA = rgb("DC8E54"), rgb("C8743C"), rgb("A45C32"), rgb("844A2C")


def px(img, x, y, c, a=255):
    img.putpixel((x, y), tuple(c[:3]) + (a,))


def liso(c, a=255):
    return Image.new("RGBA", (16, 16), tuple(c) + (a,))


def bisel(img, x1, y1, x2, y2, claro=CLARO, oscuro=OSCURO, a=255):
    """Arista de luz arriba y a la izquierda, de sombra abajo y a la derecha."""
    d = ImageDraw.Draw(img)
    d.line([(x1, y2), (x2, y2), (x2, y1)], fill=tuple(oscuro) + (a,))
    d.line([(x1, y2 - 1), (x1, y1), (x2 - 1, y1)], fill=tuple(claro) + (a,))


PATINA = rgb("7FAF99"), rgb("5C9080")  # el verdin del cobre mojado


def toca(img, puntos, c, k=1.):
    """Mezcla un color sobre pixeles sueltos, puestos a mano: desgaste, verdin u hollin."""
    for x, y in puntos:
        px(img, x, y, mezcla(img.getpixel((x, y))[:3], c, k), img.getpixel((x, y))[3])
    return img


def remaches(img, puntos):
    """Cabeza clara y su sombra debajo."""
    for x, y in puntos:
        c = img.getpixel((x, y))[:3]
        px(img, x, y, mezcla(c, (255, 244, 224), .42))
        if y < 15: px(img, x, y + 1, mezcla(c, (18, 16, 38), .3))
    return img


def verdin(img, gotas):
    """Verdin que baja desde una junta: {(x, y): largo}. Arriba cuajado, abajo un rastro."""
    for (x, y), n in gotas.items():
        for i in range(n):
            if y + i < 16: toca(img, [(x, y + i)], PATINA[i % 2 if n > 2 else 0], .8 - .5 * i / n)
    return img


def cara(tex, uv, **mas):
    return {"texture": f"#{tex}", "uv": uv, **mas}


def auto_uv(c, a, b):
    """uv segun la posicion, como la de vanilla."""
    (x1, y1, z1), (x2, y2, z2) = a, b
    return {"north": [16 - x2, 16 - y2, 16 - x1, 16 - y1], "south": [x1, 16 - y2, x2, 16 - y1], "west": [z1, 16 - y2, z2, 16 - y1],
            "east": [16 - z2, 16 - y2, 16 - z1, 16 - y1], "up": [x1, z1, x2, z2], "down": [x1, 16 - z2, x2, 16 - z1]}[c]


def caja(a, b, tex, caras=DIRS, **mas):
    return {"from": a, "to": b, "faces": {c: cara(tex, auto_uv(c, a, b), **mas) for c in caras}}


def modelo(nombre, elementos, texturas, **mas):
    t = {k: (v if isinstance(v, dict) else f"{ID}:block/{v}") for k, v in texturas.items()}
    t.setdefault("particle", next(iter(t.values())))
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"parent": "minecraft:block/block", **mas, "textures": t, "elements": elementos})
