"""Piedra coloso: un cubo de 3x3x3 hecho de rocas. La cantera con mas piedras: dos patas detras, losas por hombros y dos piedras hincadas en la espalda."""
from golems.cumulo import Cabeza, Gozne, Roca, cumulo

MUSGO, ROCA = "losa_musgosa", "sillar"
CADERA = (0, 6, 0)
SUBE = (0, -9, 2)
PARTES = (
    Gozne("pierna_*", None, (8, 6, -5)), Roca("muslo_*", "pierna_*", (12, 9, 12), ROCA, (6, 19.5, 2), (8, 10.5, -5)),
    Gozne("espinilla_*", "pierna_*", (8, 15, -5)), Roca("pie_*", "espinilla_*", (12, 9, 20), ROCA, (6, 19.5, -14), (8, 19.5, -9)),
    Roca("trasera_*", None, (12, 20, 14), ROCA, (18, 14, 3), (19, 14, 14)),
    Roca("cola", "torso", (24, 9, 16), ROCA, (0, 19.5, 16), (0, 10.5, 18)),
    Roca("vientre", "torso", (24, 11, 22), ROCA, (0, 9.5, -13), (0, .5, -11)), Roca("cadera", "torso", (24, 11, 26), ROCA, (0, 9.5, 11), (0, .5, 13)),
    Roca("espalda", "torso", (24, 13, 28), ROCA, (0, -2.5, 10), (0, -11.5, 12.5)), Roca("pecho_*", "torso", (12, 13, 20), MUSGO, (6, -2.5, -14), (6.5, -12.5, -12), (0, 0, .08)),
    Roca("flanco_*", "torso", (12, 20, 28), MUSGO, (18, -6, 10), (18.4, -6.5, 14.5)), Roca("lomo_*", "torso", (12, 7, 24), MUSGO, (6, -12.5, 12), (6.5, -22, 15), (0, 0, .08)),
    Roca("nuca", "torso", (20, 8, 20), MUSGO, (0, -20, 11), (0, -30.5, 14), (.1, 0, 0)), Roca("espolon_*", "torso", (12, 20, 14), ROCA, (18, 14, 17), (20, -29.5, 30), (-.3, 0, .35)),
    Roca("hombro_*", "torso", (12, 10, 20), MUSGO, (18, -11, -14), (24, -17, -10.5), (0, 0, .1)), Roca("hombrera_*", "torso", (12, 7, 24), MUSGO, (6, -12.5, -12), (25, -27, -5), (0, 0, .2)),
    Gozne("brazo_*", "torso", (26, -13, -9)), Roca("humero_*", "brazo_*", (12, 14, 20), ROCA, (18, 1, -14), (28.5, -2.5, -10), (-.1, 0, -.1)),
    Gozne("antebrazo_*", "brazo_*", (29.5, 5, -12)), Roca("puno_*", "antebrazo_*", (12, 16, 20), ROCA, (18, 16, -14), (30, 13.5, -13), (0, 0, -.06)))
CABEZA = Cabeza((15, 6, 15), (0, -13, -11), (0, -24, -13), (18, 8, 18), (0, -20, -10), (0, -31.5, -12.5), (-.28, 0, -.08))
UNIONES = (("vientre", "cabeza", 8), ("vientre", "muslo_*", 5), ("muslo_*", "pie_*", 5), ("vientre", "pecho_*", 7), ("pecho_*", "hombro_*", 5), ("hombro_*", "hombrera_*", 5),
           ("hombro_*", "humero_*", 5), ("humero_*", "puno_*", 5), ("espalda", "lomo_*", 6), ("espalda", "nuca", 7), ("flanco_*", "trasera_*", 6), ("flanco_*", "espolon_*", 5), ("cadera", "cola", 7))
RECORRIDOS = {
    "torso": ((.03, .3), (0, 0, 0)), "vientre": ((.03, .3), (0, 0, 0)), "cadera": ((.03, .3), (0, 0, 0)), "espalda": ((.03, .3), (0, 0, 0)),
    "flanco_*": ((.03, .3), (0, 0, 0)), "lomo_*": ((.03, .3), (0, 0, 0)), "nuca": ((.03, .3), (0, 0, 0)), "puno_*": ((.1, .4), (0, 0, -1)),
    "humero_*": ((.31, .61), (0, 0, 0)), "hombro_*": ((.32, .76), (15, 0, -5)), "hombrera_*": ((.53, .76), (0, 1, 0)), "espolon_*": ((.03, .4), (0, 10, 30)),
    "trasera_*": ((.5, .75), (0, 0, 0)), "cola": ((.3, .55), (0, 0, 0)), "pie_*": ((.46, .78), (0, 0, -2)), "muslo_*": ((.26, .71), (0, -3, 2)),
    "pecho_*": ((.6, .8), (0, 0, 0)), "cabeza": ((.76, 1), (0, 0, 0)), "tapa": ((.76, 1), (0, 0, 0))}


def penasco():
    c = cumulo(PARTES, CABEZA, CADERA, SUBE, UNIONES, RECORRIDOS, (6, 7, 1))
    c.ropa = ((0, -8, -9, 1.3), (0, -18, 27, 1.8), (0, -25, -8, 3.2))
    return c
