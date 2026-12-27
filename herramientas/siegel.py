import random
from PIL import Image, ImageDraw
from base import *

K = (34, 24, 40)
PAPEL = {"k": K, "o": (176, 148, 106), "p": (222, 200, 156), "l": (245, 232, 198)}

# Objetos
pluma = dibujo([
    "............kkk.",
    "..........kkllk.",
    ".........kllbbk.",
    "........klbbmk..",
    ".......klbsbmk..",
    "......klbsbbk...",
    "......klsbbmk...",
    ".....klsbbmk....",
    ".....kbsbmk.....",
    "....kmsmmk......",
    "....kmskk.......",
    "...kkgk.........",
    "...kgk..........",
    "..knk...........",
    "..kk............",
    ".k..............",
], {"k": K, "l": (246, 250, 255), "b": (200, 216, 236), "m": (138, 160, 196), "s": (96, 110, 150), "g": (232, 190, 80), "n": (70, 80, 120)})
textura("item/feder", pluma)
modelo_objeto("feder", "minecraft:item/handheld")

HOJA = [
    "................",
    "..kkkkkkkkkk....",
    "..klllllllllk...",
    "..klppppppplok..",
    "..klppppppplook.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klpppppppppok.",
    "..klooooooooook.",
    "..kkkkkkkkkkkkk.",
    "................",
]


def con_pixeles(img, puntos, color):
    r = img.copy()
    for x, y in puntos:
        r.putpixel((x, y), tuple(color) + (255,))
    return r


hoja = dibujo(HOJA, PAPEL)
sello = [(8, 4), (7, 5), (9, 5), (6, 6), (10, 6), (7, 7), (9, 7), (8, 8), (8, 9), (8, 10), (8, 11), (6, 11), (10, 11), (7, 11), (9, 11)]
por_elemento = {}
for nombre, hexa in ELEMENTOS.items():
    t = rampa(hexa)
    img = con_pixeles(hoja, [(x + 1, y + 1) for x, y in sello], mezcla(PAPEL["o"], t[0], .45))
    tinta = t[1] if sum(rgb(hexa)) > 560 else t[2]
    textura(f"item/siegelpapier_{nombre}", con_pixeles(img, sello, tinta))
    escribir(f"assets/{ID}/models/item/siegelpapier_{nombre}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{ID}:item/siegelpapier_{nombre}"}})


def por_componente(objeto, base):
    escribir(f"assets/{ID}/items/{objeto}.json", {"model": {
        "type": "minecraft:select", "property": "minecraft:component", "component": f"{ID}:element",
        "cases": [{"when": e, "model": {"type": "minecraft:model", "model": f"{ID}:item/{objeto}_{e}"}} for e in ELEMENTOS],
        "fallback": {"type": "minecraft:model", "model": f"{ID}:item/{base}"}}})


por_componente("siegelpapier", "siegelpapier_silber")

borron = [(x, y) for y in range(3, 13) for x in range(4, 12)
          if (x - 8) ** 2 + (y - 8) ** 2 <= 10 + random.Random(x * 31 + y).randint(-3, 3)] + [(4, 4), (12, 5), (11, 12), (5, 12), (12, 11)]
textura("item/klecks", con_pixeles(con_pixeles(hoja, borron, (58, 40, 86)), [(6, 6), (7, 6), (6, 7)], (128, 104, 166)))
modelo_objeto("klecks")

pagina = dibujo([
    "................",
    "...kkkkkkkkkk...",
    "..rkllllllllk...",
    "..rklpppppppk...",
    "..kklpoooopok...",
    "..rklpppppppk...",
    "..rklpogggopk...",
    "..kklpgppgppk...",
    "..rklpogggopk...",
    "..rklpppgpppk...",
    "..kklpppgpppk...",
    "..rklpoooopok...",
    "..rklpppppppk...",
    "...koooooooook..",
    "...kkkkkkkkkkk..",
    "................",
], {**PAPEL, "r": (150, 60, 60), "g": (112, 84, 160)})
textura("item/siegelseite", pagina)
modelo_objeto("siegelseite")

