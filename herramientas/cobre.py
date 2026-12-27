"""Cobre: hornillos, alambique, embudos, bombas, cristal de agua, grifo, llave magica y las primeras tintas."""
from cajas import *

PLATA, LATON, HIERRO, LADRILLO, HOLLIN = rgb("D8E4F0"), rgb("D49A48"), rgb("55526A"), rgb("94503E"), (34, 26, 28)


def tono(c, t):
    """Mas claro (t > 0) o mas oscuro (t < 0)."""
    return mezcla(c, (255, 255, 255) if t > 0 else (18, 16, 38), abs(t))


def runa(img, nombre, x, y, paso, color):
    """El trazo de una inscripcion, grabado: la misma forma que hay que dibujar."""
    t = INSCRIPCIONES[nombre]["trazo"]
    d = ImageDraw.Draw(img)
    p = [(x + n % 3 * paso, y + n // 3 * paso) for n in t]
    d.line([(a, b + 1) for a, b in p], fill=tono(img.getpixel((0, 1))[:3], -.35) + (255,))
    d.line(p, fill=color + (255,))
    return img


def placa(nombre, fondo, color):
    """Chapita de 7x7 con la inscripcion de la pieza, en la esquina de arriba a la izquierda."""
    img = liso(tono(fondo, -.5))
    t = INSCRIPCIONES[nombre]["trazo"]
    ImageDraw.Draw(img).line([(n % 3 * 3, n // 3 * 3) for n in t], fill=color + (255,))
    textura(f"block/{nombre}_placa", img)


def hollin(img, x1, x2, y1, y2, k=.6):
    """Tizne que sube desde y2 y se pierde en y1."""
    for y in range(y1, y2 + 1):
        toca(img, [(x, y) for x in range(x1, x2 + 1)], HOLLIN, k * (y - y1 + 1) / (y2 - y1 + 1))
    return img


# --- Texturas ---
def chapa(c=MEDIO):
    """Metal de una pieza: brillo a la izquierda, sombra a la derecha, canto claro arriba."""
    img = liso(c)
    d = ImageDraw.Draw(img)
    d.rectangle([4, 0, 5, 15], fill=tono(c, .14))
    d.line([(12, 0), (12, 15)], fill=tono(c, -.1))
    d.line([(0, 0), (15, 0)], fill=tono(c, .2))
    d.line([(0, 15), (15, 15)], fill=tono(c, -.2))
    return toca(img, [(2, 0), (3, 0), (9, 0), (15, 4), (15, 5), (0, 10), (13, 15)], tono(c, .34))  # cantos gastados


def aro(c, remache):
    img = liso(c)
    d = ImageDraw.Draw(img)
    for y in range(0, 16, 2):
        d.line([(0, y), (15, y)], fill=tono(c, .12))
    for x in range(1, 16, 4):
        for y in range(0, 16, 4):
            px(img, x, y, remache)
    return img


def ladrillo(c=LADRILLO, junta=None):
    img = liso(c)
    junta = junta or tono(c, -.22)
    for y in range(16):
        for x in range(16):
            if y % 4 == 3 or (x + y // 4 * 4) % 8 == 7:
                px(img, x, y, junta)
            elif y % 4 == 0:
                px(img, x, y, tono(c, .1))
    return img


def rejilla(barra, fondo):
    img = liso(fondo)
    d = ImageDraw.Draw(img)
    for i in range(1, 16, 4):
        d.rectangle([i, 0, i + 1, 15], fill=barra)
        d.line([(i, 0), (i, 15)], fill=tono(barra, .16))
    d.rectangle([0, 0, 15, 15], outline=barra + (255,))
    return img


def boca():
    img = chapa(tono(MEDIO, -.08))
    d = ImageDraw.Draw(img)
    d.rectangle([6, 6, 9, 9], fill=(108, 64, 48))
    d.rectangle([5, 5, 10, 10], outline=CLARO + (255,))
    toca(img, [(10, 10), (9, 10), (10, 9)], tono(MEDIO, -.25))
    return toca(img, [(6, 10), (5, 9), (8, 10)], PATINA[0], .7)  # por aqui pasa agua


def cristal(c):
    img = liso(c)
    d = ImageDraw.Draw(img)
    d.polygon([(0, 0), (9, 0), (0, 9)], fill=tono(c, .35))
    d.polygon([(15, 15), (15, 7), (7, 15)], fill=tono(c, -.25))
    d.line([(9, 0), (0, 9)], fill=tono(c, .6))
    return img


for n, c in (("cobre", MEDIO), ("laton", LATON), ("hierro", HIERRO), ("acero", rgb("A9B4BD")), ("viento", rgb("BFF0D4"))):
    textura(f"block/pieza_{n}", chapa(c))
for n, c in (("hierro", HIERRO), ("acero", rgb("A9B4BD"))):
    textura(f"block/pieza_{n}_clavos", remaches(chapa(c), [(x, y) for x in (1, 5, 10, 14) for y in (1, 6, 11, 14)]))
textura("block/pieza_aro", aro(tono(MEDIO, -.12), CLARO))
textura("block/pieza_boca", boca())
textura("block/pieza_hollin", liso(HOLLIN))
textura("block/pieza_rejilla", rejilla(HIERRO, (30, 26, 40)))
textura("block/pieza_visor", liso((44, 40, 56)))
textura("block/pieza_agua", cristal(rgb("3F76E4")))
textura("block/pieza_liquido", cristal((226, 226, 226)))
v = liso((0, 0, 0), 0)
ImageDraw.Draw(v).rectangle([0, 0, 15, 15], fill=(200, 230, 240, 36))
ImageDraw.Draw(v).line([(5, 8), (5, 12)], fill=(255, 255, 255, 150))
ImageDraw.Draw(v).line([(10, 8), (10, 10)], fill=(255, 255, 255, 150))
textura("block/pieza_vidrio", v)

for n, base, metal, run in (("hornillo", LADRILLO, HIERRO, None), ("hornillo_brasas", rgb("8A3B30"), rgb("B4602E"), rgb("FFB04A")),
                            ("hornillo_eterno", rgb("4C4468"), rgb("8A7BC8"), rgb("D9CCFF"))):
    img = ladrillo(base)
    if not run:  # el tosco: ladrillos de varias hornadas, uno roto y barro en las juntas
        for x1, y1, k in ((0, 4, -.16), (8, 8, .1), (4, 12, -.1), (12, 4, .08)):
            toca(img, [(x, y) for x in range(x1, x1 + 7 if x1 < 9 else 16) for y in range(y1, y1 + 3) if (x + y // 4 * 4) % 8 != 7], tono(base, k), .7)
        toca(img, [(5, 9), (6, 9), (6, 10), (10, 5), (11, 5)], tono(base, -.5))
    frente = hollin(img.copy(), 4, 11, 3, 6) if n != "hornillo_eterno" else img
    textura(f"block/{n}_ladrillo", frente)
    textura(f"block/{n}_lado", runa(img.copy(), n, 4, 4, 4, tono(run, -.12)) if run else hollin(img.copy(), 2, 13, 3, 4, .35))
    if run:  # solo el trazo: es lo que luce al arder
        luz = Image.new("RGBA", (16, 16))
        ImageDraw.Draw(luz).line([(4 + i % 3 * 4, 4 + i // 3 * 4) for i in INSCRIPCIONES[n]["trazo"]], fill=mezcla(run, (255, 255, 255), .35) + (255,))
        textura(f"block/{n}_runa", luz)
    textura(f"block/{n}_metal", remaches(chapa(metal), [(1, 1), (14, 1), (1, 13), (14, 13), (1, 7), (14, 7)] + ([(5, 1), (10, 1), (5, 13), (10, 13)] if run else [])))
    textura(f"block/{n}_parrilla", rejilla(metal, HOLLIN))
    textura(f"block/{n}_parrilla_viva", rejilla(metal, {"hornillo_eterno": rgb("9D7BFF")}.get(n, rgb("F07A24"))))

for n, c in (("embudo", PLATA), ("embudo_viento", rgb("BFF0D4"))):
    img = remaches(chapa(), [(2, 1), (13, 1), (2, 4), (13, 4)])
    toca(img, [(4, y) for y in range(1, 6)] + [(11, y) for y in range(1, 6)], tono(MEDIO, -.18))  # costura a cada lado de la runa
    textura(f"block/{n}_lado", runa(img, n, 6, 1, 2, c))
# cuerpo del alambique: remaches bajo cada aro y verdin al pie y en las juntas
img = remaches(chapa(), [(3, 7), (6, 7), (9, 7), (12, 7), (3, 12), (12, 12)])
textura("block/alambique_cuerpo", verdin(img, {(2, 12): 3, (3, 13): 2, (12, 13): 2, (13, 11): 4, (13, 6): 3, (12, 6): 1}))
textura("block/alambique_manometro", dibujo(["blb", "lrw", "bwb"], {"b": LATON, "l": tono(LATON, .35), "w": (236, 226, 204), "r": (190, 62, 46)}).crop((0, 0, 16, 16)))
img = remaches(chapa(), [(4, 4), (11, 4), (4, 9), (11, 9)])
textura("block/extractor_cuerpo", verdin(img, {(4, 8): 3, (5, 9): 2, (11, 8): 3, (10, 10): 1, (12, 7): 4, (3, 7): 4}))
textura("block/bomba_cilindro", toca(remaches(aro(rgb("A9B4BD"), rgb("A9B4BD")), []), [(x, y) for x in range(16) for y in (7, 14)], tono(rgb("A9B4BD"), -.35)))
textura("block/manantial_pila", verdin(remaches(chapa(), [(6, 2), (9, 2), (5, 13), (10, 13)]), {(3, 1): 3, (4, 1): 2, (10, 1): 2, (11, 1): 3, (2, 12): 3, (3, 12): 4, (13, 12): 3, (12, 12): 2}))
AGUA = rgb("3F76E4")
img = cristal(AGUA)
for x, y, n in ((4, 0, 6), (7, 4, 5), (10, 1, 7), (5, 9, 5), (9, 10, 5)):
    toca(img, [(x, y + i) for i in range(n)], (190, 226, 255), .55)
textura("block/manantial_agua", img)
img = liso(AGUA, 150)
for x, y, n in ((0, 1, 5), (1, 6, 6), (3, 3, 4), (4, 9, 5), (6, 0, 6), (8, 5, 7), (11, 2, 5), (13, 8, 6), (15, 3, 6)):
    toca(img, [(x, y + i) for i in range(n)], (214, 238, 255), .7)
textura("block/manantial_chorro", img)
HOJA = rgb("5FB45A")
textura("block/manantial_hoja", dibujo(["dll.", "lcld", ".lcl", "..ld"], {"l": HOJA, "c": tono(HOJA, .3), "d": tono(HOJA, -.25)}).crop((0, 0, 16, 16)))
for n, fondo, c in (("alambique", MEDIO, PLATA), ("extractor", HIERRO, PLATA), ("bomba", rgb("6E7B86"), rgb("E6EEF4")), ("manantial", rgb("35603F"), rgb("B6F2AE")), ("grifo", LATON, PLATA)):
    placa(n, fondo, c)
for n, c in (("activo", rgb("8FD0FF")), ("dormido", tono(MEDIO, -.3))):
    def marco():
        """Bastidor con cantoneras de laton atornilladas."""
        img = chapa()
        bisel(img, 0, 0, 15, 15)
        for x, y in ((0, 0), (12, 0), (0, 12), (12, 12)):
            ImageDraw.Draw(img).rectangle([x, y, x + 3, y + 3], fill=LATON)
            bisel(img, x, y, x + 3, y + 3, tono(LATON, .25), tono(LATON, -.25))
        return remaches(img, [(1, 1), (14, 1), (1, 13), (14, 13)])
    img = verdin(marco(), {(5, 0): 3, (6, 0): 2, (10, 0): 4, (11, 0): 2})  # el agua rebosa por arriba
    textura(f"block/cristal_de_agua_lado_{n}", runa(img, "cristal_de_agua", 3, 3, 5, c))
    img = verdin(marco(), {(5, 0): 1, (6, 0): 1, (10, 15): 1, (11, 15): 1, (0, 9): 2, (15, 5): 2})
    d = ImageDraw.Draw(img)
    d.polygon([(7, 2), (8, 2), (13, 7), (13, 8), (8, 13), (7, 13), (2, 8), (2, 7)], fill=rgb("3F8FE0") if n == "activo" else rgb("4A5F78"), outline=tono(MEDIO, -.35))
    d.line([(4, 7), (7, 4)], fill=(190, 230, 255) if n == "activo" else rgb("6E839C"))
    d.line([(8, 11), (11, 8)], fill=rgb("2A5FA8") if n == "activo" else rgb("37485C"))
    textura(f"block/cristal_de_agua_arriba_{n}", img)
textura("item/llave_magica", dibujo([
    "................",
    "..........cC....",
    ".........cC.....",
    ".........cC...cC",
    ".........cmC.cmC",
    ".........cmmcmmo",
    "........llpmmmo.",
    ".......cLllgooo.",
    "......cmpLlg....",
    ".....cmpmog.....",
    "....vmpmo.......",
    "...vVvmo........",
    "..lVvVo.........",
    ".lLlvo..........",
    ".gllg...........",
    "................"], {"c": CLARO, "C": tono(CLARO, .3), "m": MEDIO, "o": tono(MEDIO, -.4), "p": PLATA,
                                     "l": LATON, "L": tono(LATON, .4), "g": tono(LATON, -.35), "v": rgb("6B4A3A"), "V": rgb("8A6248")}))
modelo_objeto("llave_magica", "minecraft:item/handheld")


# --- Modelos ---
def T(*nombres, **mas):
    return {**{n: f"pieza_{n}" for n in nombres}, **mas}


def giros(nombre, modelo_de, **cuando):
    """Una variante por cada lado; modelo_de recibe el resto del estado."""
    return {f"facing={d},{k}": {"model": f"{ID}:block/{m}", **g} for d, g in DESDE_NORTE.items() for k, m in modelo_de.items()}


VIVAS = {"brasas": "dekanter_brasas", "llama": "dekanter_llama"}
for n in ("hornillo", "hornillo_brasas", "hornillo_eterno"):
    tex = T("hollin", metal=f"{n}_metal", ladrillo=f"{n}_ladrillo", lado=f"{n}_lado", particle=f"{n}_ladrillo")
    tosco, eterno = n == "hornillo", n == "hornillo_eterno"
    cuerpo = [
        caja([0, 0, 0], [16, 2, 16], "lado" if tosco else "metal"), caja([0, 13, 0], [16, 15, 16], "metal"),
        caja([1, 2, 1], [4, 13, 15], "lado", ("west", "south")), caja([12, 2, 1], [15, 13, 15], "lado", ("east", "south")),
        caja([1, 2, 1], [4, 13, 15], "ladrillo", ("north",)), caja([12, 2, 1], [15, 13, 15], "ladrillo", ("north",)),
        caja([4, 9, 1], [12, 13, 15], "ladrillo", ("north", "down")), caja([4, 2, 15], [12, 13, 15], "lado", ("south",)),
        caja([4, 2, 1], [12, 3, 9], "hollin", ("up", "north")), caja([4, 3, 9], [12, 9, 9], "hollin", ("north",)),
        caja([4, 3, 1], [4, 9, 9], "hollin", ("east",)), caja([12, 3, 1], [12, 9, 9], "hollin", ("west",)),
        caja([3, 2, .5], [4, 10, 1], "metal"), caja([12, 2, .5], [13, 10, 1], "metal"), caja([4, 9, .5], [12, 10, 1], "metal"), caja([4, 2, .5], [12, 3, 1], "metal"),
        *[caja([x, 3, .75], [x + .75, 9, 1.5], "metal", ("north", "east", "west")) for x in (5.75, 7.625, 9.5)],
        caja([3, 15, 3], [13, 16, 13], "metal", ("north", "south", "east", "west")),
    ]
    # de mejor en mejor: el tosco es ladrillo sin mas, el de brasas lleva cantoneras y el eterno columnas de cristal
    esquinas = [caja([x, 2, z], [x + 1.75, 13, z + 1.75], "parrilla" if eterno else "metal", ("north", "south", "east", "west")) for x in (.25, 14) for z in (.25, 14)]
    if eterno:
        esquinas += [caja([x, y, z], [x + 2, y + 1.5, z + 2], "metal") for x in (.1, 13.9) for z in (.1, 13.9) for y in (2, 7, 11.5)]
    if not tosco:
        cuerpo += esquinas
    modelo(n, cuerpo + [caja([3, 16, 3], [13, 16, 13], "parrilla", ("up",)), caja([4.5, 3, 2], [11.5, 4, 8.5], "carbon", ("up", "north"))],
           {**tex, "parrilla": f"{n}_parrilla", "carbon": "pieza_hollin"})
    vivo = [caja([3, 16, 3], [13, 16, 13], "parrilla", ("up",), ), caja([4.5, 3, 2], [11.5, 4, 8.5], "brasas", ("up", "north")),
            {"from": [4.5, 4, 5], "to": [9, 7.25, 5], "faces": {"north": cara("llama", [0, 0, 4.5, 3.25])}},
            {"from": [7.5, 4, 6.5], "to": [12, 7.25, 6.5], "faces": {"north": cara("llama", [0, 0, 4.5, 3.25])}}]
    if not tosco:  # al arder se enciende la inscripcion
        vivo += [{"from": a, "to": b, "shade": False, "faces": {c: cara("runa", [1, 3, 15, 14])}} for c, a, b in
                 (("west", [.95, 2, 1], [.95, 13, 15]), ("east", [15.05, 2, 1], [15.05, 13, 15]), ("south", [1, 2, 15.05], [15, 13, 15.05]))]
        tex["runa"] = f"{n}_runa"
    for e in vivo:
        e["light_emission"] = 15
    if n == "hornillo_eterno":
        vivo[1]["faces"] = {k: {**f, "texture": "#parrilla"} for k, f in vivo[1]["faces"].items()}
    modelo(f"{n}_vivo", cuerpo + vivo, {**tex, "parrilla": f"{n}_parrilla_viva", **({"llama": "hornillo_eterno_llama"} if n == "hornillo_eterno" else VIVAS)})
    escribir(f"assets/{ID}/blockstates/{n}.json", {"variants": giros(n, {"lit=false": n, "lit=true": f"{n}_vivo"})})
    objeto_de_bloque(n, f"{ID}:block/{n}_vivo" if n == "hornillo_eterno" else None)
# la llama del eterno es la misma, en violeta
fuego = Image.open(RES / f"assets/{ID}/textures/block/dekanter_llama.png").convert("RGBA")
fuego.putdata([(round(.62 * g + 40), round(.42 * g + 30), 255 if a else 0, a) for r, g, b, a in fuego.get_flattened_data()])
textura("block/hornillo_eterno_llama", fuego)
escribir(f"assets/{ID}/textures/block/hornillo_eterno_llama.png.mcmeta", {"animation": {"frametime": 3, "interpolate": True}})

LADOS4 = ("north", "south", "east", "west")


def en_lado(c, x1, x2, y1, y2, p1, p2):
    """Extremos de una caja puesta en una cara: de x1 a x2 a lo ancho y a una hondura de p1 a p2."""
    return {"north": ([x1, y1, p1], [x2, y2, p2]), "south": ([x1, y1, 16 - p2], [x2, y2, 16 - p1]),
            "west": ([p1, y1, x1], [p2, y2, x2]), "east": ([16 - p2, y1, x1], [16 - p1, y2, x2])}[c]


def boca_de(c, hondo=2.5):
    dentro = {"north": "south", "south": "north", "east": "west", "west": "east"}[c]
    return caja(*en_lado(c, 5.5, 10.5, 5.5, 10.5, 0, hondo), "boca", [d for d in DIRS if d != dentro])


def chapita(c, y, lado, p, x=8):
    """La placa con la inscripcion, atornillada a una cara."""
    e = caja(*en_lado(c, x - lado / 2, x + lado / 2, y, y + lado, p, p + .5), "aro")
    e["faces"][c] = cara("placa", [0, 0, 7, 7])
    return e


BOCAS = [boca_de(c) for c in ("east", "west", "south")]
# visor: al frente, el agua en la ventana ancha y la tinta en la estrecha
VISOR = [caja([3, 2.5, 1], [13, 3.5, 2], "laton"), caja([3, 8.5, 1], [13, 9.5, 2], "laton"),
         *[caja([x, 3.5, 1], [x + 1, 8.5, 2], "laton", ("north", "east", "west")) for x in (3, 5.5, 12)],
         caja([4, 3.5, 1.9], [12, 8.5, 1.9], "visor", ("north",))]
VIDRIO = [caja([6.5, 3.5, 1.2], [12, 8.5, 1.2], "vidrio", ("north",)), caja([4, 3.5, 1.2], [5.5, 8.5, 1.2], "vidrio", ("north",))]
manometro = caja([4.25, 11, 2.75], [7.75, 14.5, 3.75], "laton")
manometro["faces"]["north"] = cara("manometro", [0, 0, 3, 3])
alambique = [
    caja([2, .25, 2], [14, 11, 14], "cuerpo"), caja([1.75, .5, 1.75], [14.25, 1.75, 14.25], "aro"), caja([1.75, 9.75, 1.75], [14.25, 10.75, 14.25], "aro"),
    caja([4, 11, 4], [12, 13, 12], "cobre", (*LADOS4, "up")), caja([6, 13, 6], [10, 15, 10], "cobre", LADOS4), caja([5, 15, 5], [11, 16, 11], "aro"),
    *[caja([x, 0, z], [x + 2, 2.25, z + 2], "laton") for x in (1.5, 12.5) for z in (1.5, 12.5)],  # patas
    manometro, chapita("north", 11, 3.5, 2.75, 10),
    *BOCAS, *VISOR, *VIDRIO]
AT = T("cobre", "aro", "boca", "laton", "visor", "vidrio", cuerpo="alambique_cuerpo", placa="alambique_placa", manometro="alambique_manometro", particle="pieza_cobre")
modelo("alambique", alambique, AT, ambientocclusion=False)
agua = lambda n: [caja([6.5, 3.5, 1.4], [12, 3.5 + n * .625, 1.8], "agua", ("north", "up"))]
tinta = lambda n: [caja([4, 3.5, 1.4], [5.5, 3.5 + n * 1.25, 1.8], "liquido", ("north", "up"), tintindex=0)]
for n in range(1, 9):
    modelo(f"alambique_agua_{n}", agua(n), T("agua"), ambientocclusion=False)
for n in range(1, 5):
    modelo(f"alambique_tinta_{n}", tinta(n), T("liquido"), ambientocclusion=False)
partes = []
for d, g in DESDE_NORTE.items():
    partes.append({"when": {"facing": d}, "apply": {"model": f"{ID}:block/alambique", **g}})
    partes += [{"when": {"facing": d, "agua": str(n)}, "apply": {"model": f"{ID}:block/alambique_agua_{n}", **g}} for n in range(1, 9)]
    partes += [{"when": {"facing": d, "tinta": str(n)}, "apply": {"model": f"{ID}:block/alambique_tinta_{n}", **g}} for n in range(1, 5)]
escribir(f"assets/{ID}/blockstates/alambique.json", {"multipart": partes})
modelo("alambique_objeto", alambique + agua(5), {**AT, "agua": "pieza_agua"}, ambientocclusion=False)
objeto_de_bloque("alambique", f"{ID}:block/alambique_objeto")

for n, borde in (("embudo", "laton"), ("embudo_viento", "viento")):
    modelo(n, [
        caja([6, 0, 6], [10, 4, 10], "cobre", (*LADOS4, "down")), caja([5, 4, 5], [11, 6, 11], "aro"), caja([3, 6, 3], [13, 9, 13], "cobre", (*LADOS4, "down")),
        caja([1, 9, 1], [15, 10, 15], "aro", (*LADOS4, "down")),
        caja([1, 10, 1], [15, 15, 1], "lado", ("north",)), caja([1, 10, 15], [15, 15, 15], "lado", ("south",)),
        caja([1, 10, 1], [1, 15, 15], "lado", ("west",)), caja([15, 10, 1], [15, 15, 15], "lado", ("east",)),
        caja([2, 9.5, 2], [14, 10, 14], "hollin", ("up",)),
        caja([2, 10, 2], [14, 15, 2], "cobre", ("south",)), caja([2, 10, 14], [14, 15, 14], "cobre", ("north",)),
        caja([2, 10, 2], [2, 15, 14], "cobre", ("east",)), caja([14, 10, 2], [14, 15, 14], "cobre", ("west",)),
        caja([.5, 15, .5], [15.5, 16, 2.25], "borde"), caja([.5, 15, 13.75], [15.5, 16, 15.5], "borde"),
        caja([.5, 15, 2.25], [2.25, 16, 13.75], "borde", ("east", "west", "up", "down")), caja([13.75, 15, 2.25], [15.5, 16, 13.75], "borde", ("east", "west", "up", "down"))]
        # el de viento lleva aletas que bajan por las esquinas
        + ([caja([x, 8, z], [x + 1.5, 15, z + 1.5], "borde") for x in (.25, 14.25) for z in (.25, 14.25)] if n == "embudo_viento" else []),
        T("cobre", "aro", "hollin", lado=f"{n}_lado", borde=f"pieza_{borde}", particle="pieza_cobre"), ambientocclusion=False)
    escribir(f"assets/{ID}/blockstates/{n}.json", {"variants": {"": {"model": f"{ID}:block/{n}"}}})
    objeto_de_bloque(n)

ESQUINAS = [(x, z) for x in (1.25, 11.5) for z in (1.25, 11.5)]
TRES = {
    # campana que traga por abajo: falda de rejilla, ancha y baja, y cuerpo que se estrecha
    "extractor": [
        caja([1, .25, 1], [15, 4.5, 15], "rejilla"), caja([.5, 4.5, .5], [15.5, 5.5, 15.5], "clavos"),
        *[caja([x, 0, z], [x + 2, 4.5, z + 2], "clavos") for x in (.75, 13.25) for z in (.75, 13.25)],
        caja([3, 5.5, 3], [13, 11, 13], "cuerpo", LADOS4), caja([2.5, 11, 2.5], [13.5, 12, 13.5], "aro"),
        caja([4.5, 12, 4.5], [11.5, 14, 11.5], "cuerpo", (*LADOS4, "up")), *[chapita(c, .25, 4, .5) for c in LADOS4]],
    # maquina: peana de acero y cuatro cilindros, dos con el vastago arriba y dos abajo
    "bomba": [
        caja([1, 0, 1], [15, 4.5, 15], "clavos"), caja([4, 4.5, 4], [12, 13, 12], "cobre", LADOS4), caja([3.5, 13, 3.5], [12.5, 14, 12.5], "aro"),
        *[p for i, (x, z) in enumerate(ESQUINAS) for alto in [15.5 if i in (0, 3) else 13.5] for p in (
            caja([x, 4.5, z], [x + 3.25, 11.5, z + 3.25], "cilindro", (*LADOS4, "up")), caja([x + 1.125, 11.5, z + 1.125], [x + 2.125, alto - .75, z + 2.125], "hierro", LADOS4),
            caja([x + .5, alto - .75, z + .5], [x + 2.75, alto, z + 2.75], "laton"))],
        *[chapita(c, .25, 4, .5) for c in LADOS4]],
    # fuente: dos pilas, el agua cae de la alta a la baja y le crecen hojas
    "manantial": [
        caja([1, 0, 1], [15, 4.5, 15], "pila", (*LADOS4, "down")), caja([1, 3.5, 1], [15, 3.5, 15], "agua", ("up",)),
        *[caja(*en_lado(c, 1, 15, 3.5, 4.5, 1, 2), "pila", ("up", {"north": "south", "south": "north", "east": "west", "west": "east"}[c])) for c in LADOS4],
        {**caja([5, 3.5, 5], [11, 12, 11], "nucleo", LADOS4), "light_emission": 7},
        caja([2, 12, 2], [14, 15, 14], "pila", (*LADOS4, "down")), caja([2, 14.25, 2], [14, 14.25, 14], "agua", ("up",)),
        *[caja(*en_lado(c, 2, 14, 14.25, 15, 2, 3), "pila", ("up", {"north": "south", "south": "north", "east": "west", "west": "east"}[c])) for c in LADOS4],
        *[caja([x, 3.5, z], [x + 2, 12, z + 2], "chorro", LADOS4) for x in (2.5, 11.5) for z in (2.5, 11.5)],
        *[{"from": a, "to": b, "faces": {c: cara("hoja", [0, 0, 4, 4]) for c in cs}} for a, b, cs in (
            ([1.5, 11.5, 1.9], [5, 15, 1.9], ("north", "south")), ([11, 11.5, 14.1], [14.5, 15, 14.1], ("north", "south")),
            ([1.9, 11.5, 11], [1.9, 15, 14.5], ("east", "west")), ([14.1, 11.5, 1.5], [14.1, 15, 5], ("east", "west")))],
        *[chapita(c, .25, 4, .5) for c in LADOS4]]}
for n, piezas in TRES.items():
    piezas = piezas + [caja([5.5, 14, 5.5], [10.5, 16, 10.5], "boca", (*LADOS4, "up")), *[boca_de(c, 5 if n == "manantial" else 4) for c in LADOS4]]
    metal = "hierro" if n == "extractor" else "acero"
    todas = T("cobre", "aro", "boca", "rejilla", "hierro", "laton", "agua", clavos=f"pieza_{metal}_clavos", placa=f"{n}_placa", cuerpo="extractor_cuerpo",
              cilindro="bomba_cilindro", pila="manantial_pila", nucleo="manantial_agua", chorro="manantial_chorro", hoja="manantial_hoja", particle="pieza_cobre")
    usadas = {f["texture"][1:] for e in piezas for f in e["faces"].values()} | {"particle"}
    modelo(n, piezas, {k: v for k, v in todas.items() if k in usadas}, ambientocclusion=False)
    escribir(f"assets/{ID}/blockstates/{n}.json", {"variants": {"": {"model": f"{ID}:block/{n}"}}})
    objeto_de_bloque(n)

for n in ("activo", "dormido"):
    escribir(f"assets/{ID}/models/block/cristal_de_agua_{n}.json", {"parent": "minecraft:block/cube_column", "textures": {
        "end": f"{ID}:block/cristal_de_agua_arriba_{n}", "side": f"{ID}:block/cristal_de_agua_lado_{n}"}})
escribir(f"assets/{ID}/blockstates/cristal_de_agua.json", {"variants": {f"activo={v}": {"model": f"{ID}:block/cristal_de_agua_{m}"} for v, m in (("true", "activo"), ("false", "dormido"))}})
objeto_de_bloque("cristal_de_agua", f"{ID}:block/cristal_de_agua_activo")


def tubo_grifo(largo):
    """El cuello se alarga hasta el recipiente, que queda dos pixeles por detras del bloque."""
    fondo = 16 + largo
    e = caja([7, 7, 9], [9, 9, 16], "laton", ("up", "down", "east", "west"))
    e["to"][2] = fondo
    p = caja([5.25, 5.25, 14.5], [10.75, 10.75, 15.5], "cobre")
    p["from"][2], p["to"][2] = fondo - 1, fondo + .1
    return [e, p]


for estado, mango in (("cerrado", [caja([5, 12, 7.5], [11, 13, 8.5], "hierro")]), ("abierto", [caja([7.5, 12, 5], [8.5, 13, 11], "hierro")])):
    cuerpo = caja([6.25, 6.25, 6.25], [9.75, 9.75, 9.75], "laton")
    cuerpo["faces"]["north"] = cara("placa", [0, 0, 7, 7])
    grifo = [cuerpo, caja([7.25, 13, 7.25], [8.75, 13.5, 8.75], "laton"), caja([7.25, 3, 7.25], [8.75, 6.5, 8.75], "laton", LADOS4 + ("down",)),
             caja([6.75, 2.5, 6.75], [9.25, 3.5, 9.25], "aro"), caja([7.5, 9.5, 7.5], [8.5, 12, 8.5], "laton", LADOS4), *mango]
    modelo(f"grifo_{estado}", grifo + tubo_grifo(2), T("laton", "cobre", "aro", "hierro", placa="grifo_placa", particle="pieza_laton"), ambientocclusion=False)
escribir(f"assets/{ID}/blockstates/grifo.json", {"variants": giros("grifo", {"abierto=false": "grifo_cerrado", "abierto=true": "grifo_abierto"})})
modelo("grifo_objeto", grifo[:-1] + [caja([5, 12, 7.5], [11, 13, 8.5], "hierro")] + tubo_grifo(-2), T("laton", "cobre", "aro", "hierro", placa="grifo_placa"), ambientocclusion=False,
       display={"gui": {"rotation": [30, 225, 0], "translation": [0, 0, 0], "scale": [1, 1, 1]}, "ground": {"translation": [0, 3, 0], "scale": [.4, .4, .4]},
                "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [.5, .5, .5]}})
objeto_de_bloque("grifo", f"{ID}:block/grifo_objeto")

# --- Botin, recetas y etiquetas ---
PIEZAS = ["hornillo", "hornillo_brasas", "hornillo_eterno", "alambique", "embudo", "embudo_viento", "extractor", "bomba", "manantial", "cristal_de_agua", "grifo"]
for p in PIEZAS:
    suelta_si_mismo(p)


def receta(nombre, datos):
    escribir(f"data/{ID}/recipe/{nombre}.json", datos)


receta("hornillo", {"type": "minecraft:crafting_shaped", "pattern": ["CCC", "LHL"], "result": {"id": f"{ID}:hornillo", "count": 1},
                    "key": {"C": "minecraft:copper_ingot", "L": "minecraft:bricks", "H": "minecraft:furnace"}})
# sin Nether: para la tinta basta una vara de cobre
receta("alambique_basico", {"type": "minecraft:crafting_shaped", "pattern": [" C ", "SSS"], "result": {"id": "minecraft:brewing_stand", "count": 1},
                            "key": {"C": "minecraft:copper_ingot", "S": "#minecraft:stone_crafting_materials"}})
receta("tinta_comun", {"type": "minecraft:brewing", "input": {"item": f"{ID}:tintero_agua"}, "reagent": {"item": ["minecraft:charcoal", "minecraft:coal", "minecraft:ink_sac"]},
                       "output": {"id": f"{ID}:tinta_comun"}})
# aguada: ocho trazos de los 32 que da un alambique de cobre
receta("tinta_silber_aguada", {"type": "minecraft:brewing", "input": {"item": f"{ID}:tinta_comun"}, "reagent": {"item": f"{ID}:silberstamm"},
                               "output": {"id": f"{ID}:tinta_silber", "components": {"minecraft:damage": 24}}})

es, en = {}, {}
for k, a, b in (("item.silbertinte.tintero_agua", "Tintero con agua", "Inkwell of Water"), ("item.silbertinte.tinta_comun", "Tinta común", "Plain Ink"),
                ("item.silbertinte.llave_magica", "Llave mágica", "Magic Wrench"),
                ("block.silbertinte.hornillo", "Hornillo", "Burner"), ("block.silbertinte.hornillo_brasas", "Hornillo de brasas", "Ember Burner"),
                ("block.silbertinte.hornillo_eterno", "Hornillo eterno", "Everburning Burner"), ("block.silbertinte.alambique", "Alambique de cobre", "Copper Still"),
                ("block.silbertinte.embudo", "Embudo mágico", "Magic Funnel"), ("block.silbertinte.embudo_viento", "Embudo de viento", "Wind Funnel"),
                ("block.silbertinte.extractor", "Extractor de agua", "Water Extractor"), ("block.silbertinte.bomba", "Bomba", "Pump"),
                ("block.silbertinte.manantial", "Manantial", "Wellspring"), ("block.silbertinte.cristal_de_agua", "Cristal de agua", "Water Crystal"),
                ("block.silbertinte.grifo", "Grifo", "Tap"),
                ("silbertinte.agua", "Agua", "Water"),
                ("silbertinte.hornillo.eterno", "Arde sin combustible", "Burns without fuel"),
                ("silbertinte.alambique.agua", "Agua: %s/%s (da para %s troncos)", "Water: %s/%s (enough for %s logs)"),
                ("silbertinte.alambique.lleno", "No cabe más agua", "No room for more water"),
                ("silbertinte.alambique.otra_tinta", "Dentro queda otra tinta: vacíalo antes con un grifo", "It still holds another ink: drain it with a tap first"),
                ("silbertinte.alambique.ocupado", "Ya hay algo destilando", "Something is already distilling"),
                ("silbertinte.alambique.grifo", "Para sacar la tinta hace falta un grifo en el costado", "You need a tap on its side to draw the ink"),
                ("silbertinte.grifo.abierto", "Grifo abierto", "Tap open"), ("silbertinte.grifo.cerrado", "Grifo cerrado", "Tap closed"),
                ("silbertinte.grifo.vacio", "No sale nada", "Nothing comes out"), ("silbertinte.grifo.falta", "No hay suficiente", "Not enough"),
                ("silbertinte.grifo.base", "Esa tinta solo se agarra a la tinta de plata", "That ink only takes hold of silver ink"),
                ("silbertinte.grifo.no", "Eso no se puede llenar con este líquido", "That cannot hold this liquid"),
                ("silbertinte.cristal_de_agua.despierto", "El cristal despierta", "The crystal wakes"),
                ("silbertinte.cristal_de_agua.dormido", "El cristal se duerme y recoge su agua", "The crystal sleeps and takes back its water"),
                ("silbertinte.inscripcion.titulo", "Inscribe la pieza", "Inscribe the piece"),
                ("silbertinte.inscripcion.borron", "Un borrón: esa inscripción no existe aquí", "A blot: no such inscription here"),
                ("silbertinte.inscripcion.otra_tinta", "%s se inscribe con tinta %s", "%s is inscribed with %s ink"),
                ("silbertinte.inscripcion.poca_tinta", "Hacen falta %s trazos de tinta en el mismo tintero", "It takes %s strokes of ink from a single inkwell"),
                ("silbertinte.inscripcion.sin_hornillo", "El alambique tiene que estar sobre un hornillo", "The still must stand on a burner")):
    es[k], en[k] = a, b
ids = [f"{ID}:{p}" for p in PIEZAS]
fragmento("cobre", es, en, {"minecraft:block/mineable/pickaxe": ids,
                            f"{ID}:block/piezas": ids + [f"{ID}:{b}" for b in ("kupferrohr", "rohrventil", "rohrfilter", "tintenglas", "deposito", "dekanter")]})
print("cobre: ok")
