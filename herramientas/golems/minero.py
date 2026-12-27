import math
from figuras.ruido import azar
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.hojas import corola
from golems.maquina import brazo_bruto, broca, chimenea, lumbre, pierna_bruta, torso_bruto
from golems.partes import R, canto, cj, placa, pua, sub, tubo
from golems.rostro import rostro

MEDIDAS = {
    "diminuto": dict(lp=5, th=5, tw=9, td=7, lx=2.75, lg=3, hz=-.5),
    "pequeno": dict(lp=11, th=11, tw=11, td=6, lx=2.9, lg=3, hz=-1),
    "ancho": dict(lp=8, th=14, tw=19, td=10, lx=5.5, lg=6, hz=-2),
    "grande": dict(lp=8, th=15, tw=21, td=14, lx=6.5, lg=7, hz=-5),
    "coloso": dict(lp=16, th=19, tw=21, td=12, lx=6.5, lg=6, hz=-4)}


def carbonera(p, x, y, z, w, d, semilla, alto=3):
    cj(p, x, y - alto * .35, z, w, alto * .6 + 1, d, "mena")
    for i in range(3 + (w > 12) * 2):
        g = max(2, alto * (.75 + .5 * azar(i, semilla)))
        cj(p, x + (azar(i, semilla, 1) - .5) * (w - g), y - alto * .4 - g * .45, z + (azar(i, semilla, 2) - .5) * max(0, d - g), g, g, g, "mena", (azar(i, 3) * .8, azar(i, 4) * 1.4, azar(i, 5) * .6))


def hoja_pico(m, x, y, z, g, l, s):  # s = 1, hacia abajo
    q = sub(m, "k", (x, y, z), (s * .25, 0, 0))
    a = R(l * .5)
    cj(q, x, y - (s < 0) * a, z, max(1, g - 1), a, g, "hierro")
    r = sub(q, "k", (x, y + s * (a - .5), z), (s * .35, 0, 0))
    b = R(l * .35)
    cj(r, x, y + s * (a - .5) - (s < 0) * b, z, max(1, g - 2), b, max(1, g - 1), "hierro")
    cj(r, x, y + s * (a + b - 1) - (s < 0) * R(l * .25), z + .3, max(1, g - 3), R(l * .25), max(1, g - 2), "hierro")


def pico(m, x, y, z, g):
    cj(m, x, y - g / 2 - 1, z, g + 1, g + 2, g + 1, "fleje")
    for s in (-1, 1): hoja_pico(m, x, y + s * g / 2, z, g, g * 2 + 3, s)


def martillo(m, x, y, z, g, contra=False):
    D, l = R(g * 1.6) + 1, g * 2 + 1
    y0 = y - g - (0 if contra else 1)
    tubo(m, x, y0, z - g * .6, D, l, "pizarra")
    for v in (y0, y0 + l - 2): tubo(m, x, v, z - g * .6, D + 1, 2, "hierro")
    tubo(m, x, y0 + l / 2 - 1, z - g * .6, D + 1, 1 + (g > 5), "cobre")
    if contra: hoja_pico(m, x, y0, z - g * .6, g, g * 2 + 2, -1)


def garfios(m, x, y, z, g, n=3):
    tubo(m, x, y, z - 1, g + 3, 2, "fleje", "z")
    for i in range(n):
        a = i * 2 * math.pi / n + math.pi / 2
        u, v = x + math.cos(a) * g * .55, y - math.sin(a) * g * .55
        q = sub(m, "k", (u, v, z - 1), (math.sin(a) * .35, math.cos(a) * -.35, 0))
        l, w = g + 2, max(2, g * .55)
        cj(q, u, v - w / 2, z - 1 - l / 2, w, w, l, "garfio")
        r = sub(q, "k", (u, v, z - l), (math.sin(a) * -.8, math.cos(a) * .8, 0))
        cj(r, u, v - w / 2 + .5, z - l - l * .4, max(1, w - 1), max(1, w - 1), l * .8, "garfio")
        cj(r, u, v - w / 2 + 1, z - l - l * .9, max(1, w - 2), max(1, w - 2), l * .4, "garfio")


