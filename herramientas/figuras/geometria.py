import math
from collections import namedtuple
import numpy as np

Cara = namedtuple("Cara", "nombre o u v n w h tx ty")  # el pixel (i, j) esta en o + u*i + v*j; (tx, ty), en el despliegue


def caras(c):  # como ModelPart.Cube; un plano solo tiene una cara
    x0, y0, z0, x1, y1, z1 = c.x - c.g, c.y - c.g, c.z - c.g, c.x + c.w + c.g, c.y + c.h + c.g, c.z + c.d + c.g
    w, h, d = c.w, c.h, c.d
    dx, dy, dz = [((b - a) / n if n else 0) for a, b, n in ((x0, x1, w), (y0, y1, h), (z0, z1, d))]
    f = [Cara("arriba", (x0, y0, z1), (dx, 0, 0), (0, 0, -dz), (0, -1, 0), w, d, d, 0),
         Cara("abajo", (x0, y1, z1), (dx, 0, 0), (0, 0, -dz), (0, 1, 0), w, d, d + w, 0),
         Cara("lado", (x0, y0, z1), (0, 0, -dz), (0, dy, 0), (-1, 0, 0), d, h, 0, d),
         Cara("frente", (x0, y0, z0), (dx, 0, 0), (0, dy, 0), (0, 0, -1), w, h, d, d),
         Cara("lado2", (x1, y0, z0), (0, 0, dz), (0, dy, 0), (1, 0, 0), d, h, d + w, d),
         Cara("dorso", (x1, y0, z1), (-dx, 0, 0), (0, dy, 0), (0, 0, 1), w, h, 2 * d + w, d)]
    if not d: return [f[3]]
    if not w: return [f[2]]
    if not h: return [f[0]]
    return f


def rejilla(f):
    i, j = np.meshgrid(np.arange(f.w) + .5, np.arange(f.h) + .5)
    return np.array(f.o) + i[..., None] * np.array(f.u) + j[..., None] * np.array(f.v)


def giro(rx, ry, rz):  # Rz * Ry * Rx, como Quaternionf.rotationZYX
    (a, b), (d, e), (f, g) = [(math.cos(v), math.sin(v)) for v in (rx, ry, rz)]
    return np.array([[f, -g, 0], [g, f, 0], [0, 0, 1]]) @ np.array([[d, 0, e], [0, 1, 0], [-e, 0, d]]) @ np.array([[1, 0, 0], [0, a, -b], [0, b, a]])


def matrices(cuerpo, postura=None):  # (R, t) por pieza
    postura, r = postura or {}, {}
    for p in cuerpo.piezas:
        q = postura.get(p.nombre, (0,) * 6)
        R = giro(*(a + b for a, b in zip(p.giro, q[3:])))
        piv = np.array(p.pivote, float)
        base = p.padre.pivote if p.padre else (0, 0, 0)
        PR, pt = r[p.padre.nombre] if p.padre else (np.eye(3), np.zeros(3))
        t = PR @ (piv + np.array(q[:3], float)) + pt - PR @ R @ piv
        r[p.nombre] = (PR @ R, t)
    return r
