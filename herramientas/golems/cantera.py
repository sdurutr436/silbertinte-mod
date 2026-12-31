"""Piedra grande: un cubo de 2x2x2 hecho de rocas. Al abrirse, los costados son los brazos y dos losas se tumban por hombreras."""
import math
from golems.cumulo import Cabeza, Gozne, Roca, cumulo

MUSGO, ROCA, CANTO = "losa_musgosa", "sillar", "guijarro"
CADERA = (0, 8, 0)
SUBE = (0, -8, 2.5)
PARTES = (
    Gozne("pierna_*", None, (6.5, 8, 0)), Roca("muslo_*", "pierna_*", (9, 8, 9), ROCA, (4.5, 20, 4.5), (6.5, 12, 0)),
    Gozne("espinilla_*", "pierna_*", (6.5, 16, 0)), Roca("pie_*", "espinilla_*", (9, 8, 16), ROCA, (4.5, 20, -8), (6.5, 20, -3)),
    Roca("cola", "torso", (18, 8, 7), ROCA, (0, 20, 12.5), (0, 12, 13.5)),
    Roca("vientre", "torso", (18, 12, 16), ROCA, (0, 10, -8), (0, 2, -5.5)), Roca("rinon", "torso", (18, 12, 15), ROCA, (0, 10, 8.5), (0, 2, 11)),
    Roca("espalda", "torso", (18, 12, 18), MUSGO, (0, -2, 7), (0, -10, 9.5)), Roca("pecho_*", "torso", (9, 12, 14), MUSGO, (4.5, -2, -9), (4.8, -10.5, -7), (0, 0, .08)),
    Roca("tejo_*", "torso", (7, 9, 16), MUSGO, (12.5, -3.5, -8), (5, -20.7, 10), (.15, 0, .12)),
    Roca("codo_*", "torso", (7, 9, 8), CANTO, (12.5, 5.5, -12), (13.2, -7, -2)), Roca("canto_*", "torso", (7, 9, 8), CANTO, (12.5, 5.5, -4), (12.7, 3, 8)),
    Roca("hombro_*", "torso", (7, 18, 15), MUSGO, (12.5, 1, 8.5), (18.6, -15, 1), (0, 0, -math.pi / 2 + .18)),
    Gozne("brazo_*", "torso", (20, -9, 0)), Roca("humero_*", "brazo_*", (7, 14, 15), ROCA, (12.5, 17, 8.5), (21, -1.8, -1), (-.1, 0, -.08)),
    Gozne("antebrazo_*", "brazo_*", (22, 6, -3)), Roca("puno_*", "antebrazo_*", (7, 14, 16), ROCA, (12.5, 17, -8), (22.5, 13.2, -4), (0, 0, -.06)))
CABEZA = Cabeza((11, 5, 10), (0, -6, -7), (0, -18.5, -7), (14, 5, 12), (0, -10.5, -7), (0, -23.5, -7), (-.28, 0, -.08))
UNIONES = (("vientre", "cabeza", 6), ("vientre", "muslo_*", 4), ("muslo_*", "pie_*", 4), ("vientre", "pecho_*", 5), ("codo_*", "hombro_*", 3), ("espalda", "codo_*", 3),
           ("hombro_*", "humero_*", 3), ("humero_*", "puno_*", 3), ("espalda", "tejo_*", 3), ("rinon", "cola", 4))
RECORRIDOS = {
    "torso": ((.03, .3), (0, 0, 0)), "vientre": ((.03, .3), (0, 0, 0)), "rinon": ((.03, .3), (0, 0, 0)), "espalda": ((.03, .3), (0, 0, 0)),
    "puno_*": ((.1, .4), (0, 0, -3)), "humero_*": ((.16, .53), (13, 0, 0)), "hombro_*": ((.38, .64), (7, -7, 0)), "codo_*": ((.3, .6), (-1, 0, 0)),
    "canto_*": ((.36, .58), (0, 0, 0)), "pie_*": ((.34, .62), (0, 0, 0)), "muslo_*": ((.03, .3), (0, 0, 3)), "cola": ((.3, .55), (0, 0, 0)),
    "tejo_*": ((.4, .76), (0, -11, 0)), "pecho_*": ((.6, .85), (0, 0, 0)), "cabeza": ((.76, 1), (0, 0, 0)), "tapa": ((.76, 1), (0, 0, 0))}


def cantera():
    c = cumulo(PARTES, CABEZA, CADERA, SUBE, UNIONES, RECORRIDOS, (4, 5, 0))
    c.ropa = ((0, -5, -6, .95), (0, -18, 18.5, 1.4), (0, -24, -3, 2.4))
    return c
