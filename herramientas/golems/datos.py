from figuras.java import num
from golems.tinta import hilos


def nudo(cadena, en): return f"new Hilo.Nudo(List.of({', '.join(f'\"{n}\"' for n in cadena)}), {', '.join(num(v) for v in en)})"


def tendidos(todos):  # solo el barro va lleno de tinta
    s = ["", "    static List<Hilo> hilos(String cuerpo) {", "        return switch (cuerpo) {"]
    for n, (c, _, _) in todos.items():
        if not n.startswith(("lehmling", "clay")): continue
        s += [f'            case "{n}" -> List.of(', ",\n".join(f"                new Hilo({nudo(de, a)}, {nudo(hasta, b)}, {num(g)}, {num(largo)})" for de, a, hasta, b, g, largo in hilos(c)) + ");"]
    return s + ["            default -> List.of();", "        };", "    }"]


def datos(todos):
    con = [(n, c) for n, (c, _, _) in todos.items() if c.ropa]
    caso = lambda n, v: f'            case "{n}" -> {v};'
    return ["", "    // medio lado, pixeles del trazo y fila de siegel.png", "    static float[] sello(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, f"new float[] {{{num(c.sello[0] / 32)}, {c.sello[1]}, {c.sello[2] * 16}}}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }", "",
            "    // x, y, z desde el pivote, y escala", "    static float[][] ropa(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, "new float[][] {" + ", ".join("{" + ", ".join(num(v) for v in q) + "}" for q in c.ropa) + "}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }"]
