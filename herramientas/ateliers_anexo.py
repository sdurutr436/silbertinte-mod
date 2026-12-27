"""Las torres con anexos que no comparten diseno con su version sin ellos. Las reparte ateliers.py."""
from ateliers import *


# ---------------------------------------------------------------- 1. el sombrero, bajo y con huerto
def klein():
    o = Obra("atelier_klein_anexo", 11)
    s, i = disco(5), dentro(disco(5))
    o.capa(disco(6), 0, ZOCALO)
    o.capa(s, 1, ZOCALO)
    o.cornisa(s, 1, "cobblestone_stairs", "bottom")
    # el sombrero va primero; los muros se meten debajo
    radios = [8.4, 6.7, 6, 5.5, 5.1, 4.8, 4.4, 4, 3.6, 3.2, 2.8, 2.4, 2, 1.7, 1.4, 1.2, 1, .8, .8, .8]
    tuerce = [0] * 10 + [0, 1, 1, 2, 2, 3, 4, 5, 6, 7]
    copa = mix(("dark_oak_planks", 9), ("spruce_planks", 1), mancha=2)
    o.cono(radios, 7, copa, "dark_oak_stairs", "dark_oak_slab", desvio=lambda k: (tuerce[k], 0), hueco=i)
    x, y = 8, 25
    o.pon(x, y, 0, copa); o.pon(x + 1, y, 0, copa); o.pon(x + 1, y - 1, 0, copa)
    o.pon(x + 1, y - 2, 0, "iron_chain", axis="y"); o.pon(x + 1, y - 3, 0, "lantern", hanging="true")
    for k in (2, 3):  # cinta y hebilla
        for x, z in sorted(borde(disco(radios[k]))): o.pon(x, 7 + k, z, "cyan_wool" if k == 2 else "light_blue_wool")
    for x in (-1, 0, 1):
        for y in (9, 10): o.pon(x, y, 6 if y == 9 else 5, "yellow_terracotta" if x else "cyan_wool")
        o.pon(x, 9, 7, "yellow_terracotta" if x else "cyan_terracotta")
    for x, y, z, m in ((-4, 12, 3, "blue_wool"), (-3, 12, 4, "blue_wool"), (3, 15, -2, "light_blue_wool"), (3, 14, -3, "light_blue_wool")): o.pon(x, y, z, m)  # remiendos
    # muros de entramado
    o.cuerpo(s, 2, 6, YESO)
    o.macizo(borde(s), 2, 2, ZOCALO)
    o.postes(s, 8, PI / 8, 2, 6, "stripped_oak_log")
    o.capa(borde(s), 6, "oak_log[axis=y]")
    o.capa(i, 1, SUELO)
    o.capa(i, 7, SUELO)
    o.capa(borde(s), 7, copa)
    for k in range(8):  # tornapuntas bajo el ala, con faroles
        t = PI / 8 + k * PI / 4
        x, z = round(6 * math.cos(t)), round(6 * math.sin(t))
        o.pon(x, 6, z, "dark_oak_stairs", facing=hacia(x, z), half="top")
        x, z = round(7.4 * math.cos(t)), round(7.4 * math.sin(t))
        if k % 2: o.pon(x, 6, z, "lantern", hanging="true")
    # puerta con porche
    o.puerta(0, 2, 5, "south", "oak")
    o.pon(0, 4, 5, "stripped_oak_log[axis=x]")
    for x in (-1, 0, 1): o.pon(x, 1, 6, "cobblestone_stairs", facing="north", half="bottom")
    for x in (-2, 2):
        o.columna(x, 7, 1, 1, "cobblestone_wall"); o.columna(x, 7, 2, 6, "oak_fence")
        o.pon(x, 0, 7, ZOCALO)
    o.pon(1, 4, 6, "oak_wall_sign", facing="south")
    # ventanas
    for d, (x, z) in (("east", (5, 0)), ("west", (-5, 0)), ("north", (0, -5))):
        o.ventana(x, 3, z, d, 2, "glass_pane", "dark_oak", flor=o.r.choice(FLORES[:5]))
    o.buhardilla("east", 4, 7, 10, "oak_planks", "dark_oak_stairs", "dark_oak_planks", "light_blue_stained_glass_pane")
    o.buhardilla("west", 4, 7, 10, "oak_planks", "dark_oak_stairs", "dark_oak_planks", "light_blue_stained_glass_pane")
    # chimenea por detras
    for y in range(1, 12): o.pon(-3, y, -5, mix(("bricks", 5), ("cobblestone", 1)))
    o.pon(-2, 1, -5, ZOCALO)
    o.columna(-3, -6, 1, 4, ZOCALO); o.pon(-3, 5, -6, "cobblestone_stairs", facing="south", half="bottom")
    o.humero(-3, -5, 12, 16)
    # dentro: taller abajo, altillo dentro de la copa
    o.escala(3, 2, "west", 2, 8)
    o.pon(-3, 2, -3, "campfire", lit="true"); o.pon(-3, 3, -3, "iron_bars"); o.pon(-3, 4, -3, "bricks"); o.pon(-3, 5, -3, "bricks")
    o.sala(i, 2, ["libros3", "atril", "mesa_oak", "caldero", "libros2", "barriles", "cartography_table", "tarros", "libros3", "mesa_oak", "crafting_table", "maceton"], .9)
    o.alfombra(i, 2, "light_blue", "white", "cyan")
    o.lampara(0, 6, 0)
    o.dormir(i, 8, "cyan"); o.sala(i, 8, ["libros2", "cofre", "tarros", "libros2", "loom", "barriles", "libros2"], .4)
    o.alfombra(i, 8, "blue", "light_blue")
    o.lampara(0, 13, 0, 2)
    o.papeles(i, 2, 3)
    for x in (-1, 1): o.marco(x, 5, 4, "north")
    # jardin
    senda(o, 7, 11)
    o.poste(3, 1, 10, 3, "west", "dark_oak")
    huerto = rect(-9, 5, -6, 9)
    for x, z in sorted(dentro(rect(-10, 4, -5, 10))): o.pon(x, 0, z, "farmland", moisture=7) if x != -8 else o.pon(x, 0, z, "water")
    for x, z in sorted(dentro(rect(-10, 4, -5, 10))):
        if x != -8: o.pon(x, 1, z, {-9: "carrots", -7: "wheat", -6: "beetroots"}[x], age=3 if x == -6 else 7)
    o.capa(borde(rect(-10, 4, -5, 10)), 0, "grass_block")
    o.cercado(rect(-10, 4, -5, 10), 1, "oak_fence", ((-5, 7),))
    o.pon(-5, 1, 7, "oak_fence_gate", facing="east")
    o.pon(-10, 2, 4, "carved_pumpkin", facing="south")
    for x, z in ((6, 5), (7, 4), (7, 6)): o.pon(x, 0, z, "podzol"); o.pon(x, 1, z, o.r.choice(["red_mushroom", "brown_mushroom", "fern"]))
    o.pon(6, 1, -4, "oak_log[axis=x]"); o.pon(5, 1, -4, "oak_log[axis=x]"); o.pon(6, 2, -4, "oak_log[axis=x]"); o.pon(6, 1, -5, "oak_log[axis=x]")
    o.pon(7, 1, 2, "barrel", facing="up"); o.pon(7, 2, 2, "potted_poppy")
    o.mata(-6, 1, -3, 2); o.mata(-7, 1, -2); o.mata(-6, 1, -4); o.mata(5, 1, 6)
    o.flores(disco(10) - disco(6), 26)
    o.enredadera(.22, 2, 6, 3)
    o.ser(2, 2, 2, "minecraft:cat", variant="minecraft:all_black", PersistenceRequired=True)
    return o.guardar((0, 1, 9))


