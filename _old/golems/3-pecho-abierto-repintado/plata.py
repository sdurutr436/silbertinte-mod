from figuras.acentos import raya, zona
from figuras.cuerpo import LADOS, Cuerpo, lado
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import R, cj, placa
from golems.variante import ABIERTO


def silberling():
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, 10, 0), (.05, 0, 0))
    t.caja(-2, 8.5, -1.5, 4, 2, 3, "corteza")
    t.caja(-1, 5.5, .5, 2, 4, 2, "corteza")
    if ABIERTO: t.caja(-2.5, -1, 1.5, 5, 7, 1, "hueco_plata")
    j = t.hija("costillar", (0, 0, 2), (.16, 0, 0))
    j.caja(-.5, -2, 2, 1, 9, 1, "corteza")
    if ABIERTO:
        c.sello = (5.6, 7, 1)
        for k, (y, m) in enumerate(((-1, 3), (1, 4), (3, 4), (5, 3))):
            for s in (-1, 1):
                j.caja(lado(s, .5, m), y, 1.5, m, 1, 1, "plata")
                j.caja(lado(s, m, 1), y, -2, 1, 1, 4, "plata")
                if not (k == 3 and s > 0):
                    j.caja(lado(s, m - 1.5, 2), y, -2.75, 2, 1, 1, "plata")
    else:
        j.caja(-4, -2, -2.25, 8, 5, 5, "trenza").caja(-3, 3, -2, 6, 3, 4, "trenza").caja(-2, 6, -1.5, 4, 2, 3, "trenza")
        t.caja(-2.5, 7.5, -2, 5, 1, 4, "pezuna").caja(-2, 6, -3, 4, 4, 1, "hebilla")
    t.hija("sello", (0, 2.5, -.5) if ABIERTO else (0, 8, -3.1))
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


