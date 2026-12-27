import numpy as np
from figuras.acentos import zona
from figuras.cuerpo import Cuerpo


def tracht():  # van separadas para no hacerse sombra
    c = Cuerpo("tracht", False)
    s = c.pieza("strohhut", (0, 0, 0))  # se apoya en y = 0
    s.caja(-6, -1, -6, 12, 1, 12, "paja").caja(-3.5, -4, -3.5, 7, 3, 7, "paja").caja(-3.5, -2, -3.5, 7, 1, 7, "cinta", .2)
    g = c.pieza("grubenhelm", (100, 0, 0))
    g.caja(95.5, -1, -5, 9, 1, 10, "cobre").caja(96, -4, -4, 8, 3, 8, "cobre").caja(97, -5, -3, 6, 1, 6, "cobre")
    g.caja(98.5, -4, -6, 3, 3, 2, "lampara").caja(99.5, -5.5, -4, 1, 1, 7, "cuero")
    r = c.pieza("rucksack", (200, 0, 0))  # la espalda queda en z = 0
    r.caja(196, 0, 0, 8, 9, 5, "cuero").caja(196, -.5, 0, 8, 4, 5, "solapa", .3).caja(197, 5, 5, 6, 3, 1, "solapa")
    r.caja(195, -4, 1, 10, 3, 3, "manta").caja(199.5, 3, 5, 1, 2, 1, "laton")
    k = c.pieza("schal", (300, 0, 0))
    k.caja(296, -1, -4, 8, 2, 8, "lana").caja(296, 0, -4, 8, 1, 8, "lana", .3)
    k.hija("cola", (303, .5, -4)).caja(302, .5, -5, 2, 6, 1, "lana").caja(302, 6.5, -4.5, 2, 1, 0, "fleco")
    def casco(q, f, P, tono, piel):
        if q.mat != "cobre": return
        x, y, z = P[..., 0] - 100, P[..., 1], P[..., 2]
        if q.h == 1 and q.w == 9 and f.nombre == "arriba":
            m = (np.maximum(abs(x), abs(z) - .5) > 3.9) & (np.floor(x + z) % 3 == 0)
            tono[m] += 1.6
            piel[m] = "cobre"
        if q.h == 3: tono[(y > -2) & (np.floor(x + z) % 3 == 0)] += 1.4
        if q.h == 3: tono[(y < -2) & (y > -3)] -= .5
    c.acentos += [casco, zona((103, -3, -4), 1.3, -.8, roto=.5), zona((100, -5, -2.5), 1.6, -1.4, mats=("cobre", "cuero"), roto=.8),
                  zona((5.5, -1, 5.5), 1.5, -1.6, mats=("paja",), roto=.6), zona((-3.5, -1, 4.5), 1.3, .3, "cinta", ("paja",), roto=0),
                  zona((202.5, 7, 0), 1.7, -.5, "solapa", ("cuero",), roto=.3), zona((198, 6.5, 0), 1.4, .7, mats=("cuero",), roto=.6)]
    c.acentos += [zona(q, 1.3, 1.2, mats=("cuero", "solapa"), roto=.6) for q in ((196, 9, 5), (204, 9, 5), (196, -.5, 5), (204, -.5, 5), (197, 8, 6), (203, 8, 6))]
    c.marcas.append(("cinta", "frente", lambda i, j: 5 if i in (1, 2) else None))
    c.marcas.append(("lampara", "frente", lambda i, j: "luz"))
    return c
