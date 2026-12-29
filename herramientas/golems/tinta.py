"""La tinta que une las piezas: de donde a donde va cada hilo."""
import numpy as np
from figuras.cuerpo import LADOS, Cuerpo

HONDO = 2  # cuanto entra en cada pieza
VASIJA = [(("cabeza", "torso"), "dentro"), (("dentro",), "tapa")] + [
    u for n, _ in LADOS for u in ((("torso",), f"brazo_{n}"), ((f"brazo_{n}",), f"antebrazo_{n}"), (("torso",), f"pierna_{n}"), ((f"pierna_{n}",), f"espinilla_{n}"))]


def tinta():  # un cubo, que el juego estira
    c = Cuerpo("tinta", False)
    c.pieza("tinta", (0, 0, 0)).caja(-2, 0, -2, 4, 4, 4, "hueco_lehm")
    return c


def cadena(p): return [*(cadena(p.padre) if p.padre else []), p.nombre]


def cajas(p): return [(np.array([k.x, k.y, k.z], float), np.array([k.x + k.w, k.y + k.h, k.z + k.d], float)) for k in p.cajas if min(k.w, k.h, k.d) >= 2]


def hilo(padres, hija, tope=7):  # entre las dos cajas mas cercanas; de las que se tocan, las que mas
    def aparta(par):
        (_, (a0, a1)), (b0, b1) = par
        hueco = np.minimum(a1, b1) - np.maximum(a0, b0)
        return np.linalg.norm(np.minimum(hueco, 0)), -np.prod(np.maximum(hueco, .1))
    (p, (a0, a1)), (b0, b1) = min(((x, y) for x in ((p, k) for p in padres for k in cajas(p)) for y in cajas(hija)), key=aparta)
    lo, hi = np.maximum(a0, b0), np.minimum(a1, b1)
    eje = int(np.argmin(hi - lo))
    signo = 1 if (b0 + b1)[eje] >= (a0 + a1)[eje] else -1
    a, b = (lo + hi) / 2, (lo + hi) / 2
    borde = (a1[eje], b0[eje]) if signo > 0 else (a0[eje], b1[eje])
    a[eje] = borde[0] - signo * min(HONDO, (a1 - a0)[eje] / 2)
    b[eje] = borde[1] + signo * min(HONDO, (b1 - b0)[eje] / 2)
    if (b - a)[eje] * signo < 1: a[eje], b[eje] = (lo + hi)[eje] / 2 - signo, (lo + hi)[eje] / 2 + signo  # ya van metidas una en otra
    lados = [i for i in range(3) if i != eje]
    grosor = np.clip(.7 * min(min((a1 - a0)[i], (b1 - b0)[i]) for i in lados), 1.4, tope)
    return cadena(p), a - p.pivote, cadena(hija), b - hija.pivote, grosor, np.linalg.norm(b - a)


def hilos(cuerpo):
    q = {p.nombre: p for p in cuerpo.piezas}
    return [hilo([q[n] for n in padres if n in q], q[hija], *tope) for padres, hija, *tope in cuerpo.uniones]
