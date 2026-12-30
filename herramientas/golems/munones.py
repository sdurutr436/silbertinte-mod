"""Los brazos del muro: dos losas por hombros y seis cantos colgando de ellas. Cada modelo tiene los mismos, pero no los mismos a cada lado."""
import math
from figuras.cuerpo import LADOS
from golems.losas import guijarro, losa

LARGO, GORDA, FONDO = 10, 5, 8  # de cada losa
TRONCO = 6  # ancho de la losa del centro
CANTOS = {"canto1": 3, "canto2": 4, "canto3": 5}  # grueso
CAIDA = .3  # lo que cuelga el hombro
CUELGA = 8.8  # a que distancia del tronco
METIDO = .72  # lo que asoma cada canto bajo el anterior
ROMBO, VAIVEN = math.pi / 5, .7
MODELOS = {  # de arriba abajo, los de la derecha y los de la izquierda
    "parejo": (("canto1_der", "canto2_der", "canto3_der"), ("canto1_izq", "canto2_izq", "canto3_izq")),
    "diestro": (("canto1_der", "canto1_izq", "canto2_der", "canto3_der"), ("canto2_izq", "canto3_izq")),
    "zurdo": (("canto2_der", "canto3_der"), ("canto1_der", "canto1_izq", "canto2_izq", "canto3_izq")),
    "manco": (("canto1_der", "canto1_izq", "canto2_der", "canto2_izq", "canto3_der"), ("canto3_izq",))}


def munones(torso, modelo, y, base):  # y: de los hombros; base: donde queda cada pieza en el muro, y con que giro
    sitios = {}
    for (n, s), cantos in zip(LADOS, MODELOS[modelo]):
        x = s * (TRONCO / 2 + .5)
        a = torso.hija(f"brazo_{n}", (x, y, 0), (0, 0, s * CAIDA))
        h = a.hija(f"hombro_{n}", (x + s * LARGO / 2, y + 2, 0))
        losa(h, h.pivote[0], y + 2 - GORDA / 2, 0, LARGO, GORDA, FONDO, "sillar")
        m = a.hija(f"antebrazo_{n}", (x + s * CUELGA, y + 2 + GORDA / 2, 0), (-.16, 0, -s * CAIDA))
        for p in (h, *sarta(m, cantos, s)): sitios[p.nombre] = (p.pivote, *base[p.nombre])
    return sitios


def sarta(madre, cantos, s):  # uno debajo de otro, algo ladeados
    x, y, _ = madre.pivote
    for i, nombre in enumerate(cantos):
        g = CANTOS[nombre.split("_")[0]]
        y += g / 2 * METIDO
        p = madre.hija(nombre, (x + s * VAIVEN * (-1) ** i, y, 0), (0, 0, s * ROMBO))
        guijarro(p, *p.pivote, g)
        y += g / 2 * METIDO
        yield p


def uniones(modelo, tendon):  # del tronco a la punta de cada brazo, y un tendon por cada costado
    for (n, _), cantos in zip(LADOS, MODELOS[modelo]):
        yield ("cadera",), f"hombro_{n}", tendon
        nombres = ["torso", f"hombro_{n}", *cantos]
        yield from (((madre,), hija) for madre, hija in zip(nombres, nombres[1:]))
