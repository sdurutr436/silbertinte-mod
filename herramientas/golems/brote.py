"""Plata pequeno: bola de savia con una hoja. Recogido es una planta en un charco; GolemModelo enseña cada parte a su tiempo."""
import math
from figuras.cuerpo import LADOS, Cuerpo
from golems.partes import R, cj

SUELO = 24
FILAS = ((3, "hoja_palida"), (6, "hoja_palida"), (8, "empapada_baja"), (8, "empapada"), (8, "empapada_alta"), (5, "hoja_palida"), (2, "hoja_palida"))  # de abajo arriba
HOJITA = tuple((w, "hojita") for w in (2, 3, 3, 2))
CARAS = ("arriba", "abajo", "lado", "frente", "lado2", "dorso")
MANCHA = {"empapada_baja": (6, 4), "empapada": (6, 6), "empapada_alta": (4, 6)}  # tinta bajo el sello: ancho de sus dos lineas, de arriba abajo


def tramo(p, a, b, g, mat):  # barra entre dos puntos
    d = [b[i] - a[i] for i in range(3)]
    largo, medio = math.hypot(*d), tuple((a[i] + b[i]) / 2 for i in range(3))
    cj(p, medio[0], medio[1] - R(largo + 1) / 2, medio[2], g, largo + 1, g, mat, (math.asin(d[2] / largo), 0, math.atan2(-d[0], d[1])), medio)


def rama(p, puntos, gruesos, mat):
    for a, b, g in zip(puntos, puntos[1:], gruesos): tramo(p, a, b, g, mat)


def disco(p, y, h, r, mat, fondo=1.):
    for a, b in ((1, .6), (.84, .84), (.6, 1)): cj(p, 0, y, 0, 2 * r * a, h, 2 * r * b * fondo, mat)


def bola(p, y, r, mat):  # achatada, por capas
    h = SUELO - y
    altos = (0, 1, 2, 4, h - 3, h - 1, h)
    for a, b, k in zip(altos, altos[1:], (.5, .74, .9, 1, .92, .78)): disco(p, y + a, b - a, r * k, mat, .94)


def limbo(p, x, y, filas, alto):
    for i, (w, mat) in enumerate(filas): cj(p, x, y - (i + 1) * alto, 0, w, alto, 1, mat)


def manchada(ancho, lineas):
    def fn(i, j):
        falta = (ancho - lineas[j]) / 2
        return (50, 85, 108) if falta <= i + .5 < ancho - falta else "velo"
    return fn


def hoja(t):
    x, y = -1, 12.4
    h = t.hija("hoja", (x, y, 0), (0, 0, .38))
    cj(h, x, y - 3, 0, 1, 4, 1, "tallo")
    limbo(h, x, y - 2.5, FILAS, 2)
    for arriba, alto in ((y - 6.5, 4), (y - 15.5, 3)): cj(h, x, arriba, 0, 1, alto, 2, "nervio")
    h.hija("sello", (x, y - 9.5, -.6))


def planta(t):  # solo recogido
    q = t.hija("planta", (0, SUELO, 0)).solo_en("recogido")
    puntos = [(0, 23.4, 0), (-.8, 19.2, 0), (-.6, 15, 0), (.6, 11.4, 0)]
    rama(q, puntos, (2, 2, 2), "tallo")
    for n, s in LADOS: limbo(q.hija(f"hojita_{n}", (s * .6, 17.4, 0), (0, 0, s * 1.35)), s * .6, 17.4, HOJITA, 2)
    disco(t.hija("charco", (0, SUELO, 0)).solo_en("recogido"), 23, 1, 7.6, "charco")
    return puntos


def savia(t, puntos):  # lo que sube al despertar
    disco(t.hija("charco_vivo", (0, SUELO, 0)).solo_en("savia"), 22.9, 1, 7.7, "savia_azul")
    rama(t.hija("savia_tallo", (0, SUELO, 0)).solo_en("savia"), puntos[:3], (3, 3), "savia_azul")
    y = t.hija("yema", (0, SUELO, 0)).solo_en("yema")
    for alto, h, r in ((17, 1, 2.4), (18, 1, 3.4), (19, 4, 4), (23, 1, 3.4)): disco(y, alto, h, r, "savia_azul")


def brote():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, SUELO, 0))
    b = t.hija("cabeza", (0, SUELO, 0))
    bola(b, 12, 7.2, "savia_gris")
    ojos, fuerza = b.hija("ojos", (0, 16, -6.7)), b.hija("esfuerzo", (0, 16.5, -6.9)).solo_en("cuaja")
    for n, s in LADOS:
        cj(ojos, s * 2.8, 15, -6.7, 2, 2, 1, "ojo_savia")
        cj(fuerza, s * 2.6, 16, -6.9, 3, 1, 1, "savia_azul", (0, 0, -s * .45))
        a = t.hija(f"brazo_{n}", (s * 6.2, 15.6, -.5))
        rama(a, [(s * 6.2, 15.6, -.5), (s * 6.3, 18.6, -3.4), (s * 4.6, 20.4, -6.6), (s * 2.8, 20, -6.9)], (3, 3, 2), "savia_azul")
    hoja(t)
    savia(t, planta(t))
    c.marcas += [("ojo_savia", k, lambda i, j: "luz") for k in CARAS] + [(m, k, lambda i, j: "velo") for m in ("nervio", "hoja_palida") for k in CARAS]
    c.marcas += [(m, k, manchada(8, lineas)) for m, lineas in MANCHA.items() for k in ("frente",)] + [(m, k, lambda i, j: "velo") for m in MANCHA for k in CARAS if k != "frente"]
    c.sello = (4, 5, 0)
    c.ropa = ((0, -10.5, 0, 1.25), (0, -8.5, 6.6, .75), (0, -6, 0, 1.85))
    return c
