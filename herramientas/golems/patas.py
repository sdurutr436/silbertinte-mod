"""Las piernas del muro: las mismas cuatro losas, puestas de frente, de lado o de esquina segun el modelo."""
import math
from figuras.cuerpo import LADOS
from golems.losas import guijarro, losa
from golems.munones import FONDO, GORDA

ANCHOS = (7, 5)  # de las dos losas de una pierna; en la otra, al reves, y asi traban
ABRE = .5
FRENTE, LADO, ESQUINA = 0, math.pi / 2, .7
PUESTAS = {"parejo": ((FRENTE, LADO), (LADO, FRENTE)), "diestro": ((LADO, FRENTE), (ESQUINA, LADO)),  # muslo y pie de cada pierna
           "zurdo": ((ESQUINA, FRENTE), (FRENTE, LADO)), "manco": ((FRENTE, ESQUINA), (LADO, LADO))}


def patas(c, modelo, cadera, ancho, hiladas):
    sitios = {}
    for (n, s), puestas in zip(LADOS, PUESTAS[modelo]): sitios |= pata(c, n, s, puestas, cadera, ancho, hiladas)
    return sitios


def pata(c, n, s, puestas, cadera, ancho, hiladas):  # losa, canto por rodilla y losa
    x, y = s * 3, cadera + .4
    p = c.pieza(f"pierna_{n}", (s * 1.5, cadera, 0), (0, 0, -s * ABRE))
    e = p.hija(f"espinilla_{n}", (x, y + 5.4, 0), (0, 0, s * ABRE * .4))
    r = p.hija(f"rodilla_{n}", (x, y + 5.4, 0))
    guijarro(r, x, y + 5.4, -3.4, 3)
    sitios = {r.nombre: ((x, y + 5.4, -3.4), (s * 7.6, 22.5, -3.2), (0, 0, 0))}
    for madre, pieza, w, puesta, arriba, hilada in zip((p, e), ("muslo", "pie"), ANCHOS[::s], puestas, (y, y + 6), hiladas):
        centro = (x, arriba + GORDA / 2, 0)
        losa(madre.hija(f"{pieza}_{n}", centro, (0, s * puesta, 0)), x, arriba, 0, w, GORDA, FONDO, "sillar")
        sitios[f"{pieza}_{n}"] = (centro, (s * (ancho - w) / 2, hilada, 0), (0, 0, 0))
    return sitios
