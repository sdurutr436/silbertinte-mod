"""Lo que comparten el minero y el barrenero."""
import math
from golems.partes import R, canto, cj, pua, sub, tubo


def chimenea(t, x, y, z, D, l, corona=1.6):
    tubo(t, x, y - l, z, D, l, "pizarra")
    a = max(2, R(l * .28))
    tubo(t, x, y - l - .5, z, D * corona, a, "cobre")
    tubo(t, x, y - l + a - .5, z, D * corona * .8, 1, "laton")
    w = R(D * corona * .55)
    t.caja(x - w / 2, y - l - .8, z - w / 2, w, 1, w, "hollin")


def broca(m, x, y, z, g, nombre="broca", D=None, l=None):  # hacia -z
    b, D, l = m.hija(nombre, (x, y, z)), D or g + 4, l or g * 2 + 4
    tubo(b, x, y, z - 1, D + 1, 2, "laton", "z")
    n = max(3, R(l / 3.2))
    for i in range(n):
        d, z0, a = l / n, z - 1 - l * (i + 1) / n, max(1, R(D * (1 - i / n) * .85))
        for q in (0, math.pi / 4)[:1 + (a > 2)]: b.suelta(x - a / 2, y - a / 2, z0, a, a, R(d) + 1, "barrena", (0, 0, q))
        if a > 2:
            aro = sub(b, "f", (x, y, z0 + d * .5), (.24, 0, 0))
            for q in (0, math.pi / 4): aro.suelta(x - a / 2 - 1, y - a / 2 - 1, z0 + d * .5 - .5, a + 2, a + 2, 1, "filo", (0, 0, q))
    b.suelta(x - .5, y - .5, z - 3 - l, 1, 1, 3, "filo", (0, 0, math.pi / 4))


def torso_bruto(E, w, h, d, z=0, abdomen=3, placas="coraza"):
    t, yt, yb, g = E.t, E.yt, E.yb, max(2, R(d * .25))
    cj(t, 0, yb - h * .5, z, w * .52, h * .5 + 1, d * .7, "colada")
    canto(t, 0, yt, z, w, h * .56, d, mat="pizarra")
    for s in (-1, 1): canto(t, s * w * .24, yt + h * .05, z - d / 2, w * .47, h * .42, g, mat=placas)
    for i in range(abdomen):
        for s in (-1, 1): canto(t, s * w * (.15 - .015 * i), yt + h * (.52 + i * .42 / abdomen), z - d * .36, w * .27, h * .38 / abdomen + .5, g, mat="fleje")
    cj(t, 0, yb - 1.5, z, w * .62, 3, d * .85, placas)


def pierna_bruta(E, dedos=3, placas="coraza"):
    for s in E.p:
        x, M, p, e = s * E.M.lx, E.M, E.p[s], E.e[s]
        g, l, y = M.lg, M.lp / 2, 24 - M.lp / 2
        canto(p, x, E.yb - 1, 0, g + 1, l + 2, g + 1, mat=placas)
        cj(e, x, y - 1, 0, g, l, g, "colada")
        for i in range(3): cj(e, x, y + l * (.3 + .2 * i), 0, g + i * .8, max(1, l * .28), g + i * .8, "fleje")
        pua(e, x, y + 1, -g / 2, max(1, g * .5), g * .8 + 1, (.9, 0, 0), "garfio")
        a = max(1, R(M.lp * .18))
        cj(e, x, 24 - a, -.6, g + 2, a, g + 2.5, "pizarra")
        for i in range(dedos): cj(e, x + (i - (dedos - 1) / 2) * (g + 2) / dedos, 24 - a, -g / 2 - g * .35 - 1.5, max(1, (g + 2) / dedos - .7), a, g * .7 + 1, "garfio", (0, (1 - 2 * i / max(1, dedos - 1)) * .2, 0))


def brazo_bruto(E, s, x, y, z, g, bl, bm, util, puas=0, placas="coraza"):
    a, m, ye = E.a[s], E.m[s], y + bl
    a.pivote, a.giro, m.pivote, m.giro = (s * x, y, z), (0, 0, -s * .06), (s * x, ye, z), (.5, 0, 0)
    x *= s
    canto(a, x, y - g * .7, z, g + 5, g + 3, g + 5, mat="pizarra")
    cj(a, x + s * .6, y - g * .7 - 1, z, g + 4, 2, g + 6, placas, (0, 0, s * .22))
    for i in range(puas):
        r = (i - (puas - 1) / 2) * 1.1
        pua(a, x + s * g * .3, y - g * .3, z, max(1, R(g * .4)), g + 4, (-r, 0, s * (.75 - abs(r) * .25)), "hierro")
    cj(a, x, y, z, g, bl + 1, g, "colada")
    tubo(m, x - (g + 1) / 2, ye, z, g + 1, g + 1, "laton", "x")
    for i in range(3): tubo(m, x, ye, z - bm * (i + 1) / 3, g + 1 + i, bm / 3 + .5, ("colada", placas, placas)[i], "z")
    tubo(m, x, ye, z - bm - .5, g + 4, 1 + (g > 5), "fleje", "z")
    util(m, x, ye, z - bm - .5, g)


def lumbre(E):
    caras = ("frente", "lado", "lado2", "dorso", "arriba")
    grieta = (0, 1, 1, 2, 1, 0, 0, -1)
    E.c.marcas += [("ascua", q, lambda i, j: "luz") for q in caras]
    E.c.marcas += [("nucleo", q, lambda i, j: "luz" if (i * 2 + j * 3) % 5 else "tenue") for q in caras]
    E.c.marcas += [("colada", q, lambda i, j: "luz" if (i + grieta[j % 8]) % 7 == 2 else "tenue" if (i + grieta[(j + 3) % 8]) % 7 == 5 and j % 3 else None) for q in caras[:4]]
    E.c.marcas += [("hollin", "arriba", lambda i, j: "tenue" if i and j and (i + j) % 3 else None),
                 ("hogar", "frente", lambda i, j: "luz" if i % 2 and 0 < j < 5 else 0 if 0 < j < 5 else None),
                 ("reja", "frente", lambda i, j: 0 if i % 3 == 2 else None)]
