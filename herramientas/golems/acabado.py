"""Pies en el suelo, ropa y postura de apagado: encogido o plegado como un bloque."""
import numpy as np
from figuras.cuerpo import LADOS
from figuras.geometria import matrices


def bajo(c, postura, piezas):
    M, peor = matrices(c, postura), -99.
    for q, k in c.cajas():
        r = q
        while r.padre and r not in piezas: r = r.padre
        if r in piezas:
            G, t = M[q.nombre]
            for x in (k.x, k.x + k.w):
                for y in (k.y, k.y + k.h):
                    for z in (k.z, k.z + k.d): peor = max(peor, (G @ np.array([x, y, z], float) + t)[1])
    return peor


def vestir(E, sombrero, mochila, bufanda):  # lo deja de pie y con sitio para la ropa
    c = E.c
    dy = 24 - bajo(c, None, list(E.p.values()))
    for q in c.piezas:
        q.pivote = (q.pivote[0], q.pivote[1] + dy, q.pivote[2])
        q.cajas = [k._replace(y=k.y + dy) for k in q.cajas]
    c.acentos = [lambda k, f, P, *a, pon=pon: pon(k, f, P - np.array([0, dy, 0]), *a) for pon in c.acentos]
    pos = {q.nombre: q.pivote for q in c.piezas}
    if E.n == 0:  # tallas propias: que se vean la cara y el sello
        if "tapa" not in pos: sombrero = (*sombrero[:3], sombrero[3] * .85)
        bufanda, mochila = (bufanda[0], bufanda[1] + .5, bufanda[2], bufanda[3] * .9), (0, E.yt + 1.5, mochila[2], .62)
    c.ropa = tuple((x - o[0], y + dy - o[1], z - o[2], s) for (x, y, z, s), o in
                   zip((sombrero, mochila, bufanda), (pos.get("tapa", pos["cabeza"]), pos["torso"], pos["torso"])))
    return c


def plegar(E, hunde, piernas, brazos, antebrazos, hombros=0, **mas):  # pies dentro y punos contra el tronco; piernas y brazos se juntan, hombros bajan
    c = E.c
    c.inerte = {"torso": (0, hunde, 0, 0, 0, 0)} | mas
    for n, s in LADOS:
        for q, mueve in ((E.p[s], (-s * piernas, 0, 0)), (E.e[s], (0, 0, 0)), (E.a[s], (-s * brazos, hombros, 0)), (E.m[s], (0, -antebrazos, 0))):
            c.inerte[q.nombre] = (*mueve, *(-g for g in q.giro))
    return c


def acabar(E, sombrero, mochila, bufanda, pierna=-.5, espinilla=.5, torso=.22, brazo=-.35, cabeza=.32, **mas):
    c, piernas = vestir(E, sombrero, mochila, bufanda), list(E.p.values())
    c.inerte = {f"{q}_{n}": (0, 0, 0, g, 0, 0) for q, g in (("pierna", pierna), ("espinilla", espinilla), ("brazo", brazo)) for n, _ in LADOS}
    c.inerte |= mas
    baja = 24 - bajo(c, c.inerte, piernas)
    for n, _ in LADOS: c.inerte[f"pierna_{n}"] = (0, round(baja, 3), 0, pierna, 0, 0)
    c.inerte |= {"torso": (0, round(baja, 3), 0, torso, 0, .03), "cabeza": (0, 0, 0, cabeza, 0, .05)}
    while bajo(c, c.inerte, [E.t]) > 24.1:  # que las manos no se claven en el suelo
        for n, _ in LADOS: c.inerte[f"brazo_{n}"] = (0, 0, 0, c.inerte[f"brazo_{n}"][3] - .1, 0, 0)
        if c.inerte["brazo_der"][3] < -2: raise AssertionError(c.nombre)
    return c
