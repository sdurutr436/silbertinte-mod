"""Los golems en sus cinco tamanos: una tabla de medidas y una funcion por tipo."""
import math
from collections import namedtuple
from types import SimpleNamespace
import numpy as np
from golem_cuerpo import (CUERPOS, LADOS, Cuerpo, azar, empaquetar, pintar, lado, lehmling, matrices, mella, nudo, raya, separar,
                          silberling, zona)

# pierna: largo, sitio y grueso; torso: ancho, alto, fondo; cabeza: ancho, alto, fondo y cuanto se adelanta; brazo: sitio, grueso, largo de cada mitad
Medidas = namedtuple("Medidas", "lp lx lg tw th td hw hh hd hz sx bg bl bm")
PLANTAS = {
    "diminuto": Medidas(4, 2.5, 3, 9, 5, 7, 10, 7, 9, 0, 5.75, 2, 2, 3),
    "pequeno": Medidas(11, 2.5, 3, 9, 11, 6, 8, 7, 7, 0, 6.25, 3, 5, 5),
    "ancho": Medidas(9, 6, 5, 19, 13, 8, 8, 7, 7, -1, 12.25, 5, 7, 7),
    "grande": Medidas(8, 6, 7, 18, 16, 15, 10, 7, 9, -6, 12.75, 7, 8, 8),
    "coloso": Medidas(16, 7.5, 9, 26, 20, 17, 12, 9, 11, -7, 18, 9, 11, 13)}
TAMANOS = list(PLANTAS)


def R(v): return max(1, round(v))


def cj(p, x, y, z, w, h, d, mat, giro=None, pivote=None):  # centrada en x y z
    w, h, d = (0 if v == 0 else R(v) for v in (w, h, d))
    if giro: return p.suelta(x - w / 2, y, z - d / 2, w, h, d, mat, giro, pivote)
    return p.caja(x - w / 2, y, z - d / 2, w, h, d, mat)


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


def placa(E, x, y, z, mat, lado=None):
    k = lado or (4 if E.c.sello[0] == 3 else 5)
    E.t.caja(x - k / 2, y - k / 2, z, k, k, 2 if E.c.coloso else 1, mat)
    E.t.hija("sello", (x, y, z - .1))


