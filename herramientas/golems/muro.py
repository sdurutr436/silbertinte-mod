"""Piedra pequeno: un muro de dos bloques con el bivalvo encima. Las losas de cada hilada son sus miembros, y los cantos del pie, sus articulaciones."""
import math
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, concha
from golems.losas import guijarro, losa
from golems.munones import FONDO, GORDA, munones

SUELO, CADERA, TALLE = 24, 11.4, 9  # talle: lo que miden las dos losas del tronco
JUNTA = CADERA - TALLE - 3.5  # donde se apoya la tapa
HOMBROS = 4  # grueso de la losa de abajo del bivalvo
HILADAS = (6, 10, 15, 21)  # a que altura queda el centro de cada una
CARA, ARRIBA = (-.13, 0, 0), (-.24, 0, -.1)
ABRE = .3  # de las piernas
CUARTO = math.pi / 2
BASE = {"sillar_der": (-2.5, HILADAS[2], 0), "sillar_izq": (2.5, HILADAS[3], 0)} | {  # apagados, todos los modelos son el mismo muro
    f"{p}_{n}": (s * x, y, z) for p, x, y, z in (("codo", 11, 17, 0), ("puno", 10, 21, 1)) for n, s in LADOS}


def muro(modelo):
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, CADERA, 0))
    losa(t, 0, JUNTA, 0, 14, HOMBROS, 12, "losa", ((-4.6, 1.2, -5.4, 5, 2, 2), (5.4, 1.4, 2.6, 4, 2, 6), (-5.6, .6, 3, 4, 2, 5)))
    concha(c, t, JUNTA, CARA, ARRIBA)
    guijarro(t.hija("cadera", (0, CADERA, 0)), 0, CADERA, 0, 4)
    sitios = {"torso": ((0, JUNTA, 0), (0, SUELO - 24, 0), (0, 0, 0)), "cadera": ((0, CADERA, 0), (0, SUELO - 8, 1), (0, 0, 0))}
    for n, s in LADOS: sitios |= tronco(t, n, s) | pierna(c, n, s)
    recoger(c, sitios | munones(t, modelo, 6, JUNTA + 3, BASE))
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, JUNTA + HOMBROS - CADERA, FONDO / 2, .8), (0, JUNTA + 3.6 - CADERA, 0, 1.6))
    return c


def tronco(t, n, s):  # dos losas de pie, juntas abajo
    x, y = s * 2.1, CADERA - 1 - TALLE / 2
    q = t.hija(f"tronco_{n}", (x, CADERA - 1, 0), (0, 0, s * .12))
    losa(q, x, CADERA - 1 - TALLE, 0, 4, TALLE, FONDO - 1, "sillar")
    return {q.nombre: ((x, y, 0), (s * 2.5, HILADAS[0 if s < 0 else 1], 0), (0, 0, CUARTO))}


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