# Paginas cotidianas
GARABATOS = {  # 7x7 en el centro de la hoja
    "trocknen": ("8FE3FF", ["..#....", "..#....", ".###...", ".###.#.", "#####.#", "#####.#", ".###.#."]), "wiese": ("E86F9A", [".##.##.", ".#####.", "..###..", "...#...", ".#.#.#.", "..###..", "...#..."]),
    "tee": ("B8742E", ["..#.#..", ".#.#...", ".......", "#####.#", "######.", "#####..", ".###..."]), "omelett": ("E3A92E", ["..#.#..", ".#...#.", ".#####.", "#######", "#######", ".#####.", "......."]),
    "streicheln": ("E05A5A", [".......", ".##.##.", "#######", "#######", ".#####.", "..###..", "...#..."]), "sterne": ("5C7BD9", ["...#...", "...#...", "..###..", "#######", "..###..", "...#...", "...#..."]),
    "knopf": ("7A5CB0", ["..###..", ".#####.", "##.#.##", "#######", "##.#.##", ".#####.", "..###.."]), "farbe": ("4FAE6A", ["....##.", "...###.", "..###..", ".##....", "###....", "##.....", "......."])}
casos = []
hoja = ["...kkkkkkkkkk...", "...kwwwwwwwkgk..", "...kwwwwwwwkggk.", "...kwwwwwwwkkkk."] + ["...kwwwwwwwwwsk."] * 10 + ["...kwsssssssssk.", "...kkkkkkkkkkkk."]
for k, (hexa, dib) in {"": ("9AA3B5", ["......."] * 7), **GARABATOS}.items():
    img = dibujo(hoja, {"k": (74, 58, 44), "w": (250, 243, 224), "s": (224, 208, 176), "g": (232, 220, 190)})
    for y, f in enumerate(dib):
        for x, c in enumerate(f):
            if c == "#": img.putpixel((5 + x, 5 + y), rgb(hexa) + (255,))
    n = "alltagsseite" + (f"_{k}" if k else "")
    textura(f"item/{n}", img)
    escribir(f"assets/{ID}/models/item/{n}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{ID}:item/{n}"}})
    if k: casos.append({"when": k, "model": {"type": "minecraft:model", "model": f"{ID}:item/{n}"}})
escribir(f"assets/{ID}/items/alltagsseite.json", {"model": {"type": "minecraft:select", "property": "minecraft:component", "component": f"{ID}:alltag",
    "cases": casos, "fallback": {"type": "minecraft:model", "model": f"{ID}:item/alltagsseite"}}})
textura("item/omelett", dibujo(["................"] * 4 + ["......kkkkkk....", "....kkYYYYYYkk..", "...kYYYYYoYYYyk.", "..kYYoYYYYYYYyk.", "..kYYYYYYYYyyyk.", ".kYYYYYYyyykkyk.", ".kYYyyyykkkYyyk.", ".kyyykkkYYYYyk..", "..kkkYYYYYyyk...", "....kkkkkkkk...."] + ["................"] * 2,
    {"k": (112, 72, 24), "Y": (255, 221, 112), "y": (226, 172, 62), "o": (190, 118, 42)}))
modelo_objeto("omelett")

