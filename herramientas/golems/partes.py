"""Piezas que comparten varios golems."""


def R(v): return max(1, round(v))


def cj(p, x, y, z, w, h, d, mat, giro=None, pivote=None):  # centrada en x y z
    w, h, d = (0 if v == 0 else R(v) for v in (w, h, d))
    if giro: return p.suelta(x - w / 2, y, z - d / 2, w, h, d, mat, giro, pivote)
    return p.caja(x - w / 2, y, z - d / 2, w, h, d, mat)


def sub(p, marca, pivote, giro):
    raiz = f"{p.nombre}_{marca}"
    return p.hija(f"{raiz}{sum(q.nombre.startswith(raiz) for q in p.cuerpo.piezas)}", pivote, giro)


def canto(p, x, y, z, w, h, d, giro=None, mat="canto"):
    q = sub(p, "r", (x, y + h / 2, z), giro) if giro else p
    if min(w, h, d) < 4: return cj(q, x, y, z, w, h, d, mat)
    a = [max(1, R(v * .14)) for v in (w, h, d)]
    cj(q, x, y, z, w - 2 * a[0], h, d - 2 * a[2], mat)
    cj(q, x, y + a[1], z, w, h - 2 * a[1], d - 2 * a[2], mat)
    cj(q, x, y + a[1], z, w - 2 * a[0], h - 2 * a[1], d, mat)


def pua(p, x, y, z, g, l, giro, mat="pua"):
    q = sub(p, "p", (x, y, z), giro)
    cj(q, x, y - l * .55, z, g, l * .55 + 1, g, mat)
    cj(q, x, y - l, z, max(1, g * .5), l * .5, max(1, g * .5), mat)


def tubo(p, x, y, z, D, l, mat, eje="y"):  # con y baja; con x o z avanza
    D, l = R(D), R(l)
    for u, v in dict.fromkeys([(D, R(D * .45)), (R(D * .8), R(D * .8)), (R(D * .45), D)] if D > 3 else [(D, D)]):
        if eje == "y": p.caja(x - u / 2, y, z - v / 2, u, l, v, mat)
        elif eje == "z": p.caja(x - u / 2, y - v / 2, z, u, v, l, mat)
        else: p.caja(x, y - u / 2, z - v / 2, l, u, v, mat)


def placa(E, x, y, z, mat, lado=None):
    k = lado or (4 if E.c.sello[0] == 3 else 5)
    E.t.caja(x - k / 2, y - k / 2, z, k, k, 2 if E.c.coloso else 1, mat)
    E.t.hija("sello", (x, y, z - .1))


def bola(p, x, y, z, w, h, d, mat, a=2):  # volumen grande con los cantos comidos: cada cara queda en un solo paño
    cj(p, x, y, z, w - 2 * a, h, d - 2 * a, mat)
    cj(p, x, y + a, z, w, h - 2 * a, d - 2 * a, mat)
    cj(p, x, y + a, z, w - 2 * a, h - 2 * a, d, mat)
