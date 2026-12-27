from golems.partes import R


def ojos(E, mat, w, j, alto=2, ancho=None, fondo=None):
    e = ancho or max(1, w // 5)
    m = max(1, (w - 2 * e) // 4)
    cols = {*range(m, m + e), *range(w - m - e, w - m)}
    E.c.marcas.append((mat, "frente", lambda i, k: "luz" if i in cols and j <= k < j + alto else fondo(i, k) if fondo else None))


def rostro(E, mat, w, h, ceno=True, alto=.35):
    e = max(1, w // 4)
    j0 = R(h * alto)
    luz = {(i, j0 + (1 if ceno and (i == e or i == w - 1 - e) else 0)) for i in (*range(1, 1 + e), *range(w - 1 - e, w - 1))}
    luz |= {(i, j + 1) for i, j in luz} if h > 5 else set()
    E.c.marcas.append((mat, "frente", lambda i, j: "luz" if (i, j) in luz else 1 if (i, j + 1) in luz or (i, j - 1) in luz else None))
