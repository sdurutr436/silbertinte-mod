"""Medidas de los cinco tamanos y las articulaciones comunes."""
from collections import namedtuple
from types import SimpleNamespace
from figuras.cuerpo import LADOS, Cuerpo

Medidas = namedtuple("Medidas", "lp lx lg "  # pierna: largo, sitio y grueso
                     "tw th td "  # torso: ancho, alto y fondo
                     "hw hh hd hz "  # cabeza: igual, y cuanto se adelanta
                     "sx bg bl bm")  # brazo: sitio, grueso y largo de cada mitad
PLANTAS = {
    "diminuto": Medidas(4, 2.5, 3, 9, 5, 7, 10, 7, 9, 0, 5.75, 2, 2, 3),
    "pequeno": Medidas(11, 2.5, 3, 9, 11, 6, 8, 7, 7, 0, 6.25, 3, 5, 5),
    "ancho": Medidas(9, 6, 5, 19, 13, 8, 8, 7, 7, -1, 12.25, 5, 7, 7),
    "grande": Medidas(8, 6, 7, 18, 16, 15, 10, 7, 9, -6, 12.75, 7, 8, 8),
    "coloso": Medidas(16, 7.5, 9, 26, 20, 17, 12, 9, 11, -7, 18, 9, 11, 13)}
TAMANOS = list(PLANTAS)


def esqueleto(tipo, tam, brazo=.1, **cambios):
    M = PLANTAS[tam]._replace(**cambios)
    c = Cuerpo(f"{tipo}_{tam}", tam in ("grande", "coloso"))
    yb, yt = 24 - M.lp, 24 - M.lp - M.th
    t = c.pieza("torso", (0, yb, 0))
    b = t.hija("cabeza", (0, yt, M.hz))
    a, m, p, e = {}, {}, {}, {}
    for n, s in LADOS:
        a[s] = t.hija(f"brazo_{n}", (s * M.sx, yt + 1, 0), (0, 0, -s * brazo))
        m[s] = a[s].hija(f"antebrazo_{n}", (s * M.sx, yt + 1 + M.bl, 0), (-.16, 0, s * brazo * .8))
        p[s] = c.pieza(f"pierna_{n}", (s * M.lx, yb, 0), (0, 0, -s * .04))
        e[s] = p[s].hija(f"espinilla_{n}", (s * M.lx, 24 - M.lp / 2, 0), (0, 0, s * .04))
    c.sello = (4, 5, 0) if c.coloso or tam == "ancho" else (3, 5, 0)
    return SimpleNamespace(c=c, M=M, t=t, b=b, a=a, m=m, p=p, e=e, yb=yb, yt=yt, yh=yt - M.hh, ym=yt + 1 + M.bl, tam=tam, n=TAMANOS.index(tam))
