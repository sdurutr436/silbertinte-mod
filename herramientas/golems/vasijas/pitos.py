"""Grande: tinaja redonda atada con sogas, de brazos finos y puños enormes con una greca."""
import math
import numpy as np
from figuras.acentos import mella, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa, sub
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import cuarteado, esmalte, horizontal, sogas, tizne

GRECA = ("######", "#....#", "#.##.#", "#.#..#", "..####")


def asa(p, x, y, z, a, k=1):  # a: hacia donde mira, 0 = frente
    q = sub(p, "a", (x, y, z), (0, a, 0))
    cj(q, x, y, z - 1, 3, 1, 3, "engobe")
    cj(q, x, y + 1, z - 2, 3, 2 * k, 1, "engobe")
    cj(q, x, y + 1 + 2 * k, z - 1, 3, 1, 3, "engobe")


def greca(y0, mats):
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or f.n[1]: return
        u, v = np.floor(horizontal(f, P) + 60).astype(int), np.floor(P[..., 1] - y0).astype(int)
        franja = (v >= -1) & (v <= len(GRECA))
        piel[franja], tono[franja] = "engobe", 2.6
        for i, fila in enumerate(GRECA):
            m = (v == i) & (np.array(list(fila))[u % 6] == "#")
            piel[m], tono[m] = "barniz", 2
    return pon


def pitos():
    E = esqueleto("lehmling", "grande", .1, lp=8, lx=6.5, lg=8, th=20, tw=24, td=21, hw=10, hd=10, hz=-1, sx=17.5, bg=6, bl=9, bm=11)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    cj(t, 0, yt, 0, 16, 2, 14, "arcilla")
    bola(t, 0, yt + 1, 0, 24, 16, 21, "panzon", 3)
    cj(t, 0, yt + 16, 0, 16, 4, 14, "cocido")
    for s in (-1, 1): asa(t, s * 8, yt - 1.5, 1, -s * math.pi / 2)
    brocal(t, 0, yt - 1.5, M.hz, 13, 2, 13, "engobe", 2)
    cj(t, 0, yt - .4, M.hz, 9, 1, 9, "hueco")
    placa(E, 0, yt + 9, -11.5, "cuno", 6)

    y = yt - 1
    tinta(E, y, M.hz, 9, 9, 5, 2, 1, 3, 2)
    yl = y - 4.5
    k = tapa(E, yl, M.hz)
    cj(k, 0, yl - 1, M.hz, 14, 2, 14, "engobe")
    bola(k, 0, yl - 5, M.hz, 12, 5, 12, "arcilla", 2)
    cj(k, 1.5, yl - 7, M.hz + 1, 6, 3, 6, "arcilla")  # pico roto, ladeado
    cj(k, 2.5, yl - 9, M.hz + 1.5, 3, 3, 3, "engobe")

    for s in E.a:
        x = s * M.sx
        cj(E.a[s], x - s * 3, yt + 3, 0, 8, 6, 7, "cocido")
        cj(E.a[s], x, yt + 6, 0, 6, 5, 6, "cocido")
        g = 1 if s < 0 else 0  # el derecho pesa mas
        cj(E.m[s], x, E.ym - 1, 0, 10, 3, 10, "arcilla")
        bola(E.m[s], x, E.ym + 1, 0, 13 + g, 11 + g, 14 + g, "punio", 2)
        for i in (-1, 0, 1): cj(E.m[s], x + i * 3.9, E.ym + 10 + g, -1.5, 3, 5, 8, "arcilla")
        cj(E.m[s], x - s * 5, E.ym + 8, -5, 3, 5, 4, "arcilla")
        lx = s * M.lx
        cj(E.p[s], lx, yb - 2, 0, 7, 4, 7, "cocido")
        bola(E.e[s], lx, 16, -1, 11, 8, 13, "arcilla", 2)
    c.acentos += [tizne(("arcilla",), yb - 3, 25), cuarteado(("arcilla",), 7, 25, yt + 17), esmalte(yt + .5, ("panzon",), 2), sogas(yt + 9, ("panzon",)),
                  greca(E.ym + 4, ("punio",)), mella((6, yl - 1, -7), 2, "barro"),
                  *(zona((s * M.sx + i * 1.9, E.ym + 11, -6), 1.3, -1.3, forma=(1, 1.6, 1), roto=0) for s in E.a for i in (-1, 1))]
    c.sello = (5, 5, 0)
    vestir(E, (0, yl - 3, M.hz, 1.4), (0, yt + 3, 11.5, 1.45), (0, yt - .6, M.hz, 1.85))
    return plegar(E, 8, 4.5, 5, 7, dentro=(0, 5.2, 0, 0, 0, 0), tapa=(0, 5.2, 0, 0, 0, 0))