for nombre, hexa in ELEMENTOS.items():
    t = rampa(hexa)
    img = dibujo([
        "..........kkk...",
        ".........k431k..",
        "........k44321k.",
        "........k43321k.",
        "........kk321kk.",
        ".......kggk1kgk.",
        "......k.kggggk..",
        "........kmgkk...",
        ".......kmwk.....",
        "......kmwk......",
        ".....kmwk.......",
        "....kmwk........",
        "...kmwk.........",
        "..kggk..........",
        "..kgk...........",
        "...k............",
    ], {"k": K, "4": t[4], "3": t[3], "2": t[2], "1": t[1], "g": (226, 186, 92), "m": (196, 208, 228), "w": (118, 128, 160)})
    textura(f"item/kristallstab_{nombre}", img)
    escribir(f"assets/{ID}/models/item/kristallstab_{nombre}.json", {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{ID}:item/kristallstab_{nombre}"}})
    textura(f"item/kristallast_{nombre}", dibujo([
        "................",
        "...........kk...",
        "..........k32k..",
        ".........kc321k.",
        ".........kcc1k..",
        "........kbkck...",
        ".......kBbk.....",
        ".......kbk......",
        "......kBk.......",
        ".....kbbk.......",
        "....kBbk........",
        "....kbk.........",
        "...kBk..........",
        "..kbbk..........",
        "..kkk...........",
        "................",
    ], {"k": (58, 40, 26), "3": t[3], "2": t[2], "1": t[1], "b": (120, 86, 52), "B": (152, 112, 70), "c": (226, 220, 204)}))
    textura(f"item/silberstab_{nombre}", dibujo([
        "............k...",
        "..........kk4k..",
        ".........o4433k.",
        "........oC4332k.",
        "........oC3321ko",
        "........oCC21CCo",
        ".......kwoCCCoo.",
        "......kWwkooo...",
        ".....kWwk.......",
        "....oCCo........",
        "....kWwk........",
        "...kWwk.........",
        "..kWwk..........",
        ".oCCo...........",
        ".oCo............",
        "..o.............",
    ], {"k": K, "4": t[4], "3": t[3], "2": t[2], "1": t[1], "w": (168, 184, 204), "W": (224, 234, 244), "C": (212, 132, 78), "o": (96, 54, 34)}))
    for n in ("kristallast", "silberstab"):
        escribir(f"assets/{ID}/models/item/{n}_{nombre}.json", {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{ID}:item/{n}_{nombre}"}})
for n in ("kristallstab", "kristallast", "silberstab"):
    por_componente(n, f"{n}_feuer")

# Herramientas toscas y pluma de cobre
textura("item/carboncillo", dibujo([
    "................", "................", "...........kk...", "..........kcck..", ".........kcCck..", "........kcCck...",
    ".......wwCck....", "......wWwwk.....", ".....wWwbk......", "....kbwBk.......", "...kbBbk........", "..kcbbk.........",
    "..kcck..........", ".kdkk...........", ".dk.............", "................"],
    {"k": (26, 24, 32), "c": (52, 50, 60), "C": (84, 82, 96), "w": (196, 176, 140), "W": (232, 216, 184), "b": (150, 128, 96), "B": (186, 162, 124), "d": (38, 36, 44)}))
modelo_objeto("carboncillo", "minecraft:item/handheld")
pluma = Image.open(RES / f"assets/{ID}/textures/item/feder.png").convert("RGBA")
for y in range(16):
    for x in range(16):
        r_, g_, b_, a_ = pluma.getpixel((x, y))
        if a_:
            luz = (r_ + g_ + b_) / 765
            punta = x < 6 and y > 9
            pluma.putpixel((x, y), mezcla((70, 34, 20), (246, 178, 122), luz) + (a_,) if punta else mezcla((24, 34, 74), (176, 206, 246), luz) + (a_,))
textura("item/plumin", pluma)
modelo_objeto("plumin", "minecraft:item/handheld")
textura("item/lupa", dibujo([
    "................", "...ooooo........", "..oCCCCCo.......", ".oCaaaaaCo......", ".oCaWWaaCo......", ".oCaWaaaCo......", ".oCaaaaaCo......",
    ".oCaaaawCo......", "..oCCCCCo.......", "...ooooCCo......", ".......okkk.....", "........kbbk....", ".........kbbk...", "..........kbbk..",
    "...........kkk..", "................"],
    {"o": (96, 54, 34), "C": (212, 132, 78), "a": (178, 220, 236, 130), "W": (255, 255, 255, 210), "w": (225, 245, 250, 170), "k": (58, 40, 26), "b": (138, 98, 60)}))
modelo_objeto("lupa", "minecraft:item/handheld")

# Huella
variantes = {}
for nombre, hexa in ELEMENTOS.items():
    t = rampa(hexa)
    img = Image.new("RGBA", (16, 16))
    d = ImageDraw.Draw(img)
    p = [(3, 3), (8, 8), (13, 13), (3, 13), (8, 8), (13, 3)]  # el trazo de Siegel.SPUR
    camino = [p[0], p[2], p[3], p[5]]
    d.line([(x + 1, y + 1) for x, y in camino], fill=t[0] + (150,), width=1)
    d.line(camino, fill=t[2] + (235,), width=1)
    for x, y in (p[0], p[1], p[2], p[3], p[5]):
        d.rectangle((x - 1, y - 1, x + 1, y + 1), fill=t[1] + (255,))
        d.point((x, y), fill=t[4] + (255,))
    textura(f"block/spur_{nombre}", img)
    escribir(f"assets/{ID}/models/block/spur_{nombre}.json", {"ambientocclusion": False,
        "textures": {"particle": f"{ID}:block/spur_{nombre}", "sello": f"{ID}:block/spur_{nombre}"},
        "elements": [{"from": [0, 0.25, 0], "to": [16, 0.25, 16], "faces": {"up": {"texture": "#sello"}}}]})
    variantes[f"element={nombre}"] = {"model": f"{ID}:block/spur_{nombre}"}
escribir(f"assets/{ID}/blockstates/spur.json", {"variants": variantes})

# Pergamino: 240x230 dentro de 256x256
r = random.Random(7)
W, H = 240, 230
pergamino = Image.new("RGBA", (256, 256))
fondo = (224, 204, 160)
manchas = [(r.randrange(W), r.randrange(H), r.randrange(10, 46), r.uniform(-.09, .07)) for _ in range(60)]
for y in range(H):
    izq, der = 1 + (r.random() < .3) + (y // 7 % 3 == 0), W - 1 - (r.random() < .3) - (y // 11 % 3 == 0)
    for x in range(izq, der):
        luz = sum(f * max(0, 1 - ((x - a) ** 2 + (y - b) ** 2) / (n * n)) for a, b, n, f in manchas)
        borde = min(x - izq, der - 1 - x, y, H - 1 - y)
        luz -= max(0, 14 - borde) * .02
        luz += r.uniform(-.025, .025)
        c = mezcla(fondo, (255, 248, 224), luz) if luz > 0 else mezcla(fondo, (96, 62, 30), -luz)
        if borde < 1:
            c = (80, 52, 30)
        pergamino.putpixel((x, y), c + (255,))
d = ImageDraw.Draw(pergamino)
for x0, y0, dx, dy in ((8, 8, 1, 1), (W - 9, 8, -1, 1), (8, H - 9, 1, -1), (W - 9, H - 9, -1, -1)):
    d.line((x0, y0, x0 + 14 * dx, y0), fill=(122, 90, 52, 255))
    d.line((x0, y0, x0, y0 + 14 * dy), fill=(122, 90, 52, 255))
    d.rectangle((x0 + 3 * dx - 1, y0 + 3 * dy - 1, x0 + 3 * dx + 1, y0 + 3 * dy + 1), fill=(122, 90, 52, 255))
d.line((60, 22, W - 61, 22), fill=(150, 118, 76, 255))
textura("gui/pergamino", pergamino)

# Recetas
escribir(f"data/{ID}/recipe/feder.json", {"type": "minecraft:crafting_shaped", "pattern": ["  F", " N ", "S  "],
    "key": {"F": "minecraft:feather", "N": "minecraft:iron_nugget", "S": "minecraft:stick"}, "result": {"id": f"{ID}:feder"}})
for e in PRIMARIOS:
    escribir(f"data/{ID}/recipe/kristallstab_{e}.json", {
        "forge:condition": {"type": "forge:item_exists", "item": f"{ID}:splitter_{e}"},
        "type": "minecraft:crafting_shaped", "pattern": ["  X", " N ", "S  "],
        "key": {"X": f"{ID}:splitter_{e}", "N": "minecraft:gold_ingot", "S": "minecraft:stick"},
        "result": {"id": f"{ID}:kristallstab", "components": {f"{ID}:element": e}}})

    escribir(f"data/{ID}/recipe/kristallast_{e}.json", {"type": "minecraft:crafting_shaped", "pattern": [" X", "SC"],
        "key": {"X": f"{ID}:splitter_{e}", "C": "minecraft:string", "S": "minecraft:stick"},
        "result": {"id": f"{ID}:kristallast", "components": {f"{ID}:element": e}}})
    escribir(f"data/{ID}/recipe/silberstab_{e}.json", {"type": "minecraft:crafting_shaped", "pattern": [" CX", " SC", "S  "],
        "key": {"X": f"{ID}:kristall_{e}", "C": "minecraft:copper_ingot", "S": f"{ID}:silberstamm"},
        "result": {"id": f"{ID}:silberstab", "components": {f"{ID}:element": e}}})
for n, patron, clave in (("lupa", [" C", "GC", "S "], {"C": "minecraft:copper_ingot", "G": "minecraft:glass_pane", "S": "minecraft:stick"}),
                         ("plumin", [" F", "CA"], {"F": f"{ID}:feder", "C": "minecraft:copper_ingot", "A": "minecraft:amethyst_shard"})):
    escribir(f"data/{ID}/recipe/{n}.json", {"type": "minecraft:crafting_shaped", "pattern": patron, "key": clave, "result": {"id": f"{ID}:{n}"}})
escribir(f"data/{ID}/recipe/carboncillo.json", {"type": "minecraft:crafting_shapeless", "ingredients": [["minecraft:charcoal", "minecraft:coal"], "minecraft:stick"],
    "result": {"id": f"{ID}:carboncillo"}})

# Textos
textos = {
    "item.silbertinte.carboncillo": ("Carboncillo", "Charcoal Stick"),
    "item.silbertinte.plumin": ("Pluma de cobre", "Copper-Nib Quill"),
    "item.silbertinte.lupa": ("Lupa", "Magnifier"),
    "item.silbertinte.kristallast": ("Rama con esquirla", "Shard Twig"),
    "item.silbertinte.kristallast.de": ("Rama de %s", "%s Twig"),
    "item.silbertinte.silberstab": ("Vara de plata", "Silver Staff"),
    "item.silbertinte.silberstab.de": ("Vara de %s", "%s Staff"),
    "silbertinte.siegel.varita_marcas": ("Esta varita solo admite %s marcas", "This wand only takes %s marks"),
    "silbertinte.estudio.falta": ("%s: antes hay que estudiarlo en el cuaderno", "%s: study it in the notebook first"),
    "silbertinte.estudio.nuevo": ("Ya puedes estudiar algo nuevo en el cuaderno", "You can study something new in the notebook"),
    "silbertinte.estudio.repasa": ("Ya sabías todos los sellos: +%s apuntes", "You knew every sigil already: +%s notes"),
    "silbertinte.lupa.nuevo": ("%s: +%s apuntes", "%s: +%s notes"),
    "silbertinte.lupa.visto": ("%s: ya está en tus apuntes", "%s: already in your notes"),
    "item.silbertinte.feder": ("Pluma", "Quill"),
    "item.silbertinte.feder.ayuda": ("Al aire dibuja sellos; ante un gólem, se lo pone; sobre un bloque de cobre, lo inscribe", "In the air it draws sigils; facing a golem, it puts it on; on a copper block, it inscribes it"),
    "item.silbertinte.siegelpapier": ("Papel de sello", "Sigil paper"),
    "item.silbertinte.siegelpapier.dibujado": ("Sello %s de %s", "%s sigil of %s"),
    "item.silbertinte.klecks": ("Papel emborronado", "Blotted Paper"),
    "item.silbertinte.siegelseite": ("Página de sello", "Sigil page"),
    "item.silbertinte.siegelseite.de": ("Página: %s", "Page: %s"),
    "item.silbertinte.kristallstab": ("Varita de cristal", "Crystal Wand"),
    "item.silbertinte.kristallstab.de": ("Varita de %s", "%s Wand"),
    "block.silbertinte.spur": ("Huella", "Trace"),
    "silbertinte.siegel.sin_tinta": ("No tienes ningún tintero con tinta", "You have no inked inkwell"),
    "silbertinte.siegel.guardado": ("%s guardado en el inventario: cógelo en la mano para usarlo", "%s stored in your inventory: hold it to use it"),
    "silbertinte.siegel.sin_papel": ("Necesitas papel", "You need paper"),
    "silbertinte.siegel.sello_sabido": ("Ya conoces ese sello", "You already know that sigil"),
    "silbertinte.siegel.sin_hechizos": ("Aún no conoces ningún sello de hechizo", "You know no spell sigil yet"),
    "silbertinte.siegel.sin_carga": ("A la varita no le queda carga", "The wand is out of charge"),
    "silbertinte.siegel.carga": ("Carga: %s/%s", "Charge: %s/%s"),
    "silbertinte.siegel.marca_sabida": ("Ya conoces esa marca", "You already know that mark"),
    "silbertinte.siegel.marcas_mal": ("Esas marcas no se pueden usar", "Those marks cannot be used"),
    "item.silbertinte.alltagsseite": ("Página cotidiana", "Everyday page"),
    "item.silbertinte.omelett": ("Tortilla", "Omelette"),
    "silbertinte.alltag.nada": ("La página susurra, pero no encuentra con qué", "The page whispers, but finds nothing to work with"),
    "silbertinte.alltag.te": ("Té caliente", "Hot tea"),
    "silbertinte.alltag.sterne.dia": ("Día %s. Anochece en unos %s minutos", "Day %s. Night falls in about %s minutes"),
    "silbertinte.alltag.sterne.noche": ("Día %s. Amanece en unos %s minutos", "Day %s. Dawn comes in about %s minutes"),
    "silbertinte.alltag.knopf": ("%s, a %s pasos", "%s, %s steps away"),
    "silbertinte.zwilling": ("Hechizo gemelo: %s", "Twin spell: %s"),
    "silbertinte.siegel.poca_tinta": ("No queda tinta para tantas marcas", "Not enough ink for that many marks"),
    "silbertinte.siegel.pantalla.tinta": ("Tinta: %s", "Ink: %s"),
    "silbertinte.siegel.pantalla.no_aprendida": ("Aún no la conoces", "Not learned yet"),
    "silbertinte.siegel.pantalla.opuesta": ("Choca con la marca de enfrente", "Clashes with the opposite mark"),
    "silbertinte.siegel.pantalla.llena": ("Máximo tres marcas", "Three marks at most"),
    "silbertinte.siegel.pantalla.titulo": ("Dibuja un sello", "Draw a sigil"),
    "silbertinte.siegel.pantalla.terminar": ("Terminar", "Done"),
    "silbertinte.siegel.pantalla.guia": ("Guía: %s", "Guide: %s"),
    "silbertinte.siegel.pantalla.sin_guia": ("ninguna", "none"),
}
fragmento("siegel", {k: a for k, (a, b) in textos.items()}, {k: b for k, (a, b) in textos.items()})
