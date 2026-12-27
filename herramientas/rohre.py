"""Rohre: tuberias de cobre, valvula, filtro y botes de tinta."""
import ast
from itertools import product
from PIL import Image, ImageDraw
from base import *

DIRS = ["north", "south", "east", "west", "up", "down"]
EJE = {"north": 2, "south": 2, "east": 0, "west": 0, "up": 1, "down": 1}
# giros de un modelo que mira arriba (para el volante) y de uno que mira al norte (para la etiqueta)
DESDE_ARRIBA = {"up": {}, "down": {"x": 180}, "north": {"x": 90}, "south": {"x": 90, "y": 180}, "east": {"x": 90, "y": 90}, "west": {"x": 90, "y": 270}}
DESDE_NORTE = {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}
# los emblemas de cada elemento son los de los tinteros
ARBOL = ast.parse((RAIZ / "herramientas/alchemie.py").read_text(encoding="utf-8"))
EMBLEMAS = next(ast.literal_eval(n.value) for n in ARBOL.body if isinstance(n, ast.Assign) and getattr(n.targets[0], "id", "") == "EMBLEMAS")

# Pocos tonos, zonas lisas y ni una mota: en un pasillo de botes todo se repite (ver docs de estilo).
CLARO, MEDIO, OSCURO, JUNTA = rgb("DC8E54"), rgb("C8743C"), rgb("A45C32"), rgb("844A2C")
VERDE, ROJO = ("74D66C", "4DB848", "358A34"), ("EC6A5C", "D2423A", "9C2C2A")


def px(img, x, y, c, a=255):
    img.putpixel((x, y), tuple(c[:3]) + (a,))


def liso(c, a=255):
    return Image.new("RGBA", (16, 16), tuple(c) + (a,))


def bisel(img, x1, y1, x2, y2, claro=CLARO, oscuro=OSCURO, a=255):
    """Arista de luz arriba y a la izquierda, de sombra abajo y a la derecha."""
    d = ImageDraw.Draw(img)
    d.line([(x1, y2), (x2, y2), (x2, y1)], fill=tuple(oscuro) + (a,))
    d.line([(x1, y2 - 1), (x1, y1), (x2 - 1, y1)], fill=tuple(claro) + (a,))


# --- Texturas ---
def tubo(vertical):
    """Cana de 4 px (6 a 9): un brillo a lo largo y la sombra al otro lado."""
    img = liso(MEDIO)
    for i in range(16):
        for j, c in ((6, CLARO), (9, OSCURO)):
            px(img, *((j, i) if vertical else (i, j)), c)
    return img


def nudo():
    """Aro de 6x6 (pixeles 5 a 10)."""
    img = liso(MEDIO)
    bisel(img, 5, 5, 10, 10)
    return img


def caja_valvula(tonos):
    """Cara de 8x8 (4 a 11): cuerpo de cobre y un aro de color alrededor del tubo."""
    img = liso(MEDIO)
    bisel(img, 4, 4, 11, 11)
    ImageDraw.Draw(img).rectangle([5, 5, 10, 10], outline=rgb(tonos[1]) + (255,))
    return img


def volante(tonos):
    """Aro grueso con cruz, visto de frente."""
    filas = ["..llll..",
             ".lmmmml.",
             "lm.mm.mo",
             "lmmmmmmo",
             "lmmmmmmo",
             "lm.mm.mo",
             ".mmmmmm.",
             "..oooo.."]
    img = Image.new("RGBA", (16, 16))
    img.paste(dibujo(filas, {k: rgb(h) for k, h in zip("lmo", tonos)}), (4, 4))
    return img


def marco_filtro():
    """Armazon de 8x8 con la ventana abierta."""
    img = Image.new("RGBA", (16, 16))
    bisel(img, 4, 4, 11, 11)
    return img


def mirilla():
    """Casi blanco para tintar: un reflejo arriba y sombra abajo."""
    img = liso((228, 228, 228))
    bisel(img, 4, 4, 11, 11, (255, 255, 255), (196, 196, 196))
    ImageDraw.Draw(img).rectangle([5, 5, 6, 6], fill=(255, 255, 255, 255))
    return img


