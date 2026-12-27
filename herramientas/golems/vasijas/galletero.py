import numpy as np
from figuras.acentos import mella, zona
from figuras.cuerpo import LADOS, lado
from figuras.ruido import azar
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import R, cj, placa
from golems.vasijas.boca import brocal, tapa, tinta


def galletero():
    E = esqueleto("lehmling", "diminuto", .12, tw=10, th=7, td=10, hw=8, hd=8, hh=6)
    c, M, t, b, yt, yb = E.c, E.M, E.t, E.b, E.yt, E.yb
    w, h, d, hw, hd = M.tw, M.th, M.td, M.hw, M.hd
    cj(t, 0, yt - .5, 0, w - 4, 2, d - 3, "engobe")
    cj(t, 0, yt + 1, 0, w, h - 3, d, "barro")
    cj(t, 0, yb - 2.25, 0, w - 3, 2, d - 3, "barro")
    placa(E, 0, yt + h * .5, -d / 2 - .75, "cuno")
    brocal(b, 0, yt - 2, 0, hw, 2, hd, "labio")
    tinta(E, yt - 2, 0, hw - 2, hd - 2, 2, ojo=0)
    yl = yt - 3.5
    k = tapa(E, yl, 0)
    cj(k, 0, yl - 1, 0, hw + 1, 1, hd + 1, "engobe")
    cj(k, 0, yl - 2, 0, hw - 2, 1, hd - 2, "barro")
    cj(k, 0, yl - 4, 0, 2, 2, 2, "barro")
    for _, s in LADOS:
        t.caja(lado(s, hw / 2 - .25, 2), yt - 1.5, -1, 2, 1, 2, "barro")
        t.caja(lado(s, hw / 2 + .75, 1), yt - 1.25, -1, 1, R(3.5), 2, "barro")
        cj(E.a[s], s * M.sx, yt + 1, 0, M.bg, M.bl, M.bg, "barro")
        cj(E.m[s], s * M.sx, E.ym - .5, 0, M.bg - 1, M.bm, M.bg - 1, "barro")
        f = M.bg + (2 if s < 0 else 1)
        ym = E.ym + M.bm - f * .6
        cj(E.m[s], s * M.sx, ym, -.5, f, f, f, "barro")
        for i in range(2): cj(E.m[s], s * M.sx + (i - .5) * f * .42, ym + f - .5, -1, f * .36, f * .4, f * .5, "barro")
        c.acentos += [zona((s * M.sx + s * i, ym + f * .45, -.5 - f / 2), 1.1, -1, forma=(1, 1.4, 1), roto=0) for i in ((-1, 1) if f > 3 else (0,))]
        cj(E.p[s], s * M.lx, yb - 1, 0, M.lg - 1, M.lp / 2 + 1, M.lg - 1, "barro")
        cj(E.e[s], s * M.lx, 24 - M.lp / 2, 0, M.lg - 1, M.lp / 2 - 1, M.lg - 1, "barro")
        cj(E.e[s], s * M.lx, 22, -1, M.lg + 1, 2, M.lg + 2, "barro")

    def esmalte(q, f, P, tono, piel):
        x, y, z = P[..., 0], P[..., 1], P[..., 2]
        if q.mat == "labio":
            fila = np.arange(f.h)[:, None] * np.ones((1, f.w))
            piel[(fila < 1) | (fila < 2) & (np.floor(x + z) % 5 == 1)] = "engobe"
            return
        if q.mat != "barro" or q.w != w: return
        lz = abs(z) - d / 2 >= abs(x) - w / 2
        cae = np.array([1, 1, 2, 1, 1, 3, 1, 1, 6, 1, 1, 1])[(azar(np.floor(np.where(lz, x, z)), np.where(lz, z > 0, 2 + (x > 0))) * 11.9).astype(int)] * max(.6, h / 10)
        dd = np.clip(np.maximum(abs(x) - w / 2 + 2, abs(z) - d / 2 + 2), 0, 2) + np.maximum(0, y - yt - 1.75)
        m = dd < cae
        piel[m] = "engobe"
        tono[m & (dd >= cae - 1) & (cae > 2)] += 1
        tono[(dd >= cae) & (dd < cae + 1) & (cae > 2)] -= .9
    c.acentos += [esmalte, zona((-w / 2, yb - 2, d * .2), h * .45, -.3, "humo", ("barro", "costado", "barriga"), (1, .8, 1.3)),
                  zona((M.lx, 23, -3), M.lg * .8, -.2, "humo", ("barro",)), mella((hw / 2 + .5, yl - .5, -hd / 2), 1.6, "barro")]
    return acabar(E, (0, yl - 2, 0, (hw + 1) / 9), (0, yt + 2.5, d / 2, min(w * .8 / 8, h / 11)), (0, yt - .2, 0, (hw + 1.5) / 8),
                  dentro=(0, 1.5, 0, 0, 0, 0), tapa=(0, 1.7, 0, .06, 0, -.10))
