"""Plata coloso: arbol joven. La bola del principio, ya pequena, vive en el hueco del tronco."""
from figuras.cuerpo import LADOS, Cuerpo
from golems.brote import FILAS
from golems.ramaje import MADERAS, arbol, brazos, copa, esfera, piernas, rueda
from golems.savia import bola, cara, disco, encender, hoja, rama

FONDO, HUECO = 6, -7  # suelo y fondo del hueco


def tronco(t):
    m = t.hija("madera", (0, 10, 0))
    rama(m, [(0, 11, 0), (-1, -1, 0), (.6, -11, 0), (0, -20, 0)], (17, 17, 12), "corteza")
    for i, x in enumerate((-6, -1.6, 3, 7)): rama(m, [(x * 1.1, 13 - i % 2 * 3, 7.4), (x * 1.2, 1, 8.6), (x * .8, -15 + i % 3, 6.4)], (5, 4), MADERAS[i % 3])
    disco(m, -10, 16, 8, "hueco", z=-3.4)
    for _, s in LADOS:
        rama(m, [(s * 7, 9, 1), (s * 8.4, -3, 2), (s * 4, -14, 1)], (7, 6), "corteza")
        rama(m, [(s * 6, -10, 0), (s * 15, -13, -1)], (8,), "corteza")
    for x, y in ((-8.4, -8), (8.4, -6)): rama(m, [(x, y, -12), (x * 1.16, y + 5, -12)], (3,), "plata")  # astillas del borde


def inquilino(t):  # la bola, con sus bracitos
    b = t.hija("bola", (0, FONDO, HUECO))
    bola(b, -7, 6.6, "savia_gris", FONDO, HUECO)
    cara(b, -1.8, HUECO - 6.6, 3, 2.8, 3)
    for n, s in LADOS: rama(b.hija(f"bracito_{n}", (s * 5.4, 0, -11)), [(s * 5.4, 0, -11), (s * 7, 4, -14), (s * 3, 6, -15.4)], (3, 3), "savia_azul")


def garra(a, x, y, z, s):  # savia agarrada por raices
    esfera(a, x, y + 2, z, 4.4, "savia_azul")
    for i, (c, d) in enumerate(rueda(4, .5)): rama(a, [(x + c * r, y + h, z + d * r) for r, h in ((1.6, -2.6), (5, 1), (4.4, 5), (1.2, 7.6))], (3, 3, 3), MADERAS[i % 2])


def coloso():
    c = Cuerpo("silberling", True)
    quieto = arbol(c, [(0, 23, 0), (-1, 10, 0), (1, -4, 0), (0, -18, 0)], (12, 11, 10), 21, (15, 5, 17, 7, 6))
    for s, y in ((-1, 0), (1, -5)): rama(quieto, [(0, y + 3, 0), (s * 11, y - 5, -2), (s * 15, y - 14, -3)], (6, 5), "corteza")
    t = c.pieza("torso", (0, 10, 0))
    tronco(t)
    inquilino(t)
    brazos(t, [(15, -13, -1), (19, -4, -3), (18.4, 5, -7)], (7, 6), garra)
    cabeza = t.hija("cabeza", (0, -18, 0))
    copa(cabeza, -26, ((0, -4, 0, 10.4), (-9.4, 1, -3, 7.6), (9.4, 0, -2, 8), (-4.8, 1, 8.4, 8), (5.6, 2, 8.4, 7.6), (0, 3, -8.6, 6.2)), 11, 15, 5)
    hoja(cabeza, 0, -24, .2, FILAS, 0, -15)
    piernas(c, [(6, 8, 0), (9.4, 14, -1), (10, 20.6, -1)], (10, 9), 5, 4)
    encender(c)
    c.sello = (4, 5, 0)
    c.ropa = ((0, -17, 0, 2.7), (0, -20, 10, 1.7), (0, -24, 0, 3.1))
    return c
