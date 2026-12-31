"""Lo que comparten los golems de losa: el guijarro y la losa."""
from golems.partes import cj


def guijarro(p, x, y, z, g=3):  # canto rodado
    m = g - 1
    for w, h, d in ((g, m, m), (m, g, m), (m, m, g)): p.caja(x - w / 2, y - h / 2, z - d / 2, w, h, d, "guijarro")


def losa(p, x, y, z, w, h, d, mat, mellas=(), rota=None):  # maciza, con lajas que asoman y esquinas rotas, que pueden ser de otro material
    cj(p, x, y, z, w, h, d - 2, mat)
    cj(p, x, y, z, w - 2, h, d, mat)
    for dx, dy, dz, a, b, c in mellas: cj(p, x + dx, y + dy, z + dz, a, b, c, rota or mat)
