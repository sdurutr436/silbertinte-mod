"""Textos comunes: elementos, sellos y avisos."""
from base import *

ELEM = {"silber": ("Plata", "Silver"), "feuer": ("fuego", "fire"), "wasser": ("agua", "water"), "erde": ("tierra", "earth"), "wind": ("viento", "wind"),
        "licht": ("luz", "light"), "ordnung": ("orden", "order"), "zerfall": ("descomposición", "decay"), "blitz": ("rayo", "lightning"),
        "frost": ("hielo", "frost"), "metall": ("metal", "metal"), "leben": ("vida", "life"), "leere": ("vacío", "void"), "zeit": ("tiempo", "time")}
SI = {"pfeil": ("Flecha", "Arrow"), "bluete": ("Flor", "Bloom"), "mantel": ("Manto", "Cloak"), "spur": ("Huella", "Trace"), "ernte": ("Cosecha", "Harvest"),
      "faeller": ("Leñador", "Feller"), "wacht": ("Guardia", "Watch"), "traeger": ("Porteador", "Carrier"), "hirte": ("Pastor", "Shepherd"),
      "grube": ("Cantera", "Quarry"), "laterne": ("Farol", "Lantern")}
es = {"itemGroup.silbertinte": "Silbertinte", "silbertinte.descubierto": "Nueva página en el cuaderno: %s"}
en = {"itemGroup.silbertinte": "Silbertinte", "silbertinte.descubierto": "New page in the notebook: %s"}
RA = {"weit": ("Lejos (más alcance)", "Far (longer reach)"), "schnell": ("Deprisa (menos espera)", "Quick (shorter cooldown)"), "lang": ("Duradero (dura más)", "Lasting (lasts longer)"),
      "doppelt": ("Doble (se repite, más flojo)", "Twofold (repeats, weaker)"), "breit": ("Ancho (más radio, menos alcance)", "Wide (wider, shorter reach)"),
      "sanft": ("Suave (sin daño ni destrozos)", "Gentle (no damage or breakage)"), "stark": ("Fuerte (dura menos)", "Strong (shorter)"),
      "still": ("Callado (sin ruido ni brillo)", "Silent (no sound or glow)")}
for pref, d in (("element", ELEM), ("siegel", SI), ("rand", RA)):
    for k, (a, b) in d.items():
        if pref == "element":  # solo los elementos guardan su nombre aleman
            a, b = f"{k.capitalize()} ({a.lower()})", f"{k.capitalize()} ({b.lower()})"
        es[f"{pref}.silbertinte.{k}"], en[f"{pref}.silbertinte.{k}"] = a, b
fragmento("kern", es, en)
