import math
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import canto, cj, placa, pua
from golems.piedra import prisma, zarpas
from golems.rostro import rostro

MEDIDAS = dict(lp=10, th=10, tw=9, td=6, lx=2.75, lg=4, hw=6, hh=6, hd=6, hz=-1.5, sx=6.25, bg=3, bl=5, bm=5)


def estalactita(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, d, f, hw, hh, hd, hz, g = M.tw, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz, M.bg
    cj(t, 0, yb - 5, 0, w - 4, 5, d - 2, "canto2")
    canto(t, 0, yt, 0, w + 1, 7, d + 1)
    for s in (-1, 1): canto(t, s * 2.4, yt + .5, f - .3, 5, 5, 2)
    canto(t, 0, yb - 2, 0, w - 2, 3, d, mat="canto")
    placa(E, 0, yt + 6.5, f - 1.2, "clave")
    cj(b, 0, yt - 2, 0, 3, 3, 3, "canto2")
    y = yt - 1.5
    cj(b, 0, y - hh, hz, hw, hh, hd, "calavera")
    cj(b, 0, y - 1, hz - .8, hw - 2, 2, hd - 1, "canto2")
    rostro(E, "calavera", hw, hh)
    k = b.hija("casco", (0, y - hh, hz))
    for i, (x, z, l) in enumerate(((0, -1, 7), (0, 1.5, 9), (-2, 1, 6), (2, 1, 6))): prisma(k, x, y - hh + 1, hz + z, 2, l, (-.35 - .12 * (i == 1), 0, x * .12))
    for s in E.a:
        x = s * M.sx
        cj(E.a[s], x, yt + 1, 0, g - 1, M.bl, g - 1, "canto2")
        canto(E.a[s], x + s * .5, yt - 1.5, 0, 6, 5, 6)
        for r in ((-.2, 0, s * .5), (-.7, 0, s * 1.2), (.7, 0, s * 1.1)): pua(E.a[s], x + s * .5, yt + 1, 0, 2, 5.5, r)
        canto(E.m[s], x, E.ym - .5, 0, 4, 4, 4, mat="canto2")
    x, m = -M.sx, E.m[-1]
    for g2, y0, l in ((5, 2, 3), (4, 4.5, 3), (3, 7, 3), (2, 9.5, 2), (1, 11, 2)): cj(m, x, E.ym + y0, 0, g2, l, g2, "pua", (0, y0 * .13, 0))
    for i in range(3): cj(E.m[1], M.sx + (i - 1) * 1.5, E.ym + 3, -.3, 1, 4 - (i == 1) + i % 2 * 2, 2, "pua")
    return (0, y - hh + .4, hz, .9), (0, yt + 1.5, d / 2 + .8, .95), (0, y + .8, hz * .5, .85)
