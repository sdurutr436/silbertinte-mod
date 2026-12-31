"""El grande de piedra hasta que lo sustituyo el bastion. Sus medidas:
"grande": dict(lp=7, th=14, tw=20, td=17, lx=6, lg=7, hw=10, hh=8, hd=8, hz=-9, sx=13, bg=7, bl=9, bm=9),
"""


def acorazado(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, h, d, f, hw, hh, hd, hz, g = M.tw, M.th, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz, M.bg
    canto(t, 0, yt + 1, .5, w, h - 2, d)
    canto(t, 0, yb - 4, 1, w * .7, 5, d * .8, mat="canto2")
    for i, (z, l, a, x) in enumerate(((-6, 7, -.12, 18), (0, 7, -.04, 21), (6, 7, .1, 18))):
        q = t.hija(("losa_der", "losa_izq", "losa_cola")[i], (0, yt + 3, z), (a, 0, 0))
        cj(q, 0, yt - 1.5 - (i == 1), z, x, 3, l, "placa")
        cj(q, 0, yt - 2.5 - (i == 1), z + .5, x - 6, 2, l - 1, "placa")
        for s in (-1, 1):
            cj(q, s * (x / 2 - .5), yt - .5, z, 3, 7, l - 1, "placa", (0, 0, -s * .22))
            prisma(q, s * 4.5, yt - 1.5, z + .5, 2 + (i == 1), 5 + 2 * (i == 1), (-.25 - .1 * i, 0, s * .4))
        prisma(q, 0, yt - 1.5, z + 1, 3, 7 + 2 * (i == 1), (-.35 - .1 * i, 0, 0))
    placa(E, 0, yb - 3.6, f - 1, "clave")
    y = yt + 8
    canto(b, 0, y - 6, -5, hw, 7, 8, mat="canto2")
    cj(b, 0, y - hh, hz, hw, hh - 1, hd, "calavera")
    cj(b, 0, y - hh - .7, hz - .7, hw + 2, 2, hd, "placa", (.1, 0, 0))
    cj(b, 0, y - 3, hz - 1.6, hw - 2, 4, hd, "mandibula")
    for s in (-1, 1): pua(b, s * 4, y - 1.5, hz - hd / 2 - .5, 2, 5, (.25, 0, s * .1))
    rostro(E, "calavera", hw, hh - 1, alto=.4)
    for s in E.a:
        x = s * M.sx
        canto(E.a[s], x, yt - .5, -1, 9, 8, 10)
        cj(E.a[s], x + s * 1.5, yt - 1.5, -1, 8, 3, 11, "placa", (0, 0, s * .3))
        canto(E.a[s], x, yt + 6, -1, g, 5, g, mat="canto2")
        canto(E.m[s], x, E.ym - 1, -1, 8, 5, 8)
        canto(E.m[s], x, E.ym + 3, -1.5, 10, 7, 11)
        cj(E.m[s], x + s * 4, E.ym + 1, -1, 3, 7, 8, "placa", (0, 0, -s * .1))
        for i in range(3): canto(E.m[s], x + (i - 1) * 3.2, E.ym + 6, -7, 3, 4, 3, mat="pua")
    return (0, y - hh - .4, hz, 1.45), (0, yt + 1, d / 2 + 2.4, 1.5), (0, y - 1, f - .5, 1.5)
