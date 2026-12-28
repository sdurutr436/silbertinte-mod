"""Lo que comparten los golems de plata que ya son arbol: copa, tronco, raices, piernas y ramas por brazos."""
import math
from figuras.cuerpo import LADOS
from golems.partes import R, cj
from golems.savia import SUELO, charco, rama

MADERAS = ("corteza", "plata", "corteza")


def rueda(n, desfase): return [(math.cos(a), math.sin(a)) for a in (2 * math.pi * (i + desfase) / n for i in range(n))]


def esfera(p, x, y, z, r, mat):  # bola redonda: seis cajas cruzadas
    rx, ry, rz = r if isinstance(r, tuple) else (r,) * 3
    for a, b, k in ((1, .52, .52), (.52, 1, .52), (.52, .52, 1), (.84, .84, .5), (.84, .5, .84), (.5, .84, .84)):
        h = R(2 * b * ry)
        cj(p, x, y - h / 2, z, 2 * a * rx, h, 2 * k * rz, mat)


def copa(cabeza, y, matas, corro, r, w):  # matas de hojas, y unas sueltas que asoman por el borde
    p = cabeza.hija("fronda", (0, y + 4, 0))
    for x, dy, z, radio in matas: esfera(p, x, y + dy, z, (radio, radio * .8, radio), "fronda")
    for c, d in rueda(corro, .3): rama_plana(p, [(c * r * .8, y + w * .7, d * r * .8), (c * (r + 2), y + w, d * (r + 2)), (c * (r + 3), y + w * 2, d * (r + 3))], w)


def rama_plana(p, puntos, w):  # hoja que cuelga, por tramos
    for a, b in zip(puntos, puntos[1:]):
        d = [b[i] - a[i] for i in range(3)]
        largo, medio = math.hypot(*d), tuple((a[i] + b[i]) / 2 for i in range(3))
        cj(p, medio[0], medio[1] - R(largo + 1) / 2, medio[2], w, largo + 1, 1, "hoja_palida", (math.asin(d[2] / largo), 0, math.atan2(-d[0], d[1])), medio)


def raices(p, y, r0, r1, n, g):
    for i, (c, d) in enumerate(rueda(n, .5)):
        medio = (r0 + r1) / 2
        rama(p, [(c * r0, y, d * r0), (c * medio, (y + SUELO) / 2 + .5, d * medio), (c * r1, SUELO - g / 2 - .5, d * r1)], (g, max(2, g - 1)), MADERAS[i % 3])


def arbol(c, puntos, gruesos, ancho, pie):  # lo que se ve recogido, y la savia que le sube
    suelo = c.pieza("suelo", (0, SUELO, 0))
    q = suelo.hija("planta", (0, SUELO, 0)).solo_en("recogido")
    rama(q, puntos, gruesos, "corteza")
    raices(q, *pie)
    charco(suelo, ancho)
    rama(suelo.hija("savia_tallo", (0, SUELO, 0)).solo_en("savia"), puntos[:3], [g + 1 for g in gruesos[:2]], "savia_azul")
    return q


def piernas(c, puntos, gruesos, dedos, g):  # raices que hacen de pies
    for n, s in LADOS:
        q = [(s * x, y, z) for x, y, z in puntos]
        p, (x, y, z) = c.pieza(f"pierna_{n}", q[0]), q[-1]
        rama(p, q, gruesos, "corteza")
        for u in (-dedos, 0, dedos): rama(p, [(x, y - g, z), (x + u, SUELO - g / 2 - .4, z - dedos * 1.7 + abs(u) * .4)], (g,), "plata")


def brazos(t, puntos, gruesos, mano, junta=0):  # rama con codo y la junta del hombro de savia; mano(antebrazo, x, y, z, lado)
    for n, s in LADOS:
        hombro, codo, muneca = [(s * x, y, z) for x, y, z in puntos]
        b = t.hija(f"brazo_{n}", hombro)
        rama(b, [hombro, codo], gruesos[:1], "corteza")
        if junta: esfera(b, s * (abs(hombro[0]) - .8), hombro[1] - 1, hombro[2], junta, "savia_azul")
        a = b.hija(f"antebrazo_{n}", codo)
        rama(a, [codo, muneca], gruesos[1:], "corteza")
        mano(a, *muneca, s)
