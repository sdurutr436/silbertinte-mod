"""Recursos del modulo struktur: texturas, modelos de 3x3x3, estados, receta, botin, textos y vistas previas."""
import math, random
from PIL import Image, ImageDraw
from base import *

T = 64  # texturas de 64x64 = 1 pixel por unidad de modelo en todas las caras


# ---------------------------------------------------------------- texturas
def placas(tonos, w, h, semilla, desfase=True, junta=0):
    """Piezas de w x h con bisel: luz arriba a la izquierda, junta oscura y algo de grano."""
    r = random.Random(semilla)
    img = Image.new("RGBA", (T, T))
    base = {}
    for y in range(T):
        fila = y // h
        for x in range(T):
            xx = (x + (w // 2 if desfase and fila % 2 else 0)) % T
            u, v = xx % w, y % h
            b = base.setdefault((fila, xx // w), r.choice((2, 2, 2, 1, 3)))
            n = b
            if u == w - 1 or v == h - 1: n = junta
            elif u == 0 or v == 0: n = min(b + 1, 4)
            elif u == w - 2 or v == h - 2: n = max(b - 1, 1)
            elif r.random() < .09: n = max(1, min(4, b + r.choice((-1, 1))))
            img.putpixel((x, y), tonos[n] + (255,))
    return img


def cobre():
    img = placas(rampa("C9714F"), 16, 16, 1, desfase=False)
    t = rampa("C9714F"); d = ImageDraw.Draw(img); r = random.Random(2)
    for y in range(0, T, 16):
        for x in range(0, T, 16):
            for dx, dy in ((2, 2), (11, 2), (2, 11), (11, 11)):
                d.point((x + dx, y + dy), t[4] + (255,)); d.point((x + dx + 1, y + dy + 1), t[0] + (255,))
    for _ in range(90):  # cardenillo
        x, y = r.randrange(T), r.randrange(T)
        d.point((x, y), rampa("5FB59A")[r.choice((2, 3))] + (255,))
    return img


def vidrio(alfa=80, tono="9FC8F0"):
    t = rampa(tono); r = random.Random(3)
    img = Image.new("RGBA", (T, T), t[3] + (alfa,))
    d = ImageDraw.Draw(img)
    for x0, y0, l in ((5, 4, 12), (9, 4, 5), (38, 22, 15), (43, 22, 6), (18, 44, 10), (52, 52, 7)):
        d.line((x0, y0 + l, x0 + l, y0), fill=(255, 255, 255, 190))
    for i in range(0, T, 32):
        d.line((0, i, T, i), fill=t[4] + (150,)); d.line((i, 0, i, T), fill=t[4] + (150,))
        d.line((0, i + 31, T, i + 31), fill=t[1] + (160,)); d.line((i + 31, 0, i + 31, T), fill=t[1] + (160,))
    for _ in range(40): d.point((r.randrange(T), r.randrange(T)), (255, 255, 255, 150))
    return img


def ondas(colores, semilla, k=(2, 3)):
    t = colores; r = random.Random(semilla)
    img = Image.new("RGBA", (T, T))
    for y in range(T):
        for x in range(T):
            a = x * math.tau / T; b = y * math.tau / T
            v = math.sin(k[0] * a + 1.7 * math.sin(k[1] * b)) + math.sin(k[1] * b + math.cos(a * 2))
            n = 0 if v < -1.2 else 1 if v < -.4 else 2 if v < .6 else 3 if v < 1.35 else 4
            img.putpixel((x, y), t[n] + (255,))
    for _ in range(28):
        x, y = r.randrange(1, T - 1), r.randrange(1, T - 1)
        img.putpixel((x, y), (255, 255, 255, 255)); img.putpixel((x + 1, y), t[4] + (255,))
    return img


def brasas():
    r = random.Random(5)
    carbon = rampa("3A1F24"); fuego = [(150, 30, 20), (222, 70, 22), (255, 130, 30), (255, 190, 60), (255, 240, 160)]
    puntos = [(r.randrange(T), r.randrange(T), r.choice(range(5))) for _ in range(75)]
    img = Image.new("RGBA", (T, T))
    for y in range(T):
        for x in range(T):
            ds = sorted((math.hypot(min(abs(x - px), T - abs(x - px)), min(abs(y - py), T - abs(y - py))), c) for px, py, c in puntos)
            grieta = ds[1][0] - ds[0][0]
            if grieta < 1.1: col = fuego[3]
            elif grieta < 2.2: col = fuego[2]
            else: col = fuego[0] if ds[0][1] == 0 else fuego[1] if ds[0][1] == 1 and ds[0][0] < 3 else carbon[min(4, 1 + ds[0][1] % 3)]
            img.putpixel((x, y), col + (255,))
    for _ in range(30): img.putpixel((r.randrange(T), r.randrange(T)), fuego[4] + (255,))
    return img


def runas():
    """Disco de piedra con un anillo y trazos propios (no son letras de ningun alfabeto)."""
    img = placas(rampa("6E6A86"), 32, 32, 9, desfase=False, junta=1)
    d = ImageDraw.Draw(img); oscuro = (40, 32, 70, 255); luz = (190, 170, 255, 255)
    for dd, c in ((1, oscuro), (0, luz)):
        d.ellipse((5 + dd, 5 + dd, 58 + dd, 58 + dd), outline=c)
        d.ellipse((17 + dd, 17 + dd, 46 + dd, 46 + dd), outline=c)
        for i in range(8):
            a = i * math.tau / 8
            cx, cy = 31.5 + 20.5 * math.cos(a) + dd, 31.5 + 20.5 * math.sin(a) + dd
            if i % 2: d.line((cx - 3, cy + 2, cx, cy - 3, cx + 3, cy + 2), fill=c)
            else: d.line((cx - 2, cy - 2, cx + 2, cy + 2), fill=c); d.line((cx - 3, cy + 1, cx - 1, cy + 3), fill=c)
        d.line((31 + dd, 22 + dd, 39 + dd, 36 + dd, 24 + dd, 36 + dd, 31 + dd, 22 + dd), fill=c)
    return img


def cristal():
    t = rampa("9D7BFF")
    img = Image.new("RGBA", (T, T))
    for y in range(T):
        for x in range(T):
            u, v = x % 8, y % 16
            n = 3 if u + v // 4 < 4 else 2 if u < 6 else 1
            if u == 0: n = 4
            if u == 7: n = 0 if v % 5 else 1
            if (x * 7 + y * 3) % 41 == 0: n = 4
            img.putpixel((x, y), t[n] + (255,))
    return img


TEXTURAS = {
    "cobre": cobre(), "matraz_vidrio": vidrio(), "matraz_borde": vidrio(200, "7FA8E8"), "matraz_liquido": ondas([(96, 124, 170), (130, 165, 205), (170, 200, 230), (205, 226, 245), (240, 248, 255)], 4),
    "ladrillo_oscuro": placas(rampa("4A4455"), 16, 8, 6), "hierro_negro": placas(rampa("34303F"), 32, 8, 7, junta=1),
    "brasas": brasas(), "piedra_anillo": placas(rampa("8A8798"), 16, 10, 8), "runas": runas(), "cristal": cristal(),
    "corcho": placas(rampa("A87B4F"), 4, 16, 11),
}


# ---------------------------------------------------------------- modelos
CARAS = ("north", "south", "west", "east", "up", "down")


def uv(cara, x0, y0, z0, x1, y1, z1):
    """UV segun la posicion, para que las texturas casen entre piezas sin estirarse."""
    u0, u1, v0, v1 = {"north": (32 - x1, 32 - x0, 32 - y1, 32 - y0), "south": (x0 + 16, x1 + 16, 32 - y1, 32 - y0),
                      "west": (z0 + 16, z1 + 16, 32 - y1, 32 - y0), "east": (32 - z1, 32 - z0, 32 - y1, 32 - y0),
                      "up": (x0 + 16, x1 + 16, z0 + 16, z1 + 16), "down": (x0 + 16, x1 + 16, 32 - z1, 32 - z0)}[cara]
    return [u0 / 4, v0 / 4, u1 / 4, v1 / 4]


def caja(x0, y0, z0, x1, y1, z1, tex, luz=0, giro=None, caras=CARAS, entera=False):
    """giro: (eje, angulo) alrededor del centro de la caja."""
    assert all(-16 <= v <= 32 for v in (x0, y0, z0, x1, y1, z1)) and x0 <= x1 and y0 <= y1 and z0 <= z1, (x0, y0, z0, x1, y1, z1)
    e = {"from": [x0, y0, z0], "to": [x1, y1, z1],
         "faces": {c: {"uv": [0, 0, 16, 16] if entera else uv(c, x0, y0, z0, x1, y1, z1), "texture": "#" + tex} for c in caras}}
    if luz: e["light_emission"] = luz
    if giro: e["rotation"] = {"origin": [(x0 + x1) / 2, (y0 + y1) / 2, (z0 + z1) / 2], "axis": giro[0], "angle": giro[1]}
    return e


def octogono(y0, y1, ancho, corte, tex, c=8):
    """Planta redondeada: dos cajas cruzadas."""
    a, b = ancho / 2, ancho / 2 - corte
    return [caja(c - a, y0, c - b, c + a, y1, c + b, tex), caja(c - b, y0, c - a, c + b, y1, c + a, tex)]


def media_luna():
    """Matraz en media luna: rejilla de celdas de 3 (circulo grande menos circulo corrido) unida en cajas."""
    P = 3
    dentro = {}
    for i in range(-5, 10):
        for j in range(-4, 10):
            x, y = i * P + P / 2, j * P + P / 2
            if math.hypot(x - 8, y - 8) <= 18.5 and math.hypot(x - 17, y - 15) > 14.5:
                dentro[i, j] = None
    for i, j in dentro:  # el borde es mas fino que el interior: perfil redondeado
        borde = any((i + a, j + b) not in dentro for a, b in ((1, 0), (-1, 0), (0, 1), (0, -1)))
        dentro[i, j] = (2, 14) if borde else (-2, 18)

    def rectangulos(celdas):
        filas = []
        for j in sorted({j for _, j in celdas}):
            for i in sorted(i for i, jj in celdas if jj == j):
                z = celdas[i, j]
                if filas and filas[-1][1] == j and filas[-1][2] == i and filas[-1][4] == z: filas[-1][2] = i + 1
                else: filas.append([i, j, i + 1, j + 1, z])
        unidos = []
        for f in filas:
            for u in unidos:
                if (u[0], u[2], u[4]) == (f[0], f[2], f[4]) and u[3] == f[1]: u[3] = f[3]; break
            else: unidos.append(f)
        return unidos

    piezas = []
    vecinos = {"west": (-1, 0), "east": (1, 0), "down": (0, -1), "up": (0, 1)}
    for i0, j0, i1, j1, (z0, z1) in rectangulos(dentro):
        def tapada(cara):
            a, b = vecinos[cara]
            borde = [(i0 - 1 if a < 0 else i1, j) for j in range(j0, j1)] if a else [(i, j0 - 1 if b < 0 else j1) for i in range(i0, i1)]
            return all(c in dentro and dentro[c][0] <= z0 and dentro[c][1] >= z1 for c in borde)
        caras = ["north", "south"] + [c for c in vecinos if not tapada(c)]
        piezas.append(caja(i0 * P, j0 * P, z0, i1 * P, j1 * P, z1, "borde" if z0 == 2 else "vidrio", caras=caras))
    liquido = {c: (0, 16) for c, z in dentro.items() if z == (-2, 18) and c[1] * P < 7}
    for i0, j0, i1, j1, (z0, z1) in rectangulos(liquido):
        piezas.append(caja(i0 * P, j0 * P, z0, i1 * P, j1 * P, z1, "liquido", luz=9))
    return piezas, dentro


def mondkolben():
    e = []
    for x in (-13, 23):  # patas de cobre con junta de vidrio y pie
        for z in (-11, 21):
            e += [caja(x, -14, z, x + 6, -10, z + 6, "cobre"), caja(x - 1, -16, z - 1, x + 7, -14, z + 7, "cobre"),
                  caja(x + 1, -10, z + 1, x + 5, -8, z + 5, "vidrio")]
    e += [caja(-14, -8, -10, 30, -6, -6, "cobre"), caja(-14, -8, 22, 30, -6, 26, "cobre"),
          caja(-12, -8, -6, -8, -6, 22, "cobre"), caja(24, -8, -6, 28, -6, 22, "cobre")]
    e += [caja(0, -16, 0, 16, -13, 16, "cobre"), caja(2, -13, 2, 14, -11.5, 14, "brasas", luz=15),
          caja(5, -11.5, 5, 11, -10, 11, "cobre")]  # calor propio
    # cuatro tomas a ras del borde: siguen el tubo de rohre.py (centro del bloque de abajo) y son las de TeilBlock.conecta
    e += [caja(-16, -10.2, 5.8, 32, -5.8, 10.2, "cobre"), caja(5.9, -10.1, -16, 10.1, -5.9, 32, "cobre")]
    e += [caja(x, -11, 5, x + 2, -5, 11, "cobre") for x in (-16, 30)] + [caja(5, -11, z, 11, -5, z + 2, "cobre") for z in (-16, 30)]
    luna, celdas = media_luna()
    e += luna
    # cuello sobre el cuerno de arriba
    arriba = max(j for _, j in celdas); xs = [i for i, j in celdas if j == arriba]
    cx = (min(xs) + max(xs) + 1) * 1.5; y = (arriba + 1) * 3
    e += [caja(cx - 3.5, y - 1, 4, cx + 3.5, y + 1, 12, "cobre"), caja(cx - 2, y + 1, 6, cx + 2, y + 2.5, 10, "vidrio"),
          caja(cx - 3, y + 2.5, 5, cx + 3, y + 3.5, 11, "cobre"), caja(cx - 1.5, y + 3.5, 6.5, cx + 1.5, y + 5, 9.5, "corcho")]
    # cano de cobre en el otro cuerno, con su gota
    punta = max(i for i, _ in celdas); ys = [j for i, j in celdas if i == punta]; x = (punta + 1) * 3; y = (max(ys) + 1) * 3
    e += [caja(x - 2, y - 2, 6, x + 3, y + 1, 10, "cobre"), caja(x + 1, y - 6, 6.5, x + 3.5, y - 2, 9.5, "cobre"),
          caja(x + 1.25, y - 9.5, 7, x + 3.25, y - 8, 9, "liquido", luz=12)]
    return e


def glutschlund():
    e = []
    for x in (-13, 21):
        for z in (-12, 20):
            e.append(caja(x, -16, z, x + 8, -12, z + 8, "hierro"))
    e += octogono(-12, -9, 42, 7, "hierro")
    e += octogono(-9, -3, 42, 7, "ladrillo")
    e += octogono(-3, 9, 46, 8, "ladrillo")
    e += octogono(9, 14, 40, 7, "ladrillo")
    e += octogono(14, 18, 32, 6, "ladrillo")
    e += octogono(9, 11.5, 43, 8, "hierro")
    # brocal de arriba, abierto, con brasas dentro
    e += [caja(-2, 18, -2, 18, 23, 1, "hierro"), caja(-2, 18, 15, 18, 23, 18, "hierro"), caja(-2, 18, 1, 1, 23, 15, "hierro"),
          caja(15, 18, 1, 18, 23, 15, "hierro"), caja(1, 18, 1, 15, 18.5, 15, "brasas", luz=15)]
    # boca de brasas al frente (norte)
    e += [caja(0, -7, -15.6, 16, 5, -15.1, "brasas", luz=15, entera=True, caras=("north",)),
          caja(-4, -9, -16, 0, 5, -14, "hierro"), caja(16, -9, -16, 20, 5, -14, "hierro"),
          caja(-2, 5, -16, 18, 8, -14, "hierro"), caja(3, 8, -16, 13, 11.5, -15, "cobre"),
          caja(0, -9, -16, 16, -7, -14, "hierro")]
    for x in (2, 7, 12):
        e.append(caja(x, 2, -15.9, x + 2, 5, -15.4, "hierro"))
    for x in (4.5, 9.5):
        e.append(caja(x, -7, -15.9, x + 2, -4.5, -15.4, "hierro"))
    # chimenea torcida, atras a un lado
    e += [caja(16, 13, 18, 27, 19, 29, "ladrillo"), caja(17.5, 18, 19.5, 26.5, 24, 28.5, "ladrillo", giro=("z", -22.5)),
          caja(19.5, 22.5, 20, 27.5, 27, 28, "ladrillo", giro=("y", 22.5)), caja(18.5, 26, 20.5, 25.5, 30, 27.5, "ladrillo", giro=("z", 22.5)),
          caja(16, 29, 18.5, 26, 32, 28.5, "hierro", giro=("z", 22.5))]
    return e


def klangkreis():
    """El centro es la capa media: el suelo de la estructura esta en y=-16."""
    e = []
    # anillo bajo de piedra: cuatro tramos rectos y cuatro en diagonal
    for x0, z0, x1, z1 in ((-2, -14, 18, -6), (-2, 22, 18, 30), (-14, -2, -6, 18), (22, -2, 30, 18)):
        e.append(caja(x0, -16, z0, x1, -10, z1, "piedra"))
    for cx in (-4, 20):
        for cz in (-4, 20):
            e.append(caja(cx - 9, -16, cz - 4, cx + 9, -10.5, cz + 4, "piedra", giro=("y", 45 if (cx < 8) == (cz < 8) else -45)))
    e += [caja(-6, -16, -6, 22, -14.5, 22, "piedra"), caja(-4, -14.5, -4, 20, -14, 20, "runas", entera=True, caras=("up",), luz=6)]
    # estrado central
    e += octogono(-14, -7, 20, 4, "piedra") + octogono(-7, 0, 15, 3, "piedra")
    e += [caja(2, 0, 2, 14, 3, 14, "piedra"), caja(3, 3, 3, 13, 6, 13, "piedra"),
          caja(4, 6, 4, 12, 6.2, 12, "runas", entera=True, caras=("up",), luz=10)]
    # pilares con cristales flotando encima
    for x in (-8, 24):
        for z in (-8, 24):
            e += [caja(x - 6, -16, z - 6, x + 6, -12, z + 6, "piedra"), caja(x - 3.5, -12, z - 3.5, x + 3.5, 5, z + 3.5, "piedra"),
                  caja(x - 5, 5, z - 5, x + 5, 9, z + 5, "piedra"), caja(x - 4, -5, z - 4, x + 4, -3, z + 4, "cobre"),
                  caja(x - 2.5, 14, z - 2.5, x + 2.5, 24, z + 2.5, "cristal", luz=13, giro=("y", 45)),
                  caja(x - 1.5, 24, z - 1.5, x + 1.5, 28, z + 1.5, "cristal", luz=13, giro=("y", 45))]
    for x, z in ((8, -10), (8, 26), (-10, 8), (26, 8)):  # esquirlas en los puntos medios
        e.append(caja(x - 1.5, 8, z - 1.5, x + 1.5, 13, z + 1.5, "cristal", luz=12, giro=("y", 45)))
    return e


def leitkristall():
    return [caja(4, 0, 4, 12, 2, 12, "cobre"), caja(6, 2, 6, 10, 5, 10, "cobre"), caja(4.5, 5, 4.5, 11.5, 6, 11.5, "cobre"),
            caja(5.5, 8, 5.5, 10.5, 13, 10.5, "cristal", luz=12, giro=("y", 45)), caja(6.5, 13, 6.5, 9.5, 15, 9.5, "cristal", luz=12, giro=("y", 45)),
            caja(6.5, 6.5, 6.5, 9.5, 8, 9.5, "cristal", luz=12, giro=("y", 45))]


ALIAS = {"vidrio": "matraz_vidrio", "borde": "matraz_borde", "liquido": "matraz_liquido", "ladrillo": "ladrillo_oscuro", "hierro": "hierro_negro", "piedra": "piedra_anillo"}


def modelo(nombre, elementos, particula):
    usadas = sorted({f["texture"][1:] for e in elementos for f in e["faces"].values()})
    tex = {k: f"{ID}:block/{ALIAS.get(k, k)}" for k in usadas}
    tex["particle"] = f"{ID}:block/{particula}"
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"ambientocclusion": False, "textures": tex, "elements": elementos})


# ---------------------------------------------------------------- vista previa isometrica
def previa(nombre, elementos, escala=8, giro=35, alto=30):
    yaw, inc = math.radians(giro), math.radians(alto)

    def girar(p, centro, eje, ang):
        a, b = {"x": (1, 2), "y": (2, 0), "z": (0, 1)}[eje]
        q = list(p); u, v = p[a] - centro[a], p[b] - centro[b]; c, s = math.cos(ang), math.sin(ang)
        q[a], q[b] = centro[a] + u * c - v * s, centro[b] + u * s + v * c
        return q

    def ver(p):  # camara al norte, algo al este y por encima
        x, y, z = -(p[0] - 8), p[1] - 8, p[2] - 8
        x, z = x * math.cos(yaw) - z * math.sin(yaw), x * math.sin(yaw) + z * math.cos(yaw)
        return x, y * math.cos(inc) + z * math.sin(inc), z * math.cos(inc) - y * math.sin(inc)

    trozos = []
    for e in elementos:
        f, t = e["from"], e["to"]
        for cara, datos in e["faces"].items():
            eje, lado = {"west": (0, 0), "east": (0, 1), "down": (1, 0), "up": (1, 1), "north": (2, 0), "south": (2, 1)}[cara]
            # ejes de la cara en el sentido de u y v
            a, sa, b, sb = {"north": (0, -1, 1, -1), "south": (0, 1, 1, -1), "west": (2, 1, 1, -1), "east": (2, -1, 1, -1),
                            "up": (0, 1, 2, 1), "down": (0, 1, 2, -1)}[cara]
            def punto(s, r):
                p = [0, 0, 0]; p[eje] = t[eje] if lado else f[eje]
                p[a] = f[a] + (t[a] - f[a]) * (s if sa > 0 else 1 - s)
                p[b] = f[b] + (t[b] - f[b]) * (r if sb > 0 else 1 - r)
                if "rotation" in e:
                    g = e["rotation"]; p = girar(p, g["origin"], g["axis"], math.radians(g["angle"]))
                return ver(p)
            o = punto(0, 0); n = ver([0, 0, 0]); nn = [0, 0, 0]; nn[eje] = 1 if lado else -1
            if "rotation" in e: nn = girar(nn, [0, 0, 0], e["rotation"]["axis"], math.radians(e["rotation"]["angle"]))
            prof = ver(nn)[2] - n[2]
            if prof >= -1e-6: continue
            img = TEXTURAS[ALIAS.get(datos["texture"][1:], datos["texture"][1:])]
            u0, v0, u1, v1 = [c * img.width / 16 for c in datos["uv"]]
            na = max(1, math.ceil((t[a] - f[a]) / 1.5)); nb = max(1, math.ceil((t[b] - f[b]) / 1.5))
            sombra = 1 if e.get("light_emission") else {"up": 1.0, "north": .85, "south": .85, "west": .65, "east": .65, "down": .5}[cara]
            for i in range(na):
                for j in range(nb):
                    q = [punto(i / na, j / nb), punto((i + 1) / na, j / nb), punto((i + 1) / na, (j + 1) / nb), punto(i / na, (j + 1) / nb)]
                    px = img.getpixel((int(u0 + (u1 - u0) * (i + .5) / na) % img.width, int(v0 + (v1 - v0) * (j + .5) / nb) % img.height))
                    col = tuple(int(c * sombra) for c in px[:3]) + (px[3],)
                    trozos.append((sum(p[2] for p in q) / 4, [(p[0], p[1]) for p in q], col))
    w = h = 80 * escala
    lienzo = Image.new("RGBA", (w, h), (30, 34, 46, 255))
    for _, q, col in sorted(trozos, key=lambda x: -x[0]):
        pts = [(w / 2 + x * escala, h / 2 - y * escala) for x, y in q]
        xs = [p[0] for p in pts]; ys = [p[1] for p in pts]
        x0, y0 = int(min(xs)), int(min(ys))
        parche = Image.new("RGBA", (int(max(xs)) - x0 + 2, int(max(ys)) - y0 + 2))
        ImageDraw.Draw(parche).polygon([(x - x0, y - y0) for x, y in pts], fill=col)
        lienzo.alpha_composite(parche, (max(0, x0), max(0, y0)))
    carpeta = RAIZ / "herramientas/previas"; carpeta.mkdir(exist_ok=True)
    lienzo.save(carpeta / f"{nombre}.png")


# ---------------------------------------------------------------- todo
for n, img in TEXTURAS.items():
    textura(f"block/{n}", img)

for nombre, piezas, particula in (("mondkolben", mondkolben(), "cobre"), ("glutschlund", glutschlund(), "ladrillo_oscuro"),
                                  ("klangkreis", klangkreis(), "piedra_anillo")):
    assert 25 <= len(piezas) <= 60, (nombre, len(piezas))
    modelo(nombre, piezas, particula)
    previa(nombre, piezas)
    if nombre == "mondkolben": previa(nombre + "_frente", piezas, giro=8, alto=12)
    print(nombre, len(piezas), "elementos")
    escribir(f"assets/{ID}/blockstates/{nombre}.json", {"variants": {
        f"facing={d}": dict({"model": f"{ID}:block/{nombre}"}, **({"y": y} if y else {})) for d, y in (("north", 0), ("east", 90), ("south", 180), ("west", 270))}})

lk = leitkristall()
modelo("leitkristall", lk, "cristal")
previa("leitkristall", lk)
escribir(f"assets/{ID}/blockstates/leitkristall.json", {"variants": {"": {"model": f"{ID}:block/leitkristall"}}})
objeto_de_bloque("leitkristall")
suelta_si_mismo("leitkristall")
escribir(f"assets/{ID}/blockstates/strukturteil.json", {"variants": {"": {"model": f"{ID}:block/strukturteil"}}})
escribir(f"assets/{ID}/models/block/strukturteil.json", {"textures": {"particle": f"{ID}:block/piedra_anillo"}})
escribir(f"data/{ID}/recipe/leitkristall.json", {"type": "minecraft:crafting_shaped", "category": "misc",
    "key": {"A": "minecraft:amethyst_shard", "V": "minecraft:glass", "C": "minecraft:copper_ingot"},
    "pattern": [" A ", " V ", "CCC"], "result": {"id": f"{ID}:leitkristall", "count": 2}})

TEXTOS = {
    "block.silbertinte.mondkolben": ("Mondkolben", "Mondkolben"),
    "block.silbertinte.glutschlund": ("Glutschlund", "Glutschlund"),
    "block.silbertinte.klangkreis": ("Klangkreis", "Klangkreis"),
    "block.silbertinte.strukturteil": ("Parte de estructura", "Structure part"),
    "block.silbertinte.leitkristall": ("Leitkristall", "Leitkristall"),
    "silbertinte.leitkristall.ayuda": ("Con la varita: clic en el origen y luego en el destino", "With the staff: click the source, then the target"),
    "silbertinte.leitkristall.origen": ("Origen elegido. Toca ahora el destino", "Source chosen. Now click the target"),
    "silbertinte.leitkristall.enlazado": ("Enlace creado", "Link created"),
    "silbertinte.leitkristall.borrado": ("Enlace borrado", "Link removed"),
    "silbertinte.leitkristall.imposible": ("No se puede enlazar: demasiado lejos o cerraría un bucle", "Cannot link: too far away or it would form a loop"),
    "silbertinte.struktur.sin_tinta": ("Necesitas un tintero con tinta de plata", "You need an inkwell with silver ink"),
    "silbertinte.struktur.incompleta": ("Al %s aún le falta algo", "The %s is still missing something"),
    "silbertinte.mondkolben.contiene": ("Esencias:", "Essences:"),
    "silbertinte.mondkolben.falta": ("No hay esencia suficiente", "Not enough essence"),
}
fragmento("struktur", {k: v[0] for k, v in TEXTOS.items()}, {k: v[1] for k, v in TEXTOS.items()}, {
    "silbertinte:block/kristalle": ["minecraft:amethyst_cluster"] + [{"id": f"{ID}:kristall_{e}", "required": False} for e in PRIMARIOS],
    "minecraft:block/mineable/pickaxe": [f"{ID}:leitkristall"],
})