def plata(tam):
    E = esqueleto("silberling", tam, .14, **{"diminuto": dict(tw=7, td=6, hw=8, hh=7, hd=7, sx=4.75), "ancho": dict(tw=17, td=7, lx=4.5, lg=4, sx=11.25, bg=4),
                                             "grande": dict(tw=16, td=12, lg=5, sx=11.25, bg=5), "coloso": dict(tw=20, td=13, lg=6, lx=6, sx=14, bg=6, hw=10)}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d, k = M.tw, M.th, M.td, 1 + (n > 2)
    pisos = ((0, 1),) if n == 0 else ((0, .45), (1, .3), (2, .25))
    y = yt
    for i, q in pisos:
        a = R(h * q)
        cj(t, 0, y, 0, w - i * w * .17, a + (0 if i == len(pisos) - 1 else .0), d - i, "trenza")
        y += a
    cj(t, 0, yb - 1.5, 0, w * .66 + 1, 1 + (n > 2), d - 1, "pezuna")
    placa(E, 0, yb - (1.5 if n == 0 else 2.5), -d / 2 - 1.2, "hebilla")
    if n: cj(t, 0, yt - 2, 0, k + 1, 2, k + 1, "corteza")
    y0 = yt - (2 if n else 0)
    hw, hh, hd, hz = M.hw - 2, M.hh, M.hd - 2, M.hz
    b.caja(-(hw - 2) / 2, y0 - hh, hz - hd / 2 + 1, hw - 2, hh, hd, "corteza")
    m = b.hija("mascara", (0, y0, hz - hd / 2), (-.06, 0, 0))
    cj(m, 0, y0 - hh, hz - hd / 2, hw, hh - 1, 2, "mascara")
    cj(m, 0, y0 - hh - 1, hz - hd / 2, hw - 2, 1, 2, "plata")
    cj(m, 0, y0 - 1, hz - hd / 2, hw - 2, 2, 2, "plata")
    med = {hw // 2} if hw % 2 else {hw // 2 - 1, hw // 2}
    c.marcas.append(("mascara", "frente", lambda i, j: "luz" if i in med and j >= 1 else 5 if j == 0 or i == 0 else 2 if min(abs(i - q) for q in med) == 1 else None))
    yc, alto = y0 - hh, {0: 4, 1: 5, 2: 5, 3: 6, 4: 9}[n]
    for s in (-1, 1):
        cj(b, s * (hw / 2 + 1), y0 - hh + 1, hz + 1, 3 + k, 2, k, "corteza", (0, s * .3, s * .28), (s * (hw / 2 - .5), y0 - hh + 2, hz + 1))
        x = s * (hw / 2 - 1)
        q = b.hija(f"cuerna_{'izq' if s > 0 else 'der'}", (x, yc, hz + 1), (-.12, 0, s * .5))
        cj(q, x, yc - alto, hz + 1, k, alto, k, "plata")
        cj(q, x, yc - alto - (alto - 2) * (1 if s > 0 else .6), hz + 1, k, (alto - 1) * (1 if s > 0 else .6), k, "plata", (.1, 0, -s * .45), (x, yc - alto + .5, hz + 1))
        cj(q, x, yc - alto * .6 - alto * .6, hz + 1, k, alto * .6, k, "plata", (.8, 0, s * .5), (x, yc - alto * .6, hz + 1))
        c.acentos += [zona((x, yc - alto * 2 + 2, hz + 1), 2 * k, 1.2, mats=("plata",), roto=.4)]
    j = d / 2 + 1
    cw, ch = R(w * .8), R(h * .75)
    cap = t.hija("capa", (0, yt, j - .5), (.16, 0, 0))
    cap.caja(-cw / 2 + 1, yt - .5, j, cw, ch, 0, "hoja_celeste")
    cap.hija("capa2", (0, yt + ch * .7, j + .2), (.1, 0, 0)).caja(-cw / 2 + 2, yt + ch * .7, j + .3, cw - 2, R(ch * .8), 0, "hoja_celeste")
    cj(E.a[1], M.sx, yt - .5, 0, M.bg + 3, 2 + (n > 3), M.bg + 3, "hoja_celeste", (0, 0, .25))
    f, fl, fw = t.hija("faldon", (0, yb - .5, 0)), max(2, R(M.lp * .45)), R(w * .7)
    for z, g, l in ((-d / 2 + .3, -.4, fl), (d / 2 - .3, .4, fl + 1)): f.suelta(-fw / 2, yb - .5, z, fw, l, 0, "hoja_celeste", (g, 0, 0), (0, yb - .5, z))
    for s in (-1, 1): f.suelta(s * fw / 2, yb - .5, -d / 2 + .5, 0, fl, d - 1, "hoja_celeste", (0, 0, -s * .4), (s * fw / 2, yb - .5, 0))
    q = M.lp / 14
    for _, s in LADOS:
        x = s * M.sx
        cj(t, s * M.sx / 2, yt - .5, 0, M.sx, k, k + 1, "plata", (0, 0, s * .1))
        cj(E.a[s], x, yt, 0, M.bg - 1, M.bl + 1, M.bg - 1, "plata")
        cj(E.m[s], x, E.ym - .5, 0, M.bg, M.bm * .5, M.bg, "corteza")
        cj(E.m[s], x, E.ym - .5 + M.bm * .5, 0, M.bg - 1, M.bm * .5, M.bg - 1, "corteza")
        if n: cj(E.m[s], x + s * M.bg * .4, E.ym - 3 * k, M.bg / 2 + .3, k, 4 * k, k, "corteza", (-.35, 0, s * .2), (x + s * M.bg * .4, E.ym + 1, M.bg / 2))
        for i in range(3 if n else 2):
            g = (i - 1 if n else i - .5) * max(1, M.bg * .36)
            cj(E.m[s], x + g, E.ym + M.bm - .5, 0, k, 2 + n * .6, k, "plata", (-.15, 0, -.2 * g / k), (x + g, E.ym + M.bm - .5, 0))
        p, e, xp = E.p[s], E.e[s], s * M.lx
        p.giro, e.giro = (-.45, 0, -s * .05), (1., 0, 0)
        e.pivote = (xp, 24 - 8 * q, -.5 * q)
        l = M.lg
        cj(p, xp, 24 - 14.5 * q, -.3 * q, l - 1 + (n == 0), 7 * q, l, "corteza")
        cj(e, xp, 24 - 8.75 * q, -.3 * q, l - 1, 5 * q, l - 1, "plata")
        z = e.hija(f"cana_{'izq' if s > 0 else 'der'}", (xp, 24 - 4 * q, 0), (-.6, 0, s * .05))
        cj(z, xp, 24 - 4.5 * q, 0, max(1, l - 2), 4.5 * q, max(1, l - 2), "plata")
        u = max(1, (l - 1) // 2)
        for g in (-1, 1): cj(z, xp + g * (u / 2 + .1), 24 - .5, -.5, u, 1 + (n > 0) + (n > 3), l, "pezuna")
    c.acentos += [raya((-M.sx, yt, -M.bg / 2 + .5), (-M.sx - .7, yt + M.bl, -M.bg / 2 + .5))]
    return acabar(E, (0, yc - 1, hz, (hw + 1) / 8), (0, yt + 1.5, d / 2 + .2, min(w * .8 / 8, h / 11)), (0, y0 + .6, hz * .4, (k + 5 + n) / 8),
                  pierna=-.36, espinilla=.52, torso=.34, cabeza=.5, cana_der=(0, 0, 0, -.16, 0, 0), cana_izq=(0, 0, 0, -.16, 0, 0), capa=(0, 0, 0, -.3, 0, 0))
