"""Que golems hay, y cada uno con su textura."""
from figuras.choques import separar
from figuras.despliegue import empaquetar
from figuras.pintura import pintar
from golems.barrenero import barrenero
from golems.barro import HABITUAL_ANCHO, SORPRESAS, barro
from golems.brote import brote
from golems.esqueleto import TAMANOS
from golems.minero import minero
from golems.piedra import piedra
from golems.plata import plata
from golems.roble import roble
from golems.ropa import tracht
from golems.semilla import semilla
from golems.tinta import tinta
from golems.tocon import ancho

# cada tipo, con su tamano de siempre
TIPOS = {"lehmling": (barro, "pequeno"), "silberling": (plata, "pequeno"), "steinriese": (piedra, "coloso"), "eichenriese": (roble, "coloso"), "minero": (minero, "pequeno"), "barrenero": (barrenero, "ancho")}
A_MANO = {("silberling", "diminuto"): semilla, ("silberling", "pequeno"): brote, ("silberling", "ancho"): ancho}  # los que no salen del esqueleto


def clave(tipo, tam): return HABITUAL_ANCHO if (tipo, tam) == ("lehmling", "ancho") else f"{tipo}_{tam}"


def cuerpo(tipo, tam):
    c = A_MANO[tipo, tam]() if (tipo, tam) in A_MANO else TIPOS[tipo][0](tam)
    c.nombre = clave(tipo, tam)
    return separar(c)


def sorpresa(nombre):
    c = SORPRESAS[nombre]()
    c.nombre = nombre
    return separar(c)


CUERPOS = {clave(t, g): (lambda t=t, g=g: cuerpo(t, g)) for t in TIPOS for g in TAMANOS} | {n: (lambda n=n: sorpresa(n)) for n in SORPRESAS} | {"tracht": lambda: separar(tracht()), "tinta": tinta}


def hornear(nombre):  # (sitios, medida, piel, brillo)
    cuerpo = CUERPOS[nombre]()
    for medida in ((32, 32), (128, 128), (256, 128), (256, 256), (512, 256)):
        try: sitios = empaquetar([c for _, c in cuerpo.cajas()], *medida)
        except AssertionError: continue
        return sitios, medida, *pintar(cuerpo, sitios, *medida)
    raise AssertionError(f"{nombre}: no cabe la textura")
