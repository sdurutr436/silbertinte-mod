"""Grande: tinaja cretense con sogas, asas y una greca pintada."""
import math
import numpy as np
from figuras.acentos import mella, raya, zona
from figuras.ruido import azar
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import cj, placa, sub, torno
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import gastado, goteo, huella, torneado

GRECA = ("####..", "#..#..", "#..#..", "#..###")


def asa(p, x, y, z, a, k=1):  # a: hacia donde mira, 0 = frente
    q = sub(p, "a", (x, y, z), (0, a, 0))
    cj(q, x, y, z - 1, 2, 1, 3, "engobe")
    cj(q, x, y + 1, z - 2, 2, 2 * k, 1, "engobe")
    cj(q, x, y + 1 + 2 * k, z - 1, 2, 1, 3, "engobe")


def teja(p, x, y, z, s, g, l, giro):  # casco de otra vasija
    q = sub(p, "t", (x, y, z), giro)
    cj(q, x, y, z, l, 2, g, "teja")
    cj(q, x + s * l * .32, y - 1, z, l * .5, 1, g - 3, "engobe")


def greca(y0, mat):
    def pon(c, f, P, tono, piel):
        if c.mat != mat or abs(f.n[1]): return
        u = np.floor(P[..., 0] if abs(f.n[2]) else P[..., 2]).astype(int)
        v = np.floor(P[..., 1] - y0).astype(int)
        for i, fila in enumerate(GRECA):
            m = (azar(u, v, 77) < .9) & (v == i) & (np.array(list(fila))[u % 6] == "#")
            piel[m] = "barniz"
        piel[(v == -2) | (v == len(GRECA) + 1)] = "barniz"
    return pon


def pitos():
    E = esqueleto("lehmling", "grande", .1, lp=7, lx=6, lg=8, th=19, tw=22, td=20, hw=10, hd=10, hz=-1, sx=13.5, bg=7, bl=8, bm=9)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    torno(t, 0, yt + 1, 0, ((2, 15, 14),), "barro")
    torno(t, 0, yt + 3, 0, ((8, 21, 19),), "greca")
    torno(t, 0, yt + 11, 0, ((4, 20, 18), (3, 16, 14), (3, 12, 11)), "barro")
    for y, w, d in ((3, 21, 19), (11, 21, 19)):
        cj(t, 0, yt + y - .5, 0, w + 1, 1, d * .72 + .6, "cordon")
        cj(t, 0, yt + y - .5, 0, w * .72 + .6, 1, d + 1, "cordon")
    for x, z, a in ((-7, -7, .75), (7, -7, -.75), (-7, 7, math.pi - .75), (7, 7, math.pi + .75), (0, 9.5, math.pi)): asa(t, x, yt + 11.5, z, a)
    brocal(t, 0, yt - 1, M.hz, 14, 2, 14, "engobe", 2)
    cj(t, 0, yt + .4, M.hz, 10, 1, 10, "hueco")
    placa(E, 0, yt + 7, -11, "cuno", 6)

    y = yt - .5
    tinta(E, y, M.hz, 9, 9, 5, 2, 1, 3, 2)
    yl = y - 4.5
    k = tapa(E, yl, M.hz)
    torno(k, 0, yl - 3, M.hz, ((1, 7, 7), (2, 11, 11)), "barro")
    torno(k, 0, yl - 1, M.hz, ((2, 14, 14),), "engobe")
    asa(k, 0, yl - 6, M.hz + 1, 0)

    for s in E.a:
        x = s * M.sx
        torno(E.a[s], x, yt + 1, 0, ((3, 8, 8), (5, 7, 7)), "barro")
        teja(E.a[s], x + s * .5, yt, 0, s, 9, 9, (0, 0, s * .2))
        teja(E.a[s], x + s * 2, yt + 3, 0, s, 8, 6, (0, 0, s * .55))
        # antebrazo: un anfora boca abajo
        torno(E.m[s], x, E.ym - 1, 0, ((2, 5, 5), (3, 8, 8)), "barro")
        torno(E.m[s], x, E.ym + 4, 0, ((4, 10, 10),), "greca")
        torno(E.m[s], x, E.ym + 8, 0, ((1, 7, 7),), "barro")
        torno(E.m[s], x, E.ym + 3.5, 0, ((1, 10.8, 10.8),), "cordon")
        for i in (-1, 0, 1): cj(E.m[s], x + i * 3, E.ym + 8.5, -2, 2, 3, 4, "barro")
        cj(E.m[s], x - s * 3.6, E.ym + 8, 1.8, 2, 3, 2, "barro")
        asa(E.m[s], x + s * 3.8, E.ym - .5, 0, -s * math.pi / 2)
        lx = s * M.lx
        torno(E.p[s], lx, yb - 2, 0, ((3, 8, 8), (3, 9, 9)), "barro")
        torno(E.e[s], lx, 24 - M.lp / 2, 0, ((2, 7, 7),), "barro")
        cj(E.e[s], lx, 22, -.6, 8, 2, 10, "barro")
    for i in range(3): cj(t, 5.3 + .5 * (i % 2), yt + 12 + i * 2.1, -9.6 + (i > 1) * 1.4, 4, 1, 1, "grapa")
    barro = ("barro", "greca", "teja")
    c.acentos += [torneado(barro), goteo(yt + 1, ("barro",)), goteo(yt + 12, ("barro",), .5), goteo(E.ym + 8, ("barro",), .6), huella(4.5, yt + 12, ("barro",)), gastado(("engobe", "cordon"), .76),
                  greca(yt + 5.5, "greca"), greca(E.ym + 4, "greca"),
                  raya((5, yt + 11, 0), (6, yt + 13, 0), (4.6, yt + 15, 0), (5.5, yt + 18, 0), cara="frente", mats=("barro",)),
                  mella((7, yt - 1, -8), 1.8, "barro"), zona((-10, yb - 4, 4), 6, -.4, "humo", ("barro",), (1, .8, 1.3)), zona((M.lx, 23, -4), 4, -.4)]
    c.sello = (5, 5, 0)
    vestir(E, (0, yl - 3, M.hz, 1.4), (0, yt + 3, 10.5, 1.45), (0, yt - .6, M.hz, 1.85))
    return plegar(E, 7, 4, 2, 6, dentro=(0, 5.2, 0, 0, 0, 0), tapa=(0, 5.4, 0, 0, 0, 0))
