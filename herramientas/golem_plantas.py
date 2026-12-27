"""Los golems en sus cinco tamanos. Una tabla de medidas dice la planta (cuanto mide cada parte) y una funcion por tipo la
viste con lo suyo: tapa y asas, cuerna y capa, losas y guijarros, copa y raices. Los cuerpos hechos a mano de golem_cuerpo.py
siguen siendo los de su tamano de siempre."""
from collections import namedtuple
from types import SimpleNamespace
import numpy as np
from golem_cuerpo import (CUERPOS, LADOS, Cuerpo, azar, eichenriese, lado, lehmling, losas, matrices, mella, nudo, ondas, raya, separar,
                          silberling, steinriese, tracht, zona)

# pierna: largo, sitio y grueso; torso: ancho, alto, fondo; cabeza: ancho, alto, fondo y cuanto se adelanta; brazo: sitio, grueso, largo de cada mitad
Medidas = namedtuple("Medidas", "lp lx lg tw th td hw hh hd hz sx bg bl bm")
PLANTAS = {
    "diminuto": Medidas(4, 2.5, 3, 9, 5, 7, 10, 7, 9, 0, 5.75, 2, 2, 3),       # casi una cabeza con patas
    "pequeno": Medidas(11, 2.5, 3, 9, 11, 6, 8, 7, 7, 0, 6.25, 3, 5, 5),       # humano y esbelto
    "ancho": Medidas(9, 6, 5, 19, 13, 8, 8, 7, 7, -1, 12.25, 5, 7, 7),         # una puerta con hombros
    "grande": Medidas(8, 6, 7, 18, 16, 15, 10, 7, 9, -6, 12.75, 7, 8, 8),      # macizo
    "coloso": Medidas(16, 7.5, 9, 26, 20, 17, 12, 9, 11, -7, 18, 9, 11, 13)}
TAMANOS = list(PLANTAS)


def R(v): return max(1, round(v))


def cj(p, x, y, z, w, h, d, mat, giro=None, pivote=None):
    """Caja centrada en x y z, con y arriba; con giro, suelta."""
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
    """La placa con el sello encima, centrada en x, y con la cara en z."""
    k = lado or (4 if E.c.sello[0] == 3 else 5)
    E.t.caja(x - k / 2, y - k / 2, z, k, k, 2 if E.c.coloso else 1, mat)
    E.t.hija("sello", (x, y, z - .1))


