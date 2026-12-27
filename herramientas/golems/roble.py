import math
from figuras.acentos import nudo
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.hojas import ESCAMA, GIROS, LOBULOS, corola, hoja, vueltas
from golems.partes import R, cj, placa, tubo
from golems.rostro import rostro

MEDIDAS = {
    "diminuto": dict(lp=4, th=4, tw=7, td=6, lx=2.5, lg=3, hw=6, hh=5, hd=6, hz=-.5, sx=5.5, bg=2, bl=2, bm=2),
    "pequeno": dict(lp=10, th=10, tw=9, td=6, lx=2.75, lg=4, hw=6, hh=6, hd=6, hz=-1, sx=6.25, bg=3, bl=5, bm=5),
    "ancho": dict(lp=8, th=14, tw=18, td=9, lx=5.5, lg=6, hw=8, hh=6, hd=7, hz=-2.5, sx=12, bg=5, bl=6, bm=8),
    "grande": dict(lp=8, th=15, tw=20, td=14, lx=6.5, lg=7, hw=10, hh=8, hd=9, hz=-5.5, sx=13, bg=6, bl=7, bm=8),
    "coloso": dict(lp=15, th=20, tw=28, td=16, lx=8, lg=9, hw=11, hh=10, hd=10, hz=-8, sx=18.5, bg=8, bl=11, bm=11)}
MATAS = (("hojon", "hojon2"), ("hojon2", "hojon"), ("pina", "pina"), ("hojon", "hojon"), ("hojon2", "hojon"))  # las hojas de cada tamano


def latigo(m, x, y, z, g, l, n, curva):
    for i in range(n):
        m = m.hija(f"latigo_{i}", (x, y, z), curva[i])
        a = max(1, R(g * (1 - .16 * i)))
        cj(m, x, y - .5, z, a, l + 1, a, "liana")
        if i % 2: hoja(m, x, y + l * .5, z - a / 2, a + 2, l * .7, (-.9, 0, 0), "hojon")
        y += l
    cj(m, x, y - .5, z, max(1, a - 1), l * .6, max(1, a - 1), "espina")


def garras(p, x, y, z, ancho, n, g, l, rx):
    for i in range(n):
        u = x + (i - (n - 1) / 2) * ancho / max(1, n - 1)
        q = p.hija(f"{p.nombre}_g{i}", (u, y, z), (rx, 0, 0))
        cj(q, u, y - .5, z, g, l, g, "espina")
        cj(q, u, y + l - 1, z, max(1, g - 1), l * .8, max(1, g - 1), "espina", (rx * -1.6 - .25, 0, 0), (u, y + l - 1, z))


def campana(E, s, mats, abre=.24):
    M, n, x = E.M, E.n, s * E.M.lx
    p, e, l = E.p[s], E.e[s], M.lp / 2
    cj(p, x, E.yb - 1, 0, M.lg, l + 1, M.lg, "eiche")
    cj(e, x, 24 - l - .5, 0, M.lg - 1, l, M.lg - 1, "eiche")
    corola(e, x, 24 - l - 1.5, 0, M.lg * .45, M.lg * .95 + 1, l + .5, GIROS, abre, mats)
    if n > 1: corola(p, x, E.yb + .5, 0, M.lg * .5, M.lg * .8, l * .8, GIROS[:3], abre * .8, mats[::-1])
    a = 1 + (n > 0) + (n > 2) + (n > 3)
    cj(e, x, 24 - a, -M.lg * .15, M.lg + 1, a, M.lg + 2, "eiche")
    for i in range(3 if n else 2):
        cj(e, x + (i - (1 if n else .5)) * (M.lg - .5) / (2 if n else 1.5), 24 - max(1, a - 1), -M.lg * .65 - 1, max(1, a - 1), max(1, a - 1), a + 1, "espina")


