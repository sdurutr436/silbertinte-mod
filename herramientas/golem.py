"""Recursos de los golems."""
import math
import sys
from concurrent.futures import ProcessPoolExecutor
from PIL import Image
from base import *
from figuras.java import metodos, num
from figuras.paleta import RAMPAS
from golems.catalogo import CUERPOS, TIPOS, hornear
from golems.datos import datos, tendidos
from golems.esqueleto import TAMANOS

GOLEM = ["ernte", "faeller", "wacht", "traeger", "hirte", "grube", "laterne"]
TRAZOS = {"ernte": [6, 7, 8, 7, 4, 0, 4, 2], "faeller": [7, 4, 3, 1, 5, 4], "wacht": [0, 2, 5, 7, 3, 0],
          "traeger": [0, 3, 6, 8, 5, 2], "hirte": [7, 4, 5, 2, 1], "grube": [0, 1, 4, 5, 8], "laterne": [1, 3, 7, 5, 1, 4]}


def modelo_java(todos):
    s = ["package silbertinte.golem;", "",
         "import java.util.List;", "import java.util.Set;", "import java.util.function.Function;", "import java.util.function.ToDoubleFunction;",
         "import net.minecraft.client.model.geom.ModelPart;",
         "import net.minecraft.client.model.geom.PartPose;",
         "import net.minecraft.client.model.geom.builders.CubeDeformation;",
         "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
         "import net.minecraft.client.model.geom.builders.LayerDefinition;",
         "import net.minecraft.client.model.geom.builders.MeshDefinition;",
         "import net.minecraft.client.model.geom.builders.PartDefinition;",
         "import net.minecraft.core.Direction;", "",
         "// generado por herramientas/golem.py",
         "final class GolemModelle {",
         "    static LayerDefinition crear(String cuerpo) {",
         "        return switch (cuerpo) {"]
    s += [f'            case "{n}" -> {n}();' for n in todos]
    s += ["            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }", "",
          "    static void apagar(String cuerpo, Function<String, ModelPart> pieza, ToDoubleFunction<String> peso) {",
          "        switch (cuerpo) {"]
    for nombre, (cuerpo, _, _) in todos.items():
        if not cuerpo.inerte: continue
        s.append(f'            case "{nombre}" -> {{')
        for parte, v in cuerpo.inerte.items():
            assert any(p.nombre == parte for p in cuerpo.piezas), parte
            s.append(f"                suma(pieza.apply(\"{parte}\"), (float) peso.applyAsDouble(\"{parte}\"), {', '.join(num(x) for x in v)});")
        s.append("            }")
    s += ["            default -> throw new IllegalArgumentException(cuerpo);", "        }", "    }", "",
          "    private static void suma(ModelPart p, float peso, float x, float y, float z, float rx, float ry, float rz) {",
          "        p.x += x * peso;", "        p.y += y * peso;", "        p.z += z * peso;",
          "        p.xRot += rx * peso;", "        p.yRot += ry * peso;", "        p.zRot += rz * peso;", "    }"]
    s += datos(todos) + tendidos(todos) + metodos(todos)
    s.append("}")
    (RAIZ / "src/main/java/silbertinte/golem/GolemModelle.java").write_text("\n".join(s) + "\n", encoding="utf-8", newline="\n")


def recorridos_java(cumulos):  # aparte del modelo, que solo esta en el cliente
    s = ["package silbertinte.golem;", "", "import java.util.Map;", "", "// generado por herramientas/golem.py", "final class Recorridos {"]
    for n, c in cumulos.items():
        filas = [f'            Map.entry("{p}", new Recorrido(new Orden({num(a)}, {num(b)}), {", ".join(num(v) for v in via)}))' for p, ((a, b), via) in c.recorridos.items()]
        s += [f"    static Map<String, Recorrido> {n}() {{", "        return Map.ofEntries(", ",\n".join(filas) + ");", "    }", ""]
    s += ["    private Recorridos() {}", "}"]
    (RAIZ / "src/main/java/silbertinte/golem/Recorridos.java").write_text("\n".join(s) + "\n", encoding="utf-8", newline="\n")


