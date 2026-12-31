"""Piedra grande: un bloque de 2x2x2 con el bivalvo encima. Los costados son los brazos y llevan dentro las piernas, un bloque cada uno, que se meten debajo del cuerpo."""
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS, GRUESO, concha
from golems.losas import guijarro, losa

SUELO, TALLA = 24, 1.5
FONDO = 22
PIERNA = (6, 4, 14)
HILADA, PECHO = 6, 7  # alto de cada losa del vientre y de las del pecho
CADERA = SUELO - PIERNA[1] - 2 - HILADA  # de aqui para arriba, el cuerpo de pie
CINTURA = CADERA - 1.2  # la de abajo se mete en ella
HOMBROS = CINTURA - 2 - PECHO  # donde se apoya la tapa
CARA, ARRIBA = (-.13, 0, 0), (-.3, 0, -.13)
LADEO = .13  # del pecho: los dos bordes de dentro suben
BRAZO = (9, 11, 16)  # sin contar el canto de fuera, que llega al suelo y deja dentro la muesca
BOLA = 5
TRASERO = 13  # fondo de las rocas de detras; lo demas es pecho
CERRADO = SUELO - 2 * HILADA - PECHO
NADA = (0, 0, 0)


def bastion():
    c = Cuerpo("steinriese", True)
    t = c.pieza("torso", (0, CADERA + HILADA, 0))
    concha(c, t, HOMBROS, CARA, ARRIBA, TALLA)
    sitios = {"torso": ((0, HOMBROS, 0), (0, CERRADO, 0), NADA)}
    for nombre, y, ancho, cerrada in (("cintura", CINTURA, 18, SUELO - 2 * HILADA), ("cadera", CADERA, 16, SUELO - HILADA)):
        losa(t.hija(nombre, (0, y, 0)), 0, y, 0, ancho, HILADA, FONDO + ancho - 18, "sillar")
        sitios[nombre] = ((0, y, 0), (0, cerrada, 0), NADA)
    sitios |= espalda(t)
    for n, s in LADOS: sitios |= pecho(t, n, s) | brazo(t, n, s) | pierna(c, n, s)
    recoger(c, sitios)
    c.uniones = [(("cadera",), "cintura", 12), (("cintura",), "cabeza", 6), *(u for n, _ in LADOS for u in (
        (("cintura",), f"pecho_{n}", 7), (("espalda",), f"codo_{n}", 3), ((f"codo_{n}",), f"puno_{n}", 3), (("cadera",), f"pata_{n}", 3), ((f"pata_{n}",), f"pie_{n}", 3)))]
    c.ropa = ((0, -TALLA * GRUESO, .5 - TALLA * DETRAS, 1.2), (0, HOMBROS + 2 - CADERA - HILADA, FONDO / 2, 1.3), (0, HOMBROS + .5 - CADERA - HILADA, 0, 2.2))
    return c


def espalda(t):  # las rocas de detras no se levantan: siguen posadas en el vientre
    y, z = CINTURA - PECHO, (FONDO - TRASERO) / 2
    q = t.hija("espalda", (0, y, z))
    losa(q, -3.5, y, z, 11, PECHO, TRASERO, "losa_musgosa", ((-3, 3, 6.4, 5, 3, 2),))
    losa(q, 5.5, y + 1, z - .5, 7, PECHO - 1, TRASERO - 1, "losa_musgosa")
    return {q.nombre: ((0, y, z), (0, CERRADO, z), NADA)}


def pecho(t, n, s):  # solo las dos losas de delante
    x, y, fondo = s * 5.2, HOMBROS + PECHO / 2, FONDO - TRASERO
    z = (fondo - FONDO) / 2
    q = t.hija(f"pecho_{n}", (x, y, z), (0, 0, s * LADEO))
    losa(q, x, HOMBROS, z, 10, PECHO, fondo, "losa_musgosa", ((s * 2.6, 2.2, -4, 5, 3, 3),))
    return {q.nombre: ((x, y, z), (s * 5, CERRADO + PECHO / 2, z), NADA)}


def brazo(t, n, s):  # la bola duerme encima del brazo y rueda hasta quedar por dentro, entre el y el pecho
    y, (w, h, d) = HOMBROS + 4, BRAZO
    a = t.hija(f"brazo_{n}", (s * 9.5, y, 0))
    k = a.hija(f"codo_{n}", (s * 12, y, 2))
    guijarro(k, *k.pivote, BOLA)
    m = a.hija(f"antebrazo_{n}", (s * 13.5, y, 0))
    x, arriba = s * (13.5 + w / 2), HOMBROS + .5
    q = m.hija(f"puno_{n}", (x, arriba + h / 2, 0))
    losa(q, x, arriba, 0, w, h, d, "losa_musgosa", ((s * PIERNA[0] / 2, h - 1, 0, w - PIERNA[0], PIERNA[1] + 1, d),), "losa")
    return {k.nombre: (k.pivote, (s * 11.5, SUELO - PIERNA[1] - h - BOLA / 2, (FONDO - TRASERO) / 2), NADA), q.nombre: (q.pivote, (s * (9 + w / 2), SUELO - PIERNA[1] - h / 2, 0), NADA)}


def pierna(c, n, s):  # el bloque que duerme en la muesca del brazo, y el canto que lo une al cuerpo
    (w, h, d), x = PIERNA, s * 4.5
    y = SUELO - h
    p = c.pieza(f"pierna_{n}", (x, y - 2, 0))
    k = p.hija(f"pata_{n}", (x, y - 1, 0))
    guijarro(k, *k.pivote, 4)
    e = p.hija(f"espinilla_{n}", (x, y, 0))
    q = e.hija(f"pie_{n}", (x, y + h / 2, -1))
    losa(q, x, y, -1, w, h, d, "guijarro")
    return {k.nombre: (k.pivote, (s * 4, SUELO - 3, 0), NADA), q.nombre: (q.pivote, (s * (9 + w / 2), SUELO - h / 2, -1.5), NADA)}
