"""Alchemie: tinteros, Dekanter, cristales, esquirlas, etiquetas de esencia."""
import math
import random
from PIL import Image, ImageDraw
from base import *

NOMBRES = {"silber": ("Silber", "plata", "silver"), "feuer": ("Feuer", "fuego", "fire"), "wasser": ("Wasser", "agua", "water"),
           "erde": ("Erde", "tierra", "earth"), "wind": ("Wind", "viento", "wind"), "licht": ("Licht", "luz", "light"),
           "ordnung": ("Ordnung", "orden", "order"), "zerfall": ("Zerfall", "descomposición", "decay"), "blitz": ("Blitz", "rayo", "lightning"),
           "frost": ("Frost", "hielo", "frost"), "metall": ("Metall", "metal", "metal"), "leben": ("Leben", "vida", "life"),
           "leere": ("Leere", "vacío", "void"), "zeit": ("Zeit", "tiempo", "time")}
BORDE = (24, 22, 42)

# --- Tinteros: mismo frasco, liquido del elemento y un emblema propio arriba a la derecha ---
FRASCO = ["................",
          "................",
          "....kkkk........",
          "....kKck........",
          "...oooooo.......",
          "....ogbo........",
          "...ogbbbo.......",
          "..ogbbbbbo......",
          ".oqqqqqqqqo.....",
          ".oLwllllddo.....",
          ".oLwlllllDo.....",
          ".oLllllllDo.....",
          ".odllllldDo.....",
          "..oddddDDo......",
          "...oooooo.......",
          "................"]
EMBLEMAS = {
    "silber": ["..#..", "..#..", "##.##", "..#..", "..#.."],   # destello
    "feuer": ["..#..", ".##..", ".###.", "##.##", ".###."],     # llama
    "wasser": ["..#..", "..#..", ".###.", "#.###", ".###."],    # gota
    "erde": [".....", "..##.", ".####", "##.##", "#####"],      # guijarros
    "wind": [".###.", "....#", "####.", ".....", "###.."],      # rafaga
    "licht": ["#.#.#", ".###.", "##.##", ".###.", "#.#.#"],     # sol
    "ordnung": ["..#..", ".#.#.", "#.#.#", ".#.#.", "..#.."],   # rombo
    "zerfall": [".###.", "#.#.#", "#####", ".###.", ".#.#."],   # calavera
    "blitz": ["...##", "..##.", ".####", "..##.", ".#..."],     # rayo
    "frost": ["..#..", "#.#.#", ".###.", "#.#.#", "..#.."],   # copo
    "metall": [".....", ".###.", "#####", "#####", "....."],    # lingote
    "leben": ["...##", "..###", ".##.#", ".###.", "#...."],     # hoja
    "leere": [".###.", "#...#", "#...#", "#...#", ".###."],     # aro
    "zeit": ["#####", ".###.", "..#..", ".#.#.", "#####"],      # reloj
}
VIDRIO = {"o": BORDE, "g": (235, 248, 255), "b": (150, 180, 205, 150), "k": (110, 76, 48), "K": (178, 132, 86), "c": (140, 100, 64)}


def frasco(elemento=None, color=None):
    pal = dict(VIDRIO)
    if elemento or color:
        r = rampa(color or ELEMENTOS[elemento])
        pal.update({"D": r[0], "d": r[1], "l": r[2], "L": r[3], "w": r[4], "q": r[3]})
    else:
        pal.update({c: (150, 180, 205, 110) for c in "qldL"})
        pal.update({"D": (110, 135, 165, 170), "w": (240, 250, 255)})
    img = dibujo(FRASCO, pal)
    if elemento:
        claro = rgb(ELEMENTOS[elemento])
        if sum(claro) < 260:  # los colores oscuros se aclaran para que el emblema se lea
            claro = mezcla(claro, (255, 255, 255), .45)
        puntos = [(10 + x, 1 + y) for y, f in enumerate(EMBLEMAS[elemento]) for x, c in enumerate(f) if c == "#"]
        for x, y in puntos:
            for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                if 0 <= x + dx < 16 and 0 <= y + dy < 16:
                    img.putpixel((x + dx, y + dy), BORDE + (255,))
        for x, y in puntos:
            img.putpixel((x, y), claro + (255,))
    return img