def vigia(E):
    t, b, M, yt = E.t, E.b, E.M, E.yt
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    canto(t, 0, yt - .5, 0, w, h + 1, d, mat="coraza")
    placa(E, 0, yt + 3, f - .8, "chapa")
    b.pivote = (0, yt, -.5)
    canto(b, 0, yt - 9, -.5, 12, 9, 10, mat="pizarra")
    cj(b, 0, yt - 1.7, -.5, 11, 2, 10, "coraza")
    cj(b, 0, yt - 5.5, .5, 13, 2, 7, "coraza")
    for x, y, D, l in ((-2.5, -5.2, 6, 3), (2.7, -6.2, 4, 2), (3.4, -2.9, 3, 2), (.6, -2.2, 2, 1.5), (.4, -8, 2, 1.5)):
        tubo(b, x, yt + y, -5.2 - l, D, l + 1, "laton", "z")
        cj(b, x, yt + y - (D - 2) / 2, -5.5 - l, max(1, D - 2), max(1, D - 2), 1, "ascua")
    k = b.hija("casco", (0, yt - 9, 0))
    for i, (x, z, l) in enumerate(((0, -2, 5), (-3, 0, 4), (3.2, .5, 5), (0, 2.5, 6), (-2.5, 3.5, 4))): pua(k, x, yt - 8, z, 2, l, (-z * .12, 0, x * .13), ("hierro", "coraza")[i % 2])
    for s in (-1, 1): brazo_bruto(E, s, 6.5, yt + 1, 0, 2, 2, 3, broca if s < 0 else garfios)
    return (0, yt - 8.8, -.5, 1.2), (0, yt, d / 2 + .5, .75), (0, yt - .3, -.3, 1.05)


def cuchilla(E):
    t, b, M, yt = E.t, E.b, E.M, E.yt
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    torso_bruto(E, w, h, d)
    placa(E, 0, yt + 3.2, f - 2.2, "chapa")
    b.pivote = (0, yt, -.5)
    cj(b, 0, yt - 2, 0, 3, 3, 3, "colada")
    y = yt - 1
    cj(b, 0, y - 6, -1, 5, 6, 5, "careta")
    cj(b, 0, y - 1.5, -2.2, 3, 3, 3, "coraza")
    rostro(E, "careta", 5, 6)
    k = b.hija("casco", (0, y - 5, 0))
    cj(k, 0, y - 6.5, -3.3, 1, 5, 2, "laton")
    corola(k, 0, y - 3, -.5, 2.6, 4, 11, (.75, -.75), 2.75, "coraza")
    corola(k, 0, y - 2.5, 0, 2.6, 4, 9, (1.7, -1.7), 2.4, "acero")
    corola(k, 0, y - 3, .5, 2.2, 5, 13, (math.pi,), 2.8, "acero")
    corola(k, 0, y - 3, .5, 2.4, 4, 10, (2.4, -2.4), 2.6, "coraza")
    for s in (-1, 1):
        brazo_bruto(E, s, 8, yt + 2, 0, 3, 3.5, 5, pico if s < 0 else martillo, 3)
        chimenea(t, s * 2.5, yt + 5, 4, 2, 7, 1.6)
    return (0, y - 6, -1, .85), (0, yt + 1.5, d / 2 + 1.5, .95), (0, y - .3, -.5, .9)