# ---------------------------------------------------------------- 2. la torre rota, con la cabana sobre zancos
def ruine():
    o = Obra("atelier_ruine_anexo", 31)
    musgo = mix(("mossy_cobblestone", 4), ("mossy_stone_bricks", 4), ("cobblestone", 2), ("cracked_stone_bricks", 2), ("stone_bricks", 3), ("mud_bricks", .8))
    tablas = mix(("oak_planks", 4), ("spruce_planks", 4), ("dark_oak_planks", 2), ("birch_planks", 1), mancha=1.5)
    s, i = disco(6), dentro(disco(6))
    for x, z in sorted(disco(12) - disco(6)):  # charca con nenufares
        if azar(x // 3, z // 3, 5) < .55 and not (abs(x) < 3 and z > 0):
            o.pon(x, 0, z, "water")
            if azar(x, z, 6) < .22: o.pon(x, 1, z, "lily_pad")
        elif azar(x, z, 7) < .5: o.pon(x, 0, z, "mud" if azar(x, z, 8) < .5 else "grass_block")
    o.capa(disco(7), 0, musgo)
    o.macizo(i, 2, 18, "air")
    o.capa(i, 1, mix(("spruce_planks", 4), ("coarse_dirt", 2), ("mossy_cobblestone", 3), ("mud", 1), mancha=1.6))
    def alto(x, z): return 10.5 + 6 * math.cos(math.atan2(z, x) + PI * .65) + 1.8 * azar(x, z, 8)
    for x, z in sorted(borde(s)):
        h = int(alto(x, z))
        o.columna(x, z, 1, h, musgo)
        c = azar(x, z, 2)
        if c < .4: o.pon(x, h + 1, z, "mossy_cobblestone_slab", type="bottom")
        elif c < .75: o.pon(x, h + 1, z, "mossy_stone_brick_stairs", facing=o.r.choice(list(DIR)), half="bottom")
    o.pilastras(s, 7, .5, 1, 4, musgo, "mossy_stone_brick_stairs")
    o.cornisa(s, 1, "mossy_cobblestone_stairs", "bottom", 0)
    # medio piso
    piso = {c for c in i if alto(*c) > 9.6 + azar(*c, 3)}
    o.capa(piso, 7, SUELO)
    for x, z in sorted(halo(piso) & i):
        if azar(x, z, 4) < .55: o.pon(x, 7, z, "spruce_slab", type="top")
    for z in (-3, 0): o.linea((-5, 6, z), (2, 6, z), "stripped_spruce_log[axis=x]")
    o.arco("south", 6, 2, 1, 3, "mossy_stone_brick_stairs")
    for u in (-1, 0, 1): o.pon(u, 1, 7, "mossy_cobblestone_stairs", facing="north", half="bottom")
    fin = o.caracol(i, 2, 8, PI * .12, -1)
    # la cabana encaramada
    o.escala(-5, 0, "east", 8, 13)
    x0, z0, x1, z1 = -9, -8, 0, 1
    o.capa(rect(x0, z0, x1, z1), 12, SUELO)
    o.cornisa(rect(x0, z0, x1, z1), 12, "spruce_stairs", "top")
    for x, z in sorted(rect(x0, z0, x1, z1)):
        orilla = x in (x0, x1) or z in (z0, z1)
        for y in (13, 14, 15): o.pon(x, y, z, tablas if orilla else "air")
    for x in (x0, -5, x1):
        for z in (z0, z1): o.columna(x, z, 13, 15, "stripped_oak_log")
    for x, z in ((x0, z0), (x0, z1), (x1, z0), (x0, -4), (-5, z0)):  # pilotes con tornapuntas
        o.columna(x, z, 1, 11, "oak_log"); o.pon(x, 0, z, "mud_bricks")
        a, b = (1 if x < -5 else 0), (1 if z < -4 else 0)
        for q in (1, 2): o.si(x + a * q, 11 - q + (0 if q == 1 else 1), z, "oak_fence"); o.si(x, 11 - q + (0 if q == 1 else 1), z + b * q, "oak_fence")
    o.dos_aguas(x0, z0, x1, z1, 16, "x", mix(("dark_oak_planks", 5), ("spruce_planks", 2)), "dark_oak_stairs", tablas)
    for x, z, y in ((-7, -6, 18), (-3, 0, 17), (-2, -7, 17)): o.pon(x, y, z, "spruce_planks")
    o.escala(-5, 0, "east", 8, 13)
    o.pon(-5, 14, 0, "air")
    o.puerta(0, 13, -3, "east", "dark_oak")
    porche = rect(1, -6, 4, 0)
    o.capa(porche, 12, SUELO); o.cornisa(porche, 11, "spruce_stairs", "top")
    for x, z in sorted(borde(porche)):
        if x > 1: o.pon(x, 13, z, "oak_fence")
    for x, z in ((4, -6), (4, 0)): o.pon(x, 14, z, "oak_fence"); o.pon(x, 15, z, "lantern")
    o.columna(3, 1, 7, 11, "iron_chain", axis="y"); o.pon(3, 12, 1, "oak_fence"); o.pon(3, 6, 1, "water_cauldron", level=2)
    o.ventana(-9, 14, -4, "west", 1, marco="dark_oak", flor="fern")
    for x in (-7, -3): o.ventana(x, 14, 1, "south", 1, marco="dark_oak", flor="blue_orchid" if x == -7 else "red_mushroom"); o.ventana(x, 14, -8, "north", 1, marco="dark_oak")
    o.humero(-2, -6, 13, 23, mix(("cobblestone", 3), ("bricks", 2)))
    dentro_ = rect(x0 + 1, z0 + 1, x1 - 1, z1 - 1)
    o.sala(dentro_, 13, ["libros3", "caldero", "tarros", "cofre", "libros3", "mesa", "barriles", "atril", "tarros", "crafting_table", "libros2", "maceton", "loom"], .4)
    o.dormir(dentro_, 13, "green"); o.alfombra(rect(-6, -5, -3, -2), 13, "lime", "green", "brown")
    o.lampara(-5, 17, -4, 2)
    # abajo: el caldero de la bruja entre setas
    o.pon(0, 2, 0, "campfire", lit="true"); o.pon(0, 3, 0, "water_cauldron", level=3)
    for x, z in ((2, 0), (-2, 0)): o.columna(x, z, 2, 4, "oak_fence")
    o.linea((-2, 5, 0), (2, 5, 0), "stripped_oak_log[axis=x]"); o.pon(0, 4, 0, "iron_chain", axis="y")
    o.sala(i, 2, ["tarros", "barriles", "hueco", "caldero", "maceton", "hueco", "tarros", "barriles"], 2.2)
    o.sala(piso, 8, ["libros2", "barriles", "mesa", "tarros", "libros3", "hueco"], 2.6)
    for x, z in ((3, -3), (-3, 3), (2, 4), (4, 2)): o.si(x, 2, z, o.r.choice(["red_mushroom", "brown_mushroom", "fern"]))
    # el arbol que la partio
    for a, b in (((4, 1, 4), (5, 6, 5)), ((5, 6, 5), (7, 11, 6)), ((5, 7, 5), (4, 11, 8))): o.linea(a, b, "oak_log")
    for x, z in ((5, 4), (4, 5), (3, 4), (5, 3)): o.columna(x, z, 1, 1 + (x + z) % 3, "oak_wood")
    o.copa(7, 12, 6, 4, "oak_leaves", 3); o.copa(4, 12, 9, 3, "oak_leaves", 3)
    o.seta(10, -5, 5, "red"); o.seta(8, -9, 3, "brown"); o.seta(-10, 6, 4, "brown")
    for k, z in enumerate(range(8, 14)):  # pasarela
        for x in (-1, 0, 1): o.pon(x, 0, z, SUELO)
        if k % 3 == 1:
            for x in (-2, 2): o.pon(x, 0, z, "oak_log"); o.pon(x, 1, z, "oak_fence"); o.pon(x, 2, z, "lantern" if x > 0 else "oak_fence")
    for x, z in ((-6, 9), (-5, 9), (-7, 8), (9, 2), (10, 3)): o.pon(x, 0, z, "mud"); o.columna(x, z, 1, 1 + (x * z) % 3, "sugar_cane")
    for x, y, z in ((8, 1, 0), (7, 1, -2), (9, 1, 1), (8, 2, 0), (-3, 1, 9)): o.pon(x, y, z, musgo); o.b.setdefault((x, 0, z), ("minecraft:mud", {}, None))
    o.enredadera(.45, 2, 12, 2)
    for x, z in ((-4, 8), (4, 9)): o.ser(x, 1, z, "minecraft:frog", variant="minecraft:temperate", PersistenceRequired=True)
    return o.guardar((0, 1, 12))


# ---------------------------------------------------------------- 3. el molino de tinta, con cobertizo y trigal
def molino():
    o = Obra("atelier_molino", 21)
    a, b, c = disco(6), disco(5), disco(4)
    entramado = "stripped_spruce_log"
    o.capa(disco(7), 0, ZOCALO)
    o.cuerpo(a, 1, 8, grado(3, 8, ZOCALO, PIEDRA))
    o.cornisa(a, 1, "cobblestone_stairs", "bottom")
    o.pilastras(a, 8, PI / 8, 1, 6, "stone_bricks", "stone_brick_stairs")
    o.cuerpo(b, 9, 14, YESO); o.postes(b, 8, PI / 8, 9, 14, entramado)
    o.cuerpo(c, 15, 21, YESO); o.postes(c, 8, PI / 8, 15, 21, entramado)
    for s, y in ((b, 14), (c, 20)): o.capa(borde(s), y, "spruce_log[axis=y]")
    o.capa(borde(b), 11, mix((YESO, 3), ("stripped_spruce_wood", 2), mancha=1.2)); o.capa(borde(c), 17, mix((YESO, 3), ("stripped_spruce_wood", 2), mancha=1.2))
    o.cornisa(c, 15, "spruce_stairs", "bottom")
    # galeria con baranda y mensulas
    o.cornisa(a, 7, "spruce_stairs", "top")
    o.capa(disco(8) - dentro(a), 8, mix(("spruce_planks", 4), ("stripped_spruce_wood", 1)))
    o.capa(borde(disco(8)), 9, "spruce_fence")
    for k in range(8):
        t = k * PI / 4 + PI / 8
        x, z = round(8 * math.cos(t)), round(8 * math.sin(t))
        o.pon(x, 10, z, "lantern", hanging="false")
        x, z = round(7.6 * math.cos(t)), round(7.6 * math.sin(t))
        o.pon(x, 7, z, "spruce_fence"); o.pon(x, 6, z, "spruce_fence")
        if k in (0, 3, 4, 7): o.columna(x, z, 1, 5, "spruce_fence"); o.pon(x, 0, z, ZOCALO)
    # caperuza
    capa = mix(("spruce_planks", 6), ("dark_oak_planks", 2))
    o.cono([5.6, 5, 4.7, 4.3, 3.8, 3.2, 2.5, 1.7, .8], 21, capa, "spruce_stairs", "spruce_slab", hueco=disco(3))
    o.pon(0, 30, 0, "spruce_fence"); o.pon(0, 31, 0, "spruce_fence"); o.pon(0, 32, 0, "lightning_rod", facing="up")
    # aspas: palos y velas de lana, un poco giradas
    y0, zf = 21, 7
    for z in range(3, 9): o.pon(0, y0, z, "stripped_dark_oak_log[axis=z]")
    for n, (dx, dy) in enumerate(((0, 1), (1, 0), (0, -1), (-1, 0))):
        lx, ly = dy, -dx
        for k in range(1, 11):
            o.pon(dx * k, y0 + dy * k, zf, "dark_oak_log", axis="y" if dy else "x")
            if k < 3: continue
            for q in (1, 2, 3):
                x, y = dx * k + lx * q, y0 + dy * k + ly * q
                m = "dark_oak_fence" if k in (3, 10) or q == 3 else "light_blue_wool" if k in (8, 9) else "white_wool"
                o.pon(x, y, zf, m)
    for x, y in ((1, 1), (1, -1), (-1, 1), (-1, -1)): o.pon(x, y0 + y, zf, "spruce_trapdoor", facing="south", half="bottom", open="true")
    # pisos
    ia, ib, ic = dentro(a), dentro(b), dentro(c)
    o.capa(ia, 1, mix(("stone", 3), ("cobblestone", 2), ("andesite", 1)))
    o.capa(ia, 8, SUELO); o.capa(ib, 14, SUELO); o.capa(ic, 20, SUELO)
    o.puerta(0, 2, 6, "south", "spruce", False)
    o.arco("south", 7, 2, 0, 2, "stone_brick_stairs")
    o.pon(0, 4, 6, "chiseled_stone_bricks")
    for x in (-1, 0, 1): o.pon(x, 1, 7, "stone_brick_stairs", facing="north", half="bottom")
    o.aguilon("south", 7, 8, 4, 2, "spruce_stairs", "spruce_planks", "spruce_planks", planos=(7,))
    # el eje baja por toda la torre hasta la muela
    o.caracol(ib, 2, 9, PI * .85); o.caracol(ic, 9, 15, baranda=None); o.caracol(ic, 15, 21, baranda=None)
    o.salida(9, 5, ("east", "west"), "spruce")
    o.columna(0, 0, 3, 20, "stripped_oak_log")
    for x, z in halo({(0, 0)}): o.pon(x, 2, z, "smooth_stone_slab", type="bottom")
    o.pon(0, 2, 0, "chiseled_stone_bricks")
    for d, (x, z) in DIR.items(): o.pon(x, 3, z, "spruce_trapdoor", facing=d, half="bottom", open="true"); o.pon(x, 12, z, "spruce_trapdoor", facing=d, half="bottom", open="true")
    for d in ("north", "east", "west"):
        x, z = Obra.rel(d, 0, 6); o.ventana(x, 4, z, d, 2, marco="spruce", dintel="stone_brick_stairs", flor=o.r.choice(FLORES[:5]) if d != "north" else None)
    for d in ("north", "south"):
        x, z = Obra.rel(d, 0, 5); o.ventana(x, 10, z, d, 2, marco="spruce")
    for d in ("north", "east", "west"):
        x, z = Obra.rel(d, 0, 4); o.ventana(x, 16, z, d, 2, "light_blue_stained_glass_pane", marco="spruce")
    o.sala(ia, 2, ["barriles", "tarros", "caldero", "grindstone", "barriles", "stonecutter", "tarros", "barriles", "mesa", "libros2", "caldero"], .3)
    o.sala(ib, 9, ["libros3", "mesa", "atril", "libros3", "cartography_table", "cofre", "libros2", "loom", "mesa", "libros3"], .3)
    o.sala(ic, 15, ["libros3", "tarros", "mesa", "libros3", "barriles", "maceton"], .8)
    o.dormir(ic, 21, "white"); o.sala(ic, 21, ["cofre", "barriles", "libros2"], .2)
    for x, z in ((2, 2), (-2, 2)): o.lampara(x, 7, z)
    for x, z in ((2, -2), (-2, 2)): o.lampara(x, 13, z)
    o.lampara(1, 19, 1); o.lampara(1, 25, 0)
    o.papeles(ib, 9, 4); o.papeles(ia, 2, 3)
    # cobertizo de prensar, al oeste
    torre = {k: v for k, v in o.b.items() if (k[0], k[2]) in a}  # el tejado no entra en la torre
    s = rect(-13, -3, -6, 3)
    o.capa(rect(-14, -4, -6, 4), 0, ZOCALO)
    h = {c for c in s if c not in a}
    for x, z in sorted(h):
        e = x == -13 or abs(z) == 3
        o.pon(x, 1, z, ZOCALO if e else SUELO)
        for y in range(2, 6): o.pon(x, y, z, (ZOCALO if y == 2 else YESO) if e else "air")
    for x, z in ((-13, -3), (-13, 3), (-10, -3), (-10, 3), (-7, -3), (-7, 3)): o.columna(x, z, 1, 5, entramado)
    o.dos_aguas(-13, -3, -6, 3, 6, "x", "spruce_planks", "spruce_stairs", "spruce_planks")
    o.b.update(torre)
    o.arco("west", 6, 2, 0, 3, "stone_brick_stairs", fondo=1)
    o.ventana(-13, 3, 0, "west", 2, marco="spruce", flor="cornflower")
    for x in (-8, -11): o.ventana(x, 3, 3, "south", 2, marco="spruce", flor="poppy"); o.ventana(x, 3, -3, "north", 2, marco="spruce")
    o.sala({c for c in h if c[0] > -13 and abs(c[1]) < 3}, 2, ["barriles", "crafting_table", "fogon", "barriles", "hueco", "caldero", "libros1"], 1.2)
    o.lampara(-10, 6, 0)
    o.humero(-12, -2, 6, 12)
    # era: trigo, paja, girasoles y carro
    campo = rect(3, 9, 10, 14)
    for x, z in sorted(campo): o.pon(x, 0, z, "water" if z == 11 else "farmland", **({} if z == 11 else {"moisture": 7}))
    for x, z in sorted(campo):
        if z != 11: o.pon(x, 1, z, "wheat", age=7 if azar(x, z) < .7 else 5)
    cerca = rect(2, 8, 11, 15)
    o.capa(borde(cerca), 0, "grass_block"); o.cercado(cerca, 1, "spruce_fence", ((2, 11),)); o.pon(2, 1, 11, "spruce_fence_gate", facing="west")
    for x, y, z in ((9, 1, -4), (10, 1, -4), (9, 1, -5), (9, 2, -4), (10, 1, -2)): o.pon(x, y, z, "hay_block", axis="x")
    for x, z in ((-4, 10), (-6, 9), (-7, 11), (-5, 12), (-9, 9), (-3, 13)):
        o.pon(x, 0, z, "grass_block"); o.pon(x, 1, z, "sunflower", half="lower"); o.pon(x, 2, z, "sunflower", half="upper")
    senda(o, 8, 15)
    o.poste(-2, 1, 12, 3, "east")
    for x, z in ((8, 3), (8, 4)): o.pon(x, 1, z, "water_cauldron", level=3)
    for x in (9, 10, 11): o.pon(x, 1, 1, "spruce_slab", type="top"); o.pon(x, 2, 1, "barrel" if x != 10 else "hay_block")
    o.pon(12, 1, 1, "spruce_fence")
    o.flores(disco(13) - disco(7), 34)
    o.enredadera(.16, 1, 7, 8)
    return o.guardar((0, 1, 10))


# ---------------------------------------------------------------- 4. la torre de los tejados, con galeria porticada
def taiga():
    o = Obra("atelier_taiga_anexo", 41)
    pared = mix(("spruce_planks", 6), ("stripped_spruce_wood", 2), mancha=1.6)
    teja, tejas, tejal = PIZARRA, "deepslate_tile_stairs", "deepslate_tile_slab"
    o.capa(cuadro(9), 0, ZOCALO); o.capa(cuadro(8), 1, mix(("cobblestone", 3), ("stone_bricks", 3), ("andesite", 2)))
    o.cornisa(cuadro(8), 1, "cobblestone_stairs", "bottom")
    # galeria que rodea la sala
    o.macizo(cuadro(8), 2, 6, "air")
    for x, z in sorted(borde(cuadro(8))):
        k = x if abs(z) == 8 else z
        if k % 4 == 0:
            o.columna(x, z, 2, 5, "stripped_spruce_log")
        elif abs(k) > 1:
            o.pon(x, 2, z, "spruce_fence")
            d = hacia(x, z)
            f = (("east" if k % 4 == 1 else "west") if abs(z) == 8 else ("south" if k % 4 == 1 else "north")) if k % 4 != 2 else None
            if f: o.pon(x, 5, z, "spruce_stairs", facing=OP[f], half="top")
        o.pon(x, 6, z, "spruce_log", axis="x" if abs(z) == 8 else "z")
    n = cuadro(5)
    o.cuerpo(n, 2, 13, pared)
    for x in (-5, 0, 5):
        for z in (-5, 0, 5):
            if abs(x) + abs(z) >= 5 and x * z or abs(x) == 5 and abs(z) == 5: o.columna(x, z, 2, 13, "stripped_dark_oak_log")
    for k in (-5, -2, 2, 5):
        for d in DIR: o.en(d, k, 2, 5, "stripped_dark_oak_log"); [o.en(d, k, y, 5, "stripped_dark_oak_log") for y in range(2, 14)]
    for y in (8, 13): [o.pon(x, y, z, "dark_oak_log", axis="x" if abs(z) == 5 else "z") for x, z in borde(n)]
    marco = lambda r0, r1: [cuadro(r) for r in range(r0, r1 - 1, -1)]
    def faldon(r0, r1, y, picos):
        for k, r in enumerate(range(r0, r1 - 1, -1)):
            for x, z in sorted(borde(cuadro(r))):
                if k == 0: o.pon(x, y, z, tejas, facing=hacia(x, z) if abs(x) != abs(z) else ("west" if x > 0 else "east"), half="bottom")
                else:
                    o.pon(x, y + k, z, tejas, facing=hacia(x, z) if abs(x) != abs(z) else ("west" if x > 0 else "east"), half="bottom")
                    if k < r0 - r1 + 1: o.si(x, y + k - 1, z, teja)
        for d in DIR:  # hastiales con cabeza de dragon
            a = picos
            o.aguilon(d, r1, r0 + 1, y, a, tejas, teja, pared, planos=(r0,))
            for q, w in ((0, r0 + 2), (1, r0 + 3)): o.en(d, 0, y + a + q, w - 0, "dark_oak_stairs", facing=OP[d] if q else d, half="top" if q else "bottom")
            o.en(d, 0, y + a + 1, r0 + 2, "dark_oak_planks")
            o.en(d, 0, y + a - 2, r0, "glass_pane" if a < 3 else "light_blue_stained_glass")
    faldon(9, 6, 7, 3)
    faldon(7, 4, 14, 3)
    m = cuadro(3)
    o.cuerpo(m, 15, 21, pared)
    for x, z in borde(m):
        if abs(x) == abs(z): o.columna(x, z, 15, 21, "stripped_dark_oak_log")
    o.capa(borde(m), 21, "dark_oak_log")
    faldon(5, 3, 22, 2)
    c = cuadro(2)
    for y in range(23, 28):  # linterna abierta
        for x, z in sorted(c): o.pon(x, y, z, "stripped_dark_oak_log" if abs(x) == 2 and abs(z) == 2 else "spruce_fence" if y == 25 and 2 in (abs(x), abs(z)) and y == 25 else "air")
    for x, z in borde(c): o.pon(x, 24, z, teja) if o.libre(x, 24, z) else None
    # aguja: cada hilada dos bloques de alto
    y = 28
    for r in (4, 3, 2, 1):
        o.tejado([cuadro(r), cuadro(r - 1)], y, teja, tejas, hueco=False)
        if r < 4: o.capa(cuadro(r), y - 1, teja)
        y += 2
    o.columna(0, 0, 28, 37, "dark_oak_log"); o.pon(0, 38, 0, "lightning_rod", facing="up")
    # pisos
    i, im = dentro(n), dentro(m)
    o.capa(i, 1, SUELO); o.capa(i, 8, SUELO); o.capa(im, 15, SUELO); o.capa(im, 22, SUELO)
    o.capa(cuadro(4) - im, 14, teja)
    o.puerta(0, 2, 5, "south", "dark_oak"); o.puerta(5, 2, 0, "east", "spruce")
    o.caracol(i, 2, 9, -PI * .98, 1, "dark_oak_slab", "dark_oak_fence")
    o.caracol(im, 9, 16, None, 1, "dark_oak_slab", "dark_oak_fence")
    o.escala(-2, 0, "east", 16, 23)
    for d in ("north", "west"): o.ventana(*(lambda p: (p[0], 4, p[1]))(Obra.rel(d, 0, 5)), d, 2, marco="spruce")
    for d in DIR:
        for u in (-1, 1): x, z = Obra.rel(d, u, 5); o.columna(x, z, 10, 11, "glass_pane")
        x, z = Obra.rel(d, 0, 3); o.columna(x, z, 17, 19, "light_blue_stained_glass_pane") if d != "west" else None
    o.sala(i, 2, ["fogon", "barriles", "mesa", "libros4", "crafting_table", "caldero", "barriles", "smoker", "libros3", "maceton", "tarros", "libros4", "barriles", "loom"], .5)
    o.sala(i, 9, BIBLIO, .2)
    o.dormir(im, 16, "blue"); o.sala(im, 16, ["cofre", "libros3", "tarros", "mesa", "libros3", "barriles", "maceton"], .2)
    o.alfombra(cuadro(2), 2, "gray", "light_gray", "blue"); o.alfombra(cuadro(2), 9, "blue", "light_blue", "white")
    o.lampara(0, 7, 0); o.lampara(-3, 7, 3); o.lampara(3, 7, -3); o.lampara(0, 14, 0, 3); o.lampara(0, 21, 0, 2); o.lampara(0, 27, 0, 2)
    for x in (-7, 7): o.lampara(x, 5, 7); o.lampara(x, 5, -7)
    for x in (-3, 3): o.estandarte(x, 5, 6, "south", "blue")
    for x in (-3, 3): o.estandarte(x, 11, 6, "south", "light_blue")
    # patio
    for x in (-1, 0, 1): o.pon(x, 1, 9, "cobblestone_stairs", facing="north", half="bottom")
    senda(o, 10, 14)
    o.pino(11, 7, 9); o.pino(-12, -8, 12); o.pino(-11, 9, 7); o.pino(12, -10, 10)
    for x, y, z in ((10, 1, -3), (10, 1, -2), (10, 1, -1), (10, 2, -2), (10, 2, -1), (10, 3, -2), (11, 1, -2)): o.pon(x, y, z, "spruce_log", axis="x")
    o.pon(6, 1, 12, "campfire", lit="true")
    for x, z, d in ((4, 12, "west"), (8, 12, "east"), (6, 10, "north"), (6, 14, "south")): o.pon(x, 1, z, "spruce_stairs", facing=d, half="bottom")
    for x, z in ((-6, 12), (-7, 11), (-5, 13), (-8, 12)): o.pon(x, 0, z, "grass_block"); o.pon(x, 1, z, "sweet_berry_bush", age=3)
    o.poste(3, 1, 14, 3, "west"); o.poste(-3, 1, 11, 3, "east")
    o.ser(2, 2, 7, "minecraft:fox", Type="snow", PersistenceRequired=True)
    golem(o, 2, 2, 2)
    return o.guardar((0, 1, 11))


# ---------------------------------------------------------------- 5. el minarete, con sala baja y patio
def minarete():
    o = Obra("atelier_minarete_anexo", 61)
    arena = mix(("smooth_sandstone", 7), ("sandstone", 3), ("cut_sandstone", 2))
    esc, losa = "smooth_sandstone_stairs", "smooth_sandstone_slab"
    verde, verdes = "waxed_oxidized_cut_copper", "waxed_oxidized_cut_copper_stairs"
    def cenefa(x, y, z): return ("cyan_terracotta", "white_terracotta", "orange_terracotta", "white_terracotta")[(x + z) % 4]
    q, t, u = cuadro(7), disco(4), disco(3)
    o.capa(cuadro(9), 0, "sandstone"); o.capa(cuadro(8), 1, "cut_sandstone"); o.cornisa(cuadro(8), 1, "sandstone_stairs", "bottom")
    o.cuerpo(q, 2, 9, arena); o.capa(borde(q), 2, "cut_red_sandstone"); o.capa(borde(q), 8, cenefa)
    o.capa(dentro(q), 9, "cut_sandstone"); o.cornisa(q, 9, "sandstone_stairs", "top"); o.capa(cuadro(8) - q, 10, "cut_sandstone"); o.capa(dentro(cuadro(8)), 9, "cut_sandstone")
    o.almenas(cuadro(8), 11, "sandstone_wall", "sandstone_slab"); o.capa(borde(cuadro(8)), 10, "smooth_sandstone")
    for x in (-7, 7):  # torrecillas de esquina
        for z in (-7, 7):
            e = cuadro(1, x, z)
            o.macizo(e, 1, 12, arena); o.capa(e, 8, cenefa); o.capa(e, 11, "cut_red_sandstone")
            o.bulbo([1, 1.5, 1.5, 1, .5], 13, verde, verdes, (x, z)); o.pon(x, 18, z, "lightning_rod", facing="up")
            for h in (3, 4, 6): pass
    # portada
    for k in range(-4, 5):
        for y in range(2, 13): o.en("south", k, y, 8, "cut_sandstone" if abs(k) == 4 else cenefa if y in (10, 12) or abs(k) == 3 else arena)
        o.en("south", k, 13, 8, "smooth_sandstone_slab" if k % 2 else "sandstone_wall")
    for k in range(-2, 3):
        for y in range(2, 8 - abs(k)): o.en("south", k, y, 8, "air")
        if k: o.en("south", k, 8 - abs(k), 8, esc, facing=OP[IZQ["south"]] if k > 0 else IZQ["south"], half="top") if abs(k) < 2 else None
    for k in (-2, -1, 1, 2): o.en("south", k, 4, 7, "orange_stained_glass_pane" if abs(k) == 1 else arena)
    o.en("south", 0, 5, 7, "cyan_stained_glass_pane"); o.en("south", 0, 6, 8, "lantern", hanging="true")
    o.puerta(0, 2, 7, "south", "acacia")
    for k in (-1, 0, 1): o.pon(k, 1, 9, "sandstone_stairs", facing="north", half="bottom")
    for k in range(-1, 2): o.pon(k, 1, 8, "cut_sandstone")
    o.capa(cuadro(7) - cuadro(6), 1, "cut_sandstone"); o.capa(dentro(q), 1, mix(("cut_sandstone", 3), ("terracotta", 1.5), ("orange_terracotta", 1), mancha=1.2))
    vid = lambda k, h: ("orange", "cyan", "yellow")[(k + h) % 3] + "_stained_glass_pane"
    for d in ("north", "east", "west"):
        for c in (-3, 3):
            x, z = Obra.rel(d, c, 0); o.vidriera(d, 7, 4, 1, 3, vid, "sandstone_stairs", (x, z))
    # fuste
    o.cuerpo(t, 2, 28, arena)
    for y in (12, 18, 24): o.capa(borde(t), y, cenefa)
    for y in (13, 19, 25): o.capa(borde(t), y, "chiseled_sandstone" if y != 19 else "cut_sandstone")
    for d in DIR:  # paso por la sala, y rosca de ladrillo por fuera
        o.arco(d, 4, 2, 1, 4, "sandstone_stairs")
        for y in range(14, 18): o.en(d, 0, y, 4, "orange_stained_glass_pane" if y in (15, 16) else arena)
        for y in (22, 23): o.en(d, 0, y, 4, "cyan_stained_glass_pane")
    for y in range(11, 28):
        for x, z in sorted(borde(t)):
            if y not in (12, 13, 18, 19, 20, 21, 24, 25) and (3 * math.atan2(z, x) / math.tau + y / 7) % 1 < .16 and "glass" not in o.que(x, y, z): o.pon(x, y, z, "red_sandstone")
    def balcon(y, r):
        for k in range(r - 4): o.cornisa(disco(4 + k), y - 1 - (r - 5 - k), "sandstone_stairs", "top"); o.capa(disco(4 + k) - t, y - 1 - (r - 5 - k), "smooth_sandstone")
        o.capa(disco(r) - dentro(t), y, "cut_sandstone"); o.capa(borde(disco(r)), y + 1, "sandstone_wall")
        for k in range(4):
            x, z = Obra.rel(list(DIR)[k], 0, r); o.pon(x, y + 2, z, "lantern")
    balcon(20, 6); balcon(28, 6)
    # templete y cupula
    o.cuerpo(u, 29, 34, "air"); o.capa(borde(u), 34, cenefa); o.postes(u, 8, PI / 8, 29, 34, "chiseled_sandstone"); o.capa(borde(u), 33, "sandstone_stairs[facing=north,half=top]")
    for x, z in sorted(borde(u)): o.pon(x, 33, z, "cut_sandstone")
    o.postes(u, 8, PI / 8, 29, 34, "chiseled_sandstone")
    o.cornisa(u, 34, "sandstone_stairs", "top")
    o.bulbo([3.4, 4, 4.4, 4.4, 4, 3.4, 2.7, 2, 1.3, .8, .8], 35, verde, verdes)
    o.pon(0, 46, 0, "waxed_chiseled_copper"); o.pon(0, 47, 0, "lightning_rod", facing="up")
    it, iq = dentro(t), dentro(q)
    for y in (9, 14, 20): o.capa(it, y, SUELO)
    o.capa(dentro(t), 28, "cut_sandstone")
    o.caracol(it, 2, 10, PI * .3, 1, "sandstone_slab", None); o.caracol(it, 10, 15, None, 1, "sandstone_slab", None)
    o.caracol(it, 15, 21, None, 1, "sandstone_slab", None); o.caracol(it, 21, 29, None, 1, "sandstone_slab", None)
    o.salida(10, 4, DIR, "acacia"); o.salida(21, 4, DIR, "acacia")
    sala = iq - t
    o.fijo |= {(x, 2, z) for x in range(-1, 2) for z in range(4, 7)}
    o.sala(sala - {c for c in sala if any((c[0] + a, c[1] + b) in t for a, b in OCHO)}, 2, TINTAS + ["libros4", "libros4", "atril", "mesa_acacia", "libros4", "cofre", "maceton", "libros4", "crafting_table", "cartography_table", "maceton"], .9)
    for x, z in ((5, 5), (-5, 5), (5, -5), (-5, -5)): o.lampara(x, 8, z)
    for x, z in sorted(sala):
        if o.libre(x, 2, z) and max(abs(x), abs(z)) == 5: o.pon(x, 2, z, ("orange" if (x + z) % 2 else "red") + "_carpet")
    o.sala(it, 15, ["libros3", "mesa_acacia", "tarros", "libros3"], .5); o.sala(it, 21, ["barriles", "libros2", "tarros"], .5); o.sala(it, 10, ["maceton", "barriles", "libros3"], 1.5)
    o.lampara(0, 13, 0); o.lampara(0, 19, 0); o.lampara(0, 27, 0); o.lampara(0, 35, 0, 2)
    o.pon(1, 29, 1, "cartography_table"); o.cofre(-1, 29, 1, "north")
    # azotea: toldo, cojines y macetas
    for x in (-6, -4):
        for z in (-6, -3): o.columna(x, z, 10, 11, "acacia_fence")
    for x, z in sorted(rect(-6, -6, -4, -3)): o.pon(x, 12, z, ("orange" if x % 2 else "white") + "_wool"); o.si(x, 10, z, "red_carpet" if x % 2 else "orange_carpet")
    for x, z in ((6, -4), (5, -6), (-6, 4), (6, 5)): o.pon(x, 10, z, "decorated_pot", facing="south")
    # patio con alberca y palmeras
    for x, z in sorted(rect(-8, 11, 8, 18)): o.pon(x, 0, z, mix(("sandstone", 3), ("smooth_sandstone", 3), ("sand", 2)))
    for x, z in sorted(rect(-6, 13, -3, 16)): o.pon(x, 0, z, "water" if 13 < z < 16 and -6 < x < -3 else cenefa)
    for z in range(10, 19): [o.pon(x, 0, z, "cut_red_sandstone") for x in (-1, 0, 1)]
    for x, z in ((6, 13), (-8, 17)):
        o.pon(x, 0, z, "grass_block")
        for y in range(1, 8): o.pon(x + (y > 4), y, z, "stripped_jungle_log" if y % 3 else "jungle_log")
        for a, b in DIR.values():
            for k in range(1, 5): o.si(x + 1 + a * k, 8 - (k > 2) - (k > 3), z + b * k, "jungle_leaves", persistent="true")
        for a, b in ((1, 1), (1, -1), (-1, 1), (-1, -1)): o.si(x + 1 + a, 8, z + b, "jungle_leaves", persistent="true"); o.si(x + 1 + 2 * a, 7, z + 2 * b, "jungle_leaves", persistent="true")
        o.pon(x + 1, 8, z, "jungle_leaves", persistent="true")
    for x, z in ((8, 11), (-8, 11), (3, 18), (-3, 18)): o.columna(x, z, 1, 2, "sandstone_wall"); o.pon(x, 3, z, "lantern")
    for x, z in ((4, 17), (7, 16)): o.pon(x, 0, z, "sand"); o.columna(x, z, 1, 2 + x % 2, "cactus")
    for x, z in ((3, 11), (-3, 11)): o.pon(x, 1, z, "decorated_pot", facing="south")
    golem(o, 2, 2, 5)
    return o.guardar((0, 1, 14))