def vidrio(w, h, reflejo=True):
    """Cara del bote en la esquina superior izquierda: casi vacia, con borde y un reflejo."""
    img = liso((0, 0, 0), 0)
    d = ImageDraw.Draw(img)
    d.rectangle([0, 0, w - 1, h - 1], fill=(196, 230, 240, 28))
    bisel(img, 0, 0, w - 1, h - 1, (232, 248, 255), (170, 208, 224), 150)
    if reflejo:
        d.line([(2, 2), (2, h - 5)], fill=(255, 255, 255, 110))
    return img


def liquido(arriba):
    """Plano y para tintar; la superficie, algo mas clara."""
    img = liso((250, 250, 250) if arriba else (212, 212, 212))
    return img


def tapa():
    img = liso(MEDIO)
    bisel(img, 3, 3, 12, 12)
    return img


def canto():
    """Dos filas: brillo y tono medio."""
    img = liso(MEDIO)
    ImageDraw.Draw(img).line([(0, 0), (15, 0)], fill=CLARO + (255,))
    return img


def etiqueta(e):
    """Papel de 7x7 con el emblema del elemento, grande y de un solo color."""
    color = rgb(ELEMENTOS[e])
    if sum(color) > 430:  # los colores claros se oscurecen para leerse sobre papel
        color = mezcla(color, (40, 34, 60), .42)
    img = liso((240, 230, 200))
    ImageDraw.Draw(img).line([(0, 6), (6, 6), (6, 0)], fill=(212, 198, 164, 255))
    for y, fila in enumerate(EMBLEMAS[e]):
        for x, c in enumerate(fila):
            if c == "#":
                px(img, 1 + x, 1 + y, color)
    return img


textura("block/rohr_h", tubo(False))
textura("block/rohr_v", tubo(True))
textura("block/rohr_nudo", nudo())
for n, c in (("abierto", VERDE), ("cerrado", ROJO)):
    textura(f"block/rohrventil_{n}", caja_valvula(c))
    textura(f"block/rohrventil_volante_{n}", volante(c))
textura("block/rohrfilter_marco", marco_filtro())
textura("block/rohrfilter_mirilla", mirilla())
textura("block/tintenglas_lado", vidrio(12, 11))
textura("block/tintenglas_tapa_vidrio", vidrio(12, 12, False))
textura("block/tintenglas_liquido", liquido(False))
textura("block/tintenglas_superficie", liquido(True))
textura("block/tintenglas_tapa", tapa())
textura("block/tintenglas_canto", canto())
for e in ELEMENTOS:
    textura(f"block/etiqueta_{e}", etiqueta(e))


# --- Modelos ---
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


TUBOS = {"h": "rohr_h", "v": "rohr_v", "particle": "rohr_h", "nudo": "rohr_nudo"}


def canal(eje, a, b):
    """Trozo de cana de 4x4 entre a y b a lo largo de un eje, sin tapas en sus extremos interiores."""
    desde, hasta = [6, 6, 6], [10, 10, 10]
    desde[eje], hasta[eje] = a, b
    faces = {}
    if eje == 0:
        for c in ("north", "south", "up", "down"):
            faces[c] = cara("h", [a, 6, b, 10])
    elif eje == 2:
        for c in ("east", "west"):
            faces[c] = cara("h", [a, 6, b, 10])
        for c in ("up", "down"):
            faces[c] = cara("v", [6, a, 10, b])
    else:
        for c in ("north", "south", "east", "west"):
            faces[c] = cara("v", [6, 16 - b, 10, 16 - a])
    return {"from": desde, "to": hasta, "faces": faces}


def brazo(d):
    eje, lejos = EJE[d], d in ("south", "east", "up")
    e = canal(eje, 11 if lejos else 0, 16 if lejos else 5)
    e["faces"][d] = cara("nudo", [6, 6, 10, 10], cullface=d)  # boca, para cuando no hay nada enfrente
    return e


NUDO = caja([5, 5, 5], [11, 11, 11], "nudo")
for d in DIRS:
    modelo(f"kupferrohr_brazo_{d}", [brazo(d)], TUBOS)
modelo("kupferrohr_nudo", [NUDO], TUBOS)
for letra, eje in zip("xyz", range(3)):
    modelo(f"kupferrohr_recto_{letra}", [canal(eje, 5, 11)], TUBOS)


