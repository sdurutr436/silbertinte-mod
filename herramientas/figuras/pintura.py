"""Pinta una figura entera."""
import numpy as np
from PIL import Image
from figuras.contacto import contacto
from figuras.geometria import caras, rejilla
from figuras.materiales import Cuadro, material, musgo
from figuras.paleta import LUZ, RAMPA_DE, RAMPAS


def pintar(cuerpo, sitios, ancho, alto):  # (textura, brillo); el brillo va en blanco y toma el color del elemento
    img, bri = np.zeros((alto, ancho, 4), np.uint8), np.zeros((alto, ancho, 4), np.uint8)
    ao = contacto(cuerpo)
    for n, (_, c) in enumerate(cuerpo.cajas()):
        for f in caras(c):
            q = Cuadro(c, f, rejilla(f), n, ao[n, f.nombre], np.full((f.h, f.w), RAMPA_DE.get(c.mat, c.mat), object))
            col = colores(tonos(q, cuerpo.acentos), q.piel)
            luz = marcar(q, cuerpo.marcas, col)
            u, v = sitios[n][0] + f.tx, sitios[n][1] + f.ty
            img[v:v + f.h, u:u + f.w, :3] = col
            img[v:v + f.h, u:u + f.w, 3] = np.where(q.hueco, 0, 255)
            bri[v:v + f.h, u:u + f.w] = np.stack([np.full(luz.shape, 255)] * 3 + [luz * 255], 2)
    bri[bri[..., 3] == 0] = 0
    return Image.fromarray(img, "RGBA"), Image.fromarray(bri, "RGBA")


def tonos(q, acentos):
    f, base = q.f, q.base
    sombra = np.clip((q.ao - .72) * 2.6, -1.6, .35)
    tono = len(RAMPAS[base]) / 2 - .05 + LUZ[f.nombre] * .8 + sombra + material(q)
    if not q.plana and f.h >= 5 and f.w >= 5 and base not in ("hueco", "junta") and "hoja" not in base:
        tono[0] += .55
    if base.startswith("piedra"): musgo(q, tono)
    for pon in acentos: pon(q.c, f, q.P, tono, q.piel)
    return tono


def colores(tono, piel):
    col = np.zeros((*tono.shape, 3), int)
    for k in set(piel.flat):
        r, m = np.array(RAMPAS[k]), piel == k
        col[m] = r[np.clip(np.floor(tono), 0, len(r) - 1).astype(int)][m]
    return col


def marcar(q, marcas, col):  # lo que va pixel a pixel: ojos, brasas y dibujos
    luz = np.zeros((q.f.h, q.f.w))
    for mat, cara, fn in marcas:
        if mat != q.c.mat or cara != q.f.nombre: continue
        for j, i in np.ndindex(luz.shape):
            m = fn(i, j)
            if m is None: continue
            if m == "luz": luz[j, i], col[j, i] = 1, RAMPAS["hueco"][0]
            elif m == "tenue": luz[j, i], col[j, i] = .5, RAMPAS["junta"][0]
            elif m == "velo": luz[j, i] = .4  # brilla sin perder su color
            elif isinstance(m, tuple): col[j, i] = m
            else: col[j, i] = RAMPAS[q.base][m]
    return luz