def fauces(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    torso_bruto(E, w, h, d, abdomen=2)
    placa(E, 0, yb - 3.2, f - 1.8, "chapa")
    b.pivote = (0, yt + 3, 0)
    cj(b, 0, yt - 6, -1.5, 5, 13, 7, "nucleo")
    for q, s in (("fauce_der", -1), ("fauce_izq", 1)):
        j = b.hija(q, (s * 5, yt, 3), (0, -s * .12, 0))
        canto(j, s * 4.6, yt - 7, -2, 8, 15, 11, mat="fleje")
        cj(j, s * 5, yt - 8, -2, 5, 2, 9, "coraza")
        canto(j, s * 5.2, yt - 4.5, -7, 6, 10, 3, mat="coraza")
        cj(j, s * 4.9, yt - 2.6, -9.1, 4, 2, 1, "ascua", (0, 0, s * .4))
        cj(j, s * 5, yt - 4.3, -9.3, 6, 2, 2, "hierro", (0, 0, s * .4))
        for i in range(5): pua(j, s * 1.6, yt - 5 + i * 2.8, -7, 2, 3.5, (.25, 0, -s * math.pi / 2), "garfio")
        for i in range(4): pua(j, s * 5.5, yt - 5.5 + i * 1, -4 + i * 2.6, 2, 5 - i * .5, (-.2 * i, 0, s * .35), "hierro")
    for s in (-1, 1):
        brazo_bruto(E, s, 13.5, yt + 3, 0, 5, 5, 6, martillo if s < 0 else garfios, 3)
        chimenea(t, s * 6, yt + 5, 6, 4, 10 + 2 * (s < 0), 1.6)
    return (0, yt - 7.5, -1.5, 1.6), (0, yt + 2, 7, 1.4), (0, yt + 6.5, -1.5, 1.75)


def clamor(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    torso_bruto(E, w, h, d, abdomen=2)
    canto(t, 0, yt - 3, 3, w * .8, 9, d * .8, mat="colada")
    placa(E, 0, yb - 3, f - 2.6, "chapa", 5)
    b.pivote = (0, yt + 2, -4)
    canto(b, 0, yt - 9, -6, 14, 8, 11, mat="coraza")
    cj(b, 0, yt - 3, -5, 12, 7, 8, "nucleo")
    for s in (-1, 1): canto(b, s * 6, yt - 4, -6, 3, 8, 10, mat="fleje")
    for i in range(5): pua(b, (i - 2) * 2.3, yt - 2, -10.8, 2, 3 + (i % 2 == 0), (math.pi, 0, 0), "garfio")
    q = b.hija("quijada", (0, yt + 3, -2), (.3, 0, 0))
    canto(q, 0, yt + 3, -6, 13, 4, 10, mat="fleje")
    for i in range(4): pua(q, (i - 1.5) * 2.8, yt + 4, -10.3, 2, 4, (0, 0, 0), "garfio")
    tubo(b, 0, yt - 6, -13, 6, 3, "laton", "z")
    cj(b, 0, yt - 8, -13.4, 4, 4, 1, "ascua")
    for s in (-1, 1): cj(b, s * 3.2, yt - 9.6, -12, 7, 2, 4, "hierro", (0, 0, s * .3))
    k = b.hija("casco", (0, yt - 9, -4))
    for x, z, l in ((0, -6, 6), (-3.5, -4, 7), (3.5, -4, 7), (-5.5, -1, 6), (5.5, -1, 6)): pua(k, x, yt - 7.5, z, 3, l, (-.25, 0, x * .08), "hierro")
    for x, g, l in ((-5, 4, 11), (0, 5, 14), (5, 4, 10)): chimenea(t, x, yt, 7, g, l, 1.6)
    for s in (-1, 1): brazo_bruto(E, s, 14.5, yt + 4, -1, 6, 5, 6, pico if s < 0 else garfios, 3)
    return (0, yt - 9.3, -6, 1.75), (0, yt + 3, 9, 1.5), (0, yt + 3.5, 1.5, 1.95)


def rey_de_la_forja(E):
    t, b, M, yt, yb, n = E.t, E.b, E.M, E.yt, E.yb, E.n
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    torso_bruto(E, w, h, d)
    cj(t, 0, yt + h * .55, f - .6, 9, 6, 3, "hogar")
    placa(E, 0, yt + 5.5, f - 5, "chapa", 6)
    for s in (-1, 1): cj(t, s * 6, yb, f + 1, 6, 8, 2, "fleje", (-.12, 0, -s * .14))
    cj(t, 0, yb, f - .5, 5, 11, 2, "coraza", (-.08, 0, 0))
    y = yt + 1
    b.pivote = (0, y, -3)
    canto(b, 0, y - 3, -2, 13, 5, 10, mat="colada")
    canto(b, 0, y - 10, -4, 11, 10, 10, mat="careta")
    cj(b, 0, y - 11, -3.5, 7, 3, 11, "coraza")
    cj(b, 0, y - 6.5, -9.3, 9, 2, 1, "ascua")
    cj(b, 0, y - 5, -9.3, 1, 4, 1, "ascua")
    for s in (-1, 1):
        cj(b, s * 3.2, y - 8.4, -9.5, 6, 2, 2, "hierro", (0, 0, s * .28))
        cj(b, s * 3, y - 4, -8.8, 4, 6, 2, "fleje", (0, 0, s * .2))
    for i in range(3): cj(b, 0, y - .5 + i * 1.6, -8 - i * .4, 8 - i * 2.4, 2, 4, "reja")
    k = b.hija("casco", (0, y - 9, -3))
    for s in (-1, 1):
        q = sub(k, "k", (s * 5, y - 7, -2), (.15, 0, s * .75))
        cj(q, s * 5, y - 14, -2, 3, 8, 4, "hierro")
        r = sub(q, "k", (s * 5, y - 13.5, -2), (.25, 0, -s * .75))
        cj(r, s * 5, y - 21, -2, 2, 8, 3, "hierro")
        cj(r, s * 5, y - 25, -1.5, 1, 5, 2, "garfio")
    for i in range(3): pua(k, 0, y - 10, -7 + i * 3.5, 2, 7 - i, (-.3 - .3 * i, 0, 0), "coraza")
    for s in (-1, 1):
        x = s * 15.5
        brazo_bruto(E, s, 15.5, yt + 5, 0, 6, 10, 9, broca if s < 0 else lambda *a: martillo(*a, True))
        tubo(E.a[s], x, yt - 3, 0, 10, 4, "coraza")
        tubo(E.a[s], x, yt - 6, 0, 8, 4, "colada")
        tubo(E.a[s], x, yt - 7, 0, 9, 1, "cobre")
        cj(E.a[s], x, yt - 7.3, 0, 5, 1, 5, "nucleo")
        for r in (-.9, 0, .9): pua(E.a[s], x + s * 3, yt + 2, 0, 2, 10, (r, 0, s * 1.2), "hierro")
        chimenea(t, s * 5, yt + 6, 10, 5, 17 + 3 * (s < 0), 1.6)
    k = t.hija("cesta", (0, yt + 9, 9))
    cj(k, 0, yt + 9, 12, 15, 9, 6, "fleje")
    carbonera(k, 0, yt + 9, 12, 13, 5, n, 4)
    return (0, y - 10.3, -4, 1.7), (0, yt + 3, 10, 1.9), (0, y - .5, -3, 2)


FIGURAS = (vigia, cuchilla, fauces, clamor, rey_de_la_forja)  # en el orden de TAMANOS


def minero(tam):
    E = esqueleto("minero", tam, 0, **MEDIDAS[tam])
    pierna_bruta(E, 2 if E.n == 0 else 3)
    ropa = FIGURAS[E.n](E)
    lumbre(E)
    return acabar(E, *ropa, torso=.2 if E.n else .1, brazo=.1, cabeza=.35, antebrazo_der=(0, 0, 0, .5, 0, 0), antebrazo_izq=(0, 0, 0, .4, 0, 0))
