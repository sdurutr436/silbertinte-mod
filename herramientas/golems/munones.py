"""Los brazos del muro: siempre las mismas dos losas y los mismos cuatro cantos, repartidos de otra manera en cada modelo."""
import math
from collections import namedtuple
from figuras.cuerpo import LADOS
from golems.losas import guijarro, losa

LARGO, GORDA, FONDO = 9, 6, 8  # de cada losa
CANTOS = {"codo": 3, "puno": 5}  # grueso
CAIDA = .42  # lo que cuelga el hombro
DE_PIE = math.pi / 2

Pieza = namedtuple("Pieza", "nombre x y giro", defaults=(0,))  # x: hacia fuera e y: hacia abajo, desde el hombro
Brazo = namedtuple("Brazo", "hombro codo antebrazo")  # codo: donde dobla


def losa_y_puno(n): return Brazo([Pieza(f"sillar_{n}", 4.5, 2), Pieza(f"codo_{n}", 7.5, 6)], (7.5, 6), [Pieza(f"puno_{n}", 7.5, 9.5)])


MODELOS = {
    "parejo": (losa_y_puno("der"), losa_y_puno("izq")),
    "garrote": (Brazo([Pieza("sillar_der", 4.5, 2), Pieza("codo_der", 7.5, 6)], (7.5, 6), [Pieza("sillar_izq", 7.5, 11.5, DE_PIE)]),
                Brazo([Pieza("puno_izq", 2, 1.5)], (4, 4), [Pieza("codo_izq", 4, 4.5), Pieza("puno_der", 4, 8)])),
    "cadena": (Brazo([Pieza("sillar_der", 3, 4.5, DE_PIE)], (3, 9), []),
               Brazo([Pieza("sillar_izq", 4.5, 2), Pieza("codo_izq", 7.5, 6)], (7.5, 6), [Pieza("puno_izq", 7.5, 9), Pieza("codo_der", 7.5, 12.3), Pieza("puno_der", 7.5, 15.5)])),
    "mazo": (Brazo([Pieza("sillar_der", 4.5, 2), Pieza("codo_der", 7.5, 6)], (7.5, 6), [Pieza("puno_der", 5.6, 9.5), Pieza("puno_izq", 9.6, 10)]),
             Brazo([Pieza("codo_izq", 1.5, .5)], (2, 2), [Pieza("sillar_izq", 3, 6, DE_PIE)]))}


def munones(torso, modelo, x, y, base):  # x, y: el hombro; base: donde queda cada pieza en el muro
    sitios = {}
    for (n, s), b in zip(LADOS, MODELOS[modelo]):
        a = torso.hija(f"brazo_{n}", (s * x, y, 0), (0, 0, s * CAIDA))
        m = a.hija(f"antebrazo_{n}", (s * (x + b.codo[0]), y + b.codo[1], 0), (-.16, 0, -s * CAIDA))
        for madre, piezas in ((a, b.hombro), (m, b.antebrazo)):
            for p in piezas: sitios[p.nombre] = (pieza(madre, p, s * (x + p.x), y + p.y, s), base[p.nombre], (0, 0, 0))
    return sitios


def pieza(madre, p, x, y, s):  # devuelve su centro
    q = madre.hija(p.nombre, (x, y, 0), (0, 0, s * p.giro))
    clase = p.nombre.split("_")[0]
    if clase == "sillar": losa(q, x, y - GORDA / 2, 0, LARGO, GORDA, FONDO, "sillar")
    else: guijarro(q, x, y, 0, CANTOS[clase])
    return x, y, 0
