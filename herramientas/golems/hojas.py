import math
from golems.partes import R, sub

PUNTA = ((.6, .2), (1, .35), (.7, .25), (.35, .2))
LOBULOS = ((.5, .15), (.95, .2), (.6, .12), (1, .2), (.55, .13), (.4, .2))
ESCAMA = ((1, .6), (.5, .4))
GIROS = [0, math.pi / 2, -math.pi / 2, math.pi]


def vueltas(n, giro=0.): return [giro + i * 2 * math.pi / n for i in range(n)]


def hoja(p, x, y, z, w, l, giro, mat="hojon", perfil=PUNTA, g=1):
    q = sub(p, "h", (x, y, z), giro)
    a, total, l = 0, 0, R(l)
    for u, v in perfil:
        total += v
        b = round(l * total)
        if b > a: q.caja(x - R(w * u) / 2, y + a, z - g / 2, R(w * u), b - a, g, mat)
        a = b
    return q


def corola(p, x, y, z, radio, w, l, angulos, abre, mat="hojon", perfil=PUNTA, g=1):  # angulo 0 = frente; abre: 0 cuelgan, pi de punta
    for k, a in enumerate(angulos):
        m = mat if isinstance(mat, str) else mat[k % len(mat)]
        hoja(p, x - math.sin(a) * radio, y, z - math.cos(a) * radio, w, l, (-abre, a, 0), m, perfil, g)
