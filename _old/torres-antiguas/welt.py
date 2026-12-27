"""Modulo welt: bloques, arboles, bioma, cristales en el mundo y torres atelier.

Con --completo el botin incluye los objetos de otros modulos (solo sirve con todo el mod junto)."""
import gzip, math, random, struct, sys
from PIL import Image
from base import *

COMPLETO = "--completo" in sys.argv
MC = "minecraft"
def i(n): return f"{ID}:{n}"

# ---------------------------------------------------------------- texturas
CORTEZA = [(86, 92, 112), (128, 138, 160), (168, 180, 200), (205, 216, 232), (240, 246, 252)]
MADERA = [(120, 124, 140), (163, 170, 188), (190, 198, 214), (213, 221, 234), (236, 242, 250)]
TIERRA = [(98, 158, 164), (132, 188, 190), (168, 224, 221), (190, 236, 232), (214, 246, 242)]
HIERBA = [(62, 140, 158), (88, 178, 192), (112, 208, 212), (142, 230, 228), (190, 250, 244)]
HOJAS = {"himmelslaub": "8CD6FC", "cyanlaub": "35D0D8", "elektrolaub": "2A6BFF"}
TONOS_HOJA = {n: rampa(c) for n, c in HOJAS.items()}
# el celeste es claro: rampa() oscurece mezclando con indigo y en el juego se veia gris, asi que sus tonos van a mano
TONOS_HOJA["himmelslaub"] = [(80, 170, 232), (116, 198, 250), (140, 214, 252), (180, 233, 255), (226, 249, 255)]


def lienzo(): return Image.new("RGBA", (16, 16), (0, 0, 0, 0))


def pon(img, x, y, c): img.putpixel((x % 16, y % 16), tuple(c[:3]) + (255,))