def hoja_sellos():  # fila 0: 5x5; las otras dos, 7x7 y 13x13
    img = Image.new("RGBA", (16 * len(GOLEM), 48))
    for k, s in enumerate(GOLEM):
        for fila, paso, margen, grueso in ((0, 2, 0, 1), (1, 3, 0, 1), (2, 5, 1, 2)):
            pts = [(k * 16 + margen + n % 3 * paso, fila * 16 + margen + n // 3 * paso) for n in TRAZOS[s]]
            for (ax, ay), (bx, by) in zip(pts, pts[1:]):
                n = max(abs(bx - ax), abs(by - ay))
                for i in range(n + 1):
                    x, y = round(ax + (bx - ax) * i / n), round(ay + (by - ay) * i / n)
                    img.paste((255, 255, 255, 255), (x, y, x + grueso, y + grueso))
    return img


def rastro():  # mancha de tinta: redonda, con el borde roto y unas gotas sueltas
    img = Image.new("RGBA", (16, 16))
    for x in range(16):
        for y in range(16):
            lejos, vuelta = math.hypot(x - 7.5, y - 7.5), math.atan2(y - 7.5, x - 7.5)
            borde = 5.6 + .9 * math.sin(vuelta * 3 + 1) + .6 * math.sin(vuelta * 7)
            if lejos < borde: img.putpixel((x, y), (150, 150, 158, 235) if lejos > borde - 1.4 else (110, 110, 120, 235))
    for x, y in ((1, 3), (14, 5), (3, 14), (13, 14)): img.putpixel((x, y), (150, 150, 158, 200))
    img.putpixel((6, 5), (235, 235, 240, 235))
    img.putpixel((7, 5), (235, 235, 240, 235))
    return img


def halo():  # luz cuadrada que se apaga hacia fuera, a escalones
    img = Image.new("RGBA", (16, 16))
    for x in range(16):
        for y in range(16):
            lejos = max(abs(x - 7.5), abs(y - 7.5)) + min(abs(x - 7.5), abs(y - 7.5)) * .35
            img.putpixel((x, y), (255, 255, 255, min(230, int(max(0, 1 - lejos / 9) * 6 + .5) * 60)))
    return img


todos = {}
nombres = list(CUERPOS)
sys.modules["__main__"].__dict__.pop("__file__", None)  # sin esto, cada proceso hijo ejecutaria el guion entero
with ProcessPoolExecutor(6) as obreros: pintados = list(obreros.map(hornear, nombres))
for nombre, (sitios, medida, piel, brillo) in zip(nombres, pintados):
    cuerpo = CUERPOS[nombre]()
    textura(f"entity/golem/{nombre}", piel)
    textura(f"entity/golem/{nombre}_brillo", brillo)
    todos[nombre] = (cuerpo, sitios, medida)
textura("entity/golem/siegel", hoja_sellos())
textura("entity/golem/halo", halo())
textura("entity/golem/rastro", rastro())
modelo_java(todos)
recorridos_java({"cantera": CUERPOS["steinriese_grande"](), "penasco": CUERPOS["steinriese_coloso"]()})

ICONOS = {  # o contorno, D sombra, B medio, C luz, k hueco, e ojos, L y l adorno, p placa
    "lehmling": ["......oooo......", "......oCBo......", "...oooCBBBooo...", "..oLLLLLLLLLlo..", "...okkekkekko...", "..oookekkekooo..",
                 ".oBooCBBBBDooDo.", ".oBo.oCBBDo.oDo.", ".oooCLLLLLlDooo.", ".oCCBBBBBBBBDDo.", "oCBoCBppBBBDoBDo", "oBBoBBppBBDDoBDo",
                 ".oo.oBBBBDDo.oo.", ".....oBooBo.....", ".....oBooBo.....", "....oCBooCBo...."],
    "silberling": ["........oo......", ".......oLLo.....", "......oLLLLo....", "......oLppLo....", "......oLppLo....", ".......oLLo.....",
                   "........olo.....", "....ooooLoooo...", "...oCCCBLBBBBo..", "..oCCBBBBBBBDDo.", "..oCBeeBBeeBDDo.", ".owBBeeBBeeBBwo.",
                   ".owwBBBBBBBBwwo.", ".oowwBBBBBBwwoo.", "..ooDDDDDDDDoo..", "....oooooooo...."],
    "steinriese": [".....w..w..w....", "....owoowoow....", ".ooooCCCCCCooooo", "oCCBoBBBBBBoCCBo", "oCBBoeBDDeBoCBBo", "oBBDoBBDDBBoBBDo",
                   ".oooookBkBkooooo", ".oCBBooooooCBBo.", "oCBBoCBppBDoCBBo", "oBBDoBBppBDoBBDo", "oCCBooBBBDooCCBo", "oCBBDoooooooCBBo",
                   "ooooooCBoCBooooo", "...oCBBooCBBo...", "...oBBDooBBDo...", "...owwwoowwwo..."],
    "eichenriese": ["..o..o....o..o..", "..oBoBo..oBoBo..", "...oBBooooBBo...", ".oooBBCCCCBBooo.", "oLLoBeBBBBeBoLLo", "oLLLoBBDDBBoLLlo",
                    ".oLlooLLLLooLlo.", "oLLooLLLlLlooLLo", "oLlooBCppBBooLlo", "ooooBBBppBBooooo", "oLLooLlLLlLooLLo", "oLlloLLllLlooLlo",
                    ".w.wooCBoCBoLlo.", "..w.oLLooLLo.oLo", "....oLlooLlo..oo", "....owwoowwo...."],
    "minero": ["oo............oo", "oho..oooooo..oho", ".ohooLLLLLLooho.", "..ohoLLllLLoho..", "...oohhhhhhoo...", "...oheehheeho...",
               ".oooohhwwhhoooo.", "oLLoohkhkhkooLLo", "oLlooooooooooLlo", "oLLoCBBppBBDoLLo", ".oooCBBppBBDooo.", "ohhooeoeoeooohho",
               "ohDoolllllloohho", ".oo.oCBooCBo.oo.", "....ollooollo...", "...ohhhoohhho..."],
    "barrenero": [".......ol.......", "......oLlo......", "......olLo......", ".....oLlLlo.....", ".....olLlLo.....", ".oooowwwwwwoooo.",
                  "oCCCoheehehoCCCo", "oCBBohhhhhhoBBDo", "owBwooohhooowBwo", "oBBDoCBppBDoBBDo", "owwwoCBppBDowwwo", "oLlLoohhhhooLlLo",
                  "olLloCBooBDolLlo", ".oLlooooooooLlo.", "..olohhoohholo..", "...o.oooooo.o..."]}
ADORNO = {"lehmling": "engobe", "silberling": "hoja_palida", "steinriese": "musgo", "eichenriese": "hoja_roble", "minero": "coraza", "barrenero": "acero_azul"}
CUERO = {"lehmling": "barro", "silberling": "savia_gris", "steinriese": "piedra", "eichenriese": "roble", "minero": "pizarra", "barrenero": "coraza"}

PLACA = {"lehmling": RAMPAS["engobe"][4], "silberling": RAMPAS["savia_gris"][1], "steinriese": RAMPAS["piedra_clara"][6], "eichenriese": RAMPAS["madera"][4], "minero": RAMPAS["hierro"][5], "barrenero": RAMPAS["hierro"][5]}


def cinco(k):
    r = RAMPAS[k]
    return r[1:6] if len(r) == 7 else r


for tipo, filas in ICONOS.items():
    t, d = cinco(CUERO[tipo]), cinco(ADORNO[tipo])
    textura(f"item/golem_{tipo}", dibujo(filas, {"o": mezcla(t[0], (18, 16, 30), .62), "D": t[0], "B": t[2], "C": t[4], "k": RAMPAS["hueco"][3],
                                                 "e": (150, 235, 255), "L": d[3], "l": d[1], "p": PLACA[tipo], "h": RAMPAS["hierro"][3], "w": RAMPAS[{"silberling": "savia_azul", "steinriese": "cuarzo", "eichenriese": "espina"}.get(tipo, "laton")][-2],
                                                 "m": RAMPAS["madera"][2], "r": RAMPAS["cuero"][2]}))
    modelo = lambda g: {"type": "minecraft:model", "model": f"{ID}:item/golem_{tipo}_{g}"}
    for g in TAMANOS:
        escribir(f"assets/{ID}/models/item/golem_{tipo}_{g}.json", {"parent": "minecraft:item/generated",
                 "textures": {"layer0": f"{ID}:item/golem_{tipo}", "layer1": f"{ID}:item/golem_puntos_{g}"}})
    escribir(f"assets/{ID}/items/golem_{tipo}.json", {"model": {"type": "minecraft:select", "property": "minecraft:component", "component": f"{ID}:tamano",
             "cases": [{"when": g, "model": modelo(g)} for g in TAMANOS], "fallback": modelo(TIPOS[tipo][1])}})
for n, g in enumerate(TAMANOS, 1):
    img = Image.new("RGBA", (16, 16))
    for i in range(n):
        x = 14 - 2 * i
        img.paste((40, 30, 34, 255), (x - 1, 13, x + 2, 16))
    for i in range(n): img.paste((255, 226, 120, 255), (14 - 2 * i, 14, 15 - 2 * i, 15))
    textura(f"item/golem_puntos_{g}", img)

# Recetas


def receta(tipo, patron, clave, tamano=None):
    escribir(f"data/{ID}/recipe/golem_{tipo}{f'_{tamano}' if tamano else ''}.json", {"type": "minecraft:crafting_shaped", "category": "misc",
             "pattern": patron, "key": clave, "result": {"id": f"{ID}:golem_{tipo}", **({"components": {f"{ID}:tamano": tamano}} if tamano else {})}})


receta("lehmling", [" A ", "CAC", "C C"], {"A": "minecraft:clay", "C": "minecraft:clay_ball"})
receta("silberling", [" M ", "SMS", "S S"], {"M": f"#{ID}:golem_silberholz", "S": "minecraft:stick"})
receta("steinriese", ["SPS", "SIS", "S S"], {"S": "minecraft:stone", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
DEEP = ["minecraft:deepslate", "minecraft:cobbled_deepslate"]
receta("minero", ["ILI", "DID", "D D"], {"D": DEEP, "I": "minecraft:iron_ingot", "L": "minecraft:lantern"})
receta("barrenero", ["PCP", "CIC", "C C"], {"P": "minecraft:pointed_dripstone", "C": "minecraft:copper_ingot", "I": "minecraft:iron_block"})
receta("eichenriese", ["LPL", "LIL", "L L"], {"L": "minecraft:oak_log", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
# cada tamano cuesta 2, 4, 6 y 8 de su material
MATERIAL = {"lehmling": "minecraft:clay", "silberling": f"#{ID}:golem_silberholz", "steinriese": "minecraft:stone", "eichenriese": "minecraft:oak_log", "minero": DEEP, "barrenero": "minecraft:copper_ingot"}
ALMA = {"lehmling": "minecraft:clay_ball", "silberling": "minecraft:stick", "steinriese": "minecraft:carved_pumpkin", "eichenriese": "minecraft:carved_pumpkin", "minero": "minecraft:lantern", "barrenero": "minecraft:pointed_dripstone"}
for tipo in TIPOS:
    if tipo in ("lehmling", "silberling"): receta(tipo, ["AMA"], {"A": ALMA[tipo], "M": MATERIAL[tipo]}, "diminuto")
    else: receta(tipo, ["A", "I", "M"], {"A": ALMA[tipo], "I": "minecraft:iron_ingot", "M": MATERIAL[tipo]}, "diminuto")
    escribir(f"data/{ID}/recipe/golem_{tipo}_crecer.json", {"type": f"{ID}:crecer", "golem": f"{ID}:golem_{tipo}", "material": MATERIAL[tipo]})

NOMBRES = {"lehmling": ("Gólem de barro", "Clay Golem"), "silberling": ("Gólem de plata", "Silver Golem"),
           "steinriese": ("Gólem de piedra", "Stone Golem"), "eichenriese": ("Gólem de roble", "Oak Golem"), "minero": ("Gólem minero", "Miner Golem"), "barrenero": ("Gólem barrenero", "Driller Golem")}
es, en = {}, {}
for tipo, n in NOMBRES.items():
    for d, x in zip((es, en), n):
        d[f"entity.{ID}.{tipo}"] = d[f"item.{ID}.golem_{tipo}"] = x
# Ropa
ROPA = {
    "strohhut": ("Sombrero de paja", "Straw hat", "Para un gólem: cosecha más y abona mejor", "For a golem: bigger harvests, better growth",
                 ["................", "................", "................", ".....oooooo.....", "....oCCBBBDo....", "....oCBCBBDo....", "....oBCBBDDo....", "....oRRRRRro....",
                  "..oooRRRRRrooo..", ".oCBCBCBCBCBDDo.", "oCBCBCBCBCBCBDDo", ".ooDDBDBDBDDDoo.", "...oooooooooo...", "................", "................", "................"],
                 "paja", "cinta", [" W ", "WWW", "S S"], {"W": "minecraft:wheat", "S": "minecraft:string"}),
    "grubenhelm": ("Casco de minero", "Miner's helmet", "Para un gólem: pica el doble en cada golpe", "For a golem: mines twice as much per swing",
                   ["................", "................", "................", ".....oooooo.....", "....oCCBBBDo....", "...oCCBBBBBDo...", "..oCCBooooBBDo..", "..oCBoRRRRoBDo..",
                    "..oCBoRwwRoBDo..", "..oBBoRwwRoDDo..", "..oBBoRRRRoDDo..", ".ooBBBooooBDDoo.", "oCCBBBBBBBBBBDDo", ".oooooooooooooo.", "................", "................"],
                   "cobre", "laton", ["CLC", "C C"], {"C": "minecraft:copper_ingot", "L": "minecraft:lantern"}),
    "rucksack": ("Mochila", "Backpack", "Para un gólem: lleva el triple", "For a golem: carries three times as much",
                 ["................", "..oooooooooooo..", ".oRRrRRrRRrRRro.", ".oRRrRRrRRrRRro.", "..oooooooooooo..", "..oCCCCBBBBBDo..", "..oCCBBBBBBBDo..", "..oCBBBwwBBBDo..",
                  "..oooooowooooo..", "..oBBBBBBBBBDo..", "..oBBooooooBDo..", "..oBBoCCBDoBDo..", "..oBBoCBBDoDDo..", "..oDBooooooDDo..", "...oooooooooo...", "................"],
                 "cuero", "manta", ["LSL", "LCL", "LWL"], {"L": "minecraft:leather", "S": "minecraft:string", "C": "minecraft:chest", "W": "#minecraft:wool"}),
    "schal": ("Bufanda", "Scarf", "Para un gólem: no sirve para nada. Le encanta", "For a golem: quite useless. They love it",
              ["................", "................", "....oooooooo....", "...oCCBBBBBDo...", "..oCBooooooDDo..", "..oBo......oDo..", "..oBCo....oBDo..", "..oDBCooooBBDo..",
               "...oDBBCBBBDo...", "....oooCBDoo....", "......oCBDo.....", "......oBCDo.....", "......oCBDo.....", "......oBCDo.....", "......o.o.o.....", "................"],
              "lana", "cinta", ["WWW", "W  "], {"W": "#minecraft:wool"})}
for k, (ne, nn, ae, an, filas, tela, adorno, patron, clave) in ROPA.items():
    t, d, w = cinco(tela), cinco(adorno), RAMPAS["laton"][4]
    textura(f"item/{k}", dibujo(filas, {"o": mezcla(t[0], (18, 16, 30), .62), "D": t[0], "B": t[2], "C": t[4], "R": d[3], "r": d[1], "w": w}))
    modelo_objeto(k)
    escribir(f"data/{ID}/recipe/{k}.json", {"type": "minecraft:crafting_shaped", "category": "misc", "pattern": patron, "key": clave, "result": {"id": f"{ID}:{k}"}})
    es[f"item.{ID}.{k}"], en[f"item.{ID}.{k}"], es[f"item.{ID}.{k}.ayuda"], en[f"item.{ID}.{k}.ayuda"] = ne, nn, ae, an
for g, a, b in (("diminuto", "diminuto", "Tiny"), ("pequeno", "pequeño", "Small"), ("ancho", "ancho", "Wide"), ("grande", "grande", "Large"), ("coloso", "coloso", "Colossal")):
    es[f"{ID}.tamano.{g}"], en[f"{ID}.tamano.{g}"] = a, b
es[f"{ID}.golem.nombre"], en[f"{ID}.golem.nombre"] = "%1$s %2$s", "%2$s %1$s"
es[f"{ID}.golem.ajeno"] = "Este gólem obedece a otra persona."
en[f"{ID}.golem.ajeno"] = "This golem answers to someone else."
fragmento("golem", es, en, {f"{ID}:item/golem_silberholz": [{"id": f"{ID}:silberbretter", "required": False}]})

import gzip, struct  # llano de 40x40: se usan 24x24 y el resto aisla del coloso vecino


def nbt(v):  # (tipo, bytes)
    if isinstance(v, int):
        return 3, struct.pack(">i", v)
    if isinstance(v, str):
        return 8, struct.pack(">H", len(v)) + v.encode()
    if isinstance(v, list):
        items = [nbt(x) for x in v]
        return 9, bytes([items[0][0] if items else 0]) + struct.pack(">i", len(items)) + b"".join(b for _, b in items)
    out = b""
    for k, x in v.items():
        t, b = nbt(x)
        out += bytes([t]) + nbt(k)[1] + b
    return 10, out + b"\0"


llano = RES / f"data/{ID}/structure/golem_llano.nbt"
llano.parent.mkdir(parents=True, exist_ok=True)
llano.write_bytes(gzip.compress(b"\x0a\0\0" + nbt({
    "DataVersion": 5023, "size": [40, 9, 40], "entities": [], "palette": [{"id": "minecraft:stone"}],
    "blocks": [{"pos": [x, y, z], "state": 0} for x in range(40) for y in range(4) for z in range(40)]})[1], mtime=0))
