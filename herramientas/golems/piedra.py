from golems.bastion import bastion
from golems.bivalvo import bivalvo
from golems.cantera import cantera
from golems.munones import MODELOS
from golems.muro import muro
from golems.penasco import penasco

FIGURAS = {"diminuto": bivalvo, "pequeno": lambda: muro("parejo"), "ancho": bastion, "grande": cantera, "coloso": penasco}
MUROS = {f"steinriese_pequeno_{m}": lambda m=m: muro(m) for m in MODELOS if m != "parejo"}  # como en Variante.java


def piedra(tam): return FIGURAS[tam]()
