"""Mano de piedra: un canto por palma, tres dedos y pulgar de guijarro. Cuelga de la muneca, con el dorso al frente."""
from golems.losas import guijarro
from golems.partes import cj

CURVA, PUNO = .3, 1.25  # dedos sueltos y puno cerrado


def mano(p, lado, x, y, z, g, s):  # s: hacia que lado queda el cuerpo; al apagarse cierra el puno
    guijarro(p, x, y + g / 2, z, g)
    grueso = max(1, round(g * .34))
    for k in range(3): dedo(p, f"{lado}_{k}", x + (k - 1) * g * .36, y + g * .85, z, grueso, -(k - 1) * .14)
    dedo(p, f"{lado}_pulgar", x + s * g * .45, y + g * .4, z, grueso, -s * .75)


def dedo(p, nombre, x, y, z, w, ladeo):
    q = p.hija(f"dedo_{nombre}", (x, y, z), (CURVA, 0, ladeo))
    cj(q, x, y - .5, z, w, 2, w, "guijarro")
    r = q.hija(f"yema_{nombre}", (x, y + 1.2, z), (CURVA, 0, 0))
    cj(r, x, y + 1.2, z, w, 2, w, "guijarro")
    p.cuerpo.inerte |= {q.nombre: (0, 0, 0, PUNO - CURVA, 0, -ladeo), r.nombre: (0, 0, 0, PUNO - CURVA, 0, 0)}
