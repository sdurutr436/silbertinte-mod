"""Recursos de los golems: texturas, modelo (GolemModelle.java), objetos, recetas, botin y textos.
Los cuerpos y su pintura estan en golem_cuerpo.py; el modelo de Java sale de ahi, asi que no puede descuadrarse."""
from PIL import Image
from base import *
from golem_cuerpo import CUERPOS, RAMPAS, empaquetar, metodos, num, pintar

TIPOS = {"lehmling": False, "silberling": False, "steinriese": True, "eichenriese": True}  # nombre: es coloso
GOLEM = ["ernte", "faeller", "wacht", "traeger", "hirte", "grube", "laterne"]
TRAZOS = {"ernte": [6, 7, 8, 7, 4, 0, 4, 2], "faeller": [7, 4, 3, 1, 5, 4], "wacht": [0, 2, 5, 7, 3, 0],
          "traeger": [0, 3, 6, 8, 5, 2], "hirte": [7, 4, 5, 2, 1], "grube": [0, 1, 4, 5, 8], "laterne": [1, 3, 7, 5, 1, 4]}


def modelo_java(todos):
    s = ["package silbertinte.golem;", "",
         "import java.util.Set;", "import java.util.function.Function;",
         "import net.minecraft.client.model.geom.ModelPart;",
         "import net.minecraft.client.model.geom.PartPose;",
         "import net.minecraft.client.model.geom.builders.CubeDeformation;",
         "import net.minecraft.client.model.geom.builders.CubeListBuilder;",
         "import net.minecraft.client.model.geom.builders.LayerDefinition;",
         "import net.minecraft.client.model.geom.builders.MeshDefinition;",
         "import net.minecraft.client.model.geom.builders.PartDefinition;",
         "import net.minecraft.core.Direction;", "",
         "/** GENERADO por herramientas/golem.py: no editar a mano. */",
         "final class GolemModelle {",
         "    static LayerDefinition crear(Tipo t) {",
         "        return switch (t) {"]
    s += [f"            case {n.upper()} -> {n}();" for n in TIPOS]
    s += ["        };", "    }", "",
          "    /** Postura de apagado: lo que se suma a cada pieza. */",
          "    static void apagar(Tipo t, Function<String, ModelPart> pieza) {",
          "        switch (t) {"]
    for nombre, (cuerpo, _, _) in list(todos.items())[:len(TIPOS)]:
        s.append(f"            case {nombre.upper()} -> {{")
        for parte, v in cuerpo.inerte.items():
            assert any(p.nombre == parte for p in cuerpo.piezas), parte
            s.append(f"                suma(pieza.apply(\"{parte}\"), {', '.join(num(x) for x in v)});")
        s.append("            }")
    s += ["        }", "    }", "",
          "    private static void suma(ModelPart p, float x, float y, float z, float rx, float ry, float rz) {",
          "        p.x += x;", "        p.y += y;", "        p.z += z;",
          "        p.xRot += rx;", "        p.yRot += ry;", "        p.zRot += rz;", "    }"]
    s += metodos(todos)
    s.append("}")
    (RAIZ / "src/main/java/silbertinte/golem/GolemModelle.java").write_text("\n".join(s) + "\n", encoding="utf-8", newline="\n")


