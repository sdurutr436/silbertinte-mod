import math
from figuras.ruido import azar
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import R, canto, cj, placa, pua, sub
from golems.rostro import rostro

MEDIDAS = {
    "diminuto": dict(lp=3, th=7, tw=9, td=9, lx=2.75, lg=3, hw=6, hh=5, hd=4, hz=-4, sx=5.25, bg=3, bl=2, bm=2),
    "pequeno": dict(lp=10, th=10, tw=9, td=6, lx=2.75, lg=4, hw=6, hh=6, hd=6, hz=-1.5, sx=6.25, bg=3, bl=5, bm=5),
    "ancho": dict(lp=8, th=14, tw=17, td=9, lx=5.25, lg=6, hw=8, hh=7, hd=7, hz=-3, sx=12, bg=5, bl=6, bm=7),
    "grande": dict(lp=7, th=14, tw=20, td=17, lx=6, lg=7, hw=10, hh=8, hd=8, hz=-9, sx=13, bg=7, bl=9, bm=9),
    "coloso": dict(lp=13, th=20, tw=27, td=16, lx=7.5, lg=10, hw=11, hh=9, hd=9, hz=-8.5, sx=18.5, bg=9, bl=11, bm=12)}


def prisma(p, x, y, z, g, l, giro):
    q = sub(p, "c", (x, y, z), giro)
    l, a = R(l), max(1, R(l * .3))
    cj(q, x, y - l + a, z, g, l - a + 1, g, "cuarzo")
    if g > 2: cj(q, x, y - l + a - .4, z, g, l - a, g, "cuarzo", (0, math.pi / 4, 0))
    cj(q, x, y - l + a * .4, z, g * .66, a, g * .66, "punta" if g < 3 else "cuarzo")
    if g > 2: cj(q, x, y - l - .4, z, g * .34, a, g * .34, "punta")


def racimo(p, x, y, z, g, l, base, n=5, abre=.5):  # base: hacia donde crecen
    prisma(p, x, y, z, g, l, base)
    for i in range(n - 1):
        a, k = i * 2 * math.pi / (n - 1) + .6, .5 + .25 * azar(i, n, R(l))
        prisma(p, x + math.sin(a) * g * .5, y, z + math.cos(a) * g * .5, max(1, g * (.75 if i % 2 else .55)), l * k,
               (base[0] + math.cos(a) * abre, base[1], base[2] - math.sin(a) * abre))


def zarpas(E, n):
    for s in E.p:
        x, M = s * E.M.lx, E.M
        canto(E.p[s], x, E.yb - 1.5, 0, M.lg + 1, M.lp / 2 + 2, M.lg + 1)
        canto(E.e[s], x, 24 - M.lp / 2 - .5, -.3, M.lg + 1, M.lp / 2, M.lg + 1, mat="canto2")
        a = max(1, R(M.lp * .22))
        cj(E.e[s], x, 24 - a, -.8, M.lg + 1.5, a, M.lg + 2, "canto")
        for i in range(n): cj(E.e[s], x + (i - (n - 1) / 2) * (M.lg + .5) / n, 24 - a, -M.lg / 2 - 2, max(1, M.lg / n - .6), a, 2, "pua")


def erizo(E):
    t, b, M, yt = E.t, E.b, E.M, E.yt
    w, h, d, f, hw, hh, hd, hz = M.tw, M.th, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    canto(t, 0, yt, 0, w + 1, h, d + 1)
    for i, (x, z, g2, l) in enumerate(((0, 1, 3, 9), (-3, -.5, 2, 6), (3, -.5, 2, 7), (-2.5, 3, 2, 7), (2.5, 3.2, 2, 6), (0, 4.5, 2, 6))):
        prisma(t, x, yt + 1.5, z, g2, l, (-.12 - z * .14, 0, x * .16))
    placa(E, 0, yt + 5, f - 1.2, "clave", 3)
    y = yt + 3
    cj(b, 0, y - hh + 1, hz, hw, hh, hd, "calavera")
    cj(b, 0, y - hh + .2, hz - .6, hw + 1, 1, hd, "canto2", (.15, 0, 0))
    rostro(E, "calavera", hw, hh, False)
    for s in E.a: canto(E.m[s], s * M.sx, yt + 2, -.5, 4, 5, 5, mat="canto2")
    return (0, y - hh + 1, hz + 1, .8), (0, yt, d / 2 + 1, .7), (0, y + .5, hz + 1, .7)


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


