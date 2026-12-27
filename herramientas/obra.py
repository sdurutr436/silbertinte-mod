"""Piezas para levantar construcciones por codigo y guardarlas como plantilla .nbt. Las usa ateliers.py.

x, z van desde el centro; y=0 es la capa del suelo del mundo. Las plantas son conjuntos de celdas (x, z)."""
import gzip, math, random, re, struct
from base import ID, RES

DATA_VERSION = 5023
DIR = {"north": (0, -1), "south": (0, 1), "west": (-1, 0), "east": (1, 0)}
OP = {"north": "south", "south": "north", "west": "east", "east": "west"}
IZQ = {"north": "west", "west": "south", "south": "east", "east": "north"}
OCHO = [(a, b) for a in (-1, 0, 1) for b in (-1, 0, 1) if a or b]

# Nada de otras dimensiones ni de lo que cuesta encontrar
PROHIBIDO = re.compile(r"prismarine|end_|purpur|chorus|nether|blackstone|basalt|crimson|warped|soul|quartz|glowstone|shroomlight|sea_|amethyst|calcite|"
                       r"emerald|diamond|gold|lapis|redstone|brewing|enchant|obsidian|magma|sponge|conduit|bulb|glow_|moss_(block|carpet)|"
                       r"dripstone|azalea|heavy_core|slime|honey|silber(?!tinte)")


# ------------------------------------------------------------ plantas
def disco(r, cx=0, cz=0):
    n = int(r) + 2
    return {(x, z) for x in range(math.floor(cx) - n, math.ceil(cx) + n + 1) for z in range(math.floor(cz) - n, math.ceil(cz) + n + 1)
            if (x - cx) ** 2 + (z - cz) ** 2 <= (r + .35) ** 2}


def rect(x0, z0, x1, z1): return {(x, z) for x in range(x0, x1 + 1) for z in range(z0, z1 + 1)}
def cuadro(r, cx=0, cz=0): return rect(cx - r, cz - r, cx + r, cz + r)
def octo(r, corte=None): return {(x, z) for x, z in cuadro(r) if abs(x) + abs(z) <= 2 * r - (corte if corte is not None else round(r * .6))}
def borde(s): return {(x, z) for x, z in s if any((x + a, z + b) not in s for a, b in OCHO)}
def dentro(s): return s - borde(s)
def halo(s): return {(x + a, z + b) for x, z in s for a, b in OCHO} - s


def hacia(x, z, cx=0, cz=0):
    dx, dz = x - cx, z - cz
    return ("west" if dx > 0 else "east") if abs(dx) > abs(dz) else ("north" if dz > 0 else "south")


# ------------------------------------------------------------ materiales
def azar(*k):
    """Numero de 0 a 1 que depende solo de sus argumentos."""
    h = 2166136261
    for v in k:
        h = ((h ^ (int(v) & 0xffffffff)) * 16777619) & 0xffffffff
        h ^= h >> 13
    h = (h * 0x5bd1e995) & 0xffffffff
    return ((h ^ (h >> 15)) & 0xffffff) / 0x1000000


def mix(*pares, mancha=2.2, s=0):
    """Mezcla a manchas: pares (bloque, peso)."""
    total = sum(p for _, p in pares)

    def f(x, y, z):
        j = [mancha * .8 * azar(x, y, z, k, s) for k in (1, 2, 3)]
        u = azar(math.floor((x + j[0]) / mancha), math.floor((y + j[1]) / mancha), math.floor((z + j[2]) / mancha), 9, s) * total
        for b, p in pares:
            u -= p
            if u < 0: break
        return b(x, y, z) if callable(b) else b
    return f


def grado(y0, y1, abajo, arriba):
    """Pasa de un material a otro entre dos alturas, con el limite roto."""
    def f(x, y, z):
        b = arriba if azar(x, y, z, 77) < (y - y0 + .5) / (y1 - y0 + 1) else abajo
        return b(x, y, z) if callable(b) else b
    return f


def estado(m):
    """'spruce_stairs[facing=north]' -> (id, propiedades)."""
    n, _, p = m.partition("[")
    return n if ":" in n else "minecraft:" + n, dict(a.split("=") for a in p[:-1].split(",")) if p else {}


FLORES = "dandelion poppy cornflower azure_bluet oxeye_daisy allium blue_orchid red_tulip orange_tulip white_tulip pink_tulip lily_of_the_valley".split()
LLENOS = {"jack_o_lantern", "bookshelf", "grass_block", "snow_block", "mushroom_stem", "brown_mushroom_block", "red_mushroom_block", "carved_pumpkin"}
HUECOS = re.compile(r"(stairs|slab|fence|fence_gate|_wall|pane|bars|door|carpet|lantern|chain|torch|candle|candles|banner|sign|ladder|vine|campfire|pot|bed|lectern|chest|"
                    r"cauldron|grindstone|anvil|bell|rod|air|water|leaves|lily_pad|grass|fern|wheat|carrots|potatoes|beetroots|sapling|stonecutter|tintenglas|shelf|hopper|"
                    r"cobweb|snow|bush|sugar_cane|cactus|sunflower|lilac|peony|mushroom|petals|litter|wildflowers|button|plate|head|farmland|path|hook|scaffolding)$")
PASO = re.compile(r"(air|carpet|door|torch|candle|candles|banner|sign|ladder|vine|water|grass|fern|wheat|carrots|potatoes|beetroots|sapling|bush|sugar_cane|sunflower|lilac|"
                  r"peony|mushroom|petals|litter|wildflowers|button|plate|lily_pad|snow|hook|rod)$")


def corto(b): return b.split(":")[1]
def lleno(b): return corto(b) in LLENOS or not (HUECOS.search(corto(b)) or corto(b).startswith("potted") or corto(b) in FLORES)


