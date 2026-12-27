"""Alchemie: tinteros, Dekanter, cristales, esquirlas, etiquetas de esencia."""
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


def frasco(elemento=None):
    pal = dict(VIDRIO)
    if elemento:
        r = rampa(ELEMENTOS[elemento])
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
    es[f"block.silbertinte.{k}"], en[f"block.silbertinte.{k}"] = f"Kristall {n} ({a})", f"{n} Crystal ({b})"
    es[f"item.silbertinte.{s}"], en[f"item.silbertinte.{s}"] = f"Splitter {n} ({a})", f"{n} Shard ({b})"


# --- Dekanter ---
def placa(color, semilla):
    r = rampa(color)
    img = ruido(r[1:4], semilla, pesos=[2, 6, 2])
    d = ImageDraw.Draw(img)
    for y in (0, 5, 10, 15):
        d.line([(0, y), (15, y)], fill=r[1])
    for x, y in ((2, 2), (9, 2), (6, 7), (13, 7), (2, 12), (9, 12)):
        img.putpixel((x, y), r[4] + (255,))
    return img


def vidrio():
    img = Image.new("RGBA", (16, 16))
    d = ImageDraw.Draw(img)
    d.rectangle([4, 4, 11, 11], outline=(150, 190, 215, 255))  # cara del matraz (uv 4..12)
    for p in ((5, 5), (5, 6), (5, 7), (6, 5), (10, 10)):
        img.putpixel(p, (240, 252, 255, 255))
    for x in (6, 9):  # aristas del cuello
        d.line([(x, 0), (x, 3)], fill=(170, 205, 228, 255))
    return img


r = rampa("A9DDF7")
liquido = ruido(r[1:4], 7, pesos=[2, 5, 2])
for p in ((5, 8), (9, 7), (10, 10), (6, 10), (7, 5), (10, 6), (5, 5)):
    liquido.putpixel(p, r[4] + (255,))
textura("block/dekanter_cobre", placa("C8743C", 3))
textura("block/dekanter_corcho", placa("9A6B42", 5))
textura("block/dekanter_vidrio", vidrio())
textura("block/dekanter_liquido", liquido)


def caja(desde, hasta, t):
    return {"from": desde, "to": hasta, "faces": {c: {"texture": f"#{t}"} for c in ("north", "south", "east", "west", "up", "down")}}


cuerpo = [caja([3, 0, 3], [5, 5, 5], "cobre"), caja([11, 0, 3], [13, 5, 5], "cobre"), caja([7, 0, 11], [9, 5, 13], "cobre"),  # tripode
          caja([3, 5, 3], [13, 6, 5], "cobre"), caja([3, 5, 11], [13, 6, 13], "cobre"), caja([3, 5, 5], [5, 6, 11], "cobre"), caja([11, 5, 5], [13, 6, 11], "cobre"),
          caja([4, 6, 4], [12, 12, 12], "vidrio"), caja([6, 12, 6], [10, 15, 10], "vidrio"), caja([5.5, 15, 5.5], [10.5, 16, 10.5], "corcho"),
          # serpentin: sale del cuello y baja haciendo eses
          caja([10, 13, 7.5], [14, 14, 8.5], "cobre"), caja([13, 11, 7.5], [14, 13, 8.5], "cobre"), caja([13, 11, 8.5], [14, 12, 12], "cobre"),
          caja([13, 9, 11], [14, 11, 12], "cobre"), caja([13, 9, 5], [14, 10, 11], "cobre"), caja([13, 7, 5], [14, 9, 6], "cobre"),
          caja([13, 7, 6], [14, 8, 10], "cobre"), caja([13, 3, 9], [14, 7, 10], "cobre")]
texturas = {t: f"{ID}:block/dekanter_{t}" for t in ("cobre", "corcho", "vidrio", "liquido")}
texturas["particle"] = texturas["cobre"]
for nombre, extra in (("dekanter", []), ("dekanter_lleno", [caja([4.5, 6.25, 4.5], [11.5, 9.5, 11.5], "liquido")])):
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"parent": "minecraft:block/block", "ambientocclusion": False,
                                                         "textures": texturas, "elements": cuerpo + extra})
escribir(f"assets/{ID}/blockstates/dekanter.json", {"variants": {"lleno=false": {"model": f"{ID}:block/dekanter"}, "lleno=true": {"model": f"{ID}:block/dekanter_lleno"}}})
objeto_de_bloque("dekanter", f"{ID}:block/dekanter_lleno")
suelta_si_mismo("dekanter")


# --- Recetas ---
def receta(nombre, patron, claves, cantidad=1):
    escribir(f"data/{ID}/recipe/{nombre}.json", {"type": "minecraft:crafting_shaped", "key": claves, "pattern": patron,
                                                  "result": {"id": f"{ID}:{nombre}", "count": cantidad}})


receta("tintero", ["C", "B"], {"C": "minecraft:clay_ball", "B": "minecraft:glass_bottle"})
receta("dekanter", [" G ", "G G", "ICI"], {"G": "minecraft:glass", "I": "minecraft:iron_ingot", "C": "minecraft:copper_ingot"})

# --- Textos y etiquetas ---
for k, a, b in (("block.silbertinte.dekanter", "Dekanter", "Dekanter"),
                ("silbertinte.esencia", "Esencia: %s", "Essence: %s"),
                ("silbertinte.dekanter.vacio", "Sin esencia", "No essence"),
                ("silbertinte.dekanter.contiene", "Contiene: %s", "Holds: %s"),
                ("silbertinte.dekanter.sin_calor", "Falta calor debajo", "Needs heat below"),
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
