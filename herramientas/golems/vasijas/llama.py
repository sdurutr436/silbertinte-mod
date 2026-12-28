"""Ancho: vasija japonesa con el borde en llamas y miembros cortos de figurilla dogu."""
from figuras.acentos import mella, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import cj, placa, pua, sub, torno
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import gastado, goteo, huella, tizne, torneado


def cresta(t, x, y, z, s, alto):  # llama que se enrosca hacia fuera
    q = sub(t, "l", (x, y, z), (0, 0, s * .16))
    cj(q, x, y - alto, z, 2, alto + 1, 2, "voluta")
    cj(q, x + s * 1.5, y - alto - 1, z, 3, 2, 2, "voluta")
    cj(q, x + s * 3, y - alto, z, 2, 3, 2, "voluta")
    cj(q, x + s * 1.6, y - alto + 2.5, z, 2, 1, 1, "voluta")


def espiral(t, x, y, z, s):  # rollo de barro en relieve
    for dx, dy, w, h in ((0, 0, 6, 1), (2.5, 1, 1, 4), (.5, 4, 4, 1), (-1, 2, 1, 2), (0, 2, 2, 1)):
        cj(t, x + s * dx, y + dy, z, w, h, 1, "voluta")


def llama():
    E = esqueleto("lehmling", "ancho", .16, lp=9, lx=4.5, lg=5, th=15, tw=20, td=14, hw=9, hd=8, sx=12, bg=5, bl=7, bm=7)
    c, M, t, yt, yb, f = E.c, E.M, E.t, E.yt, E.yb, -E.M.td / 2
    torno(t, 0, yt + 1, 0, ((4, 20, 14), (3, 18, 13), (4, 15, 11), (4, 12, 9)), "barro")
    cj(t, 0, yt + 11, 0, 15.4, 1, 11.4, "cordon")
    for x in (-4, -1.4, 1.4, 4): cj(t, x, yt + 12, 0, 1, 4, 10, "voluta")
    brocal(t, 0, yt - 1, 0, 18, 2, 13, "engobe", 2)
    cj(t, 0, yt + .4, 0, 14, 1, 9, "hueco")
    for i in range(6):  # dientes del borde
        for s in (-1, 1): cj(t, (i - 2.5) * 2.6, yt - 2.2, s * 5.9, 1, 2, 1, "voluta")
    for s in (-1, 1):
        cresta(t, s * 8.5, yt - .5, 4.5, s, 8)
        cresta(t, s * 9, yt - .5, -4.5, s, 4)
        espiral(t, s * 6, yt + 2, f + .2, -s)
        espiral(t, s * 5, yt + 2, -f - .2, s)
    placa(E, 0, yt + 5.5, f - 1, "cuno")

    y = yt - .5
    tinta(E, y, 0, M.hw, M.hd - 1, 5, 2, 1, 3, 2)
    yl = y - 4.5
    k = tapa(E, yl, 0)
    cj(k, 0, yl - 1, 0, 11, 2, 10, "engobe")
    cj(k, 0, yl - 2, 0, 8, 1, 7, "barro")
    cj(k, 0, yl - 5, 0, 2, 3, 2, "voluta")
    cj(k, 1.5, yl - 6, 0, 3, 2, 2, "voluta")
    cj(k, 2.6, yl - 4.6, 0, 1, 2, 1, "voluta")

    for s in E.a:
        x = s * M.sx
        torno(E.a[s], x, yt + 1, 0, ((2, 6, 6), (4, 7, 7), (2, 5, 5)), "barro")
        g = 1 if s < 0 else 0  # el derecho pesa mas
        torno(E.m[s], x, E.ym - .5, 0, ((2, 4, 4), (3, 5 + g, 5 + g), (4 + g, 7 + g, 7 + g)), "barro")
        cj(E.m[s], x, E.ym + 3.4, 0, 7 + 2 * g, 1, 5 + g, "cordon")
        for i in range(3): pua(E.m[s], x + (i - 1) * 2.3, E.ym + 7.5 + g, -1.5, 2, 4 + (i == 1), (3.0, 0, 0), "voluta")
        pua(E.a[s], x + s * 2, yt + 2, 0, 2, 5, (0, 0, s * .7), "voluta")
        lx = s * M.lx
        torno(E.p[s], lx, yb - 2, 0, ((3, 6, 6), (4, 7, 7)), "barro")
        torno(E.e[s], lx, 24 - M.lp / 2 - .2, 0, ((2, 5, 5), (1, 4, 4)), "barro")
        cj(E.e[s], lx, 22, -.6, 6, 2, 7, "barro")
        for i in (-1, 0, 1): cj(E.e[s], lx + i * 2, 22.6, -4.4, 1, 1, 1, "voluta")
    c.acentos += [torneado(("barro",)), tizne(("barro",), yt + 7, 24), goteo(yt + 1, ("barro",)), huella(4.5, yt + 5, ("barro",)), gastado(("engobe", "cordon"), .76),
                  *(zona((s * M.sx + i * 2, E.ym + 4.5, -4), 1.2, -1, forma=(1, 1.4, 1), roto=0) for s in E.a for i in (-1, 1)),
                  mella((5, yl - 1, -5), 1.7, "barro"), zona((M.lx, 23, -3), 3, -.3, "humo", ("barro",))]
    vestir(E, (0, yl - 2, 0, 1.15), (0, yt + 3, 7.5, 1.1), (0, yt - .8, 0, 1.45))
    return plegar(E, 9, 3.5, 2.5, 6, dentro=(0, 5, 0, 0, 0, 0), tapa=(0, 5.4, 0, -.05, -.08, 0))
