"""Las piezas de una figura. Coordenadas del modelo sin girar: x a su izquierda, pies en y = 24, frente a -z."""
from collections import namedtuple

Caja = namedtuple("Caja", "x y z w h d mat g")


class Pieza:
    def __init__(self, cuerpo, nombre, padre, pivote, giro=(0, 0, 0)):
        self.cuerpo, self.nombre, self.padre, self.pivote, self.giro = cuerpo, nombre, padre, pivote, giro
        self.momento = padre.momento if padre else None  # las de momentos distintos no se ven a la vez
        self.cajas = []
        cuerpo.piezas.append(self)

    def caja(self, x, y, z, w, h, d, mat, g=0):
        self.cajas.append(Caja(x, y, z, w, h, d, mat, g))
        return self

    def hija(self, nombre, pivote, giro=(0, 0, 0)):
        return Pieza(self.cuerpo, nombre, self, pivote, giro)

    def solo_en(self, momento):
        self.momento = momento
        return self

    def suelta(self, x, y, z, w, h, d, mat, giro, pivote=None, g=0):
        n = sum(p.nombre.startswith(self.nombre + "_d") for p in self.cuerpo.piezas)
        return self.hija(f"{self.nombre}_d{n}", pivote or (x + w / 2, y + h / 2, z + d / 2), giro).caja(x, y, z, w, h, d, mat, g)


class Cuerpo:
    def __init__(self, nombre, coloso):
        self.nombre, self.coloso, self.piezas = nombre, coloso, []
        self.sello = (3, 5, 0)  # lado, pixeles del trazo y fila de siegel.png
        self.ropa = None  # x, y, z desde el pivote, y escala
        self.marcas = []  # (material, cara, funcion(i, j) -> None | tono | "luz" | (r, g, b))
        self.acentos = []
        self.uniones = []  # (madres posibles, hija y, si lo tiene, grosor maximo): las piezas que sujeta la tinta
        self.recorridos = {}  # pieza: ((cuando sale, cuando llega), (x, y, z que se aparta a medio camino)), al abrirse
        self.inerte = {}  # pieza: (x, y, z y giros) que se suma al apagarse

    def pieza(self, nombre, pivote, giro=(0, 0, 0)):
        return Pieza(self, nombre, None, pivote, giro)

    def cajas(self):
        return [(p, c) for p in self.piezas for c in p.cajas]


def lado(s, x, w):
    return x if s > 0 else -x - w


LADOS = (("der", -1), ("izq", 1))
