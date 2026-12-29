"""Losa de monte: grano, grietas y cantos gastados. Cada funcion da cuanto aclara u oscurece cada pixel."""
import numpy as np
from figuras.ruido import azar, ondas


def grano(q): return azar(*(np.floor(q.P[..., k]).astype(int) for k in range(3)), q.n) - .5


def bordes_de_celda(P, lado, semilla):  # distancia al borde entre dos piedras vecinas
    G, d1, d2 = np.floor(P / lado), np.full(P.shape[:-1], 9.), np.full(P.shape[:-1], 9.)
    for v in np.ndindex(3, 3, 3):
        C = G + np.array(v) - 1
        k = [C[..., i].astype(int) + 500 for i in range(3)]
        d = np.linalg.norm(P / lado - C - np.stack([azar(*k, semilla + i) for i in range(3)], -1), axis=-1)
        d1, d2 = np.minimum(d, d1), np.where(d < d1, d1, np.minimum(d, d2))
    return (d2 - d1) * lado


def grietas(q):  # a trozos, con el canto de abajo iluminado
    if min(q.f.w, q.f.h) < 4: return q.liso(0.)
    P = q.P + np.stack([ondas(q.P, 2.6, 30 + k) - .5 for k in range(3)], -1) * 3
    raja = (bordes_de_celda(P, 9, 34) < .75) & (ondas(P, 5, 38) > .45)
    luz = np.roll(raja, 1, 0) & ~raja
    luz[0] = False
    return raja * -2. + luz * .8


def mellas(q):  # el canto, claro donde esta gastado y oscuro donde falta
    k = ondas(q.P + q.n, 2.1, 41)
    return np.where(q.borde() == 0, np.where(k > .56, 1.2, np.where(k < .36, -.9, 0)), 0)


def losa(q):
    capa = 0 if q.plana else (azar(np.floor(q.y + ondas(q.P, 7, 42) * 3).astype(int) + 90, 43) - .5) * 1.3
    return (ondas(q.P, 4, 44) - .5) * 1.8 + capa + grano(q) * .9 + grietas(q) + mellas(q)


def sillar(q):  # mas lisa, con la junta marcada por dos lados: del otro la pone la vecina
    return np.where((q.i == q.f.w - 1) | (q.j == q.f.h - 1), -2.2, .4) + losa(q) * .55


def losa_musgosa(q):  # a matas por arriba, y descolgado por los cantos
    t = losa(q)
    if q.f.nombre == "abajo": return t
    alto = ondas(q.P + 7, 3.4, 45) + (0 if q.plana else .24 - .2 * q.j)
    mata = alto > .47
    q.piel[mata] = "musgo"
    pie = np.roll(mata, 1, 0) & ~mata
    pie[0] = False
    return np.where(mata, (ondas(q.P, 1.7, 46) - .5) * 3 + grano(q) * 1.4, t - pie * .9)


def guijarro(q): return (ondas(q.P, 1.8, 47) - .5) * 1.6 + grano(q) * .7
