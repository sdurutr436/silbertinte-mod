"""Plata diminuto: semilla que germina. Despierto es casi todo savia, con la cascara en la cabeza y los dos cotiledones."""
from figuras.cuerpo import LADOS, Cuerpo
from golems.partes import cj
from golems.savia import SUELO, bola, brazos, cara, charco, encender, limbo, rama, yema

COTILEDON = tuple((w, "hoja_palida") for w in (2, 4, 4, 3))


def cascara(p, x, y, giro):  # partida, con la luz dentro
    q = p.hija("semilla", (x, y, 0), (0, 0, giro))
    for alto, h, w, mat in ((-3, 1, 3, "corteza"), (-2, 3, 5, "corteza"), (1, 2, 3, "corteza"), (3, 1, 1, "plata")): cj(q, x, y + alto, 0, w, h, w, mat)
    cj(q, x, y - 1.6, -2.4, 1, 2, 1, "ojo_savia")


def cotiledones(t):  # hacen de hoja; sin sitio para el sello, solo un punto de luz
    x, y = 0, 13
    h = t.hija("hoja", (x, y, 0))
    cj(h, x, y - .5, 0, 1, 3, 1, "tallo")
    for n, s in LADOS: limbo(h.hija(f"cotiledon_{n}", (s * .3, y, 0), (0, 0, s * .85)), s * .3, y, COTILEDON, 1)
    cj(h, x, y - 1.4, -.7, 1, 2, 1, "ojo_savia")
    h.hija("sello", (x, y, -.6))


def planta(t):  # solo recogido
    q = t.hija("planta", (0, SUELO, 0)).solo_en("recogido")
    cascara(q, 0, 20.6, 1.2)
    rama(q, [(0, 19.6, 0), (.6, 17, 0), (0, 14.6, 0)], (1, 1), "tallo")
    rama(q, [(-2.4, 21, 0), (-4.4, 22.4, -1), (-5.2, 23.2, -2.4)], (1, 1), "plata")  # la primera raiz


def semilla():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, SUELO, 0))
    b = t.hija("cabeza", (0, SUELO, 0))
    bola(b, 15, 6, "savia_gris")
    cj(b, 3.4, 14, .6, 5, 3, 5, "corteza", (0, 0, .5), (3.4, 15, .6))
    cara(b, 18, -5.6, 2, 2.4, 2)
    brazos(t, [(5.3, 18, -.6), (5.4, 20.4, -3.4), (3, 21.4, -5.6)], (2, 2))
    cotiledones(t)
    planta(t)
    charco(t, 5.4)
    yema(t, ((19, 1, 2), (20, 3, 3.4), (23, 1, 3)))
    encender(c)
    c.sello = (0, 5, 0)
    c.ropa = ((0, -8.4, 0, 1.05), (0, -6, 5.4, .55), (0, -2.6, 0, 1.55))
    return c
