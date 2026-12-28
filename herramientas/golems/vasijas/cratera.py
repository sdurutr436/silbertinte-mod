"""Ancho: cratera griega. Hombros anchos, pie estrecho y punos hasta el suelo."""
from figuras.acentos import mella, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa
from golems.vasijas.boca import boca
from golems.vasijas.pintura import cuarteado, esmalte, horizontal, huella, tizne


def rayos(y1, alto, paso, mats):  # triangulos que suben desde el pie, como en las crateras
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or f.n[1]: return
        u = abs((horizontal(f, P) + 60) % paso - paso / 2) / (paso / 2)
        m = (y1 - P[..., 1] < alto * (1 - u)) & (P[..., 1] < y1)
        piel[m], tono[m] = "barniz", 2
    return pon


def banda(y0, y1, mats):
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or f.n[1]: return
        m = (P[..., 1] > y0) & (P[..., 1] < y1)
        piel[m], tono[m] = "barniz", 2.4
    return pon


def dedos(E, s, x, y, n, paso, w, h, d, mat="arcilla"):
    for i in range(n): cj(E.m[s], x + (i - (n - 1) / 2) * paso, y, -1.5, w, h, d, mat)
    E.c.acentos += [zona((x + (i - (n - 1) / 2) * paso, y + 1, -d / 2 - 1.5), 1.1, -1.2, forma=(1, 1.4, 1), roto=0) for i in range(n)]


def articular(E, x, y):  # gira junto al cuerpo: al estirar el brazo no se despega
    for s in E.a: E.a[s].pivote = (s * x, y, 0)


def cratera():
    E = esqueleto("lehmling", "ancho", .1, lp=8, lx=4.5, lg=5, th=16, tw=24, td=14, sx=16.5, bg=6, bl=9, bm=12)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    articular(E, 13, yt + 3)
    bola(t, 0, yt, 0, 24, 8, 15, "lomo", 2)
    bola(t, 0, yt + 7, 0, 18, 6, 13, "panzon", 1)
    cj(t, 0, yt + 12, 0, 13, 3, 10, "cocido")
    cj(t, 0, yt + 14.5, 0, 15, 2, 12, "engobe")
    placa(E, 0, yt + 5, -8.5, "cuno")
    yl = boca(E, 13, 12)
    for s in E.a:
        x, lx, g = s * M.sx, s * M.lx, 1 if s < 0 else 0
        for y, h in ((yt - 3, 2), (yt + 4, 2)): cj(E.a[s], x, y, 0, 8, h, 5, "engobe")  # el asa hace de hombrera
        cj(E.a[s], x + s * 3, yt - 2, 0, 2, 7, 5, "engobe")
        cj(E.a[s], x - s * 1, yt - 1, 0, 6, 5, 7, "arcilla")
        cj(E.a[s], x, yt + 6, 0, 5, 6, 5, "cocido")
        cj(E.m[s], x, E.ym - 1, 0, 8, 3, 8, "correa")
        bola(E.m[s], x, E.ym + 1.5, 0, 10 + g, 9, 11 + g, "punio", 2)
        dedos(E, s, x, E.ym + 9.5, 3, 3.3, 3, 4, 7)
        cj(E.p[s], lx, yb - 1, 0, 5, 5, 6, "cocido")
        bola(E.e[s], lx, 19, -.5, 8, 5, 10, "arcilla", 1)
    c.acentos += [esmalte(yt - .5, ("lomo",), 2, .6), rayos(yt + 13, 5, 6, ("panzon",)), banda(yt + 6, yt + 7.1, ("lomo",)), cuarteado(("punio",), 7, 25), tizne(("arcilla",), yb + 1, 25),
                  huella(4, yt + 1, ("lomo",)), mella((6, yl - 2, -6), 1.7, "barro")]
    vestir(E, (0, yl - 2, 0, 1.36), (0, yt + 2, 7.7, 1.15), (0, yt - .6, 0, 1.75))
    return plegar(E, 8, 1, 3, 8.3, dentro=(0, 5, 0, 0, 0, 0), tapa=(0, 4.6, 0, .08, -.2, -.1))
