"""Lo que comparten los brazos de los anchos."""
from figuras.acentos import zona
from golems.partes import cj


def dedos(E, s, x, y, n, paso, w, h, d, mat="arcilla"):
    for i in range(n): cj(E.m[s], x + (i - (n - 1) / 2) * paso, y, -1.5, w, h, d, mat)
    E.c.acentos += [zona((x + (i - (n - 1) / 2) * paso, y + 1, -d / 2 - 1.5), 1.1, -1.2, forma=(1, 1.4, 1), roto=0) for i in range(n)]


def articular(E, x, y):  # gira junto al cuerpo: al estirar el brazo no se despega
    for s in E.a: E.a[s].pivote = (s * x, y, 0)
