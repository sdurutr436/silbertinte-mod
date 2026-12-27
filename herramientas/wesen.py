from base import *
import numpy as np
from figuras.choques import separar
from figuras.cuerpo import LADOS, Cuerpo, lado
from figuras.despliegue import empaquetar
from figuras.geometria import caras, rejilla
from figuras.java import metodos
from figuras.paleta import RAMPA_DE, RAMPAS
from figuras.pintura import pintar
from figuras.ruido import ondas

RAMPAS.update({k: [tuple(bytes.fromhex(h)) for h in v.split()] for k, v in {
    "tinta": "8C8F9C B4B7C2 D2D4DC E8E9EE FAFAFC",
    "papel": "A9AFC4 C9CDDB E2E4EC F2F3F7 FEFEFF",
    "canto_papel": "8E95AD AAB0C4 C3C8D7 D8DBE6 E9EBF1",
    "fieltro": "3A4058 474E69 555D7A 656D8A 767E9A"}.items()})
RAMPA_DE.update(renglon="papel", rostro="papel")


def klecksling():  # el papel solo se ve con un sello aprendido
    c = Cuerpo("klecksling", False)
    c.pieza("charco", (0, 24, 0)).caja(-5, 23, -5, 10, 1, 10, "tinta")
    g = c.pieza("gota", (0, 23.5, 0))
    g.caja(-4, 17, -4, 8, 6, 8, "tinta").caja(-3, 16, -3, 6, 1, 6, "tinta")
    g.hija("cima", (0, 16, .5), (.12, 0, 0)).caja(-1.5, 14, -1, 3, 2, 3, "tinta").caja(-.5, 12.5, 0, 1, 2, 1, "tinta")
    g.hija("papel", (1.5, 17, 1.5), (-.1, .5, .22)).caja(-.5, 12, 1.5, 4, 6, 0, "tinta")
    return separar(c)


def loescher():
    c = Cuerpo("loescher", True)
    b = c.pieza("cuerpo", (0, 24, 0))
    b.caja(-9, 15, -7, 18, 8, 14, "papel").caja(-7.5, 6, -6, 15, 9, 12, "papel").caja(-8, 13.5, -6.5, 16, 2, 13, "canto_papel")
    for x, z, w, g in ((-8, -7.5, 6, -.14), (1, -7.75, 7, -.2), (-6, 7.5, 8, .18), (3, 7.25, 5, .12)):
        b.hija(f"bajo_{'ab'[z > 0]}{'cd'[x > 0]}", (x + w / 2, 14, z), (g, 0, .04 if x < 0 else -.05)).caja(x, 14, z, w, 10, 0, "papel")
    t = b.hija("torso", (0, 6, 0))
    t.caja(-6.5, -4, -4.5, 13, 10, 9, "papel").caja(-8, -12, -5, 16, 8, 10, "renglon").caja(-7, 4.5, -5, 14, 2, 10, "canto_papel")
    for n, s in LADOS:
        t.hija(f"tapa_{n}", (0, -12, 4.5), (-.18, s * .5, s * .12)).caja(lado(s, 0, 11), -25, 4.5, 11, 15, 1, "canto_papel").caja(lado(s, .5, 10), -24.5, 3.5, 10, 14, 1, "renglon")
    k = t.hija("cabeza", (0, -12, 0))
    k.caja(-3.5, -23, -4, 7, 9, 7, "rostro").caja(-2.5, -14, -3.5, 5, 2, 6, "papel").caja(-3, -24, -3, 6, 1, 6, "papel")
    for n, s in LADOS:
        a = t.hija(f"brazo_{n}", (s * 9, -10, 0), (0, 0, -s * .12))
        a.caja(lado(s, 7.5, 5), -13, -3, 5, 6, 6, "papel").caja(lado(s, 8.5, 3), -7, -1.5, 3, 11, 3, "papel")
        m = a.hija(f"antebrazo_{n}", (s * 10, 4, 0), (-.3, 0, 0))
        m.caja(lado(s, 7.5, 5), 4, -2.5, 5, 7, 5, "canto_papel").caja(lado(s, 8.5, 3), 11, -1.5, 3, 3, 3, "papel")
        if s < 0:
            m.caja(-11, 13.5, -1, 2, 3, 2, "laton").caja(-14, 16, -7, 8, 2, 14, "roble").caja(-13.5, 18, -6, 7, 2, 12, "fieltro").caja(-13.5, 20, -3.5, 7, 1, 7, "fieltro")
        else:
            for d in range(3):
                m.hija(f"dedo_{d}", (8.75 + d * 1.25, 14, -1), (-.15, 0, (d - 1) * -.12)).caja(8.25 + d * 1.25, 14, -1.5, 1, 6 - abs(d - 1), 1, "papel")
    for i in range(6):
        c.pieza(f"hoja_{i}", (60 + i * 20, -4, 0), (0, 0, .15)).caja(57.5 + i * 20, -8, 0, 5, 7, 0, "renglon")
    c.marcas.append(("renglon", "frente", lambda i, j: (186, 202, 230) if j % 3 == 2 and i > 0 else None))
    c.marcas.append(("renglon", "dorso", lambda i, j: (186, 202, 230) if j % 3 == 2 and i > 0 else None))
    return separar(c)


