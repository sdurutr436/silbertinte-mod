"""Modulo ateliers: ocho torres y sus parejas con anexos (ateliers_anexo.py), cada una para su clima. Solo materiales corrientes del mundo normal (lo vigila obra.PROHIBIDO).

Con un nombre de torre en la orden construye solo esa."""
import math, sys
from base import ID, escribir, fragmento
from obra import *

PI = math.pi
PIEDRA = mix(("stone_bricks", 8), ("cracked_stone_bricks", 1), ("mossy_stone_bricks", 1.4), ("andesite", 1.8), ("cobblestone", .8))
ZOCALO = mix(("cobblestone", 5), ("mossy_cobblestone", 3), ("stone", 2), ("andesite", 1.2))
YESO = mix(("white_concrete", 8), ("polished_diorite", 1.2), ("white_terracotta", .8))
SENDA = mix(("dirt_path", 6), ("coarse_dirt", 2), ("cobblestone", 1), ("mossy_cobblestone", 1), mancha=1.4)
ROBLE = mix(("oak_planks", 7), ("stripped_oak_wood", 1.2), mancha=1.6)
ABETO = mix(("spruce_planks", 7), ("stripped_spruce_wood", 1.2), mancha=1.6)
SUELO = mix(("spruce_planks", 5), ("oak_planks", 4), mancha=1.5)
PIZARRA = mix(("deepslate_tiles", 8), ("cracked_deepslate_tiles", 1.5), ("cobbled_deepslate", 1))


def senda(o, z0, z1, ancho=1, x=0):
    for z in range(z0, z1 + 1):
        x_ = x + round(math.sin(z * .7) * .8) if z > z0 + 1 else x
        for q in range(-ancho, ancho + 1):
            if abs(q) < ancho or azar(q, z, 4) < .55: o.pon(x_ + q, 0, z, SENDA)


# ---------------------------------------------------------------- 1. el sombrero: torrecilla de bosque bajo un sombrero de bruja
def klein():
    o = Obra("atelier_klein", 11)
    s, i, h = disco(5), dentro(disco(5)), 14  # h: donde empieza el ala
    o.capa(disco(6), 0, ZOCALO); o.capa(s, 1, ZOCALO); o.cornisa(s, 1, "cobblestone_stairs", "bottom")
    # el sombrero va primero; los muros se meten debajo
    radios = [8.4, 6.7, 6, 5.5, 5.1, 4.8, 4.4, 4, 3.6, 3.2, 2.8, 2.4, 2, 1.7, 1.4, 1.2, 1, .8, .8, .8]
    tuerce = [0] * 11 + [1, 1, 2, 2, 3, 4, 5, 6, 7]
    copa = mix(("dark_oak_planks", 9), ("spruce_planks", 1), mancha=2)
    o.cono(radios, h, copa, "dark_oak_stairs", "dark_oak_slab", desvio=lambda k: (tuerce[k], 0), hueco=i)
    x, y = 8, h + 18
    o.pon(x, y, 0, copa); o.pon(x + 1, y, 0, copa); o.pon(x + 1, y - 1, 0, copa)
    o.pon(x + 1, y - 2, 0, "iron_chain", axis="y"); o.pon(x + 1, y - 3, 0, "lantern", hanging="true")
    for k in (2, 3):  # cinta y hebilla
        for x, z in sorted(borde(disco(radios[k]))): o.pon(x, h + k, z, "cyan_wool" if k == 2 else "light_blue_wool")
    for x in (-1, 0, 1):
        for k in (2, 3): o.pon(x, h + k, 8 - k, "yellow_terracotta" if x else "cyan_wool")
        o.pon(x, h + 2, 7, "yellow_terracotta" if x else "cyan_terracotta")
    for x, y, z, m in ((-4, 5, 3, "blue_wool"), (-3, 5, 4, "blue_wool"), (3, 8, -2, "light_blue_wool"), (3, 7, -3, "light_blue_wool")): o.pon(x, h + y, z, m)  # remiendos
    # muros: piedra abajo, entramado arriba con un pequeno vuelo
    o.cuerpo(s, 2, h - 1, grado(5, 7, mix((ZOCALO, 3), (PIEDRA, 2)), YESO))
    o.postes(s, 8, PI / 8, 7, h - 1, "stripped_oak_log"); o.pilastras(s, 8, PI / 8, 1, 5, ZOCALO, "cobblestone_stairs")
    for y in (7, h - 1): o.capa(borde(s), y, "oak_log[axis=y]")
    o.capa(i, 1, SUELO); o.capa(i, 7, SUELO); o.capa(i, h, SUELO); o.capa(borde(s), h, copa)
    for k in range(8):  # tornapuntas bajo el ala, con faroles
        t = PI / 8 + k * PI / 4
        x, z = round(6 * math.cos(t)), round(6 * math.sin(t))
        o.pon(x, h - 1, z, "dark_oak_stairs", facing=hacia(x, z), half="top")
        x, z = round(7.4 * math.cos(t)), round(7.4 * math.sin(t))
        if k % 2: o.pon(x, h - 1, z, "iron_chain", axis="y"); o.pon(x, h - 2, z, "lantern", hanging="true")
    # puerta, ventanas y chimenea
    o.puerta(0, 2, 5, "south", "oak"); o.pon(0, 4, 5, "stripped_oak_log[axis=x]")
    for x in (-1, 0, 1): o.pon(x, 1, 6, "cobblestone_stairs", facing="north", half="bottom")
    o.aguilon("south", 6, 7, 4, 2, "dark_oak_stairs", "dark_oak_planks", "oak_planks", planos=(6,)); o.pon(0, 4, 6, "lantern", hanging="true")
    for d in ("east", "west", "north"): x, z = Obra.rel(d, 0, 5); o.ventana(x, 4, z, d, 2, marco="dark_oak", dintel="cobblestone_stairs", postigos=False)
    for d in DIR: x, z = Obra.rel(d, 0, 5); o.ventana(x, 9, z, d, 2, marco="dark_oak", flor=o.r.choice(FLORES[:5]))
    for d in ("east", "west"): o.buhardilla(d, 4, 7, h + 3, "oak_planks", "dark_oak_stairs", "dark_oak_planks", "light_blue_stained_glass_pane")
    ladrillo = mix(("bricks", 5), ("cobblestone", 1))
    o.columna(-3, -5, 1, h + 4, ladrillo); o.columna(-3, -6, 1, 4, ZOCALO); o.pon(-3, 5, -6, "cobblestone_stairs", facing="south", half="bottom"); o.humero(-3, -5, h + 4, h + 9)
    # dentro
    o.caracol(i, 2, 8, PI * .8, 1, "oak_slab", None); o.caracol(i, 8, h + 1, None, 1, "oak_slab", None)
    o.sala(i, 2, ["fogon", "barriles", "caldero", "libros2", "crafting_table", "tarros", "mesa_oak"], .2)
    o.sala(i, 8, ["libros4", "atril", "mesa_oak", "libros4", "tarros", "cartography_table", "libros4"], .4)
    o.dormir(i, h + 1, "cyan"); o.sala(i, h + 1, ["libros2", "cofre", "tarros", "loom", "barriles", "libros2"], .4)
    for y, cs in ((2, ("light_blue", "white")), (8, ("cyan", "white")), (h + 1, ("blue", "light_blue"))): o.alfombra(i, y, *cs)
    o.lampara(0, 6, 0); o.lampara(0, h - 1, 0); o.lampara(0, h + 7, 0, 2); o.papeles(i, 8, 2)
    # al pie
    senda(o, 7, 11); o.poste(2, 1, 9, 3, "west", "dark_oak")
    for x, z in ((6, 4), (7, 3), (7, 5)): o.pon(x, 0, z, "podzol"); o.pon(x, 1, z, o.r.choice(["red_mushroom", "brown_mushroom", "fern"]))
    o.mata(-6, 1, 4, 2); o.mata(-7, 1, 3); o.mata(-5, 1, 5); o.mata(6, 1, -3); o.mata(5, 1, -5, 2); o.pon(-3, 1, 6, "carved_pumpkin", facing="south")
    o.flores(disco(9) - disco(6), 26); o.enredadera(.25, 2, 9, 3)
    o.ser(2, 2, 2, "minecraft:cat", variant="minecraft:all_black", PersistenceRequired=True)
    return o.guardar((0, 1, 10))


