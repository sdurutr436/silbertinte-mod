"""La parte de arriba del bivalvo: la cara y, encima, la tapa con musgo, el sello y el tapon. Se posa sobre cualquier losa, a la talla que haga falta."""
import math
from functools import partial
import numpy as np
from golems.losas import guijarro, losa
from golems.partes import R, cj

GRUESO = 3
DETRAS = 5.5  # la bisagra
AGUJERO = (3.5, 3)  # x, z; lo tapa el guijarro
CARA = 10  # ancho
LASCAS = ((4.4, .5, -4.8, 4, 2, 2), (-5, .7, 1, 3, 2, 6), (-2.6, .6, 5, 5, 2, 2))


def concha(c, base, junta, cara, tapa, talla=1):  # junta: donde se apoya; cara y tapa: lo que giran al abrirse
    T = lambda *v: tuple(talla * k for k in v)
    grueso = math.ceil(talla * GRUESO)  # que la cara no asome por encima
    cima = junta - grueso
    b = base.hija("cabeza", (0, junta, 0), cara)
    cj(b, 0, junta - 2.6 * talla, -.2 * talla, *T(CARA, 4, 9), "cara_bivalva")
    p = b.hija("tapa", (0, junta, talla * DETRAS), tapa)
    losa(p, 0, cima, 0, 12 * talla, grueso, 11 * talla, "losa_musgosa", [T(*m) for m in LASCAS])
    x, z = T(*AGUJERO)
    cj(p, x, cima - 1, z + 2 * talla, 5 * talla, 1, 1, "losa_musgosa")  # reborde, por fuera del sello
    cj(p, x + 2 * talla, cima - 1, z - .5, 1, 1, 4 * talla, "losa_musgosa")
    q = p.hija("casco", (x, cima - .5, z))  # el tapon, medio metido; con sombrero, no se ve
    guijarro(q, *q.pivote, R(3 * talla))
    p.hija("sello", (0, cima - .1, 0), (-math.pi / 2, 0, 0))
    c.acentos += [partial(circulo, talla), partial(agujero, talla)]
    c.marcas.append(("cara_bivalva", "frente", partial(ojos, talla)))
    c.sello = (4 * talla, 5, 0)
    c.inerte |= {"cabeza": cerrada(cara), "tapa": cerrada(tapa)}


def cerrada(giro): return (0, 0, 0, *(-g for g in giro))


def circulo(talla, k, f, P, tono, piel):  # el sello, tallado y limpio de musgo
    if k.mat != "losa_musgosa" or f.nombre != "arriba": return
    r = np.hypot(P[..., 0], P[..., 2]) / talla
    limpio = (r < 4) & (piel == "musgo")
    piel[limpio] = "losa"
    tono[limpio] = 5
    tono[(r >= 2.9) & (r < 4)] -= 2.4


def agujero(talla, k, f, P, tono, piel):  # por donde sale la tinta
    if k.mat != "losa_musgosa" or f.nombre != "arriba": return
    dentro = np.all([abs(P[..., e] / talla - en) < 1.5 for e, en in zip((0, 2), AGUJERO)], 0)
    piel[dentro] = "hueco"
    tono[dentro] = 0


def ojos(talla, i, j):  # dos rayas caidas hacia dentro
    ancho = R(CARA * talla)
    return "luz" if (int(min(i, ancho - 1 - i) / talla), int(j / talla)) in ((1, 1), (2, 1), (3, 2)) else None