def corteza():
    r = random.Random(1)
    img = lienzo()
    for x in range(16):
        base = [3, 3, 2, 3, 4, 3, 2, 1, 3, 4, 3, 2, 3, 3, 2, 1][x]
        for y in range(16):
            pon(img, x, y, CORTEZA[max(0, min(4, base + r.choice([0, 0, 0, 0, -1, 1]) // 1))])
    for x, y, n in ((2, 3, 4), (9, 9, 3), (5, 13, 3), (12, 1, 3)):  # nudos horizontales
        for k in range(n):
            pon(img, x + k, y, CORTEZA[0])
            pon(img, x + k, y - 1, CORTEZA[4])
    return img


def anillos():
    img = lienzo()
    for x in range(16):
        for y in range(16):
            d = max(abs(x - 7.5), abs(y - 7.5))
            if d > 6.5:
                c = CORTEZA[1 if (x + y) % 5 else 0]
            else:
                c = MADERA[{0: 1, 1: 3, 2: 4, 3: 2, 4: 3, 5: 4, 6: 3}[int(d)]]
            pon(img, x, y, c)
    return img


def tablones():
    r = random.Random(3)
    img = lienzo()
    for y in range(16):
        tabla = y // 4
        junta = (5, 12, 2, 9)[tabla]
        for x in range(16):
            c = MADERA[3 if r.random() > .18 else 2]
            if y % 4 == 0: c = MADERA[4]
            if y % 4 == 3 or x == junta: c = MADERA[0 if y % 4 == 3 else 1]
            pon(img, x, y, c)
    return img


def hojas(t, semilla):
    """Racimos de hojas en rombo, con huecos, luz arriba a la izquierda."""
    r = random.Random(semilla)
    img = ruido([t[1], t[0]], semilla, pesos=[3, 1])
    for x in range(16):
        for y in range(16):
            if r.random() < .16: img.putpixel((x, y), (0, 0, 0, 0))
    for gy in range(4):
        for gx in range(4):
            x, y = gx * 4 + (gy % 2) * 2 + r.randint(-1, 1), gy * 4 + r.randint(-1, 1)
            for dx, dy, n in ((1, 0, 4), (0, 1, 3), (1, 1, 3), (2, 1, 2), (1, 2, 2), (2, 2, 1)):
                pon(img, x + dx, y + dy, t[n])
    # los huecos llevan el color medio con alfa 0: en negro transparente oscurecen los mipmaps a lo lejos
    pixeles = [img.getpixel((x, y)) for x in range(16) for y in range(16)]
    llenos = [c for c in pixeles if c[3]]
    medio = tuple(sum(c[k] for c in llenos) // len(llenos) for k in range(3))
    for x in range(16):
        for y in range(16):
            if not img.getpixel((x, y))[3]: img.putpixel((x, y), medio + (0,))
    return img


def planton(t, gigante):
    m = CORTEZA
    filas = ([
        "................", "......1221......", "....12344321....", "...1234443321...", "...1233333221...", "..123443123321..",
        "..12332213443...", "...121mM133321..", "....1..mM1221...", ".......mM.......", ".....m.mM.......", "......mmM.......",
        ".......mM.......", ".......mM.......", "......mmMM......", "................"] if gigante else [
        "................", ".......34.......", "......2343......", ".....123431.....", "......1m31......", "....231mM.......",
        "...23431M.132...", "....121mM2343...", ".......mM121....", ".....32mM.......", "....2341M.......", ".....12mM.......",
        ".......mM.......", ".......mM.......", ".......mM.......", "................"])
    return dibujo(filas, {"1": t[1], "2": t[2], "3": t[3], "4": t[4], "m": m[1], "M": m[0]})


def terron(tonos, semilla):
    r = random.Random(semilla)
    img = ruido(tonos[1:4], semilla, pesos=[2, 6, 2])
    for _ in range(9):  # piedrecillas
        x, y = r.randrange(16), r.randrange(16)
        pon(img, x, y, tonos[4]); pon(img, x + 1, y, tonos[3]); pon(img, x, y + 1, tonos[0]); pon(img, x + 1, y + 1, tonos[0])
    return img


def hierba_arriba():
    r = random.Random(7)
    img = ruido(HIERBA[1:4], 7, pesos=[2, 5, 3])
    for _ in range(22):
        x, y = r.randrange(16), r.randrange(16)
        pon(img, x, y, HIERBA[4]); pon(img, x, y + 1, HIERBA[1])
    return img


def hierba_lado():
    r = random.Random(8)
    img = terron(TIERRA, 5)
    for x in range(16):
        alto = r.choice([2, 3, 3, 4, 5])
        for y in range(alto): pon(img, x, y, HIERBA[4 if y == 0 else 2 if y < alto - 1 else 0])
    return img


textura("block/silberstamm", corteza())
textura("block/silberstamm_top", anillos())
textura("block/silberbretter", tablones())
for n, (nombre, tonos) in enumerate(TONOS_HOJA.items()):
    textura(f"block/{nombre}", hojas(tonos, 20 + n))
textura("block/silbersetzling", planton(TONOS_HOJA["himmelslaub"], False))
textura("block/rieseneichensetzling", planton(TONOS_HOJA["elektrolaub"], True))
textura("block/blauerde", terron(TIERRA, 5))
textura("block/blaugras_top", hierba_arriba())
textura("block/blaugras_side", hierba_lado())

# ---------------------------------------------------------------- modelos, estados, botin y recetas
def modelo(nombre, padre, texturas):
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"parent": padre, "textures": texturas})


bloque_simple("silberbretter")
bloque_simple("blauerde")
suelta_si_mismo("silberbretter")
suelta_si_mismo("blauerde")
suelta_si_mismo("silberstamm")
suelta_si_mismo("silbersetzling")
suelta_si_mismo("rieseneichensetzling")

t = {"end": i("block/silberstamm_top"), "side": i("block/silberstamm")}
modelo("silberstamm", "minecraft:block/cube_column", t)
modelo("silberstamm_horizontal", "minecraft:block/cube_column_horizontal", t)
h = i("block/silberstamm_horizontal")
escribir(f"assets/{ID}/blockstates/silberstamm.json", {"variants": {
    "axis=y": {"model": i("block/silberstamm")}, "axis=z": {"model": h, "x": 90}, "axis=x": {"model": h, "x": 90, "y": 90}}})
objeto_de_bloque("silberstamm")

modelo("blaugras", "minecraft:block/cube_bottom_top",
       {"top": i("block/blaugras_top"), "side": i("block/blaugras_side"), "bottom": i("block/blauerde")})
escribir(f"assets/{ID}/blockstates/blaugras.json", {"variants": {f"snowy={v}": {"model": i("block/blaugras")} for v in ("false", "true")}})
objeto_de_bloque("blaugras")

for n in HOJAS:
    modelo(n, "minecraft:block/cube_all", {"all": i(f"block/{n}")})
    escribir(f"assets/{ID}/blockstates/{n}.json", {"variants": {"": {"model": i(f"block/{n}")}}})
    objeto_de_bloque(n)
for n in ("silbersetzling", "rieseneichensetzling"):
    modelo(n, "minecraft:block/cross", {"cross": i(f"block/{n}")})
    escribir(f"assets/{ID}/blockstates/{n}.json", {"variants": {"": {"model": i(f"block/{n}")}}})
    modelo_objeto(n, textura_=i(f"block/{n}"))

# blaugras: con toque de seda cae la hierba, si no la tierra
TIJERAS = {"type": "minecraft:any_of", "terms": ["minecraft:tool/can_shear", "minecraft:tool/can_silk_touch"]}
escribir(f"data/{ID}/loot_table/blocks/blaugras.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [{"type": "minecraft:alternatives", "children": [
    {"type": "minecraft:item", "name": i("blaugras"), "condition": "minecraft:tool/can_silk_touch"},
    {"type": "minecraft:item", "name": i("blauerde"), "condition": {"type": "minecraft:survives_explosion"}}]}]}]})

SIN_TIJERAS = {"type": "minecraft:inverted", "term": TIJERAS}
def suerte(p): return {"type": "minecraft:table_bonus", "chances": p, "enchantment": "minecraft:fortune"}
# las hojas de plata no sueltan planton: el arbol de plata es uno por Silberhain y no se puede sembrar en supervivencia
escribir(f"data/{ID}/loot_table/blocks/himmelslaub.json", {"type": "minecraft:block", "pools": [
    {"rolls": 1, "entries": [{"type": "minecraft:item", "name": i("himmelslaub"), "condition": TIJERAS}]},
    {"rolls": 1, "condition": SIN_TIJERAS, "entries": [{"type": "minecraft:item", "name": "minecraft:stick", "condition": suerte([.02, .022, .025, .033, .1])}]}]})