def ojos(E, mat, w, j, alto=2, ancho=None, fondo=None):
    """Dos ojos en una cara de ancho w, a partir de la fila j."""
    e = ancho or max(1, w // 5)
    m = max(1, (w - 2 * e) // 4)
    cols = {*range(m, m + e), *range(w - m - e, w - m)}
    E.c.marcas.append((mat, "frente", lambda i, k: "luz" if i in cols and j <= k < j + alto else fondo(i, k) if fondo else None))


def bajo(c, postura, piezas):
    """La y mas honda a la que llegan esas piezas y sus hijas en una postura."""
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


def acabar(E, sombrero, mochila, bufanda, pierna=-.5, espinilla=.5, torso=.22, brazo=-.35, cabeza=.32, **mas):
    """Pone los pies en el suelo, coloca la ropa y calcula la postura de apagado: rodillas flojas y el cuerpo caido."""
    c, piernas = E.c, list(E.p.values())
    dy = 24 - bajo(c, None, piernas)
    for q in c.piezas:
        q.pivote = (q.pivote[0], q.pivote[1] + dy, q.pivote[2])
        q.cajas = [k._replace(y=k.y + dy) for k in q.cajas]
    c.acentos = [lambda k, f, P, *a, pon=pon: pon(k, f, P - np.array([0, dy, 0]), *a) for pon in c.acentos]
    pos = {q.nombre: q.pivote for q in c.piezas}
    if E.n == 0:  # a los diminutos, tallas propias: que se les vea la cara y el sello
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


# ---------------------------------------------------------------- barro

def barro(tam):
    """Vasijas con patas: panza por pisos, asas, tapa, y alguien que mira por la boca."""
    E = esqueleto("lehmling", tam, .12, **{"diminuto": dict(tw=10, th=7, td=10, hw=8, hd=8, hh=6)}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d = M.tw, M.th, M.td
    cj(t, 0, yt - .5, 0, w - 4, 2, d - 3, "engobe")
    cj(t, 0, yt + 1, 0, w, h - 3, d, "barro")
    cj(t, 0, yb - 2.25, 0, w - 3, 2, d - 3, "barro")
    if h > 8:  # la panza sale por los cuatro lados
        cj(t, 0, yt + 2.5, 0, w - 3, h - 6, d + 2, "barriga")
        cj(t, 0, yt + 3, 0, w + 2, h - 7, d - 3, "costado")
        if n > 2: cj(t, 0, yt + 4, 0, w - 7, h - 9, d + 4, "barriga")
    frente = -d / 2 - (0 if h <= 8 else 1 if n <= 2 else 2)
    placa(E, *((0, yt + h * .5) if n == 0 else (-w * .22, yt + h * .48)), frente - .75, "cuno")
    if n:  # la raja cosida
        x, k = w * .22, max(3, h // 4)
        c.acentos += [raya((x - .5, yt, 0), (x + .7, yt + h * .3, 0), (x - .4, yt + h * .5, 0), (x + .8, yt + h * .75, 0), (x, yb, 0), cara="frente", mats=("barriga", "barro"))]
        for i in range(k): cj(t, x + .5 * (i % 2), yt + 3 + (h - 6) * (i + .5) / k - .5, frente, 3 if n < 3 else 4, 1, 1, "grapa")
    # Boca, lo de dentro y la tapa
    r, hw, hd, hz = 2 + (n > 3), M.hw, M.hd, M.hz * .4
    if n == 1: cj(t, 0, yt - 2, 0, hw - 3, 2, hd - 2, "barro")
    y = yt - (2 if n == 1 else 0)
    for z, dd in ((-hd / 2 + .5, 1), (hd / 2 - .5, 1)): cj(b, 0, y - r, hz + z, hw, r, dd, "labio")
    for x in (-hw / 2 + .5, hw / 2 - .5): cj(b, x, y - r, hz, 1, r, hd - 2, "labio")
    g = 2 if n == 0 else 3 + (n > 3)  # lo que se ve de los ojos
    cj(b.hija("dentro", (0, y - r, hz)), 0, y - r - g, hz, hw - 2, g + 1, hd - 2, "hueco_lehm")
    ojos(E, "hueco_lehm", hw - 2, 0 if n == 0 else 1, 2 + (n > 3))
    yl = y - r - g + .5
    tapa = b.hija("tapa", (1, yl, hz + 1), (-.08, .2, .13))
    cj(tapa, 0, yl - 1, hz, hw + 1, 1 + (n > 3), hd + 1, "engobe")
    cj(tapa, 0, yl - 2, hz, hw - 2, 1, hd - 2, "barro")
    cj(tapa, 0, yl - 4 - (n > 3), hz, 2 + (n > 3), 2 + (n > 3), 2 + (n > 3), "barro")
    # Asas: del labio al hombro
    k, largo = 1 + (n > 2), max(2, R(M.sx - hw / 2 - (0 if n < 2 else M.bg / 2)))
    for _, s in LADOS:
        if n == 0: largo = 2
        t.caja(lado(s, hw / 2 - .25, largo), y - r + .5, hz - 1, largo, k, 2, "barro")
        t.caja(lado(s, hw / 2 + largo - k - .25, k), y - r + .75, hz - 1, k, R(yt + 1.5 - y + r), 2, "barro")
        if n >= 2: cj(E.a[s], s * M.sx, yt - .5, 0, M.bg + 2, 4 + (n > 3), M.bg + 2, "engobe")  # hombro de cuenco
        cj(E.a[s], s * M.sx, yt + 1, 0, M.bg, M.bl, M.bg, "barro")
        cj(E.m[s], s * M.sx, E.ym - .5, 0, M.bg - 1, M.bm, M.bg - 1, "barro")
        f = M.bg + (2 if s < 0 else 1)  # la mano derecha es mas gorda
        ym = E.ym + M.bm - f * .6
        cj(E.m[s], s * M.sx, ym, -.5, f, f, f, "barro")
        for i in range(2 + (n > 2)): cj(E.m[s], s * M.sx + (i - .5 - .5 * (n > 2)) * f * .42, ym + f - .5, -1, f * .36, f * .4, f * .5, "barro")
        c.acentos += [zona((s * M.sx + s * i, ym + f * .45, -.5 - f / 2), 1.1, -1, forma=(1, 1.4, 1), roto=0) for i in ((-1, 1) if f > 3 else (0,))]
        l2 = M.lp / 2
        cj(E.p[s], s * M.lx, yb - 1, 0, M.lg - 1, l2 + 1, M.lg - 1, "barro")
        if n: cj(E.e[s], s * M.lx, 24 - l2 - 1, 0, M.lg, 2 + (n > 3), M.lg, "barro")
        cj(E.e[s], s * M.lx, 24 - l2, 0, M.lg - 1, l2 - 1, M.lg - 1, "barro")
        cj(E.e[s], s * M.lx, 22 - (n > 3), -1, M.lg + 1, 2 + (n > 3), M.lg + 2, "barro")

    # El esmalte chorrea desde el hombro y desde el labio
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


# ---------------------------------------------------------------- plata

def plata(tam):
    """Ciervos de varas: peto trenzado, mascara de una ranura, cuerna, capa y faldon de hojas."""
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
    if n: cj(t, 0, yt - 2, 0, k + 1, 2, k + 1, "corteza")  # cuello
    y0 = yt - (2 if n else 0)
    # Cabeza
    hw, hh, hd, hz = M.hw - 2, M.hh, M.hd - 2, M.hz
    b.caja(-(hw - 2) / 2, y0 - hh, hz - hd / 2 + 1, hw - 2, hh, hd, "corteza")
    m = b.hija("mascara", (0, y0, hz - hd / 2), (-.06, 0, 0))
    cj(m, 0, y0 - hh, hz - hd / 2, hw, hh - 1, 2, "mascara")
    cj(m, 0, y0 - hh - 1, hz - hd / 2, hw - 2, 1, 2, "plata")
    cj(m, 0, y0 - 1, hz - hd / 2, hw - 2, 2, 2, "plata")
    med = {hw // 2} if hw % 2 else {hw // 2 - 1, hw // 2}
    c.marcas.append(("mascara", "frente", lambda i, j: "luz" if i in med and j >= 1 else 5 if j == 0 or i == 0 else 2 if min(abs(i - q) for q in med) == 1 else None))
    yc, alto = y0 - hh, {0: 4, 1: 5, 2: 5, 3: 6, 4: 9}[n]
    for s in (-1, 1):  # orejas y cuerna: la derecha, partida
        cj(b, s * (hw / 2 + 1), y0 - hh + 1, hz + 1, 3 + k, 2, k, "corteza", (0, s * .3, s * .28), (s * (hw / 2 - .5), y0 - hh + 2, hz + 1))
        x = s * (hw / 2 - 1)
        q = b.hija(f"cuerna_{'izq' if s > 0 else 'der'}", (x, yc, hz + 1), (-.12, 0, s * .5))
        cj(q, x, yc - alto, hz + 1, k, alto, k, "plata")
        cj(q, x, yc - alto - (alto - 2) * (1 if s > 0 else .6), hz + 1, k, (alto - 1) * (1 if s > 0 else .6), k, "plata", (.1, 0, -s * .45), (x, yc - alto + .5, hz + 1))
        cj(q, x, yc - alto * .6 - alto * .6, hz + 1, k, alto * .6, k, "plata", (.8, 0, s * .5), (x, yc - alto * .6, hz + 1))
        c.acentos += [zona((x, yc - alto * 2 + 2, hz + 1), 2 * k, 1.2, mats=("plata",), roto=.4)]
    # Hojas: capa, hombrera y faldon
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
        cj(t, s * M.sx / 2, yt - .5, 0, M.sx, k, k + 1, "plata", (0, 0, s * .1))  # clavicula
        cj(E.a[s], x, yt, 0, M.bg - 1, M.bl + 1, M.bg - 1, "plata")
        cj(E.m[s], x, E.ym - .5, 0, M.bg, M.bm * .5, M.bg, "corteza")
        cj(E.m[s], x, E.ym - .5 + M.bm * .5, 0, M.bg - 1, M.bm * .5, M.bg - 1, "corteza")
        if n: cj(E.m[s], x + s * M.bg * .4, E.ym - 3 * k, M.bg / 2 + .3, k, 4 * k, k, "corteza", (-.35, 0, s * .2), (x + s * M.bg * .4, E.ym + 1, M.bg / 2))
        for i in range(3 if n else 2):
            g = (i - 1 if n else i - .5) * max(1, M.bg * .36)
            cj(E.m[s], x + g, E.ym + M.bm - .5, 0, k, 2 + n * .6, k, "plata", (-.15, 0, -.2 * g / k), (x + g, E.ym + M.bm - .5, 0))
        # Patas de ciervo: las medidas del Silberling, encogidas o estiradas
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


# ---------------------------------------------------------------- piedra

def piedra(tam):
    """Piedras puestas unas sobre otras, que no se tocan: por las juntas asoma la magia. El brazo derecho es enorme."""
    E = esqueleto("steinriese", tam, .05, **{"diminuto": dict(hw=10, hh=7, hd=9), "pequeno": dict(tw=10, td=8), "ancho": dict(hh=6), "coloso": {}}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d = M.tw, M.th, M.td
    if n >= 2:  # dos pilares, el dintel de abajo y las losas encajadas entre ellos
        q = 5 if n == 3 else 4
        lw, lh, pw = 12, 11, (w - 12) / 2 + 1
        cj(t, 0, yb - q, 0, w, q, d - 1, "piedra")
        for s in (-1, 1):
            cj(t, s * (w - pw) / 2, yt - .5, 0, pw, R(h * .5), d + 1, "piedra")
            cj(t, s * (w - pw) / 2 * .98, yt - .5 + R(h * .5), 0, pw, h - q - R(h * .5) + 1, d, "piedra")
        cj(t, 0, yt, d * .15, w - 4, h - 2, d * .7, "piedra")
        y0 = yb - q - lh + .5
        losas(t, -6, y0, lw, lh, -d / 2 + .25)
        a, v = (lw - 6) // 2, (lh - 5) // 2
        t.hija("sello", (-6 + a + 2.5, y0 + v + 2.5, -d / 2 - .6))
        cj(t, 0, yt - 1.5, d * .2, w - 3, 3, d * .6, "piedra")
    else:  # una pila de piedras alrededor de la junta; la del medio lleva el sello
        cj(t, 0, yt + .5, 0, w - 4, h - .5, d - 3, "junta")
        if n:
            cj(t, .5, yb - 3, 0, w - 1, 3, d - 1, "piedra")
            cj(t, -.4, yt + 3, 0, w, 4, d, "piedra")
            cj(t, .3, yt, .3, w - 2, 2, d - 1, "piedra_clara")
            placa(E, -.4, yt + 5, -d / 2 - .6, "clave")
        else:
            cj(t, 0, yt + 1, 0, w, h - 1, d, "piedra")
            placa(E, 0, yt + 3, -d / 2 - .6, "clave")
    # Cabeza: hundida entre los hombros, con su losa
    hw, hh, hd, hz, k = M.hw, M.hh, M.hd, M.hz, 2 + (n > 3)
    y0 = yt + (3 if n >= 3 else 1 if n == 2 else 0)
    cj(b, 0, y0 - hh + 1, hz - 1, hw, hh - 2, hd, "cara_piedra")
    cj(b, 0, y0 - 1.5, hz - .5, hw - 2, 2, hd - 2, "piedra")
    cj(b, 0, y0 - hh - k + 1.5, hz - 1.5, hw + 2, k, hd + 1, "losa", (.1, 0, .05))
    ojos(E, "cara_piedra", hw, 1 + (n > 3) + (n == 0), 2, fondo=lambda i, j: 1 if j < 1 + (n > 3) else None)
    # Losas de los hombros, en uve; al mas chico no le caben
    if n:
        for q, s, lw, g in (("der", -1, 1.25, .28), ("izq", 1, .95, -.34)):
            lw, ld = R((M.sx + M.bg / 2 - hw / 2 + 3) * lw), R(max(d, M.bg) * .9 + 1)
            x = s * (hw / 2 - 1)
            r = t.hija(f"losa_{q}", (x, yt, 0), (.04 * -s, .05 * -s, g if n > 1 else g * .7))
            r.caja(lado(s, abs(x), lw), yt - 2 - (n > 2) - (n > 3), -ld / 2 - .5, lw, 2 + (n > 2) + (n > 3), ld, "losa" if s < 0 else "losa_rota")
    # Guijarros que flotan
    for i in range((1, 2, 3, 3, 3)[n]):
        x, y, z = ((M.sx + 2, yt - 5 - n, -1), (-M.sx - 1, yt - 7 - n, 2), (M.sx + 4, yt - 1 - n, 3))[i]
        g = 1 + (n > 0) + (n > 3) - (i == 2)
        cj(t.hija(f"guijarro_{i}", (x, y + g / 2, z), (.3 + i * .2, .5, -.2 * i)), x, y, z, g, g, g, "piedra_clara")
        fin = (x * 1.05, 24 - g * .6, -M.td / 2 - 3 + 4 * i)
        E.__dict__.setdefault("caidos", {})[f"guijarro_{i}"] = fin
    for _, s in LADOS:
        x, g, mat = s * M.sx, M.bg + (1 + (n > 1) if s < 0 else 0), "piedra" if s < 0 else "piedra_clara"
        cj(E.a[s], x, yt, 0, g, M.bl - .5, g, mat)
        cj(E.m[s], x, E.ym - 1.5, 0, max(1, g - 3), 3, max(1, g - 3), "junta")
        z = -.5 if s < 0 else 0
        cj(E.m[s], x, E.ym + .5, z, g + (s < 0), M.bm - 1, g + (s < 0), mat)
        if n and s < 0: cj(E.m[s], x, E.ym + M.bm - 1.5, z, g + 2, 2 + n * .7, g + 2, mat)
        if n > 1:
            for i in range(3 if s < 0 else 2): cj(E.m[s], x + (i - (1 if s < 0 else .5)) * g * .42, E.ym + M.bm + (n * .6 if s < 0 else -1), -g * .3, g * .32, 2 + n * .4, g * .45, mat)
        p, e, xp, l = E.p[s], E.e[s], s * M.lx, M.lp / 2
        cj(p, xp, yb, 0, M.lg - (n > 0), l - .5, M.lg - (n > 0), "piedra")
        if n: cj(e, xp, 24 - l - 1.25, 0, max(1, M.lg - 3), 2.5, max(1, M.lg - 3), "junta")
        cj(e, xp, 24 - l + .25, 0, M.lg + (n > 1), l - 1, M.lg + (n > 1), "piedra")
        cj(e, xp, 22 - (n > 3), -1, M.lg + 1 + (n > 1), 2 + (n > 3), M.lg + 3, "piedra")
    c.marcas.append(("losa_rota", "arriba", lambda i, j: "tenue" if n and i == R(5 + n) - (j // 2) % 3 else None))
    # Una veta, una grieta, cantos saltados y liquen
    if n:
        c.acentos += [raya((w / 2, yb - 4, 0), (w * .1, yb - 2.5, 0), (-w * .2, yb, 0), hondo=.1, canto=0, piel="veta", cara="frente", mats=("piedra",)),
                      raya((-1, yt, d / 2), (.5, yt + h * .25, d / 2), (-1, yt + h * .45, d / 2), (1.5, yt + h * .7, d / 2), cara="dorso", mats=("piedra",)),
                      raya((-M.sx - 2, E.ym + 1, 0), (-M.sx, E.ym + M.bm * .5, 0), (-M.sx + 2, E.ym + M.bm - 1, 0), hondo=.1, canto=0, piel="veta", cara="frente", mats=("piedra",))]
    r = 1 + n * .3
    c.acentos += [mella(q, r) for q in ((-M.sx - M.bg / 2 - 1, E.ym + 1, -M.bg / 2 - 1), (w / 2, yb - 3, -d / 2), (M.lx + M.lg / 2, 22, -M.lg / 2 - 2), (M.sx + M.bg / 2, yt, -M.bg / 2))]
    for q, r in (((M.sx + M.bg * .3, yt + 2, -M.bg / 2), 1.3 + n * .1), ((-M.sx, E.ym + 2, M.bg / 2 + 1), 1 + n * .25), ((w * .2, yt + 3, d * .5), 1 + n * .3), ((-hw * .3, y0 - hh - k + 1.5, hz), .8 + n * .3)):
        c.acentos += [zona(q, r, .3, "liquen", ("piedra", "piedra_clara", "losa"), roto=1)]
    c = acabar(E, (0, y0 - hh - k + 1.8, hz - 1.5, (hw + 2.5) / 8), (0, yt + 2, d / 2 + .6, min(w * .8 / 8, h / 11)), (0, min(y0, yt + .5), hz * .6, (hw + 1.5) / 8), brazo=-.3, torso=.2)
    G, u = matrices(c, c.inerte)["torso"]
    for q, fin in E.caidos.items():
        v = G.T @ (np.array(fin) - u) - np.array(next(p.pivote for p in c.piezas if p.nombre == q))
        c.inerte[q] = (*v, 0, 0, 0)
    return c


# ---------------------------------------------------------------- roble

def roble(tam):
    """Arboles que andan: tronco retorcido, copa, barba de musgo y raices por pies."""
    E = esqueleto("eichenriese", tam, .13, **{"diminuto": dict(tw=9, th=5, hh=6, hw=9, hd=8), "pequeno": dict(tw=8), "ancho": dict(tw=18)}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d = M.tw, M.th, M.td
    pisos = max(1, R(h / 5.5))
    for i in range(pisos):
        a = h / pisos
        cj(t, 0, yt + a * i - .5, 0, w + (i == 0) - (i == pisos - 1), a + 1, d + (i == 0), "eiche", (0, (.1, -.12)[i % 2] * (1 if n != 2 else .4), 0))
    z = -d / 2 - 1
    if n >= 2:  # dos raices cruzadas cierran el tronco
        cj(t, 0, yt + 1, z + 1, w * .7, h - 2, 3, "eiche")
        for g, v in ((.7, 0), (-.62, .5)): cj(t, -.5, yt - 1, z + v, 3, h + 2, 3, "eiche", (0, 0, g))
        placa(E, -.5, yt + h * .55, z - 1.9 - (n > 2), "marca")
    else:
        if n: cj(t, .5, yt + 1, -d / 2 - .3, 2, h - 1, 2, "eiche", (0, 0, .5))
        placa(E, 0 if n == 0 else -.5, yt + h * .5, -d / 2 - (2.2 if n else 1.1), "marca")
    # Cabeza
    hw, hh, hd, hz = M.hw, M.hh, M.hd, M.hz
    y0 = yt + (3 if n > 2 else 0)
    cj(b, 0, y0 - hh, hz, hw, hh, hd, "cara_roble")
    if n > 2: cj(b, 0, y0 - hh + 1, hz + hd * .6, hw - 3, hh - 1, hd * .8, "eiche")
    for s in (-1, 1): cj(b, s * (hw * .27 + .2), y0 - hh - 1.5, hz - .5, hw * .5 + .5, 2 + (n > 3), hd, "eiche", (0, 0, -s * .14))
    k = 1 + (n > 1)
    cj(b, 0, y0 - hh * .45, hz - hd / 2 - 1, k, k, 3, "eiche", (.3, .1, 0))
    for s, l in ((-1, 3 + n), (1, 2 + n * .7)): cj(b, s * hw * .4, y0 - hh - l, hz, k, l, k, "eiche", (0, 0, s * .45), (s * hw * .4, y0 - hh, hz))
    e = 1 + (n > 0)
    jo, io = (2 if n > 0 else 1), {*range(1, 1 + e), *range(hw - 1 - e, hw - 1)}
    c.marcas.append(("cara_roble", "frente", lambda i, j: "luz" if i in io and jo <= j < jo + 2 else 1 if any(abs(i - q) <= 1 for q in io) and jo - 1 <= j <= jo + 2 else None))
    f = hz - hd / 2
    barba = b.hija("barba", (0, y0 - 1.5, f), (.04, 0, 0))
    barba.caja(-(hw - 1) / 2, y0 - 1.5, f - .4, hw - 1, 2 + (n > 0) + (n > 3), 0, "musgo_roble")
    if n:
        for s, l in ((-1, 4 + n * 1.5), (1, 3 + n)): cj(barba, s * (hw / 2 + .3), y0 - 2, f + .3, 1 + (n > 1), l, 1 + (n > 1), "musgo_roble")
    # Copa: en los chicos es el pelo; en los grandes, la joroba
    padre = b if n < 3 else t
    kz = hz if n < 3 else d * .25
    ky = y0 - hh - 1 if n < 3 else yt + 1
    copa = padre.hija("copa", (0, ky, kz), (-.08, 0, 0))
    cw, ch, cd = {0: (12, 4, 11), 1: (11, 5, 10), 2: (13, 5, 10), 3: (26, 7, 18), 4: (32, 10, 22)}[n]
    cj(copa, 0, ky - ch + (1 if n < 3 else 0), kz + .5, cw, ch, cd, "hoja_roble")
    cj(copa, -.5, ky - ch - 2 - (n > 3), kz + 1, cw * .62, 4 + (n > 3), cd * .66, "hoja_roble")
    if n < 3: cj(copa, .5, ky - 1, kz + cd / 2 - .5, cw - 3, 4 + n, 3, "hoja_roble", (.12, 0, 0))
    else:
        for s in (-1, 1): cj(copa, s * cw * .52, ky - ch * .7, kz, cw * .3, ch * .85, cd * .7, "hoja_roble", (0, -s * .15, -s * .1))
        cj(copa, 0, ky - ch * .4, kz + cd / 2, cw * .7, ch * 1.1, 5, "hoja_roble", (.15, 0, 0))
    cj(copa, 1.5, ky - ch - 4 - n * .6, kz + 1, k, 3 + n * .6, k, "eiche", (-.2, 0, .35))
    if n == 2:  # el ancho lleva ademas un seto en cada hombro
        for s in (-1, 1): cj(E.a[s], s * M.sx, yt - 2, 0, M.bg + 3, 4, M.bg + 4, "hoja_roble", (0, s * .1, s * .08))
    for i in range((0, 1, 2, 4, 4)[n]):
        x, zz = ((-cw * .4, kz + cd * .45), (cw * .42, kz + cd * .4), (-cw * .5, kz), (cw * .3, kz + cd * .5))[i]
        l = R(4 + n * 1.6 + 2 * (i % 2))
        copa.hija(f"liana_{i}", (x, ky, zz), (0, .4 * (i - 1.5), 0)).caja(x - 1.5, ky, zz, 3, l, 0, "musgo_roble")
    # Setas de repisa
    if n:
        cj(t, -w / 2 - .5, yb - h * .35, 0, 3 + n * .5, 1, 3 + n, "seta")
        cj(t, -w / 2, yb - h * .35 + 1, 0, 2 + n * .3, 1, 1 + n, "seta_pie")
    if n > 1: cj(t, -w / 2 - .3, yb - h * .35 + 3, 1, 3 + n * .3, 1, 2 + n, "seta")
    for _, s in LADOS:
        x, g = s * M.sx, M.bg
        cj(E.a[s], x, yt - .5, 0, g, M.bl + 1, g, "eiche")
        cj(E.m[s], x, E.ym - .5, 0, g + (n > 1), M.bm * .6, g + (n > 1), "eiche")
        cj(E.m[s], x, E.ym - .5 + M.bm * .6, 0, g, M.bm * .4, g, "eiche")
        for i in range(3 if n else 2):
            u = (i - 1 if n else i - .5) * max(1, g * .4)
            cj(E.m[s], x + u, E.ym + M.bm - 1, -.3, k, 2 + n + (i == 1), k, "eiche", (-.15, 0, -.2 * u / k), (x + u, E.ym + M.bm - 1, 0))
        if s > 0 and n > 1:  # rama rota con una bellota
            cj(E.a[s], x + g / 2 + 1.5, yt + 2, 0, 4 + (n > 3), k, k, "eiche", (0, 0, -.35), (x + g / 2, yt + 3, 0))
            xb, yv = x + g / 2 + 3 + (n > 3), yt + 2
            v = E.a[s].hija("bellota", (xb, yv, 0))
            cj(v, xb, yv, 0, 0, 3, 1, "musgo_roble")
            cj(v, xb, yv + 3, 0, 3, 1, 3, "seta_pie")
            cj(v, xb, yv + 4, 0, 2, 3, 2, "seta")
        p, q, xp, l = E.p[s], E.e[s], s * M.lx, M.lp / 2
        cj(p, xp, yb - 1, 0, M.lg, l + 1, M.lg, "eiche")
        cj(q, xp, 24 - l - .5, 0, M.lg - 1, l - .5, M.lg - 1, "eiche")
        for i, (yaw, largo) in enumerate(((.35, 1), (-.5, .8), (2.2, .8), (1.45, .9))[:3 if n < 2 else 4]):
            a, la = 1 + (n > 1) + (n > 3), R((1.5 + M.lg * .75) * largo)
            y = 24 - a - 1.2
            r = q.hija(f"raiz_{'izq' if s > 0 else 'der'}_{i}", (xp, y, 0), (.3, -s * yaw, 0))
            r.caja(xp - a / 2, y - .3, -la - M.lg * .25, a, a + (n > 2), la, "eiche")
    # Nudos, puntas partidas, musgo a la sombra y hojas que amarillean
    if n:
        c.acentos += [nudo((-M.sx, yt + M.bl * .5, -M.bg / 2), "frente", M.bg * .28, M.bg * .36), nudo((w * .15, yt + h * .4, d / 2), "dorso", 1 + n * .4, 1.2 + n * .5),
                      nudo((M.lx, yb + M.lp * .2, -M.lg / 2), "frente", M.lg * .26, M.lg * .32)]
    c.acentos += [zona((s * hw * .4, y0 - hh - l, hz), 1.3, .6, "madera", ("eiche",), roto=.5) for s, l in ((-1, 3 + n), (1, 2 + n * .7))]
    c.acentos += [zona(q, r, 0, "musgo_roble", ("eiche",), g, 2.2) for q, r, g in (((w * .35, yt + h * .7, d / 2), 1 + n * .5, (1, 1.3, 1)), ((-M.lx - M.lg / 2, 21, 0), 1 + n * .3, (1, 1.6, 1)),
                                                                                  ((M.sx, yt, 0), 1.2 + n * .3, (1.3, .8, 1.3)))]
    c.acentos += [zona((x * cw, ky - ch + v, kz + u * cd), 1.2, -.4, "otono", ("hoja_roble",), roto=1) for x, v, u in ((-.2, 1, -.5), (.3, 3, -.5), (.5, 2, .1), (-.5, 3, .2), (.1, 0, .2), (-.2, 3, .5))]
    return acabar(E, (0, (ky - ch + .3 if n < 3 else y0 - hh - 1.6), hz, (hw + 3) / 8 if n < 3 else (hw + 1) / 8), (0, yt + 2.5, d / 2 + .6, min(w * .8 / 8, h / 11)),
                  (0, y0 + (.5 if n < 3 else -.5), hz * (1 if n < 3 else .7), (hw + 1.5) / 8), torso=.24, barba=(0, 0, 0, -.4, 0, 0))


# ---------------------------------------------------------------- minero

def minero(tam):
    """Pizarra en capas atada con hierro. Nace con casco y lampara, un pico en la mano derecha y la cesta del mineral a la espalda."""
    E = esqueleto("minero", tam, .08, **{"diminuto": dict(hw=9, hh=6, hd=8), "pequeno": dict(tw=9, td=7), "ancho": dict(hh=6), "grande": dict(hw=9), "coloso": dict(hw=11, hh=8)}.get(tam, {}))
    c, M, t, b, yt, yb, n = E.c, E.M, E.t, E.b, E.yt, E.yb, E.n
    w, h, d, k = M.tw, M.th, M.td, 1 + (n > 2)
    # Lajas: cada una un poco corrida, y dos flejes que las sujetan
    lajas = ((0, 1),) if n == 0 else ((-.5, .36), (.5, .34), (0, .3))
    y = yt
    for i, (dx, q) in enumerate(lajas):
        a = R(h * q)
        cj(t, dx * k, y, 0, w - (i == 2) * 2, a, d - (i == 2), "pizarra")
        y += a
        if i < 2 and n: cj(t, 0, y - k / 2, 0, w + 1, k, d + 1, "fleje")
    cj(t, 0, yb - 1.5 * k, 0, w - 1, 1 + k, d, "cuero")  # cinturon
    for s in (-1, 1) if n else ():  # correas de la cesta
        cj(t, s * w * .32, yt - .25, -d / 2 - .1, 1 + k, h * .8, 1, "cuero")
    placa(E, *((0, yt + h * .55) if n == 0 else (0, yt + h * .47)), -d / 2 - (1.1 if n else .8), "chapa")
    # Cabeza: dos ojos bajo el ala y un bozal de hierro contra el polvo
    hw, hh, hd, hz = M.hw, M.hh, M.hd, M.hz
    y0 = yt + (3 if n > 2 else 0)
    cj(b, 0, y0 - hh, hz, hw, hh, hd, "cara_pizarra")
    cj(b, 0, y0 - hh * .42, hz - hd / 2 - .2, hw - 2, hh * .42 + .5, 2, "bozal")
    e = 1 + (n > 0)
    jo, io = max(1, R(hh * .58) - 2 - (n > 0) + (n == 0)), {*range(1, 1 + e), *range(hw - 1 - e, hw - 1)}
    c.marcas += [("cara_pizarra", "frente", lambda i, j: "luz" if i in io and jo <= j < jo + 2 else 1 if j < jo + 2 else None),
                 ("bozal", "frente", lambda i, j: 0 if i % 2 and 0 < j else None)]
    casco = b.hija("casco", (0, y0 - hh, hz), (-.05, 0, 0))
    a = 2 + (n > 3)
    cj(casco, 0, y0 - hh - .5, hz - .5, hw + 3, 1, hd + 3, "cobre")
    cj(casco, 0, y0 - hh - .5 - a, hz, hw + 1, a, hd + 1, "cobre")
    cj(casco, 0, y0 - hh - 1.5 - a, hz, hw - 2, 1, hd - 2, "cobre")
    cj(casco, 0, y0 - hh - 2.25 - a, hz + .5, 1 + (n > 3), 1, hd - 1, "laton")
    l = 3 + (n > 2) + (n > 3)
    cj(casco, 0, y0 - hh - l + .25, hz - hd / 2 - 1, l, l, 2, "lampara")
    c.marcas.append(("lampara", "frente", lambda i, j: "luz" if 0 < i < l - 1 and 0 < j < l - 1 else None))
    # Cesta de tablas, colmada
    j = d / 2 + .3
    ck, cw, ch, cd = t.hija("cesta", (0, yt, j)), R(w * .72), R(h * .72), R(3 + n * .9)
    cj(ck, 0, yt + h * .1, j + cd / 2, cw, ch, cd, "madera")
    cj(ck, 0, yt + h * .1 + ch * .2, j + cd / 2, cw + 1, k, cd + 1, "fleje")
    cj(ck, 0, yt + h * .1 + ch * .75, j + cd / 2, cw + 1, k, cd + 1, "fleje")
    for i, (x, g, mat) in enumerate(((-.28, 2, "mena"), (.05, 3, "pizarra"), (.33, 2, "mena"), (-.05, 2, "mena"))[:2 if n == 0 else 4]):
        g += (n > 2) + (n > 3)
        cj(ck, x * cw, yt + h * .1 - g * .55 - (i == 3) * g * .5, j + cd / 2, g, g, min(g, cd), mat, (.2 * i, .5 - .4 * i, .25 * i))
    for _, s in LADOS:
        x, g = s * M.sx, M.bg
        cj(E.a[s], x, yt, 0, g, M.bl + .5, g, "pizarra")
        if n: cj(E.a[s], x + s * .5, yt - 1 - (n > 2), 0, g + 2, 3 + (n > 2) + (n > 3), g + 2, "hombrera")
        cj(E.m[s], x, E.ym - .5, 0, g - (n > 0), M.bm * .4, g - (n > 0), "pizarra")
        cj(E.m[s], x, E.ym - .5 + M.bm * .4, 0, g + (n > 0), M.bm * .4, g + (n > 0), "fleje")
        ym = E.ym - .5 + M.bm * .8
        cj(E.m[s], x, ym, -.25, g + (n > 2), max(2, M.bm * .35), g + (n > 2), "pizarra")
        if s < 0:  # el pico: mango hacia delante y la cabeza de hierro en el plano del golpe
            pico, my, largo = E.m[s].hija("pico", (x, ym + 1, 0), (.12, 0, 0)), ym + max(2, M.bm * .35) / 2 - k / 2, 5 + g + n
            cj(pico, x, my, -largo / 2 + g * .5, k, k, largo, "madera")
            z = -largo + g * .5 + k
            p = 2 + n * .8
            cj(pico, x, my - k * .5, z, k + 1, 2 * k, 2 * k, "hierro")
            for q in (-1, 1):
                cj(pico, x, my + k / 2 + q * (k + p / 2) - p / 2, z + .2, k, p + .4, k + (n > 0), "hierro", (-q * .22, 0, 0), (x, my + k / 2, z))
                cj(pico, x, my + k / 2 + q * (k + p * 1.35) - p * .35, z + .6 + .1 * p, k, p * .8, k, "hierro", (-q * .4, 0, 0), (x, my + k / 2 + q * p, z))
        p, q, xp, l2 = E.p[s], E.e[s], s * M.lx, M.lp / 2
        cj(p, xp, yb - .5, 0, M.lg, l2 + .5, M.lg, "pizarra")
        if n: cj(q, xp, 24 - l2 - .5, 0, M.lg - 1, l2 - 1, M.lg - 1, "pizarra")
        a = max(2, R(l2 * .55))
        cj(q, xp, 24 - a, 0, M.lg + 1, a, M.lg + 1, "fleje")
        cj(q, xp, 24 - max(1, a - 1 - (n > 3)), -M.lg / 2 - 1, M.lg + 1, max(1, a - 1 - (n > 3)), 2 + (n > 2), "fleje")
    # Menas a la vista, hollin de la lampara, cantos saltados y verdin en el casco
    r = .9 + n * .22
    for q, piel in (((-w * .42, yt + h * .78, -d / 2), "cobre"), ((w * .4, yt + h * .22, -d / 2), "laton"), ((w * .3, yt + h * .8, d / 2), "cobre"), ((M.sx + M.bg / 2, E.ym - 1, 0), "laton"),
                    ((-M.sx, yt + M.bl * .75, -M.bg / 2), "cristal"), ((M.lx, yb + 1, -M.lg / 2), "cobre"), ((-hw / 2, y0 - 2, hz + 1), "laton")):
        c.acentos.append(zona(q, r, 1, piel, ("pizarra", "cara_pizarra"), roto=1.6))
    c.acentos += [mella(q, r) for q in ((w / 2, yt, -d / 2), (-M.lx - M.lg / 2, yb, -M.lg / 2))] if n else []
    return acabar(E, (0, y0 - hh + .3, hz, (hw + 1.5) / 8), (0, yt + 1.5, d / 2 + .6, min(w * .8 / 8, h / 11)), (0, y0 - .3, hz * .8, (hw + 1.5) / 8), brazo=-.25, torso=.26, cabeza=.4)


TIPOS = {"lehmling": (barro, "pequeno"), "silberling": (plata, "pequeno"), "steinriese": (piedra, "coloso"), "eichenriese": (roble, "coloso"), "minero": (minero, "pequeno")}
A_MANO = {"lehmling": lehmling, "silberling": silberling, "steinriese": steinriese, "eichenriese": eichenriese}


def cuerpo(tipo, tam):
    f, suyo = TIPOS[tipo]
    c = A_MANO[tipo]() if tam == suyo and tipo in A_MANO else f(tam)
    c.nombre = f"{tipo}_{tam}"
    return separar(c)


CUERPOS.update({f"{t}_{g}": (lambda t=t, g=g: cuerpo(t, g)) for t in TIPOS for g in TAMANOS})
