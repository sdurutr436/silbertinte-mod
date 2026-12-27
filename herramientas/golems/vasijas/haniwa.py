"""Coloso: guerrero haniwa, hueco, con luz en los agujeros de los cilindros."""
from figuras.acentos import mella, raya, zona
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import cj, placa, torno
from golems.vasijas.boca import brocal, tapa, tinta


def ojal(p, x, y, z, D, lados=(0,)):  # los haniwa llevan agujeros redondos
    for s in lados:
        if s: cj(p, x + s * D / 2, y, z, 2, 5, 5, "ojal")
        else: cj(p, x, y, z - D / 2, 5, 5, 2, "ojal")


def agujero(i, j):
    if 1 <= i <= 3 and 1 <= j <= 3: return "luz"
    return 1 if (i in (0, 4)) and (j in (0, 4)) else None


def hombrera(p, x, y, s):  # cuenco boca abajo
    torno(p, x + s, y - 3, 0, ((2, 9, 9), (2, 13, 13)), "barro")
    torno(p, x + s, y + 1, 0, ((3, 15, 15),), "lamina")
    torno(p, x + s, y + 4, 0, ((1, 15.6, 15.6),), "cordon")


def coraza(t, yt, f):  # laminas cosidas, en filas
    for n, (y, w) in enumerate(((yt + 9, 23), (yt + 13, 21), (yt + 17, 21))):
        for i in range(4):
            a = w / 4
            cj(t, (i - 1.5) * a, y, 0, a - (i + n) % 2 * .6, 4, 2 * f + 1.6 + n % 2 * .6, "lamina")
        cj(t, 0, y - .4, 0, w + 1, 1, 2 * f + 2.6, "cordon")


def yelmo(E, yl, hz):
    k = tapa(E, yl, hz, (-.05, .08, .06))
    torno(k, 0, yl - 2, hz, ((2, 17, 17),), "engobe")
    q = k.hija("casco", (0, yl - 2, hz))
    torno(q, 0, yl - 7, hz, ((2, 9, 9), (3, 13, 13)), "lamina")
    cj(q, 0, yl - 8, hz - .4, 3, 6, 14, "engobe")
    cj(q, 0, yl - 10, hz + 1, 1, 3, 9, "cordon")
    for s in (-1, 1):  # carrilleras
        cj(k, s * 8, yl - .5, hz - 1, 1, 6, 8, "lamina")
        cj(k, s * 8.4, yl + 1.5, hz - 1, 1, 2, 3, "engobe")


def haniwa():
    E = esqueleto("lehmling", "coloso", .1, lp=21, lx=7.5, lg=10, th=24, tw=26, td=17, hw=12, hd=12, hz=-2, sx=18, bg=9, bl=13, bm=14)
    c, M, t, yt, yb, f = E.c, E.M, E.t, E.yt, E.yb, E.M.td / 2
    torno(t, 0, yt + 1, 0, ((3, 22, 16), (6, 27, 19)), "barro")
    torno(t, 0, yt + 10, 0, ((8, 22, 16), (6, 19, 15)), "cocido")
    coraza(t, yt, f)
    torno(t, 0, yb - 3, 0, ((4, 24, 19),), "lamina")
    torno(t, 0, yb - 3.6, 0, ((1, 25, 20),), "cordon")
    for s in (-1, 1): cj(t, s * 7, yt + .4, 0, 3, 9, 20.4, "engobe")
    brocal(t, 0, yt - 2, M.hz, 16, 3, 16, "engobe", 2)
    cj(t, 0, yt + .4, M.hz, 12, 1, 12, "hueco")
    placa(E, 0, yt + 5, -f - 2.4, "cuno", 7)

    y = yt - 1.5
    tinta(E, y, M.hz, 11, 11, 6, 2, 1, 3, 3)
    yl = y - 5.5
    yelmo(E, yl, M.hz)

    for s in E.a:
        x = s * M.sx
        torno(E.a[s], x, yt + 1, 0, ((13, 8, 8),), "cocido")
        hombrera(E.a[s], x, yt - 2, s)
        torno(E.m[s], x, E.ym - 1, 0, ((3, 9, 9), (9, 11, 11), (3, 13, 13)), "barro")
        for y0, D in ((1.5, 11), (9.5, 13)): torno(E.m[s], x, E.ym + y0, 0, ((1, D + 1, D + 1),), "cordon")
        ojal(E.m[s], x, E.ym + 3.5, 0, 10.6, (0, s))
        for i in (-1, 0, 1): cj(E.m[s], x + i * 4, E.ym + 13.5, -2.5, 3, 5, 5, "engobe")
        cj(E.m[s], x - s * 4.6, E.ym + 13, 3, 3, 4, 4, "engobe")
        lx = s * M.lx
        torno(E.p[s], lx, yb - 2, 0, ((4, 9, 9), (8, 11, 11)), "barro")
        torno(E.p[s], lx, yb + 8, 0, ((1, 12, 12),), "cordon")
        ojal(E.p[s], lx, yb + 2.4, 0, 10.6)
        torno(E.e[s], lx, 24 - M.lp / 2 - 1, 0, ((3, 9, 9), (6, 12, 12)), "barro")
        torno(E.e[s], lx, 24 - M.lp / 2 + 1.6, 0, ((1, 12, 12),), "cordon")
        cj(E.e[s], lx, 21, -1, 12, 3, 15, "engobe")
    c.marcas += [("ojal", cara, agujero) for cara in ("frente", "lado", "lado2")]
    c.acentos += [raya((-11, yt + 1, 0), (-9, yt + 4, 0), (-10.5, yt + 6, 0), (-9, yt + 9, 0), cara="frente", mats=("barro",)),
                  mella((8, yl - 1, -10), 2, "barro"), zona((-10, yb - 4, 5), 7, -.4, "humo", ("barro", "cocido"), (1, .8, 1.3)), zona((M.lx, 23, -6), 6, -.4)]
    c.sello = (6, 5, 0)
    return acabar(E, (0, yl - 2, M.hz, 1.75), (0, yt + 3, 10, 1.8), (0, yt - 1, M.hz, 2.1),
                  pierna=-.3, espinilla=.3, torso=.12, brazo=-.2, cabeza=.06,
                  dentro=(0, 6.5, 0, 0, 0, 0), tapa=(-1, 5.4, -1, .05, -.08, -.06))
