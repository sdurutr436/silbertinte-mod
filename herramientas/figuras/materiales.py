"""Como se pinta cada material: cada funcion da cuanto aclara u oscurece cada pixel."""
import numpy as np
from figuras import roca
from figuras.paleta import RAMPA_DE
from figuras.ruido import azar, ondas


class Cuadro:  # la cara que se esta pintando
    def __init__(self, c, f, P, n, ao, piel):
        self.c, self.f, self.P, self.n, self.ao = c, f, P, n, ao
        self.piel = piel  # rampa de cada pixel
        self.base = RAMPA_DE.get(c.mat, c.mat)
        self.x, self.y, self.z = P[..., 0], P[..., 1], P[..., 2]
        self.i, self.j = np.meshgrid(np.arange(f.w), np.arange(f.h))
        self.plana = f.nombre in ("arriba", "abajo")
        self.de_frente = abs(f.n[0]) < .5
        self.hueco = np.zeros(self.x.shape, bool)

    def liso(self, tono): return np.full(self.x.shape, tono)

    def borde(self):  # pixeles hasta el borde mas cercano
        return np.minimum(np.minimum(self.i, self.f.w - 1 - self.i), np.minimum(self.j, self.f.h - 1 - self.j))


def liso(q): return q.liso(0.)


def sellada(q):
    if q.f.nombre != "frente": return q.liso(.4)
    esquina = ((q.i == 0) | (q.i == q.f.w - 1)) & ((q.j == 0) | (q.j == q.f.h - 1))
    return np.where(esquina, 1.2, -2.6)


