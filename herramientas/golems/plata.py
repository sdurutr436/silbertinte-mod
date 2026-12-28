from figuras.acentos import raya, zona
from figuras.cuerpo import LADOS
from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.partes import R, cj, placa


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
