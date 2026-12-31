"""Piedra grande: un bloque de 2x2x2 con el bivalvo encima. Cada piedra mide lo mismo cerrada que abierta: solo cambia de sitio."""
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.concha import DETRAS as TAPA_DETRAS, GRUESO, concha
from golems.losas import guijarro, losa

SUELO, ANCHO = 24, 18
DELANTE, DETRAS = -8, 12  # el cuerpo queda algo atras, para que el pecho no tape la cara
FONDO, MEDIO = DETRAS - DELANTE, (DELANTE + DETRAS) / 2
PIE, VIENTRE, PECHO = 6, 7, 8  # altos de cada hilada, de abajo arriba
PIERNA = (4, 4, 8)  # el bloque que duerme en la muesca del brazo
BRAZO = (7, 12, 16)  # sin contar el canto de fuera, que llega al suelo y deja dentro la muesca
BOLA = 5
HONDO = 8  # fondo del pecho; lo demas son las rocas de detras
CINTURA = SUELO - PIE - PIERNA[1] - VIENTRE  # de pie, donde empieza el vientre
HOMBROS = CINTURA - 2 - PECHO  # donde se apoya la tapa
CERRADO = SUELO - PIE - VIENTRE - PECHO
CARA, ARRIBA = (-.13, 0, 0), (-.3, 0, -.13)
LADEO = .1  # del pecho: los dos bordes de dentro suben
NADA = (0, 0, 0)


def bastion():
    c = Cuerpo("steinriese", True)
    cadera = CINTURA + VIENTRE
    t = c.pieza("torso", (0, cadera, 0))
    concha(c, t, HOMBROS, CARA, ARRIBA)
    sitios = {"torso": ((0, HOMBROS, 0), (0, CERRADO, 0), NADA)} | vientre(t) | espalda(t)
    for n, s in LADOS: sitios |= pecho(t, n, s) | brazo(t, n, s) | pierna(c, n, s)
    recoger(c, sitios)
    c.uniones = [(("cintura",), "cabeza", 6), *(u for n, _ in LADOS for u in (
        (("cintura",), f"pecho_{n}", 6), (("espalda",), f"codo_{n}", 1.4), ((f"codo_{n}",), f"puno_{n}", 3), (("cintura",), f"pata_{n}", 3), ((f"pata_{n}",), f"pie_{n}", 3)))]
    c.ropa = ((0, -GRUESO, .5 - TAPA_DETRAS, .8), (0, HOMBROS + 2 - cadera, DETRAS, 1.3), (0, HOMBROS + .5 - cadera, MEDIO, 2.1))
    return c


def vientre(t):
    q = t.hija("cintura", (0, CINTURA, MEDIO))
    losa(q, 0, CINTURA, MEDIO, ANCHO, VIENTRE, FONDO, "sillar")
    return {q.nombre: (q.pivote, (0, SUELO - PIE - VIENTRE, MEDIO), NADA)}


def espalda(t):  # las rocas de detras no se levantan: siguen posadas en el vientre
    y, z, fondo = CINTURA - PECHO, DETRAS - (FONDO - HONDO) / 2, FONDO - HONDO
    q = t.hija("espalda", (0, y + BOLA / 2, z))  # a la altura de la bola, para que no asome la tinta
    losa(q, -3.5, y, z, 11, PECHO, fondo, "losa_musgosa", ((-3, 3, 6, 5, 3, 2),))
    losa(q, 5.5, y + 1, z - .5, 7, PECHO - 1, fondo - 1, "losa_musgosa")
    return {q.nombre: (q.pivote, (0, CERRADO + BOLA / 2, z), NADA)}


def pecho(t, n, s):  # solo las dos losas de delante
    ancho, x, y, z = ANCHO / 2, s * 4.9, HOMBROS + PECHO / 2, DELANTE + HONDO / 2
    q = t.hija(f"pecho_{n}", (x, y, z), (0, 0, s * LADEO))
    losa(q, x, HOMBROS, z, ancho, PECHO, HONDO, "losa_musgosa", ((s * 2, 2.6, -3.5, 5, 3, 3),))
    return {q.nombre: (q.pivote, (s * ancho / 2, CERRADO + PECHO / 2, z), NADA)}


def brazo(t, n, s):  # la bola duerme encima del brazo y rueda hasta quedar por dentro, entre el y el pecho
    y, (w, h, d), (hueco, alto, _) = HOMBROS + 4, BRAZO, PIERNA
    a = t.hija(f"brazo_{n}", (s * 9.5, y, MEDIO))
    k = a.hija(f"codo_{n}", (s * 12, y, MEDIO + 1))
    guijarro(k, *k.pivote, BOLA)
    m = a.hija(f"antebrazo_{n}", (s * 14.5, y, MEDIO))
    x, arriba = s * (14.5 + w / 2), HOMBROS + .5
    q = m.hija(f"puno_{n}", (x, arriba + h / 2, MEDIO))
    losa(q, x, arriba, MEDIO, w, h, d, "losa_musgosa", ((s * hueco / 2, h - 1, 0, w - hueco, alto + 1, d),), "losa")
    base = SUELO - alto - h
    return {k.nombre: (k.pivote, (s * (ANCHO + BOLA) / 2, base - BOLA / 2, MEDIO + 4), NADA), q.nombre: (q.pivote, (s * (ANCHO + w) / 2, base + h / 2, MEDIO), NADA)}


def pierna(c, n, s):  # media hilada de abajo es el pie; entre el y el vientre se mete el bloque del brazo
    (w, h, d), ancho = PIERNA, ANCHO / 2
    x, y = s * 5.2, SUELO - PIE
    p = c.pieza(f"pierna_{n}", (x, y - h, MEDIO))
    k = p.hija(f"pata_{n}", (x, y - h / 2, MEDIO))
    losa(k, x, y - h, MEDIO, w, h, d, "guijarro")
    e = p.hija(f"espinilla_{n}", (x, y, MEDIO))
    q = e.hija(f"pie_{n}", (x, y + PIE / 2, MEDIO))
    losa(q, x, y, MEDIO, ancho, PIE, FONDO, "sillar")
    return {k.nombre: (k.pivote, (s * (ANCHO + w) / 2, SUELO - h / 2, MEDIO - (BRAZO[2] - d) / 2), NADA), q.nombre: (q.pivote, (s * ancho / 2, SUELO - PIE / 2, MEDIO), NADA)}
