"""La boca de la vasija: por ella asoma la tinta, y encima va la tapa."""
from golems.partes import cj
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