for hoja, brote, prob in (("cyanlaub", "minecraft:oak_sapling", [.05, .0625, .0833, .1]),
                          ("elektrolaub", i("rieseneichensetzling"), [.02, .025, .033, .05])):
    escribir(f"data/{ID}/loot_table/blocks/{hoja}.json", {"type": "minecraft:block", "pools": [
        {"rolls": 1, "entries": [{"type": "minecraft:alternatives", "children": [
            {"type": "minecraft:item", "name": i(hoja), "condition": TIJERAS},
            {"type": "minecraft:item", "name": brote, "condition": {"type": "minecraft:all_of", "terms": [{"type": "minecraft:survives_explosion"}, suerte(prob)]}}]}]},
        {"rolls": 1, "condition": SIN_TIJERAS, "entries": [{"type": "minecraft:item", "name": "minecraft:stick", "condition": suerte([.02, .022, .025, .033, .1])}]}]})

escribir(f"data/{ID}/recipe/silberbretter.json", {"type": "minecraft:crafting_shapeless", "category": "building", "group": "planks",
    "ingredients": [i("silberstamm")], "result": {"count": 4, "id": i("silberbretter")}})

# ---------------------------------------------------------------- rasgos
def estado(b, **p): return {"id": b, "properties": p} if p else {"id": b}
def hoja(n): return estado(i(n), distance="7", persistent="false", waterlogged="false")


def arbol(nombre, tronco, follaje, colocador, copa, tam):
    escribir(f"data/{ID}/worldgen/feature/{nombre}.json", {"type": "minecraft:tree", "below_trunk_provider": "minecraft:soil_beneath_tree",
        "decorators": [], "ignore_vines": True, "trunk_provider": estado(tronco, axis="y"), "foliage_provider": hoja(follaje),
        "trunk_placer": colocador, "foliage_placer": copa, "minimum_size": tam})


def recto(tipo, base, a, b=0): return {"type": f"minecraft:{tipo}_trunk_placer", "base_height": base, "height_rand_a": a, "height_rand_b": b}
CAPAS = {"type": "minecraft:two_layers_feature_size", "limit": 1, "lower_size": 0, "upper_size": 1}

# Arbol de plata: fuste alto y claro con copa colgante celeste
arbol("silberbaum", i("silberstamm"), "himmelslaub", recto("straight", 8, 2, 1),
      {"type": "minecraft:cherry_foliage_placer", "radius": 3, "offset": 0, "height": 5, "wide_bottom_layer_hole_chance": .3,
       "corner_hole_chance": .4, "hanging_leaves_chance": .25, "hanging_leaves_extension_chance": .35}, CAPAS)
# Gran roble: tronco de 2x2 con ramas, copa azul electrico
arbol("rieseneiche", "minecraft:oak_log", "elektrolaub", recto("mega_jungle", 16, 3, 8),
      {"type": "minecraft:jungle_foliage_placer", "radius": 3, "offset": 0, "height": 3},
      {"type": "minecraft:two_layers_feature_size", "limit": 1, "lower_size": 1, "upper_size": 2})
# Roble normal, copa cian
arbol("roble_cian", "minecraft:oak_log", "cyanlaub", recto("straight", 4, 2),
      {"type": "minecraft:blob_foliage_placer", "radius": 2, "offset": 0, "height": 3}, CAPAS)
arbol("roble_cian_grande", "minecraft:oak_log", "cyanlaub", recto("fancy", 3, 11),
      {"type": "minecraft:fancy_foliage_placer", "radius": 2, "offset": 4, "height": 4},
      {"type": "minecraft:two_layers_feature_size", "limit": 0, "upper_size": 0, "min_clipped_height": 4})
escribir(f"data/{ID}/worldgen/placed_feature/roble_cian_grande.json", {"feature": i("roble_cian_grande"), "placement": []})
escribir(f"data/{ID}/worldgen/placed_feature/roble_cian.json", {"feature": i("roble_cian"), "placement": []})
escribir(f"data/{ID}/worldgen/feature/robles.json", {"type": "minecraft:random_selector", "default": i("roble_cian"),
    "features": [{"chance": .15, "feature": i("roble_cian_grande")}]})


def colocado(nombre, rasgo, colocacion):
    escribir(f"data/{ID}/worldgen/placed_feature/{nombre}.json", {"feature": i(rasgo), "placement": colocacion})


CUADRO, BIOMA = {"type": "minecraft:in_square"}, {"type": "minecraft:biome"}
def cuenta(n): return {"type": "minecraft:count", "count": n}
def rareza(n): return {"type": "minecraft:rarity_filter", "chance": n}
def altura(m): return {"type": "minecraft:heightmap", "heightmap": m}


def bosque(nombre, rasgo, primero, brote, claro):
    colocado(nombre, rasgo, [primero, CUADRO, {"type": i("claro"), "radius": claro}, {"type": "minecraft:surface_water_depth_filter", "max_water_depth": 0}, altura("OCEAN_FLOOR"),
        {"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:would_survive", "state": brote}}, BIOMA])


bosque("gran_roble", "rieseneiche", rareza(3), "minecraft:oak_sapling", 40)
bosque("bosque_robles", "robles", cuenta(4), "minecraft:oak_sapling", 26)