def brazos(extra_tex=None):
    return [{"apply": {"model": f"{ID}:block/kupferrohr_brazo_{d}"}, "when": {d: "true"}} for d in DIRS]


RECTOS = {"x": ("east", "west"), "y": ("up", "down"), "z": ("north", "south")}
partes = brazos()
for letra, par in RECTOS.items():
    partes.append({"apply": {"model": f"{ID}:block/kupferrohr_recto_{letra}"}, "when": {d: str(d in par).lower() for d in DIRS}})
rectos = [set(p) for p in RECTOS.values()]
con_nudo = [c for c in product(("false", "true"), repeat=6) if {d for d, v in zip(DIRS, c) if v == "true"} not in rectos]
partes.append({"apply": {"model": f"{ID}:block/kupferrohr_nudo"}, "when": {"OR": [dict(zip(DIRS, c)) for c in con_nudo]}})
escribir(f"assets/{ID}/blockstates/kupferrohr.json", {"multipart": partes})

# valvula: cuerpo con testigo y volante en la primera cara libre
for estado in ("abierto", "cerrado"):
    modelo(f"rohrventil_{estado}", [caja([4, 4, 4], [12, 12, 12], "cuerpo")], {"cuerpo": f"rohrventil_{estado}"})
    y = 14 if estado == "abierto" else 12
    rueda = [{"from": [4, y, 4], "to": [12, y + 1, 12], "faces": {"up": cara("rueda", [4, 4, 12, 12]), "down": cara("rueda", [4, 4, 12, 12])}}]
    if estado == "abierto":
        rueda.append(caja([7, 12, 7], [9, 14, 9], "eje", ("north", "south", "east", "west")))
    modelo(f"rohrventil_volante_{estado}", rueda, {"rueda": f"rohrventil_volante_{estado}", "eje": "rohr_nudo"})
CERRADA = [{"abierto": "false"}, {"activado": "true"}]
ABIERTA = {"abierto": "true", "activado": "false"}
partes = brazos()
partes += [{"apply": {"model": f"{ID}:block/rohrventil_abierto"}, "when": ABIERTA},
           {"apply": {"model": f"{ID}:block/rohrventil_cerrado"}, "when": {"OR": CERRADA}}]
libres = ["up", "north", "south", "west", "east", "down"]
for i, d in enumerate(libres):
    ocupadas = {o: "true" for o in libres[:i]}
    ocupadas[d] = "false"
    partes.append({"apply": {"model": f"{ID}:block/rohrventil_volante_abierto", **DESDE_ARRIBA[d]}, "when": {**ocupadas, **ABIERTA}})
    partes.append({"apply": {"model": f"{ID}:block/rohrventil_volante_cerrado", **DESDE_ARRIBA[d]},
                   "when": {"AND": [ocupadas, {"OR": CERRADA}]}})
escribir(f"assets/{ID}/blockstates/rohrventil.json", {"multipart": partes})

# filtro: armazon y mirilla tintada (tintindex 0)
NUCLEO = [caja([4, 4, 4], [12, 12, 12], "marco"), caja([4.25, 4.25, 4.25], [11.75, 11.75, 11.75], "mirilla", tintindex=0)]
modelo("rohrfilter_nudo", NUCLEO, {"marco": "rohrfilter_marco", "mirilla": "rohrfilter_mirilla"})
escribir(f"assets/{ID}/blockstates/rohrfilter.json", {"multipart": brazos() + [{"apply": {"model": f"{ID}:block/rohrfilter_nudo"}}]})

# objetos de las tuberias: un tramo de lado a lado
tramo = [canal(0, 0, 5), canal(0, 11, 16)]
for e, d in zip(tramo, ("west", "east")):
    e["faces"][d] = cara("nudo", [6, 6, 10, 10])
modelo("kupferrohr_objeto", tramo + [NUDO], TUBOS)
modelo("rohrventil_objeto", tramo + [caja([4, 4, 4], [12, 12, 12], "cuerpo"), caja([7, 12, 7], [9, 14, 9], "nudo", ("north", "south", "east", "west")),
       {"from": [4, 14, 4], "to": [12, 15, 12], "faces": {"up": cara("rueda", [4, 4, 12, 12]), "down": cara("rueda", [4, 4, 12, 12])}}],
       {**TUBOS, "cuerpo": "rohrventil_abierto", "rueda": "rohrventil_volante_abierto"})
