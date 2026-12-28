"""Lo que comparten las tres muestras del ancho."""
from figuras.acentos import zona
from golems.partes import bola, cj
from golems.vasijas.boca import brocal, tapa, tinta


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


def dedos(E, s, x, y, n, paso, w, h, d, mat="arcilla"):
    for i in range(n): cj(E.m[s], x + (i - (n - 1) / 2) * paso, y, -1.5, w, h, d, mat)
    E.c.acentos += [zona((x + (i - (n - 1) / 2) * paso, y + 1, -d / 2 - 1.5), 1.1, -1.2, forma=(1, 1.4, 1), roto=0) for i in range(n)]


def articular(E, x, y):  # gira junto al cuerpo: al estirar el brazo no se despega
    for s in E.a: E.a[s].pivote = (s * x, y, 0)
