"""Golems de plata: cada tamano es una fase del arbol, con menos savia y mas madera. El ancho va aparte, es un tocon."""
from golems.arbol_joven import coloso
from golems.brinzal import grande
from golems.brote import brote
from golems.semilla import semilla
from golems.tocon import ancho

FASES = {"diminuto": semilla, "pequeno": brote, "ancho": ancho, "grande": grande, "coloso": coloso}


def plata(tam): return FASES[tam]()
