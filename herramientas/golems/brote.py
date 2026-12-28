"""Plata pequeno: bola de savia con una hoja. Recogido es una planta en un charco; GolemModelo enseña cada parte a su tiempo."""
from figuras.cuerpo import LADOS, Cuerpo
from golems.savia import SUELO, bola, brazos, cara, charco, encender, hoja, limbo, rama, yema

FILAS = ((3, "hoja_palida"), (6, "hoja_palida"), (8, "empapada_baja"), (8, "empapada"), (8, "empapada_alta"), (5, "hoja_palida"), (2, "hoja_palida"))  # de abajo arriba
HOJITA = tuple((w, "hojita") for w in (2, 3, 3, 2))
TALLO = ((0, 23.4, 0), (-.8, 19.2, 0), (-.6, 15, 0), (.6, 11.4, 0))


def planta(t):  # solo recogido
    q = t.hija("planta", (0, SUELO, 0)).solo_en("recogido")
    rama(q, TALLO, (2, 2, 2), "tallo")
    for n, s in LADOS: limbo(q.hija(f"hojita_{n}", (s * .6, 17.4, 0), (0, 0, s * 1.35)), s * .6, 17.4, HOJITA, 2)


def brote():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, SUELO, 0))
    b = t.hija("cabeza", (0, SUELO, 0))
    bola(b, 12, 7.2, "savia_gris")
    cara(b, 15, -6.7, 2, 2.8, 3)
    brazos(t, [(6.2, 15.6, -.5), (6.3, 18.6, -3.4), (4.6, 20.4, -6.6), (2.8, 20, -6.9)], (3, 3, 2))
    hoja(t, -1, 12.4, .38, FILAS, 2.5)
    planta(t)
    charco(t, 7.6)
    rama(t.hija("savia_tallo", (0, SUELO, 0)).solo_en("savia"), TALLO[:3], (3, 3), "savia_azul")  # lo que sube al despertar
    yema(t, ((17, 1, 2.4), (18, 1, 3.4), (19, 4, 4), (23, 1, 3.4)))
    encender(c)
    c.sello = (4, 5, 0)
    c.ropa = ((0, -10.5, 0, 1.25), (0, -8.5, 6.6, .75), (0, -6, 0, 1.85))
    return c
