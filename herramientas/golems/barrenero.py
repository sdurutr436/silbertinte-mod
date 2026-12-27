from golems.acabado import acabar
from golems.esqueleto import esqueleto
from golems.maquina import brazo_bruto, broca, chimenea, lumbre, pierna_bruta, torso_bruto
from golems.partes import R, canto, cj, placa, tubo
from golems.rostro import rostro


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
