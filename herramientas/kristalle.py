"""Cristales: facetas planas alrededor de un eje, sobre un mogote de roca."""
import math
import random
from PIL import Image
from base import *
from cajas import caja

ROCAS = ("stone", "deepslate", "granite", "diorite", "andesite", "tuff")  # las mismas que en alchemie/Kristall.java
G = math.pi / 180


# Giros: matrices de 3x3 por filas
def por(a, b): return [[sum(a[i][k] * b[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
def lleva(m, v): return [sum(m[i][k] * v[k] for k in range(3)) for i in range(3)]
def gx(a): c, s = math.cos(a), math.sin(a); return [[1, 0, 0], [0, c, -s], [0, s, c]]
def gy(a): c, s = math.cos(a), math.sin(a); return [[c, 0, s], [0, 1, 0], [-s, 0, c]]
def gz(a): c, s = math.cos(a), math.sin(a); return [[c, -s, 0], [s, c, 0], [0, 0, 1]]


def angulos(m):  # x, y, z en grados: gira primero x, luego y, luego z
    y = math.asin(max(-1, min(1, -m[2][0])))
    return [round(v / G, 3) for v in (math.atan2(m[2][1], m[2][2]), y, math.atan2(m[1][0], m[0][0]))]


def plano(centro, m, ancho, alto, uv, luz):  # mira a -z antes de girar
    (x, y, z), (a, b, c) = centro, angulos(m)
    r = lambda v: round(v, 3)
    return {"from": [r(x - ancho / 2), r(y - alto / 2), r(z)], "to": [r(x + ancho / 2), r(y + alto / 2), r(z)], "light_emission": luz,
            "rotation": {"origin": [r(x), r(y), r(z)], "x": a, "y": b, "z": c},
            "faces": {"north": {"texture": "#cristal", "uv": [r(v / 2) for v in uv]}}}  # la textura es de 32x32


def cristal(pie, inclina, rumbo, perfil, lados=6, giro=0, curva=0, luz=12):  # perfil: [(radio, altura), ...]; curva: grados por tramo
    piezas, p, largo, tan = [], list(pie), perfil[-1][1], math.tan(math.pi / lados)
    for i, ((r0, h0), (r1, h1)) in enumerate(zip(perfil, perfil[1:])):
        eje = por(gy(rumbo * G), por(gx((inclina + curva * i) * G), gy(giro * G)))
        d, cae = h1 - h0, math.atan2(r0 - r1, h1 - h0)
        for k in range(lados):
            m = por(eje, gy(k * 2 * math.pi / lados))
            c = lleva(m, [0, d / 2, -(r0 + r1) / 2])
            ancho, alto = 2 * tan * max(r0, r1, .2), math.hypot(d, r0 - r1)
            u = 8 * ([0, 1, 2, 1] if lados == 4 else [0, 1, 2, 0, 1, 2])[k]
            piezas.append(plano([p[j] + c[j] for j in range(3)], por(m, gx(cae)), ancho, alto, [u, largo - h1, u + min(ancho, 8), largo - h0], luz))
        p = [a + b for a, b in zip(p, lleva(eje, [0, d, 0]))]
    r = perfil[-1][0]
    if r > .3:
        assert lados == 4
        piezas.append(plano(p, por(eje, gx(math.pi / 2)), 2 * r, 2 * r, [24, 0, 24 + 2 * r, 2 * r], luz))
    return piezas


# Perfiles
def aguda(r, l): return [(r, 0), (r, l - r * 2.4), (r * .5, l - r * 1.1), (.05, l)]
def roma(r, l): return [(r * .8, 0), (r, l * .35), (r * .92, l - r * 1.1), (r * .55, l - r * .35), (.05, l)]
def llama(r, l): return [(r * .7, 0), (r, l * .28), (r * .75, l * .55), (r * .38, l * .8), (.05, l)]
def aguja(r, l): return [(r, 0), (r * .8, l * .45), (r * .5, l * .75), (.05, l)]
def huso(r, l): return [(r * .45, 0), (r, l * .4), (r * .5, l * .75), (.05, l)]
def cubo(r, l): return [(r, 0), (r, l)]


def pie(radio, rumbo, y=1.5): return [8 - radio * math.sin(rumbo * G), y, 8 - radio * math.cos(rumbo * G)]


def corro(n, desde=0): return [desde + 360 * i / n for i in range(n)]


def racimo(e, v):  # v = 0 el grande, 1 el menudo.
    azar, k, s = random.Random(f"{e}{v}"), (1, .72)[v], []
    def pon(radio, rumbo, inclina, perfil, r, l, **mas):
        # + 180 porque el torno mira a -z
        s.extend(cristal(pie(radio, rumbo), -inclina + azar.uniform(-4, 4), rumbo + azar.uniform(-8, 8), perfil(r, l * k * azar.uniform(.94, 1.06)), **mas))
    if e == "feuer":
        pon(0, 20, 4, llama, 2.1, 14.5, lados=4, giro=45, curva=5)
        for i, a in enumerate(corro(5 - v, 30)): pon(2.6, a, 16, llama, (1.6, 1.3)[i % 2], (10, 7)[i % 2], lados=4, giro=45, curva=-9)
    elif e == "wasser":
        pon(.6, 200, 5, roma, 2.6, 12)
        for a, r, l in ((40, 1.9, 8.5), (150, 1.6, 6.5), (265, 2, 7.5), (330, 1.2, 5))[:4 - v]: pon(3.6, a, 20, roma, r, l)
    elif e == "erde":
        s += cristal([7.6, 1, 8.3], 9, 25, cubo(3, 7.5 * k), 4, 10)
        for x, z, i, a, r, l in ((4.4, 5.8, 20, 60, 2.1, 6), (11.4, 6.2, 24, 290, 1.9, 6.5), (6, 11.6, 26, 170, 1.8, 5), (10.8, 11, 16, 220, 1.4, 6.5), (7.6, 4, 30, 10, 1.3, 4))[:5 - v]:
            s += cristal([x, 1, z], -i, a, cubo(r, l * k), 4, 45 * azar.random())
    elif e == "wind":
        for i in range(10 - 3 * v):
            a = 137.5 * i
            s += cristal(pie(.9 * math.sqrt(i) + .3, a), -6 - 1.5 * i, 30 + azar.uniform(-22, 22), aguja(.95 - .04 * i, (14.5 - .95 * i) * k), 4, 45, curva=-8)
    elif e == "licht":
        pon(0, 0, 0, huso, 1.5, 13.5)
        for a in corro(5 - v, 15): pon(.8, a, 38, huso, 1.25, 11.5)
        for a in corro(6 - 2 * v, 50): pon(1.6, a, 66, huso, .9, 8)
    elif e == "ordnung":
        s += cristal([8, 1, 8], 0, 0, aguda(2, 14 * k))
        for i, a in enumerate(corro(6)): s += cristal(pie(3.9, a, 1), 0, 0, aguda(1.35, (8.5, 6.5)[i % 2] * k))
    elif e == "zerfall":
        for x, z, i, a, r, l in ((7.4, 7.4, 6, 40, 2, 8.5), (11.2, 9, 22, 250, 1.5, 6), (5, 11, 24, 140, 1.6, 5), (10, 4.6, 20, 340, 1.2, 5.5))[:4 - v]:
            e0, t = por(gy(a * G), gx(-i * G)), l * k
            s += cristal([x, 1, z], -i, a, cubo(r, t), 4, 0)
            for dx, dz, q, m in ((-.5, -.5, .5, 3.2), (.5, -.45, .42, 1.6), (.1, .55, .4, 2.3)):
                p = lleva(e0, [dx * r, t - .3, dz * r]); s += cristal([x + p[0], 1 + p[1], z + p[2]], -i, a, [(q * r, 0), (q * r * .9, m * r * .35), (.05, m * r * .62)], 4, 0)
        for x, y, z, r in ((6.4, 14 * k + .6, 8.8, .8), (9.6, 12.4 * k, 6.4, .6), (4, 10.5 * k, 9.6, .5))[:3 - v]:
            s += cristal([x, y, z], 35, 70 * x, [(.05, 0), (r, r * 1.2), (.05, r * 2.6)], 4, 45)
    return s


def mogote(v):
    azar, s = random.Random(40 + v), []
    for radio, a, w, h, d in ((0, 0, 8, 3.2, 7), (3.4, 30, 5, 4, 4), (3.8, 100, 4, 3.2, 5), (3.5, 165, 5, 3.6, 4), (3.9, 235, 4, 4.2, 4), (3.6, 300, 5, 3, 4),
                              (5.8, 62, 3, 2.2, 3), (6, 135, 4, 1.8, 3), (5.9, 200, 3, 2, 3), (6.1, 270, 3, 2.4, 3), (5.8, 335, 3, 1.6, 4)):
        a += 24 * v
        x, _, z = pie(radio, a); w, h, d = [q * azar.uniform(.88, 1.12) for q in (w, h, d)]
        b = caja([round(x - w / 2, 2), -1, round(z - d / 2, 2)], [round(x + w / 2, 2), round(h, 2), round(z + d / 2, 2)], "roca", ("north", "south", "east", "west", "up"))
        g = angulos(por(gy(azar.uniform(0, 90) * G), por(gx(azar.uniform(-14, 14) * G), gz(azar.uniform(-14, 14) * G))))
        b["rotation"] = {"origin": [round(x, 2), 0, round(z, 2)], "x": g[0], "y": g[1], "z": g[2]}
        for c in b["faces"].values(): c["uv"] = [round(min(16, max(0, q)), 2) for q in c["uv"]]
        s.append(b)
    return s


def piel(color):  # luz, medio, sombra y corte, de 8x32
    r = rampa(color)
    img = Image.new("RGBA", (32, 32))
    for y in range(32):
        for x in range(32):
            banda, u = x // 8, x % 8
            t = max(0, min(4, (3.5 if y < 2 else 2.7) - y / 5 - (0, .8, 1.6, 0)[banda]))
            c = mezcla(r[int(t)], r[min(4, int(t) + 1)], round((t % 1) * 2) / 2)
            if u == 0: c = mezcla(c, r[4], .35)
            elif (u + y) % 11 == 4 and u < 4: c = mezcla(c, r[4], .3)
            if banda == 3: c = mezcla(r[3], r[4], .7 if (x + y) % 5 == 0 else .2)
            img.putpixel((x, y), tuple(c) + (255,))
    return img


def modelos():
    return {**{f"kristall_{e}_{v}": racimo(e, v) for e in PRIMARIOS for v in (0, 1)}, **{f"mogote_{v}": mogote(v) for v in (0, 1)}}


if __name__ == "__main__":
    es, en = {}, {}
    for n, s in modelos().items():
        t = {"roca": "minecraft:block/stone", "particle": "#roca"} if n.startswith("mogote") else {"cristal": f"{ID}:block/{n[:-2]}", "particle": "#cristal"}
        escribir(f"assets/{ID}/models/block/{n}.json", {"parent": "minecraft:block/block", "ambientocclusion": False, "textures": t, "elements": s})
    for r in ROCAS:
        for v in (0, 1): escribir(f"assets/{ID}/models/block/mogote_{r}_{v}.json", {"parent": f"{ID}:block/mogote_{v}", "textures": {"roca": f"minecraft:block/{r}"}})
    GIROS = {"up": {}, "down": {"x": 180}, "north": {"x": 90}, "east": {"x": 90, "y": 90}, "south": {"x": 90, "y": 180}, "west": {"x": 90, "y": 270}}

    def puesto(modelo, d):  # el juego elige por posicion: igual en la roca y en el cristal
        giros = [{"y": y} if y else {} for y in (0, 90, 180, 270)] if d in ("up", "down") else [{}]
        return [{"model": f"{ID}:block/{modelo}_{v}", **GIROS[d], **g} for v in (0, 1) for g in giros]

    for e in PRIMARIOS:
        n, a, b = NOMBRES[e]
        k = f"kristall_{e}"
        textura(f"block/{k}", piel(ELEMENTOS[e]))
        escribir(f"assets/{ID}/blockstates/{k}.json", {"multipart": [{"when": {"facing": d}, "apply": puesto(k, d)} for d in GIROS]
            + [{"when": {"facing": d, "roca": r}, "apply": puesto(f"mogote_{r}", d)} for d in GIROS for r in ROCAS]})
        escribir(f"assets/{ID}/items/{k}.json", {"model": {"type": "minecraft:composite", "models": [
            {"type": "minecraft:model", "model": f"{ID}:block/{m}"} for m in (f"{k}_0", "mogote_stone_0")]}})
        escribir(f"data/{ID}/loot_table/blocks/{k}.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [{"type": "minecraft:alternatives", "children": [
            {"type": "minecraft:item", "condition": "minecraft:tool/can_silk_touch", "name": f"{ID}:{k}"},
            {"type": "minecraft:item", "name": f"{ID}:splitter_{e}", "modifier": [
                {"type": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": 2, "max": 4}},
                {"type": "minecraft:apply_bonus", "enchantment": "minecraft:fortune", "formula": "minecraft:ore_drops"},
                {"type": "minecraft:explosion_decay"}]}]}]}]})
        es[f"block.silbertinte.{k}"], en[f"block.silbertinte.{k}"] = f"Cristal de {n} ({a})", f"{n} Crystal ({b})"
    fragmento("kristalle", es, en)
    print("cristales:", ", ".join(f"{n[9:]} {len(s)}" for n, s in modelos().items()))