def seta(E):
    t, b, M, yt, mats = E.t, E.b, E.M, E.yt, E.mats
    w, h, d, f, hw, hh, hd, hz = M.tw, M.th, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    cj(t, 0, yt, 0, w, h, d, "eiche")
    corola(t, 0, yt + .5, 0, 3.2, 4, 3.5, (.9, -.9, 2.2, -2.2), .5, mats)
    placa(E, 0, yt + 2.3, f - .9, "marca")
    cj(b, 0, yt - hh, hz, hw, hh, hd, "cara_seta")
    rostro(E, "cara_seta", hw, hh, False)
    y = yt - hh
    q = b.hija("copa", (0, y, hz), (-.1, 0, .06))
    tubo(q, 0, y - 2.5, hz, 14, 3, "seta")
    tubo(q, 0, y - 4.5, hz, 10, 2, "seta")
    tubo(q, 0, y + .5, hz, 11, 1, "seta_pie")
    for x, yy, z in ((-4, -3, -4), (3.5, -3.2, -3), (0, -5.1, 1), (4, -3.2, 4), (-4.5, -3, 3)): cj(q, x, y + yy, hz + z, 2, 1, 2, "seta_pie")
    for s in E.a:
        x = s * M.sx
        cj(E.a[s], x, yt, 0, 2, 3, 2, "liana")
        cj(E.m[s], x, E.ym - .5, 0, 5, 4, 5, "espora")
        cj(E.m[s], x, E.ym - 1, 0, 3, 5, 3, "espora")
    return (0, y - 4.2, hz, 1.05), (0, yt + 1, d / 2 + .4, .7), (0, yt - .3, hz * .5, .75)


def flor_carnivora(E):
    t, b, M, yt, yb, mats = E.t, E.b, E.M, E.yt, E.yb, E.mats
    w, d, f, hw, hh, hd, hz = M.tw, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    cj(t, 0, yb - 4, 0, w - 4, 4, d - 2, "liana")
    cj(t, 0, yt + 3, 0, w - 2, 4, d - 1, "eiche")
    cj(t, 0, yt, 0, w, 4, d, "eiche")
    for s in (-1, 1): hoja(t, s * 3.4, yt + .3, f - .4, 5, 8, (-.05, 0, s * .32), "hojon2")
    corola(t, 0, yb - 2, 0, 2.2, 5, 5, GIROS, .42, mats)
    placa(E, 0, yt + 4.5, f - 1.7, "marca")
    corola(t, 0, yt + .5, 0, 3.5, 5, 5, (math.pi / 2, -math.pi / 2), 1.15, "hojon")
    cj(b, 0, yt - 3.5, 0, 2, 4, 2, "liana")
    y = yt - 3
    cj(b, 0, y - hh, hz, hw, hh, hd, "cara_planta")
    cj(b, 0, y - 1, hz - 1, 4, 2, 5, "morro")
    rostro(E, "cara_planta", hw, hh)
    corola(b, 0, y + 1, hz, 2.5, 6, 5, (1.35, -1.35), 1.0, "hojon2")
    q = b.hija("copa", (0, y - 2, hz + 1))
    corola(q, 0, y - 1.5, hz + 1, 3.4, 6, 10, (math.pi, 2.1, -2.1), 2.75, "petalo")
    corola(q, 0, y - 1.5, hz + 1.2, 4.1, 6, 8, (2.6, -2.6, 1.6, -1.6), 2.5, "hojon")
    for x in (-1, 1): cj(q, x * 1.2, y - hh - 4, hz + .5, 1, 4, 1, "savia", (.25, 0, x * .3), (x * 1.2, y - hh, hz + .5))
    x = -M.sx
    cj(E.a[-1], x, yt, 0, 3, M.bl + 1, 3, "eiche")
    m = E.m[-1]
    cj(m, x, E.ym - .5, 0, 2, 4, 2, "liana")
    corola(m, x, E.ym, 0, 1.2, 3, 3, GIROS, .6, "hojon")
    k = m.hija("cepo", (x, E.ym + 3, 0), (-1.1, 0, 0))
    cj(k, x, E.ym + 2, 0, 3, 2, 3, "hojon2")
    for nombre, z in (("cepo_a", -1), ("cepo_b", 1)):
        q = k.hija(nombre, (x, E.ym + 3, z * .5), (z * .5, 0, 0))
        cj(q, x, E.ym + 3, z, 7, 7, 1, "hojon")
        cj(q, x, E.ym + 3.5, z * .4, 5, 6, 1, "petalo")
        for i in range(4): cj(q, x + (i - 1.5) * 1.8, E.ym + 9.5, z * .8, 1, 3, 1, "espina", (-z * .5, 0, 0))
    x = M.sx
    cj(E.a[1], x, yt, 0, 3, M.bl + 1, 3, "eiche")
    corola(E.a[1], x, yt + 2, 0, 1.4, 3, 4, GIROS, .35, "hojon")
    latigo(E.m[1], x, E.ym - .5, 0, 3, 4, 4, ((.1, 0, -.15), (-.5, 0, -.2), (-.9, 0, .1), (-.9, 0, .3)))
    return (0, y - hh + .3, hz, .9), (0, yt + 1.5, d / 2 + .6, .95), (0, y + .7, hz * .5, .7)


