"""El acabado del barro en grande: esmalte que chorrea, barro cuarteado, hollin y manos del alfarero."""
import numpy as np
from figuras.ruido import azar, ondas

CAE = np.array([1, 2, 5, 2, 7, 1, 2, 4, 9, 2, 1, 6])
MANO = {(2, 1), (4, 0), (4, 1), (6, 1), (2, 2), (4, 2), (6, 2), (2, 3), (3, 3), (4, 3), (5, 3), (6, 3), (3, 4), (4, 4), (5, 4), (7, 3), (3, 5), (4, 5)}


def horizontal(f, P): return P[..., 0] if abs(f.n[2]) > .5 else P[..., 2]


def esmalte(y0, mats, paso=2, largo=1.):  # cae desde y0 en chorros de paso pixeles
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        y = P[..., 1] - y0
        if c.y < y0 - 1.5: return
        if f.n[1]:
            if f.n[1] < 0: piel[y < 2] = "engobe"
            return
        u = np.floor(horizontal(f, P) / paso)
        cae = np.round(CAE[(azar(u, 40 + 3 * f.n[0] + f.n[2], int(y0)) * (len(CAE) - .1)).astype(int)] * largo)
        m = y < cae
        piel[m] = "engobe"
        tono[m & (y >= cae - 1) & (cae > 3)] += 1.2
        tono[(y >= cae) & (y < cae + 1)] -= 1.3
    return pon


def cuarteado(mats, celda, hasta, desde=-99):  # placas de barro seco entre dos alturas
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or min(f.w, f.h) < 4: return
        q = P / celda + 50
        cerca, segunda, quien = np.full(P.shape[:-1], 9.), np.full(P.shape[:-1], 9.), np.zeros(P.shape[:-1])
        for a, b, d in np.ndindex(3, 3, 3):
            i = np.floor(q).astype(int) + [a - 1, b - 1, d - 1]
            punto = np.stack([azar(i[..., 0], i[..., 1], i[..., 2], k) for k in (1, 2, 3)], -1)
            r = np.linalg.norm(q - i - punto, axis=-1)
            segunda = np.where(r < cerca, cerca, np.minimum(segunda, r))
            quien = np.where(r < cerca, azar(i[..., 0], i[..., 1], i[..., 2], 7), quien)
            cerca = np.minimum(cerca, r)
        zona = (P[..., 1] < hasta + (ondas(P, 4, 95) - .5) * 5) & (P[..., 1] > desde) & (piel != "engobe")
        junta = segunda - cerca < .6 / celda
        tono[zona] += ((quien - .5) * 1.1)[zona]
        tono[zona & junta] -= 2.1
        tono[zona & ~junta & np.roll(junta, 1, 0)] += .8
    return pon


def huella(x, y, mats, escala=1):  # la mano de quien lo modelo, en la espalda
    def pon(c, f, P, tono, piel):
        if f.nombre != "dorso" or c.mat not in mats: return
        i, j = np.floor((x - P[..., 0]) / escala).astype(int), np.floor((P[..., 1] - y) / escala).astype(int)
        for a, b in MANO:
            m = (i == a) & (j == b)
            piel[m], tono[m] = "cocido", 1.4
            if (a, b + 1) not in MANO and b > 3: tono[(i == a) & (j == b + 1)] += 1
    return pon


def tizne(mats, desde, hasta):  # ennegrecido por el fuego, de desde hacia abajo
    def pon(c, f, P, tono, piel):
        if c.mat not in mats: return
        k = (P[..., 1] - desde) / (hasta - desde) + (ondas(P * (.5, 1, .5), 4, 91) - .5) * .9
        piel[(k > .5) & (piel != "engobe")] = "cocido"
        tono[k > .9] -= .8
    return pon


def pliegues(mats, cada=4):
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or f.n[1]: return
        u = np.floor(horizontal(f, P) + 40) % cada
        tono[u == 0] -= 1.8
        tono[u == 1] += .9
    return pon


def sogas(yc, mats, ancho=3):  # dos, cruzadas por delante y por detras
    def pon(c, f, P, tono, piel):
        if c.mat not in mats or abs(f.n[2]) < .5: return
        d = abs(abs(P[..., 0]) - abs(P[..., 1] - yc) * 1.2) * .77
        m = d < ancho / 2
        piel[m] = "solapa"
        tono[m] += np.where(np.floor(P[..., 0] + P[..., 1]) % 3 == 0, -1, .8)[m]
        tono[(d >= ancho / 2) & (d < ancho / 2 + 1)] -= 1.6
    return pon
