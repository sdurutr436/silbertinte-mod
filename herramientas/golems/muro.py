"""Piedra pequeno: un muro de dos bloques con el bivalvo encima. Las losas de cada hilada son sus miembros, y los cantos del pie, sus articulaciones."""
import math
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, concha
from golems.losas import guijarro, losa
from golems.mano import mano

SUELO, CADERA, TALLE = 24, 11.4, 9  # talle: lo que miden las dos losas del tronco
JUNTA = CADERA - TALLE - 3.5  # donde se apoya la tapa
HOMBROS = 4  # grueso de la losa de abajo del bivalvo
FONDO = 8
GORDA = 6  # la hilada de abajo
HILADAS = (6, 10, 15, 21)  # a que altura queda el centro de cada una
CARA, ARRIBA = (-.13, 0, 0), (-.24, 0, -.1)
CAIDA, ABRE = .42, .3  # de los brazos y de las piernas
CUARTO = math.pi / 2


def muro():
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, CADERA, 0))
    losa(t, 0, JUNTA, 0, 14, HOMBROS, 12, "losa", ((-4.6, 1.2, -5.4, 5, 2, 2), (5.4, 1.4, 2.6, 4, 2, 6), (-5.6, .6, 3, 4, 2, 5)))
    concha(c, t, JUNTA, CARA, ARRIBA)
    guijarro(t.hija("cadera", (0, CADERA, 0)), 0, CADERA, 0, 4)
    sitios = {"torso": ((0, JUNTA, 0), (0, SUELO - 24, 0), (0, 0, 0)), "cadera": ((0, CADERA, 0), (0, SUELO - 8, 1), (0, 0, 0))}
    for n, s in LADOS: sitios |= tronco(t, n, s) | brazo(t, n, s) | pierna(c, n, s)
    recoger(c, sitios)
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, JUNTA + HOMBROS - CADERA, FONDO / 2, .8), (0, JUNTA + 3.6 - CADERA, 0, 1.6))
    return c


def tronco(t, n, s):  # dos losas de pie, juntas abajo
    x, y = s * 2.1, CADERA - 1 - TALLE / 2
    q = t.hija(f"tronco_{n}", (x, CADERA - 1, 0), (0, 0, s * .12))
    losa(q, x, CADERA - 1 - TALLE, 0, 4, TALLE, FONDO - 1, "sillar")
    return {q.nombre: ((x, y, 0), (s * 2.5, HILADAS[0 if s < 0 else 1], 0), (0, 0, CUARTO))}


def brazo(t, n, s):  # losa por hombro, canto por codo y la mano
    x, y, l = s * 6, JUNTA + 3, 9
    a = t.hija(f"brazo_{n}", (x, y, 0), (0, 0, s * CAIDA))
    losa(a, x + s * l / 2, y - 1, 0, l, GORDA, FONDO, "sillar")
    cx, cy = x + s * (l - 1.5), y + 6
    k = a.hija(f"codo_{n}", (cx, cy, 0))
    guijarro(k, cx, cy, 0, 3)
    m = a.hija(f"antebrazo_{n}", (cx, cy, 0), (-.16, 0, -s * CAIDA))
    mano(m, n, cx, cy + 1, 0, 5, -s)
    return {a.nombre: ((x + s * l / 2, y + 2, 0), (s * 2.5, HILADAS[2 if s < 0 else 3], 0), (0, 0, 0)),
            k.nombre: ((cx, cy, 0), (s * 11, 16.8, 0), (0, 0, 0)), m.nombre: ((cx, cy + 3.5, 0), (s * 10, 20.8, 1), (0, 0, 0))}


def pierna(c, n, s):  # losa, canto por rodilla y losa
    x, y = s * 2.6, CADERA + 1
    p = c.pieza(f"pierna_{n}", (x * .5, CADERA, 0), (0, 0, -s * ABRE))
    losa(p, x, y, 0, 5, 4, FONDO - 1, "sillar")
    r = p.hija(f"rodilla_{n}", (x, y + 5, 0))
    guijarro(r, x, y + 5, -3, 4)
    e = p.hija(f"espinilla_{n}", (x, y + 5, 0), (0, 0, s * ABRE * .6))
    losa(e, x, y + 6, 0, 5, GORDA, FONDO, "sillar")
    return {p.nombre: ((x, y + 2, 0), (s * 4.5, HILADAS[0 if s > 0 else 1], 0), (0, 0, 0)),
            r.nombre: ((x, y + 5, -3), (s * 9, 22, -4), (0, 0, 0)), e.nombre: ((x, y + 9, 0), (s * 4.5, HILADAS[2 if s > 0 else 3], 0), (0, 0, 0))}