def pina(E):
    t, b, M, yt, yb = E.t, E.b, E.M, E.yt, E.yb
    w, h, d, f, hw, hh, hd, hz = M.tw, M.th, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    cj(t, 0, yb - 5, 0, w * .55, 6, d - 2, "liana")
    cj(t, 0, yt + 4, 0, w * .8, h - 8, d - 1, "eiche")
    cj(t, 0, yt, 0, w, 7, d, "eiche")
    for fila, (y, l, abre) in enumerate(((yb - 4, 6, .4), (yt + 6, 6, .3), (yt + 2, 6, .3))):
        for i in range(-2, 3 + fila % 2):
            u = (i - .5 * (fila % 2)) * w * .2
            if fila == 2 and abs(u) < 2: continue
            hoja(t, u, y, f - .2 + abs(u) * .12, w * .24, l, (-abre, 0, 0), "pina", ESCAMA)
            hoja(t, u, y, -f + .2, w * .24, l + 1, (abre, 0, 0), "pina", ESCAMA)
    placa(E, 0, yt + h * .45, f - 2.6, "marca")
    y = yt - 1
    cj(b, 0, y - hh, hz, hw, hh, hd, "cara_planta")
    rostro(E, "cara_planta", hw, hh)
    cj(b, 0, y - 1.5, hz - 1, hw - 3, 3, hd, "morro")
    q = b.hija("copa", (0, y - hh, hz + 1))
    corola(q, 0, y - hh + 1, hz + .5, 4.2, 6, 7, vueltas(6, math.pi / 6), 2.7, ("hojon", "hojon2"))
    corola(q, 0, y - hh + 1, hz + .5, 2.2, 5, 8, vueltas(4, .6), 2.95, "savia_hoja")
    for s in E.a:
        x = s * M.sx
        cj(E.a[s], x, yt, 0, M.bg, M.bl + 1, M.bg, "eiche")
        lados = [-s * q for q in (math.pi / 2, math.pi / 2 - 1, math.pi / 2 + 1)]
        corola(E.a[s], x, yt + 1, 0, 1, 7, 9, lados, 1.2, "hojon2")
        corola(E.a[s], x, yt - .5, 0, 1, 6, 7, lados, 1.75, "hojon")
        largo = M.bm + (2 if s < 0 else 0)
        tubo(E.m[s], x, E.ym - .5, 0, 6, largo, "pina")
        for i in range(3):
            corola(E.m[s], x, E.ym - 1 + i * largo * .3, 0, 2.6 - .3 * (i == 2), 4.5, 4.5, vueltas(6, .52 * (i % 2)), .5, "pina", ESCAMA)
        cj(E.m[s], x, E.ym - .5 + largo, 0, 3, 2, 3, "savia")
    return (0, y - hh - 1.2, hz, 1.2), (0, yt + 1.5, -f + 2, 1.35), (0, y + .5, hz * .8, 1.2)


