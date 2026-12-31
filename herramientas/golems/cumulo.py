"""Los golems de piedra que son un monton de rocas: cerrados, un bloque; de pie, esas mismas rocas en otro sitio."""
from collections import namedtuple
from functools import partial
import math
import numpy as np
from figuras.cuerpo import LADOS, Cuerpo
from figuras.recoger import recoger
from golems.losas import roca
from golems.partes import cj

NADA = (0, 0, 0)
PAREJA = .04  # lo que espera la izquierda a la derecha
Roca = namedtuple("Roca", "nombre madre medida mat cerrada abierta giro", defaults=(NADA,))  # centros; con * al final, una por lado
Gozne = namedtuple("Gozne", "nombre madre pivote")  # articulacion, sin piedra
Cabeza = namedtuple("Cabeza", "tinta tinta_cerrada tinta_abierta tapa tapa_cerrada tapa_abierta giro")


def cumulo(partes, cabeza, cadera, sube, uniones, recorridos, sello):  # cadera: por donde se inclina el tronco; sube: lo que se desplaza el tronco al levantarse
    c = Cuerpo("steinriese", True)
    por, sitios = {"torso": c.pieza("torso", cadera)}, {"torso": (cadera, tuple(a - b for a, b in zip(cadera, sube)), NADA)}
    for p in (q for r in partes for q in lados(r)):
        centro = p.pivote if isinstance(p, Gozne) else p.abierta
        q = por[p.nombre] = por[p.madre].hija(p.nombre, centro, *([] if isinstance(p, Gozne) else [p.giro])) if p.madre else c.pieza(p.nombre, centro)
        if isinstance(p, Gozne): continue
        roca(q, *centro, *p.medida, p.mat)
        sitios[p.nombre] = (centro, p.cerrada, NADA)
    tapar(c, por["torso"], cabeza, sitios, sello)
    recoger(c, sitios)
    c.uniones = [((de.replace("*", n),), a.replace("*", n), grosor) for de, a, grosor in uniones for n in (("der", "izq") if "*" in de + a else ("",))]
    c.recorridos = {n: r for nombre, r in recorridos.items() for n, r in reflejos(nombre, r)}
    return c


def lados(p):
    if p.nombre[-1] != "*": return [p]
    espejo = lambda s, v: (s * v[0], v[1], v[2])
    r = []
    for n, s in LADOS:
        q = p._replace(nombre=p.nombre[:-1] + n, madre=p.madre and p.madre.replace("*", n))
        r.append(q._replace(pivote=espejo(s, p.pivote)) if isinstance(p, Gozne) else
                 q._replace(cerrada=espejo(s, p.cerrada), abierta=espejo(s, p.abierta), giro=(p.giro[0], s * p.giro[1], s * p.giro[2])))
    return r


def reflejos(nombre, r):  # la izquierda, un poco despues
    (sale, llega), (x, y, z) = r
    if nombre[-1] != "*": return [(nombre, r)]
    return [(nombre[:-1] + n, ((sale + (s > 0) * PAREJA, llega + (s > 0) * PAREJA), (s * x, y, z))) for n, s in LADOS]


def tapar(c, torso, k, sitios, sello):  # la tinta con los ojos y, encima, la piedra que se levanta
    b = torso.hija("cabeza", (k.tinta_abierta[0], k.tinta_abierta[1] + k.tinta[1] / 2, k.tinta_abierta[2]))
    cj(b, k.tinta_abierta[0], k.tinta_abierta[1] - k.tinta[1] / 2, k.tinta_abierta[2], *k.tinta, "cara_bivalva")
    x, y, z = k.tapa_abierta
    t = b.hija("tapa", (x, y + k.tapa[1] / 2, z + k.tapa[2] / 2), k.giro)  # la bisagra, detras
    roca(t, x, y, z, *k.tapa, "losa_musgosa")
    cima = y - k.tapa[1] / 2
    t.hija("sello", (x, cima - .1, z), (-math.pi / 2, 0, 0))
    sitios |= {"cabeza": (k.tinta_abierta, k.tinta_cerrada, NADA), "tapa": (k.tapa_abierta, k.tapa_cerrada, NADA)}
    c.sello = sello
    c.acentos.append(partial(circulo, (x, cima, z), sello[0]))
    c.marcas.append(("cara_bivalva", "frente", partial(ojos, *k.tinta[:2])))


def circulo(centro, radio, k, f, P, tono, piel):  # donde va el sello, tallado y limpio de musgo
    if k.mat != "losa_musgosa" or f.nombre != "arriba" or abs(k.y - centro[1]) > .01: return
    r = np.hypot(P[..., 0] - centro[0], P[..., 2] - centro[2])
    limpio = (r < radio) & (piel == "musgo")
    piel[limpio] = "losa"
    tono[limpio] = 5
    tono[(r >= radio - 1.1) & (r < radio)] -= 2.4


def ojos(ancho, alto, i, j):  # dos rayas caidas hacia dentro
    i, margen, largo, arriba, grueso = min(i, ancho - 1 - i), max(1, ancho // 9), max(2, ancho // 5), alto // 4, max(1, alto // 3)
    raya = margen <= i < margen + largo and arriba <= j < arriba + grueso
    lagrima = margen + largo <= i < margen + largo + max(1, largo // 2) and arriba + grueso <= j < arriba + 2 * grueso
    return "luz" if raya or lagrima else None
