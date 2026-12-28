"""Plata ancho: un tocon en un charco. Al despertar, la savia lo levanta, le da la vuelta y se lo pone de casco."""
import math
from figuras.cuerpo import Cuerpo
from golems.partes import cj
from golems.savia import SUELO, bola, brazos, cara, charco, disco, encender, hoja, rama, yema

FILAS = ((4, "hoja_palida"), (8, "empapada_baja"), (8, "empapada"), (8, "empapada_alta"), (4, "hoja_palida"))
RADIO, ALTO, CENTRO, RAICES = 9, 10, 5, 6
MADERAS = ("corteza", "plata", "corteza")


def tocon(b):  # dibujado de pie; el giro lo deja boca abajo
    q = b.hija("tocon", (0, CENTRO, 0), (.05, 0, math.pi)).solo_en("casco")  # que no ensombrezca la coronilla, que se ve al girar
    arriba, abajo = CENTRO - ALTO / 2, CENTRO + ALTO / 2
    for y, h, r, mat in ((arriba, ALTO, RADIO, "corteza"), (arriba - .5, 1, RADIO * .84, "anillos"), (arriba - .8, 1, RADIO * .34, "hueco")): disco(q, y, h, r, mat)
    for i in range(RAICES):
        a = 2 * math.pi * (i + .3) / RAICES
        x, z = math.cos(a), math.sin(a)
        rama(q, [(x * r, abajo - y, z * r) for r, y in ((6.5, 5.5), (10, 2.6), (12.4, .8))], (3, 2), MADERAS[i % 3])


def ancho():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, SUELO, 0))
    cabeza = t.hija("cabeza", (0, SUELO, 0))
    b = cabeza.hija("bola", (0, SUELO, 0))
    bola(b, 8, 13.6, "savia_gris")
    for y, h, r in ((3, 1, 6.5), (4, 5, 8)): disco(b, y, h, r, "savia_gris")  # la coronilla, que tapa el casco
    cara(b, 14, -12.6, 3, 4.6, 5)
    brazos(t, [(12.4, 15, -1), (13, 18.4, -7), (8, 20.6, -12), (6.4, 20.6, -12.6)], (5, 5, 6))
    tocon(cabeza)
    hoja(cabeza, 0, 2, .22, FILAS, 1.5)
    charco(t, 14)
    yema(t, ((16, 1, 6), (17, 2, 8), (19, 4, 9), (23, 1, 8)))
    encender(c)
    c.sello = (4, 5, 0)
    c.ropa = ((0, -18, 0, 2.2), (0, -12, 12.8, 1.2), (0, -3.6, 0, 3.3))
    return c