# --- Cristales y esquirlas: poligonos sombreados (luz arriba a la izquierda) ---
def gema(poligonos, color):
    r = rampa(color)
    img = Image.new("RGBA", (16, 16))
    for pol in poligonos:
        m = Image.new("1", (16, 16))
        ImageDraw.Draw(m).polygon(pol, fill=1, outline=1)
        dentro = {(x, y) for x in range(16) for y in range(16) if m.getpixel((x, y))}
        for x, y in dentro:
            fila = [a for a, b in dentro if b == y]
            t = (x - min(fila)) / max(1, max(fila) - min(fila))
            tono = r[4] if t < .3 else r[3] if t < .55 else r[2] if t < .8 else r[1]
            if any(p not in dentro for p in ((x - 1, y), (x + 1, y), (x, y - 1))):
                tono = r[0]
            img.putpixel((x, y), tono + (255,))
    return img


RACIMOS = {
    "feuer": [[(2, 15), (1, 9), (4, 11), (3, 6), (6, 15)], [(5, 15), (6, 8), (10, 1), (9, 7), (11, 15)], [(10, 15), (11, 10), (14, 5), (13, 11), (14, 15)]],  # llamas
    "wasser": [[(4, 7), (7, 12), (6, 15), (2, 15), (1, 12)], [(10, 2), (13, 9), (13, 14), (11, 15), (8, 15), (7, 12), (7, 8)], [(13, 10), (15, 13), (14, 15), (11, 15)]],  # gotas
    "erde": [[(1, 15), (1, 10), (3, 8), (6, 9), (6, 15)], [(5, 15), (5, 6), (7, 4), (10, 4), (11, 7), (11, 15)], [(10, 15), (10, 11), (13, 10), (15, 12), (15, 15)]],  # bloques
    "wind": [[(3, 15), (1, 8), (1, 3), (4, 8), (6, 15)], [(6, 15), (7, 8), (12, 1), (10, 8), (9, 15)], [(9, 15), (12, 9), (15, 7), (13, 11), (12, 15)]],  # plumas
    "licht": [[(6, 15), (0, 8), (1, 7), (8, 13)], [(6, 15), (6, 5), (8, 0), (10, 5), (10, 15)], [(9, 15), (8, 13), (14, 7), (15, 8)], [(5, 15), (3, 2), (7, 13)], [(10, 15), (13, 2), (9, 12)]],  # abanico
    "ordnung": [[(1, 15), (1, 9), (3, 7), (5, 9), (5, 15)], [(6, 15), (6, 4), (8, 2), (9, 2), (10, 4), (10, 15)], [(11, 15), (11, 9), (13, 7), (15, 9), (15, 15)]],  # prismas
    "zerfall": [[(2, 15), (3, 10), (1, 6), (4, 8), (6, 10), (6, 15)], [(7, 15), (8, 9), (6, 5), (9, 2), (9, 6), (12, 4), (11, 9), (11, 15)], [(12, 15), (13, 12), (15, 11), (14, 15)], [(12, 2), (14, 1), (13, 3)]],  # astillas rotas
}
ESQUIRLAS = {
    "feuer": [[(4, 14), (3, 9), (6, 10), (8, 4), (12, 1), (11, 8), (8, 13)]],
    "wasser": [[(11, 2), (12, 8), (10, 13), (6, 14), (3, 11), (5, 7)]],
    "erde": [[(4, 5), (9, 3), (13, 6), (12, 11), (7, 13), (3, 10)]],
    "wind": [[(2, 14), (5, 7), (13, 1), (10, 8), (4, 14)]],
    "licht": [[(8, 1), (10, 6), (14, 8), (10, 10), (8, 15), (6, 10), (2, 8), (6, 6)]],
    "ordnung": [[(8, 1), (12, 5), (12, 10), (8, 14), (4, 10), (4, 5)]],
    "zerfall": [[(3, 13), (4, 7), (7, 9), (7, 3), (9, 8), (8, 14)], [(11, 4), (14, 6), (11, 11)]],
}

es, en = {"item.silbertinte.tintero": "Tintero"}, {"item.silbertinte.tintero": "Inkwell"}
textura("item/tintero", frasco())
modelo_objeto("tintero")
for n, c in (("tintero_agua", "3F76E4"), ("tinta_comun", "34303E")):
    textura(f"item/{n}", frasco(color=c))
    modelo_objeto(n)
for e, (n, a, b) in NOMBRES.items():
    textura(f"item/tinta_{e}", frasco(e))
    modelo_objeto(f"tinta_{e}")
    es[f"item.silbertinte.tinta_{e}"] = f"Tinta {n} ({a})"
    en[f"item.silbertinte.tinta_{e}"] = f"{n} Ink ({b})"

