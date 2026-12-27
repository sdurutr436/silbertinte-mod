"""Textos comunes: elementos, sellos y avisos."""
from base import *

ELEM = {"silber": ("Plata", "Silver"), "feuer": ("fuego", "fire"), "wasser": ("agua", "water"), "erde": ("tierra", "earth"), "wind": ("viento", "wind"),
        "licht": ("luz", "light"), "ordnung": ("orden", "order"), "zerfall": ("descomposición", "decay"), "blitz": ("rayo", "lightning"),
        "frost": ("hielo", "frost"), "metall": ("metal", "metal"), "leben": ("vida", "life"), "leere": ("vacío", "void"), "zeit": ("tiempo", "time")}
SI = {"pfeil": ("flecha", "arrow"), "bluete": ("flor", "bloom"), "mantel": ("manto", "cloak"), "spur": ("huella", "trace"), "ernte": ("cosecha", "harvest"),
      "faeller": ("leñador", "feller"), "wacht": ("guardia", "watch"), "traeger": ("porteador", "carrier"), "hirte": ("pastor", "shepherd"),
      "grube": ("cantera", "quarry"), "laterne": ("farol", "lantern")}
BONITO = {"bluete": "Blüte", "faeller": "Fäller", "traeger": "Träger"}
es = {"itemGroup.silbertinte": "Silbertinte", "silbertinte.descubierto": "Nueva página en el Reisebuch: %s"}
en = {"itemGroup.silbertinte": "Silbertinte", "silbertinte.descubierto": "New page in the Reisebuch: %s"}
RA = {"weit": ("más alcance", "longer reach"), "schnell": ("menos espera", "shorter cooldown"), "lang": ("dura más", "lasts longer"),
      "doppelt": ("se repite, más flojo", "repeats, weaker"), "breit": ("más radio, menos alcance", "wider, shorter reach"),
      "sanft": ("sin daño ni destrozos", "no damage or breakage"), "stark": ("más fuerte, dura menos", "stronger, shorter"),
      "still": ("sin ruido ni brillo", "no sound or glow")}
for pref, d in (("element", ELEM), ("siegel", SI), ("rand", RA)):
    for k, (a, b) in d.items():
        n = "Silber" if k == "silber" else BONITO.get(k, k.capitalize())
        es[f"{pref}.silbertinte.{k}"] = f"{n} ({a.lower()})"
        en[f"{pref}.silbertinte.{k}"] = f"{n} ({b.lower()})"
fragmento("kern", es, en)