def ojos(E, mat, w, j, alto=2, ancho=None, fondo=None):
    e = ancho or max(1, w // 5)
    m = max(1, (w - 2 * e) // 4)
    cols = {*range(m, m + e), *range(w - m - e, w - m)}
    E.c.marcas.append((mat, "frente", lambda i, k: "luz" if i in cols and j <= k < j + alto else fondo(i, k) if fondo else None))


def bajo(c, postura, piezas):
    M, peor = matrices(c, postura), -99.
    for q, k in c.cajas():
        r = q
        while r.padre and r not in piezas: r = r.padre
        if r in piezas:
            G, t = M[q.nombre]
            for x in (k.x, k.x + k.w):
                for y in (k.y, k.y + k.h):
                    for z in (k.z, k.z + k.d): peor = max(peor, (G @ np.array([x, y, z], float) + t)[1])
    return peor


# pies en el suelo, ropa y postura de apagado
def acabar(E, sombrero, mochila, bufanda, pierna=-.5, espinilla=.5, torso=.22, brazo=-.35, cabeza=.32, **mas):
    c, piernas = E.c, list(E.p.values())
    dy = 24 - bajo(c, None, piernas)
    for q in c.piezas:
        q.pivote = (q.pivote[0], q.pivote[1] + dy, q.pivote[2])
        q.cajas = [k._replace(y=k.y + dy) for k in q.cajas]
    c.acentos = [lambda k, f, P, *a, pon=pon: pon(k, f, P - np.array([0, dy, 0]), *a) for pon in c.acentos]
    pos = {q.nombre: q.pivote for q in c.piezas}
    if E.n == 0:  # tallas propias: que se vean la cara y el sello
        if "tapa" not in pos: sombrero = (*sombrero[:3], sombrero[3] * .85)
        bufanda, mochila = (bufanda[0], bufanda[1] + .5, bufanda[2], bufanda[3] * .9), (0, E.yt + 1.5, mochila[2], .62)
    c.ropa = tuple((x - o[0], y + dy - o[1], z - o[2], s) for (x, y, z, s), o in
                   zip((sombrero, mochila, bufanda), (pos.get("tapa", pos["cabeza"]), pos["torso"], pos["torso"])))
    c.inerte = {f"{q}_{n}": (0, 0, 0, g, 0, 0) for q, g in (("pierna", pierna), ("espinilla", espinilla), ("brazo", brazo)) for n, _ in LADOS}
    c.inerte |= mas
    baja = 24 - bajo(c, c.inerte, piernas)
    for n, _ in LADOS: c.inerte[f"pierna_{n}"] = (0, round(baja, 3), 0, pierna, 0, 0)
    c.inerte |= {"torso": (0, round(baja, 3), 0, torso, 0, .03), "cabeza": (0, 0, 0, cabeza, 0, .05)}
    while bajo(c, c.inerte, [E.t]) > 24.1:  # que las manos no se claven en el suelo
        for n, _ in LADOS: c.inerte[f"brazo_{n}"] = (0, 0, 0, c.inerte[f"brazo_{n}"][3] - .1, 0, 0)
        if c.inerte["brazo_der"][3] < -2: raise AssertionError(c.nombre)
    return c


# Barro

def barro(tam):
    E = esqueleto("lehmling", tam, .12, **{"diminuto": dict(tw=10, th=7, td=10, hw=8, hd=8, hh=6)}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d = M.tw, M.th, M.td
    cj(t, 0, yt - .5, 0, w - 4, 2, d - 3, "engobe")
    cj(t, 0, yt + 1, 0, w, h - 3, d, "barro")
    cj(t, 0, yb - 2.25, 0, w - 3, 2, d - 3, "barro")
    if h > 8:
        cj(t, 0, yt + 2.5, 0, w - 3, h - 6, d + 2, "barriga")
        cj(t, 0, yt + 3, 0, w + 2, h - 7, d - 3, "costado")
        if n > 2: cj(t, 0, yt + 4, 0, w - 7, h - 9, d + 4, "barriga")
    frente = -d / 2 - (0 if h <= 8 else 1 if n <= 2 else 2)
    placa(E, *((0, yt + h * .5) if n == 0 else (-w * .22, yt + h * .48)), frente - .75, "cuno")
    if n:
        x, k = w * .22, max(3, h // 4)
        c.acentos += [raya((x - .5, yt, 0), (x + .7, yt + h * .3, 0), (x - .4, yt + h * .5, 0), (x + .8, yt + h * .75, 0), (x, yb, 0), cara="frente", mats=("barriga", "barro"))]
        for i in range(k): cj(t, x + .5 * (i % 2), yt + 3 + (h - 6) * (i + .5) / k - .5, frente, 3 if n < 3 else 4, 1, 1, "grapa")
    r, hw, hd, hz = 2 + (n > 3), M.hw, M.hd, M.hz * .4
    if n == 1: cj(t, 0, yt - 2, 0, hw - 3, 2, hd - 2, "barro")
    y = yt - (2 if n == 1 else 0)
    for z, dd in ((-hd / 2 + .5, 1), (hd / 2 - .5, 1)): cj(b, 0, y - r, hz + z, hw, r, dd, "labio")
    for x in (-hw / 2 + .5, hw / 2 - .5): cj(b, x, y - r, hz, 1, r, hd - 2, "labio")
    g = 2 if n == 0 else 3 + (n > 3)
    cj(b.hija("dentro", (0, y - r, hz)), 0, y - r - g, hz, hw - 2, g + 1, hd - 2, "hueco_lehm")
    ojos(E, "hueco_lehm", hw - 2, 0 if n == 0 else 1, 2 + (n > 3))
    yl = y - r - g + .5
    tapa = b.hija("tapa", (1, yl, hz + 1), (-.08, .2, .13))
    cj(tapa, 0, yl - 1, hz, hw + 1, 1 + (n > 3), hd + 1, "engobe")
    cj(tapa, 0, yl - 2, hz, hw - 2, 1, hd - 2, "barro")
    cj(tapa, 0, yl - 4 - (n > 3), hz, 2 + (n > 3), 2 + (n > 3), 2 + (n > 3), "barro")
    k, largo = 1 + (n > 2), max(2, R(M.sx - hw / 2 - (0 if n < 2 else M.bg / 2)))
    for _, s in LADOS:
        if n == 0: largo = 2
        t.caja(lado(s, hw / 2 - .25, largo), y - r + .5, hz - 1, largo, k, 2, "barro")
        t.caja(lado(s, hw / 2 + largo - k - .25, k), y - r + .75, hz - 1, k, R(yt + 1.5 - y + r), 2, "barro")
        if n >= 2: cj(E.a[s], s * M.sx, yt - .5, 0, M.bg + 2, 4 + (n > 3), M.bg + 2, "engobe")
        cj(E.a[s], s * M.sx, yt + 1, 0, M.bg, M.bl, M.bg, "barro")
        cj(E.m[s], s * M.sx, E.ym - .5, 0, M.bg - 1, M.bm, M.bg - 1, "barro")
        f = M.bg + (2 if s < 0 else 1)
        ym = E.ym + M.bm - f * .6
        cj(E.m[s], s * M.sx, ym, -.5, f, f, f, "barro")
        for i in range(2 + (n > 2)): cj(E.m[s], s * M.sx + (i - .5 - .5 * (n > 2)) * f * .42, ym + f - .5, -1, f * .36, f * .4, f * .5, "barro")
        c.acentos += [zona((s * M.sx + s * i, ym + f * .45, -.5 - f / 2), 1.1, -1, forma=(1, 1.4, 1), roto=0) for i in ((-1, 1) if f > 3 else (0,))]
        l2 = M.lp / 2
        cj(E.p[s], s * M.lx, yb - 1, 0, M.lg - 1, l2 + 1, M.lg - 1, "barro")
        if n: cj(E.e[s], s * M.lx, 24 - l2 - 1, 0, M.lg, 2 + (n > 3), M.lg, "barro")
        cj(E.e[s], s * M.lx, 24 - l2, 0, M.lg - 1, l2 - 1, M.lg - 1, "barro")
        cj(E.e[s], s * M.lx, 22 - (n > 3), -1, M.lg + 1, 2 + (n > 3), M.lg + 2, "barro")

    def esmalte(q, f, P, tono, piel):
        x, y_, z = P[..., 0], P[..., 1], P[..., 2]
        if q.mat == "labio":
            fila = np.arange(f.h)[:, None] * np.ones((1, f.w))
            piel[(fila < 1) | (fila < 2) & (np.floor(x + z) % 5 == 1)] = "engobe"
            return
        if q.mat not in ("barriga", "costado") and not (q.mat == "barro" and q.w == w): return
        lz = abs(z) - d / 2 >= abs(x) - w / 2
        cae = np.array([1, 1, 2, 1, 1, 3, 1, 1, 6, 1, 1, 1])[(azar(np.floor(np.where(lz, x, z)), np.where(lz, z > 0, 2 + (x > 0))) * 11.9).astype(int)] * max(.6, h / 10)
        dd = np.clip(np.maximum(abs(x) - w / 2 + 2, abs(z) - d / 2 + 2), 0, 2) + np.maximum(0, y_ - yt - 1.75)
        m = dd < cae
        piel[m] = "engobe"
        tono[m & (dd >= cae - 1) & (cae > 2)] += 1
        tono[(dd >= cae) & (dd < cae + 1) & (cae > 2)] -= .9
    c.acentos += [esmalte, zona((-w / 2, yb - 2, d * .2), h * .45, -.3, "humo", ("barro", "costado", "barriga"), (1, .8, 1.3)),
                  zona((M.lx, 23, -3), M.lg * .8, -.2, "humo", ("barro",)), mella((hw / 2 + .5, yl - .5, hz - hd / 2), 1.6, "barro")]
    return acabar(E, (0, yl - 2, hz, (hw + 1) / 9), (0, yt + 2.5, -frente, min(w * .8 / 8, h / 11)), (0, y - .2, hz, (hw + 1.5) / 8),
               dentro=(0, g - .5, 0, 0, 0, 0), tapa=(0, g - .3, 0, .06, 0, -.10))


# Plata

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


# Piedra

def sub(p, marca, pivote, giro):
    raiz = f"{p.nombre}_{marca}"
    return p.hija(f"{raiz}{sum(q.nombre.startswith(raiz) for q in p.cuerpo.piezas)}", pivote, giro)


def canto(p, x, y, z, w, h, d, giro=None, mat="canto"):
    q = sub(p, "r", (x, y + h / 2, z), giro) if giro else p
    if min(w, h, d) < 4: return cj(q, x, y, z, w, h, d, mat)
    a = [max(1, R(v * .14)) for v in (w, h, d)]
    cj(q, x, y, z, w - 2 * a[0], h, d - 2 * a[2], mat)
    cj(q, x, y + a[1], z, w, h - 2 * a[1], d - 2 * a[2], mat)
    cj(q, x, y + a[1], z, w - 2 * a[0], h - 2 * a[1], d, mat)


def prisma(p, x, y, z, g, l, giro):
    q = sub(p, "c", (x, y, z), giro)
    l, a = R(l), max(1, R(l * .3))
    cj(q, x, y - l + a, z, g, l - a + 1, g, "cuarzo")
    if g > 2: cj(q, x, y - l + a - .4, z, g, l - a, g, "cuarzo", (0, math.pi / 4, 0))
    cj(q, x, y - l + a * .4, z, g * .66, a, g * .66, "punta" if g < 3 else "cuarzo")
    if g > 2: cj(q, x, y - l - .4, z, g * .34, a, g * .34, "punta")


def racimo(p, x, y, z, g, l, base, n=5, abre=.5):  # base: hacia donde crecen
    prisma(p, x, y, z, g, l, base)
    for i in range(n - 1):
        a, k = i * 2 * math.pi / (n - 1) + .6, .5 + .25 * azar(i, n, R(l))
        prisma(p, x + math.sin(a) * g * .5, y, z + math.cos(a) * g * .5, max(1, g * (.75 if i % 2 else .55)), l * k,
               (base[0] + math.cos(a) * abre, base[1], base[2] - math.sin(a) * abre))


def pua(p, x, y, z, g, l, giro, mat="pua"):
    q = sub(p, "p", (x, y, z), giro)
    cj(q, x, y - l * .55, z, g, l * .55 + 1, g, mat)
    cj(q, x, y - l, z, max(1, g * .5), l * .5, max(1, g * .5), mat)


def zarpas(E, n):
    for s in E.p:
        x, M = s * E.M.lx, E.M
        canto(E.p[s], x, E.yb - 1.5, 0, M.lg + 1, M.lp / 2 + 2, M.lg + 1)
        canto(E.e[s], x, 24 - M.lp / 2 - .5, -.3, M.lg + 1, M.lp / 2, M.lg + 1, mat="canto2")
        a = max(1, R(M.lp * .22))
        cj(E.e[s], x, 24 - a, -.8, M.lg + 1.5, a, M.lg + 2, "canto")
        for i in range(n): cj(E.e[s], x + (i - (n - 1) / 2) * (M.lg + .5) / n, 24 - a, -M.lg / 2 - 2, max(1, M.lg / n - .6), a, 2, "pua")


def piedra(tam):
    medida = {"diminuto": dict(lp=3, th=7, tw=9, td=9, lx=2.75, lg=3, hw=6, hh=5, hd=4, hz=-4, sx=5.25, bg=3, bl=2, bm=2),
              "pequeno": dict(lp=10, th=10, tw=9, td=6, lx=2.75, lg=4, hw=6, hh=6, hd=6, hz=-1.5, sx=6.25, bg=3, bl=5, bm=5),
              "ancho": dict(lp=8, th=14, tw=17, td=9, lx=5.25, lg=6, hw=8, hh=7, hd=7, hz=-3, sx=12, bg=5, bl=6, bm=7),
              "grande": dict(lp=7, th=14, tw=20, td=17, lx=6, lg=7, hw=10, hh=8, hd=8, hz=-9, sx=13, bg=7, bl=9, bm=9),
              "coloso": dict(lp=13, th=20, tw=27, td=16, lx=7.5, lg=10, hw=11, hh=9, hd=9, hz=-8.5, sx=18.5, bg=9, bl=11, bm=12)}[tam]
    E = esqueleto("steinriese", tam, .1, **medida)
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d, f, g = M.tw, M.th, M.td, -M.td / 2, M.bg
    hw, hh, hd, hz = M.hw, M.hh, M.hd, M.hz
    zarpas(E, 2 if n == 0 else 3)
    if n == 0:  # erizo
        canto(t, 0, yt, 0, w + 1, h, d + 1)
        for i, (x, z, g2, l) in enumerate(((0, 1, 3, 9), (-3, -.5, 2, 6), (3, -.5, 2, 7), (-2.5, 3, 2, 7), (2.5, 3.2, 2, 6), (0, 4.5, 2, 6))):
            prisma(t, x, yt + 1.5, z, g2, l, (-.12 - z * .14, 0, x * .16))
        placa(E, 0, yt + 5, f - 1.2, "clave", 3)
        y = yt + 3
        cj(b, 0, y - hh + 1, hz, hw, hh, hd, "calavera")
        cj(b, 0, y - hh + .2, hz - .6, hw + 1, 1, hd, "canto2", (.15, 0, 0))
        rostro(E, "calavera", hw, hh, False)
        for s in E.a: canto(E.m[s], s * M.sx, yt + 2, -.5, 4, 5, 5, mat="canto2")
        gorro, mochila, bufanda = (0, y - hh + 1, hz + 1, .8), (0, yt, d / 2 + 1, .7), (0, y + .5, hz + 1, .7)
    elif n == 1:  # estalactita
        cj(t, 0, yb - 5, 0, w - 4, 5, d - 2, "canto2")
        canto(t, 0, yt, 0, w + 1, 7, d + 1)
        for s in (-1, 1): canto(t, s * 2.4, yt + .5, f - .3, 5, 5, 2)
        canto(t, 0, yb - 2, 0, w - 2, 3, d, mat="canto")
        placa(E, 0, yt + 6.5, f - 1.2, "clave")
        cj(b, 0, yt - 2, 0, 3, 3, 3, "canto2")
        y = yt - 1.5
        cj(b, 0, y - hh, hz, hw, hh, hd, "calavera")
        cj(b, 0, y - 1, hz - .8, hw - 2, 2, hd - 1, "canto2")
        rostro(E, "calavera", hw, hh)
        k = b.hija("casco", (0, y - hh, hz))
        for i, (x, z, l) in enumerate(((0, -1, 7), (0, 1.5, 9), (-2, 1, 6), (2, 1, 6))): prisma(k, x, y - hh + 1, hz + z, 2, l, (-.35 - .12 * (i == 1), 0, x * .12))
        for s in E.a:
            x = s * M.sx
            cj(E.a[s], x, yt + 1, 0, g - 1, M.bl, g - 1, "canto2")
            canto(E.a[s], x + s * .5, yt - 1.5, 0, 6, 5, 6)
            for r in ((-.2, 0, s * .5), (-.7, 0, s * 1.2), (.7, 0, s * 1.1)): pua(E.a[s], x + s * .5, yt + 1, 0, 2, 5.5, r)
            canto(E.m[s], x, E.ym - .5, 0, 4, 4, 4, mat="canto2")
        x, m = -M.sx, E.m[-1]
        for g2, y0, l in ((5, 2, 3), (4, 4.5, 3), (3, 7, 3), (2, 9.5, 2), (1, 11, 2)): cj(m, x, E.ym + y0, 0, g2, l, g2, "pua", (0, y0 * .13, 0))
        for i in range(3): cj(E.m[1], M.sx + (i - 1) * 1.5, E.ym + 3, -.3, 1, 4 - (i == 1) + i % 2 * 2, 2, "pua")
        gorro, mochila, bufanda = (0, y - hh + .4, hz, .9), (0, yt + 1.5, d / 2 + .8, .95), (0, y + .8, hz * .5, .85)
    elif n == 2:  # demoledor
        cj(t, 0, yb - 6, 0, w * .6, 7, d - 2, "canto2")
        canto(t, 0, yt, .5, w + 1, 9, d + 1)
        for s in (-1, 1): canto(t, s * 4.2, yt + .5, f - .3, 8, 7, 3)
        for i in range(2):
            for s in (-1, 1): canto(t, s * 2.7, yt + 8.3 + i * 2.8, f + .6, 5, 3, 2)
        placa(E, 0, yt + 6.5, f - 2.6, "marca")
        canto(t, 0, yb - 2, 0, w * .72, 3, d)
        y = yt + .5
        canto(b, 0, y - 3, 0, hw + 2, 4, hd, mat="canto2")
        cj(b, 0, y - hh, hz, hw, hh, hd, "calavera")
        cj(b, 0, y - hh - .7, hz - .5, hw + 1, 2, hd, "canto")
        cj(b, 0, y - 2, hz - 1, hw - 2, 3, hd, "mandibula")
        rostro(E, "calavera", hw, hh, alto=.4)
        k = b.hija("casco", (0, y - hh, hz))
        for i in range(3): pua(k, 0, y - hh, hz - 2 + i * 2.5, 2, 4.5 + (i == 1), (-.15 - .3 * i, 0, 0))
        for s in E.a:
            x = s * M.sx
            canto(E.a[s], x, yt - 2, 0, 9, 8, 9)
            canto(E.a[s], x, yt + 5, 0, g, 4, g, mat="canto2")
            for r in ((0, 0, s * .45), (-.9, 0, s * .7), (.9, 0, s * .7)): pua(E.a[s], x, yt + 2, 0, 2, 7.5, r)
        x, m = -M.sx, E.m[-1]
        cj(m, x, E.ym - 1, 0, 4, 4, 4, "canto2")
        canto(m, x, E.ym + 2, 0, 9, 9, 9)
        for r in ((0, 0, math.pi), (math.pi / 2, 0, 0), (-math.pi / 2, 0, 0), (0, 0, math.pi / 2), (0, 0, -math.pi / 2), (math.pi * .75, 0, .5), (math.pi * .75, 0, -.5), (-math.pi * .75, 0, .5), (-math.pi * .75, 0, -.5), (1.1, 0, .7), (1.1, 0, -.7)):
            pua(m, x, E.ym + 6.5, 0, 2, 7, r)
        x, m = -x, E.m[1]
        canto(m, x, E.ym - 1, 0, 6, 5, 6, mat="canto2")
        canto(m, x, E.ym + 3, -.5, 9, 7, 9)
        for i in range(4): canto(m, x + (i - 1.5) * 2.3, E.ym + 5, -5, 2, 4, 2)
        gorro, mochila, bufanda = (0, y - hh - .5, hz, 1.2), (0, yt + 1.5, d / 2 + 1, 1.35), (0, y, hz * .6, 1.3)
    elif n == 3:  # acorazado
        canto(t, 0, yt + 1, .5, w, h - 2, d)
        canto(t, 0, yb - 4, 1, w * .7, 5, d * .8, mat="canto2")
        for i, (z, l, a, x) in enumerate(((-6, 7, -.12, 18), (0, 7, -.04, 21), (6, 7, .1, 18))):
            q = t.hija(("losa_der", "losa_izq", "losa_cola")[i], (0, yt + 3, z), (a, 0, 0))
            cj(q, 0, yt - 1.5 - (i == 1), z, x, 3, l, "placa")
            cj(q, 0, yt - 2.5 - (i == 1), z + .5, x - 6, 2, l - 1, "placa")
            for s in (-1, 1):
                cj(q, s * (x / 2 - .5), yt - .5, z, 3, 7, l - 1, "placa", (0, 0, -s * .22))
                prisma(q, s * 4.5, yt - 1.5, z + .5, 2 + (i == 1), 5 + 2 * (i == 1), (-.25 - .1 * i, 0, s * .4))
            prisma(q, 0, yt - 1.5, z + 1, 3, 7 + 2 * (i == 1), (-.35 - .1 * i, 0, 0))
        placa(E, 0, yb - 3.6, f - 1, "clave")
        y = yt + 8
        canto(b, 0, y - 6, -5, hw, 7, 8, mat="canto2")
        cj(b, 0, y - hh, hz, hw, hh - 1, hd, "calavera")
        cj(b, 0, y - hh - .7, hz - .7, hw + 2, 2, hd, "placa", (.1, 0, 0))
        cj(b, 0, y - 3, hz - 1.6, hw - 2, 4, hd, "mandibula")
        for s in (-1, 1): pua(b, s * 4, y - 1.5, hz - hd / 2 - .5, 2, 5, (.25, 0, s * .1))
        rostro(E, "calavera", hw, hh - 1, alto=.4)
        for s in E.a:
            x = s * M.sx
            canto(E.a[s], x, yt - .5, -1, 9, 8, 10)
            cj(E.a[s], x + s * 1.5, yt - 1.5, -1, 8, 3, 11, "placa", (0, 0, s * .3))
            canto(E.a[s], x, yt + 6, -1, g, 5, g, mat="canto2")
            canto(E.m[s], x, E.ym - 1, -1, 8, 5, 8)
            canto(E.m[s], x, E.ym + 3, -1.5, 10, 7, 11)
            cj(E.m[s], x + s * 4, E.ym + 1, -1, 3, 7, 8, "placa", (0, 0, -s * .1))
            for i in range(3): canto(E.m[s], x + (i - 1) * 3.2, E.ym + 6, -7, 3, 4, 3, mat="pua")
        gorro, mochila, bufanda = (0, y - hh - .4, hz, 1.45), (0, yt + 1, d / 2 + 2.4, 1.5), (0, y - 1, f - .5, 1.5)
    else:  # rey geoda
        cj(t, 0, yb - 8, 0, w * .55, 9, d - 3, "canto2")
        canto(t, 0, yt, 1, w + 1, 13, d + 2)
        for s in (-1, 1):
            canto(t, s * 6.5, yt + 1, f - .5, 13, 9, 4)
            for i in range(3): canto(t, s * (4 - i * .4), yt + 10 + i * 3, f + .8, 7 - i, 3, 3)
        placa(E, 0, yt + 9, f - 4, "clave", 6)
        canto(t, 0, yb - 3, 0, w * .66, 5, d)
        for s in (-1, 1): canto(t, s * 8, yb - 2, f + 3, 7, 7, 3, (.1, 0, -s * .25), "canto2")
        for i, (x, y, l, g2) in enumerate(((0, 3, 17, 5), (-7, 2, 13, 4), (7, 2, 14, 4), (-3.5, 8, 12, 4), (4, 8, 12, 4), (0, 13, 9, 3), (-10, 7, 9, 3), (10, 7, 9, 3))):
            prisma(t, x, yt + y, -f - 1, g2, l, (-.55 - y * .07, 0, x * .055))
        y = yt + 3
        canto(b, 0, y - 5, 0, hw + 3, 7, hd, mat="canto2")
        cj(b, 0, y - hh, hz, hw, hh - 1, hd, "calavera")
        cj(b, 0, y - hh - .8, hz - .6, hw + 2, 3, hd, "canto")
        cj(b, 0, y - hh * .5, hz - hd / 2 - .8, 2, 3, 2, "canto")
        cj(b, 0, y - 3, hz - 1.5, hw - 2, 5, hd, "mandibula")
        for i in range(4): cj(b, (i - 1.5) * 2.2, y + 1.5, hz - hd / 2 - 1.2, 1.4, 4 + 2 * (i in (1, 2)), 1.4, "pua")
        rostro(E, "calavera", hw, hh - 1, alto=.4)
        k = b.hija("casco", (0, y - hh, hz))
        for i, x in enumerate((-4.5, -2.3, 0, 2.3, 4.5)): prisma(k, x, y - hh + 1, hz - 1 + abs(x) * .5, 2 + (i == 2), (6, 8, 11, 8, 6)[i], (-.12, 0, x * .07))
        for s in E.a:
            x = s * M.sx
            canto(E.a[s], x, yt - 3, 0, 14, 12, 14)
            canto(E.a[s], x, yt + 8, 0, g, 6, g, mat="canto2")
            racimo(E.a[s], x + s, yt, 0, 4, 11, (-.05, 0, s * .45), 5, .6)
        x, m = -M.sx, E.m[-1]
        canto(m, x, E.ym - 1, 0, 9, 6, 9)
        canto(m, x, E.ym + 4, 0, 14, 11, 14)
        cj(m, x, E.ym + 6, -6.5, 9, 7, 2, "geoda")
        for u, v, l in ((0, 9.5, 6), (-3, 8, 4.5), (3, 8, 4.5), (-1.7, 11.5, 4), (2, 11.5, 4)): prisma(m, x + u, E.ym + v, -5.5, 2, l, (math.pi / 2 + (v - 9.5) * .12, -u * .1, 0))
        x, m = -x, E.m[1]
        canto(m, x, E.ym - 1, 0, 8, 8, 8)
        canto(m, x, E.ym + 6, 0, 11, 6, 11, mat="canto2")
        for i in range(4): prisma(m, x + (i - 1.5) * 2.7, E.ym + 10, -3.5, 2, 6, (math.pi - .25, 0, (1.5 - i) * -.08))
        prisma(m, x - 5, E.ym + 9, 1, 2, 5, (math.pi, 0, .4))
        gorro, mochila, bufanda = (0, y - hh - .3, hz, 1.65), (0, yt + 6, d / 2 + 3, 1.9), (0, y + .5, hz * .6, 1.9)
    c.marcas += [("mandibula", "frente", lambda i, j: 0 if j == 0 or j == 1 and i % 2 else 6 if j == 1 else None),
                 ("geoda", "frente", lambda i, j: "luz" if (i * 3 + j * 5) % 4 == 0 else "tenue")]
    c.marcas += [("punta", q, lambda i, j: "tenue") for q in ("frente", "dorso", "lado", "lado2", "arriba")]
    return acabar(E, gorro, mochila, bufanda, torso=.3 if n in (1, 2, 4) else .1, brazo=-.35 if n != 3 else -.1, cabeza=.4)


# Roble

PUNTA = ((.6, .2), (1, .35), (.7, .25), (.35, .2))
LOBULOS = ((.5, .15), (.95, .2), (.6, .12), (1, .2), (.55, .13), (.4, .2))
ESCAMA = ((1, .6), (.5, .4))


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


GIROS = [0, math.pi / 2, -math.pi / 2, math.pi]


def vueltas(n, giro=0.): return [giro + i * 2 * math.pi / n for i in range(n)]


def latigo(m, x, y, z, g, l, n, curva):
    for i in range(n):
        m = m.hija(f"latigo_{i}", (x, y, z), curva[i])
        a = max(1, R(g * (1 - .16 * i)))
        cj(m, x, y - .5, z, a, l + 1, a, "liana")
        if i % 2: hoja(m, x, y + l * .5, z - a / 2, a + 2, l * .7, (-.9, 0, 0), "hojon")
        y += l
    cj(m, x, y - .5, z, max(1, a - 1), l * .6, max(1, a - 1), "espina")


def garras(p, x, y, z, ancho, n, g, l, rx):
    for i in range(n):
        u = x + (i - (n - 1) / 2) * ancho / max(1, n - 1)
        q = p.hija(f"{p.nombre}_g{i}", (u, y, z), (rx, 0, 0))
        cj(q, u, y - .5, z, g, l, g, "espina")
        cj(q, u, y + l - 1, z, max(1, g - 1), l * .8, max(1, g - 1), "espina", (rx * -1.6 - .25, 0, 0), (u, y + l - 1, z))


def campana(E, s, mats, abre=.24):
    M, n, x = E.M, E.n, s * E.M.lx
    p, e, l = E.p[s], E.e[s], M.lp / 2
    cj(p, x, E.yb - 1, 0, M.lg, l + 1, M.lg, "eiche")
    cj(e, x, 24 - l - .5, 0, M.lg - 1, l, M.lg - 1, "eiche")
    corola(e, x, 24 - l - 1.5, 0, M.lg * .45, M.lg * .95 + 1, l + .5, GIROS, abre, mats)
    if n > 1: corola(p, x, E.yb + .5, 0, M.lg * .5, M.lg * .8, l * .8, GIROS[:3], abre * .8, mats[::-1])
    a = 1 + (n > 0) + (n > 2) + (n > 3)
    cj(e, x, 24 - a, -M.lg * .15, M.lg + 1, a, M.lg + 2, "eiche")
    for i in range(3 if n else 2):
        cj(e, x + (i - (1 if n else .5)) * (M.lg - .5) / (2 if n else 1.5), 24 - max(1, a - 1), -M.lg * .65 - 1, max(1, a - 1), max(1, a - 1), a + 1, "espina")


def rostro(E, mat, w, h, ceno=True, alto=.35):
    e = max(1, w // 4)
    j0 = R(h * alto)
    luz = {(i, j0 + (1 if ceno and (i == e or i == w - 1 - e) else 0)) for i in (*range(1, 1 + e), *range(w - 1 - e, w - 1))}
    luz |= {(i, j + 1) for i, j in luz} if h > 5 else set()
    E.c.marcas.append((mat, "frente", lambda i, j: "luz" if (i, j) in luz else 1 if (i, j + 1) in luz or (i, j - 1) in luz else None))


def roble(tam):
    medida = {"diminuto": dict(lp=4, th=4, tw=7, td=6, lx=2.5, lg=3, hw=6, hh=5, hd=6, hz=-.5, sx=5.5, bg=2, bl=2, bm=2),
              "pequeno": dict(lp=10, th=10, tw=9, td=6, lx=2.75, lg=4, hw=6, hh=6, hd=6, hz=-1, sx=6.25, bg=3, bl=5, bm=5),
              "ancho": dict(lp=8, th=14, tw=18, td=9, lx=5.5, lg=6, hw=8, hh=6, hd=7, hz=-2.5, sx=12, bg=5, bl=6, bm=8),
              "grande": dict(lp=8, th=15, tw=20, td=14, lx=6.5, lg=7, hw=10, hh=8, hd=9, hz=-5.5, sx=13, bg=6, bl=7, bm=8),
              "coloso": dict(lp=15, th=20, tw=28, td=16, lx=8, lg=9, hw=11, hh=10, hd=10, hz=-8, sx=18.5, bg=8, bl=11, bm=11)}[tam]
    E = esqueleto("eichenriese", tam, .12, **medida)
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d = M.tw, M.th, M.td
    mats = [("hojon", "hojon2"), ("hojon2", "hojon"), ("pina", "pina"), ("hojon", "hojon"), ("hojon2", "hojon")][n]
    for s in E.p: campana(E, s, mats, (.2, .2, .24, .24, .26)[n])
    hw, hh, hd, hz = M.hw, M.hh, M.hd, M.hz
    f = -d / 2
    if n == 0:  # seta
        cj(t, 0, yt, 0, w, h, d, "eiche")
        corola(t, 0, yt + .5, 0, 3.2, 4, 3.5, (.9, -.9, 2.2, -2.2), .5, mats)
        placa(E, 0, yt + 2.3, f - .9, "marca")
        cj(b, 0, yt - hh, hz, hw, hh, hd, "cara_seta")
        rostro(E, "cara_seta", hw, hh, False)
        y = yt - hh
        q = b.hija("copa", (0, y, hz), (-.1, 0, .06))
        tubo(q, 0, y - 2.5, hz, 14, 3, "seta")
        tubo(q, 0, y - 4.5, hz, 10, 2, "seta")
        tubo(q, 0, y + .5, hz, 11, 1, "seta_pie")
        for x, yy, z in ((-4, -3, -4), (3.5, -3.2, -3), (0, -5.1, 1), (4, -3.2, 4), (-4.5, -3, 3)): cj(q, x, y + yy, hz + z, 2, 1, 2, "seta_pie")
        for s in E.a:
            x = s * M.sx
            cj(E.a[s], x, yt, 0, 2, 3, 2, "liana")
            cj(E.m[s], x, E.ym - .5, 0, 5, 4, 5, "espora")
            cj(E.m[s], x, E.ym - 1, 0, 3, 5, 3, "espora")
        gorro, mochila, bufanda = (0, y - 4.2, hz, 1.05), (0, yt + 1, d / 2 + .4, .7), (0, yt - .3, hz * .5, .75)
    elif n == 1:  # flor carnivora
        cj(t, 0, yb - 4, 0, w - 4, 4, d - 2, "liana")
        cj(t, 0, yt + 3, 0, w - 2, 4, d - 1, "eiche")
        cj(t, 0, yt, 0, w, 4, d, "eiche")
        for s in (-1, 1): hoja(t, s * 3.4, yt + .3, f - .4, 5, 8, (-.05, 0, s * .32), "hojon2")
        corola(t, 0, yb - 2, 0, 2.2, 5, 5, GIROS, .42, mats)
        placa(E, 0, yt + 4.5, f - 1.7, "marca")
        corola(t, 0, yt + .5, 0, 3.5, 5, 5, (math.pi / 2, -math.pi / 2), 1.15, "hojon")
        cj(b, 0, yt - 3.5, 0, 2, 4, 2, "liana")
        y = yt - 3
        cj(b, 0, y - hh, hz, hw, hh, hd, "cara_planta")
        cj(b, 0, y - 1, hz - 1, 4, 2, 5, "morro")
        rostro(E, "cara_planta", hw, hh)
        corola(b, 0, y + 1, hz, 2.5, 6, 5, (1.35, -1.35), 1.0, "hojon2")
        q = b.hija("copa", (0, y - 2, hz + 1))
        corola(q, 0, y - 1.5, hz + 1, 3.4, 6, 10, (math.pi, 2.1, -2.1), 2.75, "petalo")
        corola(q, 0, y - 1.5, hz + 1.2, 4.1, 6, 8, (2.6, -2.6, 1.6, -1.6), 2.5, "hojon")
        for x in (-1, 1): cj(q, x * 1.2, y - hh - 4, hz + .5, 1, 4, 1, "savia", (.25, 0, x * .3), (x * 1.2, y - hh, hz + .5))
        x = -M.sx
        cj(E.a[-1], x, yt, 0, 3, M.bl + 1, 3, "eiche")
        m = E.m[-1]
        cj(m, x, E.ym - .5, 0, 2, 4, 2, "liana")
        corola(m, x, E.ym, 0, 1.2, 3, 3, GIROS, .6, "hojon")
        k = m.hija("cepo", (x, E.ym + 3, 0), (-1.1, 0, 0))
        cj(k, x, E.ym + 2, 0, 3, 2, 3, "hojon2")
        for nombre, z in (("cepo_a", -1), ("cepo_b", 1)):
            q = k.hija(nombre, (x, E.ym + 3, z * .5), (z * .5, 0, 0))
            cj(q, x, E.ym + 3, z, 7, 7, 1, "hojon")
            cj(q, x, E.ym + 3.5, z * .4, 5, 6, 1, "petalo")
            for i in range(4): cj(q, x + (i - 1.5) * 1.8, E.ym + 9.5, z * .8, 1, 3, 1, "espina", (-z * .5, 0, 0))
        x = M.sx
        cj(E.a[1], x, yt, 0, 3, M.bl + 1, 3, "eiche")
        corola(E.a[1], x, yt + 2, 0, 1.4, 3, 4, GIROS, .35, "hojon")
        latigo(E.m[1], x, E.ym - .5, 0, 3, 4, 4, ((.1, 0, -.15), (-.5, 0, -.2), (-.9, 0, .1), (-.9, 0, .3)))
        gorro, mochila, bufanda = (0, y - hh + .3, hz, .9), (0, yt + 1.5, d / 2 + .6, .95), (0, y + .7, hz * .5, .7)
    elif n == 2:  # pina
        cj(t, 0, yb - 5, 0, w * .55, 6, d - 2, "liana")
        cj(t, 0, yt + 4, 0, w * .8, h - 8, d - 1, "eiche")
        cj(t, 0, yt, 0, w, 7, d, "eiche")
        for fila, (y, l, abre) in enumerate(((yb - 4, 6, .4), (yt + 6, 6, .3), (yt + 2, 6, .3))):
            for i in range(-2, 3 + fila % 2):
                u = (i - .5 * (fila % 2)) * w * .2
                if fila == 2 and abs(u) < 2: continue
                hoja(t, u, y, f - .2 + abs(u) * .12, w * .24, l, (-abre, 0, 0), "pina", ESCAMA)
                hoja(t, u, y, -f + .2, w * .24, l + 1, (abre, 0, 0), "pina", ESCAMA)
        placa(E, 0, yt + h * .45, f - 2.6, "marca")
        y = yt - 1
        cj(b, 0, y - hh, hz, hw, hh, hd, "cara_planta")
        rostro(E, "cara_planta", hw, hh)
        cj(b, 0, y - 1.5, hz - 1, hw - 3, 3, hd, "morro")
        q = b.hija("copa", (0, y - hh, hz + 1))
        corola(q, 0, y - hh + 1, hz + .5, 4.2, 6, 7, vueltas(6, math.pi / 6), 2.7, ("hojon", "hojon2"))
        corola(q, 0, y - hh + 1, hz + .5, 2.2, 5, 8, vueltas(4, .6), 2.95, "savia_hoja")
        for s in E.a:
            x = s * M.sx
            cj(E.a[s], x, yt, 0, M.bg, M.bl + 1, M.bg, "eiche")
            lados = [-s * q for q in (math.pi / 2, math.pi / 2 - 1, math.pi / 2 + 1)]
            corola(E.a[s], x, yt + 1, 0, 1, 7, 9, lados, 1.2, "hojon2")
            corola(E.a[s], x, yt - .5, 0, 1, 6, 7, lados, 1.75, "hojon")
            largo = M.bm + (2 if s < 0 else 0)
            tubo(E.m[s], x, E.ym - .5, 0, 6, largo, "pina")
            for i in range(3):
                corola(E.m[s], x, E.ym - 1 + i * largo * .3, 0, 2.6 - .3 * (i == 2), 4.5, 4.5, vueltas(6, .52 * (i % 2)), .5, "pina", ESCAMA)
            cj(E.m[s], x, E.ym - .5 + largo, 0, 3, 2, 3, "savia")
        gorro, mochila, bufanda = (0, y - hh - 1.2, hz, 1.2), (0, yt + 1.5, -f + 2, 1.35), (0, y + .5, hz * .8, 1.2)
    elif n == 3:  # canon
        tubo(t, 0, yt, 0, w, h - 4, "eiche")
        tubo(t, 0, yb - 5, 0, w * .7, 6, "liana")
        tubo(t, 0, yt - .6, 0, w * .8, 1, "tocon")
        for s in (-1, 1): hoja(t, s * w * .2, yt + 2, f - 3.2, w * .42, h * .75, (-.04, 0, s * .3), "hojon2", LOBULOS)
        for a in (.8, -.8): cj(t, 0, yt - .5, f - 2.6, 2, h + 1, 2, "liana", (0, 0, a))
        placa(E, 0, yt + h * .55, f - 5, "marca")
        corola(t, 0, yb - 3, 0, w * .33, 7, 7, vueltas(6), .45, mats, LOBULOS)
        for x, l in ((-4.5, 12), (4.5, 12), (0, 15)): hoja(t, x, yt + 1 - (x == 0), -f + 1.6 + .8 * (x == 0), 9, l, (.14, 0, -x * .02), "hojon" if x == 0 else "hojon2", LOBULOS)
        y = yt + 1
        tubo(b, 0, y - hh, hz, hw + 1, hh - 1, "eiche")
        cj(b, 0, y - hh + 1, hz - 1.2, hw - 2, hh - 1, hd - 1, "cara_roble")
        tubo(b, 0, y - hh - .5, hz, hw - 1, 1, "tocon")
        rostro(E, "cara_roble", hw - 2, hh - 1, alto=.5)
        cj(b, 0, y - 1, hz - 1.5, hw - 4, 3, hd - 2, "eiche")
        for s in (-1, 1): cj(b, s * 2.6, y - hh + .5, hz - hd / 2 - 1.5, 5, 2, 2, "eiche", (0, 0, s * .28))
        q = b.hija("copa", (1, y - hh, hz + 1))
        cj(q, 1, y - hh - 4, hz + 1, 1, 4, 1, "liana")
        for a in (1.2, -1.6): hoja(q, 1, y - hh - 3.5, hz + 1, 4, 5, (-2.1, a, 0), "hojon")
        for s, lado_ in ((-1, "der"), (1, "izq")):
            x = s * (w / 2 + .5)
            k = t.hija(f"canon_{lado_}", (x, yt - 2, 3), (.06, -s * .04, 0))
            tubo(k, x, yt - 3, -11, 10, 19, "eiche", "z")
            tubo(k, x, yt - 3, -11.6, 8, 1, "tocon", "z")
            cj(k, x, yt - 5.5, -12, 5, 5, 1, "boca")
            for z in (-7, 3): tubo(k, x, yt - 3, z, 11, 2, "liana", "z")
            corola(k, x, yt - 7, 4, 1, 6, 6, (-s * 1.2, math.pi), 1.9, "hojon", LOBULOS)
        for s in E.a:
            x, g = s * M.sx, M.bg
            cj(E.a[s], x, yt + 3, 0, g, M.bl, g, "eiche")
            cj(E.m[s], x, E.ym, 0, g + 1, M.bm - 1, g + 1, "liana")
            corola(E.m[s], x, E.ym - 1, 0, g * .5, 6, 6, GIROS, .4, mats, LOBULOS)
            cj(E.m[s], x, E.ym + M.bm - 3, -.5, g + 3, 5, g + 3, "eiche")
            garras(E.m[s], x, E.ym + M.bm + 1, -g * .5 - 1, g, 3, 2, 3, -.2)
        gorro, mochila, bufanda = (0, y - hh - .3, hz, 1.45), (0, yt + 3, -f + 3, 1.5), (0, y - .5, hz, 1.6)
    else:  # senor del roble
        cj(t, 0, yb - 7, 0, w * .5, 8, d - 4, "liana")
        cj(t, 0, yt + 7, 0, w * .72, h - 12, d - 1, "eiche")
        cj(t, 0, yt, 1, w, 11, d + 1, "eiche")
        for s in (-1, 1):
            hoja(t, s * 9.5, yt + 2, f - 1, 11, 13, (-.05, 0, s * .12), "hojon2", LOBULOS, 2)
            for i in range(3): cj(t, s * (4 + i * .5), yb - 8 + i * 2.6, f + 1.5, 6 - i, 2, 3, "liana", (0, 0, s * .35))
        placa(E, 0, yt + h * .72, f - 1.5, "marca", 6)
        corola(t, 0, yb - 3, 0, 6.5, 9, 11, vueltas(8), .42, mats, LOBULOS)
        for s in (-1, 1):
            x = s * w * .52
            cj(t, x, yt - 4, 1, 13, 7, 15, "melena", (0, 0, s * .22))
            corola(t, x, yt, 1, 5, 8, 10, [-s * q for q in (math.pi / 2, .7, 2.4)], 1.45, "hojon", LOBULOS)
            corola(t, x, yt - 2.5, 1, 3, 7, 9, [-s * q for q in (math.pi / 2, .5, 2.6)], 2.0, "hojon2", LOBULOS)
        y = yt + 4
        cj(b, 0, y - hh, hz, hw, hh, hd, "cara_roble")
        rostro(E, "cara_roble", hw, hh)
        for s in (-1, 1): cj(b, s * 2.9, y - hh * .78, hz - hd / 2 - 1, 5, 2, 2, "eiche", (0, 0, s * .3))
        cj(b, 0, y - hh * .5, hz - hd / 2 - 1.2, 2, 4, 2, "eiche")
        q = b.hija("barba", (0, y - 3, hz - hd / 2 + .5))
        for i, (x, l) in enumerate(((-4, 4), (4, 4), (-2, 6), (2, 6), (0, 8))): hoja(q, x, y - 3 - .3 * i, hz - hd / 2 - .4 - .5 * (i > 1) - .5 * (i > 3), 5, l, (-.18, 0, x * .05), "savia_hoja" if i == 4 else "hojon")
        q = b.hija("copa", (0, y - hh, hz))
        cj(q, 0, y - hh - 1.5, hz, hw + 2, 3, hd + 2, "eiche")
        for i, a in enumerate(vueltas(7, .45)):
            l = 6 + 3 * (i % 2)
            u, v = -math.sin(a) * hw * .5, -math.cos(a) * hd * .5
            cj(q, u, y - hh - 1 - l, hz + v, 2, l, 2, "eiche", (math.cos(a) * .22, 0, -math.sin(a) * .22), (u, y - hh - 1, hz + v))
        for a in (.9, -.9, 2.4): corola(q, 0, y - hh, hz, 6, 5, 6, (a,), 2.2, "hojon", LOBULOS)
        x, g = -M.sx, M.bg
        cj(E.a[-1], x, yt + 2, 0, g, M.bl - 1, g, "eiche")
        m = E.m[-1]
        cj(m, x, E.ym - 1, 0, g - 2, 5, g - 2, "liana")
        corola(m, x, E.ym, 0, 3.5, 8, 8, vueltas(5, .3), .55, mats, LOBULOS)
        for ancho, y0, l in ((9, 3, 11), (12, 4.5, 8), (13, 6, 5)): cj(m, x, E.ym + y0, 0, ancho, l, ancho, "capullo")
        garras(m, x, E.ym + 12.5, -4.5, 8, 3, 3, 5, -.25)
        garras(m.hija("pulgar", (x + 5, E.ym + 9, 2)), x + 5, E.ym + 12, 3, 0, 1, 3, 4, .2)
        x = -x
        cj(E.a[1], x, yt + 2, 0, g, M.bl - 1, g, "eiche")
        corola(E.a[1], x, yt + 5, 0, 3.8, 7, 8, GIROS, .35, mats, LOBULOS)
        cj(E.m[1], x, E.ym - 1, 0, g - 1, 7, g - 1, "liana")
        corola(E.m[1], x, E.ym + 1, 0, 3, 6, 6, vueltas(5), .7, "hojon", LOBULOS)
        latigo(E.m[1], x, E.ym + 5, 0, 6, 8, 5, ((-.35, 0, -.2), (-.6, 0, -.35), (-.75, 0, .1), (-.8, 0, .5), (-.7, 0, .5)))
        for i, (x, l) in enumerate(((-8, 20), (8, 21), (-1, 24))):
            hoja(t.hija(f"liana_{i}", (x, yt + 1, -f + 2 + .8 * (i == 2))), x, yt + 1, -f + 2 + .8 * (i == 2), 13, l, (.16, 0, -x * .012), ("hojon2", "hojon2", "hojon")[i], LOBULOS)
        gorro, mochila, bufanda = (0, y - hh - 1.2, hz, 1.7), (0, yt + 2, -f + 3.6, 2), (0, y - .5, hz * .7, 1.75)
    c.marcas.append(("boca", "frente", lambda i, j: "luz" if n == 3 else None))
    if n > 1: c.acentos += [nudo((M.lx, yb + M.lp * .2, -M.lg / 2), "frente", M.lg * .26, M.lg * .3), nudo((-M.sx, yt + M.bl * .6, -M.bg / 2), "frente", M.bg * .28, M.bg * .34)]
    return acabar(E, gorro, mochila, bufanda, torso=.3 if n else .15, cabeza=.45, brazo=-.35, copa=(0, 0, 0, .12, 0, 0), **({"barba": (0, 0, 0, -.35, 0, 0)} if n == 4 else {}))


# Minero

def tubo(p, x, y, z, D, l, mat, eje="y"):  # con y baja; con x o z avanza
    D, l = R(D), R(l)
    for u, v in dict.fromkeys([(D, R(D * .45)), (R(D * .8), R(D * .8)), (R(D * .45), D)] if D > 3 else [(D, D)]):
        if eje == "y": p.caja(x - u / 2, y, z - v / 2, u, l, v, mat)
        elif eje == "z": p.caja(x - u / 2, y - v / 2, z, u, v, l, mat)
        else: p.caja(x, y - u / 2, z - v / 2, l, u, v, mat)


def chimenea(t, x, y, z, D, l, corona=1.6):
    tubo(t, x, y - l, z, D, l, "pizarra")
    a = max(2, R(l * .28))
    tubo(t, x, y - l - .5, z, D * corona, a, "cobre")
    tubo(t, x, y - l + a - .5, z, D * corona * .8, 1, "laton")
    w = R(D * corona * .55)
    t.caja(x - w / 2, y - l - .8, z - w / 2, w, 1, w, "hollin")


def carbonera(p, x, y, z, w, d, semilla, alto=3):
    cj(p, x, y - alto * .35, z, w, alto * .6 + 1, d, "mena")
    for i in range(3 + (w > 12) * 2):
        g = max(2, alto * (.75 + .5 * azar(i, semilla)))
        cj(p, x + (azar(i, semilla, 1) - .5) * (w - g), y - alto * .4 - g * .45, z + (azar(i, semilla, 2) - .5) * max(0, d - g), g, g, g, "mena", (azar(i, 3) * .8, azar(i, 4) * 1.4, azar(i, 5) * .6))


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


def hoja_pico(m, x, y, z, g, l, s):  # s = 1, hacia abajo
    q = sub(m, "k", (x, y, z), (s * .25, 0, 0))
    a = R(l * .5)
    cj(q, x, y - (s < 0) * a, z, max(1, g - 1), a, g, "hierro")
    r = sub(q, "k", (x, y + s * (a - .5), z), (s * .35, 0, 0))
    b = R(l * .35)
    cj(r, x, y + s * (a - .5) - (s < 0) * b, z, max(1, g - 2), b, max(1, g - 1), "hierro")
    cj(r, x, y + s * (a + b - 1) - (s < 0) * R(l * .25), z + .3, max(1, g - 3), R(l * .25), max(1, g - 2), "hierro")


def pico(m, x, y, z, g):
    cj(m, x, y - g / 2 - 1, z, g + 1, g + 2, g + 1, "fleje")
    for s in (-1, 1): hoja_pico(m, x, y + s * g / 2, z, g, g * 2 + 3, s)


def martillo(m, x, y, z, g, contra=False):
    D, l = R(g * 1.6) + 1, g * 2 + 1
    y0 = y - g - (0 if contra else 1)
    tubo(m, x, y0, z - g * .6, D, l, "pizarra")
    for v in (y0, y0 + l - 2): tubo(m, x, v, z - g * .6, D + 1, 2, "hierro")
    tubo(m, x, y0 + l / 2 - 1, z - g * .6, D + 1, 1 + (g > 5), "cobre")
    if contra: hoja_pico(m, x, y0, z - g * .6, g, g * 2 + 2, -1)


def garfios(m, x, y, z, g, n=3):
    tubo(m, x, y, z - 1, g + 3, 2, "fleje", "z")
    for i in range(n):
        a = i * 2 * math.pi / n + math.pi / 2
        u, v = x + math.cos(a) * g * .55, y - math.sin(a) * g * .55
        q = sub(m, "k", (u, v, z - 1), (math.sin(a) * .35, math.cos(a) * -.35, 0))
        l, w = g + 2, max(2, g * .55)
        cj(q, u, v - w / 2, z - 1 - l / 2, w, w, l, "garfio")
        r = sub(q, "k", (u, v, z - l), (math.sin(a) * -.8, math.cos(a) * .8, 0))
        cj(r, u, v - w / 2 + .5, z - l - l * .4, max(1, w - 1), max(1, w - 1), l * .8, "garfio")
        cj(r, u, v - w / 2 + 1, z - l - l * .9, max(1, w - 2), max(1, w - 2), l * .4, "garfio")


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


def barrenero(tam):
    medida, D, l, g, bl, bm, sx = {
        "diminuto": (dict(lp=4, th=5, tw=9, td=6, lx=2.75, lg=2), 5, 7, 2, 2, 2, 6),
        "pequeno": (dict(lp=9, th=12, tw=10, td=6, lx=3, lg=3), 6, 9, 3, 6, 4, 7.5),
        "ancho": (dict(lp=8, th=14, tw=18, td=10, lx=5, lg=5), 9, 13, 5, 6, 5, 13),
        "grande": (dict(lp=8, th=16, tw=19, td=12, lx=6, lg=6), 10, 15, 6, 8, 6, 14),
        "coloso": (dict(lp=15, th=19, tw=19, td=11, lx=6, lg=6), 11, 18, 6, 14, 10, 14)}[tam]
    E = esqueleto("barrenero", tam, 0, hz=-medida["td"] / 2 + 1, **medida)
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    pierna_bruta(E, 2 if n == 0 else 3)
    torso_bruto(E, w, h, d, abdomen=0 if n == 0 else 3 if n in (1, 4) else 2)
    placa(E, 0, *((yt + h * .7, f - 1.2) if n == 0 else (yt + h * .52, f - max(2, d * .25))), "chapa")
    canto(t, 0, yt - h * .12, d * .3, w * .8, h * .6, d * .8, mat="coraza")
    r = max(3, R(w * .32))
    tubo(t, 0, yt + h * .2, d * .7, r + 2, 2, "laton", "z")
    cj(t, 0, yt + h * .2 - r / 2, d * .7 + 1.6, r, r, 1, "nucleo")
    for s in (-1, 1):
        if n: chimenea(t, s * w * .28, yt + h * .1, d * .6, max(2, R(w * .15)), h * .5, 1.6)
    z, y = f - D * .15, yt + D * .3
    b.pivote = (0, y, f + 1)
    canto(b, 0, y - D * .85, z, D + 1, D, D, mat="coraza")
    hw, hh = D - 1, max(3, R(D * .55))
    cj(b, 0, y - D * .45, z - D * .5 - .4, hw, hh, 2, "careta")
    rostro(E, "careta", hw, hh, alto=.2)
    cj(b, 0, y - D * .6, z - D * .5 - .8, D + 1, max(1, D // 5), 3, "laton", (.15, 0, 0))
    for i in range(2): cj(b, 0, y + D * (.08 + .13 * i), z - D * .32 - i * .6, D * (.8 - .25 * i), max(1, R(D * .16)), D * .5, "reja")
    q = b.hija("craneo", (0, y - D * .7, z), (-.85, 0, 0))
    tubo(q, 0, y - D * .7, z - D * .35, D, D * .4, "colada", "z")
    broca(q, 0, y - D * .7, z - D * .35, g, "broca_cabeza", D, l * .8)
    for s, nombre in ((-1, "broca"), (1, "broca_izq")):
        brazo_bruto(E, s, sx, yt + 2 + g * .3, -1, g, bl, bm, lambda m, x, y, z, g, nombre=nombre: broca(m, x, y, z, g, nombre, D, l))
        E.m[s].giro = (.75, 0, 0)
        a = max(1, g // 3)
        for i in range(2):
            for j in range(3): cj(E.a[s], s * (sx + (g + 5) / 2), yt + 2 + i * (a + 1.4), -1 + (j - 1) * (a + 1.6), 1, a, a, "laton")
    gorro, mochila, bufanda = (0, y - D * .9, z, D * .17), (0, yt + 1, d * .7 + 1.5, max(.75, w * .085)), (0, y - .5, f + 2, max(.8, w * .1))
    lumbre(E)
    return acabar(E, gorro, mochila, bufanda, torso=.2, brazo=.1, cabeza=.3, antebrazo_der=(0, 0, 0, .45, 0, 0), antebrazo_izq=(0, 0, 0, .35, 0, 0))


def minero(tam):
    medida = {"diminuto": dict(lp=5, th=5, tw=9, td=7, lx=2.75, lg=3, hz=-.5), "pequeno": dict(lp=11, th=11, tw=11, td=6, lx=2.9, lg=3, hz=-1),
              "ancho": dict(lp=8, th=14, tw=19, td=10, lx=5.5, lg=6, hz=-2), "grande": dict(lp=8, th=15, tw=21, td=14, lx=6.5, lg=7, hz=-5),
              "coloso": dict(lp=16, th=19, tw=21, td=12, lx=6.5, lg=6, hz=-4)}[tam]
    E = esqueleto("minero", tam, 0, **medida)
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d, f = M.tw, M.th, M.td, -M.td / 2
    pierna_bruta(E, 2 if n == 0 else 3)
    if n == 0:  # vigia
        canto(t, 0, yt - .5, 0, w, h + 1, d, mat="coraza")
        placa(E, 0, yt + 3, f - .8, "chapa")
        b.pivote = (0, yt, -.5)
        canto(b, 0, yt - 9, -.5, 12, 9, 10, mat="pizarra")
        cj(b, 0, yt - 1.7, -.5, 11, 2, 10, "coraza")
        cj(b, 0, yt - 5.5, .5, 13, 2, 7, "coraza")
        for x, y, D, l in ((-2.5, -5.2, 6, 3), (2.7, -6.2, 4, 2), (3.4, -2.9, 3, 2), (.6, -2.2, 2, 1.5), (.4, -8, 2, 1.5)):
            tubo(b, x, yt + y, -5.2 - l, D, l + 1, "laton", "z")
            cj(b, x, yt + y - (D - 2) / 2, -5.5 - l, max(1, D - 2), max(1, D - 2), 1, "ascua")
        k = b.hija("casco", (0, yt - 9, 0))
        for i, (x, z, l) in enumerate(((0, -2, 5), (-3, 0, 4), (3.2, .5, 5), (0, 2.5, 6), (-2.5, 3.5, 4))): pua(k, x, yt - 8, z, 2, l, (-z * .12, 0, x * .13), ("hierro", "coraza")[i % 2])
        for s in (-1, 1): brazo_bruto(E, s, 6.5, yt + 1, 0, 2, 2, 3, broca if s < 0 else garfios)
        gorro, mochila, bufanda = (0, yt - 8.8, -.5, 1.2), (0, yt, d / 2 + .5, .75), (0, yt - .3, -.3, 1.05)
    elif n == 1:  # cuchilla
        torso_bruto(E, w, h, d)
        placa(E, 0, yt + 3.2, f - 2.2, "chapa")
        b.pivote = (0, yt, -.5)
        cj(b, 0, yt - 2, 0, 3, 3, 3, "colada")
        y = yt - 1
        cj(b, 0, y - 6, -1, 5, 6, 5, "careta")
        cj(b, 0, y - 1.5, -2.2, 3, 3, 3, "coraza")
        rostro(E, "careta", 5, 6)
        k = b.hija("casco", (0, y - 5, 0))
        cj(k, 0, y - 6.5, -3.3, 1, 5, 2, "laton")
        corola(k, 0, y - 3, -.5, 2.6, 4, 11, (.75, -.75), 2.75, "coraza")
        corola(k, 0, y - 2.5, 0, 2.6, 4, 9, (1.7, -1.7), 2.4, "acero")
        corola(k, 0, y - 3, .5, 2.2, 5, 13, (math.pi,), 2.8, "acero")
        corola(k, 0, y - 3, .5, 2.4, 4, 10, (2.4, -2.4), 2.6, "coraza")
        for s in (-1, 1):
            brazo_bruto(E, s, 8, yt + 2, 0, 3, 3.5, 5, pico if s < 0 else martillo, 3)
            chimenea(t, s * 2.5, yt + 5, 4, 2, 7, 1.6)
        gorro, mochila, bufanda = (0, y - 6, -1, .85), (0, yt + 1.5, d / 2 + 1.5, .95), (0, y - .3, -.5, .9)
    elif n == 2:  # fauces
        torso_bruto(E, w, h, d, abdomen=2)
        placa(E, 0, yb - 3.2, f - 1.8, "chapa")
        b.pivote = (0, yt + 3, 0)
        cj(b, 0, yt - 6, -1.5, 5, 13, 7, "nucleo")
        for q, s in (("fauce_der", -1), ("fauce_izq", 1)):
            j = b.hija(q, (s * 5, yt, 3), (0, -s * .12, 0))
            canto(j, s * 4.6, yt - 7, -2, 8, 15, 11, mat="fleje")
            cj(j, s * 5, yt - 8, -2, 5, 2, 9, "coraza")
            canto(j, s * 5.2, yt - 4.5, -7, 6, 10, 3, mat="coraza")
            cj(j, s * 4.9, yt - 2.6, -9.1, 4, 2, 1, "ascua", (0, 0, s * .4))
            cj(j, s * 5, yt - 4.3, -9.3, 6, 2, 2, "hierro", (0, 0, s * .4))
            for i in range(5): pua(j, s * 1.6, yt - 5 + i * 2.8, -7, 2, 3.5, (.25, 0, -s * math.pi / 2), "garfio")
            for i in range(4): pua(j, s * 5.5, yt - 5.5 + i * 1, -4 + i * 2.6, 2, 5 - i * .5, (-.2 * i, 0, s * .35), "hierro")
        for s in (-1, 1):
            brazo_bruto(E, s, 13.5, yt + 3, 0, 5, 5, 6, martillo if s < 0 else garfios, 3)
            chimenea(t, s * 6, yt + 5, 6, 4, 10 + 2 * (s < 0), 1.6)
        gorro, mochila, bufanda = (0, yt - 7.5, -1.5, 1.6), (0, yt + 2, 7, 1.4), (0, yt + 6.5, -1.5, 1.75)
    elif n == 3:  # clamor
        torso_bruto(E, w, h, d, abdomen=2)
        canto(t, 0, yt - 3, 3, w * .8, 9, d * .8, mat="colada")
        placa(E, 0, yb - 3, f - 2.6, "chapa", 5)
        b.pivote = (0, yt + 2, -4)
        canto(b, 0, yt - 9, -6, 14, 8, 11, mat="coraza")
        cj(b, 0, yt - 3, -5, 12, 7, 8, "nucleo")
        for s in (-1, 1): canto(b, s * 6, yt - 4, -6, 3, 8, 10, mat="fleje")
        for i in range(5): pua(b, (i - 2) * 2.3, yt - 2, -10.8, 2, 3 + (i % 2 == 0), (math.pi, 0, 0), "garfio")
        q = b.hija("quijada", (0, yt + 3, -2), (.3, 0, 0))
        canto(q, 0, yt + 3, -6, 13, 4, 10, mat="fleje")
        for i in range(4): pua(q, (i - 1.5) * 2.8, yt + 4, -10.3, 2, 4, (0, 0, 0), "garfio")
        tubo(b, 0, yt - 6, -13, 6, 3, "laton", "z")
        cj(b, 0, yt - 8, -13.4, 4, 4, 1, "ascua")
        for s in (-1, 1): cj(b, s * 3.2, yt - 9.6, -12, 7, 2, 4, "hierro", (0, 0, s * .3))
        k = b.hija("casco", (0, yt - 9, -4))
        for x, z, l in ((0, -6, 6), (-3.5, -4, 7), (3.5, -4, 7), (-5.5, -1, 6), (5.5, -1, 6)): pua(k, x, yt - 7.5, z, 3, l, (-.25, 0, x * .08), "hierro")
        for x, g, l in ((-5, 4, 11), (0, 5, 14), (5, 4, 10)): chimenea(t, x, yt, 7, g, l, 1.6)
        for s in (-1, 1): brazo_bruto(E, s, 14.5, yt + 4, -1, 6, 5, 6, pico if s < 0 else garfios, 3)
        gorro, mochila, bufanda = (0, yt - 9.3, -6, 1.75), (0, yt + 3, 9, 1.5), (0, yt + 3.5, 1.5, 1.95)
    else:  # rey de la forja
        torso_bruto(E, w, h, d)
        cj(t, 0, yt + h * .55, f - .6, 9, 6, 3, "hogar")
        placa(E, 0, yt + 5.5, f - 5, "chapa", 6)
        for s in (-1, 1): cj(t, s * 6, yb, f + 1, 6, 8, 2, "fleje", (-.12, 0, -s * .14))
        cj(t, 0, yb, f - .5, 5, 11, 2, "coraza", (-.08, 0, 0))
        y = yt + 1
        b.pivote = (0, y, -3)
        canto(b, 0, y - 3, -2, 13, 5, 10, mat="colada")
        canto(b, 0, y - 10, -4, 11, 10, 10, mat="careta")
        cj(b, 0, y - 11, -3.5, 7, 3, 11, "coraza")
        cj(b, 0, y - 6.5, -9.3, 9, 2, 1, "ascua")
        cj(b, 0, y - 5, -9.3, 1, 4, 1, "ascua")
        for s in (-1, 1):
            cj(b, s * 3.2, y - 8.4, -9.5, 6, 2, 2, "hierro", (0, 0, s * .28))
            cj(b, s * 3, y - 4, -8.8, 4, 6, 2, "fleje", (0, 0, s * .2))
        for i in range(3): cj(b, 0, y - .5 + i * 1.6, -8 - i * .4, 8 - i * 2.4, 2, 4, "reja")
        k = b.hija("casco", (0, y - 9, -3))
        for s in (-1, 1):
            q = sub(k, "k", (s * 5, y - 7, -2), (.15, 0, s * .75))
            cj(q, s * 5, y - 14, -2, 3, 8, 4, "hierro")
            r = sub(q, "k", (s * 5, y - 13.5, -2), (.25, 0, -s * .75))
            cj(r, s * 5, y - 21, -2, 2, 8, 3, "hierro")
            cj(r, s * 5, y - 25, -1.5, 1, 5, 2, "garfio")
        for i in range(3): pua(k, 0, y - 10, -7 + i * 3.5, 2, 7 - i, (-.3 - .3 * i, 0, 0), "coraza")
        for s in (-1, 1):
            x = s * 15.5
            brazo_bruto(E, s, 15.5, yt + 5, 0, 6, 10, 9, broca if s < 0 else lambda *a: martillo(*a, True))
            tubo(E.a[s], x, yt - 3, 0, 10, 4, "coraza")
            tubo(E.a[s], x, yt - 6, 0, 8, 4, "colada")
            tubo(E.a[s], x, yt - 7, 0, 9, 1, "cobre")
            cj(E.a[s], x, yt - 7.3, 0, 5, 1, 5, "nucleo")
            for r in (-.9, 0, .9): pua(E.a[s], x + s * 3, yt + 2, 0, 2, 10, (r, 0, s * 1.2), "hierro")
            chimenea(t, s * 5, yt + 6, 10, 5, 17 + 3 * (s < 0), 1.6)
        k = t.hija("cesta", (0, yt + 9, 9))
        cj(k, 0, yt + 9, 12, 15, 9, 6, "fleje")
        carbonera(k, 0, yt + 9, 12, 13, 5, n, 4)
        gorro, mochila, bufanda = (0, y - 10.3, -4, 1.7), (0, yt + 3, 10, 1.9), (0, y - .5, -3, 2)
    lumbre(E)
    return acabar(E, gorro, mochila, bufanda, torso=.2 if n else .1, brazo=.1, cabeza=.35, antebrazo_der=(0, 0, 0, .5, 0, 0), antebrazo_izq=(0, 0, 0, .4, 0, 0))


TIPOS = {"lehmling": (barro, "pequeno"), "silberling": (plata, "pequeno"), "steinriese": (piedra, "coloso"), "eichenriese": (roble, "coloso"), "minero": (minero, "pequeno"), "barrenero": (barrenero, "ancho")}
A_MANO = {"lehmling": lehmling, "silberling": silberling}


def cuerpo(tipo, tam):
    f, suyo = TIPOS[tipo]
    c = A_MANO[tipo]() if tam == suyo and tipo in A_MANO else f(tam)
    c.nombre = f"{tipo}_{tam}"
    return separar(c)


CUERPOS.update({f"{t}_{g}": (lambda t=t, g=g: cuerpo(t, g)) for t in TIPOS for g in TAMANOS})


def hornear(nombre):  # (sitios, medida, piel, brillo)
    cuerpo = CUERPOS[nombre]()
    for medida in ((128, 128), (256, 128), (256, 256), (512, 256)):
        try: sitios = empaquetar([c for _, c in cuerpo.cajas()], *medida)
        except AssertionError: continue
        return sitios, medida, *pintar(cuerpo, sitios, *medida)
    raise AssertionError(f"{nombre}: no cabe la textura")
