"""Ayudas comunes de los generadores."""
import json, random, re
from pathlib import Path
from PIL import Image

RAIZ = Path(__file__).resolve().parent.parent
RES = RAIZ / "src/main/resources"
ID = "silbertinte"
ELEMENTOS = {"silber": "D8E4F0", "feuer": "FF6B35", "wasser": "2E86DE", "erde": "8D6E4B", "wind": "BFF0D4", "licht": "FFE066",
             "ordnung": "F4F1FF", "zerfall": "5B4B6B", "blitz": "9D7BFF", "frost": "8FE3FF", "metall": "A9B4BD", "leben": "5FD068",
             "leere": "2B1B4D", "zeit": "E0A84F"}
PRIMARIOS = list(ELEMENTOS)[1:8]
NOMBRES = {"silber": ("Silber", "plata", "silver"), "feuer": ("Feuer", "fuego", "fire"), "wasser": ("Wasser", "agua", "water"),
           "erde": ("Erde", "tierra", "earth"), "wind": ("Wind", "viento", "wind"), "licht": ("Licht", "luz", "light"),
           "ordnung": ("Ordnung", "orden", "order"), "zerfall": ("Zerfall", "descomposición", "decay"), "blitz": ("Blitz", "rayo", "lightning"),
           "frost": ("Frost", "hielo", "frost"), "metall": ("Metall", "metal", "metal"), "leben": ("Leben", "vida", "life"),
           "leere": ("Leere", "vacío", "void"), "zeit": ("Zeit", "tiempo", "time")}
INSCRIPCIONES = {m[1].lower(): dict(base=m[2], tinta=m[3].lower(), coste=int(m[4]), cantidad=int(m[5]), trazo=[int(n) for n in m[6].split(",")])
                 for m in re.finditer(r'^    ([A-Z_]+)\("(\w+)", Element\.(\w+), (\d+), (\d+), ([\d, ]+)\)', (RAIZ / "src/main/java/silbertinte/Inschrift.java").read_text(encoding="utf-8"), re.M)}
assert len(INSCRIPCIONES) == 13
SIEGEL = ["pfeil", "bluete", "mantel", "spur", "ernte", "faeller", "wacht", "traeger", "hirte", "grube", "laterne"]


def rgb(h): return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


def mezcla(a, b, t): return tuple(round(x + (y - x) * t) for x, y in zip(a, b))


def rampa(h, n=5):  # n tonos, del mas oscuro al mas claro
    c = rgb(h)
    return [mezcla((18, 16, 38), c, .35 + .65 * i / (n // 2)) if i <= n // 2 else mezcla(c, (255, 255, 255), .55 * (i - n // 2) / (n - 1 - n // 2)) for i in range(n)]


def escribir(ruta, datos):
    p = RES / ruta
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(datos, indent=1, ensure_ascii=False) + "\n", encoding="utf-8", newline="\n")


def textura(ruta, img):
    p = RES / f"assets/{ID}/textures/{ruta}.png"
    p.parent.mkdir(parents=True, exist_ok=True)
    img.save(p)


def dibujo(filas, paleta):  # . = transparente
    img = Image.new("RGBA", (len(filas[0]), len(filas)))
    for y, f in enumerate(filas):
        for x, c in enumerate(f):
            if c != ".":
                img.putpixel((x, y), tuple(paleta[c]) + ((255,) if len(paleta[c]) == 3 else ()))
    return img


def ruido(tonos, semilla, w=16, h=16, pesos=None):
    r = random.Random(semilla)
    img = Image.new("RGBA", (w, h))
    img.putdata([tuple(r.choices(tonos, pesos)[0]) + (255,) for _ in range(w * h)])
    return img


def modelo_objeto(nombre, padre="minecraft:item/generated", textura_=None):
    escribir(f"assets/{ID}/items/{nombre}.json", {"model": {"type": "minecraft:model", "model": f"{ID}:item/{nombre}"}})
    escribir(f"assets/{ID}/models/item/{nombre}.json", {"parent": padre, "textures": {"layer0": textura_ or f"{ID}:item/{nombre}"}})


def objeto_de_bloque(nombre, modelo=None):
    escribir(f"assets/{ID}/items/{nombre}.json", {"model": {"type": "minecraft:model", "model": modelo or f"{ID}:block/{nombre}"}})


def bloque_simple(nombre):
    escribir(f"assets/{ID}/blockstates/{nombre}.json", {"variants": {"": {"model": f"{ID}:block/{nombre}"}}})
    escribir(f"assets/{ID}/models/block/{nombre}.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"{ID}:block/{nombre}"}})
    objeto_de_bloque(nombre)


def suelta_si_mismo(nombre):
    escribir(f"data/{ID}/loot_table/blocks/{nombre}.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [
        {"type": "minecraft:item", "name": f"{ID}:{nombre}"}], "conditions": [{"condition": "minecraft:survives_explosion"}]}]})


def fragmento(modulo, es=None, en=None, etiquetas=None):  # {'minecraft:block/mineable/pickaxe': ['silbertinte:dekanter']}
    p = RAIZ / f"herramientas/fragmentos/{modulo}.json"
    p.write_text(json.dumps({"es": es or {}, "en": en or {}, "tags": etiquetas or {}}, indent=1, ensure_ascii=False) + "\n", encoding="utf-8", newline="\n")