def canon(E):
    t, b, M, yt, yb, mats = E.t, E.b, E.M, E.yt, E.yb, E.mats
    w, h, f, hw, hh, hd, hz = M.tw, M.th, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    tubo(t, 0, yt, 0, w, h - 4, "eiche")
    tubo(t, 0, yb - 5, 0, w * .7, 6, "liana")
    tubo(t, 0, yt - .6, 0, w * .8, 1, "tocon")
    for s in (-1, 1): hoja(t, s * w * .2, yt + 2, f - 3.2, w * .42, h * .75, (-.04, 0, s * .3), "hojon2", LOBULOS)
    for a in (.8, -.8): cj(t, 0, yt - .5, f - 2.6, 2, h + 1, 2, "liana", (0, 0, a))
    placa(E, 0, yt + h * .55, f - 5, "marca")
    corola(t, 0, yb - 3, 0, w * .33, 7, 7, vueltas(6), .45, mats, LOBULOS)
    for x, l in ((-4.5, 12), (4.5, 12), (0, 15)): hoja(t, x, yt + 1 - (x == 0), -f + 1.6 + .8 * (x == 0), 9, l, (.14, 0, -x * .02), "hojon" if x == 0 else "hojon2", LOBULOS)
    y = yt + 1
    tubo(b, 0, y - hh, hz, hw + 1, hh - 1, "eiche")
    cj(b, 0, y - hh + 1, hz - 1.2, hw - 2, hh - 1, hd - 1, "cara_roble")
    tubo(b, 0, y - hh - .5, hz, hw - 1, 1, "tocon")
    rostro(E, "cara_roble", hw - 2, hh - 1, alto=.5)
    cj(b, 0, y - 1, hz - 1.5, hw - 4, 3, hd - 2, "eiche")
    for s in (-1, 1): cj(b, s * 2.6, y - hh + .5, hz - hd / 2 - 1.5, 5, 2, 2, "eiche", (0, 0, s * .28))
    q = b.hija("copa", (1, y - hh, hz + 1))
    cj(q, 1, y - hh - 4, hz + 1, 1, 4, 1, "liana")
    for a in (1.2, -1.6): hoja(q, 1, y - hh - 3.5, hz + 1, 4, 5, (-2.1, a, 0), "hojon")
    for s, lado_ in ((-1, "der"), (1, "izq")):
        x = s * (w / 2 + .5)
        k = t.hija(f"canon_{lado_}", (x, yt - 2, 3), (.06, -s * .04, 0))
        tubo(k, x, yt - 3, -11, 10, 19, "eiche", "z")
        tubo(k, x, yt - 3, -11.6, 8, 1, "tocon", "z")
        cj(k, x, yt - 5.5, -12, 5, 5, 1, "boca")
        for z in (-7, 3): tubo(k, x, yt - 3, z, 11, 2, "liana", "z")
        corola(k, x, yt - 7, 4, 1, 6, 6, (-s * 1.2, math.pi), 1.9, "hojon", LOBULOS)
    for s in E.a:
        x, g = s * M.sx, M.bg
        cj(E.a[s], x, yt + 3, 0, g, M.bl, g, "eiche")
        cj(E.m[s], x, E.ym, 0, g + 1, M.bm - 1, g + 1, "liana")
        corola(E.m[s], x, E.ym - 1, 0, g * .5, 6, 6, GIROS, .4, mats, LOBULOS)
        cj(E.m[s], x, E.ym + M.bm - 3, -.5, g + 3, 5, g + 3, "eiche")
        garras(E.m[s], x, E.ym + M.bm + 1, -g * .5 - 1, g, 3, 2, 3, -.2)
    return (0, y - hh - .3, hz, 1.45), (0, yt + 3, -f + 3, 1.5), (0, y - .5, hz, 1.6)


