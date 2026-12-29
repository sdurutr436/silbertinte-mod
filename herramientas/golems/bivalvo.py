"""Piedra diminuto: dos losas con bisagra detras y la cara dentro. Se dibuja cerrado y los giros lo abren; anda sobre un guijarro."""
import math
import numpy as np
from figuras.cuerpo import Cuerpo
from golems.partes import cj

SUELO, JUNTA, CIMA = 24, 20, 17
DETRAS, TAPA_DETRAS = 6.5, 5.5
SELLO_Z = 0
AGUJERO = (3.5, 3)  # x, z; lo tapa el guijarro de arriba
ABAJO, CARA, ARRIBA = -.25, -.13, -.2  # lo que gira cada parte al abrirse
RODANTE = (0, SUELO - 1.5, -5.4)  # donde se centra
RINCON = (-4.6, 0, -2.9)  # de ahi a su sitio de recogido, junto a la losa


def guijarro(p, x, y, z):  # canto rodado de tres pixeles
    for w, h, d in ((3, 2, 2), (2, 3, 2), (2, 2, 3)): p.caja(x - w / 2, y - h / 2, z - d / 2, w, h, d, "guijarro")


def losa(p, y, w, h, d, z, mat, mellas):  # maciza, con lajas que asoman y esquinas rotas
    cj(p, 0, y, z, w, h, d - 2, mat)
    cj(p, 0, y, z, w - 2, h, d, mat)
    for x, dy, dz, a, b, c in mellas: cj(p, x, y + dy, z + dz, a, b, c, mat)


def bivalvo():
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, SUELO, DETRAS), (ABAJO, 0, 0))
    losa(t, JUNTA, 14, 4, 13, 0, "losa", ((-4.6, 1.2, -5.9, 5, 2, 2), (5.4, 1.4, 3, 4, 2, 6), (-5.6, .6, 3.4, 4, 2, 5), (2.2, 2.5, -5.8, 6, 1, 2)))
    b = t.hija("cabeza", (0, JUNTA, 0), (CARA, 0, 0))
    cj(b, 0, JUNTA - 2.6, -.2, 10, 4, 9, "cara_bivalva")
    p = b.hija("tapa", (0, JUNTA, TAPA_DETRAS), (ARRIBA, 0, 0))
    losa(p, CIMA, 12, 3, 11, 0, "losa_musgosa", ((4.4, .5, -4.8, 4, 2, 2), (-5, .7, 1, 3, 2, 6), (-2.6, .6, 5, 5, 2, 2)))
    x, z = AGUJERO
    cj(p, x, CIMA - 1, z + 2, 5, 1, 1, "losa_musgosa")  # reborde, por fuera del sello
    cj(p, x + 2, CIMA - 1, z - .5, 1, 1, 4, "losa_musgosa")
    q = p.hija("casco", (x, CIMA - .5, z))  # el tapon, medio metido; con sombrero, no se ve
    guijarro(q, *q.pivote)
    p.hija("sello", (0, CIMA - .1, SELLO_Z), (-math.pi / 2, 0, 0))
    r = c.pieza("rodante", RODANTE)
    guijarro(r, *RODANTE)
    c.acentos += [circulo, agujero]
    c.marcas.append(("cara_bivalva", "frente", ojos))
    c.sello = (4, 5, 0)
    c.inerte = {"torso": (0, 0, 0, -ABAJO, 0, 0), "cabeza": (0, 0, 0, -CARA, 0, 0), "tapa": (0, 0, 0, -ARRIBA, 0, 0), "rodante": (*RINCON, 0, 0, 0)}
    c.ropa = ((0, CIMA - JUNTA, .5 - TAPA_DETRAS, .8), (0, -4.5, .2, .6), (0, -2, -DETRAS, 1.78))
    return c


def circulo(k, f, P, tono, piel):  # el sello, tallado y limpio de musgo
    if k.mat != "losa_musgosa" or f.nombre != "arriba": return
    r = np.hypot(P[..., 0], P[..., 2] - SELLO_Z)
    limpio = (r < 4) & (piel == "musgo")
    piel[limpio] = "losa"
    tono[limpio] = 5
    tono[(r >= 2.9) & (r < 4)] -= 2.4


def agujero(k, f, P, tono, piel):  # por donde sale la tinta
    if k.mat != "losa_musgosa" or f.nombre != "arriba": return
    dentro = (abs(P[..., 0] - AGUJERO[0]) < 1.5) & (abs(P[..., 2] - AGUJERO[1]) < 1.5)
    piel[dentro] = "hueco"
    tono[dentro] = 0


def ojos(i, j):  # dos rayas caidas hacia dentro
    return "luz" if (min(i, 9 - i), j) in ((1, 1), (2, 1), (3, 2)) else None
