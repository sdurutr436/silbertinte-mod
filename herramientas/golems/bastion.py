"""Piedra grande: un bloque de 2x2x2 con el bivalvo encima. El vientre sube, los pies de las esquinas se meten debajo y los costados salen como brazos."""
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS, GRUESO, concha
from golems.losas import guijarro, losa

SUELO, TALLA = 24, 1.5
FONDO = 22
PIE, HILADA, PECHO = 4, 6, 7  # alto del pie, de cada losa del vientre y de las del pecho
CADERA = SUELO - PIE - 2 - HILADA  # de aqui para arriba, el cuerpo de pie
CINTURA = CADERA - 1.2  # la de abajo se mete en ella
HOMBROS = CINTURA - 2 - PECHO  # donde se apoya la tapa
CARA, ARRIBA = (-.13, 0, 0), (-.3, 0, -.13)
LADEO = .13  # del pecho: los dos bordes de dentro suben
BRAZO = (7, 12, 16)
MUESCA = 3  # lo que baja de mas el canto de fuera del puno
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
    for n, s in LADOS: sitios |= pecho(t, n, s) | brazo(t, n, s) | pierna(c, n, s)
    recoger(c, sitios)
    c.uniones = [(("cadera",), "cintura", 12), (("cintura",), "cabeza", 6), *(u for n, _ in LADOS for u in (
        (("cintura",), f"pecho_{n}", 7), ((f"pecho_{n}",), f"codo_{n}", 3), ((f"codo_{n}",), f"puno_{n}", 3), (("cadera",), f"pata_{n}", 3), ((f"pata_{n}",), f"pie_{n}", 3)))]
    c.ropa = ((0, -TALLA * GRUESO, .5 - TALLA * DETRAS, 1.2), (0, HOMBROS + 2 - CADERA - HILADA, FONDO / 2, 1.3), (0, HOMBROS + .5 - CADERA - HILADA, 0, 2.2))
    return c


def pecho(t, n, s):  # las dos losas de arriba
    x, y = s * 5.2, HOMBROS + PECHO / 2
    q = t.hija(f"pecho_{n}", (x, y, 0), (0, 0, s * LADEO))
    losa(q, x, HOMBROS, 0, 10, PECHO, FONDO, "losa_musgosa", ((s * 2.6, 2.2, -10.4, 5, 3, 3),))
    return {q.nombre: ((x, y, 0), (s * 5, CERRADO + PECHO / 2, 0), NADA)}


def brazo(t, n, s):  # un canto por hombro, que cerrado tapa la muesca, y la losa del costado, con una muesca por dentro
    y, (w, h, d) = HOMBROS + 4, BRAZO
    a = t.hija(f"brazo_{n}", (s * 9.5, y, 0))
    k = a.hija(f"codo_{n}", (s * 12, y, 0))
    guijarro(k, *k.pivote, 4)
    m = a.hija(f"antebrazo_{n}", (s * 13.5, y, 0))
    x, arriba = s * (13.5 + w / 2), HOMBROS + .5
    q = m.hija(f"puno_{n}", (x, arriba + h / 2, 0))
    losa(q, x, arriba, 0, w, h, d, "losa_musgosa", ((s * 1.5, h - 1, 0, 4, MUESCA + 1, d - 3),), "losa")
    return {k.nombre: (k.pivote, (s * 10.8, SUELO - PIE - 1.6, -4), NADA), q.nombre: (q.pivote, (s * (9 + w / 2), SUELO - PIE - MUESCA - h / 2, 0), NADA)}


def pierna(c, n, s):  # un canto corto y el pie, que duerme en la esquina
    x, y = s * 5, SUELO - PIE
    p = c.pieza(f"pierna_{n}", (x, y - 2, 0))
    k = p.hija(f"pata_{n}", (x, y - 1, 0))
    guijarro(k, *k.pivote, 5)
    e = p.hija(f"espinilla_{n}", (x, y, 0))
    q = e.hija(f"pie_{n}", (x, y + PIE / 2, -1))
    losa(q, x, y, -1, 9, PIE, 14, "sillar")
    return {k.nombre: (k.pivote, (s * 4, SUELO - 3, 0), NADA), q.nombre: (q.pivote, (s * 12, SUELO - PIE / 2, -3), NADA)}