modelo("rohrfilter_objeto", tramo + NUCLEO, {**TUBOS, "marco": "rohrfilter_marco", "mirilla": "rohrfilter_mirilla"})
objeto_de_bloque("kupferrohr", f"{ID}:block/kupferrohr_objeto")
objeto_de_bloque("rohrventil", f"{ID}:block/rohrventil_objeto")
escribir(f"assets/{ID}/items/rohrfilter.json", {"model": {"type": "minecraft:model", "model": f"{ID}:block/rohrfilter_objeto",
         "tints": [{"type": "minecraft:constant", "value": 0x9FB4BC}]}})


# --- Bote ---
def franja(a, b, tex, **mas):
    """Caja cuyos lados usan las filas de arriba de una textura de franjas."""
    e = caja(a, b, "tapa", ("up", "down"))
    w, h = b[0] - a[0], b[1] - a[1]
    for c in ("north", "south", "east", "west"):
        e["faces"][c] = cara(tex, [0, 0, w, h])
    return e


lados = {c: cara("lado", [0, 0, 12, 11]) for c in ("north", "south", "east", "west")}
lados.update({c: cara("techo", [0, 0, 12, 12]) for c in ("up", "down")})
COBRES = {"tapa": "tintenglas_tapa", "canto": "tintenglas_canto"}
bote = [{"from": [2, 0, 2], "to": [14, 11, 14], "faces": lados},
        franja([3, 11, 3], [13, 13, 13], "canto"), franja([5, 13, 5], [11, 14, 11], "canto")]
modelo("tintenglas", bote, {"lado": "tintenglas_lado", "techo": "tintenglas_tapa_vidrio", **COBRES, "particle": "tintenglas_tapa"},
       ambientocclusion=False)
modelo("tintenglas_tubo", [canal(1, 14, 16)], TUBOS)
for n in range(1, 9):
    alto = .5 + n * 1.25
    e = {"from": [3, .5, 3], "to": [13, alto, 13], "faces": {
        **{c: cara("lado", [3, 11 - alto, 13, 10.5], tintindex=0) for c in ("north", "south", "east", "west")},
        "up": cara("arriba", [3, 3, 13, 13], tintindex=0), "down": cara("lado", [3, 3, 13, 13], tintindex=0)}}
    modelo(f"tintenglas_liquido_{n}", [e], {"lado": "tintenglas_liquido", "arriba": "tintenglas_superficie"}, ambientocclusion=False)
for e in ELEMENTOS:
    modelo(f"etiqueta_{e}", [{"from": [4.5, 2.5, 1.75], "to": [11.5, 9.5, 2], "faces": {"north": cara("papel", [0, 0, 7, 7])}}],
           {"papel": f"etiqueta_{e}"}, ambientocclusion=False)

partes = [{"apply": {"model": f"{ID}:block/tintenglas"}},
          {"apply": {"model": f"{ID}:block/tintenglas_tubo"}, "when": {"tubo": "true"}}]
partes += [{"apply": {"model": f"{ID}:block/tintenglas_liquido_{n}"}, "when": {"nivel": str(n)}} for n in range(1, 9)]
for e in ELEMENTOS:
    for d, g in DESDE_NORTE.items():
        partes.append({"apply": {"model": f"{ID}:block/etiqueta_{e}", **g}, "when": {"etiqueta": "true", "element": e, "facing": d}})
escribir(f"assets/{ID}/blockstates/tintenglas.json", {"multipart": partes})


# objeto: el mismo bote, con lo que diga su custom_model_data (nivel, etiqueta, elemento, color)
def m(nombre, **mas):
    return {"type": "minecraft:model", "model": f"{ID}:block/{nombre}", **mas}