def tinta(cuerpo, sitios, medida):  # en blanco, para tenirlos
    img = Image.new("RGBA", medida)
    for n, (p, c) in enumerate(cuerpo.cajas()):
        if c.mat in ("roble", "laton", "fieltro"): continue
        for f in caras(c):
            P = rejilla(f)
            r = ondas(P, 4.2, 5) + .5 * ondas(P * np.array([1, .22, 1]), 1.7, 8)
            for j in range(f.h):
                for i in range(f.w):
                    v = float(r[j, i])
                    if v > .8: img.putpixel((sitios[n][0] + f.tx + i, sitios[n][1] + f.ty + j), (*[255 if v < .98 else 205] * 3, 255))
            if c.mat == "rostro" and f.nombre == "frente":
                for j, fila in enumerate([".......", ".......", ".##.##.", ".##.##.", ".#...#.", ".#...#.", "...#...", ".#####.", "..#.#.."]):
                    for i, ch in enumerate(fila): img.putpixel((sitios[n][0] + f.tx + i, sitios[n][1] + f.ty + j), (150, 150, 160, 255) if ch == "#" else (0, 0, 0, 0))
    return img


def cara(cuerpo, sitios, piel):  # lo que no se tine: ojos y papel
    img = Image.new("RGBA", piel.size)
    cajas = cuerpo.cajas()
    n = next(k for k, (p, c) in enumerate(cajas) if p.nombre == "gota")
    u, v = sitios[n][0] + 8, sitios[n][1] + 8  # la cara de delante de la caja de 8x6x8
    for x in (1, 5):
        for j, f in enumerate(["ww", "wk", "wk"]):
            for k, ch in enumerate(f if x == 1 else f[::-1]):
                img.putpixel((u + x + k, v + 1 + j), (250, 250, 255, 255) if ch == "w" else (24, 20, 38, 255))
    m = next(k for k, (p, c) in enumerate(cajas) if p.nombre == "papel")
    u, v = sitios[m]
    for y, f in enumerate(["wwww", "wbbw", "wbww", "wwbw", "wbbw", "wwww"]):
        for x, ch in enumerate(f):
            img.putpixel((u + x, v + y), {"w": (248, 243, 228, 255), "b": (70, 92, 150, 255)}[ch])
            piel.putpixel((u + x, v + y), (0, 0, 0, 0))
    return img


todos = {}
for f, medida in ((klecksling, (64, 32)), (loescher, (128, 128))):
    cuerpo = f()
    sitios = empaquetar([c for _, c in cuerpo.cajas()], *medida)
    todos[f.__name__] = (cuerpo, sitios, medida)
cuerpo, sitios, medida = todos["klecksling"]
piel, _ = pintar(cuerpo, sitios, *medida)
textura("entity/klecksling_cara", cara(cuerpo, sitios, piel))
textura("entity/klecksling", piel)
cuerpo, sitios, medida = todos["loescher"]
textura("entity/loescher", pintar(cuerpo, sitios, *medida)[0])
textura("entity/loescher_tinta", tinta(cuerpo, sitios, medida))
(RAIZ / "src/main/java/silbertinte/wesen/WesenModelle.java").write_text("\n".join([
    "package silbertinte.wesen;", "", "import java.util.Set;", "import net.minecraft.client.model.geom.PartPose;",
    *(f"import net.minecraft.client.model.geom.builders.{x};" for x in ("CubeDeformation", "CubeListBuilder", "LayerDefinition", "MeshDefinition", "PartDefinition")),
    "import net.minecraft.core.Direction;", "", "// generado por herramientas/wesen.py", "final class WesenModelle {"]
    + metodos(todos)[1:] + ["}"]) + "\n", encoding="utf-8", newline="\n")

casos = []
for e, hexa in ELEMENTOS.items():
    t = rampa(hexa)
    textura(f"item/klecksling_{e}", dibujo([
        "................", "......kkkk......", ".....kccCCk.....", "......kkkk......", ".....kg..gk.....", "....kg....gk....", "...kg..32..gk...", "...k..4322..k...",
        "..kg.433222.gk..", "..k.4ew22ew1.k..", "..k.3ek22ek1.k..", "..k33222222211k.", "..k32222222111k.", "..kg11111111gk..", "...kkkkkkkkkk...", "................"],
        {"k": (44, 54, 84), "c": (176, 122, 70), "C": (206, 152, 96), "g": (196, 222, 240), "1": t[0], "2": t[1], "3": t[2], "4": t[3], "e": (250, 250, 255), "w": (250, 250, 255)}))
    escribir(f"assets/{ID}/models/item/klecksling_{e}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{ID}:item/klecksling_{e}"}})
    casos.append({"when": e, "model": {"type": "minecraft:model", "model": f"{ID}:item/klecksling_{e}"}})
