"""Plata grande: brinzal. La savia ya es solo la barriga, encerrada entre ramas, y anda con piernas de raiz."""
from figuras.cuerpo import Cuerpo
from golems.ramaje import MADERAS, arbol, brazos, copa, esfera, piernas, rueda
from golems.savia import bola, cara, encender, hoja, rama

FILAS = ((4, "hoja_palida"), (8, "empapada_baja"), (8, "empapada"), (8, "empapada_alta"), (4, "hoja_palida"))
FONDO = 15  # donde acaba la barriga


def jaula(t):
    j = t.hija("madera", (0, FONDO, 0))
    for i, (x, z) in enumerate(rueda(6, .5)):
        if z < -.8: rama(j, [(x * 3, 14.4, -4), (x * 9, 10.6, -9.8)], (3,), MADERAS[i % 3])  # por delante, sin tapar la cara
        else: rama(j, [(x * 4, 14, z * 4), (x * 9.6, 9, z * 9.6), (x * 9.4, 1, z * 9.4), (x * 3, -4.4, z * 3)], (4, 4, 4), MADERAS[i % 3])
    rama(j, [(0, 0, 1), (0, -5, 1), (0, -10, 0)], (8, 6), "corteza")


def puno(a, x, y, z, s):  # de savia, con el pulgar por delante
    esfera(a, x, y + 1.2, z, 3.4, "savia_azul")
    esfera(a, x - s * 2.4, y + .4, z - 2.6, 1.5, "savia_azul")


def grande():
    c = Cuerpo("silberling", False)
    tronco = arbol(c, [(0, 23.6, 0), (-1.4, 13, 0), (.6, 3, 0), (0, -7, 0)], (5, 4, 4), 12, (18, 2, 10, 5, 3))
    for s, y in ((-1, 4), (1, 0)):
        rama(tronco, [(0, y + 2, 0), (s * 6, y - 3, -1), (s * 9, y - 8, -1)], (3, 2), "corteza")
        esfera(tronco, s * 9.6, y - 9, -1, (3, 2.4, 3), "fronda")
    t = c.pieza("torso", (0, 13, 0))
    b = t.hija("bola", (0, FONDO, 0))
    bola(b, -3, 9, "savia_gris", FONDO)
    cara(b, 1.6, -8.4, 3, 3.6, 4)
    jaula(t)
    brazos(t, [(10.4, -1, -1), (12.4, 5, -2), (12, 10, -5)], (4, 4), puno, 2.8)
    cabeza = t.hija("cabeza", (0, -6, 0))
    copa(cabeza, -12, ((0, 0, 0, 6.6), (-4.6, 2.6, -1, 4.2), (4.8, 2, .6, 4.4)), 7, 7, 4)
    hoja(cabeza, 0, -12, .2, FILAS, 0, -5.4)
    piernas(c, [(5, 12, 0), (7, 17.4, -1), (7, 22.4, -1)], (7, 6), 3, 2)
    encender(c)
    c.sello = (4, 5, 0)
    c.ropa = ((0, -10.4, 0, 1.5), (0, -15, 9.4, 1.1), (0, -15, 0, 2.2))
    return c
