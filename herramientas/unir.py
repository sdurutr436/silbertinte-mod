"""Une los fragmentos de todos los modulos (idiomas y etiquetas) y escribe el JSON de cada @GameTest."""
import json, re
from base import RAIZ, ID, escribir

es, en, tags = {}, {}, {}
for p in sorted((RAIZ / "herramientas/fragmentos").glob("*.json")):
    f = json.loads(p.read_text(encoding="utf-8"))
    for destino, parte in ((es, f["es"]), (en, f["en"])):
        repes = destino.keys() & parte.keys()
        assert not repes, f"{p.name}: claves repetidas {repes}"
        destino.update(parte)
    for t, v in f["tags"].items():
        tags.setdefault(t, []).extend(x for x in v if x not in tags.get(t, []))
assert es.keys() == en.keys(), f"faltan traducciones: {es.keys() ^ en.keys()}"
escribir(f"assets/{ID}/lang/es_es.json", es)
escribir(f"assets/{ID}/lang/en_us.json", en)
for t, v in tags.items():
    ns, ruta = t.split(":")
    escribir(f"data/{ns}/tags/{ruta}.json", {"values": v})

n = 0
for p in (RAIZ / "src/main/java").rglob("Prueba*.java"):
    for args, metodo in re.findall(r"@GameTest(?:\(([^)]*)\))?\s+public static void (\w+)\(", p.read_text(encoding="utf-8")):
        a = dict(re.findall(r'(\w+)\s*=\s*"?([^",]+)"?', args or ""))
        nombre = p.stem.lower() + re.sub(r"([A-Z])", lambda m: "_" + m[1].lower(), metodo)
        escribir(f"data/{ID}/test_instance/{nombre}.json", {"type": "minecraft:function", "function": f"{ID}:{nombre}",
            "environment": "minecraft:default", "structure": a.get("structure", "forge:empty3x3x3"), "max_ticks": int(a.get("maxTicks", 100)),
            "sky_access": a.get("skyAccess") == "true"})
        n += 1
print(f"{len(es)} textos, {len(tags)} etiquetas, {n} pruebas")
