"""Una vasija distinta en cada tamano."""
from golems.vasijas.anfora import anfora
from golems.vasijas.galletero import galletero
from golems.vasijas.haniwa import haniwa
from golems.vasijas.llama import llama
from golems.vasijas.pitos import pitos

VASIJAS = {"diminuto": galletero, "pequeno": anfora, "ancho": llama, "grande": pitos, "coloso": haniwa}


def barro(tam): return VASIJAS[tam]()
