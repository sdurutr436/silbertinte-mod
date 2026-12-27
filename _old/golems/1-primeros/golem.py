"""Recursos de los golems: texturas, modelo (GolemModelle.java), objetos, recetas, botin y textos.
La geometria se define solo aqui, para que el modelo y sus texturas no puedan descuadrarse."""
import math, random
from PIL import Image
from base import *

TIPOS = {  # nombre: (color, coloso)
    "lehmling": ("B57B5C", False), "silberling": ("C3D2E4", False),
    "steinriese": ("878D90", True), "eichenriese": ("86612F", True)}
GOLEM = ["ernte", "faeller", "wacht", "traeger", "hirte", "grube", "laterne"]
TRAZOS = {"ernte": [6, 7, 8, 7, 4, 0, 4, 2], "faeller": [7, 4, 3, 1, 5, 4], "wacht": [0, 2, 5, 7, 3, 0],
          "traeger": [0, 3, 6, 8, 5, 2], "hirte": [7, 4, 5, 2, 1], "grube": [0, 1, 4, 5, 8], "laterne": [1, 3, 7, 5, 1, 4]}


def caja(x, y, z, w, h, d, mat="cuerpo"):
    return (x, y, z, w, h, d, mat)


def espejo(c):
    x, y, z, w, h, d, mat = c
    return (-x - w, y, z, w, h, d, mat)


def piezas(tipo):
    """Lista de (parte, padre, pivote, cajas). y crece hacia abajo y los pies estan en y=24."""
    coloso = TIPOS[tipo][1]
    if not coloso:
        cadera, sep = 9, 3
        muslo = [caja(-2, -1, -2, 4, 9, 4)]
        espinilla = [caja(-1.5, 0, -1.5, 3, 7, 3), caja(-2, 6, -3, 4, 2, 5)]
        torso = [caja(-3, -2, -2, 6, 3, 4), caja(-5, -10, -3, 10, 8, 6), caja(-4, -10, -4, 8, 8, 1, "placa")]
        cuello = (0, -10, 0)
        cabeza = [caja(-3, -6, -3, 6, 6, 6, "cara")]
        hombro, x_hombro = -9, 6.5
        brazo = [caja(-1.5, -1, -1.5, 3, 9, 3), caja(-2, 8, -2, 4, 2, 4)]
        if tipo == "lehmling":
            cabeza += [caja(-3.5, -5, -3.6, 7, 1, 1), caja(-2, -7, -2, 4, 1, 4)]
            brazo += [caja(dx, 10, -1.5, 1, 2, 1) for dx in (-2, -.5, 1)]  # dedos marcados
        else:
            cabeza += [caja(-2, -9, 0, 1, 3, 1), caja(1, -8, -1, 1, 2, 1), caja(-.5, -10, -.5, 1, 4, 1),
                       caja(-.5, -12, -1.5, 1, 2, 3, "hoja")]
            brazo += [caja(-2.5, -2, -2, 4, 3, 4), caja(-1, 10, -1, 1, 2, 1)]
    else:
        cadera, sep = 2, 8
        muslo = [caja(-4, -1, -4.5, 8, 12, 9)]
        espinilla = [caja(-3.5, 0, -4, 7, 9, 8), caja(-5, 8, -7, 10, 3, 12)]
        torso = [caja(-8, -4, -5.5, 16, 5, 11), caja(-14, -18, -8, 28, 14, 16), caja(-7, -18, -9, 14, 14, 1, "placa")]
        cuello = (0, -18, -2)
        cabeza = [caja(-5, -8, -6, 10, 9, 10, "cara")]
        hombro, x_hombro = -15, 17
        brazo = [caja(-6, -4, -5.5, 10, 9, 11), caja(-4.5, 5, -4, 7, 7, 8), caja(-5.5, 11, -5, 9, 6, 10)]
        if tipo == "steinriese":
            cabeza += [caja(-6, -1, -7, 12, 4, 6), caja(-5.5, -7, -7, 11, 2, 2)]  # mandibula y ceno
            brazo += [caja(-5, -8, -3, 6, 4, 7)]
            torso += [caja(-12, -20, 1, 7, 4, 7), caja(5, -19, 2, 5, 3, 5)]
        else:
            cabeza += [caja(-4, -11, -2, 2, 4, 2), caja(2, -10, -1, 2, 3, 2), caja(-6, -14, -4, 6, 3, 6, "hoja"),
                       caja(1, -12, -2, 4, 3, 4, "hoja")]
            brazo += [caja(-4, -8, -2, 2, 4, 2), caja(-6, -11, -4, 6, 4, 6, "hoja")]
            torso += [caja(-13, -21, 1, 8, 3, 7, "hoja"), caja(8, -20, -1, 5, 2, 5, "hoja")]
    p = [("torso", None, (0, cadera, 0), torso), ("cabeza", "torso", cuello, cabeza)]
    for lado, s, f in (("der", -1, lambda c: c), ("izq", 1, espejo)):
        p.append((f"brazo_{lado}", "torso", (s * x_hombro, hombro, 0), [f(c) for c in brazo]))
        p.append((f"pierna_{lado}", None, (s * sep, cadera, 0), [f(c) for c in muslo]))
        p.append((f"espinilla_{lado}", f"pierna_{lado}", (0, 11 if coloso else 8 - 1, 0), [f(c) for c in espinilla]))
    return p


