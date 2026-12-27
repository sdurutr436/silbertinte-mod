import numpy as np
from figuras.acentos import mella, raya, zona
from figuras.cuerpo import LADOS, Cuerpo, lado


def anfora():
    c = Cuerpo("lehmling", False)
    t = c.pieza("torso", (0, 12, 0))
    t.caja(-4, -.5, -4, 8, 2, 8, "engobe")
    t.caja(-6, 1, -6, 12, 9, 12, "barro")
    t.caja(-4.5, 1.75, 0, 9, 7, 7, "panza").caja(-5, 2.5, -7, 10, 6, 7, "barriga").caja(-4, 1.5, -6.75, 8, 8, 7, "barriga")
    t.caja(-3.75, 3.5, -7.75, 4, 4, 1, "cuno")
    for x, y in ((1, 2.75), (1.5, 4.75), (1, 6.75)): t.caja(x, y, -7.5, 3, 1, 1, "grapa")
    t.caja(-7, 2.5, -4.5, 14, 6, 9, "costado")
    t.caja(-4.5, 9, -4.5, 9, 2, 9, "barro")
    t.caja(-3, 10.5, -3, 6, 2, 6, "barro")
    t.caja(-3, -3, -3, 6, 3, 6, "barro")
    t.hija("sello", (-1.75, 5.5, -7.85))
    b = t.hija("cabeza", (0, -3, 0))
    b.caja(-4, -5, -4, 8, 2, 1, "barro").caja(-4, -5, 3, 8, 2, 1, "barro")
    b.caja(-4, -5, -3, 1, 2, 6, "barro").caja(3, -5, -3, 1, 2, 6, "barro")
    b.hija("dentro", (0, -5, 0)).caja(-3, -7.5, -3, 6, 4, 6, "hueco_lehm", -.06)
    tapa = b.hija("tapa", (1, -7, 1), (-.10, .25, .17))
    tapa.caja(-4.5, -8, -4.5, 9, 1, 9, "engobe").caja(-3, -9, -3, 6, 1, 6, "barro").caja(-1, -11, -1, 2, 2, 2, "barro")
    for n, s in LADOS:
        t.suelta(lado(s, 2, 5), -4, -1, 5, 1, 2, "barro", (0, 0, s * .10))
        t.caja(lado(s, 6.5, 1), -3.5, -1, 1, 5, 2, "barro")
        t.suelta(lado(s, 5, 3), .75, -1, 3, 1, 2, "barro", (0, 0, -s * .5))
        a = t.hija(f"brazo_{n}", (s * 7.5, 3, 0), (0, 0, -s * .16))
        a.caja(lado(s, 6, 3), 1.5, -1.5, 3, 3, 3, "barro").caja(lado(s, 6.5, 2), 4, -1, 2, 4, 2, "barro")
        m = a.hija(f"antebrazo_{n}", (s * 7.5, 7.5, 0), (-.14, 0, s * .12))
        if s < 0:
            m.caja(-10.5, 7, -2.5, 5, 5, 5, "barro").caja(-10.25, 11.5, -2, 2, 2, 3, "barro")
            m.caja(-7.75, 11.5, -2.25, 2, 3, 3, "barro").caja(-6, 8, -4, 1, 3, 2, "barro")
        else:
            m.caja(5.5, 7, -2, 4, 4, 4, "barro").caja(5.75, 10.5, -1.5, 1, 2, 2, "barro")
            m.caja(7.5, 10.5, -1.75, 2, 2, 2, "barro").caja(5, 7.5, -3, 1, 2, 2, "barro")
        p = c.pieza(f"pierna_{n}", (s * 2.25, 12, 0), (0, 0, -s * .06))
        p.caja(lado(s, 1.25, 2), 11, -1, 2, 7, 2, "barro")
        e = p.hija(f"espinilla_{n}", (s * 2.25, 17.5, 0), (0, 0, s * .06))
        e.caja(lado(s, .75, 3), 16.5, -1.5, 3, 2, 3, "barro").caja(lado(s, 1.25, 2), 18, -1, 2, 4, 2, "barro")
        e.caja(lado(s, .5, 4), 22, -4, 4, 2, 6, "barro").caja(lado(s, 1, 3), 21, -2, 3, 1, 3, "barro")
    c.marcas.append(("hueco_lehm", "frente", lambda i, j: "luz" if i in (1, 4) and j in (1, 2) else None))
    grieta, lana = {(4, 0), (5, 1), (5, 2), (4, 3), (4, 4), (3, 5)}, {(4, 1), (6, 1), (3, 4), (5, 4)}
    c.marcas.append(("costado", "lado2", lambda i, j: (214, 217, 214) if (i, j) in lana else 0 if (i, j) in grieta else None))
    mano = {(2, 1), (4, 0), (4, 1), (6, 1), (2, 2), (4, 2), (6, 2), (2, 3), (3, 3), (4, 3), (5, 3), (6, 3), (3, 4), (4, 4), (5, 4), (7, 3), (3, 5), (4, 5)}
    c.marcas.append(("panza", "dorso", lambda i, j: 1 if (i, j) in mano else 4 if j > 5 and (i, j - 1) in mano else None))
    baja = {"frente": "11512111112411", "dorso": "12311121121521", "lado": "11127712113211", "lado2": "12411112115211"}

    def esmalte(c, f, P, tono, piel):
        x, y, z = P[..., 0], P[..., 1], P[..., 2]
        if c.mat not in ("barro", "panza", "costado", "barriga"): return
        if c.y == -5:
            piel[(y < -4) | (y < -3) & (np.floor(x + z) % 5 == 1)] = "engobe"
            return
        if c.y < 0 or c.y > 3 or c.w < 8: return
        cara = np.where(abs(z) >= abs(x), np.where(z < 0, "frente", "dorso"), np.where(x < 0, "lado", "lado2"))
        k = np.clip(np.floor(np.where(abs(z) >= abs(x), x, z) + 7), 0, 13).astype(int)
        cae = np.array([[int(baja[a][b]) for a, b in zip(q, w)] for q, w in zip(cara, k)])
        d = np.clip(np.maximum(abs(x), abs(z)) - 4, 0, 2) + np.maximum(0, y - 1.75)
        m = d < cae
        piel[m] = "engobe"
        tono[m & (d >= cae - 1) & (cae > 2)] += 1
        tono[(d >= cae) & (d < cae + 1) & (cae > 2)] -= .9
    c.acentos += [esmalte,
                  zona((-6.5, 10, 2), 5, -.3, "humo", ("barro", "costado", "panza"), (1, .8, 1.2)),
                  zona((3, 23, -3), 2.6, -.2, "humo"), zona((-10, 9, 2), 2.2, -.2, "humo"),
                  mella((4.5, -7.5, -4.5), 1.7, "barro"), mella((-4.5, -7.5, 3), 1.2, "barro"), mella((-4.2, 22.5, -4), 1.3)]
    c.acentos += [zona(q, 1.15, -1, forma=g, roto=0) for q, g in (((-9, 8.5, -2.5), (1, 1.4, 1)), ((-7, 9, -2.5), (1, 1.4, 1)), ((-10.5, 9.5, 0), (1, 1, 1.4)),
                                                                  ((7, 9, -2), (1, 1.4, 1)), ((-7, 2, -1), (1, 1.2, 1)), ((7, 2, -1), (1, 1.2, 1)))]
    c.acentos += [raya((2, 0, 0), (2.5, 2.5, 0), (2, 4, 0), (3.5, 5.5, 0), (2.5, 7, 0), (3, 10, 0), cara="frente", mats=("barriga",))]
    c.ropa = ((-1, -2, -1, 1), (0, -10.5, 6.5, .9), (0, -13.4, 0, 1.15))
    c.inerte = {"torso": (0, 10.8, 2, .10, 0, .06), "dentro": (0, 2.5, 0, 0, 0, 0), "tapa": (-1, 2.2, -.8, .13, 0, -.12),
                "brazo_der": (0, 0, 0, -.25, 0, .10), "brazo_izq": (0, 0, 0, -.45, 0, -.05),
                "antebrazo_der": (0, 0, 0, -.35, 0, 0), "antebrazo_izq": (0, 0, 0, -.35, 0, 0),
                "pierna_der": (-.5, 8.6, -4, -1.42, .22, 0), "pierna_izq": (.5, 8.6, -4, -1.50, -.16, 0),
                "espinilla_der": (0, 0, 0, .10, 0, 0), "espinilla_izq": (0, 0, 0, .05, 0, 0)}
    return c
