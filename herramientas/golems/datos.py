from figuras.java import num


def datos(todos):
    con = [(n, c) for n, (c, _, _) in todos.items() if c.ropa]
    caso = lambda n, v: f'            case "{n}" -> {v};'
    return ["", "    // medio lado, pixeles del trazo y fila de siegel.png", "    static float[] sello(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, f"new float[] {{{num(c.sello[0] / 32)}, {c.sello[1]}, {c.sello[2] * 16}}}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }", "",
            "    // x, y, z desde el pivote, y escala", "    static float[][] ropa(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, "new float[][] {" + ", ".join("{" + ", ".join(num(v) for v in q) + "}" for q in c.ropa) + "}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }"]