def tam(c):
    """Ancho y alto del despliegue de una caja en la textura."""
    w, h, d = c[3], c[4], c[5]
    return 2 * (w + d), d + h


def empaquetar(cajas, lado):
    x = y = fila = 0
    sitios = {}
    for i, c in sorted(enumerate(cajas), key=lambda t: -tam(t[1])[1]):
        w, h = tam(c)
        if x + w > lado:
            x, y, fila = 0, y + fila, 0
        assert y + h <= lado, "no cabe la textura"
        sitios[i] = (x, y)
        x, fila = x + w, max(fila, h)
    return sitios


def caras(c, u, v):
    """(nombre, x, y, ancho, alto) de cada cara; 'frente' mira a -z."""
    w, h, d = c[3], c[4], c[5]
    return [("arriba", u + d, v, w, d), ("abajo", u + d + w, v, w, d), ("lado", u, v + d, d, h),
            ("frente", u + d, v + d, w, h), ("lado2", u + d + w, v + d, d, h), ("dorso", u + 2 * d + w, v + d, w, h)]


def camino(img, r, x0, y0, w, h, color, largo, vertical=True):
    """Trazo irregular de 1 px dentro de una cara: grietas y vetas."""
    x, y = r.randrange(w), r.randrange(h)
    for _ in range(largo):
        if 0 <= x < w and 0 <= y < h:
            img.putpixel((x0 + x, y0 + y), color)
        if vertical:
            y += 1
            x += r.choice((-1, 0, 0, 1))
        else:
            x += 1
            y += r.choice((-1, 0, 1))


def mancha(img, r, x0, y0, w, h, color, n):
    x, y = r.randrange(w), r.randrange(h)
    for _ in range(n):
        if 0 <= x < w and 0 <= y < h:
            img.putpixel((x0 + x, y0 + y), color)
        x += r.choice((-1, 0, 1))
        y += r.choice((-1, 0, 1))