escribir(f"assets/{ID}/items/klecksling.json", {"model": {"type": "minecraft:select", "property": "minecraft:component", "component": f"{ID}:element",
    "cases": casos, "fallback": {"type": "minecraft:model", "model": f"{ID}:item/klecksling_leere"}}})

escribir(f"data/{ID}/loot_table/entities/klecksling.json", {"type": "minecraft:entity", "pools": [{"rolls": 1, "entries": [
    {"type": "minecraft:item", "name": "minecraft:ink_sac", "weight": 2}, {"type": "minecraft:item", "name": f"{ID}:klecks"}]}]})

textura("item/leeres_blatt", dibujo([
    "................", "...ooooooooo....", "..owwwwwwwwoo...", "..owwwwwwwwowo..", "..owwwwwwwwooo..", "..owwwwwwwwwwo..", "..owwwwwwwwwwo..", "..owwwwsswwwwo..",
    "..owwwsccswwwo..", "..owwwsccswwwo..", "..owwwwsswwwwo..", "..owwwwwwwwwwo..", "..owwwwwwwwwso..", "..owwwwwwwwsso..", "..oooooooooooo..", "................"],
    {"o": (150, 160, 190), "w": (254, 254, 255), "s": (222, 228, 242), "c": (196, 206, 230)}))
modelo_objeto("leeres_blatt")
pluma = Image.open(RAIZ / f"src/main/resources/assets/{ID}/textures/item/feder.png").convert("RGBA")
CAMBIO = {(200, 216, 236): (255, 255, 255), (138, 160, 196): (214, 222, 238), (96, 110, 150): (232, 190, 80), (232, 190, 80): (150, 110, 230), (70, 80, 120): (150, 110, 230)}
pluma.putdata([(*CAMBIO.get(p[:3], p[:3]), p[3]) for p in pluma.get_flattened_data()])
textura("item/weissfeder", pluma)
modelo_objeto("weissfeder", "minecraft:item/handheld")
escribir(f"data/{ID}/recipe/leeres_blatt.json", {"type": "minecraft:crafting_shaped", "pattern": [" S ", "KPK", " L "], "key": {
    "S": f"{ID}:tinta_silber", "K": f"{ID}:klecks", "P": "minecraft:paper", "L": f"{ID}:tinta_leere"}, "result": {"id": f"{ID}:leeres_blatt"}})
escribir(f"data/{ID}/loot_table/entities/loescher.json", {"type": "minecraft:entity", "pools": [
    {"rolls": 1, "entries": [{"type": "minecraft:item", "name": f"{ID}:weissfeder"}]},
    {"rolls": 4, "entries": [{"type": "minecraft:item", "name": f"{ID}:leitkristall"}]}]})

T = {f"entity.{ID}.loescher": ("El Borrador", "The Eraser"),
     f"item.{ID}.leeres_blatt": ("Hoja en blanco", "Blank Sheet"),
     f"item.{ID}.weissfeder": ("Pluma blanca (no gasta tinta)", "White Quill (uses no ink)"),
     f"{ID}.loescher.borra": ("El Borrador ha borrado: %s", "The Eraser erased: %s"),
     f"{ID}.loescher.huellas": ("Faltan huellas alrededor: hay %s de 4", "Traces are missing around it: %s of 4"),
     f"{ID}.loescher.paz": ("En un mundo pacífico no acude nadie", "Nobody answers in a peaceful world"),
     f"{ID}.loescher.ya": ("Ya hay uno cerca", "There is already one nearby"),
     f"{ID}.loescher.sitio": ("Aquí no cabe: necesita tres bloques y medio de alto", "No room here: it needs three and a half blocks of height"),
     f"entity.{ID}.klecksling": ("Borrón vivo", "Living Blot"),
     f"item.{ID}.klecksling": ("Borrón vivo en su tintero", "Living Blot in an Inkwell"),
     f"{ID}.klecksling.sabe": ("Sabe copiar: %s", "Can copy: %s"),
     f"{ID}.klecksling.lleno": ("Está lleno. Tendrá hambre en %s s", "It is full. Hungry again in %s s"),
     f"{ID}.klecksling.robo": ("¡Un borrón vivo se ha comido tu papel!", "A living blot ate your paper!")}
fragmento("wesen", {k: v[0] for k, v in T.items()}, {k: v[1] for k, v in T.items()})