for e in PRIMARIOS:
    n, a, b = NOMBRES[e]
    k, s = f"kristall_{e}", f"splitter_{e}"
    textura(f"block/{k}", gema(RACIMOS[e], ELEMENTOS[e]))
    textura(f"item/{s}", gema(ESQUIRLAS[e], ELEMENTOS[e]))
    modelo_objeto(s)
    modelo_objeto(k, textura_=f"{ID}:block/{k}")
    escribir(f"assets/{ID}/models/block/{k}.json", {"parent": "minecraft:block/cross", "textures": {"cross": f"{ID}:block/{k}"}})
    giros = {"down": {"x": 180}, "east": {"x": 90, "y": 90}, "north": {"x": 90}, "south": {"x": 90, "y": 180}, "up": {}, "west": {"x": 90, "y": 270}}
    escribir(f"assets/{ID}/blockstates/{k}.json", {"variants": {f"facing={d}": {"model": f"{ID}:block/{k}", **g} for d, g in giros.items()}})
    escribir(f"data/{ID}/loot_table/blocks/{k}.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [{"type": "minecraft:alternatives", "children": [
        {"type": "minecraft:item", "condition": "minecraft:tool/can_silk_touch", "name": f"{ID}:{k}"},
        {"type": "minecraft:item", "name": f"{ID}:{s}", "modifier": [
            {"type": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": 2, "max": 4}},
            {"type": "minecraft:apply_bonus", "enchantment": "minecraft:fortune", "formula": "minecraft:ore_drops"},
            {"type": "minecraft:explosion_decay"}]}]}]}]})
    es[f"block.silbertinte.{k}"], en[f"block.silbertinte.{k}"] = f"Cristal de {n} ({a})", f"{n} Crystal ({b})"
    es[f"item.silbertinte.{s}"], en[f"item.silbertinte.{s}"] = f"Esquirla de {n} ({a})", f"{n} Shard ({b})"


# --- Dekanter: alambique de 1x1x2 ---
# Modelos por piezas. Frente = norte (z = 0); visto de frente, x alto queda a la izquierda.
# Las coordenadas de la mitad de arriba empiezan en y = 16.
CARAS = ("north", "south", "east", "west", "up", "down")
ATLAS = 128
atlas = Image.new("RGBA", (ATLAS, ATLAS))
_sitios, _cursor = {}, [0, 0, 0]  # x, y, alto de la fila


# Texturas lisas: la forma la da el modelo. Un tono medio, luz arriba, sombra abajo y un solo brillo ancho.
def tonos(color):
    """sombra, medio, luz y brillo, muy cercanos."""
    c = rgb(color)
    return (mezcla(c, (18, 16, 38), .18), c, mezcla(c, (255, 255, 255), .12), mezcla(c, (255, 255, 255), .26))