escribir(f"data/{ID}/worldgen/feature/blauer_boden.json", {"type": i("blauer_boden")})
colocado("blauer_boden", "blauer_boden", [])
escribir(f"data/{ID}/worldgen/feature/kristalle.json", {"type": i("kristalle")})
colocado("kristalle_hoehle", "kristalle", [cuenta(24), CUADRO, {"type": "minecraft:height_range",
    "height": {"type": "minecraft:uniform", "min_inclusive": {"above_bottom": 6}, "max_inclusive": {"absolute": 56}}}, BIOMA])
colocado("kristalle_hain", "kristalle", [rareza(3), CUADRO, altura("WORLD_SURFACE_WG"), BIOMA])
escribir(f"data/{ID}/forge/biome_modifier/kristalle.json", {"type": "forge:add_features", "biomes": "#minecraft:is_overworld",
    "features": i("kristalle_hoehle"), "step": "underground_decoration"})

# ---------------------------------------------------------------- bioma
def aparicion(tipo, peso, n=4): return {"type": tipo if ":" in tipo else f"minecraft:{tipo}", "weight": peso, "count": n}


BASE = ["ore_dirt", "ore_gravel", "ore_granite_upper", "ore_granite_lower", "ore_diorite_upper", "ore_diorite_lower", "ore_andesite_upper",
        "ore_andesite_lower", "ore_tuff", "ore_coal_upper", "ore_coal_lower", "ore_iron_upper", "ore_iron_middle", "ore_iron_small", "ore_gold",
        "ore_gold_lower", "ore_redstone", "ore_redstone_lower", "ore_diamond", "ore_diamond_medium", "ore_diamond_large", "ore_diamond_buried",
        "ore_lapis", "ore_lapis_buried", "ore_copper", "underwater_magma", "disk_sand", "disk_clay", "disk_gravel"]
def mc(*n): return [f"minecraft:{x}" for x in n]


# Los rasgos vanilla van en el mismo orden relativo que en el bosque, para no crear ciclos
escribir(f"data/{ID}/worldgen/biome/silberhain.json", {
    "has_precipitation": True, "temperature": .6, "downfall": .7,
    "attributes": {
        "minecraft:visual/sky_color": "#8fd6ff", "minecraft:visual/fog_color": "#cdf2fb",
        "minecraft:visual/water_fog_color": "#0b4a63",
        "minecraft:audio/background_music": {"default": {"sound": "minecraft:music.overworld.meadow", "min_delay": 12000, "max_delay": 24000}},
        "minecraft:gameplay/natural_mob_spawns": {"modifier": "overlay", "argument": {"spawn_costs": {}, "spawns_by_category": {
            "ambient": [aparicion("bat", 10, 8)],
            "creature": [aparicion("sheep", 12), aparicion("rabbit", 6, 3), aparicion("chicken", 8), aparicion("cow", 8), aparicion("fox", 4, 2)] + [aparicion(i("klecksling"), 10, 3)] * COMPLETO,
            "monster": [aparicion("spider", 100), aparicion("zombie", 95), aparicion("zombie_villager", 5, 1), aparicion("skeleton", 100),
                        aparicion("creeper", 100), aparicion("enderman", 10, 1), aparicion("witch", 5, 1)],
            "underground_water_creature": [aparicion("glow_squid", 10, 6)]}}}},
    "effects": {"water_color": "#35c6e8", "grass_color": "#8fe0dc", "foliage_color": "#5fd8ee"},
    "carvers": mc("cave", "cave_extra_underground", "canyon"),
    "features": [[], mc("lake_lava_underground", "lake_lava_surface"), mc("amethyst_geode"), mc("monster_room", "monster_room_deep"), [], [],
        mc(*BASE), [i("blauer_boden")], mc("spring_water", "spring_lava"),
        mc("glow_lichen", "forest_flowers") + [i("gran_roble"), i("bosque_robles")]
        + mc("flower_default", "flower_meadow", "patch_grass_forest", "brown_mushroom_normal", "red_mushroom_normal", "patch_sugar_cane")
        + [i("kristalle_hain")],
        mc("freeze_top_layer")]})

# ---------------------------------------------------------------- torres atelier
DATA_VERSION = 5023


def nbt(v):
    """(tipo, bytes) de un valor Python. bool -> byte, list de int con prefijo IA -> int array."""
    def cad(s):
        b = s.encode("utf-8")
        return struct.pack(">H", len(b)) + b
    if isinstance(v, bool): return 1, struct.pack(">b", v)
    if isinstance(v, int): return 3, struct.pack(">i", v)
    if isinstance(v, float): return 6, struct.pack(">d", v)
    if isinstance(v, str): return 8, cad(v)
    if isinstance(v, bytes): return 1, v
    if isinstance(v, tuple): return 11, struct.pack(f">i{len(v)}i", len(v), *v)
    if isinstance(v, list):
        partes = [nbt(x) for x in v]
        return 9, struct.pack(">bi", partes[0][0] if partes else 0, len(partes)) + b"".join(p for _, p in partes)
    out = b""
    for k, x in v.items():
        t, d = nbt(x)
        out += struct.pack(">b", t) + cad(k) + d
    return 10, out + b"\0"