def nbt(v):
    """(tipo, bytes) de un valor Python. bytes de uno -> byte, tupla -> int array."""
    def cad(s):
        b = s.encode("utf-8")
        return struct.pack(">H", len(b)) + b
    if isinstance(v, bool): return 1, struct.pack(">b", v)
    if isinstance(v, int): return 3, struct.pack(">i", v)
    if isinstance(v, float): return 6, struct.pack(">d", v)
    if isinstance(v, str): return 8, cad(v)
    if isinstance(v, bytes): return 1, v
    if isinstance(v, tuple): return 11, struct.pack(f">i{len(v)}i", len(v), *v)
    if isinstance(v, list):
        partes = [nbt(x) for x in v]
        return 9, struct.pack(">bi", partes[0][0] if partes else 0, len(partes)) + b"".join(p for _, p in partes)
    out = b""
    for k, x in v.items():
        t, d = nbt(x)
        out += struct.pack(">b", t) + cad(k) + d
    return 10, out + b"\0"


class Obra:
    def __init__(self, nombre, semilla):
        self.nombre, self.r = nombre, random.Random(semilla)
        self.b, self.e, self.fijo, self.pasos, self.puertas, self.llegadas = {}, [], set(), [], [], {}  # fijo: celdas que los muebles no tocan; pasos: peldanos por los que hay que poder subir

    # --- basico
    def pon(self, x, y, z, m, extra=None, **prop):
        if callable(m): m = m(x, y, z)
        n, p = estado(m)
        assert not PROHIBIDO.search(corto(n)), (self.nombre, n)
        self.b[x, y, z] = (n, {**p, **{k: str(v).lower() for k, v in prop.items()}}, extra)

    def que(self, x, y, z): return corto(self.b.get((x, y, z), ("minecraft:nada",))[0])
    def libre(self, x, y, z): return self.que(x, y, z) in ("nada", "air")
    def si(self, x, y, z, m, **p):
        """Solo si no hay nada."""
        if self.libre(x, y, z): self.pon(x, y, z, m, **p)

    def capa(self, s, y, m, **p):
        for x, z in sorted(s): self.pon(x, y, z, m, **p)

    def macizo(self, s, y0, y1, m):
        for y in range(y0, y1 + 1): self.capa(s, y, m)

    def cuerpo(self, s, y0, y1, m):
        """Muro en el borde y aire dentro."""
        e = borde(s)
        self.macizo(e, y0, y1, m)
        self.macizo(s - e, y0, y1, "air")

    def columna(self, x, z, y0, y1, m, **p):
        for y in range(y0, y1 + 1): self.pon(x, y, z, m, **p)

    def linea(self, a, b, m, **p):
        n = max(abs(q - w) for q, w in zip(a, b)) or 1
        for k in range(n + 1): self.pon(*(round(q + (w - q) * k / n) for q, w in zip(a, b)), m, **p)

    # --- remates
    def cornisa(self, s, y, esc, medio="top", saltos=0):
        """Escaleras alrededor de una planta: con medio='top' son mensulas bajo un vuelo; con 'bottom', un faldon."""
        for x, z in sorted(halo(s)):
            if saltos and (x + z) % saltos: continue
            d = [k for k, (a, b) in DIR.items() if (x + a, z + b) in s]
            if d: self.pon(x, y, z, esc, facing=min(d, key=lambda k: k != hacia(x, z)), half=medio)
            elif not saltos: self.pon(x, y, z, esc, facing=hacia(x, z), half=medio)

    def tejado(self, capas, y, m, esc, losa=None, hueco=True):
        """Cubierta por capas, de los aleros a la punta. Lo que asoma son escaleras hacia la capa siguiente; mas afuera, losas.
        hueco: las celdas que quedan vacias por dentro (True, todas)."""
        for k, s in enumerate(capas):
            n = capas[k + 1] if k + 1 < len(capas) else set()
            base = n or s
            cx, cz = sum(c[0] for c in base) / len(base), sum(c[1] for c in base) / len(base)
            for x, z in sorted(s):
                if (x, z) in n:
                    vacio = hueco is True or hueco and (x, z) in hueco
                    self.pon(x, y + k, z, "air" if vacio and all((x + a, z + b) in s for a, b in OCHO) else m)
                    continue
                d = [q for q, (a, b) in DIR.items() if (x + a, z + b) in n]
                if len(s) == 1: self.pon(x, y + k, z, m)
                elif d: self.pon(x, y + k, z, esc, facing=min(d, key=lambda q: q != hacia(x, z, cx, cz)), half="bottom")
                elif not losa or not n or any((x + a, z + b) in n for a, b in OCHO): self.pon(x, y + k, z, esc, facing=hacia(x, z, cx, cz), half="bottom")
                else: self.pon(x, y + k, z, losa, type="bottom")
        return y + len(capas)

    def cono(self, radios, y, m, esc, losa=None, c=(0, 0), desvio=None, hueco=True):
        """Sombrero de bruja: un radio por capa y, si se quiere, la punta torcida (desvio: capa -> (dx, dz))."""
        capas = []
        for k, r in enumerate(radios):
            dx, dz = desvio(k) if desvio else (0, 0)
            capas.append(disco(r, c[0] + dx, c[1] + dz) or {(round(c[0] + dx), round(c[1] + dz))})
        return self.tejado(capas, y, m, esc, losa, hueco)

    def bulbo(self, radios, y, m, esc, c=(0, 0), hueco=True):
        """Cupula que puede ensanchar antes de cerrarse: por debajo del vuelo, escaleras boca abajo."""
        capas = [disco(r, *c) for r in radios]
        for k, s in enumerate(capas):
            sube, baja = capas[k + 1] if k + 1 < len(capas) else set(), capas[k - 1] if k else s
            for x, z in sorted(s):
                if len(s) > 1 and (x, z) not in baja: self.pon(x, y + k, z, esc, facing=hacia(x, z, *c), half="top")
                elif len(s) > 1 and (x, z) not in sube: self.pon(x, y + k, z, esc, facing=hacia(x, z, *c), half="bottom")
                else: self.pon(x, y + k, z, "air" if hueco and all((x + a, z + b) in s & (sube or s) for a, b in OCHO) else m)
        return y + len(capas)

    def tubo(self, a, b, r, m):
        """Cilindro macizo entre dos puntos, en cualquier direccion."""
        l2 = sum((q - w) ** 2 for q, w in zip(a, b))
        lo, hi = [math.floor(min(q, w) - r) for q, w in zip(a, b)], [math.ceil(max(q, w) + r) for q, w in zip(a, b)]
        for x in range(lo[0], hi[0] + 1):
            for y in range(lo[1], hi[1] + 1):
                for z in range(lo[2], hi[2] + 1):
                    u = sum((p - q) * (w - q) for p, q, w in zip((x, y, z), a, b)) / l2
                    if 0 <= u <= 1 and sum((p - q - u * (w - q)) ** 2 for p, q, w in zip((x, y, z), a, b)) <= r * r: self.pon(x, y, z, m)

    def dos_aguas(self, x0, z0, x1, z1, y, eje, m, esc, pared, vuelo=1, paso=1):
        """Tejado a dos aguas; eje es el del caballete ('x' o 'z'). paso=2 lo hace el doble de empinado."""
        a0, a1, b0, b1 = (z0, z1, x0, x1) if eje == "x" else (x0, x1, z0, z1)
        k, y_ = -1, y
        while True:
            i0, i1 = a0 + k, a1 - k
            if i0 > i1: break
            for b in range(b0 - vuelo, b1 + vuelo + 1):
                for a, f in ((i0, "south" if eje == "x" else "east"), (i1, "north" if eje == "x" else "west")):
                    x, z = (b, a) if eje == "x" else (a, b)
                    if i0 == i1: self.pon(x, y_, z, m if paso > 1 else re.sub("stairs", "slab", esc), **({} if paso > 1 else {"type": "bottom"}))
                    else:
                        self.pon(x, y_, z, esc, facing=f, half="bottom")
                        for q in range(1, paso): self.pon(x, y_ - q, z, m)
                        if i1 - i0 == 1: self.pon(x, y_, z, m)
            for a in range(i0 + 1, i1):
                for b in range(b0, b1 + 1):
                    x, z = (b, a) if eje == "x" else (a, b)
                    for q in range(paso): self.pon(x, y_ - q, z, pared if b in (b0, b1) else "air")
            k, y_ = k + 1, y_ + paso
        return y_

    # --- huecos
    def ventana(self, x, y, z, d, alto=2, cristal="glass_pane", marco="spruce", postigos=True, flor=None, dintel=None):
        """Ventana de una celda en un muro; d es hacia donde mira."""
        a, b = DIR[d]
        l = IZQ[d]
        for q in range(alto): self.pon(x, y + q, z, cristal)
        self.pon(x + a, y - 1, z + b, f"{marco}_trapdoor", facing=d, half="top", open="false")
        if flor: self.pon(x + a, y, z + b, "potted_" + flor)
        if dintel: self.pon(x + a, y + alto, z + b, dintel, facing=OP[d], half="top")
        for s in (l, OP[l]) if postigos else ():
            u, v = DIR[s]
            if not self.libre(x + u, y, z + v):
                for q in range(alto): self.si(x + u + a, y + q, z + v + b, f"{marco}_trapdoor", facing=d, half="bottom", open="true")

    def puerta(self, x, y, z, d, tipo="spruce", doble=False):
        """Puerta que mira hacia d. Deja libre el paso por los dos lados."""
        a, b = DIR[d]
        l = DIR[IZQ[d]]
        for n in range(2 if doble else 1):
            u, v = x + l[0] * n, z + l[1] * n
            self.puertas.append((u, y, v))
            for q, m in ((0, "lower"), (1, "upper")):
                self.pon(u, y + q, v, f"{tipo}_door", half=m, facing=OP[d], hinge="right" if n else "left", open="false")
            for k in (1, 2):
                self.fijo |= {(u + a * k, y, v + b * k), (u - a * k, y, v - b * k)}

    # --- piezas orientadas: u es de lado y w hacia fuera, en la direccion d
    @staticmethod
    def rel(d, u, w, c=(0, 0)):
        (a, b), (e, f) = DIR[d], DIR[IZQ[d]]
        return c[0] + a * w + e * u, c[1] + b * w + f * u

    def en(self, d, u, y, w, m, c=(0, 0), **p):
        x, z = self.rel(d, u, w, c)
        self.pon(x, y, z, m, **p)

    def aguilon(self, d, w0, w1, y, ancho, esc, m, pared=None, c=(0, 0), paso=1, planos=(), cumbre=True):
        """Tejadillo a dos aguas con el caballete hacia d, de w0 a w1. planos: las w que se cierran con pared."""
        for k in range(ancho + 1):
            u, h = ancho - k, y + k * paso
            for w in range(w0, w1 + 1):
                if not u:
                    if cumbre: self.en(d, 0, h, w, re.sub("stairs", "slab", esc), c, type="bottom")
                    for q in range(1, paso): self.en(d, 0, h, w, m, c); self.en(d, 0, h + q, w, re.sub("stairs", "slab", esc), c, type="bottom")
                    continue
                for s, f in ((1, OP[IZQ[d]]), (-1, IZQ[d])):
                    for q in range(paso - 1): self.en(d, s * u, h + q, w, m, c)
                    self.en(d, s * u, h + paso - 1, w, esc, c, facing=f, half="bottom")
                for v in range(1 - u, u):
                    for q in range(paso): self.en(d, v, h + q, w, pared if w in planos else "air", c)
        return y + ancho * paso

    def buhardilla(self, d, w0, w1, y, pared, esc, m, cristal="glass_pane", c=(0, 0)):
        """Ventana con tejadillo que asoma de una cubierta; w1 es el plano del cristal."""
        for w in range(w0, w1 + 1):
            for q in (-1, 0, 1):
                for s in (1, -1): self.en(d, s, y + q, w, pared, c)
            self.en(d, 0, y - 1, w, pared, c)
            for q in (0, 1): self.en(d, 0, y + q, w, cristal if w == w1 else "air", c)
        self.aguilon(d, w0, w1 + 1, y + 1, 2, esc, m, pared, c, planos=(w1,))
        for q in (0, 1): self.en(d, 0, y + q, w1, cristal, c)
        for s in (1, -1):
            for w in range(w0, w1 + 1): self.en(d, s, y + 1, w, pared, c)

    def arco(self, d, w, y, ancho, alto, esc, c=(0, 0), fondo=1):
        """Abre un paso con las esquinas de arriba achaflanadas."""
        for k in range(fondo):
            for u in range(-ancho, ancho + 1):
                for q in range(alto): self.en(d, u, y + q, w - k, "air", c)
            for s, f in ((1, IZQ[d]), (-1, OP[IZQ[d]])) if ancho else (): self.en(d, s * ancho, y + alto - 1, w - k, esc, c, facing=f, half="top")

    def vidriera(self, d, w, y, ancho, alto, cristal, esc, c=(0, 0)):
        """Ventana en punta en un muro plano (plano w), con alfeizar y guardapolvo. cristal: bloque o funcion de (u, y)."""
        for u in range(-ancho, ancho + 1):
            top = alto - abs(u)
            for q in range(top): self.en(d, u, y + q, w, cristal(u, q) if callable(cristal) else cristal, c)
            self.en(d, u, y - 1, w + 1, esc, c, facing=OP[d], half="top")
            if u: self.en(d, u, y + top, w + 1, esc, c, facing=OP[IZQ[d]] if u > 0 else IZQ[d], half="bottom")
            else: self.en(d, 0, y + top, w + 1, esc.replace("stairs", "slab"), c, type="bottom")

    def radiales(self, s, y, alto, n, fase, cristal):
        """Troneras repartidas por un muro redondo."""
        e = sorted(borde(s))
        for k in range(n):
            t = fase + math.tau * k / n
            p = min(e, key=lambda q: abs(math.remainder(math.atan2(q[1], q[0]) - t, math.tau)) - .01 * math.hypot(*q))
            self.columna(*p, y, y + alto - 1, cristal)

    def almenas(self, s, y, m, losa):
        for x, z in sorted(borde(s)):
            if (x + z) % 2: self.pon(x, y, z, losa, type="bottom")
            else: self.pon(x, y, z, m)

    def pilastras(self, s, n, fase, y0, y1, m, esc=None):
        """Columnas adosadas por fuera a una planta redonda."""
        h, salen = sorted(halo(s)), []
        for k in range(n):
            t = fase + math.tau * k / n
            p = min(h, key=lambda q: abs(math.remainder(math.atan2(q[1], q[0]) - t, math.tau)) + .02 * math.hypot(*q))
            self.columna(*p, y0, y1, m)
            if esc: self.pon(p[0], y1 + 1, p[1], esc, facing=hacia(*p), half="bottom")
            salen.append(p)
        return salen

    def postes(self, s, n, fase, y0, y1, m):
        """Entramado: sustituye columnas del muro por madera."""
        e = sorted(borde(s))
        for k in range(n):
            t = fase + math.tau * k / n
            p = min(e, key=lambda q: abs(math.remainder(math.atan2(q[1], q[0]) - t, math.tau)) - .01 * math.hypot(*q))
            self.columna(*p, y0, y1, m)

    def humero(self, x, z, y0, y1, m="bricks"):
        """Chimenea con brasas: echa humo."""
        self.columna(x, z, y0, y1 - 1, m)
        self.pon(x, y1, z, "campfire", lit="true")
        for d, (a, b) in DIR.items(): self.pon(x + a, y1, z + b, "spruce_trapdoor", facing=d, half="bottom", open="true")

    def alfombra(self, s, y, *colores):
        """Anillos de moqueta desde el centro."""
        cx, cz = sum(c[0] for c in s) / len(s), sum(c[1] for c in s) / len(s)
        for x, z in sorted(s):
            k = round(math.hypot(x - cx, z - cz))
            if k < len(colores) and (x, y, z) not in self.fijo and self.libre(x, y, z) and not self.libre(x, y - 1, z): self.pon(x, y, z, colores[k] + "_carpet")

    # --- subir
    def caracol(self, s, y0, y1, ang=None, giro=1, m="spruce_slab", baranda="spruce_fence"):
        """Escalera de losas pegada al muro, del suelo que se pisa en y0 al que se pisa en y1. s es la planta interior, la mas estrecha de las dos.
        Sin ang arranca un poco mas alla de donde llego la anterior. Devuelve donde acaba."""
        aro = borde(s)
        while sobra := {(x, z) for x, z in aro if sum((x + a, z + b) in aro for a, b in DIR.values()) < 2}: aro -= sobra  # rincones sin salida
        def t(c): return math.atan2(c[1], c[0])
        if ang is None: ang = t(self.fin) + giro * 2.6 * math.tau / len(aro)
        c = min(aro, key=lambda q: abs(math.remainder(t(q) - ang, math.tau)) - .001 * (abs(q[0]) + abs(q[1])))
        n = 2 * (y1 - y0)
        camino, vistos = [c], {c}
        while len(camino) < n:
            x, z = camino[-1]
            sig = [(x + a, z + b) for a, b in DIR.values() if (x + a, z + b) in aro and (x + a, z + b) not in vistos
                   and math.remainder(t((x + a, z + b)) - t((x, z)), math.tau) * giro > -.05]
            if not sig: raise ValueError(f"{self.nombre}: la escalera de {y0} a {y1} no cabe ({len(camino)} de {n})")
            c = max(sig, key=lambda q: math.hypot(*q))
            camino.append(c); vistos.add(c)
        for k, (x, z) in enumerate(camino[:-1]):
            y = y0 + k // 2
            for q in range(1, 4): self.pon(x, y + q, z, "air")
            for q in range(4): self.fijo.add((x, y + q, z))
        for k, (x, z) in enumerate(camino[:-1]):
            self.pon(x, y0 + k // 2, z, m, type="top" if k % 2 else "bottom")
        self.fin = fin = camino[-1]
        self.llegadas[y1] = fin
        self.pasos += [(x, y0 + (k + 1) / 2, z) for k, (x, z) in enumerate(camino)]
        self.fijo |= {(fin[0], y1, fin[1]), (camino[0][0], y0, camino[0][1])}
        ultimo = camino[-2]
        for a, b in list(DIR.values()):  # deja sitio para llegar y para salir
            self.fijo.add((fin[0] + a, y1, fin[1] + b))
            self.fijo.add((camino[0][0] + a, y0, camino[0][1] + b))
        abiertas = {c for c in camino[:-1] if self.que(c[0], y1 - 1, c[1]) in ("air", m)}
        if baranda:
            for x, z in sorted({(x + a, z + b) for x, z in abiertas for a, b in DIR.values()} & (s - aro)):
                if (x, z) != fin and abs(x - fin[0]) + abs(z - fin[1]) > 1 and self.libre(x, y1, z) and not self.libre(x, y1 - 1, z):
                    self.pon(x, y1, z, baranda)
        return fin

    def escala(self, x, z, d, y0, y1):
        """Escalera de mano pegada al muro que hay al otro lado de d."""
        for y in range(y0, y1 + 1):
            self.pon(x, y, z, "ladder", facing=d)
            self.fijo.add((x, y, z))
        a, b = DIR[d]
        for y in (y0, y1): self.fijo |= {(x + a, y, z + b)}

    # --- muebles: (x, y, z, hacia dentro)
    def cofre(self, x, y, z, d):
        self.pon(x, y, z, "chest", {"id": "minecraft:chest", "LootTable": f"{ID}:chests/atelier"}, facing=d, type="single")

    def atril(self, x, y, z, d):
        self.pon(x, y, z, "lectern", {"id": "minecraft:lectern", "Book": {"id": "minecraft:writable_book", "count": 1}, "Page": 0}, facing=d, has_book="true")

    def adorno(self, x, y, z):
        """Algo pequeno sobre un mueble."""
        c = self.r.choice(["vela", "vela", "maceta", "papel", "tarro", "libro"])
        if c == "vela": self.pon(x, y, z, self.r.choice(["", "white_", "light_blue_", "blue_"]) + "candle", candles=self.r.randint(1, 4), lit="true")
        elif c == "maceta": self.pon(x, y, z, "potted_" + self.r.choice(FLORES[:7] + ["fern", "red_mushroom", "brown_mushroom"]))
        elif c == "papel": self.pon(x, y, z, "white_carpet")
        elif c == "tarro": self.pon(x, y, z, f"{ID}:tintenglas")
        else: self.pon(x, y, z, "bookshelf")

    def libros(self, x, y, z, d, alto=3):
        a, b = DIR[d]
        for q in range(alto):
            if self.que(x - a, y + q, z - b).endswith(("pane", "glass")) and q: alto = q; break
            if not self.libre(x, y + q, z): return
            self.pon(x, y + q, z, "bookshelf" if self.r.random() > .15 else f"barrel[facing={d}]")
        if self.libre(x, y + alto, z) and self.r.random() < .7: self.adorno(x, y + alto, z)

    def escritorio(self, x, y, z, d, madera="spruce"):
        a, b = DIR[d]
        self.pon(x, y, z, f"{madera}_slab", type="top")
        if self.libre(x, y + 1, z): self.adorno(x, y + 1, z)
        if self.libre(x + a, y, z + b) and (x + a, y, z + b) not in self.fijo and self.b.get((x + a, y - 1, z + b)) and not self.libre(x + a, y - 1, z + b): self.pon(x + a, y, z + b, f"{madera}_stairs", facing=d, half="bottom")

    def mueble(self, que, x, y, z, d):
        if que.startswith("libros"): self.libros(x, y, z, d, int(que[6:] or 3))
        elif que == "cofre": self.cofre(x, y, z, d)
        elif que == "atril": self.atril(x, y, z, d)
        elif que.startswith("mesa"): self.escritorio(x, y, z, d, que[5:] or "spruce")
        elif que == "barriles":
            self.pon(x, y, z, "barrel", facing="up")
            if self.r.random() < .5: self.pon(x, y + 1, z, "barrel", facing=d)
            else: self.adorno(x, y + 1, z)
        elif que == "caldero": self.pon(x, y, z, "water_cauldron", level=3)
        elif que == "tarros":
            self.pon(x, y, z, "barrel", facing=d)
            self.pon(x, y + 1, z, f"{ID}:tintenglas")
        elif que == "fogon":
            self.pon(x, y, z, "furnace", facing=d, lit="false")
            self.pon(x, y + 1, z, "potted_fern")
        elif que == "maceton": self.pon(x, y, z, "decorated_pot", facing=d)
        elif que == "hueco": pass
        elif que in ("loom", "smoker", "blast_furnace", "stonecutter"): self.pon(x, y, z, que, facing=d)
        elif que == "grindstone": self.pon(x, y, z, que, facing=d, face="floor")
        else: self.pon(x, y, z, que)

    def sala(self, s, y, muebles, desde=0.):
        """Reparte los muebles por la pared de una sala, saltandose escaleras y puertas. s es la planta interior."""
        cx, cz = sum(c[0] for c in s) / len(s), sum(c[1] for c in s) / len(s)
        aro = sorted(borde(s), key=lambda c: (math.atan2(c[1] - cz, c[0] - cx) - desde) % math.tau)
        sitios = [c for c in aro if (c[0], y, c[1]) not in self.fijo and self.libre(c[0], y, c[1]) and self.libre(c[0], y + 1, c[1]) and not self.libre(c[0], y - 1, c[1])
                  and not self.que(c[0], y - 1, c[1]).endswith("slab")]
        if not sitios: return
        cerca, cola = set(), [self.llegadas[y]] if y in self.llegadas else []  # lo que se anda desde lo alto de la escalera
        while cola:
            x, z = cola.pop()
            if (x, z) in cerca or not self.cabe(x, y, z): continue
            cerca.add((x, z)); cola += [(x + a, z + b) for a, b in DIR.values()]
        for k, m in sorted(enumerate(muebles[:len(sitios)]), key=lambda q: q[1] not in ("cofre", "atril")):  # a estos hay que poder llegar
            j = k * len(sitios) // min(len(muebles), len(sitios))
            for x, z in sitios[j:] + sitios[:j] if m in ("cofre", "atril") else sitios[j:j + 1]:
                d = self.pared(x, y, z, s, cx, cz)
                if self.libre(x, y, z) and (x, y, z) not in self.fijo and (m not in ("cofre", "atril") or self.firme(x + DIR[d][0], y, z + DIR[d][1]) and (not cerca or (x + DIR[d][0], z + DIR[d][1]) in cerca)): break
            else: continue
            self.mueble(m, x, y, z, d)
            if m in ("cofre", "atril"): self.fijo.add((x + DIR[d][0], y, z + DIR[d][1]))

    def pared(self, x, y, z, s, cx, cz):
        """Hacia donde mira un mueble: de espaldas al muro que tenga detras."""
        d = [k for k, (a, b) in DIR.items() if (x - a, z - b) not in s]
        return min(d, key=lambda k: k != hacia(x, z, cx, cz)) if d else hacia(x, z, cx, cz)

    def firme(self, x, y, z):
        """Suelo entero debajo y sitio para estar de pie, fuera de escaleras y pasos."""
        return (x, y, z) not in self.fijo and self.cabe(x, y, z)

    def cabe(self, x, y, z): return self.libre(x, y, z) and self.libre(x, y + 1, z) and not self.libre(x, y - 1, z) and lleno(self.b[x, y - 1, z][0])

    def dormir(self, s, y, color):
        """Pone una cama en el primer rincon que le valga."""
        for x, z in sorted(borde(s), key=lambda c: -math.hypot(*c)):
            for d, (a, b) in DIR.items():
                if (x + a, z + b) not in s and (x - a, z - b) in s and self.firme(x, y, z) and self.firme(x - a, y, z - b): return self.cama(x - a, y, z - b, d, color)
        raise ValueError(f"{self.nombre}: la cama no cabe en y={y}")

    def salida(self, y, w, dirs, tipo):
        """Una puerta por cada direccion donde el piso llegue hasta el muro."""
        n = 0
        for d in dirs:
            x, z = self.rel(d, 0, w - 1)
            v, w_ = self.rel(d, 0, w - 2)
            if self.cabe(x, y, z) and self.cabe(v, y, w_): self.puerta(*(lambda p: (p[0], y, p[1]))(self.rel(d, 0, w)), d, tipo); n += 1
        assert n, (self.nombre, y)

    def cama(self, x, y, z, d, color="light_blue"):
        """d: hacia la cabecera."""
        a, b = DIR[d]
        self.pon(x, y, z, f"{color}_bed", part="foot", facing=d)
        self.pon(x + a, y, z + b, f"{color}_bed", part="head", facing=d)

    def mesas(self, s, y, madera):
        """Mesa de trabajo en medio de una sala, con cosas encima."""
        for x, z in sorted(s):
            if not self.firme(x, y, z): continue
            self.pon(x, y, z, f"{madera}_slab", type="top")
            if self.r.random() < .75: self.adorno(x, y + 1, z)

    def papeles(self, s, y, n):
        libres = [c for c in sorted(s) if self.libre(c[0], y, c[1]) and self.b.get((c[0], y - 1, c[1])) and lleno(self.b[c[0], y - 1, c[1]][0])]
        for x, z in self.r.sample(libres, min(n, len(libres))): self.pon(x, y, z, "white_carpet")

    def lampara(self, x, y, z, largo=1, m="lantern"):
        """Farol colgado de cadenas; y es la celda pegada al techo."""
        if any((x, y - q, z) in self.fijo for q in range(largo + 1)): return
        for q in range(largo - 1): self.pon(x, y - q, z, "iron_chain", axis="y")
        self.pon(x, y - largo + 1, z, m, hanging="true")

    def poste(self, x, y, z, alto=3, d="south", m="spruce"):
        """Farola de madera."""
        self.pon(x, y, z, "cobblestone_wall")
        for q in range(1, alto): self.pon(x, y + q, z, f"{m}_fence")
        a, b = DIR[d]
        self.pon(x, y + alto, z, f"{m}_fence")
        self.pon(x + a, y + alto, z + b, f"{m}_fence")
        self.pon(x + a, y + alto - 1, z + b, "lantern", hanging="true")

    def estandarte(self, x, y, z, d, color="blue", dibujo=(("border", "white"), ("circle", "light_blue"), ("flower", "white"))):
        self.pon(x, y, z, f"{color}_wall_banner", {"id": "minecraft:banner", "patterns": [{"pattern": "minecraft:" + p, "color": c} for p, c in dibujo]}, facing=d)

    def marco(self, x, y, z, d, objeto="minecraft:paper"):
        self.e.append(({"id": "minecraft:item_frame", "Facing": bytes([{"north": 2, "south": 3, "west": 4, "east": 5}[d]]), "Item": {"id": objeto, "count": 1}}, x, y, z))

    def ser(self, x, y, z, tipo, **mas): self.e.append(({"id": tipo, **mas}, x, y, z))

    def enredadera(self, prob, y0, y1, semilla=0):
        """Cuelga enredaderas a manchas por fuera de los muros."""
        for (x, y, z), (n, _, _) in sorted(self.b.items()):
            if not y0 <= y <= y1 or not lleno(n) or self.que(x, y, z).endswith(("log", "wool")): continue
            for d, (a, b) in DIR.items():
                if (x + a, y, z + b) not in self.b and azar((x + a) // 2, 5, (z + b) // 2, semilla) < prob and azar(x, y // 3, z, semilla) < .8:
                    self.pon(x + a, y, z + b, "vine", **{OP[d]: "true"})

    # --- jardin
    def mata(self, x, y, z, alto=1, m="oak_leaves"):
        for q in range(alto): self.si(x, y + q, z, m, persistent="true")

    def copa(self, x, y, z, r, hojas, lianas=0):
        """Bola de hojas algo irregular; lianas: lo que cuelga por los lados."""
        n, puestas = math.ceil(r), set()
        for a in range(-n, n + 1):
            for b in range(-n, n + 1):
                for c in range(-n, n + 1):
                    p = (x + a, y + b, z + c)
                    if a * a + (b * 1.3) ** 2 + c * c <= (r + .3 - 1.1 * azar(*p, 6)) ** 2 and p not in self.b: self.pon(*p, hojas, persistent="true"); puestas.add(p)
        for a, b, c in sorted(puestas) if lianas else ():
            d = [k for k, (u, v) in DIR.items() if (a - u, b, c - v) in puestas]
            if (a, b - 1, c) in self.b or azar(a, 3, c) > .3 or not d: continue
            for q in range(1, 1 + int(lianas * azar(a, 9, c) + 1)):
                if (a, b - q, c) not in self.b and b - q > 0: self.pon(a, b - q, c, hojas if q == 1 else "vine", **({"persistent": "true"} if q == 1 else {d[0]: "true"}))

    def arbol(self, x, z, alto, tronco, hojas, r=3, y=1):
        self.columna(x, z, y, y + alto, tronco)
        self.copa(x, y + alto, z, r, hojas)

    def pino(self, x, z, alto, y=1):
        self.columna(x, z, y, y + alto - 1, "spruce_log")
        for q in range(2, alto + 2):
            r = (alto + 1 - q) * .38 + (.7 if q % 2 else 0)
            for a, b in disco(r - .35, x, z): self.si(a, y + q, b, "spruce_leaves", persistent="true")

    def seta(self, x, z, alto, color):
        """Seta gigante."""
        self.columna(x, z, 1, alto, "mushroom_stem", up="false", down="false")
        for a, b in sorted(cuadro(2, x, z)):
            q = abs(a - x) + abs(b - z)
            if q == 4: continue
            if color == "brown" or max(abs(a - x), abs(b - z)) < 2: self.si(a, alto + 1, b, f"{color}_mushroom_block")
            else: self.si(a, alto, b, f"{color}_mushroom_block")

    def flores(self, s, n, tipos=FLORES[:5], suelo="grass_block"):
        libres = [c for c in sorted(s) if self.libre(c[0], 1, c[1]) and self.que(c[0], 0, c[1]) in ("nada", suelo)]
        for x, z in self.r.sample(libres, min(n, len(libres))):
            self.pon(x, 0, z, suelo)
            self.pon(x, 1, z, self.r.choice(tipos))

    def cercado(self, s, y, m="spruce_fence", puertas=()):
        for x, z in sorted(borde(s)):
            if (x, z) not in puertas: self.si(x, y, z, m)

    # --- acabado
    def unir(self):
        """Forma de las esquinas de las escaleras y union de vallas, muretes y cristales, como haria el juego al ponerlas."""
        def esc(p, medio):
            b = self.b.get(p)
            return b[1] if b and b[0].endswith("_stairs") and b[1].get("half", "bottom") == medio else None

        for (x, y, z), (n, p, extra) in list(self.b.items()):
            c = corto(n)
            if c.endswith("_stairs"):
                f, m = p["facing"], p.get("half", "bottom")
                eje = lambda d: d in ("north", "south")
                def cabe(d):
                    o = esc((x + DIR[d][0], y, z + DIR[d][1]), m)
                    return not o or o["facing"] != f
                forma = "straight"
                det, fre = esc((x + DIR[f][0], y, z + DIR[f][1]), m), esc((x - DIR[f][0], y, z - DIR[f][1]), m)
                if det and eje(det["facing"]) != eje(f) and cabe(OP[det["facing"]]): forma = "outer_left" if det["facing"] == IZQ[f] else "outer_right"
                elif fre and eje(fre["facing"]) != eje(f) and cabe(fre["facing"]): forma = "inner_left" if fre["facing"] == IZQ[f] else "inner_right"
                p["shape"] = forma
            elif c.endswith(("_fence", "_wall", "pane", "bars")):
                valla, muro = c.endswith("_fence"), c.endswith("_wall")
                une = {}
                for d, (a, b) in DIR.items():
                    v = self.b.get((x + a, y, z + b))
                    if not v: une[d] = False; continue
                    o = corto(v[0])
                    une[d] = lleno(v[0]) or (o.endswith("fence_gate") and (v[1].get("facing") in ("north", "south")) != (d in ("north", "south"))) or \
                        (o.endswith("_fence") if valla else o.endswith(("_wall", "pane", "bars")))
                if muro:
                    arriba = self.b.get((x, y + 1, z))
                    alto = bool(arriba) and (lleno(arriba[0]) or corto(arriba[0]).endswith("_wall"))
                    for d in DIR: p[d] = ("tall" if alto else "low") if une[d] else "none"
                    recto = [une["north"], une["south"], une["west"], une["east"]] in ([True, True, False, False], [False, False, True, True])
                    p["up"] = str(not recto or bool(arriba) and corto(arriba[0]) != "air").lower()
                else:
                    for d in DIR: p[d] = str(une[d]).lower()

    def andable(self, entrada):
        """Celdas a las que se llega andando, saltando y trepando desde la entrada. Alturas en medios bloques."""
        def ocupa(x, y, z):
            b = self.b.get((x, y, z))
            if not b: return (0, 2) if y <= 0 else None
            c, p = corto(b[0]), b[1]
            if c in FLORES or PASO.search(c) and not c.endswith("trapdoor") or c == "farmland": return (0, 2) if c in ("farmland",) else None
            if c.endswith("trapdoor"): return None if p.get("open") == "true" else (1, 2) if p.get("half") == "top" else None
            if c.endswith("slab"): return {"top": (1, 2), "double": (0, 2)}.get(p.get("type"), (0, 1))
            if c.endswith(("fence", "_wall")): return 0, 3
            if c.endswith("fence_gate"): return None
            return 0, 2

        def cabe(x, z, s, e):  # libre de s a e
            for y in range(s // 2 - 1, (e + 1) // 2):
                o = ocupa(x, y, z)
                if o and 2 * y + o[0] < e and 2 * y + o[1] > s: return False
            return True

        def pisa(x, z, s):
            if self.que(x, s // 2, z) == "ladder" or self.que(x, (s - 1) // 2, z) == "ladder": return True
            for y in (s // 2, (s - 1) // 2, (s - 2) // 2, (s - 3) // 2):
                o = ocupa(x, y, z)
                if o and 2 * y + o[1] == s: return True
            return False
        x, y, z = entrada
        cola, vistos = [(x, z, 2 * y)], {(x, z, 2 * y)}
        while cola:
            x, z, s = cola.pop()
            sig = [(x, z, s + q) for q in (1, -1) if self.que(x, (s + q) // 2, z) == "ladder" or self.que(x, s // 2, z) == "ladder"]
            sig += [(x + a, z + b, t) for a, b in DIR.values() for t in range(s - 6, s + 3)]
            for u, v, t in sig:
                if (u, v, t) in vistos or max(abs(u), abs(v)) > 24 or not pisa(u, v, t) or not cabe(u, v, t, max(s, t) + 4) or t > s and not cabe(x, z, s, t + 4): continue
                vistos.add((u, v, t)); cola.append((u, v, t))
        return {(x, s / 2, z) for x, z, s in vistos}

    def plano(self, y, llega=()):
        """Dibuja una planta en la consola; * es donde se puede estar de pie."""
        print("alturas alcanzadas:", sorted({p[1] for p in llega}))
        xs, zs = [p[0] for p in self.b if p[1] == y], [p[2] for p in self.b if p[1] == y]
        for z in range(max(min(zs), -12), min(max(zs), 12) + 1):
            print(f"{z:4}", "".join("*" if {(x, y, z), (x, y + .5, z)} & set(llega) else " " if self.libre(x, y, z) else self.que(x, y, z)[0] for x in range(max(min(xs), -12), min(max(xs), 12) + 1)))

    def guardar(self, entrada):
        self.unir()
        llega = self.andable(entrada)
        fallos = [f"{corto(n)} en {p}" for p, (n, _, _) in self.b.items() if corto(n) in ("chest", "lectern")
                  and not any((p[0] + a, p[1] + q, p[2] + b) in llega for a, b in DIR.values() for q in (0, .5, 1, -.5))]
        x0, z0 = min(p[0] for p in self.b), min(p[2] for p in self.b)
        assert min(p[1] for p in self.b) == 0, self.nombre
        paleta, indice, bloques, seres = [], {}, [], []
        for (x, y, z), (n, p, extra) in sorted(self.b.items()):
            k = (n, tuple(sorted(p.items())))
            if k not in indice:
                indice[k] = len(paleta)
                paleta.append({"id": n, "properties": p} if p else {"id": n})
            bloques.append({"pos": [x - x0, y, z - z0], "state": indice[k], **({"nbt": extra} if extra else {})})
        for datos, x, y, z in self.e:
            en = (x - x0, y, z - z0)
            pos = [en[0] + .5, y + (.5 if "Facing" in datos else 0.), en[2] + .5]
            seres.append({"blockPos": list(en), "pos": pos, "nbt": {**datos, "Pos": pos, **({"block_pos": en} if "Facing" in datos else {})}})
        tam = [max(p[k] for p in self.b) - (x0, 0, z0)[k] + 1 for k in range(3)]
        p = RES / f"data/{ID}/structure/{self.nombre}.nbt"
        p.parent.mkdir(parents=True, exist_ok=True)
        p.write_bytes(gzip.compress(struct.pack(">bH", 10, 0) + nbt({"DataVersion": DATA_VERSION, "size": tam, "palette": paleta, "blocks": bloques, "entities": seres})[1], mtime=0))
        print(f"{self.nombre}: {tam[0]}x{tam[1]}x{tam[2]}, {sum(corto(n) != 'air' for n, _, _ in self.b.values())} bloques, {len(paleta)} estados")
        fallos += [f"puerta en {p}" for p in self.puertas if p not in llega]
        for x, y, z in self.pasos:
            if (x, y, z) not in llega:
                fallos.append(f"peldano en {x, y, z}: " + " ".join(self.que(x, int(y) + q, z) for q in range(-1, 4)))
                break
        if fallos:
            raise ValueError(f"{self.nombre}: no se llega a {fallos}")
        return tam