# ---------------------------------------------------------------- 2. la torre de entramado: llanuras
def llano():
    o = Obra("atelier_llano", 21)
    a, b, c, g = disco(6), disco(5), disco(6), "stripped_spruce_log"
    teja, tejas, tejal = mix(("bricks", 8), ("granite", 1), ("mud_bricks", 1)), "brick_stairs", "brick_slab"
    o.capa(disco(8), 0, ZOCALO); o.capa(disco(7), 1, ZOCALO); o.cornisa(disco(7), 1, "cobblestone_stairs", "bottom")
    o.cuerpo(a, 2, 8, grado(3, 7, ZOCALO, PIEDRA)); o.pilastras(a, 8, PI / 8, 1, 7, PIEDRA, "stone_brick_stairs")
    o.cuerpo(b, 9, 15, grado(10, 13, PIEDRA, YESO)); o.cornisa(b, 9, "stone_brick_stairs", "bottom")
    # vuelo de madera
    o.cornisa(b, 14, "spruce_stairs", "top"); o.pilastras(b, 8, PI / 8, 11, 13, "spruce_fence")
    o.cuerpo(c, 15, 23, YESO); o.postes(c, 16, PI / 16, 15, 23, g)
    for y in (15, 19, 23): o.capa(borde(c), y, "spruce_log[axis=y]")
    o.capa(dentro(c), 15, SUELO)
    # tejado de ladrillo, muy alto y algo torcido
    radios = [8.6, 7.5, 6.9, 6.4, 6, 5.6, 5.2, 4.8, 4.4, 4, 3.6, 3.2, 2.8, 2.5, 2.2, 1.9, 1.6, 1.3, 1, .8, .8, .8]
    dz = [0] * 13 + [0, 0, 1, 1, 1, 2, 2, 3, 3]
    o.cono(radios, 24, teja, tejas, tejal, desvio=lambda k: (0, -dz[k]), hueco=dentro(c))
    o.pon(0, 46, -3, "waxed_copper_block"); o.pon(0, 47, -3, "waxed_copper_grate"); o.pon(0, 48, -3, "lightning_rod", facing="up")
    for k in (6, 12):
        for x, z in sorted(borde(disco(radios[k], 0, -dz[k]))): o.pon(x, 24 + k, z, "cyan_terracotta" if (x + z) % 2 else "light_blue_terracotta")
    for d in ("south", "east", "west"): o.buhardilla(d, 6, 8, 27, YESO, tejas, teja, "yellow_stained_glass_pane")
    # torrecilla colgada, dentro de la silueta de la torre
    e = (5, -4); t = disco(2.4, *e)
    for k, r in enumerate((.8, 1.4, 2)): o.bulbo([r], 11 + k, "spruce_planks", "spruce_stairs", e, False)
    o.macizo(borde(t) - dentro(c), 14, 22, YESO); o.macizo(dentro(t) - dentro(b), 15, 22, "air"); o.capa(dentro(t) - dentro(b), 15, SUELO); o.capa(borde(t) - dentro(c), 14, "spruce_log[axis=y]"); o.capa(borde(t) - dentro(c), 22, "spruce_log[axis=y]")
    o.cono([3.8, 3, 2.5, 2.1, 1.8, 1.5, 1.2, .9, .8, .8], 23, teja, tejas, tejal, e, hueco=False); o.pon(5, 33, -4, "lightning_rod", facing="up")
    x, z = e; o.columna(x + 2, z, 17, 18, "light_blue_stained_glass_pane"); o.columna(x, z - 2, 17, 18, "light_blue_stained_glass_pane")
    # balcon sobre la puerta
    bal = {q for q in disco(3.2, 0, 6) if q not in b}
    o.cornisa(bal, 8, "spruce_stairs", "top")
    o.capa(bal, 9, "spruce_planks"); [o.pon(x, 10, z, "spruce_fence") for x, z in sorted(borde(bal)) if any((x + u, z + v) not in bal | b for u, v in DIR.values())]
    for x, z in ((-3, 7), (3, 7)): o.pon(x, 11, z, "lantern")
    # pisos
    ia, ib, ic = dentro(a), dentro(b), dentro(c)
    o.capa(ia, 1, mix(("stone", 3), ("cobblestone", 2), ("andesite", 1))); o.capa(ib, 9, SUELO); o.capa(ic, 24, SUELO)
    o.puerta(0, 2, 6, "south", "spruce"); o.arco("south", 7, 2, 0, 2, "stone_brick_stairs"); o.pon(0, 4, 6, "chiseled_stone_bricks"); o.pon(0, 4, 7, "lantern", hanging="true")
    for x in (-1, 0, 1): o.pon(x, 1, 8, "cobblestone_stairs", facing="north", half="bottom")
    o.caracol(ib, 2, 10, PI * .75, 1, baranda=None); o.caracol(ib, 10, 16, None, 1, baranda=None); o.caracol(ic, 16, 25)
    o.salida(10, 5, ("south",), "spruce")
    for d in ("north", "east", "west"): x, z = Obra.rel(d, 0, 6); o.ventana(x, 4, z, d, 2, marco="spruce", dintel="stone_brick_stairs", flor=o.r.choice(FLORES[:5]))
    for d in ("north", "east", "west"): x, z = Obra.rel(d, 0, 5); o.ventana(x, 11, z, d, 2, "light_blue_stained_glass_pane", marco="spruce", postigos=False)
    for d in DIR:
        for y in (17, 21):
            for u in (-1, 0, 1): o.en(d, u, y, 6, "glass_pane")
        for u in (-1, 0, 1): o.en(d, u, 16, 7, "spruce_trapdoor", facing=d, half="top", open="false"); o.en(d, u, 17, 7, "potted_" + o.r.choice(FLORES[:7]))
    o.sala(ia, 2, COCINA + ["tarros", "libros2", "loom"], .3); o.sala(ib, 10, ["tarros", "caldero", "tarros", "mesa", "barriles", "libros3", "tarros"], .3)
    o.sala(ic, 16, BIBLIO, .3); o.dormir(ic, 25, "white"); o.sala(ic, 25, ["cofre", "libros3", "mesa", "maceton", "loom", "libros2", "barriles", "tarros", "libros3"], .2)
    o.alfombra(ia, 2, "yellow", "white", "yellow"); o.alfombra(ic, 16, "light_blue", "white", "cyan"); o.alfombra(ic, 25, "white", "light_blue")
    for y in (7, 14, 22): o.lampara(0, y, 0)
    for x, z in ((2, 2), (-2, -2)): o.lampara(x, 22, z)
    o.lampara(0, 31, 0, 2); o.papeles(ic, 16, 4); golem(o, 1, 16, 1)
    # al pie
    senda(o, 9, 13)
    for x, z in ((-7, 6), (-8, 5), (-6, 8), (7, 6), (8, 5), (-9, 3)): o.pon(x, 0, z, "grass_block"); o.pon(x, 1, z, "sunflower", half="lower"); o.pon(x, 2, z, "sunflower", half="upper")
    o.poste(-2, 1, 11, 3, "east"); o.mata(8, 1, -3, 2); o.mata(9, 1, -2); o.mata(-8, 1, -4); o.mata(-7, 1, -5, 2)
    o.flores(disco(11) - disco(8), 34); o.enredadera(.2, 2, 12, 8)
    return o.guardar((0, 1, 12))


BIBLIO = ["libros4", "libros4", "atril", "libros3", "mesa", "libros4", "maceton", "libros3", "libros4", "cofre", "libros4", "mesa", "libros4"]
TINTAS = ["tarros", "caldero", "tarros", "mesa", "barriles", "tarros", "caldero", "barriles", "loom", "tarros", "libros2"]
TALLER = ["stonecutter", "barriles", "crafting_table", "grindstone", "blast_furnace", "mesa", "barriles", "smithing_table", "tarros", "libros2"]
COCINA = ["fogon", "barriles", "smoker", "mesa_oak", "crafting_table", "caldero", "barriles", "composter", "maceton"]


def golem(o, x, y, z): o.ser(x, y, z, f"{ID}:lehmling")


