"""Ancho, por sorpresa: jarra de barril chipriota, tumbada, con cinchas y circulos concentricos."""
import numpy as np
from figuras.acentos import mella
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa
from golems.vasijas.boca import boca
from golems.vasijas.brazos import articular, dedos
from golems.vasijas.pintura import cuarteado, esmalte, huella, tizne


def circulos(cx, cy, r, mats):  # concentricos, pintados en oscuro
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or abs(f.n[2]) < .5: return
        for s in (-1, 1):
            d = np.hypot(P[..., 0] - s * cx, P[..., 1] - cy)
            m = (d < r) & (np.floor(d / 1.4) % 2 == 0)
            piel[m], tono[m] = "barniz", 2
            piel[(d < r) & ~m] = "engobe"
    return pon


def barril():
    E = esqueleto("lehmling", "ancho", .06, lp=9, lx=5.5, lg=7, th=14, tw=30, td=15, sx=18.5, bg=6, bl=8, bm=8)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    articular(E, 15.5, yt + 6)
    cj(t, 0, yt - .5, 0, 13, 3, 11, "arcilla")
    bola(t, 0, yt + 1, 0, 11, 14, 16, "lomo", 2)
    bola(t, 0, yt + 2, 0, 30, 12, 14, "panzon", 2)
    for s in (-1, 1):
        bola(t, s * 4.8, yt + .5, 0, 2, 15, 17, "correa", 1)
        cj(t, s * 14.5, yt + 5, 0, 3, 6, 6, "engobe")
    placa(E, 0, yt + 7.5, -9, "cuno")
    yl = boca(E, 12, 11)
    for s in E.a:
        x, lx, g = s * M.sx, s * M.lx, 1 if s < 0 else 0
        bola(E.a[s], x, yt + 3, 0, 6, 6, 8, "arcilla", 1)
        cj(E.a[s], x, yt + 8, 0, 4, 4, 5, "cocido")
        cj(E.m[s], x, E.ym - 1, 0, 7, 2, 8, "engobe")
        bola(E.m[s], x, E.ym + 1, 0, 10 + g, 8 + g, 11 + g, "punio", 2)
        dedos(E, s, x, E.ym + 8 + g, 3, 3.3, 3, 3, 7)
        cj(E.p[s], lx, yb - 2, 0, 6, 5, 7, "cocido")
        bola(E.e[s], lx, 17.5, -.5, 9, 7, 11, "arcilla", 2)
    c.acentos += [esmalte(yt + 1.5, ("lomo",), 2), circulos(9.9, yt + 8, 5.3, ("panzon",)), cuarteado(("punio",), 7, 25), tizne(("arcilla",), yb + 1, 25), huella(4, yt + 5, ("lomo",)),
                  mella((5.5, yl - 2, -5), 1.7, "barro")]
    vestir(E, (0, yl - 2, 0, 1.25), (0, yt + 3, 8.6, 1.1), (0, yt - 1.1, 0, 1.65))
    return plegar(E, 9, 2, 2, 5.3, dentro=(0, 5, 0, 0, 0, 0), tapa=(0, 4.6, 0, .08, -.2, -.1))
