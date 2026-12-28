"""El acabado del barro: torno, engobe que chorrea, desgaste y manos del alfarero."""
import numpy as np
from figuras.ruido import azar, ondas

CAE = np.array([1, 1, 2, 1, 1, 3, 1, 1, 6, 1, 2, 1])
MANO = {(2, 1), (4, 0), (4, 1), (6, 1), (2, 2), (4, 2), (6, 2), (2, 3), (3, 3), (4, 3), (5, 3), (6, 3), (3, 4), (4, 4), (5, 4), (7, 3), (3, 5), (4, 5)}


def torneado(mats, fuerza=.95, grano=1.5):  # vetas anchas y rotas, a lo largo de la vuelta
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        v = ondas(P * (.38, 1, .38), grano, 71)
        tono[v > .62] += fuerza
        tono[v < .36] -= fuerza
    return pon


def goteo(y0, mats, largo=1.):  # engobe que cae desde y0
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        y = P[..., 1] - y0
        if f.n[1]:
            if f.n[1] < 0: piel[abs(y) < 1.2] = "engobe"
            return
        u = np.floor(P[..., 0] if abs(f.n[2]) else P[..., 2])
        cae = CAE[(azar(u, 40 + 3 * f.n[0] + f.n[2], int(y0)) * (len(CAE) - .1)).astype(int)] * largo
        m = (y > -1) & (y < cae)
        piel[m] = "engobe"
        tono[m & (y >= cae - 1) & (cae > 2)] += 1
        tono[(y >= cae) & (y < cae + 1) & (cae > 2)] -= .9
    return pon


def gastado(mats, cuanto=.66):  # el engobe salta y deja ver el barro
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        v = ondas(P * (.6, 1, .6), 2.1, 83)
        piel[v > cuanto] = "barro"
        tono[(v > cuanto - .07) & (v <= cuanto)] += .8
        tono[v < .3] -= .8
    return pon


def huella(x, y, mats):  # la mano de quien lo modelo, en la espalda
    def pon(c, f, P, tono, piel):
        if f.nombre != "dorso" or c.mat not in mats: return
        i, j = np.floor(x - P[..., 0]).astype(int), np.floor(P[..., 1] - y).astype(int)
        for a, b in MANO:
            tono[(i == a) & (j == b)] -= 1.7
            if (a, b + 1) not in MANO and b > 3: tono[(i == a) & (j == b + 1)] += .8
    return pon


def tizne(mats, desde, hasta):  # ennegrecido por el fuego, de desde hacia abajo
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        k = (P[..., 1] - desde) / (hasta - desde) + (ondas(P * (.5, 1, .5), 2.6, 91) - .5) * 1.1
        piel[(k > .55) & (piel != "engobe")] = "cocido"
        tono[k > 1.05] -= .7
    return pon