def metal(color, brillo=True):
    def pintar(w, h):
        sombra, medio, luz, claro = tonos(color)
        img = Image.new("RGBA", (w, h), medio + (255,))
        d = ImageDraw.Draw(img)
        if brillo and w >= 4:  # una banda vertical a un cuarto del ancho
            d.rectangle([w // 4, 0, w // 4 + max(1, w // 5) - 1, h - 1], fill=luz)
        if h > 1:
            d.line([(0, 0), (w - 1, 0)], fill=luz)
        if h > 2:
            d.line([(0, h - 1), (w - 1, h - 1)], fill=sombra)
        if brillo and w >= 4 and h >= 4:
            img.putpixel((w // 4, 1), claro + (255,))
        if brillo and w >= 6 and h >= 5:  # chapa roblonada: costura de remaches junto al borde de abajo
            for x in range(1, w, 3):
                img.putpixel((x, h - 2), claro + (255,))
                img.putpixel((x, h - 1), mezcla(sombra, (18, 16, 38), .15) + (255,))
        return img
    return pintar


def cincho(w, h):
    """La banda de la caldera, con sus remaches."""
    img = metal("A8602F", False)(w, h)
    if w >= 6:
        for x in range(1, w, 3):
            img.putpixel((x, 0), tonos("C8743C")[3] + (255,))
    return img


def mojado(w, h):
    """Aro que toca el agua: verdin en dos regueros."""
    img = metal("B46834", False)(w, h)
    for x in {1, 2, w - 2} if w >= 5 else {0}:
        for y in range(h):
            img.putpixel((x, y), mezcla(img.getpixel((x, y))[:3], rgb("7FAF99"), .7 - .4 * y / h) + (255,))
    return img


def tiznado(w, h):
    """El ladrillo de encima de la boca: el humo lo ennegrece."""
    img = ladrillo(w, h)
    for y in range(h):
        for x in range(w):
            k = .55 * (y + 1) / h if 1 < x < w - 2 else 0
            img.putpixel((x, y), mezcla(img.getpixel((x, y))[:3], (34, 26, 28), k) + (255,))
    return img


def placa(w, h):
    """La inscripcion que hizo de un alambique un decantador."""
    img = Image.new("RGBA", (w, h), (96, 58, 42, 255))
    ImageDraw.Draw(img).line([(round(n % 3 * (w - 1) / 2), round(n // 3 * (h - 1) / 2)) for n in INSCRIPCIONES["dekanter"]["trazo"]], fill=rgb("F0E4B8") + (255,))
    return img


def boca(w, h):
    """Cara de una boca de tuberia: anillo de cobre y el hueco."""
    img = metal("C8743C", False)(w, h)
    ImageDraw.Draw(img).rectangle([1, 1, w - 2, h - 2], fill=(146, 84, 52), outline=(146, 84, 52))
    ImageDraw.Draw(img).rectangle([w // 2 - (w > 4), h // 2 - (h > 4), w // 2, h // 2], fill=(108, 64, 48))
    return img


def ladrillo(w, h):
    """Hiladas de 3 pixeles con la junta apenas mas oscura."""
    sombra, medio, luz, _ = tonos("94503E")
    sombra = mezcla(sombra, medio, .2)
    img = Image.new("RGBA", (w, h), medio + (255,))
    for y in range(h):
        for x in range(w):
            if y % 3 == 2 or (x + (y // 3) * 3) % 6 == 5:
                img.putpixel((x, y), sombra + (255,))
            elif y % 3 == 0:
                img.putpixel((x, y), luz + (255,))
    return img


def plano(fondo, mancha):
    """Un tono con una sola mancha de 2x2."""
    def pintar(w, h):
        img = Image.new("RGBA", (w, h), fondo + (255,))
        if w >= 4 and h >= 3:
            ImageDraw.Draw(img).rectangle([w // 3, h // 3, w // 3 + 1, h // 3 + 1], fill=mancha)
        return img
    return pintar


def manometro(w, h):
    paleta = {"b": rgb("D49A48"), "B": rgb("E8B868"), "w": (222, 208, 182), "r": (170, 72, 52), "o": (110, 80, 66)}
    return dibujo(["BBBBb",
                   "Bwwrb",
                   "Bwowb",
                   "Bwwwb",
                   "bbbbb"], paleta).crop((0, 0, w, h))


def ventana(w, h):
    paleta = {"b": rgb("D49A48"), "B": rgb("E8B868"), "a": (96, 138, 166), "c": (124, 168, 190)}
    return dibujo(["BBBBb",
                   "Bccab",
                   "Bcaab",
                   "Baaab",
                   "bbbbb"], paleta).crop((0, 0, w, h))


MATERIALES = {"cobre": metal("C8743C"), "aro": metal("B46834", False), "cincho": cincho, "laton": metal("D49A48", False),
              "hierro": metal("55526A", False), "ladrillo": ladrillo, "boca": boca, "rojo": metal("B8463A", False),
              "hollin": plano((34, 26, 28), (44, 34, 34)), "carbon": plano((38, 34, 40), (70, 64, 68)),
              "manometro": manometro, "ventana": ventana, "mojado": mojado, "tiznado": tiznado, "placa": placa}


def recorte(material, w, h):
    """uv de una cara de w x h en el atlas, pintandola si aun no esta."""
    W, H = max(1, math.ceil(w)), max(1, math.ceil(h))
    if (material, W, H) not in _sitios:
        x, y, fila = _cursor
        if x + W > ATLAS:
            x, y, fila = 0, y + fila + 1, 0
        assert y + H <= ATLAS, "atlas lleno"
        atlas.paste(MATERIALES[material](W, H), (x, y))
        _sitios[material, W, H] = (x, y)
        _cursor[:] = [x + W + 1, y, max(fila, H)]
    x, y = _sitios[material, W, H]
    k = 16 / ATLAS
    return [x * k, y * k, (x + w) * k, (y + h) * k]


def medidas(cara, a, b):
    dx, dy, dz = (b[i] - a[i] for i in range(3))
    return (dx, dy) if cara in ("north", "south") else (dz, dy) if cara in ("east", "west") else (dx, dz)


def pieza(x0, y0, z0, x1, y1, z1, mat, solo=CARAS, luz=0, textura_=None, tinte=False, **otras):
    """Caja. mat es un material del atlas; textura_ usa una textura propia; otras cambia el material de una cara."""
    a, b = [x0, y0, z0], [x1, y1, z1]
    caras = {}
    for c in solo:
        w, h = medidas(c, a, b)
        caras[c] = ({"texture": f"#{textura_}", "uv": [0, 0, w, h]} if textura_
                    else {"texture": "#atlas", "uv": recorte(otras.get(c, mat), w, h)})
        if tinte:
            caras[c]["tintindex"] = 0
    e = {"from": a, "to": b, "faces": caras}
    if luz:
        e["light_emission"] = luz
    return e


# mitad de abajo: hornillo a la izquierda, deposito a la derecha
abajo = [pieza(x, 0, z, x + 1.5, 2, z + 1.5, "hierro") for x in (7.25, 13.75) for z in (3.25, 11.25)]
abajo += [
    # caja de ladrillo con la boca abierta al frente
    pieza(7, 2, 3, 15.5, 3, 13, "ladrillo", up="hollin"),
    pieza(7, 3, 3, 9, 7, 13, "ladrillo", east="hollin"),
    pieza(13.5, 3, 3, 15.5, 7, 13, "ladrillo", west="hollin"),
    pieza(9, 3, 7, 13.5, 7, 13, "ladrillo", north="hollin"),
    pieza(7, 7, 3, 15.5, 8, 13, "ladrillo", down="hollin", north="tiznado"),
    pieza(6.75, 8, 2.75, 15.75, 9, 13.25, "hierro"),
    # marco y barrotes
    pieza(8.5, 7, 2.5, 14, 7.75, 3, "hierro"), pieza(8.5, 2.25, 2.5, 14, 3, 3, "hierro"),
    pieza(8.5, 3, 2.5, 9, 7, 3, "hierro"), pieza(13.5, 3, 2.5, 14, 7, 3, "hierro"),
    pieza(10.25, 3, 3, 10.75, 7, 3.5, "hierro"), pieza(11.75, 3, 3, 12.25, 7, 3.5, "hierro"),
    # caldera (parte baja)
    pieza(7.5, 9, 4, 15, 16, 12, "cobre"), pieza(7.25, 9.5, 3.75, 15.25, 10.5, 12.25, "cincho"),
    # deposito: peana, aros de cobre, vidrio, varillas
    pieza(0.5, 0, 4.5, 6.5, 2, 11.5, "hierro"), pieza(0, 2, 4, 7, 3, 12, "mojado"),
    pieza(0.5, 3, 4.5, 6.5, 10.5, 11.5, None, ("north", "south", "east", "west"), textura_="vidrio"),
    pieza(0, 10.5, 4, 7, 11.5, 12, "mojado"),
    pieza(1.5, 11.5, 4.5, 5.5, 15.5, 5, "aro", north="placa"),
    pieza(0, 3, 4, 0.75, 10.5, 4.75, "aro"), pieza(6.25, 3, 4, 7, 10.5, 4.75, "aro"),
    pieza(0, 3, 11.25, 0.75, 10.5, 12, "aro"), pieza(6.25, 3, 11.25, 7, 10.5, 12, "aro"),
    # grifo
    pieza(2.75, 3.5, 2.75, 4.25, 4.75, 4.5, "laton"), pieza(2.75, 2, 2.75, 4.25, 3.5, 3.75, "laton"),
    pieza(3.25, 4.75, 3, 3.75, 5.5, 3.5, "laton"), pieza(2.25, 5.5, 2.75, 4.75, 6.25, 3.75, "laton"),
    # tuberia que llega al deposito, con su boca
    pieza(2.5, 13.5, 7, 4.5, 16, 9, "cobre"), pieza(2, 13, 6.5, 5, 14, 9.5, "aro"),
]
apagado = [pieza(9, 3, 3.5, 13.5, 3.75, 7, "carbon"), pieza(8.75, 10.5, 3.5, 13.75, 15.5, 4, "ventana")]
encendido = [
    pieza(9, 3, 3.5, 13.5, 3.75, 7, None, textura_="brasas", luz=15),
    pieza(9, 3.75, 5, 13.5, 7, 5, None, ("north",), textura_="llama", luz=15),
    pieza(8.75, 10.5, 3.5, 13.75, 15.5, 4, None, textura_="ventana_viva", luz=9),
]


def liquido(nivel):
    return [pieza(1, 3, 5, 6, (5.5, 8, 10.25)[nivel - 1], 11, None, ("north", "south", "east", "west", "up"), textura_="liquido", tinte=True)]


# mitad de arriba: cupula, cuello, embudo, tuberia con codos, valvula y manometro
arriba = [
    pieza(7.5, 16, 4, 15, 21, 12, "cobre"), pieza(7.25, 19.5, 3.75, 15.25, 20.5, 12.25, "cincho"),
    pieza(8.5, 21, 5, 14, 23, 11, "cobre"),
    pieza(9.75, 23, 6.5, 12.75, 25, 9.5, "cobre"),
    pieza(9.25, 25, 6, 13.25, 26, 10, "cobre"),
    pieza(8.25, 26, 5, 14.25, 27, 11, "cobre", up="hollin"),
    pieza(7.25, 27, 4, 15.25, 29, 5, "cobre"), pieza(7.25, 27, 11, 15.25, 29, 12, "cobre"),
    pieza(7.25, 27, 5, 8.25, 29, 11, "cobre"), pieza(14.25, 27, 5, 15.25, 29, 11, "cobre"),
    pieza(6.75, 29, 3.5, 15.75, 30, 4.5, "laton"), pieza(6.75, 29, 11.5, 15.75, 30, 12.5, "laton"),
    pieza(6.75, 29, 4.5, 7.75, 30, 11.5, "laton"), pieza(14.75, 29, 4.5, 15.75, 30, 11.5, "laton"),
    # del cuello al codo y hacia abajo
    pieza(5, 23, 7, 9.5, 25, 9, "cobre"), pieza(8.75, 22.5, 6.5, 9.75, 25.5, 9.5, "aro"),
    pieza(2, 22.5, 6.5, 5, 25.5, 9.5, "aro"),
    pieza(2.5, 17, 7, 4.5, 22.5, 9, "cobre"), pieza(2, 16, 6.5, 5, 17, 9.5, "aro"),
    # volante
    pieza(5.75, 23.5, 4, 6.75, 24.5, 7, "hierro"),
    pieza(3.75, 26, 3, 8.75, 27, 4, "rojo"), pieza(3.75, 21, 3, 8.75, 22, 4, "rojo"),
    pieza(3.75, 22, 3, 4.75, 26, 4, "rojo"), pieza(7.75, 22, 3, 8.75, 26, 4, "rojo"),
    pieza(4.75, 23.75, 3.25, 7.75, 24.25, 3.75, "rojo"), pieza(6, 22, 3.4, 6.5, 26, 3.9, "rojo"),
    pieza(5.5, 23.25, 2.75, 7, 24.75, 4, "laton"),
    # manometro
    pieza(9, 16, 3, 14, 21, 4, "laton", north="manometro"),
]


# bocas de tuberia: tubo y brida centrados en la trasera y los lados de cada mitad
abajo += [
    pieza(6, 6, 11.5, 10, 10, 15, "cobre"), pieza(5.5, 5.5, 15, 10.5, 10.5, 16, "aro", south="boca"),
    pieza(0, 5.5, 5.5, 0.5, 10.5, 10.5, "aro", west="boca"),  # pegada al vidrio
    pieza(15.5, 5.5, 5.5, 16, 10.5, 10.5, "aro", east="boca"),
]
arriba += [
    pieza(6.5, 22.75, 9, 9.5, 25.25, 15, "cobre"), pieza(5.5, 21.5, 15, 10.5, 26.5, 16, "aro", south="boca"),
    pieza(0.5, 22.5, 6.5, 2, 25.5, 9.5, "cobre"), pieza(0, 21.5, 5.5, 0.5, 26.5, 10.5, "aro", west="boca"),
    pieza(12.75, 22.5, 6.5, 15.5, 25.5, 9.5, "cobre"), pieza(15.5, 21.5, 5.5, 16, 26.5, 10.5, "aro", east="boca"),
]


def sin_solapes(piezas):
    """Dos caras iguales en el mismo plano parpadean: no debe haber ninguna."""
    eje = {"north": (2, "from"), "south": (2, "to"), "west": (0, "from"), "east": (0, "to"), "down": (1, "from"), "up": (1, "to")}
    for i, a in enumerate(piezas):
        for b in piezas[i + 1:]:
            for c, (k, lado) in eje.items():
                if c in a["faces"] and c in b["faces"] and a[lado][k] == b[lado][k]:
                    assert not all(min(a["to"][j], b["to"][j]) > max(a["from"][j], b["from"][j]) for j in range(3) if j != k), \
                        f"solape {c}: {a['from']}{a['to']} / {b['from']}{b['to']}"


for juego in (abajo + apagado + liquido(3), abajo + encendido + liquido(3), arriba):
    sin_solapes(juego)

propias = {t: f"{ID}:block/dekanter_{t}" for t in ("atlas", "vidrio", "liquido", "brasas", "llama", "ventana_viva")}
propias["particle"] = f"{ID}:block/dekanter_cobre"


def modelo(nombre, piezas, **extra):
    usadas = {f["texture"][1:] for e in piezas for f in e["faces"].values()} | {"particle"}
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"parent": "minecraft:block/block", "ambientocclusion": False,
             "textures": {t: v for t, v in propias.items() if t in usadas}, "elements": piezas, **extra})


def bajada(piezas):
    return [{**e, "from": [e["from"][0], e["from"][1] - 16, e["from"][2]], "to": [e["to"][0], e["to"][1] - 16, e["to"][2]]} for e in piezas]


modelo("dekanter_abajo", abajo)
modelo("dekanter_apagado", apagado)
modelo("dekanter_encendido", encendido)
for n in (1, 2, 3):
    modelo(f"dekanter_liquido_{n}", liquido(n))
modelo("dekanter_arriba", bajada(arriba))
# en el inventario, el aparato entero
modelo("dekanter_entero", abajo + apagado + liquido(2) + arriba, display={
    "gui": {"rotation": [30, 210, 0], "translation": [0, -3.1, 0], "scale": [0.46, 0.46, 0.46]},
    "ground": {"translation": [0, 1, 0], "scale": [0.2, 0.2, 0.2]},
    "fixed": {"rotation": [0, 0, 0], "translation": [0, -3.5, 0], "scale": [0.45, 0.45, 0.45]},
    "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 1, 0], "scale": [0.24, 0.24, 0.24]},
    "firstperson_righthand": {"rotation": [0, 135, 0], "translation": [0, -1, 0], "scale": [0.28, 0.28, 0.28]},
    "firstperson_lefthand": {"rotation": [0, 135, 0], "translation": [0, -1, 0], "scale": [0.28, 0.28, 0.28]}})

partes = []
for cara, giro in (("north", 0), ("east", 90), ("south", 180), ("west", 270)):
    def parte(nombre, mitad="lower", **cuando):
        partes.append({"when": {"half": mitad, "facing": cara, **cuando},
                       "apply": {"model": f"{ID}:block/dekanter_{nombre}", "y": giro}})
    parte("abajo")
    parte("apagado", lit="false")
    parte("encendido", lit="true")
    for n in (1, 2, 3):
        parte(f"liquido_{n}", nivel=str(n))
    parte("arriba", "upper")
escribir(f"assets/{ID}/blockstates/dekanter.json", {"multipart": partes})
escribir(f"assets/{ID}/items/dekanter.json", {"model": {"type": "minecraft:model", "model": f"{ID}:block/dekanter_entero",
                                                         "tints": [{"type": "minecraft:constant", "value": 0xFF2E86DE - (1 << 32)}]}})
escribir(f"data/{ID}/loot_table/blocks/dekanter.json", {"type": "minecraft:block", "pools": [{
    "rolls": 1, "condition": {"type": "minecraft:survives_explosion"}, "entries": [{
        "type": "minecraft:item", "name": f"{ID}:dekanter",
        "condition": {"type": "minecraft:match_block", "blocks": f"{ID}:dekanter", "state": {"half": "lower"}}}]}]})


# --- texturas ---
def tira(cuadros, pintar):
    img = Image.new("RGBA", (16, 16 * cuadros))
    for i in range(cuadros):
        img.paste(pintar(i), (0, 16 * i))
    return img


def animada(nombre, img, ticks):
    textura(f"block/{nombre}", img)
    escribir(f"assets/{ID}/textures/block/{nombre}.png.mcmeta", {"animation": {"frametime": ticks, "interpolate": True}})


def brasas(i):
    fondo, rojo, naranja, claro = (96, 30, 22), (184, 58, 22), (240, 118, 30), (255, 200, 80)
    img = Image.new("RGBA", (16, 16), rojo + (255,))
    d = ImageDraw.Draw(img)
    for x, y, color in ((0, 0, naranja), (3, 1, fondo), (2, 0, claro if i % 2 else naranja), (1, 2, claro if i // 2 else fondo)):
        x = (x + i) % 4
        d.rectangle([x, y, x + 1, y + 1], fill=color)
    return img


def llama(i):
    g = random.Random(60 + i)
    img = Image.new("RGBA", (16, 16))
    for x in range(5):  # la cara mide 4.5 x 3.25
        alto = g.choice((1, 2, 2, 3, 4)) if x not in (0, 4) else g.choice((1, 2))
        for k in range(alto):
            img.putpixel((x, 3 - k), [(255, 230, 120), (255, 170, 40), (240, 100, 20), (200, 50, 20)][k] + (255 if k < 3 else 170,))
    return img


def ventana_viva(i):
    img = Image.new("RGBA", (16, 16))
    img.paste(ventana(5, 5), (0, 0))
    for x in range(1, 4):
        for y in range(1, 4):
            img.putpixel((x, y), [(136, 196, 216), (110, 172, 200), (224, 150, 84)][y - 1] + (255,))
    for x, y in (((1, 3), (3, 1)), ((2, 2), (1, 1)), ((3, 3), (2, 1)), ((2, 3), (3, 2)))[i]:
        img.putpixel((x, y), (255, 255, 255, 255))
    return img


def vidrio():
    img = Image.new("RGBA", (16, 16))
    for x in range(7):  # la cara mide 6 (o 7) x 7.5
        for y in range(8):
            borde = x in (0, 5, 6) or y == 7
            img.putpixel((x, y), (190, 225, 245, 110 if borde else 28))
    for p in ((1, 1), (1, 2), (1, 3), (1, 4), (2, 1), (4, 6)):
        img.putpixel(p, (245, 253, 255, 170))
    return img


def liquido_gris():
    """Liso, con la superficie clara y dos ondas."""
    img = Image.new("RGBA", (16, 16), (216, 216, 216, 255))
    d = ImageDraw.Draw(img)
    d.line([(0, 0), (15, 0)], fill=(246, 246, 246))
    d.line([(1, 2), (2, 2)], fill=(234, 234, 234))
    d.line([(3, 5), (4, 5)], fill=(234, 234, 234))
    return img


textura("block/dekanter_atlas", atlas)
textura("block/dekanter_cobre", metal("C8743C")(16, 16))
textura("block/dekanter_vidrio", vidrio())
textura("block/dekanter_liquido", liquido_gris())
animada("dekanter_brasas", tira(4, brasas), 6)
animada("dekanter_llama", tira(4, llama), 3)
animada("dekanter_ventana_viva", tira(4, ventana_viva), 4)

# --- Recetas ---
def receta(nombre, patron, claves, cantidad=1):
    escribir(f"data/{ID}/recipe/{nombre}.json", {"type": "minecraft:crafting_shaped", "key": claves, "pattern": patron,
                                                  "result": {"id": f"{ID}:{nombre}", "count": cantidad}})


receta("tintero", ["C", "B"], {"C": "minecraft:clay_ball", "B": "minecraft:glass_bottle"})

# --- Textos y etiquetas ---
for k, a, b in (("block.silbertinte.dekanter", "Decantador", "Decanter"),
                ("silbertinte.esencia", "Esencia: %s", "Essence: %s"),
                ("silbertinte.dekanter.vacio", "Sin esencia", "No essence"),
                ("silbertinte.dekanter.contiene", "Contiene: %s", "Holds: %s"),
                ("silbertinte.dekanter.sin_combustible", "Sin combustible", "No fuel"),
                ("silbertinte.dekanter.ardiendo", "Hornillo encendido", "Burner lit"),
                ("silbertinte.dekanter.combustible", "Combustible: %s", "Fuel: %s"),
                ("silbertinte.dekanter.hornillo_ocupado", "En el hornillo ya hay otro combustible", "The burner already holds another fuel"),
                ("silbertinte.dekanter.valvula", "Válvula: %s", "Valve: %s"),
                ("silbertinte.dekanter.valvula_auto", "Válvula: automática (%s)", "Valve: automatic (%s)"),
                ("silbertinte.dekanter.valvula_vacia", "Válvula: no hay esencia que elegir", "Valve: no essence to choose"),
                ("silbertinte.dekanter.ocupado", "Ya hay otro objeto destilando", "Another item is already distilling"),
                ("silbertinte.dekanter.falta_esencia", "No hay esencia suficiente para esa tinta", "Not enough essence for that ink")):
    es[k], en[k] = a, b

ESENCIAS = {
    "feuer": "blaze_powder blaze_rod magma_cream fire_charge coal charcoal magma_block torch netherrack crimson_fungus",
    "wasser": "kelp dried_kelp seagrass lily_pad prismarine_shard cod salmon ink_sac sponge sugar_cane nautilus_shell",
    "erde": "dirt coarse_dirt clay_ball gravel sand cobblestone mud flint terracotta",
    "wind": "feather phantom_membrane wind_charge breeze_rod string paper dandelion cobweb",
    "licht": "glowstone_dust glowstone glow_ink_sac glow_berries torchflower sea_lantern shroomlight sunflower lantern",
    "ordnung": "quartz amethyst_shard lapis_lazuli iron_nugget stone_bricks smooth_stone copper_ingot honeycomb",
    "zerfall": "rotten_flesh bone spider_eye fermented_spider_eye poisonous_potato brown_mushroom red_mushroom gunpowder soul_sand",
}
tags = {f"{ID}:item/essenz/{e}": [f"minecraft:{o}" for o in v.split()] + [f"{ID}:splitter_{e}", f"{ID}:kristall_{e}"] for e, v in ESENCIAS.items()}
tags[f"{ID}:item/essenz/silber"] = [{"id": f"{ID}:silberstamm", "required": False}]  # lo registra welt
tags["minecraft:block/mineable/pickaxe"] = [f"{ID}:dekanter"] + [f"{ID}:kristall_{e}" for e in PRIMARIOS]
fragmento("alchemie", es, en, tags)