def pintar(img, tipo, c, u, v, r):
    color, coloso = TIPOS[tipo]
    t = [x + (255,) for x in rampa(color, 7)]
    mat = c[6]
    if mat == "hoja":
        verde = "7FC8E8" if tipo == "silberling" else "5E9B3A"
        t = [x + (255,) for x in rampa(verde, 7)]
    for cara, x0, y0, w, h in caras(c, u, v):
        w, h = math.ceil(w), math.ceil(h)
        base = {"arriba": 4, "frente": 3, "lado": 2, "lado2": 2, "dorso": 2, "abajo": 1}[cara]
        # ruido en bloques de 2 px para que no parezca arena
        grano = {(i, j): r.choice((-1, 0, 0, 0, 1)) for i in range(w // 2 + 1) for j in range(h // 2 + 1)}
        veta = [r.choice((-1, 0, 0, 1)) for _ in range(w)]
        for x in range(w):
            for y in range(h):
                k = base + grano[x // 2, y // 2]
                if tipo == "eichenriese" and mat != "hoja":
                    k = base + veta[x] + (-1 if r.random() < .12 else 0)
                if mat == "hoja":
                    k = base + r.choice((-2, -1, 0, 0, 1, 2))
                if w > 2 and h > 2:  # luz arriba a la izquierda y contorno oscuro
                    if y == h - 1 or x == w - 1:
                        k -= 2
                    elif y == 0 or x == 0:
                        k += 1
                img.putpixel((x0 + x, y0 + y), t[max(0, min(6, k))])
        if mat == "hoja" or w < 3 or h < 3:
            continue
        veces = max(1, w * h // (60 if coloso else 30))
        for _ in range(veces):
            if tipo == "lehmling":
                if r.random() < .6:
                    camino(img, r, x0, y0, w, h, t[0], r.randint(3, 6), r.random() < .6)
                else:  # huella de dedo: hoyuelo con borde claro
                    x, y = x0 + r.randrange(w - 1), y0 + r.randrange(h - 2)
                    for dx, dy, k in ((0, 0, 1), (0, 1, 1), (1, 0, 5), (1, 1, 5)):
                        img.putpixel((x + dx, y + dy), t[k])
            elif tipo == "silberling":
                camino(img, r, x0, y0, w, h, (120, 200, 255, 255), r.randint(5, 10))
                camino(img, r, x0, y0, w, h, (245, 250, 255, 255), r.randint(3, 6))
            elif tipo == "steinriese":
                if r.random() < .5:
                    camino(img, r, x0, y0, w, h, t[0], r.randint(4, 8), r.random() < .5)
                if r.random() < (.9 if cara in ("arriba", "dorso") else .45):
                    liquen = r.choice(("8FA84C", "A9B86A", "5F7F45", "C9C36B"))
                    mancha(img, r, x0, y0, w, h, rgb(liquen) + (255,), r.randint(8, 22))
            else:
                camino(img, r, x0, y0, w, h, t[0], r.randint(5, 14))
                if r.random() < .25:  # brote
                    x, y = x0 + r.randrange(w - 2), y0 + r.randrange(h - 2)
                    for dx, dy, col in ((0, 0, "B7E36B"), (2, 0, "8CC94A"), (1, 1, "5E9B3A"), (1, 2, "3F6B28")):
                        img.putpixel((x + dx, y + dy), rgb(col) + (255,))
    if mat == "placa":  # placa lisa y oscura donde va el sello
        _, x0, y0, w, h = caras(c, u, v)[3]
        for x in range(w):
            for y in range(h):
                borde = x in (0, w - 1) or y in (0, h - 1)
                img.putpixel((x0 + x, y0 + y), t[4 if borde and (y == 0 or x == 0) else 0 if borde else 1])
        for i in range(3):  # los nueve puntos de la rejilla, apenas marcados
            for j in range(3):
                img.putpixel((x0 + punto(i, w), y0 + punto(j, h)), t[2])
    if mat == "cara":
        _, x0, y0, w, h = caras(c, u, v)[3]
        for x, y in ojos(coloso):
            img.putpixel((x0 + x, y0 + y), t[0])


def punto(i, w):
    margen = 1 if w < 10 else 2
    return round(margen + i * (w - 1 - 2 * margen) / 2)


def ojos(coloso):
    return [(2, 3), (3, 3), (6, 3), (7, 3)] if coloso else [(1, 3), (4, 3)]


def brillo(lado, placa, cara, coloso, siegel):
    """Textura emisiva en blanco (el color del elemento se pone al dibujar): ojos y trazo."""
    img = Image.new("RGBA", (lado, lado))
    for x, y in ojos(coloso):
        img.putpixel((cara[0] + x, cara[1] + y), (255, 255, 255, 255))
    x0, y0, w, h = placa
    pts = [(punto(n % 3, w), punto(n // 3, h)) for n in TRAZOS[siegel]]
    for (ax, ay), (bx, by) in zip(pts, pts[1:]):
        n = max(abs(bx - ax), abs(by - ay)) or 1
        for i in range(n + 1):
            x, y = round(ax + (bx - ax) * i / n), round(ay + (by - ay) * i / n)
            img.putpixel((x0 + x, y0 + y), (255, 255, 255, 255))
    return img


def num(x):
    return f"{x:g}F"


def modelo_java(todos):
    s = ["package silbertinte.golem;", "",
         "import net.minecraft.client.model.geom.PartPose;",
         "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
         "import net.minecraft.client.model.geom.builders.LayerDefinition;",
         "import net.minecraft.client.model.geom.builders.MeshDefinition;",
         "import net.minecraft.client.model.geom.builders.PartDefinition;", "",
         "// gENERADO por herramientas/golem.py: no editar a mano",
         "final class GolemModelle {",
         "    static LayerDefinition crear(Tipo t) {",
         "        return switch (t) {"]
    s += [f"            case {n.upper()} -> {n}();" for n in todos]
    s += ["        };", "    }"]
    for nombre, (partes, sitios, lado) in todos.items():
        s += ["", f"    private static LayerDefinition {nombre}() {{", "        MeshDefinition malla = new MeshDefinition();",
              "        PartDefinition raiz = malla.getRoot();"]
        i = 0
        for parte, padre, pivote, cajas in partes:
            s.append(f"        PartDefinition {parte} = {padre or 'raiz'}.addOrReplaceChild(\"{parte}\", CubeListBuilder.create()")
            for c in cajas:
                u, v = sitios[i]
                i += 1
                s.append(f"            .texOffs({u}, {v}).addBox({', '.join(num(a) for a in c[:6])})")
            s.append(f"            , PartPose.offset({', '.join(num(a) for a in pivote)}));")
        s += [f"        return LayerDefinition.create(malla, {lado}, {lado});", "    }"]
    s.append("}")
    (RAIZ / "src/main/java/silbertinte/golem/GolemModelle.java").write_text("\n".join(s) + "\n", encoding="utf-8", newline="\n")


todos = {}
for tipo, (color, coloso) in TIPOS.items():
    partes = piezas(tipo)
    cajas = [c for p in partes for c in p[3]]
    lado = 256 if coloso else 64
    # El despliegue usa medidas enteras: Minecraft mide las UV con el tamano real de cada caja.
    assert all(float(v).is_integer() for c in cajas for v in c[3:6])
    sitios = empaquetar(cajas, lado)
    img = Image.new("RGBA", (lado, lado))
    r = random.Random(tipo)
    for i, c in enumerate(cajas):
        pintar(img, tipo, c, *sitios[i], r)
    textura(f"entity/golem/{tipo}", img)
    placa = next(caras(c, *sitios[i])[3][1:] for i, c in enumerate(cajas) if c[6] == "placa")
    cara = next(caras(c, *sitios[i])[3][1:] for i, c in enumerate(cajas) if c[6] == "cara")
    for s in GOLEM:
        textura(f"entity/golem/{tipo}_{s}", brillo(lado, placa, cara, coloso, s))
    todos[tipo] = (partes, sitios, lado)
modelo_java(todos)

# ---------- objetos: figurilla de cada golem ----------
ICONOS = {
    False: ["................", "......oooo......", ".....oCBBBo.....", ".....oBeBeo.....", ".....oBBBDo.....",
            "....ooooooooo...", "...oCoCBBBDoBo..", "...oBoBsBsDoBo..", "...oBoBBsBDoBo..", "...oDoBBBDDoDo..",
            "....o.oBBDo.o...", "......oBoBo.....", "......oBoBo.....", "......oBoDo.....", ".....oCBoBDo....", ".....oooooooo..."],
    True: ["......oooo......", ".....oCBBBo.....", ".ooooooeBeooooo.", "oCCBooooooooBBDo", "oCBBBoCBBBDoBBDo", "oBBBDoBsBsDoBBDo",
           "oBBDooBBsBDooBDo", "oCBDooBsBsDooBDo", "oBBBDoBBBBDoBBDo", ".oooooooooooooo.", "....oCBo.oBBo...", "....oBBo.oBDo...",
           "....oBDo.oBDo...", "....oBDo.oBDo...", "...oCBBDoCBBDo..", "...ooooooooooo.."]}
for tipo, (color, coloso) in TIPOS.items():
    t = rampa(color)
    img = dibujo(ICONOS[coloso], {"o": t[0], "D": t[1], "B": t[2], "C": t[3], "e": (110, 235, 255), "s": t[4]})
    r = random.Random("icono" + tipo)
    detalle = {"lehmling": t[1], "silberling": (120, 200, 255), "steinriese": rgb("8FA84C"), "eichenriese": rgb("7CBF45")}[tipo]
    for _ in range(7):
        x, y = r.randrange(16), r.randrange(16)
        if img.getpixel((x, y))[:3] in (t[2], t[3]):
            img.putpixel((x, y), detalle + (255,))
    textura(f"item/golem_{tipo}", img)
    modelo_objeto(f"golem_{tipo}")

# ---------- recetas y botin ----------


def receta(tipo, patron, clave):
    escribir(f"data/{ID}/recipe/golem_{tipo}.json", {"type": "minecraft:crafting_shaped", "category": "misc",
             "pattern": patron, "key": clave, "result": {"id": f"{ID}:golem_{tipo}"}})


receta("lehmling", [" A ", "CAC", "C C"], {"A": "minecraft:clay", "C": "minecraft:clay_ball"})
receta("silberling", [" M ", "SMS", "S S"], {"M": f"#{ID}:golem_silberholz", "S": "minecraft:stick"})
receta("steinriese", ["SPS", "SIS", "S S"], {"S": "minecraft:stone", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
receta("eichenriese", ["LPL", "LIL", "L L"], {"L": "minecraft:oak_log", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
for tipo in TIPOS:
    escribir(f"data/{ID}/loot_table/entities/{tipo}.json", {"type": "minecraft:entity", "pools": [{"rolls": 1, "entries": [
        {"type": "minecraft:item", "name": f"{ID}:golem_{tipo}"}]}]})

NOMBRES = {"lehmling": "Lehmling", "silberling": "Silberling", "steinriese": "Steinriese", "eichenriese": "Eichenriese"}
es, en = {}, {}
for tipo, n in NOMBRES.items():
    for d in (es, en):
        d[f"entity.{ID}.{tipo}"] = n
        d[f"item.{ID}.golem_{tipo}"] = n
es[f"{ID}.golem.ajeno"] = "Este gólem obedece a otra persona."
en[f"{ID}.golem.ajeno"] = "This golem answers to someone else."
fragmento("golem", es, en, {f"{ID}:item/golem_silberholz": [{"id": f"{ID}:silberbretter", "required": False}]})

# ---------- estructura de pruebas: llano de 24x24 con 4 capas de piedra (aisla el radio de 16 entre pruebas) ----------
import gzip, struct


def nbt(v):
    """(tipo, bytes) de un valor NBT."""
    if isinstance(v, int):
        return 3, struct.pack(">i", v)
    if isinstance(v, str):
        return 8, struct.pack(">H", len(v)) + v.encode()
    if isinstance(v, list):
        items = [nbt(x) for x in v]
        return 9, bytes([items[0][0] if items else 0]) + struct.pack(">i", len(items)) + b"".join(b for _, b in items)
    out = b""
    for k, x in v.items():
        t, b = nbt(x)
        out += bytes([t]) + nbt(k)[1] + b
    return 10, out + b"\0"


llano = RES / f"data/{ID}/structure/golem_llano.nbt"
llano.parent.mkdir(parents=True, exist_ok=True)
llano.write_bytes(gzip.compress(b"\x0a\0\0" + nbt({
    "DataVersion": 5023, "size": [24, 9, 24], "entities": [], "palette": [{"id": "minecraft:stone"}],
    "blocks": [{"pos": [x, y, z], "state": 0} for x in range(24) for y in range(4) for z in range(24)]})[1], mtime=0))