def hoja_sellos():
    """Los siete trazos, en blanco (al dibujarlos toman el color del elemento). Fila 0: 7x7; fila 1: 13x13 para colosos."""
    img = Image.new("RGBA", (16 * len(GOLEM), 32))
    for k, s in enumerate(GOLEM):
        for fila, paso, margen, grueso in ((0, 3, 0, 1), (1, 5, 1, 2)):
            pts = [(k * 16 + margen + n % 3 * paso, fila * 16 + margen + n // 3 * paso) for n in TRAZOS[s]]
            for (ax, ay), (bx, by) in zip(pts, pts[1:]):
                n = max(abs(bx - ax), abs(by - ay))
                for i in range(n + 1):
                    x, y = round(ax + (bx - ax) * i / n), round(ay + (by - ay) * i / n)
                    img.paste((255, 255, 255, 255), (x, y, x + grueso, y + grueso))
    return img


todos = {}
for tipo, coloso in (TIPOS | {"tracht": False}).items():
    cuerpo = CUERPOS[tipo]()
    medida = (256 if coloso else 128, 128)
    sitios = empaquetar([c for _, c in cuerpo.cajas()], *medida)
    piel, brillo = pintar(cuerpo, sitios, *medida)
    textura(f"entity/golem/{tipo}", piel)
    textura(f"entity/golem/{tipo}_brillo", brillo)
    todos[tipo] = (cuerpo, sitios, medida)
textura("entity/golem/siegel", hoja_sellos())
modelo_java(todos)

# ---------- objetos: figurilla de cada golem ----------
# o contorno, D sombra, B medio, C luz, k hueco, e ojos; L y l son lo que lo adorna (engobe, hojas o musgo)
ICONOS = {
    "lehmling": ["......oooo......", "......oCBo......", "...oooCBBBooo...", "..oLLLLLLLLLlo..", "...okkekkekko...", "..oookekkekooo..",
                 ".oBooCBBBBDooDo.", ".oBo.oCBBDo.oDo.", ".oooCLLLLLlDooo.", ".oCCBBBBBBBBDDo.", "oCBoCBBBBBBDoBDo", "oBBoBBBBBBDDoBDo",
                 ".oo.oBBBBDDo.oo.", ".....oBooBo.....", ".....oBooBo.....", "....oCBooCBo...."],
    "silberling": ["..........o..o..", "....o....oCooCo.", "...oCo....oCCo..", "....oCooooCoo...", "..oooCCCCBoooo..", "..oDDoCeBBoDDo..",
                   "...oooCeBBooo...", "....ooCeBBolo...", "...oCoooBoLLlo..", "...oBCCkkCCLlo..", "...oBokkkkoBo...", "...oDCCkkCCDo...",
                   "....ooLLLloo....", ".....oLlLlo.....", ".....oBooBo.....", ".....ookook....."],
    "steinriese": ["................", "ooo..........ooo", "oLLoo......ooLlo", "oCBLLooooooLLBDo", ".ooBBLLLLllBBoo.", "ooooooBBBBoooooo",
                   "oCBBooeBBeooCBo.", "oBBDoBBBBBDoBDo.", "ooooCBkkkkBDooo.", "oCBBoBkkkkDoCBo.", "oBBDoBkkkkDoBDo.", "oBBDoCBBBBDo.oo.",
                   "ooooooooooo.....", "....oCBooCBo....", "...oCBBooCBBo...", "...oooooooooo..."],
    "eichenriese": ["..........ooo...", "....oooooooDo...", "..ooLLLLLLLooo..", ".oLLLLLLLLlLLlo.", "oLLLLLLllllLLllo", "oLLLllooooolLllo",
                    ".oloooCBBDooolo.", ".oooCeBBBeDoooo.", "..oCoBBDBBDoCDo.", "..oBoLoooolooBDo", "..oBolkkkklloBDo", "..oDoBkkkkDooDo.",
                    "...ooCBBBDDooo..", "....oCBooBDo....", "...oCBDooCBDo...", "..oBooBooBooBo.."]}
ADORNO = {"lehmling": "engobe", "silberling": "hoja_celeste", "steinriese": "musgo", "eichenriese": "hoja_roble"}
CUERO = {"lehmling": "barro", "silberling": "plata", "steinriese": "piedra", "eichenriese": "roble"}


def cinco(k):
    """Los cinco tonos centrales de una rampa: los iconos no usan los extremos."""
    r = RAMPAS[k]
    return r[1:6] if len(r) == 7 else r


for tipo, filas in ICONOS.items():
    t, d = cinco(CUERO[tipo]), cinco(ADORNO[tipo])
    textura(f"item/golem_{tipo}", dibujo(filas, {"o": mezcla(t[0], (18, 16, 30), .62), "D": t[0], "B": t[2], "C": t[4], "k": RAMPAS["hueco"][3],
                                                 "e": (150, 235, 255), "L": d[3], "l": d[1]}))
    modelo_objeto(f"golem_{tipo}")

# ---------- recetas y botin ----------


def receta(tipo, patron, clave):
    escribir(f"data/{ID}/recipe/golem_{tipo}.json", {"type": "minecraft:crafting_shaped", "category": "misc",
             "pattern": patron, "key": clave, "result": {"id": f"{ID}:golem_{tipo}"}})


receta("lehmling", [" A ", "CAC", "C C"], {"A": "minecraft:clay", "C": "minecraft:clay_ball"})
receta("silberling", [" M ", "SMS", "S S"], {"M": f"#{ID}:golem_silberholz", "S": "minecraft:stick"})
receta("steinriese", ["SPS", "SIS", "S S"], {"S": "minecraft:stone", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
receta("eichenriese", ["LPL", "LIL", "L L"], {"L": "minecraft:oak_log", "P": "minecraft:carved_pumpkin", "I": "minecraft:iron_block"})
for tipo in TIPOS:
    escribir(f"data/{ID}/loot_table/entities/{tipo}.json", {"type": "minecraft:entity", "pools": [{"rolls": 1, "entries": [
        {"type": "minecraft:item", "name": f"{ID}:golem_{tipo}"}]}]})

NOMBRES = {"lehmling": "Lehmling", "silberling": "Silberling", "steinriese": "Steinriese", "eichenriese": "Eichenriese"}
es, en = {}, {}
for tipo, n in NOMBRES.items():
    for d in (es, en):
        d[f"entity.{ID}.{tipo}"] = n
        d[f"item.{ID}.golem_{tipo}"] = n
# ---------- ropa ----------
ROPA = {
    "strohhut": ("Strohhut (sombrero de paja)", "Strohhut (straw hat)", "Para un gólem: cosecha más y abona mejor", "For a golem: bigger harvests, better growth",
                 ["................", "................", "................", ".....oooooo.....", "....oCCBBBDo....", "....oCBCBBDo....", "....oBCBBDDo....", "....oRRRRRro....",
                  "..oooRRRRRrooo..", ".oCBCBCBCBCBDDo.", "oCBCBCBCBCBCBDDo", ".ooDDBDBDBDDDoo.", "...oooooooooo...", "................", "................", "................"],
                 "paja", "cinta", [" W ", "WWW", "S S"], {"W": "minecraft:wheat", "S": "minecraft:string"}),
    "grubenhelm": ("Grubenhelm (casco de minero)", "Grubenhelm (miner's helmet)", "Para un gólem: pica el doble en cada golpe", "For a golem: mines twice as much per swing",
                   ["................", "................", "................", ".....oooooo.....", "....oCCBBBDo....", "...oCCBBBBBDo...", "..oCCBooooBBDo..", "..oCBoRRRRoBDo..",
                    "..oCBoRwwRoBDo..", "..oBBoRwwRoDDo..", "..oBBoRRRRoDDo..", ".ooBBBooooBDDoo.", "oCCBBBBBBBBBBDDo", ".oooooooooooooo.", "................", "................"],
                   "cobre", "laton", ["CLC", "C C"], {"C": "minecraft:copper_ingot", "L": "minecraft:lantern"}),
    "rucksack": ("Rucksack (mochila)", "Rucksack (backpack)", "Para un gólem: lleva el triple", "For a golem: carries three times as much",
                 ["................", "..oooooooooooo..", ".oRRrRRrRRrRRro.", ".oRRrRRrRRrRRro.", "..oooooooooooo..", "..oCCCCBBBBBDo..", "..oCCBBBBBBBDo..", "..oCBBBwwBBBDo..",
                  "..oooooowooooo..", "..oBBBBBBBBBDo..", "..oBBooooooBDo..", "..oBBoCCBDoBDo..", "..oBBoCBBDoDDo..", "..oDBooooooDDo..", "...oooooooooo...", "................"],
                 "cuero", "manta", ["LSL", "LCL", "LWL"], {"L": "minecraft:leather", "S": "minecraft:string", "C": "minecraft:chest", "W": "#minecraft:wool"}),
    "schal": ("Schal (bufanda)", "Schal (scarf)", "Para un gólem: no sirve para nada. Le encanta", "For a golem: quite useless. They love it",
              ["................", "................", "....oooooooo....", "...oCCBBBBBDo...", "..oCBooooooDDo..", "..oBo......oDo..", "..oBCo....oBDo..", "..oDBCooooBBDo..",
               "...oDBBCBBBDo...", "....oooCBDoo....", "......oCBDo.....", "......oBCDo.....", "......oCBDo.....", "......oBCDo.....", "......o.o.o.....", "................"],
              "lana", "cinta", ["WWW", "W  "], {"W": "#minecraft:wool"})}
for k, (ne, nn, ae, an, filas, tela, adorno, patron, clave) in ROPA.items():
    t, d, w = cinco(tela), cinco(adorno), RAMPAS["laton"][4]
    textura(f"item/{k}", dibujo(filas, {"o": mezcla(t[0], (18, 16, 30), .62), "D": t[0], "B": t[2], "C": t[4], "R": d[3], "r": d[1], "w": w}))
    modelo_objeto(k)
    escribir(f"data/{ID}/recipe/{k}.json", {"type": "minecraft:crafting_shaped", "category": "misc", "pattern": patron, "key": clave, "result": {"id": f"{ID}:{k}"}})
    es[f"item.{ID}.{k}"], en[f"item.{ID}.{k}"], es[f"item.{ID}.{k}.ayuda"], en[f"item.{ID}.{k}.ayuda"] = ne, nn, ae, an
es[f"{ID}.golem.ajeno"] = "Este gólem obedece a otra persona."
en[f"{ID}.golem.ajeno"] = "This golem answers to someone else."
fragmento("golem", es, en, {f"{ID}:item/golem_silberholz": [{"id": f"{ID}:silberbretter", "required": False}]})

# ---------- estructura de pruebas: llano de 24x24 con 4 capas de piedra (aisla el radio de 16 entre pruebas) ----------
import gzip, struct


def nbt(v):
    """(tipo, bytes) de un valor NBT."""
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
    "DataVersion": 5023, "size": [24, 9, 24], "entities": [], "palette": [{"id": "minecraft:stone"}],
    "blocks": [{"pos": [x, y, z], "state": 0} for x in range(24) for y in range(4) for z in range(24)]})[1], mtime=0))
