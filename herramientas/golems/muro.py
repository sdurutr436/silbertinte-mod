"""Piedra pequeno: un muro de dos bloques con el bivalvo encima. Se abre como el: las piernas se separan, los hombros giran como puertas y suben los cantos que cuelgan de ellos."""
import math
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, concha
from golems.losas import guijarro, losa
from golems.munones import FONDO, GORDA, TRONCO, munones, uniones
from golems.patas import patas

CADERA, TALLE = 13.2, 9.5  # talle: lo que mide la losa del tronco
HOMBROS = 4  # grueso de la losa de abajo del bivalvo
JUNTA = CADERA - 1 - TALLE - HOMBROS  # donde se apoya la tapa
ANCHO = 12  # del muro
TENDON, GRUESA = 2, 2.4  # grueso de la tinta: en los costados y en las piernas
HILADAS = (6.5, 11.5, 16.5, 21.5)  # a que altura queda el centro de cada una
CARA, ARRIBA = (-.13, 0, 0), (-.24, 0, -.1)
PUERTA = 1  # lo que se aparta del centro cada hombro cerrado, para trabar las hiladas
BASE = {"hombro_der": ((-PUERTA, HILADAS[0], 0), (0, -math.pi, 0)), "hombro_izq": ((PUERTA, HILADAS[1], 0), (0, math.pi, 0)),  # apagados, todos los modelos son el mismo muro
        "canto1_der": ((5.2, HILADAS[0] + 1, -2), (0, 0, 0)), "canto1_izq": ((-5.2, HILADAS[1] + 1, -2), (0, 0, 0))} | {
    f"{p}_{n}": ((s * x, y, z), (0, 0, 0)) for p, x, y, z in (("canto2", 8.2, 17.2, 1.4), ("canto3", 8.6, 21.5, 1)) for n, s in LADOS}


def muro(modelo):
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, CADERA, 0))
    losa(t, 0, JUNTA, 0, ANCHO + 2, HOMBROS, 12, "losa", ((-4.6, 1.2, -5.4, 5, 2, 2), (5.4, 1.4, 2.6, 4, 2, 6), (-5.6, .6, 3, 4, 2, 5)))
    concha(c, t, JUNTA, CARA, ARRIBA)
    y = JUNTA + HOMBROS
    losa(t.hija("tronco", (0, y, 0)), 0, y, 0, TRONCO, TALLE, FONDO - 3, "sillar")  # en el muro lo tapan los hombros
    centro = (0, CADERA, -.6)
    guijarro(t.hija("cadera", centro), *centro, 6)  # la descubren las piernas al separarse
    recoger(c, {"torso": ((0, JUNTA, 0), (0, 0, 0), (0, 0, 0)), "tronco": ((0, y, 0), (0, HOMBROS, 0), (0, 0, 0)), "cadera": (centro, (0, HILADAS[2], .4), (0, 0, 0))}
            | patas(c, modelo, CADERA, ANCHO, HILADAS[2:]) | munones(t, modelo, y, BASE))
    c.uniones = [(("torso",), "cadera"), *(u for n, _ in LADOS for u in ((("cadera",), f"muslo_{n}", GRUESA), ((f"muslo_{n}",), f"rodilla_{n}"), ((f"rodilla_{n}",), f"pie_{n}", GRUESA))), *uniones(modelo, TENDON)]
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, y - CADERA, FONDO / 2, .8), (0, JUNTA + 3.6 - CADERA, 0, 1.6))
    return c
