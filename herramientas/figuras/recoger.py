"""De donde acaba cada pieza al plegarse a lo que hay que sumarle."""
import math
import numpy as np
from figuras.geometria import giro, matrices


def angulos(R):  # al reves que giro(); de las dos maneras de llegar, la que menos gira
    x, y, z = math.atan2(R[2, 1], R[2, 2]), math.asin(-np.clip(R[2, 0], -1, 1)), math.atan2(R[1, 0], R[0, 0])
    media = lambda a: a - math.copysign(math.pi, a)
    return min((x, y, z), (media(x), math.copysign(math.pi, y) - y, media(z)), key=lambda g: sum(map(abs, g)))


def recoger(c, sitios):  # sitios: pieza -> (centro del dibujo, donde acaba, giros con los que acaba), con las madres antes
    por = {p.nombre: p for p in c.piezas}
    for nombre, (centro, donde, giros) in sitios.items():
        p = por[nombre]
        madre, base = (matrices(c, c.inerte)[p.padre.nombre] if p.padre else (np.eye(3), np.zeros(3)))
        piv, R = np.array(p.pivote, float), giro(*giros)
        pivote = np.array(donde, float) - R @ (np.array(centro, float) - piv)
        c.inerte[nombre] = tuple(round(float(v), 4) for v in (*(madre.T @ (pivote - base) - piv), *(a - b for a, b in zip(angulos(madre.T @ R), p.giro))))
