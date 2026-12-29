"""Piedra diminuto: dos losas con bisagra detras y la cara dentro. Se dibuja cerrado y los giros lo abren; anda sobre un guijarro."""
from figuras.cuerpo import Cuerpo
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, cerrada, concha
from golems.losas import guijarro, losa

SUELO, JUNTA = 24, 20
DETRAS = 6.5
ABAJO, CARA, ARRIBA = (-.25, 0, 0), (-.13, 0, 0), (-.2, 0, 0)  # lo que gira cada parte al abrirse
RODANTE = (0, SUELO - 1.5, -5.4)  # donde se centra
RINCON = (-4.6, 0, -2.9)  # de ahi a su sitio de recogido, junto a la losa
MELLAS = ((-4.6, 1.2, -5.9, 5, 2, 2), (5.4, 1.4, 3, 4, 2, 6), (-5.6, .6, 3.4, 4, 2, 5), (2.2, 2.5, -5.8, 6, 1, 2))


def bivalvo():
    c = Cuerpo("steinriese", False)
    t = c.pieza("torso", (0, SUELO, DETRAS), ABAJO)
    losa(t, 0, JUNTA, 0, 14, 4, 13, "losa", MELLAS)
    c.inerte["torso"] = cerrada(ABAJO)
    concha(c, t, JUNTA, CARA, ARRIBA)
    r = c.pieza("rodante", RODANTE)
    guijarro(r, *RODANTE)
    c.inerte["rodante"] = (*RINCON, 0, 0, 0)
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, -4.5, .2, .6), (0, -2, -DETRAS, 1.78))
    return c
