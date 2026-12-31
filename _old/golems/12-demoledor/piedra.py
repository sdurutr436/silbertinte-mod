"""El ancho de piedra hasta que lo sustituyo el bastion. Sus medidas:
"ancho": dict(lp=8, th=14, tw=17, td=9, lx=5.25, lg=6, hw=8, hh=7, hd=7, hz=-3, sx=12, bg=5, bl=6, bm=7),
"""


def demoledor(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, d, f, hw, hh, hd, hz, g = M.tw, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz, M.bg
    cj(t, 0, yb - 6, 0, w * .6, 7, d - 2, "canto2")
    canto(t, 0, yt, .5, w + 1, 9, d + 1)
    for s in (-1, 1): canto(t, s * 4.2, yt + .5, f - .3, 8, 7, 3)
    for i in range(2):
        for s in (-1, 1): canto(t, s * 2.7, yt + 8.3 + i * 2.8, f + .6, 5, 3, 2)
    placa(E, 0, yt + 6.5, f - 2.6, "marca")
    canto(t, 0, yb - 2, 0, w * .72, 3, d)
    y = yt + .5
    canto(b, 0, y - 3, 0, hw + 2, 4, hd, mat="canto2")
    cj(b, 0, y - hh, hz, hw, hh, hd, "calavera")
    cj(b, 0, y - hh - .7, hz - .5, hw + 1, 2, hd, "canto")
    cj(b, 0, y - 2, hz - 1, hw - 2, 3, hd, "mandibula")
    rostro(E, "calavera", hw, hh, alto=.4)
    k = b.hija("casco", (0, y - hh, hz))
    for i in range(3): pua(k, 0, y - hh, hz - 2 + i * 2.5, 2, 4.5 + (i == 1), (-.15 - .3 * i, 0, 0))
    for s in E.a:
        x = s * M.sx
        canto(E.a[s], x, yt - 2, 0, 9, 8, 9)
        canto(E.a[s], x, yt + 5, 0, g, 4, g, mat="canto2")
        for r in ((0, 0, s * .45), (-.9, 0, s * .7), (.9, 0, s * .7)): pua(E.a[s], x, yt + 2, 0, 2, 7.5, r)
    x, m = -M.sx, E.m[-1]
    cj(m, x, E.ym - 1, 0, 4, 4, 4, "canto2")
    canto(m, x, E.ym + 2, 0, 9, 9, 9)
    for r in ((0, 0, math.pi), (math.pi / 2, 0, 0), (-math.pi / 2, 0, 0), (0, 0, math.pi / 2), (0, 0, -math.pi / 2), (math.pi * .75, 0, .5), (math.pi * .75, 0, -.5), (-math.pi * .75, 0, .5), (-math.pi * .75, 0, -.5), (1.1, 0, .7), (1.1, 0, -.7)):
        pua(m, x, E.ym + 6.5, 0, 2, 7, r)
    x, m = -x, E.m[1]
    canto(m, x, E.ym - 1, 0, 6, 5, 6, mat="canto2")
    canto(m, x, E.ym + 3, -.5, 9, 7, 9)
    for i in range(4): canto(m, x + (i - 1.5) * 2.3, E.ym + 5, -5, 2, 4, 2)
    return (0, y - hh - .5, hz, 1.2), (0, yt + 1.5, d / 2 + 1, 1.35), (0, y, hz * .6, 1.3)