class Torre:
    R2 = 13.7  # radio al cuadrado del interior: planta octogonal redondeada

    def __init__(self, semilla, alto):
        self.r = random.Random(semilla)
        self.b, self.e = {}, []
        self.c = 6  # centro; la planta ocupa 13x13 contando alero y zocalo
        self.alto = alto

    def pon(self, x, y, z, bloque, nbt_=None, **prop):
        """x, z relativos al centro."""
        self.b[x + self.c, y, z + self.c] = (bloque if ":" in bloque else "minecraft:" + bloque, {k: str(v).lower() for k, v in prop.items()}, nbt_)

    def quita(self, x, y, z): self.b.pop((x + self.c, y, z + self.c), None)

    @classmethod
    def dentro(cls, x, z, r2=None): return x * x + z * z <= (r2 or cls.R2)

    def celdas(self, f):
        return [(x, z) for x in range(-6, 7) for z in range(-6, 7) if f(x, z)]

    def interior(self): return self.celdas(self.dentro)

    def muro_celdas(self):
        return self.celdas(lambda x, z: not self.dentro(x, z) and any(self.dentro(x + a, z + b) for a in (-1, 0, 1) for b in (-1, 0, 1)))

    def piedra(self):
        return self.r.choices(["stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "andesite"], [72, 14, 10, 4])[0]

    def base(self):
        """Zocalo mas ancho que la torre: cimiento, suelo y reborde de escaleras."""
        muro = self.muro_celdas()
        todo = self.interior() + muro
        zocalo = self.celdas(lambda x, z: (x, z) not in todo and any((x + a, z + b) in muro for a in (-1, 0, 1) for b in (-1, 0, 1)))
        for x, z in todo + zocalo:
            self.pon(x, 0, z, self.r.choice(["cobblestone", "cobblestone", "mossy_cobblestone"]))
        for x, z in zocalo:
            self.pon(x, 1, z, "mossy_cobblestone_slab" if self.r.random() < .35 else "cobblestone_slab", type="bottom", waterlogged="false")

    def muro(self, y0, y1, altura=None):
        for x, z in self.muro_celdas():
            tope = y1 if altura is None else min(y1, altura(x, z))
            pilar = abs(x) == abs(z) or (abs(x), abs(z)) in ((4, 1), (1, 4))
            for y in range(y0, tope + 1):
                self.pon(x, y, z, "polished_andesite" if pilar and altura is None and (abs(x), abs(z)) in ((3, 3), (4, 1), (1, 4)) else self.piedra())

    def vacio(self, y0, y1):
        for x, z in self.interior():
            for y in range(y0, y1 + 1): self.pon(x, y, z, "air")

    def suelo(self, y, bloque="silberbretter"):
        for x, z in self.interior(): self.pon(x, y, z, i(bloque) if bloque == "silberbretter" else bloque)

    def ventana(self, y, lado):
        x, z = {"north": (0, -4), "south": (0, 4), "west": (-4, 0), "east": (4, 0)}[lado]
        eje = {"east": "true", "west": "true"} if lado in ("north", "south") else {"north": "true", "south": "true"}
        caras = {k: eje.get(k, "false") for k in ("north", "south", "east", "west")}
        for dy in (0, 1): self.pon(x, y + dy, z, "glass_pane", waterlogged="false", **caras)
        fx, fz = x + (x > 0) - (x < 0), z + (z > 0) - (z < 0)
        self.pon(fx, y + 2, fz, "stone_brick_slab", type="bottom", waterlogged="false")  # dintel saliente

    def puerta(self):
        for y, mitad in ((2, "lower"), (3, "upper")):
            self.pon(0, y, 4, "spruce_door", half=mitad, facing="north", hinge="left", open="false", powered="false")
        self.pon(0, 4, 4, "chiseled_stone_bricks")
        self.pon(0, 1, 5, "stone_brick_stairs", facing="north", half="bottom", shape="straight", waterlogged="false")
        self.pon(0, 0, 6, "cobblestone")
        for y in (2, 3, 4): self.quita(0, y, 5)

    def escalera(self, piso, camino):
        """Cinco peldanos desde el suelo `piso` hasta el de arriba, pegados a la pared."""
        for n, (x, z) in enumerate(camino):
            sx, sz = camino[n + 1] if n < 4 else (camino[n][0] + camino[n][0] - camino[n - 1][0], camino[n][1] + camino[n][1] - camino[n - 1][1])
            cara = "east" if sx > x else "west" if sx < x else "south" if sz > z else "north"
            if n < 4:
                for y in range(piso + 1, piso + 6): self.pon(x, y, z, "air")
            self.pon(x, piso + 1 + n, z, "spruce_stairs", facing=cara, half="bottom", shape="straight", waterlogged="false")

    def tejado(self, y, bloque="dark_prismarine", aguja=True):
        """Cubierta conica: anillos de escaleras cada vez mas cerrados."""
        radios = [27, 20, 13.7, 8.5, 5, 2, .5]
        capa = y
        for k, r2 in enumerate(radios):
            sig = radios[k + 1] if k + 1 < len(radios) else -1
            for x, z in self.celdas(lambda a, b: self.dentro(a, b, r2)):
                if not self.dentro(x, z, sig) if sig >= 0 else True:
                    if abs(x) >= abs(z): cara = "west" if x > 0 else "east"
                    else: cara = "north" if z > 0 else "south"
                    if x == z == 0: self.pon(x, capa, z, bloque)
                    else: self.pon(x, capa, z, f"{bloque}_stairs", facing=cara, half="bottom", shape="straight", waterlogged="false")
                else:  # bajo el siguiente anillo: macizo en el borde para que no queden huecos, aire dentro
                    borde = any(not self.dentro(x + a, z + b, r2) for a, b in ((1, 0), (-1, 0), (0, 1), (0, -1)))
                    self.pon(x, capa, z, bloque if borde or not self.dentro(x, z) else "air")
            capa += 1
        if aguja:
            self.pon(0, capa, 0, "dark_prismarine")
            self.pon(0, capa + 1, 0, "end_rod", facing="up")

    # --- mobiliario
    def cofre(self, x, y, z, cara):
        self.pon(x, y, z, "chest", {"id": "minecraft:chest", "LootTable": i("chests/atelier")}, facing=cara, type="single", waterlogged="false")

    def atril(self, x, y, z, cara):
        self.pon(x, y, z, "lectern", {"id": "minecraft:lectern", "Book": {"id": "minecraft:writable_book", "count": 1}, "Page": 0},
                 facing=cara, has_book="true", powered="false")

    def estantes(self, y, donde, alto=2):
        for x, z in donde:
            for dy in range(alto): self.pon(x, y + dy, z, "bookshelf")

    def mesa(self, x, y, z):
        self.pon(x, y, z, "spruce_fence", waterlogged="false", north="false", south="false", east="false", west="false")
        self.pon(x, y + 1, z, "white_carpet")

    def papeles(self, y, n):
        libres = [(x, z) for x, z in self.interior() if self.b.get((x + self.c, y, z + self.c), ("minecraft:air",))[0] == "minecraft:air"
                  and self.b.get((x + self.c, y - 1, z + self.c), ("",))[0].endswith(("silberbretter", "stone_bricks"))]
        for x, z in self.r.sample(libres, min(n, len(libres))): self.pon(x, y, z, "white_carpet")

    def farol(self, x, y, z): self.pon(x, y, z, "lantern", hanging="true", waterlogged="false")

    def marco(self, x, y, z, cara):
        """Marco con un papel colgado en la pared; `cara` es hacia donde mira."""
        abs_ = (x + self.c, y, z + self.c)
        self.e.append({"blockPos": list(abs_), "pos": [abs_[0] + .5, abs_[1] + .5, abs_[2] + .5], "nbt": {
            "id": "minecraft:item_frame", "block_pos": abs_, "Facing": bytes([{"north": 2, "south": 3, "west": 4, "east": 5}[cara]]),
            "Item": {"id": "minecraft:paper", "count": 1}}})

    def golem(self, x, y, z):
        abs_ = (x + self.c, y, z + self.c)
        pos = [abs_[0] + .5, float(y), abs_[2] + .5]
        self.e.append({"blockPos": list(abs_), "pos": pos, "nbt": {"id": i("lehmling"), "Pos": pos}})

    def guardar(self, nombre):
        paleta, bloques = [], []
        for (x, y, z), (b, prop, extra) in sorted(self.b.items()):
            assert 0 <= x < 13 and 0 <= z < 13, (x, y, z)
            e = {"id": b, "properties": prop} if prop else {"id": b}
            if e not in paleta: paleta.append(e)
            bloques.append({"pos": [x, y, z], "state": paleta.index(e), **({"nbt": extra} if extra else {})})
        raiz = {"DataVersion": DATA_VERSION, "size": [13, max(p[1] for p in self.b) + 1, 13],
                "palette": paleta, "blocks": bloques, "entities": self.e}
        p = RES / f"data/{ID}/structure/{nombre}.nbt"
        p.parent.mkdir(parents=True, exist_ok=True)
        p.write_bytes(gzip.compress(struct.pack(">bH", 10, 0) + nbt(raiz)[1], mtime=0))


SUBIDA_A = [(-3, 2), (-3, 1), (-3, 0), (-3, -1), (-2, -1)]
SUBIDA_B = [(3, -2), (3, -1), (3, 0), (3, 1), (2, 1)]


def planta_baja(t):
    """Taller: cofre, atril, estanterias y mesas. Suelo en y=1."""
    t.suelo(1)
    t.vacio(2, 5)
    t.cofre(1, 2, -3, "south")
    t.atril(-1, 2, -2, "south")
    t.estantes(2, [(0, -3), (-1, -3), (-2, -2), (2, -2)])
    t.pon(3, 2, 1, "crafting_table")
    t.pon(3, 2, 2, "cartography_table")
    t.pon(3, 3, 2, "white_candle", candles=3, lit="true", waterlogged="false")
    t.mesa(1, 2, 0)
    t.pon(2, 2, 2, "potted_blue_orchid")


def klein():
    t = Torre(11, 6)
    t.base(); t.muro(1, 6); planta_baja(t); t.puerta()
    for lado in ("north", "west", "east"): t.ventana(3, lado)
    t.suelo(6)
    t.farol(0, 5, 0)
    t.papeles(2, 5)
    t.marco(-1, 4, 3, "north"); t.marco(1, 4, 3, "north")
    t.tejado(7)
    t.guardar("atelier_klein")


def hoch():
    t = Torre(12, 16)
    t.base(); t.muro(1, 16); planta_baja(t); t.puerta()
    t.suelo(6); t.vacio(7, 10); t.suelo(11); t.vacio(12, 16)
    for y in (3, 8, 13):
        for lado in ("north", "west", "east") + (("south",) if y > 3 else ()): t.ventana(y, lado)
    t.escalera(1, SUBIDA_A)
    t.escalera(6, SUBIDA_B)
    # primer piso: biblioteca y escritorio
    t.estantes(7, [(-2, -2), (-1, -3), (1, -3), (-2, 2), (-1, 3), (1, 3)], 3)
    t.atril(0, 7, -2, "south")
    t.mesa(0, 7, 1); t.mesa(-1, 7, 1)
    t.pon(-2, 7, 1, "spruce_stairs", facing="west", half="bottom", shape="straight", waterlogged="false")
    t.farol(0, 10, 0)
    t.papeles(7, 9)
    # segundo piso: estudio con el golem a medio hacer
    t.cofre(0, 12, -3, "south")
    t.pon(-2, 12, -2, "brewing_stand", has_bottle_0="false", has_bottle_1="false", has_bottle_2="false")
    t.pon(-3, 12, -1, "cauldron")
    t.estantes(12, [(-1, -3), (1, -3), (-3, 1), (-3, 2)])
    t.pon(2, 12, -2, "amethyst_block"); t.pon(2, 13, -2, "amethyst_cluster", facing="up", waterlogged="false")
    t.golem(0, 12, 2)
    t.farol(0, 16, 0)
    t.papeles(12, 7)
    for x, cara in ((-1, "north"), (1, "north")):
        t.marco(x, 13, 3, cara); t.marco(x, 4, 3, cara)
    t.tejado(17)
    t.guardar("atelier_hoch")


def ruine():
    t = Torre(13, 8)
    altos = {c: max(2, min(9, round(5.5 + 3.2 * math.sin(math.atan2(c[1], c[0]) * 1.5 + .7) + t.r.uniform(-1.5, 1.5)))) for c in t.muro_celdas()}
    t.base()
    for x, z in t.interior():
        t.pon(x, 1, z, t.r.choice([i("silberbretter"), i("silberbretter"), "mossy_cobblestone", "mossy_stone_bricks", "coarse_dirt"]))
    t.vacio(2, 9)
    t.muro(1, 9, lambda x, z: altos[x, z])
    for y in (2, 3): t.pon(0, y, 4, "air")
    t.cofre(1, 2, -3, "south")
    t.atril(-1, 2, -2, "south")
    t.estantes(2, [(0, -3), (-2, -2)])
    t.estantes(2, [(2, -2), (-3, -1)], 1)
    t.pon(3, 2, 1, "crafting_table")
    t.pon(-3, 2, 1, "cauldron")
    t.pon(1, 2, 1, "cobweb")
    for x, z in t.r.sample(t.interior(), 9):  # escombros
        if (x + t.c, 2, z + t.c) in t.b and t.b[x + t.c, 2, z + t.c][0] == "minecraft:air":
            t.pon(x, 2, z, t.r.choice(["cobblestone", "moss_carpet", "moss_carpet"]))
    t.papeles(2, 5)
    for x, z in t.r.sample([c for c in t.muro_celdas() if altos[c] < 6], 6):  # musgo sobre los muros rotos
        t.pon(x, altos[x, z] + 1, z, "moss_carpet")
    t.guardar("atelier_ruine")


klein(); hoch(); ruine()

TORRES = {"atelier_klein": 3, "atelier_hoch": 2, "atelier_ruine": 2}
for n in TORRES:
    escribir(f"data/{ID}/worldgen/template_pool/{n}.json", {"fallback": "minecraft:empty", "elements": [{"weight": 1, "element": {
        "element_type": "minecraft:single_pool_element", "location": i(n), "processors": {"processors": []}, "projection": "rigid"}}]})
    escribir(f"data/{ID}/worldgen/structure/{n}.json", {"type": "minecraft:jigsaw", "biomes": f"#{ID}:has_structure/atelier",
        "step": "surface_structures", "terrain_adaptation": "beard_thin", "spawn_overrides": {}, "start_pool": i(n), "size": 1,
        "max_distance_from_center": 80, "project_start_to_heightmap": "WORLD_SURFACE_WG", "start_height": {"absolute": -1},
        "use_expansion_hack": False})
escribir(f"data/{ID}/worldgen/structure_set/ateliers.json", {"placement": {"type": "minecraft:random_spread", "spacing": 24, "separation": 9, "salt": 71830412,
    "exclusion_zone": {"other_set": i("riesenbaum"), "chunk_count": 7}},
    "structures": [{"structure": i(n), "weight": p} for n, p in TORRES.items()]})

# el arbol de plata gigante: uno por mancha (welt/Riesenbaum.java). Las torres no arrancan a menos de 7 chunks
escribir(f"data/{ID}/worldgen/structure/riesenbaum.json", {"type": i("riesenbaum"), "biomes": f"#{ID}:has_structure/riesenbaum",
    "step": "surface_structures", "spawn_overrides": {}})
escribir(f"data/{ID}/worldgen/structure_set/riesenbaum.json", {"placement": {"type": i("haine")},
    "structures": [{"structure": i("riesenbaum"), "weight": 1}]})

# ---------------------------------------------------------------- botin
def obj(n, peso, lo=1, hi=1, comp=None):
    mods = []
    if hi > 1: mods.append({"type": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": lo, "max": hi}})
    if comp: mods.append({"type": "minecraft:set_components", "components": comp})
    return {"type": "minecraft:item", "name": n, "weight": peso, **({"modifier": mods} if mods else {})}


ALLTAG = ["trocknen", "wiese", "tee", "omelett", "streicheln", "sterne", "knopf", "farbe"]
RANDZEICHEN = ["weit", "schnell", "lang", "doppelt", "breit", "sanft", "stark", "still"]
comunes = [obj("minecraft:paper", 14, 2, 7), obj("minecraft:book", 6, 1, 3), obj("minecraft:ink_sac", 6, 1, 4), obj("minecraft:feather", 6, 1, 4),
           obj("minecraft:candle", 4, 1, 3), obj("minecraft:amethyst_shard", 4, 1, 4), obj("minecraft:glass_bottle", 4, 1, 3),
           obj("minecraft:bread", 5, 1, 3), obj("minecraft:iron_ingot", 3, 1, 3), obj("minecraft:map", 2)]
reservas = [{"rolls": {"type": "minecraft:uniform", "min": 4, "max": 7}, "entries": comunes}]
if COMPLETO:
    reservas += [
        {"rolls": {"type": "minecraft:uniform", "min": 1, "max": 2}, "entries": [obj(i("siegelseite"), 1, comp={i("siegel"): s}) for s in SIEGEL]},
        {"rolls": 1, "entries": [obj(i("siegelseite"), 1, comp={i("rand"): [r]}) for r in RANDZEICHEN]},
        {"rolls": 1, "condition": {"type": "minecraft:random_chance", "chance": .6}, "entries": [obj(i("alltagsseite"), 1, comp={i("alltag"): a}) for a in ALLTAG]},
        {"rolls": 2, "entries": [obj(i(f"splitter_{e}"), 1, 1, 3) for e in PRIMARIOS]},
        {"rolls": 1, "entries": [obj(i("tintero"), 4), obj(i("feder"), 3), obj(i("reisebuch"), 3)]}]
escribir(f"data/{ID}/loot_table/chests/atelier.json", {"type": "minecraft:chest", "pools": reservas})

# ---------------------------------------------------------------- textos y etiquetas
NOMBRES = {"silberstamm": ("Tronco de plata (Silberstamm)", "Silver log (Silberstamm)"),
           "silberbretter": ("Tablones de plata", "Silver planks"),
           "himmelslaub": ("Hojas celestes (Himmelslaub)", "Sky leaves (Himmelslaub)"),
           "cyanlaub": ("Hojas cian (Cyanlaub)", "Cyan leaves (Cyanlaub)"),
           "elektrolaub": ("Hojas azul eléctrico (Elektrolaub)", "Electric blue leaves (Elektrolaub)"),
           "silbersetzling": ("Plantón de plata", "Silver sapling"),
           "rieseneichensetzling": ("Plantón de gran roble", "Giant oak sapling"),
           "blauerde": ("Tierra azul (Blauerde)", "Blue soil (Blauerde)"),
           "blaugras": ("Hierba azul (Blaugras)", "Blue grass (Blaugras)")}
es = {f"block.{ID}.{k}": v[0] for k, v in NOMBRES.items()}
en = {f"block.{ID}.{k}": v[1] for k, v in NOMBRES.items()}
es[f"biome.{ID}.silberhain"] = "Silberhain (arboleda de plata)"
en[f"biome.{ID}.silberhain"] = "Silberhain (silver grove)"
HOJ = [i(n) for n in HOJAS]
BROTES = [i("silbersetzling"), i("rieseneichensetzling")]
SUELO = [i("blauerde"), i("blaugras")]
etiquetas = {
    "minecraft:block/mineable/axe": [i("silberstamm"), i("silberbretter")],
    "minecraft:block/mineable/hoe": HOJ,
    "minecraft:block/mineable/shovel": SUELO,
    "minecraft:block/dirt": [i("blauerde")], "minecraft:item/dirt": [i("blauerde")],
    "minecraft:block/grass_blocks": [i("blaugras")],
    "minecraft:block/turns_into_farmland": SUELO,
    "minecraft:block/turns_into_dirt_path": SUELO,
    "minecraft:block/cannot_replace_below_tree_trunk": SUELO,
    "minecraft:block/animals_spawnable_on": [i("blaugras")],
    "minecraft:block/wolves_spawnable_on": [i("blaugras")],
    "minecraft:block/foxes_spawnable_on": [i("blaugras")],
    "minecraft:block/rabbits_spawnable_on": [i("blaugras")],
    "minecraft:block/valid_spawn": [i("blaugras")],
    "minecraft:worldgen/biome/is_overworld": [i("silberhain")],
    "minecraft:worldgen/biome/is_forest": [i("silberhain")],
    f"{ID}:worldgen/biome/has_structure/riesenbaum": [i("silberhain")],
    f"{ID}:worldgen/biome/has_structure/atelier": [i("silberhain"), *mc("plains", "sunflower_plains", "forest", "flower_forest", "birch_forest",
        "old_growth_birch_forest", "meadow", "taiga", "snowy_taiga", "snowy_plains", "savanna", "cherry_grove", "windswept_hills", "windswept_forest")],
}
for tipo in ("block", "item"):
    etiquetas.update({f"minecraft:{tipo}/logs": [i("silberstamm")], f"minecraft:{tipo}/logs_that_burn": [i("silberstamm")],
                      f"minecraft:{tipo}/planks": [i("silberbretter")], f"minecraft:{tipo}/leaves": HOJ, f"minecraft:{tipo}/saplings": BROTES})
fragmento("welt", es, en, etiquetas)
print("welt: ok", "(completo)" if COMPLETO else "(botin vanilla)")