# ---------------------------------------------------------------- 3. la torre rota: pantanos y selvas
def ruine():
    o = Obra("atelier_ruine", 31)
    musgo = mix(("mossy_cobblestone", 4), ("mossy_stone_bricks", 4), ("cobblestone", 2), ("cracked_stone_bricks", 2), ("stone_bricks", 3), ("mud_bricks", .8))
    tablas = mix(("oak_planks", 4), ("spruce_planks", 4), ("dark_oak_planks", 2), ("birch_planks", 1), mancha=1.5)
    s, i, g = disco(6), dentro(disco(6)), disco(7)
    for x, z in sorted(disco(11) - disco(6)):  # charcos con nenufares
        if azar(x // 3, z // 3, 5) < .45 and not (abs(x) < 3 and z > 0):
            o.pon(x, 0, z, "water")
            if azar(x, z, 6) < .25: o.pon(x, 1, z, "lily_pad")
        elif azar(x, z, 7) < .4: o.pon(x, 0, z, "mud" if azar(x, z, 8) < .5 else "grass_block")
    o.capa(disco(7), 0, musgo); o.macizo(i, 2, 14, "air")
    o.capa(i, 1, mix(("spruce_planks", 4), ("coarse_dirt", 2), ("mossy_cobblestone", 3), ("mud", 1), mancha=1.6))
    def alto(x, z): return min(14, 9.5 + 6 * math.cos(math.atan2(z, x) + PI * .65) + 1.8 * azar(x, z, 8))
    for x, z in sorted(borde(s)):
        h = int(alto(x, z))
        o.columna(x, z, 1, h, musgo)
        if h < 14 and azar(x, z, 2) < .7: o.pon(x, h + 1, z, *(("mossy_cobblestone_slab[type=bottom]",) if azar(x, z, 2) < .4 else (f"mossy_stone_brick_stairs[half=bottom,facing={o.r.choice(list(DIR))}]",)))
    o.pilastras(s, 7, .5, 1, 5, musgo, "mossy_stone_brick_stairs"); o.cornisa(s, 1, "mossy_cobblestone_stairs", "bottom")
    # puntales: lo que falta de muro lo sostienen vigas
    e = sorted(borde(s))
    for k in range(9):
        x, z = min(e, key=lambda q: abs(math.remainder(math.atan2(q[1], q[0]) - k * math.tau / 9, math.tau)))
        for y in range(int(alto(x, z)) + 1, 15): o.pon(x, y, z, "stripped_oak_log")
    # medio piso
    piso = {c for c in i if alto(*c) > 8.8 + azar(*c, 3)}
    o.capa(piso, 7, SUELO)
    for x, z in sorted(halo(piso) & i):
        if azar(x, z, 4) < .55: o.pon(x, 7, z, "spruce_slab", type="top")
    for z in (-3, 0): o.linea((-5, 6, z), (2, 6, z), "stripped_spruce_log[axis=x]")
    o.arco("south", 6, 2, 1, 3, "mossy_stone_brick_stairs")
    for u in (-1, 0, 1): o.pon(u, 1, 7, "mossy_cobblestone_stairs", facing="north", half="bottom")
    # el taller de tablas, mas ancho que la torre
    o.cornisa(s, 14, "spruce_stairs", "top"); o.capa(s, 14, tablas); o.capa(disco(8) - s, 15, tablas); o.capa(s, 15, tablas); o.cornisa(g, 14, "dark_oak_stairs", "top")
    o.cuerpo(g, 16, 20, tablas); o.postes(g, 12, PI / 12, 16, 20, "stripped_oak_log"); o.capa(borde(g), 20, "oak_log[axis=y]"); o.capa(i, 14, "air"); o.capa(dentro(g), 15, SUELO)
    copa = mix(("dark_oak_planks", 6), ("spruce_planks", 2), ("oak_planks", .8), mancha=1.8)
    radios = [9.4, 8.2, 7.3, 6.7, 6.2, 5.7, 5.2, 4.7, 4.2, 3.7, 3.2, 2.8, 2.4, 2, 1.7, 1.4, 1.1, .9, .8, .8]
    dx = [0] * 7 + [0, 1, 1, 2, 2, 3, 3, 4, 5, 6, 7, 8, 9]
    o.cono(radios, 21, copa, "dark_oak_stairs", "dark_oak_slab", desvio=lambda k: (-dx[k], dx[k] // 3), hueco=dentro(g))
    o.pon(-10, 40, 3, copa); o.pon(-10, 39, 3, "iron_chain", axis="y"); o.pon(-10, 38, 3, "lantern", hanging="true")
    for x, y, z in ((5, 24, 3), (4, 24, 4), (4, 25, 3), (-5, 26, -3), (2, 27, -5), (-3, 25, 6), (-4, 25, 5)): o.pon(x, y, z, ("oak_planks", "green_wool", "lime_wool")[(x + y) % 3]) if o.que(x, y, z) not in ("nada", "air") else None
    for d in ("south", "north", "west"):
        for u in (-1, 0, 1): o.en(d, u, 17, 7, "glass_pane"); o.en(d, u, 18, 7, "glass_pane" if u else "lime_stained_glass_pane"); o.en(d, u, 16, 8, "dark_oak_trapdoor", facing=d, half="top", open="false")
        o.en(d, 1, 17, 8, "potted_" + o.r.choice(["fern", "red_mushroom", "blue_orchid"]))
    o.buhardilla("east", 4, 7, 24, "oak_planks", "dark_oak_stairs", "dark_oak_planks", "lime_stained_glass_pane")
    # balcon con cubo
    porche = {q for q in disco(3.4, 7, 0) if q not in dentro(g)}
    o.cornisa(porche, 14, "spruce_stairs", "top"); o.capa(porche, 15, SUELO); [o.pon(x, 16, z, "oak_fence") for x, z in sorted(borde(porche) - g)]
    o.columna(9, 0, 11, 14, "iron_chain", axis="y"); o.pon(9, 10, 0, "water_cauldron", level=2)
    for z in (-3, 3): o.pon(9, 17, z, "lantern") if not o.libre(9, 16, z) else None
    # subir por lo que queda de escalera
    o.caracol(i, 2, 8, PI * .12, -1, baranda=None); o.caracol(i, 8, 16, None, -1, baranda=None); o.salida(16, 7, ("east",), "dark_oak")
    ig = dentro(g)
    o.dormir(ig, 16, "green")
    o.sala(ig, 16, ["libros4", "caldero", "tarros", "cofre", "libros4", "mesa", "barriles", "atril", "tarros", "crafting_table", "libros3", "maceton", "loom", "libros4", "tarros"], .4)
    o.alfombra(disco(3), 16, "lime", "green", "brown", "green"); o.lampara(0, 24, 0, 2)
    o.humero(-3, -4, 20, 30, mix(("cobblestone", 3), ("bricks", 2)))
    # abajo: el caldero de la bruja entre setas
    o.pon(0, 2, 0, "campfire", lit="true"); o.pon(0, 3, 0, "water_cauldron", level=3)
    for x in (2, -2): o.columna(x, 0, 2, 4, "oak_fence")
    o.linea((-2, 5, 0), (2, 5, 0), "stripped_oak_log[axis=x]"); o.pon(0, 4, 0, "iron_chain", axis="y")
    o.sala(i, 2, ["tarros", "barriles", "hueco", "caldero", "maceton", "hueco", "tarros", "barriles"], 2.2); o.sala(piso, 8, ["libros2", "barriles", "mesa", "tarros", "libros3", "hueco"], 2.6)
    for x, z in ((3, -3), (-3, 3), (2, 4), (4, 2)): o.si(x, 2, z, o.r.choice(["red_mushroom", "brown_mushroom", "fern"]))
    # raices y el arbol que la partio
    for p, q in (((5, 1, 4), (7, 6, 6)), ((7, 6, 6), (9, 9, 8)), ((6, 5, 5), (6, 9, 9))): o.linea(p, q, "oak_log")
    for x, z in ((6, 4), (4, 6), (7, 5), (5, 6)): o.columna(x, z, 1, 1 + (x + z) % 3, "oak_wood")
    o.copa(10, 10, 9, 3.4, "oak_leaves", 3); o.copa(6, 10, 10, 2.6, "oak_leaves", 3)
    o.seta(10, -5, 5, "red"); o.seta(-9, 6, 4, "brown")
    for x, z in ((-6, 9), (-5, 9), (-7, 8), (9, 2), (10, 3)): o.pon(x, 0, z, "mud"); o.columna(x, z, 1, 1 + (x * z) % 3, "sugar_cane")
    for x, y, z in ((8, 1, -2), (9, 1, -1), (8, 2, -2), (-3, 1, 9), (-2, 1, 10)): o.pon(x, y, z, musgo)
    senda(o, 8, 11); o.poste(2, 1, 10, 3, "west", "oak"); o.enredadera(.5, 2, 13, 2)
    for x, z in ((-4, 8), (3, 9)): o.ser(x, 1, z, "minecraft:frog", variant="minecraft:temperate", PersistenceRequired=True)
    return o.guardar((0, 1, 10))


# ---------------------------------------------------------------- 4. la torre de los tejados: taiga
def taiga():
    o = Obra("atelier_taiga", 41)
    pared = mix(("spruce_planks", 6), ("stripped_spruce_wood", 2), mancha=1.6)
    teja, tejas, viga = PIZARRA, "deepslate_tile_stairs", "stripped_dark_oak_log"
    n, m, q, c = cuadro(5), cuadro(4), cuadro(3), cuadro(2)
    o.capa(cuadro(7), 0, ZOCALO); o.capa(cuadro(6), 1, mix(("cobblestone", 3), ("stone_bricks", 3), ("andesite", 2))); o.cornisa(cuadro(6), 1, "cobblestone_stairs", "bottom")

    def cuerpo(s, r, y0, y1, medio):
        o.cuerpo(s, y0, y1, pared)
        for d in DIR:
            for u in (-r, -2, 2, r): o.columna(*Obra.rel(d, u, r), y0, y1, viga)
        for y in medio: o.capa(borde(s), y, "dark_oak_log[axis=y]")

    def faldon(r0, r1, y, a):
        """Tejadillo que rodea la torre, con un hastial y cabeza de dragon en cada cara."""
        for k, r in enumerate(range(r0, r1 - 1, -1)):
            for x, z in sorted(borde(cuadro(r))):
                o.pon(x, y + k, z, tejas, facing=hacia(x, z) if abs(x) != abs(z) else ("west" if x > 0 else "east"), half="bottom")
                if k: o.si(x, y + k - 1, z, teja)
        for d in DIR:
            o.aguilon(d, r1, r0 + 1, y, a, tejas, teja, pared, planos=(r0,))
            o.en(d, 0, y + a + 1, r0 + 1, "dark_oak_planks"); o.en(d, 0, y + a + 1, r0 + 2, "dark_oak_stairs", facing=OP[d], half="top"); o.en(d, 0, y + a + 2, r0 + 2, "dark_oak_stairs", facing=d, half="bottom")
            o.en(d, 0, y + a - 2, r0, "light_blue_stained_glass"); o.en(d, 0, y - 1, r0 + 1, "lantern", hanging="true") if a > 2 else None

    o.cuerpo(n, 2, 5, mix(("cobblestone", 3), ("stone_bricks", 3), ("andesite", 1))); cuerpo(n, 5, 5, 15, (8, 15))
    for d in DIR:
        for u in (-5, 5): o.columna(*Obra.rel(d, u, 6), 1, 4, ZOCALO); o.en(d, u, 5, 6, "cobblestone_stairs", facing=OP[d], half="bottom")
    faldon(7, 6, 8, 2); faldon(7, 4, 16, 3)
    cuerpo(m, 4, 17, 26, (22, 26)); faldon(6, 3, 27, 3)
    cuerpo(q, 3, 28, 34, (34,)); faldon(5, 3, 35, 2)
    for y in range(36, 41):  # linterna abierta
        for x, z in sorted(c): o.pon(x, y, z, viga if abs(x) == 2 and abs(z) == 2 else teja if y == 36 else "spruce_fence" if y == 37 and 2 in (abs(x), abs(z)) else "air")
    y = 41
    for r in (4, 3, 2, 1):  # aguja: cada hilada dos bloques de alto
        o.tejado([cuadro(r), cuadro(r - 1)], y, teja, tejas, hueco=False)
        if r < 4: o.capa(cuadro(r), y - 1, teja)
        y += 2
    o.columna(0, 0, 41, 50, "dark_oak_log"); o.pon(0, 51, 0, "lightning_rod", facing="up"); o.lampara(0, 40, 0, 2)
    # pisos
    i, im, iq = dentro(n), dentro(m), dentro(q)
    for s, h in ((i, 1), (i, 8), (im, 15), (im, 21), (iq, 28)): o.capa(s, h, SUELO)
    o.capa(i - im, 15, teja)
    k, f = "dark_oak_slab", "dark_oak_fence"
    o.puerta(0, 2, 5, "south", "dark_oak"); o.pon(0, 4, 5, viga, axis="x")
    for u in (-1, 1): o.columna(u, 6, 2, 4, viga); o.pon(u, 1, 6, ZOCALO)
    o.aguilon("south", 6, 7, 5, 2, tejas, teja, pared, planos=(6,)); o.pon(0, 4, 6, "lantern", hanging="true")
    for x in (-1, 0, 1): o.pon(x, 1, 7, "cobblestone_stairs", facing="north", half="bottom"); o.pon(x, 0, 8, ZOCALO)
    o.caracol(i, 2, 9, -PI * .98, 1, k, f); o.caracol(im, 9, 16, None, 1, k, f); o.caracol(im, 16, 22, None, 1, k, None); o.caracol(iq, 22, 29, None, 1, k, None)
    for d in ("north", "east", "west"): x, z = Obra.rel(d, 0, 5); o.ventana(x, 4, z, d, 2, marco="spruce", postigos=False, dintel="cobblestone_stairs")
    for d in DIR:
        for u in (-1, 0, 1): o.columna(*Obra.rel(d, u, 5), 12, 13, "glass_pane"); o.columna(*Obra.rel(d, u, 4), 23, 24, "light_blue_stained_glass_pane" if u else "glass_pane")
        o.columna(*Obra.rel(d, 0, 4), 19, 20, "glass_pane"); o.columna(*Obra.rel(d, 0, 3), 31, 32, "light_blue_stained_glass_pane")
    o.sala(i, 2, ["fogon", "barriles", "mesa", "libros4", "crafting_table", "caldero", "barriles", "smoker", "libros3", "maceton", "tarros", "libros4", "barriles", "loom"], .5)
    o.sala(i, 9, BIBLIO, .2); o.sala(im, 16, TINTAS[:9], .2); o.dormir(im, 22, "blue"); o.sala(im, 22, ["libros3", "tarros", "mesa", "libros3", "barriles", "maceton"], .2); o.sala(iq, 29, ["cofre", "libros3", "cartography_table", "tarros", "libros2"], .2)
    o.alfombra(c, 2, "gray", "light_gray", "blue"); o.alfombra(c, 9, "blue", "light_blue", "white"); o.alfombra(c, 22, "light_blue", "white")
    o.lampara(-3, 7, 3); o.lampara(3, 7, -3); o.lampara(0, 7, 0); o.lampara(0, 14, 0, 2); o.lampara(0, 20, 0); o.lampara(0, 27, 0, 2); o.lampara(0, 34, 0, 2)
    for x in (-3, 3): o.estandarte(x, 7, 6, "south", "blue"); o.estandarte(x, 14, 6, "south", "light_blue")
    # al pie
    senda(o, 8, 13); o.poste(2, 1, 11, 3, "west")
    o.pino(10, 6, 9); o.pino(-10, -7, 12); o.pino(-9, 8, 7)
    for x, z in ((-6, 9), (-7, 8), (5, 10), (-5, 10)): o.pon(x, 0, z, "grass_block"); o.pon(x, 1, z, "sweet_berry_bush", age=3)
    for x, z in ((8, -4), (9, -3), (8, -5), (-8, 2)): o.pon(x, 0, z, "podzol"); o.pon(x, 1, z, "fern")
    for x, y, z in ((9, 1, -8), (8, 1, -8), (9, 2, -8)): o.pon(x, y, z, "mossy_cobblestone")
    o.ser(3, 1, 10, "minecraft:fox", Type="red", PersistenceRequired=True); golem(o, 1, 2, 1)
    return o.guardar((0, 1, 11))


# ---------------------------------------------------------------- 5. el faro: costas
def faro(anexo=False):
    o = Obra("atelier_faro" + "_anexo" * anexo, 51)
    blanco = mix(("white_concrete", 9), ("polished_diorite", 1), ("diorite", .5))
    def piel(x, y, z): return ("cyan_concrete" if azar(x, y, z, 1) < .8 else "cyan_terracotta") if (2 * math.atan2(z, x) / math.tau + y / 10) % 1 < .42 else blanco(x, y, z)
    a, b, c, l = disco(6), disco(5), disco(4), disco(3)
    verde, verdes, verdel = "waxed_oxidized_cut_copper", "waxed_oxidized_cut_copper_stairs", "waxed_oxidized_cut_copper_slab"
    o.capa(disco(8), 0, ZOCALO); o.capa(disco(7), 1, ZOCALO); o.cornisa(disco(7), 1, "cobblestone_stairs", "bottom")
    o.cuerpo(a, 2, 9, grado(3, 5, PIEDRA, piel)); o.cuerpo(b, 10, 17, piel); o.cuerpo(c, 18, 26, piel)
    for s, y in ((b, 10), (c, 18)): o.cornisa(s, y, "polished_diorite_stairs", "bottom")
    for s, y in ((a, 9), (b, 17)): o.capa(borde(s), y, "polished_andesite")
    # balcon y linterna
    o.cornisa(c, 24, "polished_andesite_stairs", "top"); o.cornisa(disco(5), 25, "polished_andesite_stairs", "top"); o.capa(disco(5) - c, 25, "polished_andesite")
    o.capa(disco(6) - dentro(c), 26, "polished_andesite"); o.capa(borde(disco(6)), 27, "waxed_oxidized_copper_bars")
    o.cuerpo(l, 27, 32, "light_blue_stained_glass"); o.capa(borde(l), 27, verde); o.capa(borde(l), 32, verde)
    o.postes(l, 4, PI / 4, 27, 32, "waxed_oxidized_chiseled_copper")
    y = o.cono([4.7, 4.1, 3.7, 3.1, 2.3, 1.3, .8] if anexo else [4.8, 4, 3.6, 3.3, 3, 2.8, 2.5, 2.3, 2, 1.8, 1.5, 1.3, 1, .8, .8, .8], 33, verde, verdes, verdel, hueco=dentro(l))
    o.pon(0, y, 0, "waxed_oxidized_copper_grate"); o.pon(0, y + 1, 0, "lightning_rod", facing="up")
    ia, ib, ic, il = dentro(a), dentro(b), dentro(c), dentro(l)
    o.capa(ia, 1, SUELO); o.capa(ia, 9, SUELO); o.capa(ib, 17, SUELO); o.capa(ic, 22, SUELO); o.capa(ic, 26, "polished_andesite")
    o.arco("north", 3, 27, 0, 2, verdes); o.fijo |= {(0, 27, -2), (0, 27, -4)}
    o.puerta(0, 2, 6, "south", "oak")
    if anexo: o.puerta(6, 2, 0, "east", "oak"); o.pon(7, 1, 0, SUELO)
    for x in (-1, 0, 1): o.pon(x, 1, 7, "cobblestone_stairs", facing="north", half="bottom")
    o.aguilon("south", 7, 8, 4, 2, "oak_stairs", "oak_planks", blanco, planos=(7,)); o.pon(0, 4, 7, "lantern", hanging="true")
    o.caracol(ib, 2, 10, PI * .72, 1, "oak_slab", "oak_fence"); o.caracol(ic, 10, 18, None, 1, "oak_slab", None); o.caracol(ic, 18, 23, None, 1, "oak_slab", None)
    o.columna(-3, 0, 23, 26, "polished_andesite"); o.escala(-2, 0, "east", 23, 27)
    o.pon(0, 27, 0, "waxed_chiseled_copper"); o.pon(0, 28, 0, "jack_o_lantern", facing="south"); o.pon(0, 29, 0, "waxed_copper_grate"); o.pon(0, 30, 0, "jack_o_lantern", facing="north"); o.pon(0, 31, 0, "waxed_chiseled_copper"); o.columna(0, 0, 32, 34, "iron_chain", axis="y")
    for x, z in halo({(0, 0)}):
        if x * z: o.pon(x, 30, z, "glass_pane"); o.pon(x, 29, z, "glass_pane")
    for d in ("north", "west") if anexo else ("north", "east", "west"):
        x, z = Obra.rel(d, 0, 6); o.ventana(x, 5, z, d, 2, marco="oak", dintel="polished_diorite_stairs", flor="cornflower")
    for d in DIR: x, z = Obra.rel(d, 0, 5); o.ventana(x, 12, z, d, 2, marco="oak", dintel="polished_diorite_stairs")
    for d in DIR: x, z = Obra.rel(d, 0, 4); o.ventana(x, 20, z, d, 2, marco="oak", dintel="polished_diorite_stairs", postigos=False)
    o.sala(ia, 2, TINTAS, .4); o.sala(ib, 10, BIBLIO[:10], .5); o.sala(ic, 18, ["cartography_table", "libros3", "mesa_oak", "tarros", "libros3", "barriles"], .5); o.sala(ic, 23, ["barriles", "cofre", "tarros"], .8)
    o.alfombra(ia, 2, "white", "light_blue", "cyan"); o.alfombra(ib, 10, "cyan", "white")
    for y, k in ((8, 0), (16, 0), (21, 0), (25, 1)): o.lampara(k, y, 0)
    o.papeles(ib, 10, 4)
    if anexo:
        # casa del farero
        h = rect(8, -4, 15, 4)
        o.capa(rect(7, -5, 16, 5), 0, ZOCALO)
        for x, z in sorted(h):
            e = x in (8, 15) or abs(z) == 4
            o.pon(x, 1, z, ZOCALO if e else SUELO)
            for y in range(2, 6): o.pon(x, y, z, (PIEDRA if y == 2 else YESO) if e else "air")
        for x, z in ((8, -4), (8, 4), (15, -4), (15, 4), (11, 4), (11, -4), (15, 0)): o.columna(x, z, 1, 5, "stripped_oak_log")
        torre = {k: v for k, v in o.b.items() if (k[0], k[2]) in disco(7)}
        o.dos_aguas(8, -4, 15, 4, 6, "x", "bricks", "brick_stairs", ROBLE)
        o.b.update(torre)
        o.arco("east", 8, 2, 0, 2, "oak_stairs"); o.pon(7, 2, 0, "air"); o.pon(7, 3, 0, "air"); o.pon(7, 4, 0, "oak_planks")
        for z in (-1, 1): o.columna(7, z, 2, 3, "oak_planks")
        o.puerta(13, 2, 4, "south", "oak"); o.pon(13, 1, 5, "cobblestone_stairs", facing="north", half="bottom"); o.pon(12, 1, 5, "cobblestone_stairs", facing="north", half="bottom"); o.pon(14, 1, 5, "cobblestone_stairs", facing="north", half="bottom")
        o.ventana(9, 3, 4, "south", 2, marco="oak", flor="poppy"); o.ventana(15, 3, 2, "east", 2, marco="oak", flor="allium"); o.ventana(15, 3, -2, "east", 2, marco="oak", flor="oxeye_daisy"); o.ventana(13, 3, -4, "north", 2, marco="oak"); o.pon(15, 8, 0, "light_blue_stained_glass_pane")
        o.humero(9, -3, 2, 13)
        casa = rect(9, -3, 14, 3)
        o.fijo.add((9, 2, 0)); o.fijo.add((10, 2, 0))
        o.sala(casa, 2, ["fogon", "barriles", "mesa_oak", "libros3", "crafting_table", "hueco", "libros3", "barriles", "smoker", "caldero"], .8)
        o.dormir(casa, 2, "red"); o.alfombra(rect(10, -2, 13, 2), 2, "red", "white"); o.lampara(12, 7, 0)
        # muelle seco, barca y cajas
        for z in range(8, 16):
            for x in (-1, 0, 1): o.pon(x, 0, z, SUELO)
            if z % 3 == 0:
                for x in (-2, 2): o.pon(x, 0, z, "oak_log"); o.pon(x, 1, z, "oak_log"); o.pon(x, 2, z, "oak_fence" if z != 15 else "lantern")
        for x, y, z in ((-5, 1, 9), (-6, 1, 9), (-5, 2, 9), (-5, 1, 10), (-9, 1, 3)): o.pon(x, y, z, "barrel", facing=o.r.choice(["up", "south", "west"]))
        o.pon(-6, 1, 10, "dried_kelp_block"); o.pon(-7, 1, 9, "dried_kelp_block")
        for z in (4, 7): o.columna(-9, z, 1, 3, "oak_fence")
        o.linea((-9, 3, 4), (-9, 3, 7), "oak_fence"); [o.pon(-9, 2, z, "iron_chain", axis="y") for z in (5, 6)]
        o.ser(5, 1, 11, "minecraft:oak_boat")
        for x, z in ((-8, -5), (-9, -3), (-7, -7), (3, -9), (0, -10), (9, 9)): o.pon(x, 0, z, ZOCALO); o.pon(x, 1, z, ZOCALO); o.pon(x, 2, z, "cobblestone_slab", type="bottom") if x % 2 else None
    else:
        # al pie: rocas y pasarela corta
        for z in range(9, 13):
            for x in (-1, 0, 1): o.pon(x, 0, z, SUELO)
        for x in (-2, 2):
            for z in (9, 12): o.pon(x, 0, z, "oak_log"); o.pon(x, 1, z, "oak_log"); o.pon(x, 2, z, "lantern" if z == 12 else "oak_fence")
        for x, y, z in ((-5, 1, 8), (-6, 1, 8), (-5, 2, 8)): o.pon(x, y, z, "barrel", facing=o.r.choice(["up", "south", "west"]))
        for x, z, h in ((-8, -5, 2), (-9, -4, 1), (-7, -7, 3), (3, -9, 1), (0, -10, 2), (9, 6, 1), (8, -6, 2), (9, -5, 1)): o.pon(x, 0, z, ZOCALO); o.columna(x, z, 1, h, ZOCALO); o.pon(x, h + 1, z, "cobblestone_slab", type="bottom")
    o.flores(disco(12) - disco(8), 14, FLORES[:4] + ["short_grass", "short_grass"])
    return o.guardar((0, 1, 11))


# ---------------------------------------------------------------- 6. el minarete: desierto, sabana y tierras baldias
def minarete():
    o = Obra("atelier_minarete", 61)
    arena = mix(("smooth_sandstone", 7), ("sandstone", 3), ("cut_sandstone", 2))
    esc, verde, verdes = "sandstone_stairs", "waxed_oxidized_cut_copper", "waxed_oxidized_cut_copper_stairs"
    def cenefa(x, y, z): return ("cyan_terracotta", "white_terracotta", "orange_terracotta", "white_terracotta")[(x + z) % 4]
    q, t, u = cuadro(5), disco(4), disco(3)
    o.capa(cuadro(7), 0, "sandstone"); o.capa(cuadro(6), 1, "cut_sandstone"); o.cornisa(cuadro(6), 1, esc, "bottom")
    # cuerpo cuadrado, en talud
    o.cuerpo(q, 2, 16, arena); o.capa(borde(q), 2, "cut_red_sandstone"); o.capa(borde(q), 9, cenefa); o.capa(borde(q), 10, "chiseled_sandstone"); o.capa(borde(q), 15, cenefa)
    for d in DIR:
        for k in (-5, -4, 4, 5): o.columna(*Obra.rel(d, k, 6), 1, 7, arena); o.en(d, k, 8, 6, esc, facing=OP[d], half="bottom")
        for k in (-3, 3): o.columna(*Obra.rel(d, k, 5), 11, 14, "cut_red_sandstone")
    o.cornisa(q, 16, esc, "top"); o.capa(cuadro(6), 17, "cut_sandstone"); o.capa(borde(cuadro(6)), 18, "smooth_sandstone"); o.almenas(cuadro(6), 19, "sandstone_wall", "sandstone_slab")
    for x in (-5, 5):  # cupulillas en las esquinas de la azotea
        for z in (-5, 5): o.macizo(cuadro(1, x, z), 17, 20, arena); o.capa(cuadro(1, x, z), 20, cenefa); o.bulbo([1, 1.5, 1.5, 1, .5], 21, verde, verdes, (x, z)); o.pon(x, 26, z, "lightning_rod", facing="up")
    # portada en punta
    for k in range(-3, 4):
        for y in range(1, 12): o.en("south", k, y, 6, "cut_sandstone" if abs(k) == 3 and y < 11 else cenefa if y in (9, 11) else arena)
        o.en("south", k, 12, 6, "sandstone_wall" if k % 2 else "sandstone_slab")
    for k in range(-1, 2):
        for y in range(2, 7 - abs(k)): o.en("south", k, y, 6, "air")
        if k: o.en("south", k, 6, 6, esc, facing=OP[IZQ["south"]] if k < 0 else IZQ["south"], half="top")
        o.pon(k, 1, 7, esc, facing="north", half="bottom")
    o.puerta(0, 2, 5, "south", "acacia"); o.pon(0, 4, 5, "cyan_stained_glass_pane"); o.pon(0, 5, 5, "orange_stained_glass_pane"); o.pon(0, 6, 6, "lantern", hanging="true")
    vid = lambda k, h: ("orange", "cyan", "yellow")[(k + h) % 3] + "_stained_glass_pane"
    for d in ("north", "east", "west"): o.vidriera(d, 5, 4, 1, 4, vid, esc)
    for d in DIR: o.vidriera(d, 5, 12, 1, 3, vid, esc)
    # fuste redondo con rosca de arenisca roja
    o.cuerpo(t, 18, 33, arena)
    for y in (22, 30): o.capa(borde(t), y, cenefa); o.capa(borde(t), y + 1, "chiseled_sandstone")
    for y in range(18, 33):
        for x, z in sorted(borde(t)):
            if y not in (22, 23, 30, 31) and (3 * math.atan2(z, x) / math.tau + y / 7) % 1 < .16: o.pon(x, y, z, "red_sandstone")

    def balcon(y):
        o.cornisa(t, y - 2, esc, "top"); o.capa(disco(5) - t, y - 1, "smooth_sandstone"); o.cornisa(disco(5), y - 1, esc, "top")
        o.capa(disco(6) - dentro(t), y, "cut_sandstone"); o.capa(borde(disco(6)), y + 1, "sandstone_wall")
        for d in DIR: o.en(d, 0, y + 2, 6, "lantern")
    balcon(25); balcon(33)
    # templete y cupula de bulbo
    o.cuerpo(u, 34, 39, "air"); o.capa(borde(u), 38, "cut_sandstone"); o.capa(borde(u), 39, cenefa); o.postes(u, 8, PI / 8, 34, 38, "chiseled_sandstone"); o.cornisa(u, 39, esc, "top")
    o.bulbo([3.4, 4, 4.4, 4.4, 4, 3.4, 2.7, 2, 1.3, .8, .8], 40, verde, verdes)
    o.pon(0, 51, 0, "waxed_chiseled_copper"); o.pon(0, 52, 0, "waxed_copper_grate"); o.pon(0, 53, 0, "lightning_rod", facing="up")
    # pisos
    iq, it, l = dentro(q), dentro(t), "sandstone_slab"
    o.capa(iq, 1, mix(("cut_sandstone", 3), ("terracotta", 1.5), ("orange_terracotta", 1), mancha=1.2)); o.capa(iq, 9, SUELO); o.capa(iq, 17, "cut_sandstone"); o.capa(it, 25, SUELO); o.capa(it, 33, "cut_sandstone")
    o.caracol(iq, 2, 10, PI * .8, 1, l, "acacia_fence"); o.caracol(it, 10, 18, None, 1, l, None); o.caracol(it, 18, 26, None, 1, l, None); o.caracol(it, 26, 34, None, 1, l, None)
    for d in DIR: o.columna(*Obra.rel(d, 0, 4), 20, 21, "orange_stained_glass_pane"); o.columna(*Obra.rel(d, 0, 4), 28, 29, "cyan_stained_glass_pane")
    o.salida(18, 4, DIR, "acacia"); o.salida(26, 4, DIR, "acacia")
    o.sala(iq, 2, ["tarros", "caldero", "libros4", "mesa_acacia", "tarros", "barriles", "libros4", "maceton", "fogon", "crafting_table", "tarros", "libros4"], .6)
    o.sala(iq, 10, ["libros4", "libros4", "atril", "mesa_acacia", "libros4", "maceton", "cartography_table", "libros4", "tarros", "libros4"], .4)
    o.sala(it, 18, ["maceton", "barriles", "tarros"], 1.5); o.sala(it, 26, ["libros3", "tarros", "mesa_acacia", "libros2"], .5); o.dormir(iq, 10, "orange")
    o.cofre(0, 34, 0, "south")
    o.alfombra(iq, 2, "orange", "white", "red"); o.alfombra(iq, 10, "red", "orange", "yellow")
    for x, z in ((3, 3), (-3, -3)): o.lampara(x, 8, z); o.lampara(x, 16, z)
    o.lampara(0, 24, 0); o.lampara(0, 32, 0); o.lampara(0, 40, 0, 3); golem(o, 1, 10, 1)
    # al pie: palmeras y macetas
    for x, z in sorted(disco(9)): o.pon(x, 0, z, "smooth_sandstone" if azar(x, z) < .3 else "sand") if (x, 0, z) not in o.b and azar(x, z, 3) < .5 else None
    for z in range(8, 13): [o.pon(x, 0, z, "cut_red_sandstone" if x else "cut_sandstone") for x in (-1, 0, 1)]
    for x, z in ((8, 7), (-10, 5)):
        o.pon(x, 0, z, "grass_block")
        for y in range(1, 9): o.pon(x + (y > 4), y, z, "stripped_jungle_log" if y % 3 else "jungle_log")
        o.pon(x + 1, 9, z, "jungle_leaves", persistent="true")
        for a, b in DIR.values():
            for k in range(1, 5): o.si(x + 1 + a * k, 9 - (k > 2) - (k > 3), z + b * k, "jungle_leaves", persistent="true")
        for a, b in ((1, 1), (1, -1), (-1, 1), (-1, -1)): o.si(x + 1 + a, 9, z + b, "jungle_leaves", persistent="true"); o.si(x + 1 + 2 * a, 8, z + 2 * b, "jungle_leaves", persistent="true")
    for x in (-3, 3): o.columna(x, 10, 1, 2, "sandstone_wall"); o.pon(x, 3, 10, "lantern"); o.pon(x, 1, 7, "decorated_pot", facing="south")
    for x, z in ((8, -5), (-7, -8)): o.pon(x, 0, z, "sand"); o.columna(x, z, 1, 2 + x % 2, "cactus")
    return o.guardar((0, 1, 10))


# ---------------------------------------------------------------- 7. el observatorio: nieve
def observatorio(anexo=False):
    o = Obra("atelier_observatorio" + "_anexo" * anexo, 71)
    baja = mix(("deepslate_bricks", 5), ("cobbled_deepslate", 3), ("cracked_deepslate_bricks", 1), ("deepslate_tiles", 1))
    alta = mix(("stone_bricks", 7), ("andesite", 2), ("polished_andesite", 2), ("cracked_stone_bricks", 1))
    piel = grado(7, 15, baja, alta)
    a, m, tc = disco(8), disco(7), (-7, -5)
    t = disco(3, *tc)
    o.capa(disco(10), 0, ZOCALO); o.capa(disco(9), 1, baja); o.cornisa(disco(9), 1, "cobbled_deepslate_stairs", "bottom")
    o.cuerpo(a, 2, 8, piel); o.cuerpo(m, 9, 26, piel); o.cornisa(m, 9, "deepslate_brick_stairs", "bottom")
    for p in o.pilastras(a, 10, PI / 10, 1, 10, baja, "deepslate_brick_stairs"): pass
    o.pilastras(m, 10, PI / 10, 9, 21, piel, "stone_brick_stairs")
    for y in (14, 20): o.capa(borde(m), y, "polished_deepslate")
    if anexo:  # torreta desde el suelo
        o.capa(disco(4, *tc), 0, ZOCALO)
        o.macizo(borde(t) - dentro(m), 1, 33, piel); o.macizo(dentro(t), 1, 33, "air")
        for y in (14, 20, 27): o.capa(borde(t) - dentro(m), y, "polished_deepslate")
        for y in (1, 8, 14, 20, 26): o.capa(dentro(t), y, SUELO)
    else:  # torreta colgada
        for k, r in enumerate((.8, 1.4, 2, 2.6, 3)): o.bulbo([r], 13 + k, "polished_deepslate" if k % 2 else "deepslate_bricks", "deepslate_brick_stairs", tc, False)
        o.macizo(borde(t) - dentro(m), 18, 33, piel); o.macizo(dentro(t), 18, 33, "air"); o.capa(dentro(t), 20, SUELO); o.capa(dentro(t), 26, SUELO)
        o.capa(borde(t) - dentro(m), 27, "polished_deepslate"); o.macizo(dentro(t) - dentro(m), 18, 19, "stone_bricks")
    # balcon de la cupula
    o.cornisa(m, 24, "stone_brick_stairs", "top"); o.capa(disco(8) - m, 25, "stone_bricks"); o.cornisa(disco(8), 25, "stone_brick_stairs", "top")
    o.capa(disco(9) - dentro(m), 26, "polished_andesite"); o.capa(borde(disco(9)) - t, 27, "stone_brick_wall")
    for k in range(8):
        x, z = round(9 * math.cos(k * PI / 4 + PI / 8)), round(9 * math.sin(k * PI / 4 + PI / 8))
        if (x, z) not in t: o.pon(x, 27, z, "polished_deepslate"); o.pon(x, 28, z, "lantern")
    # cupula de cristal con nervios de cobre
    cob, cobs = "waxed_weathered_cut_copper", "waxed_oxidized_cut_copper"
    capas = [disco(7), disco(7)] + [disco(math.sqrt(max(0, 7.2 ** 2 - k * k)) - .2) for k in range(1, 8)]
    for k, s in enumerate(capas):
        n = capas[k + 1] if k + 1 < len(capas) else set()
        for x, z in sorted(s):
            if (x, z) in dentro(s) and (x, z) in n: o.pon(x, 27 + k, z, "air"); continue
            g = math.atan2(z, x) / (PI / 4)
            costilla = k in (0, 4) or not n or abs(g - round(g)) * math.hypot(x, z) * PI / 4 < .55
            o.pon(x, 27 + k, z, (cobs if (x + z + k) % 3 else cob) if costilla else "light_blue_stained_glass" if azar(x, k, z) < .7 else "glass")
    # torreta otra vez por encima de la cupula, y su aguja
    o.macizo(borde(t), 27, 33, piel); o.macizo(dentro(t), 27, 33, "air")
    o.cornisa(t, 32, "deepslate_brick_stairs", "top"); o.capa(borde(t), 33, "polished_deepslate")
    o.cono([4.5, 3.7, 3.2, 2.8, 2.5, 2.2, 1.9, 1.6, 1.3, 1, .8, .8, .8], 34, PIZARRA, "deepslate_tile_stairs", "deepslate_tile_slab", tc, hueco=dentro(t))
    o.pon(*(-7, 47, -5), "waxed_oxidized_chiseled_copper"); o.pon(-7, 48, -5, "lightning_rod", facing="up")
    # telescopio
    for x, y, z in list(o.b):
        if abs(x) <= 1 and z >= 2 and 30 <= y <= 36 and o.que(x, y, z).endswith(("glass", "copper")): o.pon(x, y, z, "air")
    o.tubo((0, 29, -3), (0, 34, 2), 1.3, "waxed_exposed_cut_copper"); o.tubo((0, 33, 1), (0, 40, 8), 1.7, "waxed_cut_copper")
    o.tubo((0, 36, 4), (0, 36.6, 4.6), 2.2, "waxed_oxidized_cut_copper"); o.tubo((0, 40, 8), (0, 41, 9), 2.2, "waxed_oxidized_cut_copper"); o.tubo((0, 41, 9), (0, 41.6, 9.6), 1.3, "light_blue_stained_glass")
    o.columna(0, 0, 27, 30, "waxed_oxidized_chiseled_copper")
    for d, (x, z) in DIR.items(): o.pon(x, 27, z, "waxed_oxidized_cut_copper_stairs", facing=OP[d], half="bottom")
    o.pon(0, 28, -4, "spruce_trapdoor", facing="north", half="top", open="false")
    # roseton y ventanas
    for u in range(-4, 5):
        for v in range(-4, 5):
            r = math.hypot(u, v)
            if r <= 2.3: o.en("south", u, 18 + v, 7, "yellow_stained_glass" if r < 1 else "light_blue_stained_glass" if (u * v == 0) else "blue_stained_glass")
            elif r <= 3.4: o.en("south", u, 18 + v, 8, "polished_andesite" if u and v else "chiseled_stone_bricks")
    vid = lambda k, h: ("light_blue" if (k + h) % 2 else "white") + "_stained_glass_pane"
    for d in ("north", "east", "south"): o.vidriera(d, 7, 10, 1, 4, vid, "stone_brick_stairs")
    for d in ("north", "east"): o.vidriera(d, 8, 4, 1, 3, vid, "deepslate_brick_stairs"); o.vidriera(d, 7, 16, 1, 4, vid, "stone_brick_stairs"); o.vidriera(d, 7, 22, 0, 2, vid, "stone_brick_stairs")
    for y in (4, 10, 16, 22, 29) if anexo else (22, 29): o.pon(-10, y, -5, "light_blue_stained_glass_pane"); o.pon(-10, y + 1, -5, "light_blue_stained_glass_pane"); o.pon(-7, y + 1, -8, "light_blue_stained_glass_pane"); o.pon(-7, y, -8, "light_blue_stained_glass_pane")
    # pisos
    ia, im = dentro(a), dentro(m)
    o.capa(ia, 1, mix(("polished_deepslate", 3), ("polished_andesite", 3), ("deepslate_tiles", 1), mancha=1.2))
    for y in (8, 14, 20): o.capa(im, y, SUELO)
    o.capa(im, 26, "polished_deepslate")
    for x, z in sorted(im):
        g, r = math.atan2(z, x) / (PI / 4), math.hypot(x, z)
        if r > 5.4: o.pon(x, 26, z, "light_blue_concrete")
        elif r and abs(g - round(g)) * r < .35 and r < (5.4 if round(g) % 2 == 0 else 3.4): o.pon(x, 26, z, "white_concrete" if r > 2 else "yellow_concrete")
    for y in (2, 9, 15, 21, 27) if anexo else (21, 27):  # pasos entre torre y torreta
        for x, z in sorted((borde(a if y == 2 else m) | borde(m)) & t | borde(t) & (ia if y == 2 else im)):
            if (x, z) in dentro(t) or math.hypot(x - tc[0] - 2, z - tc[1] - 1.5) < 1.6:
                o.pon(x, y - 1, z, SUELO)
                for q in range(3): o.pon(x, y + q, z, "air"); o.fijo.add((x, y + q, z))
    o.puerta(0, 2, 8, "south", "spruce"); o.pon(0, 4, 8, "chiseled_stone_bricks")
    o.aguilon("south", 9, 10, 4, 3, "deepslate_tile_stairs", PIZARRA, alta, planos=(9,)); o.arco("south", 9, 2, 1, 3, "stone_brick_stairs"); o.pon(0, 4, 9, "lantern", hanging="true")
    for x in (-2, 2): o.columna(x, 10, 1, 4, "stone_brick_wall"); o.pon(x, 0, 10, ZOCALO)
    for x in (-1, 0, 1): o.pon(x, 1, 10, "cobbled_deepslate_stairs", facing="north", half="bottom"); o.pon(x, 0, 10, ZOCALO)
    o.caracol(im, 2, 9, -PI * .12); o.caracol(im, 9, 15)
    o.caracol(im, 15, 21); o.caracol(im, 21, 27)
    o.salida(27, 7, ("east", "south", "north"), "spruce")
    o.sala(ia, 2, COCINA + ["libros3", "mesa", "libros3", "barriles", "tarros", "loom"], .5); o.sala(im, 9, BIBLIO + ["libros4", "libros4"], .3)
    o.sala(im, 15, TINTAS + ["libros3", "atril", "cartography_table"], .3); o.sala(im, 21, TALLER + ["libros4", "maceton", "cofre"], .3)
    o.sala(im, 27, ["mesa", "barriles", "cartography_table", "mesa", "tarros"], .5)
    o.cama(-8, 21, -6, "west", "light_blue"); o.pon(-7, 21, -7, "barrel", facing="up"); o.libros(-9, 27, -5, "east", 4)
    if anexo: o.libros(-6, 9, -7, "south", 3); o.libros(-9, 9, -5, "east", 4); o.pon(-8, 15, -6, "loom", facing="east"); o.pon(-8, 2, -6, "decorated_pot", facing="south")
    for y in (7, 13, 25): o.lampara(3, y, -2); o.lampara(-3, y, 2); o.lampara(-7, y, -5) if anexo or y == 25 else None
    # planetario colgado
    o.columna(0, 0, 18, 19, "iron_chain", axis="y"); o.pon(0, 17, 0, "yellow_concrete")
    for d, k, c in (("east", 2, "light_blue"), ("north", 3, "orange"), ("west", 3, "cyan"), ("south", 2, "white")): x, z = Obra.rel(d, 0, k); o.pon(x, 19, z, "iron_chain", axis="y"); o.pon(x, 18, z, c + "_wool")
    for y, cs in ((2, ("light_blue", "white", "blue")), (9, ("blue", "light_blue", "white", "blue")), (21, ("gray", "light_gray"))): o.alfombra(disco(3), y, *cs)
    o.mesas(rect(-1, -1, 1, 1), 15, "spruce"); o.papeles(im, 15, 5); golem(o, 1, 21, 1); golem(o, 2, 2, 5)
    for x in (-3, 3): o.estandarte(x, 7, 9, "south", "blue") if o.que(x, 7, 8) not in ("nada", "air") else None
    # fuera: pinos, muneco, estanque helado
    senda(o, 11, 16)
    o.pino(12, 9, 10); o.pino(-13, 6, 12); o.pino(11, -10, 13); o.pino(-9, 12, 8)
    for x, z in sorted(disco(2.6, 6, 13)): o.pon(x, 0, z, "ice")
    o.pon(-5, 1, 12, "snow_block"); o.pon(-5, 2, 12, "snow_block"); o.pon(-5, 3, 12, "carved_pumpkin", facing="south"); o.pon(-6, 2, 12, "spruce_fence")
    for x in (-3, 3): o.poste(x, 1, 14, 3, "east" if x < 0 else "west")
    for x, y, z in ((11, 1, 0), (11, 1, 1), (11, 1, -1), (11, 2, 0), (11, 2, 1)): o.pon(x, y, z, "spruce_log", axis="x")
    return o.guardar((0, 1, 13))


# ---------------------------------------------------------------- 8. el gran atelier: bosques y colinas
def hoch(anexo=False):
    o = Obra("atelier_hoch" + "_anexo" * anexo, 81)
    piel = grado(8, 24, PIEDRA, mix(("stone_bricks", 4), ("bricks", 4), ("mud_bricks", 2), ("andesite", .8)))
    verde = mix(("waxed_oxidized_cut_copper", 8), ("waxed_weathered_cut_copper", 2))
    verdes, verdel = "waxed_oxidized_cut_copper_stairs", "waxed_oxidized_cut_copper_slab"
    a, m, g = disco(8), disco(7), disco(10)
    o.capa(disco(11), 0, ZOCALO); o.capa(disco(9), 1, ZOCALO); o.cornisa(disco(9), 1, "stone_brick_stairs", "bottom")
    o.cuerpo(a, 2, 9, grado(2, 6, ZOCALO, PIEDRA)); o.cuerpo(m, 10, 27, piel)
    o.cornisa(m, 10, "stone_brick_stairs", "bottom")
    for k, p in enumerate(o.pilastras(a, 8, PI / 8, 1, 12, PIEDRA, "stone_brick_stairs")):  # contrafuertes en dos escalones
        x, z = round(10 * math.cos(PI / 8 + k * PI / 4)), round(10 * math.sin(PI / 8 + k * PI / 4))
        o.columna(x, z, 1, 6, ZOCALO); o.pon(x, 7, z, "stone_brick_stairs", facing=hacia(x, z), half="bottom")
    o.pilastras(m, 8, PI / 8, 10, 23, piel)
    for y in (15, 21): o.capa(borde(m), y, "polished_andesite")
    # galeria en vuelo
    for k, r in enumerate((7, 8, 9)):
        o.cornisa(disco(r), 25 + k, "stone_brick_stairs" if k < 2 else "dark_oak_stairs", "top"); o.capa(disco(r) - m, 25 + k, "stone_bricks" if k < 2 else "dark_oak_planks")
    o.cuerpo(g, 28, 37, YESO); o.capa(borde(g), 28, "dark_oak_log[axis=y]"); o.capa(borde(g), 33, "dark_oak_log[axis=y]"); o.capa(borde(g), 37, "dark_oak_log[axis=y]")
    o.postes(g, 16, PI / 16, 28, 37, "stripped_dark_oak_log")
    o.capa(dentro(g), 28, SUELO)
    # el sombrero
    radios = [13, 11.4, 10.3, 9.6, 9.1, 8.7, 8.3, 7.9, 7.5, 7.1, 6.7, 6.3, 5.9, 5.5, 5.1, 4.7, 4.3, 3.9, 3.5, 3.1, 2.8, 2.5, 2.2, 1.9, 1.7, 1.5, 1.3, 1.1, .9, .8, .8]
    dx = [0] * 15 + [0, 0, 1, 1, 2, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
    o.cono(radios, 38, verde, verdes, verdel, desvio=lambda k: (-dx[k], 0), hueco=disco(8))
    x, y = -12, 68
    o.pon(x - 1, y, 0, verde); o.pon(x - 1, y - 1, 0, verde); o.pon(x - 1, y - 2, 0, "iron_chain", axis="y"); o.pon(x - 1, y - 3, 0, "waxed_copper_block"); o.pon(x - 1, y - 4, 0, "lantern", hanging="true")
    for k in (2, 3, 4):
        for p in sorted(borde(disco(radios[k]))): o.pon(p[0], 38 + k, p[1], "purple_wool" if k != 3 else "magenta_wool")
    for u in range(-2, 3):  # hebilla
        for v in range(0, 5): o.en("south", u, 39 + v, 10 if v > 1 else 11, "yellow_terracotta" if abs(u) == 2 or v in (0, 4) else "purple_wool") if v else None
    for x, y, z in ((5, 49, 3), (4, 50, 4), (-5, 53, -2), (3, 55, -4), (-6, 47, 4)): o.pon(x, y, z, "purple_wool") if (x, y, z) in o.b else None
    for d in ("east", "west", "north"): o.buhardilla(d, 7, 10, 42, YESO, verdes, verde, "yellow_stained_glass_pane")
    # torreones colgados
    for c, y0, y1 in (((8, 5), 12, 22), ((-8, -5), 16, 27)):
        t = disco(2.6, *c)
        for k, r in enumerate((.8, 1.4, 2, 2.6)): o.bulbo([r], y0 - 4 + k, "stone_bricks", "stone_brick_stairs", c, False); o.capa(disco(r, *c) - dentro(m), y0 - 4 + k, "stone_bricks" if k else "chiseled_stone_bricks")
        o.macizo(borde(t) - dentro(m), y0, y1, mix(("bricks", 4), ("mud_bricks", 2), ("stone_bricks", 2))); o.macizo(dentro(t) - dentro(m), y0, y1, "air")
        o.capa(borde(t) - dentro(m), y1, "dark_oak_log[axis=y]")
        if y1 < 24: o.cono([4, 3.2, 2.7, 2.3, 1.9, 1.6, 1.3, 1, .8, .8], y1 + 1, verde, verdes, verdel, c, hueco=False); o.pon(c[0], y1 + 11, c[1], "lightning_rod", facing="up")
        for yv in range(y0 + 2, y1 - 1, 5):
            for d in DIR:
                x, z = Obra.rel(d, 0, 3, c)
                if (x, z) in borde(t) and (x, z) not in m: o.columna(x, z, yv, yv + 1, "yellow_stained_glass_pane")
    # portada
    o.arco("south", 9, 2, 1, 4, "stone_brick_stairs")
    for u in (-3, -2, 2, 3):
        for w in (9, 10): o.columna(*Obra.rel("south", u, w), 1, 6, PIEDRA)
    o.aguilon("south", 8, 11, 6, 4, verdes, verde, PIEDRA, planos=(8, 9, 10)); o.capa(rect(-1, 9, 1, 10), 1, ZOCALO)
    for q in range(5): [o.pon(x, 2 + q, z, "air") for x in (-1, 0, 1) for z in (9, 10)] if q < 4 else [o.pon(x, 6, z, PIEDRA) for x in (-1, 0, 1) for z in (9, 10)]
    for z in (9, 10): o.pon(-1, 5, z, "stone_brick_stairs", facing="west", half="top"); o.pon(1, 5, z, "stone_brick_stairs", facing="east", half="top")
    o.pon(0, 8, 10, "yellow_stained_glass"); o.pon(0, 7, 10, "chiseled_stone_bricks"); o.pon(0, 5, 10, "lantern", hanging="true")
    for u in range(-2, 3): o.pon(u, 1, 11, "stone_brick_stairs", facing="north", half="bottom")
    o.puerta(0, 2, 8, "south", "dark_oak", True); o.pon(-1, 2, 8, PIEDRA); o.pon(-1, 3, 8, PIEDRA); o.pon(0, 4, 8, "chiseled_stone_bricks"); o.pon(1, 4, 8, "chiseled_stone_bricks")
    # ventanas
    vid = lambda k, h: ("light_blue" if (k + h) % 2 else "cyan") + "_stained_glass_pane"
    for d in DIR:
        o.vidriera(d, 7, 11, 1, 4, vid, "stone_brick_stairs"); o.vidriera(d, 7, 17, 1, 4, vid, "stone_brick_stairs"); o.vidriera(d, 7, 22, 0, 3, vid, "stone_brick_stairs")
        if d != "south": o.vidriera(d, 8, 4, 1, 4, vid, "stone_brick_stairs")
        for u in (-1, 0, 1):
            for y in (30, 31, 35): o.en(d, u, y, 10, "glass_pane")
            o.en(d, u, 29, 11, "dark_oak_trapdoor", facing=d, half="top", open="false"); o.en(d, u, 30, 11, "potted_" + o.r.choice(FLORES[:7]))
    o.radiales(g, 30, 2, 8, PI / 8, "glass_pane"); o.radiales(g, 35, 1, 8, PI / 8, "glass_pane")
    # pisos y escaleras
    ia, im, ig = dentro(a), dentro(m), dentro(g)
    o.capa(ia, 1, mix(("polished_andesite", 3), ("stone_bricks", 3), ("polished_diorite", 1), mancha=1.2))
    for y in (9, 15, 21, 28): o.capa(im, y, SUELO)
    o.capa(ig, 38, SUELO)
    o.caracol(im, 2, 10, PI * .75, 1, "dark_oak_slab", "dark_oak_fence")
    o.caracol(im, 10, 16, None, 1, "dark_oak_slab", "dark_oak_fence"); o.caracol(im, 16, 22, None, 1, "dark_oak_slab", "dark_oak_fence"); o.caracol(im, 22, 29, None, 1, "dark_oak_slab", "dark_oak_fence")
    o.capa(ig - disco(5), 33, SUELO); o.capa(borde(disco(6)) - disco(5), 34, "dark_oak_fence")
    o.caracol(ig, 29, 34, None, 1, "dark_oak_slab", None); o.caracol(dentro(disco(8)), 34, 39, None, 1, "dark_oak_slab", None)
    o.columna(0, 0, 29, 53, "stripped_dark_oak_log"); o.capa(disco(6), 47, SUELO); o.columna(0, 0, 47, 47, "stripped_dark_oak_log"); o.escala(1, 0, "east", 39, 48)
    # muebles
    o.sala(ia, 2, COCINA + ["libros4", "mesa_dark_oak", "libros4", "barriles", "tarros", "libros4", "maceton", "loom"], .4); o.sala(im, 10, TINTAS + ["barriles", "caldero", "tarros"], .3)
    o.sala(im, 16, BIBLIO + ["libros4", "libros4", "libros4"], .3); o.sala(im, 22, TALLER + ["barriles", "libros3", "tarros"], .3)
    o.sala(ig, 29, BIBLIO[:-2] + ["mesa_dark_oak", "cartography_table", "tarros", "maceton", "loom", "libros2", "barriles", "mesa_dark_oak", "tarros"], .2)
    o.sala(ig - disco(5), 34, ["libros3"] * 5 + ["mesa_dark_oak", "libros3", "libros3", "maceton", "libros3", "barriles"] * 2, .2)
    o.dormir(disco(8), 39, "purple")
    o.sala(disco(8), 39, ["cofre", "libros3", "mesa_dark_oak", "maceton", "libros3", "loom", "barriles", "libros3", "tarros", "libros2", "atril", "libros3"], .5)
    o.sala(disco(4), 48, ["cofre", "tarros", "libros2", "mesa_dark_oak", "maceton", "libros1", "tarros"], .8)
    for y, r, cs in ((2, 4, ("purple", "magenta", "white", "purple")), (16, 3, ("blue", "light_blue", "white")), (29, 5, ("purple", "white", "magenta", "white", "purple")), (39, 4, ("magenta", "purple", "purple"))): o.alfombra(disco(r), y, *cs)
    for y in (8, 14, 20, 27): o.lampara(3, y, 0, 1 + (y == 8)); o.lampara(-3, y, 0, 1 + (y == 8)); o.lampara(0, y, -3)
    for k in range(6):
        x, z = round(3.4 * math.cos(k * PI / 3)), round(3.4 * math.sin(k * PI / 3))
        o.lampara(x, 37, z, 2 + k % 3); o.lampara(x, 46, z)
    o.mesas(rect(-1, -3, 1, -2) | rect(-1, 1, 1, 2), 10, "dark_oak"); o.mesas(rect(-1, -1, 1, 0), 22, "dark_oak"); o.papeles(ig, 29, 7); o.papeles(im, 16, 5); o.papeles(im, 10, 5)
    golem(o, 3, 2, 10); golem(o, 2, 22, 2); golem(o, -4, 29, 3)
    for u in (-3, 3): o.estandarte(u, 5, 11, "south", "purple", (("border", "white"), ("circle", "magenta"), ("flower", "white")))
    # jardin: setos, estanque, arboles y farolas
    o.capa(disco(14) - disco(11), 0, "grass_block")
    senda(o, 11, 17, 2)
    for x, z in sorted(borde(disco(13))):
        if abs(x) > 3 or z < 0: o.mata(x, 1, z, 1 + (azar(x, z, 2) < .25), "oak_leaves" if azar(x, z) < .7 else "birch_leaves")
    if anexo:  # estanque
        for x, z in sorted(disco(2, 8, 11)): o.pon(x, 0, z, "water")
        for x, z in ((7, 11), (9, 12)): o.pon(x, 1, z, "lily_pad")
        for x, z in sorted(halo(disco(2, 8, 11))):
            if (x, z) not in disco(11) and o.libre(x, 1, z): o.pon(x, 0, z, ZOCALO); o.pon(x, 1, z, "stone_brick_slab", type="bottom")
    o.arbol(-10, 11, 6, "birch_log", "birch_leaves", 3); o.arbol(14, -4, 5, "oak_log", "oak_leaves", 3); o.arbol(-14, -3, 5, "birch_log", "birch_leaves", 3)
    for x in (-4, 4): o.poste(x, 1, 15, 4, "east" if x < 0 else "west", "dark_oak")
    o.flores(disco(15) - disco(11), 60, FLORES)
    o.enredadera(.25, 2, 24, 4)
    o.ser(-3, 2, 3, "minecraft:cat", variant="minecraft:british_shorthair", PersistenceRequired=True)
    return o.guardar((0, 1, 14))


TORRES = {"klein": klein, "ruine": ruine, "llano": llano, "taiga": taiga, "faro": faro, "minarete": minarete, "observatorio": observatorio, "hoch": hoch}

# ---------------------------------------------------------------- donde aparecen
# Las torres se reparten por familias de clima. En el silberhain no hay ninguna (lo comprueba PruebaWelt.torresPorClima)
BOSQUE = "forest flower_forest birch_forest old_growth_birch_forest dark_forest dappled_forest cherry_grove meadow windswept_forest".split()
LLANO = "plains sunflower_plains windswept_hills windswept_gravelly_hills".split()
HUMEDO = "swamp mangrove_swamp jungle sparse_jungle bamboo_jungle".split()
COSTA = "beach stony_shore snowy_beach".split()
FRIO = "taiga old_growth_pine_taiga old_growth_spruce_taiga snowy_taiga snowy_plains ice_spikes snowy_slopes grove".split()
ARIDO = "desert savanna savanna_plateau windswept_savanna badlands eroded_badlands wooded_badlands".split()
DONDE = {"klein": (4, BOSQUE + LLANO), "llano": (3, LLANO + ["meadow", "flower_forest", "cherry_grove"]), "hoch": (2, BOSQUE + LLANO),
         "ruine": (3, HUMEDO + ["dark_forest", "old_growth_birch_forest"]), "faro": (3, COSTA), "taiga": (3, FRIO), "observatorio": (2, FRIO), "minarete": (3, ARIDO)}

if __name__ == "__main__":
    # cada torre tiene su pareja con anexos, en los mismos biomas. La de entramado, con anexos, es un molino
    import ateliers_anexo as otra
    PAREJA = {"klein": ("klein_anexo", otra.klein), "ruine": ("ruine_anexo", otra.ruine), "llano": ("molino", otra.molino), "taiga": ("taiga_anexo", otra.taiga),
              "minarete": ("minarete_anexo", otra.minarete), "faro": ("faro_anexo", lambda: faro(True)), "observatorio": ("observatorio_anexo", lambda: observatorio(True)),
              "hoch": ("hoch_anexo", lambda: hoch(True))}
    for n, (m, hacer) in PAREJA.items(): TORRES[m], DONDE[m] = hacer, DONDE[n]
    for n in [a for a in sys.argv[1:] if a in TORRES] or TORRES: TORRES[n]()
    etiquetas = {f"{ID}:worldgen/structure/atelier": [f"{ID}:atelier_{n}" for n in TORRES]}
    for n, (_, biomas) in DONDE.items():
        n = "atelier_" + n
        etiquetas[f"{ID}:worldgen/biome/has_structure/{n}"] = ["minecraft:" + b for b in biomas]
        escribir(f"data/{ID}/worldgen/template_pool/{n}.json", {"fallback": "minecraft:empty", "elements": [{"weight": 1, "element": {
            "element_type": "minecraft:single_pool_element", "location": f"{ID}:{n}", "processors": {"processors": []}, "projection": "rigid"}}]})
        escribir(f"data/{ID}/worldgen/structure/{n}.json", {"type": "minecraft:jigsaw", "biomes": f"#{ID}:has_structure/{n}",
            "step": "surface_structures", "terrain_adaptation": "beard_thin", "spawn_overrides": {}, "start_pool": f"{ID}:{n}", "size": 1,
            "max_distance_from_center": 80, "project_start_to_heightmap": "WORLD_SURFACE_WG", "start_height": {"absolute": -1}, "use_expansion_hack": False})
    escribir(f"data/{ID}/worldgen/structure_set/ateliers.json", {"placement": {"type": f"{ID}:fuera_de_haine", "spacing": 24, "separation": 9, "salt": 71830412},
        "structures": [{"structure": f"{ID}:atelier_{n}", "weight": p} for n, (p, _) in DONDE.items()]})
    fragmento("ateliers", etiquetas=etiquetas)
