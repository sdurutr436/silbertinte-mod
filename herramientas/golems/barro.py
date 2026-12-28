"""Una vasija distinta en cada tamano."""
from golems.vasijas.anfora import anfora
from golems.vasijas.cratera import cratera
from golems.vasijas.galletero import galletero
from golems.vasijas.haniwa import haniwa
from golems.vasijas.pitos import pitos

VASIJAS = {"diminuto": galletero, "pequeno": anfora, "ancho": cratera, "grande": pitos, "coloso": haniwa}


def barro(tam): return VASIJAS[tam]()
