"""Lo que comparten los golems de plata: bola de savia, brazos, cara, charco y la hoja del sello."""
import math
from figuras.cuerpo import LADOS
from golems.partes import R, cj

SUELO = 24
CARAS = ("arriba", "abajo", "lado", "frente", "lado2", "dorso")
MANCHA = {"empapada_baja": (6, 4), "empapada": (6, 6), "empapada_alta": (4, 6)}  # tinta bajo el sello: ancho de sus dos lineas, de arriba abajo


def tramo(p, a, b, g, mat):  # barra entre dos puntos
    d = [b[i] - a[i] for i in range(3)]
    largo, medio = math.hypot(*d), tuple((a[i] + b[i]) / 2 for i in range(3))
    cj(p, medio[0], medio[1] - R(largo + 1) / 2, medio[2], g, largo + 1, g, mat, (math.asin(d[2] / largo), 0, math.atan2(-d[0], d[1])), medio)


def rama(p, puntos, gruesos, mat):
    for a, b, g in zip(puntos, puntos[1:], gruesos): tramo(p, a, b, g, mat)


def disco(p, y, h, r, mat, fondo=1., z=0):
    for a, b in ((1, .6), (.84, .84), (.6, 1)): cj(p, 0, y, z, 2 * r * a, h, 2 * r * b * fondo, mat)


def bola(p, y, r, mat, base=SUELO, z=0):  # achatada, por capas
    h = base - y
    altos = [round(h * q / 12) for q in (0, 1, 2, 4, 9, 11, 12)]
    for a, b, k in zip(altos, altos[1:], (.5, .74, .9, 1, .92, .78)): disco(p, y + a, b - a, r * k, mat, .94, z)


def limbo(p, x, y, filas, alto, z=0):
    for i, (w, mat) in enumerate(filas): cj(p, x, y - (i + 1) * alto, z, w, alto, 1, mat)


def manchada(ancho, lineas):
    def fn(i, j):
        falta = (ancho - lineas[j]) / 2
        return (50, 85, 108) if falta <= i + .5 < ancho - falta else "velo"
    return fn


def hoja(p, x, y, giro, filas, rabo, z=0):  # la del sello; filas de abajo arriba, de dos pixeles de alto
    h = p.hija("hoja", (x, y, z), (0, 0, giro))
    base, mancha = y - rabo, [i for i, (_, mat) in enumerate(filas) if mat in MANCHA]
    antes, alto = 2 * mancha[0], 2 * len(filas)
    despues = alto - 2 * mancha[-1] - 3
    cj(h, x, base - .5, z, 1, rabo + 1.5, 1, "tallo")
    limbo(h, x, base, filas, 2, z)
    for arriba, largo in ((base - antes, antes), (base - alto + 1, despues)): cj(h, x, arriba, z, 1, largo, 2, "nervio")
    h.hija("sello", (x, base - antes - len(mancha), z - .6))


def cara(b, y, z, ojo, sep, ceja):  # ojos, y el esfuerzo de cuajar en su sitio
    ojos, fuerza = b.hija("ojos", (0, y + ojo / 2, z)), b.hija("esfuerzo", (0, y + 1.5, z - .2)).solo_en("cuaja")
    for _, s in LADOS:
        cj(ojos, s * sep, y, z, ojo, ojo, 1, "ojo_savia")
        cj(fuerza, s * (sep - .2), y + 1, z - .2, ceja, 1, 1, "savia_azul", (0, 0, -s * .45))


def brazos(t, puntos, gruesos):  # del costado a la barriga
    return {s: _brazo(t, n, [(s * x, y, z) for x, y, z in puntos], gruesos) for n, s in LADOS}


def _brazo(t, n, puntos, gruesos):
    a = t.hija(f"brazo_{n}", puntos[0])
    rama(a, puntos, gruesos, "savia_azul")
    return a


def charco(t, r):  # apagado, y el que se enciende encima
    disco(t.hija("charco", (0, SUELO, 0)).solo_en("recogido"), 23, 1, r, "charco")
    disco(t.hija("charco_vivo", (0, SUELO, 0)).solo_en("savia"), 22.9, 1, r + .1, "savia_azul")


def yema(t, capas):  # el bulto de savia que sube
    y = t.hija("yema", (0, SUELO, 0)).solo_en("yema")
    for alto, h, r in capas: disco(y, alto, h, r, "savia_azul")


def encender(c):  # ojos con luz, hojas con velo y la mancha solo por delante
    c.marcas += [("ojo_savia", k, lambda i, j: "luz") for k in CARAS] + [(m, k, lambda i, j: "velo") for m in ("nervio", "hoja_palida") for k in CARAS]
    c.marcas += [(m, k, manchada(8, lineas)) for m, lineas in MANCHA.items() for k in ("frente",)] + [(m, k, lambda i, j: "velo") for m in MANCHA for k in CARAS if k != "frente"]
