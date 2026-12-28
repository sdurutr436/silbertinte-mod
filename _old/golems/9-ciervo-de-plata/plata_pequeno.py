"""El pequeno de plata con cuerna y capa de hojas."""
from figuras.acentos import raya, zona
from figuras.cuerpo import LADOS, Cuerpo, lado


def silberling():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, 10, 0), (.05, 0, 0))
    t.caja(-2, 8.5, -1.5, 4, 2, 3, "corteza")
    t.caja(-1, 5.5, .5, 2, 4, 2, "corteza")
    j = t.hija("costillar", (0, 0, 2), (.16, 0, 0))
    j.caja(-.5, -2, 2, 1, 9, 1, "corteza")
    j.caja(-4, -2, -2.25, 8, 5, 5, "trenza").caja(-3, 3, -2, 6, 3, 4, "trenza").caja(-2, 6, -1.5, 4, 2, 3, "trenza")
    t.caja(-2.5, 7.5, -2, 5, 1, 4, "pezuna").caja(-2, 6, -3, 4, 4, 1, "hebilla")
    t.hija("sello", (0, 8, -3.1))
    for s in (-1, 1):
        t.suelta(lado(s, 0, 5), -3, -.5, 5, 1, 2, "plata", (0, 0, -s * .22), (0, -2.5, .5))
    t.caja(-1, -5, -.25, 2, 4, 2, "corteza")
    b = t.hija("cabeza", (0, -4, .5))
    b.caja(-1.5, -10, -1, 3, 5, 4, "corteza").caja(-1, -6, -.5, 2, 2, 3, "corteza")
    m = b.hija("mascara", (0, -4, -2), (-.06, 0, 0))
    m.caja(-2.5, -10, -2.5, 5, 5, 2, "mascara").caja(-1.5, -11, -2.25, 3, 1, 2, "plata")
    m.caja(-1.5, -5, -2.25, 3, 2, 2, "plata").caja(-.5, -3, -2, 1, 1, 1, "plata")
    for s in (-1, 1):
        b.suelta(lado(s, 1.5, 4), -9.5, .5, 4, 2, 1, "corteza", (0, s * .3, s * .28), (s * 1.5, -8.5, 1))
    izq = b.hija("cuerna_izq", (1.25, -10, 1), (-.15, 0, .50))
    izq.caja(.75, -14, .5, 1, 5, 1, "plata")
    izq.suelta(.75, -15.5, .5, 1, 3, 1, "plata", (.95, 0, -.3), (1.25, -12.5, 1))
    q = izq.hija("cuerna_izq_b", (1.25, -13.5, 1), (.1, 0, -.40))
    q.caja(.8, -18.5, .55, 1, 5, 1, "plata")
    q.suelta(.85, -16.5, .6, 1, 3, 1, "plata", (0, 0, .9), (1.35, -14, 1.1))
    der = b.hija("cuerna_der", (-1.25, -10, 1), (-.1, 0, -.65))
    der.caja(-1.75, -13, .5, 1, 4, 1, "plata")
    der.suelta(-1.8, -15.5, .45, 1, 4, 1, "plata", (.3, 0, .75), (-1.3, -12.5, .95))
    k = t.hija("capa", (0, -2, 3), (.20, 0, 0))
    k.caja(-3, -2.5, 3.3, 9, 7, 0, "hoja_celeste")
    k.hija("capa2", (0, 2, 3.4), (.12, 0, 0)).caja(-1, 2, 3.7, 7, 7, 0, "hoja_celeste")
    k.suelta(1.5, -4, -1.5, 5, 2, 5, "hoja_celeste", (0, 0, .30))
    f = t.hija("faldon", (0, 8.5, 0))
    f.suelta(-3, 8.5, -2, 6, 5, 0, "hoja_celeste", (-.42, 0, 0), (0, 8.5, -2))
    f.suelta(-3, 8.5, 2, 6, 7, 0, "hoja_celeste", (.40, 0, 0), (0, 8.5, 2))
    for s in (-1, 1):
        f.suelta(s * 2.5, 8.5, -2.5, 0, 6, 5, "hoja_celeste", (0, 0, -s * .42), (s * 2.5, 8.5, 0))
    for n, s in LADOS:
        a = t.hija(f"brazo_{n}", (s * 5, -2.5, .5), (0, 0, -s * .16))
        a.caja(lado(s, 4, 2), -3.5, -.5, 2, 6, 2, "plata")
        m = a.hija(f"antebrazo_{n}", (s * 5, 2, .5), (-.35, 0, s * .12))
        m.caja(lado(s, 3.5, 3), 1.5, -1, 3, 3, 3, "corteza").caja(lado(s, 4, 2), 4, -.5, 2, 3, 2, "corteza")
        m.suelta(lado(s, 5.5, 1), -1, 1, 1, 4, 1, "corteza", (-.35, 0, s * .2), (s * 6, 3, 1.5))
        for q in range(3):
            m.suelta(lado(s, 3.75 + q * .75, 1), 6.5, -.5 + .5 * (q % 2), 1, 3 + q % 2, 1, "plata", (-.15, 0, -s * (.22 * (q - 1))), (s * (4.25 + q * .75), 6.5, 0))
        p = c.pieza(f"pierna_{n}", (s * 1.75, 10, 0), (-.45, 0, -s * .06))
        p.caja(lado(s, 1, 2), 9.5, -1.75, 2, 7, 3, "corteza")
        e = p.hija(f"espinilla_{n}", (s * 1.75, 16, -.5), (1.0, 0, 0))
        e.caja(lado(s, 1, 2), 15.25, -1.25, 2, 5, 2, "plata")
        z = e.hija(f"cana_{n}", (s * 1.75, 20, 0), (-.60, 0, s * .06))
        z.caja(lado(s, 1.5, 1), 19.5, -.5, 1, 5, 1, "plata")
        z.caja(lado(s, .9, 1), 23.65, -2, 1, 2, 3, "pezuna").caja(lado(s, 2.1, 1), 23.65, -2, 1, 2, 3, "pezuna")
    c.marcas.append(("mascara", "frente", lambda i, j: "luz" if i == 2 and j >= 1 else None))
    rostro = ["66.55", "62.24", "52.14", "52.23", "42.23"]
    c.marcas.append(("mascara", "frente", lambda i, j: int(rostro[j][i]) if rostro[j][i] != "." else 5 if j == 0 else None))
    verde = tuple(int("8FA9B0"[k:k + 2], 16) for k in (0, 2, 4))
    c.marcas.append(("mascara", "frente", lambda i, j: verde if (i, j) in {(3, 4), (4, 4)} else None))
    c.acentos += [zona(q, r, 1.2, mats=("plata",), roto=.4) for q, r in (((1.3, -18.5, 1), 1.8), ((1.3, -16.5, 1), 1.2), ((-1.3, -15.5, 1), 1.6), ((1.3, -15.5, 1), 1.4),
                                                                         ((4.3, 10, 0), 1.4), ((5, 10.5, 0), 1.6), ((5.8, 10, 0), 1.4), ((-4.3, 10, 0), 1.4), ((-5, 10.5, 0), 1.6), ((-5.8, 10, 0), 1.4))]
    c.acentos += [raya((-4, -2, -.5), (-5.5, 0, -.5), (-4.5, 2, -.5)), zona((5.8, -.5, .5), 1.1, .6, "verdin", ("plata",))]
    c.ropa = ((0, -6.4, -1, .8), (0, -11, 3.4, .8), (0, -13.6, .75, .6))
    c.inerte = {"torso": (0, 1.6, .5, .55, 0, 0), "cabeza": (0, 0, 0, .70, .25, .14), "capa": (0, 0, 0, -.45, 0, 0),
                "brazo_der": (0, 0, 0, -.55, 0, 0), "brazo_izq": (0, 0, 0, -.55, 0, 0), "faldon": (0, 0, 0, -.3, 0, 0),
                "antebrazo_der": (0, 0, 0, .3, 0, 0), "antebrazo_izq": (0, 0, 0, .3, 0, 0),
                "pierna_der": (0, 1.6, 0, -.36, 0, 0), "pierna_izq": (0, 1.6, 0, -.36, 0, 0),
                "espinilla_der": (0, 0, 0, .52, 0, 0), "espinilla_izq": (0, 0, 0, .52, 0, 0),
                "cana_der": (0, 0, 0, -.16, 0, 0), "cana_izq": (0, 0, 0, -.16, 0, 0)}
    return c
