"""Los brazos del muro: siempre las mismas dos losas y los mismos cuatro cantos, repartidos de otra manera en cada modelo."""
import math
from collections import namedtuple
from figuras.cuerpo import LADOS
from golems.losas import guijarro, losa

LARGO, GORDA, FONDO = 10, 5, 8  # de cada losa
CANTOS = {"codo": 3, "puno": 5}  # grueso
CAIDA = .3  # lo que cuelga el hombro
ROMBO = math.pi / 5

Pieza = namedtuple("Pieza", "nombre x y giro colgada", defaults=(0, False))  # x: hacia fuera e y: hacia abajo, desde el hombro
Brazo = namedtuple("Brazo", "hombro codo antebrazo")  # codo: donde dobla


def codo(n, x=7.8, y=5.8): return Pieza(f"codo_{n}", x, y, ROMBO)


def puno(n, x=7.8, y=9.8): return Pieza(f"puno_{n}", x, y, ROMBO)


def tendida(n): return Pieza(f"sillar_{n}", LARGO / 2, 2)


def colgada(n, x, y): return Pieza(f"sillar_{n}", x, y, colgada=True)


def losa_y_puno(n): return Brazo([tendida(n), codo(n)], (7.8, 5.8), [puno(n)])


MODELOS = {
    "parejo": (losa_y_puno("der"), losa_y_puno("izq")),
    "garrote": (Brazo([tendida("der"), codo("der")], (7.8, 5.8), [colgada("izq", 7.8, 12)]),
                Brazo([puno("izq", 4, 2)], (6, 4.5), [codo("izq", 6, 5.8), puno("der", 6, 9.8)])),
    "cadena": (Brazo([colgada("der", 5, 6)], (5, 11), []),
               Brazo([tendida("izq"), codo("izq")], (7.8, 5.8), [puno("izq", y=9.4), codo("der", y=12.6), puno("der", y=15.6)])),
    "mazo": (Brazo([tendida("der"), codo("der")], (7.8, 5.8), [puno("der", 6.4, 9.6), puno("izq", 10.8, 11)]),
             Brazo([codo("izq", 3.5, 1)], (4, 2), [colgada("izq", 5.5, 7.6)]))}


def munones(torso, modelo, x, y, base):  # x, y: el hombro; base: donde queda cada pieza en el muro, y con que giro
    sitios = {}
    for (n, s), b in zip(LADOS, MODELOS[modelo]):
        a = torso.hija(f"brazo_{n}", (s * x, y, 0), (0, 0, s * CAIDA))
        m = a.hija(f"antebrazo_{n}", (s * (x + b.codo[0]), y + b.codo[1], 0), (-.16, 0, -s * CAIDA))
        for madre, piezas in ((a, b.hombro), (m, b.antebrazo)):
            for p in piezas: sitios[p.nombre] = (pieza(madre, p, s * (x + p.x), y + p.y, s), *tumbada(p, base[p.nombre], s))
    return sitios


def tumbada(p, sitio, s):
    donde, (rx, ry, rz) = sitio
    return donde, (rx, ry, rz + s * math.pi / 2 * p.colgada)


def uniones(modelo, tendon):  # del tronco a la punta de cada brazo, y un tendon por cada costado
    for b in MODELOS[modelo]:
        yield ("cadera",), b.hombro[0].nombre, tendon
        nombres = ["torso", *(p.nombre for p in b.hombro + b.antebrazo)]
        yield from (((madre,), hija) for madre, hija in zip(nombres, nombres[1:]))


def pieza(madre, p, x, y, s):  # devuelve su centro
    q = madre.hija(p.nombre, (x, y, 0), (0, 0, s * p.giro))
    clase = p.nombre.split("_")[0]
    w, h = (GORDA, LARGO) if p.colgada else (LARGO, GORDA)
    if clase == "sillar": losa(q, x, y - h / 2, 0, w, h, FONDO, "sillar")
    else: guijarro(q, x, y, 0, CANTOS[clase])
    return x, y, 0
