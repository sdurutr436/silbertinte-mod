"""Azar fijo: la misma entrada da siempre lo mismo."""
import numpy as np


def azar(*n):  # fijo, de 0 a 1
    h = np.uint32(2166136261)
    with np.errstate(over="ignore"):
        for v in n:
            h = (h ^ np.asarray(v, np.int64).astype(np.uint32)) * np.uint32(16777619)
            h = h ^ (h >> np.uint32(13))
        h = h * np.uint32(1274126177)
        return ((h ^ (h >> np.uint32(16))) & np.uint32(0xFFFF)) / 65535


def ondas(p, escala, semilla):
    q = p / escala + 100
    i = np.floor(q).astype(int)
    f = q - i
    f = f * f * (3 - 2 * f)
    s = 0
    for a in (0, 1):
        for b in (0, 1):
            for c in (0, 1):
                peso = np.abs(1 - a - f[..., 0]) * np.abs(1 - b - f[..., 1]) * np.abs(1 - c - f[..., 2])
                s = s + peso * azar(i[..., 0] + a, i[..., 1] + b, i[..., 2] + c, semilla)
    return s
