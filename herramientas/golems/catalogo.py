"""Que golems hay, y cada uno con su textura."""
from figuras.choques import separar
from figuras.despliegue import empaquetar
from figuras.pintura import pintar
from golems.barrenero import barrenero
from golems.barro import barro
from golems.esqueleto import TAMANOS
from golems.minero import minero
from golems.piedra import piedra
from golems.plata import plata, silberling
from golems.roble import roble
from golems.ropa import tracht
from golems.vasijas.muestras.cratera import cratera
from golems.vasijas.muestras.li import li
from golems.vasijas.muestras.tonel import tonel

# cada tipo, con su tamano de siempre
TIPOS = {"lehmling": (barro, "pequeno"), "silberling": (plata, "pequeno"), "steinriese": (piedra, "coloso"), "eichenriese": (roble, "coloso"), "minero": (minero, "pequeno"), "barrenero": (barrenero, "ancho")}
A_MANO = {"silberling": silberling}
MUESTRAS = {"lehmling_ancho_a": li, "lehmling_ancho_b": cratera, "lehmling_ancho_c": tonel}  # hasta elegir una


def cuerpo(tipo, tam):
    f, suyo = TIPOS[tipo]
    c = A_MANO[tipo]() if tam == suyo and tipo in A_MANO else f(tam)
    c.nombre = f"{tipo}_{tam}"
    return separar(c)


def muestra(nombre):
    c = MUESTRAS[nombre]()
    c.nombre = nombre
    return separar(c)


CUERPOS = {f"{t}_{g}": (lambda t=t, g=g: cuerpo(t, g)) for t in TIPOS for g in TAMANOS} | {n: (lambda n=n: muestra(n)) for n in MUESTRAS} | {"tracht": lambda: separar(tracht())}


def hornear(nombre):  # (sitios, medida, piel, brillo)
    cuerpo = CUERPOS[nombre]()
    for medida in ((128, 128), (256, 128), (256, 256), (512, 256)):
        try: sitios = empaquetar([c for _, c in cuerpo.cajas()], *medida)
        except AssertionError: continue
        return sitios, medida, *pintar(cuerpo, sitios, *medida)
    raise AssertionError(f"{nombre}: no cabe la textura")