def hojon(q):
    c = q.c
    if q.f.nombre not in ("frente", "dorso"): return q.liso(-.3)
    u = abs(q.x - c.x - c.w / 2)
    nervio = (np.floor(q.x - c.x) == c.w // 2 if c.w < 9 else u < .9) & (c.w > 2)
    if c.mat in ("hojon", "hojon2"): q.piel[nervio] = "savia"
    return np.where(nervio, .2 if "hojon" in c.mat else 1.1, np.where((np.floor(q.y) + np.floor(u)) % 4 == 0, .75, .1) - (u > c.w / 2 - 1) * .7)


def barrena(q):
    if q.f.nombre in ("frente", "dorso"): return q.liso(-.4)
    s = np.floor((q.x - q.c.x if q.de_frente else q.y - q.c.y) + q.z * 1.5) % 5
    return np.where(s < 1, -1.7, np.where(s < 2, 1.3, .2))


def blindaje(q):
    c = q.c
    u, v = (q.x - c.x if q.de_frente else q.z - c.z), (q.z - c.z if q.plana else q.y - c.y)
    a, b = (c.w if q.de_frente else c.d), (c.d if q.plana else c.h)
    k = np.where(v < 1, .9, np.where(v > b - 1, -1.1, 0)) if b > 2 else .2
    remache = (np.minimum(u, a - u) < 2) & (np.minimum(u, a - u) > 1) & (np.minimum(v, b - v) < 2) & (np.minimum(v, b - v) > 1)
    return k + (remache & (min(a, b) > 5)) * 1.8


def cuarzo(q):
    a, ancho = (q.x - q.c.x, q.c.w) if q.de_frente else (q.z - q.c.z, q.c.d)
    borde = np.where(a < 1, 1.3, np.where(a > ancho - 1, -1.1, 0)) if ancho > 1 else .4
    return borde + ((np.floor(a) + np.floor(q.y)) % 7 == 0) * 1.2


def liana(q):
    s = (q.x + q.z + q.y * .55) % 3
    return np.where(s < 1, -.8, np.where(s < 2, .5, .05))


def capullo(q):
    s = np.floor((q.x if q.de_frente else q.z) - q.y * .35) % 5
    q.piel[(q.y > q.c.y + q.c.h - 2.5) & (s > 0)] = "savia"
    return np.where(s == 0, -1.6, np.where(s == 1, .8, .1))


def espora(q):
    a, b = np.floor((q.x if q.de_frente else q.z) + 20), np.floor((q.z if q.plana else q.y) + 20)
    punto = (a % 4 == 1) & ((b + 2 * (a // 4)) % 4 == 1)
    q.piel[punto] = "savia"
    return np.where(punto, .6, 0)


def tocon(q):
    c, dx = q.c, q.x - q.c.x - q.c.w / 2
    r = np.floor(np.hypot(dx, q.z - c.z - c.d / 2 if q.plana else q.y - c.y - c.h / 2))
    return np.where(r % 2 == 0, -.6, .5)


def trenza(q):
    a, b = np.floor((q.x if q.de_frente else q.z) + 20).astype(int), np.floor((q.z if q.plana else q.y) + 20).astype(int)
    echada = (a // 2 + b // 2) % 2 == 0
    q.piel[~echada] = "corteza"
    return np.where(echada, np.where(b % 2, -.35, .6), np.where(a % 2, -.6, .5))


def barro(q):
    if min(q.c.w, q.c.d) < 6: return np.where(ondas(q.P, 2.6, 61) > .56, -.5, .12)
    r = np.hypot(q.x, q.z) if q.plana else q.y + ondas(q.P, 5, 62) * 1.6
    t = np.floor(r) % 4  # huellas del torno
    return .15 * np.sin(q.y * 1.25 + .5) + np.where(t == 0, -.85, np.where(t == 1, .5, 0))


def arcilla(q):  # el mismo torno, a la escala de las piezas grandes
    r = np.hypot(q.x, q.z) if q.plana else q.y + ondas(q.P, 9, 62) * 4
    t = np.floor(r) % 8
    return (ondas(q.P, 6, 64) - .5) * 1.5 + np.where(t == 0, -.9, np.where(t < 3, .45, 0))


def correa(q):  # sogas enrolladas
    if q.plana: return liso(q)
    return np.where(q.j % 2 == 0, .7, -.9) + ((q.x + q.z + q.j) % 4 < 1) * -.5


def piedra(q):
    f = q.f
    a = azar(q.n, 5) * .9 + .35
    d = (q.i + .5) / f.w * (a - .1) + (q.j + .5) / f.h - .42 - .35 * azar(q.n, 9)
    t = np.where(d < 0, .45, np.where(d < .55, -.12, -.7))
    if min(f.w, f.h) >= 5: t = t + np.where((q.borde() == 0) & (ondas(q.P, 3, 41) > .55), .75, 0)
    return t


def rama(q):  # plata y corteza
    c, f = q.c, q.f
    largo = max((c.w, 0), (c.h, 1), (c.d, 2))[1]
    l = q.P[..., largo] + azar(q.n, 4) * 5
    eje = [abs(f.u[largo]) > .5, abs(f.v[largo]) > .5]
    k, ancho = (q.j, f.h) if eje[0] else (q.i, f.w)
    q.piel[(q.ao < .62) & (ondas(q.P, 2.8, 51) > .52)] = "verdin"
    if not any(eje): return q.liso(.5)
    if ancho == 1: return np.where(l % 5 < 1, -.5, np.where(l % 5 < 2, .45, .1))
    surco = (l + azar(k, q.n, 6) * 6) % 6 < (2 if q.base == "plata" else 3)
    return np.where(k < ancho * .45, .45, -.05) - surco * (k > 0) * (.7 if q.base == "plata" else 1.1)


def roble(q):
    c, P, x, y, z = q.c, q.P, q.x, q.y, q.z
    largo = "y" if c.w >= 12 and c.h >= 6 else max((c.w, "x"), (c.h, "y"), (c.d, "z"), key=lambda t: t[0] * (1.4 if t[1] == "y" else 1))[1]
    u, l, k = {"y": (x + z * .9 + y * .2, y, (1, .3, 1)), "x": (y + z + x * .1, x, (.3, 1, 1)), "z": (x + y + z * .1, z, (1, 1, .3))}[largo]
    if min(q.f.w, q.f.h) < 5: return np.where((u + ondas(P * k, 2.5, 17) * 2) % 3 < 1, -.6, .2)
    u = u + (ondas(P * k, 3, 17) - .5) * 4
    t, corte = u % 4, (l + azar(np.floor(u / 4), 7) * 9) % 9
    return np.where(t < 1, np.where(corte < 2.5, -.2, -1.45), np.where(corte < 1, -.95, np.where(t < 2, .6, .05)))


def follaje(q):
    e = 2.6 if q.base == "hoja_celeste" else 3.6
    Q = q.P + q.n * 3.1
    r = ondas(Q, e, 11)
    q.hueco = recorte(q)
    if q.base == "hoja_celeste":
        teja = np.array([[-.3, .1, -.3, -.8], [.3, .9, -.1, -.6], [-.7, .6, -.5, -.9]])
        return (r - .5) * 1.2 + teja[q.j % 3, (q.i + q.j // 3 * 2) % 4] * 1.35 + .3
    if q.base == "musgo_roble": return (r - .5) * 2.4 + np.where((q.i + np.floor(r * 3)) % 3 == 0, -.6, .2)
    lomo = r - ondas(Q + np.array([-.8, -1.1, -.6]), e, 11)
    return (r - .5) * 2.4 + lomo * 5


def recorte(q):  # las puntas de las hojas
    c, f, i, j = q.c, q.f, q.i, q.j
    if not (c.w and c.h and c.d):
        punta = 3 if q.base == "musgo_roble" else 4
        return j >= f.h - (np.floor(azar(i // punta, q.n, 1) * f.h * .4) + np.array([1, 0, 1, 2])[i % punta])
    if not q.plana: return j >= f.h - np.floor(azar((i + 1) // 2, q.n, f.tx, 1) * (3 if q.base == "hoja_roble" else 4))
    return np.full(q.x.shape, f.nombre == "abajo")


def mojado(q):  # chorrea hacia abajo y brilla arriba a la izquierda
    t = (ondas(q.P * (1, .35, 1), 2.6, 33) - .5) * 2.4 - .3
    if min(q.f.w, q.f.h) < 3 or q.plana: return t
    return t + ((q.j == 1) & (q.i >= 1) & (q.i <= max(1, q.f.w // 4))) * 2.6


def nervada(q):  # nervio en medio y venas a los lados
    u = abs(q.x - q.c.x - q.c.w / 2)
    return np.where(u < .8, 2.2, np.where((np.floor(q.y) + np.floor(u)) % 4 == 0, -.45, .25))


def fronda(q):  # hojitas sueltas, de dos en dos pixeles
    x, y, z = (np.floor(v) for v in (q.x, q.y, q.z))
    sombra = (np.floor(x / 2) * 7 + np.floor(y / 2) * 5 + np.floor(z / 2) * 3) % 11 < 2
    return np.where(sombra, -1.1, np.where((x + y * 2) % 7 == 0, .8, 0))


def seta(q):
    return {"arriba": np.floor(q.x) % 2 * .8 - .3, "abajo": np.floor(q.z) % 2 * -.8}.get(q.f.nombre, q.liso(.9))


def paja(q):
    r = np.floor(np.maximum(abs(q.x), abs(q.z)) + q.y)
    s = np.floor(np.where(abs(q.x) > abs(q.z), q.z, q.x)) * np.where(r % 2, 1, -1) + r
    return np.choose((s % 3).astype(int), [-.65, .1, .5])


def pizarra(q):
    capa = np.floor((q.z if q.plana else q.y + (q.x + q.z) * .12) / 2.3 + ondas(q.P, 6, 91) * .9)
    a = azar(capa, q.n, 92)
    corte = (np.floor(q.x + q.z) + (a * 9).astype(int)) % 9 == 0
    if q.c.mat == "mena": q.piel[ondas(q.P, 1.4, 93) > .5] = ("cobre", "laton", "cristal")[q.n % 3]
    return np.where(a < .3, -.5, np.where(a > .72, .65, .1)) - corte * (min(q.f.w, q.f.h) >= 5) * .9


def hierro(q):
    f, i, j = q.f, q.i, q.j
    t = np.where((j == 0) & (not q.plana), .8, 0) - np.where((j == f.h - 1) & (f.h > 2), .7, 0)
    if min(f.w, f.h) < 4: return t
    lado = (i == 1) | (i == f.w - 2)
    return t + np.where(lado & ((j == 1) | (j == f.h - 2)), 1.5, 0) - np.where(lado & ((j == 2) | (j == f.h - 1)), .7, 0)


def cobre(q):
    q.piel[(q.ao < .75) & (ondas(q.P, 2, 71) > .6)] = "patina"
    return np.where(ondas(q.P, 1.7, 72) > .55, .4, -.15)


def manta(q):
    if q.f.nombre.startswith("lado"): return np.array([[.6, .6, .2], [-.8, -1.2, .2], [.2, .2, -.4]])
    return np.choose((np.floor(q.x) % 5).astype(int), [-.9, .1, .1, 1.3, .1])


def lana(q): return np.where((np.floor(q.y) + abs(np.floor(q.x + q.z) % 4 - 2)) % 3 == 0, -.75, .2)


def cuero(q):
    menor = min(q.f.w, q.f.h)
    if menor < 3: return liso(q)
    hilo = (q.borde() == 1) if menor >= 5 else (q.j == q.f.h - 2)
    return np.where(hilo & ((q.i + q.j) % 2 == 0), .6, np.where(ondas(q.P, 3, 81) > .56, -.45, .1))


def musgo(q, tono):  # crece encima de la piedra
    m = ondas(q.P + 7, 5, 21)
    mus = (q.f.nombre == "arriba") & (m + (.8 - q.ao) * .5 > .6)
    if not np.any(mus): return
    pie = np.roll(mus, 1, 0) & ~mus
    pie[0] = False
    tono[pie] -= .8
    tono[mus] += ((ondas(q.P, 2.2, 3) - .5) * 2.6)[mus] + .2
    q.piel[mus] = "musgo"


POR_MATERIAL = {"barrena": barrena, "liana": liana, "capullo": capullo, "espora": espora, "tocon": tocon, "anillos": tocon, "trenza": trenza, "correa": correa, "borde": liso, "tallo": liso, "nervio": liso, **dict.fromkeys(("arcilla", "pecho", "panzon", "lomo", "punio", "faldon"), arcilla), "ojal": liso,
                **dict.fromkeys(("cuno", "hebilla", "clave", "marca", "chapa"), sellada), **dict.fromkeys(("coraza", "acero"), blindaje),
                **dict.fromkeys(("hojon", "hojon2", "savia_hoja", "petalo", "pina"), hojon), **dict.fromkeys(("cuarzo", "punta"), cuarzo),
                "losa_musgosa": roca.losa_musgosa, "sillar": roca.sillar}
POR_RAMPA = {"losa": roca.losa, "guijarro": roca.guijarro, "hoja_palida": nervada, "fronda": fronda, **dict.fromkeys(("savia_gris", "savia_azul", "charco"), mojado), "seta": seta, "paja": paja, "pizarra": pizarra, "hierro": hierro, "cobre": cobre, "manta": manta, "lana": lana, "eiche": roble,
             **dict.fromkeys(("barro", "engobe", "cocido", "barniz"), barro), **dict.fromkeys(("piedra", "piedra_clara"), piedra), **dict.fromkeys(("plata", "corteza"), rama),
             **dict.fromkeys(("hoja_celeste", "hoja_roble", "hoja_honda", "musgo_roble"), follaje), **dict.fromkeys(("cuero", "solapa"), cuero)}


def material(q): return (POR_MATERIAL.get(q.c.mat) or POR_RAMPA.get(q.base) or liso)(q)
