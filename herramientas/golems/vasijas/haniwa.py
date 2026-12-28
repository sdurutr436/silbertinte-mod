"""Coloso: guerrero haniwa hueco, con cuerpo de tinaja, faldon y la grieta por la que se ve la tinta."""
from figuras.acentos import mella, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import cuarteado, esmalte, huella, pliegues, tizne

GRIETA = ((13, 0), (13, 1), (14, 2), (15, 2), (16, 3), (15, 4), (14, 4), (14, 5), (15, 6), (16, 6), (17, 6), (18, 7), (18, 8))


def grieta(i, j):  # quebrada en el pecho, de dos pixeles
    if (i, j) in GRIETA or (i - 1, j) in GRIETA: return "luz"
    return 0 if any((i + a, j + b) in GRIETA for a, b in ((1, 0), (-2, 0), (0, 1), (0, -1))) else None


def agujero(i, j):  # los haniwa llevan agujeros redondos
    if 1 <= i <= 3 and 1 <= j <= 3: return "luz"
    return 1 if i in (0, 4) and j in (0, 4) else None


def hombro(p, x, y, s):  # acaba en punta hacia fuera
    bola(p, x, y - 2, 0, 14, 13, 14, "arcilla", 2)
    cj(p, x + s * 3, y - 5, 0, 8, 4, 8, "arcilla")
    cj(p, x + s * 5, y - 8, 0, 4, 4, 4, "engobe")
    cj(p, x, y + 2, -6.8, 5, 5, 2, "ojal")


def punio(p, x, y, s):
    bola(p, x, y, 0, 14, 11, 14, "punio", 2)
    for i in range(4): cj(p, x + (i - 1.5) * 3.4, y + 9, -1.5, 3, 6, 9, "punio")
    cj(p, x - s * 5.5, y + 7, -5.5, 3, 6, 5, "punio")


def yelmo(E, yl, hz):
    k = tapa(E, yl, hz, (-.05, .08, .06))
    cj(k, 0, yl - 2, hz, 13, 2, 13, "engobe")
    q = k.hija("casco", (0, yl - 2, hz))
    bola(q, 0, yl - 7, hz, 11, 6, 11, "arcilla", 2)
    cj(q, 0, yl - 9, hz, 3, 6, 12, "engobe")
    cj(q, 0, yl - 12, hz + 2, 3, 4, 5, "engobe")


def haniwa():
    E = esqueleto("lehmling", "coloso", .1, lp=21, lx=7.5, lg=10, th=26, tw=28, td=20, hw=9, hd=9, hz=-1, sx=21.5, bg=7, bl=15, bm=14)
    c, M, t, yt, yb, f = E.c, E.M, E.t, E.yt, E.yb, E.M.td / 2
    cj(t, 0, yt, 0, 18, 4, 14, "arcilla")
    bola(t, 0, yt + 2, 0, 28, 13, 20, "pecho", 3)
    cj(t, 0, yt + 14, 0, 23, 2, 17, "cocido")
    cj(t, 0, yt + 15.5, 0, 25, 3, 18, "engobe")
    cj(t, 0, yt + 18, 0, 22, 3, 15, "arcilla")
    cj(t, 0, yt + 20, 0, 27, 6, 20, "faldon")
    brocal(t, 0, yt - 1.5, M.hz, 13, 2, 13, "engobe", 2)
    cj(t, 0, yt - .4, M.hz, 9, 1, 9, "hueco")
    placa(E, -5.5, yt + 8.5, -f - 1, "cuno", 7)

    y = yt - 1
    tinta(E, y, M.hz, 9, 9, 6, 2, 1, 3, 2)
    yl = y - 5.5
    yelmo(E, yl, M.hz)

    for s in E.a:
        x = s * M.sx
        hombro(E.a[s], x, yt, s)
        cj(E.a[s], x, yt + 10, 0, 7, 7, 7, "cocido")
        cj(E.m[s], x, E.ym - 1, 0, 12, 4, 12, "correa")
        punio(E.m[s], x, E.ym + 2, s)
        lx = s * M.lx
        cj(E.p[s], lx, yb - 2, 0, 8, 9, 8, "cocido")
        bola(E.e[s], lx, yb + 5, 0, 11, 9, 11, "arcilla", 2)
        cj(E.e[s], lx, yb + 13, 0, 12, 4, 12, "correa")
        cj(E.e[s], lx, 19, -1.5, 12, 5, 16, "arcilla")
    c.marcas += [("ojal", "frente", agujero), ("pecho", "frente", grieta)]
    for x, y in ((5.5, 5.5), (8, 8), (9, 11)): cj(t, x, yt + y, -f - .2, 6, 1, 1, "grapa")
    c.acentos += [tizne(("arcilla",), yb + 8, 24), cuarteado(("punio",), 8, 24), esmalte(yt + 1.5, ("pecho",), 2, 1.5), esmalte(yt - 2, ("arcilla",), 2), pliegues(("faldon",)),
                  huella(8, yt + 4, ("pecho",), 1.6), mella((6, yl - 1, -7), 2, "barro"), zona((-13, yt + 12, 6), 7, -.5, "cocido", ("pecho",)),
                  *(zona((s * M.sx + i * 3.6, E.ym + 11, -7), 1.6, -1.3, forma=(1, 1.5, 1), roto=0) for s in E.a for i in (-1.5, -.5, .5, 1.5))]
    c.sello = (6, 5, 0)
    vestir(E, (0, yl - 2, M.hz, 1.6), (0, yt + 3, 11, 1.8), (0, yt - 1, M.hz, 2))
    return plegar(E, 21, 1.5, 6, 15, 3, dentro=(0, 6.5, 0, 0, 0, 0), tapa=(0, 6.4, 0, 0, 0, 0))
