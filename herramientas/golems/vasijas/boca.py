"""La boca de la vasija: por ella asoma la tinta, y encima va la tapa."""
from golems.partes import bola, cj
from golems.rostro import ojos


def brocal(p, x, y, z, w, h, d, mat, grueso=1):  # anillo cuadrado, hueco por dentro
    for s in (-1, 1):
        cj(p, x, y, z + s * (d - grueso) / 2, w, h, grueso, mat)
        cj(p, x + s * (w - grueso) / 2, y, z, grueso, h, d - 2 * grueso, mat)


def tinta(E, y, z, w, d, sale, hunde=1, ojo=1, alto=2, ancho=None):  # y: el borde de la boca
    cj(E.b.hija("dentro", (0, y, z)), 0, y - sale, z, w, sale + hunde, d, "hueco_lehm")
    ojos(E, "hueco_lehm", w, ojo, alto, ancho)


def tapa(E, y, z, giro=(-.08, .2, .13)):  # y: donde apoya
    return E.b.hija("tapa", (1, y, z + 1), giro)


def boca(E, w, d, sale=5, gorro=3, pomo=2, z=0):  # brocal, tinta y tapa; devuelve donde apoya la ropa de cabeza
    yt = E.yt
    brocal(E.t, 0, yt - 2, z, w, 2, d, "engobe", 2)
    cj(E.t, 0, yt - .4, z, w - 4, 1, d - 4, "hueco")
    y = yt - 1.5
    tinta(E, y, z, w - 3, d - 3, sale, 2, 1, 3, 2)
    yl = y - sale + .5
    k = tapa(E, yl, z)
    cj(k, 0, yl - 2, z, w + 1, 2, d + 1, "engobe")
    bola(k, 0, yl - 2 - gorro, z, w - 4, gorro, d - 4, "arcilla", 1)
    cj(k, 0, yl - 2 - gorro - pomo + 1, z, 3, pomo, 3, "arcilla")
    return yl
