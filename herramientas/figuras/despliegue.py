"""Sitio de cada caja en la textura."""


def tam(c):
    if not c.d: return c.w, c.h
    if not c.w: return c.d, c.d + c.h
    return 2 * (c.w + c.d), c.d + c.h


def empaquetar(cajas, ancho, alto):
    x = y = fila = 0
    sitios = {}
    for i, c in sorted(enumerate(cajas), key=lambda t: (-tam(t[1])[1], -tam(t[1])[0])):
        w, h = tam(c)
        if x + w > ancho: x, y, fila = 0, y + fila, 0
        assert y + h <= alto, "no cabe la textura"
        sitios[i] = (x, y)
        x, fila = x + w, max(fila, h)
    return sitios
