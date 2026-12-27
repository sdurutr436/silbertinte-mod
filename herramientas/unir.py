"""Une idiomas y etiquetas y escribe el JSON de cada @GameTest."""
import json, re
from base import RAIZ, RES, ID, escribir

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
# en aleman, solo los elementos
ALEMAN = re.compile(r"Reisebuch|Dekanter|Feder|[Rr]ohr|Tintenglas|Klecks|Spur|stab\b|Splitter|Kristall|Pfeil|Blüte|Mantel|Ernte|Fäller|Wacht|Träger|Hirte|Grube|"
                    r"Laterne|Schnell|Doppelt|Breit|Sanft|Stark|Lehmling|Silberling|riese|hhut|enhelm|Rucksack|Schal|tracht|kolben|schlund|kreis|hain|laub|Blau|Löscher|Leeres|Weiß|zauber|Alltag")
for textos in (es, en):
    malos = {k: v for k, v in textos.items() if ALEMAN.search(v)}
    assert not malos, f"nombres en aleman: {malos}"
escribir(f"assets/{ID}/lang/es_es.json", es)
escribir(f"assets/{ID}/lang/en_us.json", en)
for t, v in tags.items():
    ns, ruta = t.split(":")
    escribir(f"data/{ns}/tags/{ruta}.json", {"values": v})

n = 0
for p in (RES / f"data/{ID}/test_instance").glob("*.json"):  # las que ya no existen
    p.unlink()
for p in (RAIZ / "src/main/java").rglob("Prueba*.java"):
    codigo = p.read_text(encoding="utf-8")
    halladas = re.findall(r"@GameTest(?:\(([^)]*)\))?\s+public static void (\w+)\(", codigo)
    assert len(halladas) == len(re.findall(r"^\s*@GameTest\b", codigo, re.M)), f"{p.name}: @GameTest ha de ir justo antes del metodo"
    for args, metodo in halladas:
        a = dict(re.findall(r'(\w+)\s*=\s*"?([^",]+)"?', args or ""))
        nombre = p.stem.lower() + re.sub(r"([A-Z])", lambda m: "_" + m[1].lower(), metodo)
        escribir(f"data/{ID}/test_instance/{nombre}.json", {"type": "minecraft:function", "function": f"{ID}:{nombre}",
            "environment": "minecraft:default", "structure": a.get("structure", "forge:empty3x3x3"), "max_ticks": int(a.get("maxTicks", 100)),
            "sky_access": a.get("skyAccess") == "true"})
        n += 1
print(f"{len(es)} textos, {len(tags)} etiquetas, {n} pruebas")
