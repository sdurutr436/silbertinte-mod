"""El otro ancho, el que sale por sorpresa: vasija japonesa con el borde en llamas, la cara hundida en el cuello, dos losas por pecho y punos de barro seco."""
from figuras.acentos import mella, zona
from golems.acabado import plegar, vestir
from golems.esqueleto import esqueleto
from golems.partes import bola, cj, placa, pua, sub
from golems.vasijas.boca import brocal, tapa, tinta
from golems.vasijas.pintura import cuarteado, esmalte, huella, pliegues, tizne


def cresta(p, x, y, z, s, alto, g=4, atras=0):  # llama de tres tramos que se abre hacia fuera
    q = sub(p, "l", (x, y, z), (-atras, 0, s * .2))
    a = alto / 3
    cj(q, x, y - a, z, g, a + 2, g, "arcilla")
    cj(q, x + s * 1.5, y - 2 * a, z, g - 1, a + 1, g - 1, "arcilla")
    cj(q, x + s, y - 3 * a, z, g - 2, a + 1, g - 2, "engobe")


def llama():
    E = esqueleto("lehmling", "ancho", .14, lp=10, lx=5, lg=7, th=15, tw=22, td=16, hw=9, hd=8, sx=15, bg=7, bl=7, bm=9)
    c, M, t, yt, yb = E.c, E.M, E.t, E.yt, E.yb
    bola(t, 0, yt - 1, 2, 21, 11, 13, "lomo", 2)
    for s in (-1, 1): bola(t, s * 5.6, yt, -3, 11, 9, 11, "arcilla", 1)  # dos losas por pecho
    cj(t, 0, yt + 8, 0, 15, 7, 12, "cocido")
    cj(t, 0, yt + 11, -5.8, 7, 4, 2, "arcilla")
    brocal(t, 0, yt - 4, 0, 17, 4, 14, "borde", 2)
    cj(t, 0, yt - .4, 0, 13, 1, 10, "hueco")
    for x in (-6, -2, 2, 6): cj(t, x, yt - 3, -7, 2, 2, 2, "arcilla")  # remaches del cuello
    for s in (-1, 1):
        cresta(t, s * 9, yt - 2, 6, s, 13, 5)
        cresta(t, s * 3, yt - 3, 7.5, s, 9, atras=.45)  # deja sitio al ala del sombrero
    placa(E, 0, yt + 7, -9, "cuno")

    y = yt - 3
    tinta(E, y, 0, M.hw, M.hd - 1, 4, 2, 1, 3, 2)
    yl = y - 3.5
    k = tapa(E, yl, 0)
    cj(k, 0, yl - 1, 0, 12, 2, 11, "engobe")
    bola(k, 0, yl - 4, 0, 9, 4, 8, "arcilla", 1)
    cj(k, 0, yl - 6, 0, 3, 3, 3, "engobe")

    for s in E.a:
        x = s * M.sx
        bola(E.a[s], x, yt - 2, 0, 10, 8, 10, "arcilla", 2)
        cresta(E.a[s], x + s * 1.5, yt - 1, 0, s, 7)
        cj(E.a[s], x, yt + 5, 0, 6, 5, 6, "cocido")
        g = 1 if s < 0 else 0  # el derecho pesa mas
        cj(E.m[s], x, E.ym - .5, 0, 8, 3, 8, "correa")
        bola(E.m[s], x, E.ym + 2, 0, 11 + g, 8 + g, 11 + g, "punio", 2)
        pua(E.m[s], x + s * 5, E.ym + 5, 0, 3, 4, (0, 0, s * 1.4), "engobe")
        for i in (-1, 0, 1): cj(E.m[s], x + i * 3.4, E.ym + 8.5 + g, -1.5, 3, 4, 7, "arcilla")
        lx = s * M.lx
        cj(E.p[s], lx, yb - 2, 0, 7, 6, 7, "cocido")
        bola(E.e[s], lx, 17.5, 0, 9, 5, 9, "arcilla", 1)
        pua(E.e[s], lx, 19.5, -4, 2, 3, (1.2, 0, 0), "engobe")
        cj(E.e[s], lx, 21, -1, 9, 3, 11, "arcilla")
    c.acentos += [tizne(("arcilla",), yt + 9, 25), cuarteado(("punio",), 7, 25), esmalte(yt, ("arcilla",), 2), esmalte(yt - 1, ("lomo",), 2, 1.3), pliegues(("borde",), 3),
                  huella(5, yt + 1.5, ("lomo",)), mella((5, yl - 1, -5), 1.7, "barro")]
    vestir(E, (0, yl - 2, 0, 1.08), (0, yt + 4, 9.2, 1.1), (0, yt - .9, 0, 2.2))
    return plegar(E, 10, 3, 4, 6, dentro=(0, 5, 0, 0, 0, 0), tapa=(0, 4, 0, -.05, -.08, 0))