def senor_del_roble(E):
    t, b, M, yt, yb, mats = E.t, E.b, E.M, E.yt, E.yb, E.mats
    w, h, d, f, hw, hh, hd, hz = M.tw, M.th, M.td, -M.td / 2, M.hw, M.hh, M.hd, M.hz
    cj(t, 0, yb - 7, 0, w * .5, 8, d - 4, "liana")
    cj(t, 0, yt + 7, 0, w * .72, h - 12, d - 1, "eiche")
    cj(t, 0, yt, 1, w, 11, d + 1, "eiche")
    for s in (-1, 1):
        hoja(t, s * 9.5, yt + 2, f - 1, 11, 13, (-.05, 0, s * .12), "hojon2", LOBULOS, 2)
        for i in range(3): cj(t, s * (4 + i * .5), yb - 8 + i * 2.6, f + 1.5, 6 - i, 2, 3, "liana", (0, 0, s * .35))
    placa(E, 0, yt + h * .72, f - 1.5, "marca", 6)
    corola(t, 0, yb - 3, 0, 6.5, 9, 11, vueltas(8), .42, mats, LOBULOS)
    for s in (-1, 1):
        x = s * w * .52
        cj(t, x, yt - 4, 1, 13, 7, 15, "melena", (0, 0, s * .22))
        corola(t, x, yt, 1, 5, 8, 10, [-s * q for q in (math.pi / 2, .7, 2.4)], 1.45, "hojon", LOBULOS)
        corola(t, x, yt - 2.5, 1, 3, 7, 9, [-s * q for q in (math.pi / 2, .5, 2.6)], 2.0, "hojon2", LOBULOS)
    y = yt + 4
    cj(b, 0, y - hh, hz, hw, hh, hd, "cara_roble")
    rostro(E, "cara_roble", hw, hh)
    for s in (-1, 1): cj(b, s * 2.9, y - hh * .78, hz - hd / 2 - 1, 5, 2, 2, "eiche", (0, 0, s * .3))
    cj(b, 0, y - hh * .5, hz - hd / 2 - 1.2, 2, 4, 2, "eiche")
    q = b.hija("barba", (0, y - 3, hz - hd / 2 + .5))
    for i, (x, l) in enumerate(((-4, 4), (4, 4), (-2, 6), (2, 6), (0, 8))): hoja(q, x, y - 3 - .3 * i, hz - hd / 2 - .4 - .5 * (i > 1) - .5 * (i > 3), 5, l, (-.18, 0, x * .05), "savia_hoja" if i == 4 else "hojon")
    q = b.hija("copa", (0, y - hh, hz))
    cj(q, 0, y - hh - 1.5, hz, hw + 2, 3, hd + 2, "eiche")
    for i, a in enumerate(vueltas(7, .45)):
        l = 6 + 3 * (i % 2)
        u, v = -math.sin(a) * hw * .5, -math.cos(a) * hd * .5
        cj(q, u, y - hh - 1 - l, hz + v, 2, l, 2, "eiche", (math.cos(a) * .22, 0, -math.sin(a) * .22), (u, y - hh - 1, hz + v))
    for a in (.9, -.9, 2.4): corola(q, 0, y - hh, hz, 6, 5, 6, (a,), 2.2, "hojon", LOBULOS)
    x, g = -M.sx, M.bg
    cj(E.a[-1], x, yt + 2, 0, g, M.bl - 1, g, "eiche")
    m = E.m[-1]
    cj(m, x, E.ym - 1, 0, g - 2, 5, g - 2, "liana")
    corola(m, x, E.ym, 0, 3.5, 8, 8, vueltas(5, .3), .55, mats, LOBULOS)
    for ancho, y0, l in ((9, 3, 11), (12, 4.5, 8), (13, 6, 5)): cj(m, x, E.ym + y0, 0, ancho, l, ancho, "capullo")
    garras(m, x, E.ym + 12.5, -4.5, 8, 3, 3, 5, -.25)
    garras(m.hija("pulgar", (x + 5, E.ym + 9, 2)), x + 5, E.ym + 12, 3, 0, 1, 3, 4, .2)
    x = -x
    cj(E.a[1], x, yt + 2, 0, g, M.bl - 1, g, "eiche")
    corola(E.a[1], x, yt + 5, 0, 3.8, 7, 8, GIROS, .35, mats, LOBULOS)
    cj(E.m[1], x, E.ym - 1, 0, g - 1, 7, g - 1, "liana")
    corola(E.m[1], x, E.ym + 1, 0, 3, 6, 6, vueltas(5), .7, "hojon", LOBULOS)
    latigo(E.m[1], x, E.ym + 5, 0, 6, 8, 5, ((-.35, 0, -.2), (-.6, 0, -.35), (-.75, 0, .1), (-.8, 0, .5), (-.7, 0, .5)))
    for i, (x, l) in enumerate(((-8, 20), (8, 21), (-1, 24))):
        hoja(t.hija(f"liana_{i}", (x, yt + 1, -f + 2 + .8 * (i == 2))), x, yt + 1, -f + 2 + .8 * (i == 2), 13, l, (.16, 0, -x * .012), ("hojon2", "hojon2", "hojon")[i], LOBULOS)
    return (0, y - hh - 1.2, hz, 1.7), (0, yt + 2, -f + 3.6, 2), (0, y - .5, hz * .7, 1.75)


FIGURAS = (seta, flor_carnivora, pina, canon, senor_del_roble)  # en el orden de TAMANOS


def roble(tam):
    E = esqueleto("eichenriese", tam, .12, **MEDIDAS[tam])
    c, M, n = E.c, E.M, E.n
    E.mats = MATAS[n]
    for s in E.p: campana(E, s, E.mats, (.2, .2, .24, .24, .26)[n])
    ropa = FIGURAS[n](E)
    c.marcas.append(("boca", "frente", lambda i, j: "luz" if n == 3 else None))
    if n > 1: c.acentos += [nudo((M.lx, E.yb + M.lp * .2, -M.lg / 2), "frente", M.lg * .26, M.lg * .3), nudo((-M.sx, E.yt + M.bl * .6, -M.bg / 2), "frente", M.bg * .28, M.bg * .34)]
    barba = {"barba": (0, 0, 0, -.35, 0, 0)} if n == 4 else {}
    return acabar(E, *ropa, torso=.3 if n else .15, cabeza=.45, brazo=-.35, copa=(0, 0, 0, .12, 0, 0), **barba)
