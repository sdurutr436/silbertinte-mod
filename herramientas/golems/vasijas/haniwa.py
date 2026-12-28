"""Coloso: guerrero haniwa, hueco, con luz en los agujeros de los cilindros."""
from figuras.acentos import mella, raya, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import cj, placa, torno
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import gastado, goteo, huella, torneado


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


def coraza(t, yt, f):  # laminas cosidas, en filas
    for n, (y, w) in enumerate(((yt + 9, 23), (yt + 13, 21), (yt + 17, 21))):
        for i in range(4):
            a = w / 4
            cj(t, (i - 1.5) * a, y, 0, a - (i + n) % 2 * .6, 4, 2 * f + 1.6 + n % 2 * .6, "lamina")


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
    torno(t, 0, yt + 10, 0, ((8, 22, 16), (6, 19, 15)), "barro")
    coraza(t, yt, f)
    torno(t, 0, yb - 3, 0, ((4, 24, 19),), "lamina")
    torno(t, 0, yb - 3.6, 0, ((1, 25, 20),), "cordon")
    brocal(t, 0, yt - 2, M.hz, 16, 3, 16, "engobe", 2)
    cj(t, 0, yt + .4, M.hz, 12, 1, 12, "hueco")
    placa(E, 0, yt + 5, -f - 2.4, "cuno", 7)

    y = yt - 1.5
    tinta(E, y, M.hz, 11, 11, 6, 2, 1, 3, 3)
    yl = y - 5.5
    yelmo(E, yl, M.hz)

    for s in E.a:
        x = s * M.sx
        torno(E.a[s], x, yt + 1, 0, ((13, 8, 8),), "barro")
        hombrera(E.a[s], x, yt - 2, s)
        torno(E.m[s], x, E.ym - 1, 0, ((3, 9, 9), (9, 11, 11), (3, 13, 13)), "barro")
        torno(E.m[s], x, E.ym + 9.5, 0, ((1, 14, 14),), "cordon")
        ojal(E.m[s], x, E.ym + 3.5, 0, 10.6, (0, s))
        for i in (-1, 0, 1): cj(E.m[s], x + i * 4, E.ym + 13.5, -2.5, 3, 5, 5, "barro")
        cj(E.m[s], x - s * 4.6, E.ym + 13, 3, 3, 4, 4, "barro")
        lx = s * M.lx
        torno(E.p[s], lx, yb - 2, 0, ((4, 9, 9), (8, 11, 11)), "barro")
        torno(E.p[s], lx, yb + 8, 0, ((1, 12, 12),), "cordon")
        ojal(E.p[s], lx, yb + 2.4, 0, 10.6)
        torno(E.e[s], lx, 24 - M.lp / 2 - 1, 0, ((3, 9, 9), (6, 12, 12)), "barro")
        cj(E.e[s], lx, 21, -1, 12, 3, 15, "barro")
    c.marcas += [("ojal", cara, agujero) for cara in ("frente", "lado", "lado2")]
    for i in range(3): cj(t, 9.8 + .5 * (i % 2), yt + 2.5 + i * 2.3, -f - 1.4, 5, 1, 1, "grapa")
    barro = ("barro", "lamina")
    c.acentos += [torneado(barro, 1.1, 2.6), goteo(yt + 1, ("barro",)), goteo(yt + 1, ("lamina",)), goteo(E.ym - 1, ("barro",)), goteo(24 - M.lp / 2 - 1, ("barro",)), huella(4.5, yt + 2.5, ("barro",)),
                  gastado(("engobe", "cordon"), .78), raya((10, yt, 0), (9.2, yt + 3, 0), (10.4, yt + 6, 0), (9.6, yt + 9, 0), cara="frente", mats=("barro",)),
                  *(zona((s * M.sx + i * 3.5, E.ym + 12, -6), 1.4, -1, forma=(1, 1.4, 1), roto=0) for s in E.a for i in (-1, 0, 1)),
                  raya((-11, yt + 1, 0), (-9, yt + 4, 0), (-10.5, yt + 6, 0), (-9, yt + 9, 0), cara="frente", mats=("barro",)),
                  mella((8, yl - 1, -10), 2, "barro"), zona((-10, yb - 4, 5), 7, -.4, "humo", ("barro", "lamina"), (1, .8, 1.3)), zona((M.lx, 23, -6), 6, -.4)]
    c.sello = (6, 5, 0)
    vestir(E, (0, yl - 2, M.hz, 1.75), (0, yt + 3, 10, 1.8), (0, yt - 1, M.hz, 2.1))
    return plegar(E, 21, 1.5, 4, 15, 6, dentro=(0, 6.5, 0, 0, 0, 0), tapa=(0, 6.4, 0, 0, 0, 0))
