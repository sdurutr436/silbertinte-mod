"""Muestra A: tripode li chino. Patas huecas enormes, arriba casi nada."""
from figuras.acentos import mella
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa
from golems.vasijas.muestras.comun import boca, dedos
from golems.vasijas.pintura import cuarteado, esmalte, huella, pliegues, tizne


def li():
    E = esqueleto("lehmling", "ancho", .22, lp=11, lx=6.5, lg=7, th=12, tw=18, td=14, sx=11.5, bg=5, bl=7, bm=8)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    cj(t, 0, yt, 0, 13, 5, 11, "arcilla")
    bola(t, 0, yt + 3, 0, 18, 9, 15, "lomo", 2)
    cj(t, 0, yt + 2.5, 0, 15, 2, 13, "engobe")
    placa(E, 0, yt + 7.5, -8.5, "cuno")
    yl = boca(E, 11, 11)
    for s in E.a:
        x, lx, g = s * M.sx, s * M.lx, 1 if s < 0 else 0
        bola(E.a[s], x, yt + 1, 0, 7, 6, 7, "arcilla", 1)
        cj(E.a[s], x, yt + 6, 0, 4, 4, 4, "cocido")
        cj(E.m[s], x, E.ym - 1, 0, 6, 2, 6, "correa")
        bola(E.m[s], x, E.ym + 1, 0, 8 + g, 7, 8 + g, "punio", 1)
        dedos(E, s, x, E.ym + 7, 3, 2.6, 2, 3, 5)
        bola(E.p[s], lx, yb - 4, 0, 12, 9, 15, "faldon", 2)  # las ubres del li
        cj(E.e[s], lx, yb + 4.5, 0, 9, 3, 11, "arcilla")
        cj(E.e[s], lx, yb + 6, 0, 8, 2, 9, "correa")
        cj(E.e[s], lx, 20.5, -.5, 9, 3.5, 11, "arcilla")
    c.acentos += [tizne(("arcilla", "faldon"), yb + 1, 25), pliegues(("faldon",), 3), esmalte(yt + 3, ("lomo",), 2), cuarteado(("punio",), 7, 25), huella(4, yt + 4, ("lomo",)),
                  mella((5, yl - 2, -5), 1.7, "barro")]
    vestir(E, (0, yl - 2, 0, 1.15), (0, yt + 1.5, 7.7, 1), (0, yt + 1, 0, 1.75))
    return plegar(E, 10, 0, 2.5, 4, dentro=(0, 5, 0, 0, 0, 0), tapa=(0, 4.6, 0, .08, -.2, -.1))
