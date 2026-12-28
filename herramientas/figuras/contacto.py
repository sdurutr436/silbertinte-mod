import math
import numpy as np
from figuras.geometria import caras, matrices, rejilla


def contacto(cuerpo):  # cuanto cielo ve cada pixel, de 0 a 1
    M = matrices(cuerpo)
    todas = cuerpo.cajas()
    alcance = 11. if cuerpo.coloso else 6.
    k = 28
    a, z = np.arange(k) * 2.399963, np.sqrt((np.arange(k) + .5) / k)
    dirs = np.stack([z * np.cos(a), z * np.sin(a), np.sqrt(1 - z * z)], 1)  # hemisferio, mas denso hacia la normal
    solidas = [(M[p.nombre], c, p.momento) for p, c in todas if c.w and c.h and c.d]
    centros = np.array([R @ np.array([c.x + c.w / 2, c.y + c.h / 2, c.z + c.d / 2]) + t for (R, t), c, _ in solidas])
    radios = np.array([math.hypot(c.w, c.h, c.d) / 2 + c.g * 2 for _, c, _ in solidas]) + alcance
    sal = {}
    for n, (p, c) in enumerate(todas):
        R, t = M[p.nombre]
        for f in caras(c):
            P = (rejilla(f) @ R.T + t + (R @ np.array(f.n)) * .15).reshape(-1, 3)
            u = np.array(f.u) / np.linalg.norm(f.u)
            v = np.array(f.v) / np.linalg.norm(f.v)
            D = dirs @ np.stack([R @ u, R @ v, R @ np.array(f.n, float)])
            cerca = np.full((len(P), k), alcance)
            medio = P.mean(0)
            cerca_de = np.linalg.norm(centros - medio, axis=1) < radios + np.linalg.norm(P - medio, axis=1).max()
            for q in np.flatnonzero(cerca_de):
                (R2, t2), c2, momento = solidas[q]
                if c2 is c or momento != p.momento: continue
                lo, hi = np.array([c2.x, c2.y, c2.z]) - c2.g, np.array([c2.x + c2.w, c2.y + c2.h, c2.z + c2.d]) + c2.g
                o, d = (P - t2) @ R2, D @ R2
                with np.errstate(divide="ignore", invalid="ignore"):
                    a0 = (lo - o)[:, None, :] / d[None]
                    a1 = (hi - o)[:, None, :] / d[None]
                ent, sal_ = np.minimum(a0, a1).max(2), np.maximum(a0, a1).min(2)
                cerca = np.where((sal_ > np.maximum(ent, 0)), np.minimum(cerca, np.maximum(ent, 0)), cerca)
            ao = (cerca / alcance).mean(1).reshape(f.h, f.w)
            q = np.pad(ao, 1, mode="edge")  # suavizado
            sal[n, f.nombre] = sum(q[1 + a:1 + a + f.h, 1 + b:1 + b + f.w] for a in (-1, 0, 1) for b in (-1, 0, 1)) / 9
    return sal
