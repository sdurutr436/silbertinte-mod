"""Piedra pequeno: un muro de dos bloques con el bivalvo encima. Se abre como el: las piernas se separan, los brazos giran como puertas y la tinta tira de los cantos."""
import math
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, concha
from golems.losas import guijarro, losa
from golems.munones import FONDO, GORDA, munones, uniones

CADERA, TALLE = 13.2, 9.5  # talle: lo que miden las dos losas del tronco
HOMBROS = 4  # grueso de la losa de abajo del bivalvo
JUNTA = CADERA - 1 - TALLE - HOMBROS  # donde se apoya la tapa
ANCHO = 12  # del muro
PATAS = (7, 5)  # ancho de las dos losas de una pierna; en la otra, al reves, y asi traban
TENDON = 2  # grueso de la tinta de los costados
HILADAS = (6.5, 11.5, 16.5, 21.5)  # a que altura queda el centro de cada una
CARA, ARRIBA = (-.13, 0, 0), (-.24, 0, -.1)
ABRE = .5  # de las piernas
PUERTA = 1  # lo que se aparta del centro cada brazo cerrado, para trabar las hiladas
BASE = {"sillar_der": ((-PUERTA, HILADAS[0], 0), (0, -math.pi, 0)), "sillar_izq": ((PUERTA, HILADAS[1], 0), (0, math.pi, 0)),  # apagados, todos los modelos son el mismo muro
        "codo_der": ((5.2, HILADAS[0] + 1, -2), (0, 0, 0)), "codo_izq": ((-5.2, HILADAS[1] + 1, -2), (0, 0, 0))} | {f"puno_{n}": ((s * 8.6, 21.5, 1), (0, 0, 0)) for n, s in LADOS}


def muro(modelo):
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, CADERA, 0))
    losa(t, 0, JUNTA, 0, ANCHO + 2, HOMBROS, 12, "losa", ((-4.6, 1.2, -5.4, 5, 2, 2), (5.4, 1.4, 2.6, 4, 2, 6), (-5.6, .6, 3, 4, 2, 5)))
    concha(c, t, JUNTA, CARA, ARRIBA)
    guijarro(t.hija("cadera", (0, CADERA, 0)), 0, CADERA, 0, 6)
    sitios = {"torso": ((0, JUNTA, 0), (0, 0, 0), (0, 0, 0)), "cadera": ((0, CADERA, 0), (0, HILADAS[2], .4), (0, 0, 0))}
    for n, s in LADOS: sitios |= tronco(t, n, s) | pierna(c, n, s)
    recoger(c, sitios | munones(t, modelo, 3.5, JUNTA + HOMBROS, BASE))
    c.uniones = [(("torso",), "cadera"), *(u for n, _ in LADOS for u in ((("cadera",), f"pierna_{n}"), ((f"pierna_{n}",), f"rodilla_{n}"), ((f"rodilla_{n}",), f"espinilla_{n}"))), *uniones(modelo, TENDON)]
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, JUNTA + HOMBROS - CADERA, FONDO / 2, .8), (0, JUNTA + 3.6 - CADERA, 0, 1.6))
    return c


def tronco(t, n, s):  # dos losas de pie, juntas abajo; en el muro no se mueven, las tapan los brazos
    x, y = s * 1.7, JUNTA + HOMBROS
    q = t.hija(f"tronco_{n}", (x, y + TALLE, 0), (0, 0, s * .12))
    losa(q, x, y, 0, 3, TALLE, FONDO - 3, "sillar")
    return {q.nombre: ((x, y, 0), (s * 1.6, HOMBROS, 0), (0, 0, 0))}


def pierna(c, n, s):  # losa, canto por rodilla y losa; cerradas, las dos hiladas de abajo
    x, y, w = s * 3, CADERA + .4, PATAS[::s]
    p = c.pieza(f"pierna_{n}", (s * 1.5, CADERA, 0), (0, 0, -s * ABRE))
    losa(p, x, y, 0, w[0], GORDA, FONDO, "sillar")
    r = p.hija(f"rodilla_{n}", (x, y + 5.4, 0))
    guijarro(r, x, y + 5.4, -3, 3)
    e = p.hija(f"espinilla_{n}", (x, y + 5.4, 0), (0, 0, s * ABRE * .4))
    losa(e, x, y + 6, 0, w[1], GORDA, FONDO, "sillar")
    return {p.nombre: ((x, y + GORDA / 2, 0), (s * (ANCHO - w[0]) / 2, HILADAS[2], 0), (0, 0, 0)),
            r.nombre: ((x, y + 5.4, -3), (s * 7.6, 22.5, -3.2), (0, 0, 0)), e.nombre: ((x, y + 6 + GORDA / 2, 0), (s * (ANCHO - w[1]) / 2, HILADAS[3], 0), (0, 0, 0))}