def rey_geoda(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, d, f, hw, hh, hd, hz, g = M.tw, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz, M.bg
    cj(t, 0, yb - 8, 0, w * .55, 9, d - 3, "canto2")
    canto(t, 0, yt, 1, w + 1, 13, d + 2)
    for s in (-1, 1):
        canto(t, s * 6.5, yt + 1, f - .5, 13, 9, 4)
        for i in range(3): canto(t, s * (4 - i * .4), yt + 10 + i * 3, f + .8, 7 - i, 3, 3)
    placa(E, 0, yt + 9, f - 4, "clave", 6)
    canto(t, 0, yb - 3, 0, w * .66, 5, d)
    for s in (-1, 1): canto(t, s * 8, yb - 2, f + 3, 7, 7, 3, (.1, 0, -s * .25), "canto2")
    for i, (x, y, l, g2) in enumerate(((0, 3, 17, 5), (-7, 2, 13, 4), (7, 2, 14, 4), (-3.5, 8, 12, 4), (4, 8, 12, 4), (0, 13, 9, 3), (-10, 7, 9, 3), (10, 7, 9, 3))):
        prisma(t, x, yt + y, -f - 1, g2, l, (-.55 - y * .07, 0, x * .055))
    y = yt + 3
    canto(b, 0, y - 5, 0, hw + 3, 7, hd, mat="canto2")
    cj(b, 0, y - hh, hz, hw, hh - 1, hd, "calavera")
    cj(b, 0, y - hh - .8, hz - .6, hw + 2, 3, hd, "canto")
    cj(b, 0, y - hh * .5, hz - hd / 2 - .8, 2, 3, 2, "canto")
    cj(b, 0, y - 3, hz - 1.5, hw - 2, 5, hd, "mandibula")
    for i in range(4): cj(b, (i - 1.5) * 2.2, y + 1.5, hz - hd / 2 - 1.2, 1.4, 4 + 2 * (i in (1, 2)), 1.4, "pua")
    rostro(E, "calavera", hw, hh - 1, alto=.4)
    k = b.hija("casco", (0, y - hh, hz))
    for i, x in enumerate((-4.5, -2.3, 0, 2.3, 4.5)): prisma(k, x, y - hh + 1, hz - 1 + abs(x) * .5, 2 + (i == 2), (6, 8, 11, 8, 6)[i], (-.12, 0, x * .07))
    for s in E.a:
        x = s * M.sx
        canto(E.a[s], x, yt - 3, 0, 14, 12, 14)
        canto(E.a[s], x, yt + 8, 0, g, 6, g, mat="canto2")
        racimo(E.a[s], x + s, yt, 0, 4, 11, (-.05, 0, s * .45), 5, .6)
    x, m = -M.sx, E.m[-1]
    canto(m, x, E.ym - 1, 0, 9, 6, 9)
    canto(m, x, E.ym + 4, 0, 14, 11, 14)
    cj(m, x, E.ym + 6, -6.5, 9, 7, 2, "geoda")
    for u, v, l in ((0, 9.5, 6), (-3, 8, 4.5), (3, 8, 4.5), (-1.7, 11.5, 4), (2, 11.5, 4)): prisma(m, x + u, E.ym + v, -5.5, 2, l, (math.pi / 2 + (v - 9.5) * .12, -u * .1, 0))
    x, m = -x, E.m[1]
    canto(m, x, E.ym - 1, 0, 8, 8, 8)
    canto(m, x, E.ym + 6, 0, 11, 6, 11, mat="canto2")
    for i in range(4): prisma(m, x + (i - 1.5) * 2.7, E.ym + 10, -3.5, 2, 6, (math.pi - .25, 0, (1.5 - i) * -.08))
    prisma(m, x - 5, E.ym + 9, 1, 2, 5, (math.pi, 0, .4))
    return (0, y - hh - .3, hz, 1.65), (0, yt + 6, d / 2 + 3, 1.9), (0, y + .5, hz * .6, 1.9)


FIGURAS = (erizo, estalactita, demoledor, acorazado, rey_geoda)  # en el orden de TAMANOS


def piedra(tam):
    E = esqueleto("steinriese", tam, .1, **MEDIDAS[tam])
    c, n = E.c, E.n
    zarpas(E, 2 if n == 0 else 3)
    ropa = FIGURAS[n](E)
    c.marcas += [("mandibula", "frente", lambda i, j: 0 if j == 0 or j == 1 and i % 2 else 6 if j == 1 else None),
                 ("geoda", "frente", lambda i, j: "luz" if (i * 3 + j * 5) % 4 == 0 else "tenue")]
    c.marcas += [("punta", q, lambda i, j: "tenue") for q in ("frente", "dorso", "lado", "lado2", "arriba")]
    return acabar(E, *ropa, torso=.3 if n in (1, 2, 4) else .1, brazo=-.35 if n != 3 else -.1, cabeza=.4)