VACIO = {"type": "minecraft:empty"}
escribir(f"assets/{ID}/items/tintenglas.json", {"model": {"type": "minecraft:composite", "models": [
    {"type": "minecraft:range_dispatch", "property": "minecraft:custom_model_data", "fallback": VACIO, "entries": [
        {"threshold": n, "model": m(f"tintenglas_liquido_{n}", tints=[{"type": "minecraft:custom_model_data", "default": 0xD8E4F0}])}
        for n in range(1, 9)]},
    {"type": "minecraft:condition", "property": "minecraft:custom_model_data", "on_false": VACIO, "on_true":
        {"type": "minecraft:select", "property": "minecraft:custom_model_data", "fallback": VACIO,
         "cases": [{"when": e, "model": m(f"etiqueta_{e}")} for e in ELEMENTOS]}},
    m("tintenglas")]}})


# --- Botin, recetas, textos ---
for b in ("kupferrohr", "rohrventil", "rohrfilter"):
    suelta_si_mismo(b)
escribir(f"data/{ID}/loot_table/blocks/tintenglas.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [
    {"type": "minecraft:item", "name": f"{ID}:tintenglas", "modifier": {"type": "minecraft:copy_components", "source": "block_entity",
     "include": [f"{ID}:glas", "minecraft:custom_model_data"]}}]}]})


def receta(nombre, patron, claves, cantidad=1):
    escribir(f"data/{ID}/recipe/{nombre}.json", {"type": "minecraft:crafting_shaped", "key": claves, "pattern": patron,
                                                  "result": {"id": f"{ID}:{nombre}", "count": cantidad}})


def sin_forma(nombre, ingredientes):
    escribir(f"data/{ID}/recipe/{nombre}.json", {"type": "minecraft:crafting_shapeless", "ingredients": ingredientes,
                                                  "result": {"id": f"{ID}:{nombre}", "count": 1}})


COPPER, GLASS = "minecraft:copper_ingot", "minecraft:glass"
receta("kupferrohr", ["CCC", "G G", "CCC"], {"C": COPPER, "G": GLASS}, 8)
receta("tintenglas", [" C ", "G G", "GGG"], {"C": COPPER, "G": GLASS})
sin_forma("rohrventil", [f"{ID}:kupferrohr", "minecraft:lever"])
sin_forma("rohrfilter", [f"{ID}:kupferrohr", "minecraft:glass_pane", "minecraft:amethyst_shard"])

es, en = {}, {}
for k, a, b in (("block.silbertinte.kupferrohr", "Kupferrohr (tubería de cobre)", "Kupferrohr (copper pipe)"),
                ("block.silbertinte.rohrventil", "Rohrventil (válvula)", "Rohrventil (valve)"),
                ("block.silbertinte.rohrfilter", "Rohrfilter (filtro)", "Rohrfilter (filter)"),
                ("block.silbertinte.tintenglas", "Tintenglas (bote de tinta)", "Tintenglas (ink jar)"),
                ("silbertinte.rohrventil.abierta", "Válvula abierta", "Valve open"),
                ("silbertinte.rohrventil.cerrada", "Válvula cerrada", "Valve closed"),
                ("silbertinte.rohrventil.redstone", "La redstone la mantiene cerrada", "Redstone holds it closed"),
                ("silbertinte.rohrfilter.solo", "Solo deja pasar %s", "Only lets %s through"),
                ("silbertinte.rohrfilter.todo", "Deja pasar todo", "Lets everything through"),
                ("silbertinte.tintenglas.contiene", "%s %s/%s", "%s %s/%s"),
                ("silbertinte.tintenglas.vacio", "Vacío", "Empty"),
                ("silbertinte.tintenglas.etiqueta", "Etiquetado", "Labelled"),
                ("silbertinte.tintenglas.reservado", "Reservado para %s", "Reserved for %s"),
                ("silbertinte.tintenglas.falta", "No hay tinta suficiente en el bote", "Not enough ink in the jar"),
                ("silbertinte.tintenglas.no", "Con eso no se saca tinta de este bote", "That cannot draw ink from this jar"),
                ("silbertinte.tintenglas.otra", "El bote guarda otra tinta", "The jar holds another ink"),
                ("silbertinte.tintenglas.sin_tinta", "Lleva una tinta en la otra mano para etiquetar el bote", "Hold an ink in the other hand to label the jar")):
    es[k], en[k] = a, b
BLOQUES = [f"{ID}:{b}" for b in ("kupferrohr", "rohrventil", "rohrfilter", "tintenglas")]
fragmento("rohre", es, en, {"minecraft:block/mineable/pickaxe": BLOQUES})
print("rohre: ok")
