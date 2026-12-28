"""Una vasija distinta en cada tamano."""
from golems.vasijas.anfora import anfora
from golems.vasijas.cratera import cratera
from golems.vasijas.galletero import galletero
from golems.vasijas.haniwa import haniwa
from golems.vasijas.llama import llama
from golems.vasijas.pitos import pitos

VASIJAS = {"diminuto": galletero, "pequeno": anfora, "ancho": cratera, "grande": pitos, "coloso": haniwa}
SORPRESAS = {"lehmling_ancho_llama": llama}  # las variantes de Variante.java que no son la habitual


def barro(tam): return VASIJAS[tam]()
