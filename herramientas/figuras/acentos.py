"""Retoques sobre la piel. Cada uno devuelve pon(caja, cara, P, tono, piel)."""
import numpy as np
from figuras.ruido import ondas


def zona(en, r, sube=0, piel=None, mats=None, forma=(1, 1, 1), roto=1.6):  # en coordenadas sin girar: doblan solos la esquina
    def pon(c, f, P, tono, capa):
        if mats and c.mat not in mats: return
        m = np.linalg.norm((P - en) / forma, axis=-1) + (ondas(P, 1.7, 31) - .5) * roto < r
        tono[m] += sube
        if piel: capa[m] = piel
    return pon


def mella(en, r=1.6, piel=None):
    def pon(c, f, P, tono, capa):
        q = np.linalg.norm(P - en, axis=-1) + (ondas(P, 1.3, 33) - .5) * .8
        tono[q < r] = np.maximum(tono[q < r], 3.4) + 1.1
        if piel: capa[q < r] = piel
        tono[(q >= r) & (q < r + 1) & ((P[..., 1] > en[1]) | (abs(f.n[1]) == 1))] -= 1
    return pon


def raya(*puntos, hondo=-1.9, canto=.9, piel=None, cara=None, mats=None):
    def pon(c, f, P, tono, capa):
        if cara and f.nombre != cara or mats and c.mat not in mats: return
        if cara: P = P * [1, 1, 0]
        q = np.full(P.shape[:-1], 99.)
        for a, b in zip(puntos, puntos[1:]):
            a, b = np.array(a, float), np.array(b, float)
            t = np.clip((P - a) @ (b - a) / ((b - a) @ (b - a)), 0, 1)
            q = np.minimum(q, np.linalg.norm(P - a - t[..., None] * (b - a), axis=-1))
        m = q < .62
        labio = np.roll(m, 1, 0) & ~m
        labio[0] = False
        tono[m] += hondo
        tono[labio] += canto
        if piel: capa[m] = piel
    return pon


def nudo(en, cara, rx, ry, corte=False):
    def pon(c, f, P, tono, capa):
        D = P - en
        if f.nombre != cara or np.abs(D @ np.array(f.n)).max() > .9: return
        q = np.hypot(D @ np.array(f.u) / rx, D @ np.array(f.v) / ry)
        if corte:
            tono[q < 1] = np.where(np.floor(q * max(rx, ry)) % 2 == 0, 2.2, 4.2)[q < 1]
            capa[q < 1] = "madera"
            tono[(q >= 1) & (q < 1 + 1.2 / max(rx, ry))] = .5
            return
        else:
            tono[q < 1] = np.where(q < .4, .2, np.where(q < .75, 3.8, 1.4))[q < 1]
        labio = (q >= 1) & (q < 1 + 1 / max(rx, ry))
        tono[labio] = np.where(D[labio] @ np.array(f.v) + D[labio] @ np.array(f.u) < 0, 4.6, 1.5)
    return pon
