"""Una vasija distinta en cada tamano."""
from golems.vasijas.anfora import anfora
from golems.vasijas.barril import barril
from golems.vasijas.cratera import cratera
from golems.vasijas.galletero import galletero
from golems.vasijas.haniwa import haniwa
from golems.vasijas.pitos import pitos

VASIJAS = {"diminuto": galletero, "pequeno": anfora, "ancho": cratera, "grande": pitos, "coloso": haniwa}
HABITUAL_ANCHO = "clay_ancho_a_cratera"  # clay_(tamano)_(modelo)_(vasija), como en Variante.java
SORPRESAS = {"clay_ancho_b_barril": barril}  # el modelo c es el cuerpo del grande, encogido por el juego


def barro(tam): return VASIJAS[tam]()
