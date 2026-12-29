"""La parte de arriba del bivalvo: la cara y, encima, la tapa con musgo, el sello y el tapon. Se posa sobre cualquier losa."""
import math
import numpy as np
from golems.losas import guijarro, losa
from golems.partes import cj

GRUESO = 3
DETRAS = 5.5  # la bisagra
SELLO_Z = 0
AGUJERO = (3.5, 3)  # x, z; lo tapa el guijarro


def concha(c, base, junta, cara, tapa):  # junta: donde se apoya; cara y tapa: lo que giran al abrirse
    cima = junta - GRUESO
    b = base.hija("cabeza", (0, junta, 0), cara)
    cj(b, 0, junta - 2.6, -.2, 10, 4, 9, "cara_bivalva")
    p = b.hija("tapa", (0, junta, DETRAS), tapa)
    losa(p, 0, cima, 0, 12, GRUESO, 11, "losa_musgosa", ((4.4, .5, -4.8, 4, 2, 2), (-5, .7, 1, 3, 2, 6), (-2.6, .6, 5, 5, 2, 2)))
    x, z = AGUJERO
    cj(p, x, cima - 1, z + 2, 5, 1, 1, "losa_musgosa")  # reborde, por fuera del sello
    cj(p, x + 2, cima - 1, z - .5, 1, 1, 4, "losa_musgosa")
    q = p.hija("casco", (x, cima - .5, z))  # el tapon, medio metido; con sombrero, no se ve
    guijarro(q, *q.pivote)
    p.hija("sello", (0, cima - .1, SELLO_Z), (-math.pi / 2, 0, 0))
    c.acentos += [circulo, agujero]
    c.marcas.append(("cara_bivalva", "frente", ojos))
    c.sello = (4, 5, 0)
    c.inerte |= {"cabeza": cerrada(cara), "tapa": cerrada(tapa)}


def cerrada(giro): return (0, 0, 0, *(-g for g in giro))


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
