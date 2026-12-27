"""Cuerpos de los cuatro golems: piezas con sus giros, y su pintura.

Todo se escribe en coordenadas absolutas del modelo SIN girar: x crece hacia la izquierda del golem, y baja y los pies
estan en 24, y el frente mira a -z. Cada pieza gira sobre su pivote y arrastra a sus hijas.
La forma la da el modelo; la pintura la acompana: cinco a siete tonos cercanos por material, sombra de contacto calculada
con las propias cajas y, encima, unos pocos acentos puestos a mano (cuerpo.acentos) que cuentan su historia."""
import math
import sys
from collections import namedtuple
import numpy as np
from PIL import Image

# Los primeros golems llevaban un hueco en el pecho y el sello en grande. Siguen aqui: `python herramientas/golem.py --pecho-abierto`
# los vuelve a escribir (tambien estan en la etiqueta golems-pecho-abierto). Los de ahora tienen el torso cerrado y un sello pequeno.
ABIERTO = "--pecho-abierto" in sys.argv

Caja = namedtuple("Caja", "x y z w h d mat g")
# origen y ejes de una cara: el pixel (i, j) esta en o + u*i + v*j; (tx, ty) es su sitio en el despliegue
Cara = namedtuple("Cara", "nombre o u v n w h tx ty")


class Pieza:
    def __init__(self, cuerpo, nombre, padre, pivote, giro=(0, 0, 0)):
        self.cuerpo, self.nombre, self.padre, self.pivote, self.giro = cuerpo, nombre, padre, pivote, giro
        self.cajas = []
        cuerpo.piezas.append(self)

    def caja(self, x, y, z, w, h, d, mat, g=0):
        self.cajas.append(Caja(x, y, z, w, h, d, mat, g))
        return self

    def hija(self, nombre, pivote, giro=(0, 0, 0)):
        return Pieza(self.cuerpo, nombre, self, pivote, giro)

    def suelta(self, x, y, z, w, h, d, mat, giro, pivote=None, g=0):
        """Una caja con giro propio, sobre su centro si no se dice otra cosa."""
        n = sum(p.nombre.startswith(self.nombre + "_d") for p in self.cuerpo.piezas)
        return self.hija(f"{self.nombre}_d{n}", pivote or (x + w / 2, y + h / 2, z + d / 2), giro).caja(x, y, z, w, h, d, mat, g)


class Cuerpo:
    def __init__(self, nombre, coloso):
        self.nombre, self.coloso, self.piezas = nombre, coloso, []
        self.sello = (3, 5, 0)  # lado en unidades del modelo, pixeles del trazo y fila de siegel.png
        self.ropa = None  # x, y, z desde el pivote de su pieza, y escala: sombrero (cabeza), mochila y bufanda (torso)
        self.marcas = []  # (material, cara, funcion(i, j) -> None | tono | "luz" | (r, g, b))
        self.acentos = []  # funciones (caja, cara, P, tono, piel) que retocan sitios sueltos; ver zona, mella, raya y nudo
        self.inerte = {}  # pieza: (x, y, z, giro x, giro y, giro z) que se suma al apagarse

    def pieza(self, nombre, pivote, giro=(0, 0, 0)):
        return Pieza(self, nombre, None, pivote, giro)

    def cajas(self):
        return [(p, c) for p in self.piezas for c in p.cajas]


def lado(s, x, w):
    """Borde menor en x de algo que va de x a x + w hacia fuera, en el lado s."""
    return x if s > 0 else -x - w


LADOS = (("der", -1), ("izq", 1))


# ---------------------------------------------------------------- cuerpos

def lehmling():
    """Una vasija que anda: panza, cuello, asas, y alguien dentro que mira por la boca."""
    c = Cuerpo("lehmling", False)
    t = c.pieza("torso", (0, 12, 0))
    t.caja(-4, -.5, -4, 8, 2, 8, "engobe")
    t.caja(-6, 1, -6, 12, 9, 12, "barro")
    if ABIERTO:
        t.caja(-4.5, 1.75, -7, 9, 7, 14, "panza")
        c.sello = (7, 7, 1)
    else:  # barriga redonda; se rajo y la cosieron con grapas, y al otro lado lleva apretado el cuno del alfarero
        t.caja(-4.5, 1.75, 0, 9, 7, 7, "panza").caja(-5, 2.5, -7, 10, 6, 7, "barriga").caja(-4, 1.5, -6.75, 8, 8, 7, "barriga")
        t.caja(-3.75, 3.5, -7.75, 4, 4, 1, "cuno")
        for x, y in ((1, 2.75), (1.5, 4.75), (1, 6.75)): t.caja(x, y, -7.5, 3, 1, 1, "grapa")
    t.caja(-7, 2.5, -4.5, 14, 6, 9, "costado")
    t.caja(-4.5, 9, -4.5, 9, 2, 9, "barro")
    t.caja(-3, 10.5, -3, 6, 2, 6, "barro")
    t.caja(-3, -3, -3, 6, 3, 6, "barro")
    t.hija("sello", (0, 5.25, -7.1) if ABIERTO else (-1.75, 5.5, -7.85))
    # Boca: cuatro labios alrededor del hueco
    b = t.hija("cabeza", (0, -3, 0))
    b.caja(-4, -5, -4, 8, 2, 1, "barro").caja(-4, -5, 3, 8, 2, 1, "barro")
    b.caja(-4, -5, -3, 1, 2, 6, "barro").caja(3, -5, -3, 1, 2, 6, "barro")
    b.hija("dentro", (0, -5, 0)).caja(-3, -7.5, -3, 6, 4, 6, "hueco_lehm", -.06)
    tapa = b.hija("tapa", (1, -7, 1), (-.10, .25, .17))
    tapa.caja(-4.5, -8, -4.5, 9, 1, 9, "engobe").caja(-3, -9, -3, 6, 1, 6, "barro").caja(-1, -11, -1, 2, 2, 2, "barro")
    for n, s in LADOS:
        # Asa: sale del labio, dobla y vuelve al hombro de la vasija
        t.suelta(lado(s, 2, 5), -4, -1, 5, 1, 2, "barro", (0, 0, s * .10))
        t.caja(lado(s, 6.5, 1), -3.5, -1, 1, 5, 2, "barro")
        t.suelta(lado(s, 5, 3), .75, -1, 3, 1, 2, "barro", (0, 0, -s * .5))
        a = t.hija(f"brazo_{n}", (s * 7.5, 3, 0), (0, 0, -s * .16))
        a.caja(lado(s, 6, 3), 1.5, -1.5, 3, 3, 3, "barro").caja(lado(s, 6.5, 2), 4, -1, 2, 4, 2, "barro")
        m = a.hija(f"antebrazo_{n}", (s * 7.5, 7.5, 0), (-.14, 0, s * .12))
        if s < 0:  # la mano derecha es mas gorda
            m.caja(-10.5, 7, -2.5, 5, 5, 5, "barro").caja(-10.25, 11.5, -2, 2, 2, 3, "barro")
            m.caja(-7.75, 11.5, -2.25, 2, 3, 3, "barro").caja(-6, 8, -4, 1, 3, 2, "barro")
        else:
            m.caja(5.5, 7, -2, 4, 4, 4, "barro").caja(5.75, 10.5, -1.5, 1, 2, 2, "barro")
            m.caja(7.5, 10.5, -1.75, 2, 2, 2, "barro").caja(5, 7.5, -3, 1, 2, 2, "barro")
        p = c.pieza(f"pierna_{n}", (s * 2.25, 12, 0), (0, 0, -s * .06))
        p.caja(lado(s, 1.25, 2), 11, -1, 2, 7, 2, "barro")
        e = p.hija(f"espinilla_{n}", (s * 2.25, 17.5, 0), (0, 0, s * .06))
        e.caja(lado(s, .75, 3), 16.5, -1.5, 3, 2, 3, "barro").caja(lado(s, 1.25, 2), 18, -1, 2, 4, 2, "barro")
        e.caja(lado(s, .5, 4), 22, -4, 4, 2, 6, "barro").caja(lado(s, 1, 3), 21, -2, 3, 1, 3, "barro")
    # Dentro de la boca, dos ojos altos
    c.marcas.append(("hueco_lehm", "frente", lambda i, j: "luz" if i in (1, 4) and j in (1, 2) else None))
    # La grieta remendada con lanas de metal baja por el costado izquierdo
    grieta, lana = {(4, 0), (5, 1), (5, 2), (4, 3), (4, 4), (3, 5)}, {(4, 1), (6, 1), (3, 4), (5, 4)}
    c.marcas.append(("costado", "lado2", lambda i, j: (214, 217, 214) if (i, j) in lana else 0 if (i, j) in grieta else None))
    # Y en la espalda quedo la mano de quien lo hizo
    mano = {(2, 1), (4, 0), (4, 1), (6, 1), (2, 2), (4, 2), (6, 2), (2, 3), (3, 3), (4, 3), (5, 3), (6, 3), (3, 4), (4, 4), (5, 4), (7, 3), (3, 5), (4, 5)}
    c.marcas.append(("panza", "dorso", lambda i, j: 1 if (i, j) in mano else 4 if j > 5 and (i, j - 1) in mano else None))
    # El esmalte del hombro y del labio se corrio en el horno: por cada lado, cuanto baja en cada columna
    baja = {"frente": "11512111112411", "dorso": "12311121121521", "lado": "11127712113211", "lado2": "12411112115211"}

    def esmalte(c, f, P, tono, piel):
        x, y, z = P[..., 0], P[..., 1], P[..., 2]
        if c.mat not in ("barro", "panza", "costado", "barriga"): return
        if c.y == -5:  # el labio de la boca
            piel[(y < -4) | (y < -3) & (np.floor(x + z) % 5 == 1)] = "engobe"
            return
        if c.y < 0 or c.y > 3 or c.w < 8: return
        cara = np.where(abs(z) >= abs(x), np.where(z < 0, "frente", "dorso"), np.where(x < 0, "lado", "lado2"))
        k = np.clip(np.floor(np.where(abs(z) >= abs(x), x, z) + 7), 0, 13).astype(int)
        cae = np.array([[int(baja[a][b]) for a, b in zip(q, w)] for q, w in zip(cara, k)])
        d = np.clip(np.maximum(abs(x), abs(z)) - 4, 0, 2) + np.maximum(0, y - 1.75)
        m = d < cae
        piel[m] = "engobe"
        tono[m & (d >= cae - 1) & (cae > 2)] += 1  # la gota, mas gorda, al final
        tono[(d >= cae) & (d < cae + 1) & (cae > 2)] -= .9
    c.acentos += [esmalte,
                  zona((-6.5, 10, 2), 5, -.3, "humo", ("barro", "costado", "panza"), (1, .8, 1.2)),  # el lado que miraba a la llama
                  zona((3, 23, -3), 2.6, -.2, "humo"), zona((-10, 9, 2), 2.2, -.2, "humo"),
                  mella((4.5, -7.5, -4.5), 1.7, "barro"), mella((-4.5, -7.5, 3), 1.2, "barro"), mella((-4.2, 22.5, -4), 1.3)]
    # Dedos que apretaron el barro blando: en la mano gorda, en las asas y en los hombros
    c.acentos += [zona(q, 1.15, -1, forma=g, roto=0) for q, g in (((-9, 8.5, -2.5), (1, 1.4, 1)), ((-7, 9, -2.5), (1, 1.4, 1)), ((-10.5, 9.5, 0), (1, 1, 1.4)),
                                                                  ((7, 9, -2), (1, 1.4, 1)), ((-7, 2, -1), (1, 1.2, 1)), ((7, 2, -1), (1, 1.2, 1)))]
    if not ABIERTO: c.acentos += [raya((2, 0, 0), (2.5, 2.5, 0), (2, 4, 0), (3.5, 5.5, 0), (2.5, 7, 0), (3, 10, 0), cara="frente", mats=("barriga",))]
    c.ropa = ((-1, -2, -1, 1), (0, -10.5, 6.5, .9), (0, -13.4, 0, 1.15))
    # Apagado se sienta en el suelo con las piernas estiradas, se mete dentro y cierra la tapa
    c.inerte = {"torso": (0, 10.8, 2, .10, 0, .06), "dentro": (0, 2.5, 0, 0, 0, 0), "tapa": (-1, 2.2, -.8, .13, 0, -.12),
                "brazo_der": (0, 0, 0, -.25, 0, .10), "brazo_izq": (0, 0, 0, -.45, 0, -.05),
                "antebrazo_der": (0, 0, 0, -.35, 0, 0), "antebrazo_izq": (0, 0, 0, -.35, 0, 0),
                "pierna_der": (-.5, 8.6, -4, -1.42, .22, 0), "pierna_izq": (.5, 8.6, -4, -1.50, -.16, 0),
                "espinilla_der": (0, 0, 0, .10, 0, 0), "espinilla_izq": (0, 0, 0, .05, 0, 0)}
    return c


def silberling():
    """Espigado: varas de plata curvas alrededor de un hueco, mascara de una ranura, cuerna y patas de ciervo."""
    c = Cuerpo("silberling", False)
    t = c.pieza("torso", (0, 10, 0), (.05, 0, 0))
    t.caja(-2, 8.5, -1.5, 4, 2, 3, "corteza")
    t.caja(-1, 5.5, .5, 2, 4, 2, "corteza")
    if ABIERTO: t.caja(-2.5, -1, 1.5, 5, 7, 1, "hueco_plata")  # corazon oscuro: el fondo del sello
    j = t.hija("costillar", (0, 0, 2), (.16, 0, 0))
    j.caja(-.5, -2, 2, 1, 9, 1, "corteza")
    if ABIERTO:  # costillas: nacen del espinazo, rodean el hueco y se asoman por delante
        c.sello = (5.6, 7, 1)
        for k, (y, m) in enumerate(((-1, 3), (1, 4), (3, 4), (5, 3))):
            for s in (-1, 1):
                j.caja(lado(s, .5, m), y, 1.5, m, 1, 1, "plata")
                j.caja(lado(s, m, 1), y, -2, 1, 1, 4, "plata")
                if not (k == 3 and s > 0):  # una costilla quedo corta
                    j.caja(lado(s, m - 1.5, 2), y, -2.75, 2, 1, 1, "plata")
    else:  # un peto de tiras de corteza entretejidas, que se estrecha hasta el cinto
        j.caja(-4, -2, -2.25, 8, 5, 5, "trenza").caja(-3, 3, -2, 6, 3, 4, "trenza").caja(-2, 6, -1.5, 4, 2, 3, "trenza")
        t.caja(-2.5, 7.5, -2, 5, 1, 4, "pezuna").caja(-2, 6, -3, 4, 4, 1, "hebilla")
    t.hija("sello", (0, 2.5, -.5) if ABIERTO else (0, 8, -3.1))
    # Clavicula: una rama curva, y el cuello largo
    for s in (-1, 1):
        t.suelta(lado(s, 0, 5), -3, -.5, 5, 1, 2, "plata", (0, 0, -s * .22), (0, -2.5, .5))
    t.caja(-1, -5, -.25, 2, 4, 2, "corteza")
    b = t.hija("cabeza", (0, -4, .5))
    b.caja(-1.5, -10, -1, 3, 5, 4, "corteza").caja(-1, -6, -.5, 2, 2, 3, "corteza")
    m = b.hija("mascara", (0, -4, -2), (-.06, 0, 0))
    m.caja(-2.5, -10, -2.5, 5, 5, 2, "mascara").caja(-1.5, -11, -2.25, 3, 1, 2, "plata")
    m.caja(-1.5, -5, -2.25, 3, 2, 2, "plata").caja(-.5, -3, -2, 1, 1, 1, "plata")
    for s in (-1, 1):  # orejas de ciervo
        b.suelta(lado(s, 1.5, 4), -9.5, .5, 4, 2, 1, "corteza", (0, s * .3, s * .28), (s * 1.5, -8.5, 1))
    # Cuerna: la izquierda entera, la derecha partida
    izq = b.hija("cuerna_izq", (1.25, -10, 1), (-.15, 0, .50))
    izq.caja(.75, -14, .5, 1, 5, 1, "plata")
    izq.suelta(.75, -15.5, .5, 1, 3, 1, "plata", (.95, 0, -.3), (1.25, -12.5, 1))
    q = izq.hija("cuerna_izq_b", (1.25, -13.5, 1), (.1, 0, -.40))
    q.caja(.8, -18.5, .55, 1, 5, 1, "plata")
    q.suelta(.85, -16.5, .6, 1, 3, 1, "plata", (0, 0, .9), (1.35, -14, 1.1))
    der = b.hija("cuerna_der", (-1.25, -10, 1), (-.1, 0, -.65))
    der.caja(-1.75, -13, .5, 1, 4, 1, "plata")
    der.suelta(-1.8, -15.5, .45, 1, 4, 1, "plata", (.3, 0, .75), (-1.3, -12.5, .95))
    # Capa corta de hojas, caida del hombro izquierdo
    k = t.hija("capa", (0, -2, 3), (.20, 0, 0))
    k.caja(-3, -2.5, 3.3, 9, 7, 0, "hoja_celeste")
    k.hija("capa2", (0, 2, 3.4), (.12, 0, 0)).caja(-1, 2, 3.7, 7, 7, 0, "hoja_celeste")
    k.suelta(1.5, -4, -1.5, 5, 2, 5, "hoja_celeste", (0, 0, .30))
    # Faldon: por delante, detras y a los lados, abierto como una campana
    f = t.hija("faldon", (0, 8.5, 0))
    f.suelta(-3, 8.5, -2, 6, 5, 0, "hoja_celeste", (-.42, 0, 0), (0, 8.5, -2))
    f.suelta(-3, 8.5, 2, 6, 7, 0, "hoja_celeste", (.40, 0, 0), (0, 8.5, 2))
    for s in (-1, 1):
        f.suelta(s * 2.5, 8.5, -2.5, 0, 6, 5, "hoja_celeste", (0, 0, -s * .42), (s * 2.5, 8.5, 0))
    for n, s in LADOS:
        a = t.hija(f"brazo_{n}", (s * 5, -2.5, .5), (0, 0, -s * .16))
        a.caja(lado(s, 4, 2), -3.5, -.5, 2, 6, 2, "plata")
        m = a.hija(f"antebrazo_{n}", (s * 5, 2, .5), (-.35, 0, s * .12))
        m.caja(lado(s, 3.5, 3), 1.5, -1, 3, 3, 3, "corteza").caja(lado(s, 4, 2), 4, -.5, 2, 3, 2, "corteza")
        m.suelta(lado(s, 5.5, 1), -1, 1, 1, 4, 1, "corteza", (-.35, 0, s * .2), (s * 6, 3, 1.5))  # astilla del codo
        for q in range(3):
            m.suelta(lado(s, 3.75 + q * .75, 1), 6.5, -.5 + .5 * (q % 2), 1, 3 + q % 2, 1, "plata", (-.15, 0, -s * (.22 * (q - 1))), (s * (4.25 + q * .75), 6.5, 0))
        p = c.pieza(f"pierna_{n}", (s * 1.75, 10, 0), (-.45, 0, -s * .06))
        p.caja(lado(s, 1, 2), 9.5, -1.75, 2, 7, 3, "corteza")
        e = p.hija(f"espinilla_{n}", (s * 1.75, 16, -.5), (1.0, 0, 0))
        e.caja(lado(s, 1, 2), 15.25, -1.25, 2, 5, 2, "plata")
        z = e.hija(f"cana_{n}", (s * 1.75, 20, 0), (-.60, 0, s * .06))
        z.caja(lado(s, 1.5, 1), 19.5, -.5, 1, 5, 1, "plata")
        z.caja(lado(s, .9, 1), 23.65, -2, 1, 2, 3, "pezuna").caja(lado(s, 2.1, 1), 23.65, -2, 1, 2, 3, "pezuna")
    c.marcas.append(("mascara", "frente", lambda i, j: "luz" if i == 2 and j >= 1 else None))
    # La mascara: pulida en la frente, con marco grabado junto a la ranura, un tajo y una lagrima de verdin
    rostro = ["66.55", "62.24", "52.14", "52.23", "42.23"]
    c.marcas.append(("mascara", "frente", lambda i, j: int(rostro[j][i]) if rostro[j][i] != "." else 5 if j == 0 else None))
    verde = tuple(int("8FA9B0"[k:k + 2], 16) for k in (0, 2, 4))
    c.marcas.append(("mascara", "frente", lambda i, j: verde if (i, j) in {(3, 4), (4, 4)} else None))
    # Las puntas de la cuerna y de los dedos, gastadas hasta el blanco
    c.acentos += [zona(q, r, 1.2, mats=("plata",), roto=.4) for q, r in (((1.3, -18.5, 1), 1.8), ((1.3, -16.5, 1), 1.2), ((-1.3, -15.5, 1), 1.6), ((1.3, -15.5, 1), 1.4),
                                                                         ((4.3, 10, 0), 1.4), ((5, 10.5, 0), 1.6), ((5.8, 10, 0), 1.4), ((-4.3, 10, 0), 1.4), ((-5, 10.5, 0), 1.6), ((-5.8, 10, 0), 1.4))]
    # Un surco largo en el brazo derecho, y verdin bajo la hombrera
    c.acentos += [raya((-4, -2, -.5), (-5.5, 0, -.5), (-4.5, 2, -.5)), zona((5.8, -.5, .5), 1.1, .6, "verdin", ("plata",))]
    c.ropa = ((0, -6.4, -1, .8), (0, -11, 3.4, .8), (0, -13.6, .75, .6))
    # Apagado cuelga como una marioneta: cabeza caida y rodillas flojas
    c.inerte = {"torso": (0, 1.6, .5, .55, 0, 0), "cabeza": (0, 0, 0, .70, .25, .14), "capa": (0, 0, 0, -.45, 0, 0),
                "brazo_der": (0, 0, 0, -.55, 0, 0), "brazo_izq": (0, 0, 0, -.55, 0, 0), "faldon": (0, 0, 0, -.3, 0, 0),
                "antebrazo_der": (0, 0, 0, .3, 0, 0), "antebrazo_izq": (0, 0, 0, .3, 0, 0),
                "pierna_der": (0, 1.6, 0, -.36, 0, 0), "pierna_izq": (0, 1.6, 0, -.36, 0, 0),
                "espinilla_der": (0, 0, 0, .52, 0, 0), "espinilla_izq": (0, 0, 0, .52, 0, 0),
                "cana_der": (0, 0, 0, -.16, 0, 0), "cana_izq": (0, 0, 0, -.16, 0, 0)}
    return c


def losas(t, x, y, w, h, z):
    """Cuatro losas encajadas en rueda alrededor de una clave de 5x5, que lleva el sello; por las juntas asoma la magia."""
    a, b = (w - 6) // 2, (h - 5) // 2  # lo que queda a la izquierda y arriba de la clave
    t.caja(x, y, z + 1.25, w, h, 5, "junta").caja(x + a, y + b, z - .75, 5, 5, 3, "clave")
    t.caja(x, y, z, a + 5, b - 1, 3, "piedra").caja(x + a + 6, y, z - .25, w - a - 6, b + 5, 3, "piedra")
    t.caja(x + a, y + b + 6, z - .25, w - a, h - b - 6, 3, "piedra").caja(x, y + b, z, a - 1, h - b, 3, "piedra")


def steinriese():
    """Un dolmen vivo: dos losas en uve, la cabeza hundida entre ellas, el pecho en arco y un brazo enorme."""
    c = Cuerpo("steinriese", True)
    t = c.pieza("torso", (0, 5, 0))
    t.caja(-9, 2, -6, 18, 5, 12, "piedra")
    t.caja(-13, -4, -7, 6, 6, 13, "piedra").caja(-12.5, -11, -6, 6, 7, 12, "piedra")
    t.caja(7, -5, -6.5, 6, 7, 13, "piedra").caja(6.5, -11, -6, 6, 6, 12, "piedra")
    t.caja(-8, -12, 1, 16, 15, 5, "hueco_piedra" if ABIERTO else "piedra")
    c.sello = (11.5, 13, 2) if ABIERTO else (4, 5, 0)
    if not ABIERTO: losas(t, -7, -9, 14, 11, -6)
    t.caja(-11, -16, -5, 22, 6, 11, "piedra")
    t.suelta(-10, -14.5, -6.5, 6, 6, 12, "piedra", (0, 0, -.6))
    t.suelta(4, -14.5, -6.5, 6, 6, 12, "piedra", (0, 0, .6))
    t.caja(-3.5, -16, -7.25, 7, 6, 13, "piedra")
    t.caja(-6, -14, 5.5, 12, 16, 2, "piedra")
    t.hija("sello", (0, -3.25, -2) if ABIERTO else (-.5, -3.5, -6.85))
    # Losas de los hombros
    r = t.hija("losa_der", (-5, -13, 0), (.05, .06, .30))
    r.caja(-23, -17, -9, 19, 5, 18, "losa").caja(-15, -19, -6, 9, 2, 13, "losa")
    l = t.hija("losa_izq", (5, -12, 0), (-.04, -.08, -.38))
    l.caja(5, -16, -7, 15, 5, 14, "losa_rota")
    b = t.hija("cabeza", (0, -12, -5), (.06, 0, 0))
    b.caja(-4.5, -17, -12, 9, 6, 9, "cara_piedra").caja(-3.5, -11.5, -11.5, 7, 2, 7, "piedra")
    b.suelta(-5.5, -19, -13.5, 11, 3, 8, "losa", (.12, 0, .05))
    # Brazo derecho: enorme
    a = t.hija("brazo_der", (-18, -11, 0), (0, 0, .03))
    a.caja(-23.5, -14, -5.5, 10, 10, 11, "piedra").caja(-22.5, -13, -6.5, 8, 8, 13, "piedra")
    m = a.hija("antebrazo_der", (-18.5, -3.5, 0), (-.12, 0, 0))
    m.caja(-21.5, -5, -3, 6, 4, 6, "junta")
    m.caja(-24, -2, -6, 11, 8, 12, "piedra").caja(-23, -1.5, -7, 9, 7, 14, "tallada")
    m.caja(-24.5, 5.5, -7, 12, 6, 13, "piedra")
    for q in range(3):
        m.suelta(-24 + q * 4, 10.5, -7.5, 3, 4, 5, "piedra", (.12, 0, .05 * (1 - q)))
    # Brazo izquierdo: corto, de piedra mas clara; el suyo se perdio con el golpe que partio la losa
    a = t.hija("brazo_izq", (16.5, -9, 0), (0, 0, -.08))
    a.caja(13.5, -12, -3.5, 6, 7, 7, "piedra_clara")
    m = a.hija("antebrazo_izq", (16.5, -4.5, 0), (-.16, 0, 0))
    m.caja(15, -6, -1.5, 3, 3, 3, "junta")
    m.caja(13, -3, -3.5, 7, 6, 7, "piedra_clara").caja(13.5, 3, -4, 6, 3, 8, "piedra_clara")
    m.caja(13.5, 6, -4.5, 2, 2, 3, "piedra_clara").caja(16.5, 6, -4.25, 2, 2, 3, "piedra_clara")
    for n, s in LADOS:
        p = c.pieza(f"pierna_{n}", (s * 6.5, 5, 0), (0, 0, -s * .07))
        p.caja(lado(s, 2.5, 8), 5, -4.5, 8, 9, 9, "piedra")
        e = p.hija(f"espinilla_{n}", (s * 6.5, 14, 0), (0, s * -.08, s * .07))
        e.caja(lado(s, 4, 5), 13, -2.5, 5, 3, 5, "junta")
        e.caja(lado(s, 1.5, 10), 15.5, -5, 10, 6, 10, "piedra")
        e.caja(lado(s, 1, 12), 21, -8, 12, 3, 14, "piedra").caja(lado(s, 2, 9), 19, -7, 9, 2, 11, "piedra")
    # Guijarros que flotan
    for i, (x, y, z, w, h, d, g) in enumerate(((20, -22, -3, 3, 3, 3, (.4, .5, .2)), (22, -16, 4, 2, 2, 2, (.2, .9, .5)),
                                               (-20, -26, 3, 3, 2, 3, (.2, .3, -.3)))):
        t.hija(f"guijarro_{i}", (x + w / 2, y + h / 2, z + d / 2), g).caja(x, y, z, w, h, d, "piedra_clara")
    c.marcas.append(("cara_piedra", "frente", lambda i, j: "luz" if j in (3, 4) and i in (1, 2, 6, 7) else 1 if j < 3 else None))
    espiral = ["#######..", "#.....#..", "#.###.#..", "#.#...#..", "#.#####..", "#........", "########."]
    c.marcas.append(("tallada", "frente", lambda i, j: 0 if espiral[j][i] == "#" else 5 if j and espiral[j - 1][i] == "#" else None))
    # La grieta que cruza la losa izquierda deja ver la luz de dentro
    c.marcas.append(("losa_rota", "frente", lambda i, j: "tenue" if (i, j) in {(6, 0), (7, 1), (7, 2), (8, 3), (8, 4)} else None))
    c.marcas.append(("losa_rota", "arriba", lambda i, j: "tenue" if (i, j) in {(6, 13), (6, 12), (5, 11), (5, 10), (5, 9), (6, 8), (6, 7), (7, 6), (7, 5)} else None))
    # Una veta de cuarzo cruza la cadera y baja por la pierna; otra rodea el antebrazo grande
    c.acentos += [raya((9, 2, -6), (4, 4.5, -6), (1, 5, -6), (-1, 7, -6), hondo=.1, canto=0, piel="veta"),
                  raya((2.5, 6, -4.5), (6, 8.5, -4.5), (7.5, 11, -4.5), (10.5, 13, -4.5), hondo=.1, canto=0, piel="veta"),
                  raya((-24.5, 6, -7), (-20, 8, -7), (-17, 8.5, -7), (-12.5, 11, -7), hondo=.1, canto=0, piel="veta"),
                  raya((-24.5, 6, -7), (-24.5, 8.5, -1), (-24.5, 11, 3), hondo=.1, canto=0, piel="veta")]
    # Grietas: la de la espalda, la del hombro y la del golpe, que siguio por el brazo corto
    c.acentos += [raya((-3, -14, 7.5), (-1, -11, 7.5), (-2, -8, 7.5), (1, -5, 7.5), (0, -2, 7.5)), raya((1, -5, 7.5), (4, -4, 7.5)),
                  raya((-16, -14, -5.5), (-17, -11, -5.5), (-15, -9, -5.5), (-15.5, -7, -5.5)), raya((15, -12, -3.5), (16.5, -9.5, -3.5), (15.5, -7.5, -3.5)),
                  raya((-10, 15.5, -5), (-8, 17.5, -5), (-8.5, 19, -5))]
    # Cantos saltados
    c.acentos += [mella(q, r) for q, r in (((-23, -14, -9), 2.6), ((-4, -16, -9), 1.8), ((-24.5, 11.5, -7), 2.3), ((-12.5, 5.5, -7), 1.8), ((9, 2, -6), 2.2), ((-9, 7, -6), 1.6),
                                           ((13, 21, -8), 2.2), ((-1, 21, -8), 1.7), ((-6, -14, 7.5), 2.4), ((6, 2, 7.5), 2), ((20, -14, -7), 2.2), ((20, 3, -3.5), 1.6), ((-13.5, -14, -5.5), 2))]
    # Liquen: redondeles viejos en las losas, la espalda y el brazo claro
    for q, r in (((-19, -17, 2), 2.2), ((-16, -17, 6), 1.5), ((-21, -14.5, -9), 1.6), ((3, -10, 7.5), 2.1), ((4.5, -7.5, 7.5), 1.2), ((19.5, -8, 0), 1.7), ((17, -.5, -3.5), 1.4), ((-20, -10, 5.5), 1.8)):
        c.acentos += [zona(q, r, .3, "liquen", roto=1), zona(q, r * .45, -1.1, roto=.4)]
    c.ropa = ((0, -7.2, -4.5, 1.35), (0, -16, 7.4, 1.8), (0, -15.5, -5, 1.9))
    c.inerte = {"torso": (0, 5, -2, .30, 0, .05), "cabeza": (0, 1.5, 0, .35, 0, 0), "losa_der": (0, 1, 0, 0, 0, -.16),
                "losa_izq": (0, 1, 0, 0, 0, .2), "brazo_der": (0, 3, 0, -.36, 0, 0), "brazo_izq": (0, 1, 0, -.42, 0, 0),
                "pierna_der": (0, 1.8, 0, -.5, 0, 0), "pierna_izq": (0, 1.8, 0, -.5, 0, 0),
                "espinilla_der": (0, -1, 0, .5, 0, 0), "espinilla_izq": (0, -1, 0, .5, 0, 0)}
    # Los guijarros caen al suelo, junto a los pies
    R, u = matrices(c, c.inerte)["torso"]
    for i, fin in enumerate(((18, 22.4, -9), (22, 23, 3), (-16, 22.9, -14))):
        q = R.T @ (np.array(fin) - u) - np.array(next(p.pivote for p in c.piezas if p.nombre == f"guijarro_{i}"))
        c.inerte[f"guijarro_{i}"] = (*q, 0, 0, 0)
    return c


def eichenriese():
    """Un arbol encorvado que anda: la copa es su joroba, la barba es de musgo y las piernas son raices."""
    c = Cuerpo("eichenriese", True)
    t = c.pieza("torso", (0, 7, 0), (.16, 0, 0))
    t.suelta(-8, 2, -5.5, 16, 7, 12, "eiche", (0, .22, 0))
    t.suelta(-7.5, -5, -5.5, 15, 8, 12, "eiche", (0, -.12, 0))
    t.suelta(-8.5, -12, -6, 17, 8, 13, "eiche", (0, .12, 0))
    t.suelta(-9.5, -17, -6, 19, 6, 14, "eiche", (.12, -.10, 0))
    c.sello = (11, 13, 2) if ABIERTO else (4, 5, 0)
    if ABIERTO:  # hueco de buho: fondo oscuro y un labio de corteza alrededor
        t.caja(-6.5, -8, -7.5, 13, 13, 2, "hueco_roble")
        t.suelta(-9, -7, -10, 3, 11, 5, "eiche", (0, 0, .05))
        t.suelta(6, -6, -9.5, 3, 10, 4, "eiche", (0, 0, .08))
        t.suelta(-6, -10, -10, 12, 3, 4, "eiche", (0, 0, -.05))
        t.suelta(-6, 4, -9.5, 12, 3, 4, "eiche", (0, 0, .06))
        for x, y, g in ((-8, -9.5, .75), (5, -9, -.75), (-8, 2, -.75), (5, 2, .75)):
            t.suelta(x, y, -9.25, 3, 4, 3, "eiche", (0, 0, g))
    else:  # el tronco cerro la herida: dos raices se cruzan por delante, y en el nudo quedo una marca a fuego
        t.caja(-7, -10, -8, 14, 15, 4, "eiche")
        t.suelta(-1.5, -11, -10.25, 3, 18, 4, "eiche", (0, 0, .72))
        t.suelta(-1.5, -10, -9.75, 3, 17, 4, "eiche", (0, 0, -.66))
        t.suelta(-8, 3, -9.5, 15, 3, 4, "eiche", (0, 0, .07))
        t.caja(-3.5, -4, -11, 5, 5, 3, "marca")
    t.hija("sello", (0, -.5, -8) if ABIERTO else (-1, -1.5, -11.1))
    b = t.hija("cabeza", (0, -11, -5), (-.06, 0, 0))
    b.caja(-3.5, -15, -8, 7, 7, 8, "eiche")
    b.caja(-4.5, -17, -15, 9, 8, 8, "cara_roble")
    b.suelta(-5.5, -19, -16, 5, 3, 7, "eiche", (0, 0, .16))
    b.suelta(.5, -19, -16, 5, 3, 7, "eiche", (0, 0, -.16))
    b.suelta(-1, -14, -18, 2, 2, 4, "eiche", (.35, .1, 0))  # nariz de rama
    b.suelta(-7, -22, -11, 2, 6, 2, "eiche", (0, 0, -.45))
    b.suelta(5, -21, -11, 2, 4, 2, "eiche", (0, 0, .5))
    barba = b.hija("barba", (0, -10, -14), (.04, 0, 0))
    barba.caja(-4.5, -10, -14.5, 9, 3, 0, "musgo_roble")
    barba.caja(-6.5, -11, -15, 2, 10, 2, "musgo_roble").caja(4.5, -11, -14.5, 2, 7, 2, "musgo_roble")
    # Copa
    k = t.hija("copa", (0, -13, 5), (-.14, 0, 0))
    k.caja(-12, -24, -6, 24, 11, 20, "hoja_roble")
    k.caja(-8, -27, -3, 15, 6, 14, "hoja_roble")
    k.suelta(-18, -21, -5, 8, 9, 14, "hoja_roble", (0, .15, .1))
    k.suelta(9, -22, -4, 9, 9, 13, "hoja_roble", (0, -.2, -.1))
    k.suelta(-9, -18, 11, 17, 12, 6, "hoja_roble", (.15, 0, 0))
    k.suelta(3, -31, 6, 2, 6, 2, "eiche", (-.25, 0, .4))
    for i, (x, y, z, h) in enumerate(((-14, -13, 6, 12), (13, -14, 7, 15), (-5, -7, 15, 9), (6, -7, 14, 7))):
        k.hija(f"liana_{i}", (x, y, z), (0, .4 * (i - 1.5), 0)).caja(x - 1.5, y, z, 3, h, 0, "musgo_roble")
    # Setas de repisa
    t.caja(-13, -3, -3, 5, 1, 6, "seta").caja(-11.5, -2, -2, 3, 1, 4, "seta_pie")
    t.caja(-12, 1, -1, 4, 1, 5, "seta").caja(-11, 2, 0, 3, 1, 3, "seta_pie")
    for n, s in LADOS:
        a = t.hija(f"brazo_{n}", (s * 12, -11, -2), (-.16, 0, -s * .14))
        a.caja(lado(s, 9, 6), -14, -5, 6, 10, 6, "eiche")
        m = a.hija(f"antebrazo_{n}", (s * 12, -4.5, -2), (-.3, 0, s * .12))
        m.caja(lado(s, 8.5, 7), -5, -5.5, 7, 6, 7, "eiche").caja(lado(s, 9, 6), 1, -5, 6, 4, 6, "eiche")
        for q in range(3):
            m.suelta(lado(s, 8.5 + q * 2.5, 2), 4, -5 + 2 * (q % 2), 2, 6 + (q == 1), 2, "eiche", (-.15, 0, -s * .22 * (q - 1)), (s * (9.5 + q * 2.5), 4, -3))
        if s > 0:  # rama rota con una bellota
            a.suelta(14, -10, -2, 6, 2, 2, "eiche", (0, 0, -.35), (14, -9, -1))
            v = a.hija("bellota", (18.5, -10.5, -1))
            v.caja(18.5, -11, -1.5, 0, 4, 1, "musgo_roble").caja(17, -7, -2.5, 3, 1, 3, "seta_pie").caja(17.5, -6, -2, 2, 3, 2, "seta")
        p = c.pieza(f"pierna_{n}", (s * 6.5, 7, 0), (0, 0, -s * .08))
        p.caja(lado(s, 2.5, 8), 5, -4.5, 8, 8, 9, "eiche")
        e = p.hija(f"espinilla_{n}", (s * 6.5, 13, 0), (0, 0, s * .06))
        e.caja(lado(s, 3.5, 6), 12, -3.5, 6, 8, 6, "eiche")
        for q, (yaw, largo) in enumerate(((.35, 8), (-.45, 6), (2.2, 6), (1.45, 7))):
            x0 = s * 6.5
            raiz = e.hija(f"raiz_{n}_{q}", (x0, 18, -.5), (.42, -s * yaw, 0))
            raiz.caja(x0 - 1.5, 16.5, -.5 - largo, 3, 4, largo, "eiche")
            raiz.suelta(x0 - 1, 18.5, -.5 - largo - 3, 2, 2, 4, "eiche", (-.34, 0, 0), (x0, 19.5, -.5 - largo))
        if s > 0:
            p.caja(9.5, 9, -3, 4, 1, 5, "seta").caja(9.5, 10, -2, 3, 1, 3, "seta_pie")
    ojo = {(1, 3), (2, 3), (1, 4), (2, 4), (6, 3), (7, 3), (6, 4), (7, 4)}
    cerco = {(i + a, j + b) for i, j in ojo for a in (-1, 0, 1) for b in (-1, 0, 1)}
    c.marcas.append(("cara_roble", "frente", lambda i, j: "luz" if (i, j) in ojo else 1 if (i, j) in cerco else None))
    # Nudos y ramas serradas
    c.acentos += [nudo((-4, -3, 6.5), "dorso", 2.6, 3.2), nudo((-12, -8.5, -5), "frente", 1.7, 2.3), nudo((15, -5.5, -2), "lado2", 1.8, 2.4),
                  nudo((-15, -9, -1.5), "lado", 2.6, 2.6, True), nudo((12.5, -2, -5.5), "frente", 2, 1.6), nudo((-6.5, 9, -4.5), "frente", 2, 2.5), nudo((7, 16, 2.5), "dorso", 1.6, 2.2)]
    # Puntas partidas, con la madera a la vista
    c.acentos += [zona(q, 1.3, .6, "madera", roto=.6) for q in ((-6, -22, -10), (6, -21, -10), (4, -31, 7), (0, -13, -18), (20, -9, -1))]
    # Musgo a la sombra, por detras y sobre las raices, y unas hojas que ya amarillean
    c.acentos += [zona(q, r, 0, "musgo_roble", ("eiche",), g, 2.4) for q, r, g in (((-8, 8, 5), 3.6, (1.2, .9, 1)), ((8, -2, 6), 2.8, (1, 1.2, 1)), ((-9.5, 14, -2), 2.3, (1, 1.6, 1)),
                                                                                  ((4, 17, -3.5), 2.2, (1, 1.4, 1)), ((-13, -14, -3), 2.6, (1.4, 1, 1.4)), ((9.5, 6, 3), 2.4, (1, 1.2, 1)))]
    c.acentos += [zona(q, 1.3, -.4, "otono", ("hoja_roble",), roto=1) for q in ((-6, -24, -6), (7, -20, -6), (-3, -27, 2), (12, -18, 1), (-14, -17, -5), (2, -15, 17), (-7, -12, 17), (-12, -20, 6), (4, -24, 10))]
    c.ropa = ((0, -8.4, -7.3, 1.15), (0, -9, 7, 1.7), (0, -17, -5, 1.7))
    c.inerte = {"torso": (0, 5, 0, .36, 0, 0), "cabeza": (0, 2, 1, .35, 0, .12), "barba": (0, 0, 0, -.7, 0, 0),
                "brazo_der": (0, 0, 0, -.5, 0, 0), "brazo_izq": (0, 0, 0, -.4, 0, 0), "copa": (0, 2, -1, .10, 0, 0),
                "pierna_der": (0, 1.2, 0, -.45, 0, 0), "pierna_izq": (0, 1.2, 0, -.55, 0, 0),
                "espinilla_der": (0, -2, 0, .6, 0, 0), "espinilla_izq": (0, -2, 0, .7, 0, 0)}
    return c


def tracht():
    """La ropa. Cada prenda es una pieza suelta alrededor de su pivote; van lejos unas de otras para que no se hagan sombra."""
    c = Cuerpo("tracht", False)
    s = c.pieza("strohhut", (0, 0, 0))  # se apoya en y = 0
    s.caja(-6, -1, -6, 12, 1, 12, "paja").caja(-3.5, -4, -3.5, 7, 3, 7, "paja").caja(-3.5, -2, -3.5, 7, 1, 7, "cinta", .2)
    g = c.pieza("grubenhelm", (100, 0, 0))
    g.caja(95.5, -1, -5, 9, 1, 10, "cobre").caja(96, -4, -4, 8, 3, 8, "cobre").caja(97, -5, -3, 6, 1, 6, "cobre")
    g.caja(98.5, -4, -6, 3, 3, 2, "lampara").caja(99.5, -5.5, -4, 1, 1, 7, "cuero")
    r = c.pieza("rucksack", (200, 0, 0))  # la espalda queda en z = 0
    r.caja(196, 0, 0, 8, 9, 5, "cuero").caja(196, -.5, 0, 8, 4, 5, "solapa", .3).caja(197, 5, 5, 6, 3, 1, "solapa")
    r.caja(195, -4, 1, 10, 3, 3, "manta").caja(199.5, 3, 5, 1, 2, 1, "laton")
    k = c.pieza("schal", (300, 0, 0))
    k.caja(296, -1, -4, 8, 2, 8, "lana").caja(296, 0, -4, 8, 1, 8, "lana", .3)
    k.hija("cola", (303, .5, -4)).caja(302, .5, -5, 2, 6, 1, "lana").caja(302, 6.5, -4.5, 2, 1, 0, "fleco")
    # Remaches y costura del casco, un bollo y el humo de la lampara
    def casco(q, f, P, tono, piel):
        if q.mat != "cobre": return
        x, y, z = P[..., 0] - 100, P[..., 1], P[..., 2]
        if q.h == 1 and q.w == 9 and f.nombre == "arriba":
            m = (np.maximum(abs(x), abs(z) - .5) > 3.9) & (np.floor(x + z) % 3 == 0)
            tono[m] += 1.6
            piel[m] = "cobre"
        if q.h == 3: tono[(y > -2) & (np.floor(x + z) % 3 == 0)] += 1.4
        if q.h == 3: tono[(y < -2) & (y > -3)] -= .5
    c.acentos += [casco, zona((103, -3, -4), 1.3, -.8, roto=.5), zona((100, -5, -2.5), 1.6, -1.4, mats=("cobre", "cuero"), roto=.8),
                  # El ala mordida del sombrero y un remiendo azul; en la mochila, un parche y las esquinas peladas
                  zona((5.5, -1, 5.5), 1.5, -1.6, mats=("paja",), roto=.6), zona((-3.5, -1, 4.5), 1.3, .3, "cinta", ("paja",), roto=0),
                  zona((202.5, 7, 0), 1.7, -.5, "solapa", ("cuero",), roto=.3), zona((198, 6.5, 0), 1.4, .7, mats=("cuero",), roto=.6)]
    c.acentos += [zona(q, 1.3, 1.2, mats=("cuero", "solapa"), roto=.6) for q in ((196, 9, 5), (204, 9, 5), (196, -.5, 5), (204, -.5, 5), (197, 8, 6), (203, 8, 6))]
    c.marcas.append(("cinta", "frente", lambda i, j: 5 if i in (1, 2) else None))
    c.marcas.append(("lampara", "frente", lambda i, j: "luz"))
    return c


CUERPOS = {f.__name__: lambda f=f: separar(f()) for f in (lehmling, silberling, steinriese, eichenriese, tracht)}


# ---------------------------------------------------------------- geometria

def caras(c):
    """Las caras de una caja con el mismo despliegue que ModelPart.Cube. Un plano solo tiene una."""
    x0, y0, z0, x1, y1, z1 = c.x - c.g, c.y - c.g, c.z - c.g, c.x + c.w + c.g, c.y + c.h + c.g, c.z + c.d + c.g
    w, h, d = c.w, c.h, c.d
    dx, dy, dz = [((b - a) / n if n else 0) for a, b, n in ((x0, x1, w), (y0, y1, h), (z0, z1, d))]
    f = [Cara("arriba", (x0, y0, z1), (dx, 0, 0), (0, 0, -dz), (0, -1, 0), w, d, d, 0),
         Cara("abajo", (x0, y1, z1), (dx, 0, 0), (0, 0, -dz), (0, 1, 0), w, d, d + w, 0),
         Cara("lado", (x0, y0, z1), (0, 0, -dz), (0, dy, 0), (-1, 0, 0), d, h, 0, d),
         Cara("frente", (x0, y0, z0), (dx, 0, 0), (0, dy, 0), (0, 0, -1), w, h, d, d),
         Cara("lado2", (x1, y0, z0), (0, 0, dz), (0, dy, 0), (1, 0, 0), d, h, d + w, d),
         Cara("dorso", (x1, y0, z1), (-dx, 0, 0), (0, dy, 0), (0, 0, 1), w, h, 2 * d + w, d)]
    if not d: return [f[3]]
    if not w: return [f[2]]
    if not h: return [f[0]]
    return f


def tam(c):
    """Ancho y alto del despliegue de una caja en la textura."""
    if not c.d: return c.w, c.h
    if not c.w: return c.d, c.d + c.h
    return 2 * (c.w + c.d), c.d + c.h


def empaquetar(cajas, ancho, alto):
    x = y = fila = 0
    sitios = {}
    for i, c in sorted(enumerate(cajas), key=lambda t: (-tam(t[1])[1], -tam(t[1])[0])):
        w, h = tam(c)
        if x + w > ancho: x, y, fila = 0, y + fila, 0
        assert y + h <= alto, "no cabe la textura"
        sitios[i] = (x, y)
        x, fila = x + w, max(fila, h)
    return sitios


def giro(rx, ry, rz):
    """Rz * Ry * Rx, como Quaternionf.rotationZYX."""
    (a, b), (d, e), (f, g) = [(math.cos(v), math.sin(v)) for v in (rx, ry, rz)]
    return np.array([[f, -g, 0], [g, f, 0], [0, 0, 1]]) @ np.array([[d, 0, e], [0, 1, 0], [-e, 0, d]]) @ np.array([[1, 0, 0], [0, a, -b], [0, b, a]])


def matrices(cuerpo, postura=None):
    """Por pieza, (R, t) que lleva de coordenadas absolutas sin girar a su sitio real."""
    postura, r = postura or {}, {}
    for p in cuerpo.piezas:
        q = postura.get(p.nombre, (0,) * 6)
        R = giro(*(a + b for a, b in zip(p.giro, q[3:])))
        piv = np.array(p.pivote, float)
        base = p.padre.pivote if p.padre else (0, 0, 0)
        PR, pt = r[p.padre.nombre] if p.padre else (np.eye(3), np.zeros(3))
        # punto del padre (sin girar) donde cae el pivote, mas el desplazamiento de la postura
        t = PR @ (piv + np.array(q[:3], float)) + pt - PR @ R @ piv
        r[p.nombre] = (PR @ R, t)
    return r


def choques(cuerpo):
    """Pares de cajas con caras en el mismo plano, mirando al mismo lado y a la vista: parpadearian."""
    M, todas, pares = matrices(cuerpo), cuerpo.cajas(), set()

    def dentro(P, p, c, aire):
        q = (P - M[p.nombre][1]) @ M[p.nombre][0]
        return np.all((q > np.array([c.x, c.y, c.z]) - c.g - aire) & (q < np.array([c.x + c.w, c.y + c.h, c.z + c.d]) + c.g + aire), 1)

    L = []
    for n, (p, c) in enumerate(todas):
        R, t = M[p.nombre]
        for f in caras(c):
            P, N = rejilla(f).reshape(-1, 3) @ R.T + t, R @ np.array(f.n, float)
            L.append((n, P, N, N @ P[0]))
    for a, (n, P, N, k) in enumerate(L):
        for m, _, N2, k2 in L[a + 1:]:
            if m == n or abs(k - k2) > .02 or N @ N2 < .9999: continue
            Q = P[dentro(P, *todas[m], .04)] + N * .1
            if len(Q) and not np.all(np.any([dentro(Q, *t, 0) for t in todas if t[1].w and t[1].h and t[1].d], 0)):
                pares.add((n, m))
    return pares


def separar(cuerpo):
    """Engorda una pizca las cajas que choquen con otra anterior, hasta que no quede ninguna cara compartida."""
    for _ in range(12):
        pares = choques(cuerpo)
        if not pares: return cuerpo
        for m in {b for _, b in pares}:
            for p in cuerpo.piezas:
                if m < len(p.cajas):
                    c = p.cajas[m]
                    p.cajas[m] = c._replace(g=round(c.g + .03, 3)) if c.w and c.d else c._replace(x=c.x - (not c.w) * .03, z=c.z - (not c.d) * .03)
                    break
                m -= len(p.cajas)
    raise AssertionError(f"{cuerpo.nombre}: caras que se pisan {pares}")


# ---------------------------------------------------------------- pintura

RAMPAS = {  # cinco tonos cercanos, o siete, de la sombra a la luz; las sombras tiran a frio y las luces a calido
    "barro": "6E4034 8A5240 A2624A B97555 C68360 D49872 E2AE8B",
    "engobe": "957556 B39271 C9AB86 D9BF9A E4CDAC EEDDC0 F8F0DB",
    "hueco": "14111C 1A1624 211C2C 282335 30293E",
    "hueco_plata": "2B3450 333D5B 3B4666 445072 4E5B7E",
    "plata": "7685A0 94A1B8 AFBBCD C6D1DF D7E0EB E8EEF5 F9FCFF",
    "corteza": "515D79 66738F 7C8AA5 92A0B8 A5B2C7 B9C5D5 CFD9E6",
    "pezuna": "2E3850 38445E 45526E 53617D 62718E",
    "hoja_celeste": "438BB3 5AA6CC 78BDDE 94CFEC AEDFF7 C9EBFB E2F6FE",
    "piedra": "4C5059 5F636B 73787F 878C90 969B9C A8ACAA BBBDB8",
    "piedra_clara": "63666B 777A7D 8D9091 A2A4A1 B0B2AD BFC0B9 CFCFC6",
    "musgo": "465932 566B3B 657B45 748A4F 829857 91A663 A3B577",
    "junta": "22242C 292C35 31343E 393D47 424650",
    "roble": "573D2A 6B4C33 7F5C3D 8D6946 9C7751",
    "hoja_roble": "285528 34662F 417C38 508E42 60A04C 74B158 8AC46A",
    "musgo_roble": "4A632E 5C7836 6F8C3F 819E49 92AE54 A3BD62 B6CC79",
    "seta": "935324 B0682F C77F3C D8954F E4A964 EFC488 F7D9AA",
    "seta_pie": "9C8163 B59B7C C7AF90 D6C2A5 E2D2B9 ECE0CC F6EEDD",
    "eiche": "443022 573D2A 6B4C33 7F5C3D 8D6946 9C7751 AE8A62",
    "madera": "7A5230 966A40 B08353 C79C69 D9B482 E7C99B F1DBB5",  # la de dentro, en los cortes
    "humo": "563529 6E4433 865542 9C6750 AF7A60 C28F74 D5A88E",  # barro tiznado por el horno
    "verdin": "667B8A 7A929D 8FA9B0 A5BDC1 B9CFD0 CDDEDD DFEBE9",
    "pizarra": "2B2D38 393C48 484B58 565A67 656975 767A85 8B8F98",
    "hierro": "5B616B 757C86 8F969E A8AEB4 C0C5C9 D6DADC EBEDEE",
    "cristal": "3E7F94 5299AC 6AB2C2 87C8D3 A6DAE1 C6EAEC E6F8F7",
    "patina": "3A6A62 4B7F74 5E9486 74A898 8CBBAA A5CDBD C0DFD1",  # verdin de cobre
    "liquen": "7D8268 92977A A6AA8B B8BC9D C9CCB0 D8DAC3 E6E7D6",
    "veta": "8A8C8E 9D9F9F AFB1AF C0C2BE CFD0CB DCDDD8 E8E9E4",  # cuarzo en la piedra
    "otono": "5F6B25 7D7A2A 9A8A30 B49A38 C9AA45 D8BB5C E4CC7C",
    "tinta": "8C8F9C B4B7C2 D2D4DC E8E9EE FAFAFC",
    "papel": "A9AFC4 C9CDDB E2E4EC F2F3F7 FEFEFF",
    "canto": "8E95AD AAB0C4 C3C8D7 D8DBE6 E9EBF1",
    "fieltro": "3A4058 474E69 555D7A 656D8A 767E9A",
    "paja": "9E7730 B98F3E CDA54C DDB95F E9CB78 F3DC98 FAEBBB",
    "cinta": "214C73 2A5F8C 33719F 3C83B2 4F96C2 68AAD0 86BFDE",
    "cobre": "733C2B 8E4E36 A65F40 BF724E D0875F DF9E77 ECB694",
    "cuero": "472D1F 5A3B28 6D4932 80583C 926849 A47A58 B88E6C",
    "solapa": "5B3B26 6F4A2F 84593A 996A47 AB7C57 BC8E69 CCA181",
    "manta": "345C75 3F6E8A 4B7F9C 5A91AE 70A5BF 8ABACF A5CFE0",
    "laton": "A8863A BF9C48 D4B25A E3C675 F0DA96",
    "lana": "AAB0BA BFC4CC D0D4DB E0E3E8 EDEFF2 F8F9FA FFFFFF"}
RAMPAS = {k: [tuple(int(h[i:i + 2], 16) for i in (0, 2, 4)) for h in v.split()] for k, v in RAMPAS.items()}
RAMPA_DE = {"renglon": "papel", "rostro": "papel", "panza": "barro", "costado": "barro", "mascara": "plata", "hueco_lehm": "hueco", "hueco_piedra": "junta",
            "hueco_roble": "hueco", "barriga": "barro", "cuno": "engobe", "hebilla": "plata", "clave": "piedra_clara", "marca": "madera", "trenza": "plata", "grapa": "hierro", "chapa": "hierro", "cara_pizarra": "pizarra", "bozal": "hierro", "fleje": "hierro", "hombrera": "hierro", "mena": "pizarra", "labio": "barro", "losa": "piedra", "losa_rota": "piedra", "cara_piedra": "piedra", "tallada": "piedra", "cara_roble": "eiche", "lampara": "laton", "fleco": "lana"}
SELLADAS = ("cuno", "hebilla", "clave", "marca", "chapa")
LUZ = {"arriba": .85, "abajo": -1, "lado": .15, "frente": 0, "lado2": -.3, "dorso": -.2}


def azar(*n):
    """Numero fijo de 0 a 1 para unos enteros (arrays o no)."""
    h = np.uint32(2166136261)
    with np.errstate(over="ignore"):
        for v in n:
            h = (h ^ np.asarray(v, np.int64).astype(np.uint32)) * np.uint32(16777619)
            h = h ^ (h >> np.uint32(13))
        h = h * np.uint32(1274126177)
        return ((h ^ (h >> np.uint32(16))) & np.uint32(0xFFFF)) / 65535


def ondas(p, escala, semilla):
    """Ruido suave en 3D: manchas del tamano de la escala."""
    q = p / escala + 100
    i = np.floor(q).astype(int)
    f = q - i
    f = f * f * (3 - 2 * f)
    s = 0
    for a in (0, 1):
        for b in (0, 1):
            for c in (0, 1):
                peso = np.abs(1 - a - f[..., 0]) * np.abs(1 - b - f[..., 1]) * np.abs(1 - c - f[..., 2])
                s = s + peso * azar(i[..., 0] + a, i[..., 1] + b, i[..., 2] + c, semilla)
    return s


def rejilla(f):
    """Centro de cada pixel de una cara, en coordenadas sin girar."""
    i, j = np.meshgrid(np.arange(f.w) + .5, np.arange(f.h) + .5)
    return np.array(f.o) + i[..., None] * np.array(f.u) + j[..., None] * np.array(f.v)


def contacto(cuerpo):
    """Sombra de contacto: por cara, cuanto cielo ve cada pixel (de 0 a 1), con las cajas en la postura despierta."""
    M = matrices(cuerpo)
    todas = cuerpo.cajas()
    alcance = 11. if cuerpo.coloso else 6.
    k = 28
    a, z = np.arange(k) * 2.399963, np.sqrt((np.arange(k) + .5) / k)
    dirs = np.stack([z * np.cos(a), z * np.sin(a), np.sqrt(1 - z * z)], 1)  # hemisferio, mas denso hacia la normal
    solidas = [(M[p.nombre], c) for p, c in todas if c.w and c.h and c.d]
    sal = {}
    for n, (p, c) in enumerate(todas):
        R, t = M[p.nombre]
        for f in caras(c):
            P = (rejilla(f) @ R.T + t + (R @ np.array(f.n)) * .15).reshape(-1, 3)
            u = np.array(f.u) / np.linalg.norm(f.u)
            v = np.array(f.v) / np.linalg.norm(f.v)
            D = dirs @ np.stack([R @ u, R @ v, R @ np.array(f.n, float)])
            cerca = np.full((len(P), k), alcance)
            for (R2, t2), c2 in solidas:
                if c2 is c: continue
                lo, hi = np.array([c2.x, c2.y, c2.z]) - c2.g, np.array([c2.x + c2.w, c2.y + c2.h, c2.z + c2.d]) + c2.g
                cen = R2 @ ((lo + hi) / 2) + t2
                if np.min(np.linalg.norm(P - cen, axis=1)) > alcance + np.linalg.norm(hi - lo) / 2: continue
                o, d = (P - t2) @ R2, D @ R2
                with np.errstate(divide="ignore", invalid="ignore"):
                    a0 = (lo - o)[:, None, :] / d[None]
                    a1 = (hi - o)[:, None, :] / d[None]
                ent, sal_ = np.minimum(a0, a1).max(2), np.maximum(a0, a1).min(2)
                cerca = np.where((sal_ > np.maximum(ent, 0)), np.minimum(cerca, np.maximum(ent, 0)), cerca)
            ao = (cerca / alcance).mean(1).reshape(f.h, f.w)
            q = np.pad(ao, 1, mode="edge")  # suavizado: que no moteen
            sal[n, f.nombre] = sum(q[1 + a:1 + a + f.h, 1 + b:1 + b + f.w] for a in (-1, 0, 1) for b in (-1, 0, 1)) / 9
    return sal


def material(c, f, P, n, ao, piel):
    """Lo propio de cada material: cuanto sube o baja el tono y donde es transparente. En `piel` apunta que pixeles
    llevan otra rampa (musgo, verdin...)."""
    x, y, z = P[..., 0], P[..., 1], P[..., 2]
    base = RAMPA_DE.get(c.mat, c.mat)
    hueco = np.zeros(x.shape, bool)
    i, j = np.meshgrid(np.arange(f.w), np.arange(f.h))
    plana = f.nombre in ("arriba", "abajo")
    if c.mat in SELLADAS:  # la placa del sello: fondo hundido, para que el trazo se lea, y las esquinas del borde
        if f.nombre != "frente": return np.full(x.shape, .4), hueco
        esquina = ((i == 0) | (i == f.w - 1)) & ((j == 0) | (j == f.h - 1))
        return np.where(esquina, 1.2, -2.6), hueco
    if c.mat == "trenza":  # tiras de dos pixeles que pasan por encima y por debajo
        a, b = np.floor((x if abs(f.n[0]) < .5 else z) + 20).astype(int), np.floor((z if plana else y) + 20).astype(int)
        echada = (a // 2 + b // 2) % 2 == 0
        piel[~echada] = "corteza"
        return np.where(echada, np.where(b % 2, -.35, .6), np.where(a % 2, -.6, .5)), hueco
    if base in ("barro", "engobe"):
        if min(c.w, c.d) < 6:  # lo modelado a mano: hundidos anchos de apretar
            return np.where(ondas(P, 2.6, 61) > .56, -.5, .12), hueco
        r = np.hypot(x, z) if plana else y + ondas(P, 5, 62) * 1.6  # surcos del torno, un poco torcidos
        t = np.floor(r) % 4
        return .15 * np.sin(y * 1.25 + .5) + np.where(t == 0, -.85, np.where(t == 1, .5, 0)), hueco
    if base.startswith("piedra"):  # tres planos por cara, partidos en diagonal, y el canto comido
        a = azar(n, 5) * .9 + .35
        d = (i + .5) / f.w * (a - .1) + (j + .5) / f.h - .42 - .35 * azar(n, 9)
        t = np.where(d < 0, .45, np.where(d < .55, -.12, -.7))
        if min(f.w, f.h) >= 5:
            borde = np.minimum(np.minimum(i, f.w - 1 - i), np.minimum(j, f.h - 1 - j))
            t = t + np.where((borde == 0) & (ondas(P, 3, 41) > .55), .75, 0)
        return t, hueco
    if base in ("plata", "corteza"):  # corteza de plata: surcos cortos a lo largo, nudos en las varas y verdin en las juntas
        largo = max((c.w, 0), (c.h, 1), (c.d, 2))[1]
        l = P[..., largo] + azar(n, 4) * 5
        eje = [abs(f.u[largo]) > .5, abs(f.v[largo]) > .5]
        k, ancho = (j, f.h) if eje[0] else (i, f.w)
        piel[(ao < .62) & (ondas(P, 2.8, 51) > .52)] = "verdin"
        if not any(eje): return np.full(x.shape, .5), hueco
        if ancho == 1: return np.where(l % 5 < 1, -.5, np.where(l % 5 < 2, .45, .1)), hueco
        surco = (l + azar(k, n, 6) * 6) % 6 < (2 if base == "plata" else 3)
        return np.where(k < ancho * .45, .45, -.05) - surco * (k > 0) * (.7 if base == "plata" else 1.1), hueco
    if base == "eiche":
        largo = "y" if c.w >= 12 and c.h >= 6 else max((c.w, "x"), (c.h, "y"), (c.d, "z"), key=lambda t: t[0] * (1.4 if t[1] == "y" else 1))[1]
        u, l, q = {"y": (x + z * .9 + y * .2, y, (1, .3, 1)), "x": (y + z + x * .1, x, (.3, 1, 1)), "z": (x + y + z * .1, z, (1, 1, .3))}[largo]
        if min(f.w, f.h) < 5:  # las ramas finas, solo la veta
            return np.where((u + ondas(P * q, 2.5, 17) * 2) % 3 < 1, -.6, .2), hueco
        u = u + (ondas(P * q, 3, 17) - .5) * 4  # placas de corteza: grieta honda, labio claro, y cortadas a trechos
        k = np.floor(u / 4)
        t, corte = u % 4, (l + azar(k, 7) * 9) % 9
        return np.where(t < 1, np.where(corte < 2.5, -.2, -1.45), np.where(corte < 1, -.95, np.where(t < 2, .6, .05))), hueco
    if base == "roble":  # surcos anchos y largos que se retuercen con el tronco
        if plana and c.h >= max(c.w, c.d) * .5:
            return np.zeros(x.shape), hueco
        largo = max((c.w, "x"), (c.h, "y"), (c.d, "z"), key=lambda t: t[0] * (1.4 if t[1] == "y" else 1))[1]
        s = {"y": x + z * .9 + y * .28, "x": y + z + x * .1, "z": x + y + z * .1}[largo] / 5 + azar(n, 3)
        s = s - np.floor(s)
        if min(f.w, f.h) < 5: return np.where(s < .5, .2, -.1), hueco  # las ramas finas van limpias
        return np.where(s < .2, -.9, .1), hueco
    if base.startswith("hoja") or base == "musgo_roble":  # ramilletes, con el borde mordido
        e = 2.6 if base == "hoja_celeste" else 3.6
        Q = P + n * 3.1
        r = ondas(Q, e, 11)
        if not (c.w and c.h and c.d):  # cuelga en mechones que acaban en punta
            punta = 3 if base == "musgo_roble" else 4
            corta = np.floor(azar(i // punta, n, 1) * f.h * .4) + np.array([1, 0, 1, 2])[i % punta]
            hueco = j >= f.h - corta
        elif not plana:
            hueco = j >= f.h - np.floor(azar((i + 1) // 2, n, f.tx, 1) * (3 if base == "hoja_roble" else 4))
        elif f.nombre == "abajo":
            hueco = np.ones(x.shape, bool)
        if base == "hoja_celeste":  # hojas en teja, con su nervio y su punta en sombra
            teja = np.array([[-.3, .1, -.3, -.8], [.3, .9, -.1, -.6], [-.7, .6, -.5, -.9]])
            return (r - .5) * 1.2 + teja[j % 3, (i + j // 3 * 2) % 4] * 1.35 + .3, hueco
        if base == "musgo_roble":  # hebras
            return (r - .5) * 2.4 + np.where((i + np.floor(r * 3)) % 3 == 0, -.6, .2), hueco
        lomo = r - ondas(Q + np.array([-.8, -1.1, -.6]), e, 11)  # cada ramillete, claro por arriba y oscuro por debajo
        return (r - .5) * 2.4 + lomo * 5, hueco
    if base == "seta":  # bandas de crecer por arriba, laminas por abajo
        return (np.floor(x) % 2 * .8 - .3 if f.nombre == "arriba" else np.floor(z) % 2 * -.8 if f.nombre == "abajo" else np.full(x.shape, .9)), hueco
    if base == "paja":  # trenza en aros, cada uno al reves que el anterior
        r = np.floor(np.maximum(abs(x), abs(z)) + y)
        s = np.floor(np.where(abs(x) > abs(z), z, x)) * np.where(r % 2, 1, -1) + r
        return np.choose((s % 3).astype(int), [-.65, .1, .5]), hueco
    if base == "pizarra":  # hojas de dos o tres pixeles, cada una con su tono, que se parten a trechos
        capa = np.floor((z if plana else y + (x + z) * .12) / 2.3 + ondas(P, 6, 91) * .9)
        a = azar(capa, n, 92)
        corte = (np.floor(x + z) + (a * 9).astype(int)) % 9 == 0
        if c.mat == "mena": piel[ondas(P, 1.4, 93) > .5] = ("cobre", "laton", "cristal")[n % 3]
        return np.where(a < .3, -.5, np.where(a > .72, .65, .1)) - corte * (min(f.w, f.h) >= 5) * .9, hueco
    if base == "hierro":  # chapa con el canto gastado y un remache en cada esquina
        t = np.where((j == 0) & (not plana), .8, 0) - np.where((j == f.h - 1) & (f.h > 2), .7, 0)
        if min(f.w, f.h) >= 4:
            t = t + np.where(((i == 1) | (i == f.w - 2)) & ((j == 1) | (j == f.h - 2)), 1.5, 0) - np.where(((i == 1) | (i == f.w - 2)) & ((j == 2) | (j == f.h - 1)), .7, 0)
        return t, hueco
    if base == "cobre":  # martillado suave, y verdin donde se junta el agua
        piel[(ao < .75) & (ondas(P, 2, 71) > .6)] = "patina"
        return np.where(ondas(P, 1.7, 72) > .55, .4, -.15), hueco
    if base == "manta":  # rayas tejidas, y el rollo por los lados
        if f.nombre.startswith("lado"): return np.array([[.6, .6, .2], [-.8, -1.2, .2], [.2, .2, -.4]]), hueco
        return np.choose((np.floor(x) % 5).astype(int), [-.9, .1, .1, 1.3, .1]), hueco
    if base == "lana":  # punto grueso, en espiga
        return np.where((np.floor(y) + abs(np.floor(x + z) % 4 - 2)) % 3 == 0, -.75, .2), hueco
    if base in ("cuero", "solapa") and min(f.w, f.h) >= 3:  # pespunte a un pixel del borde
        borde = np.minimum(np.minimum(i, f.w - 1 - i), np.minimum(j, f.h - 1 - j))
        hilo = (borde == 1) if min(f.w, f.h) >= 5 else (j == f.h - 2)
        return np.where(hilo & ((i + j) % 2 == 0), .6, np.where(ondas(P, 3, 81) > .56, -.45, .1)), hueco
    return np.zeros(x.shape), hueco


# Acentos a mano. Se dan en coordenadas del modelo sin girar, asi que doblan solos la esquina de una caja.

def zona(en, r, sube=0, piel=None, mats=None, forma=(1, 1, 1), roto=1.6):
    """Mancha de borde roto alrededor de un punto; puede cambiar de rampa."""
    def pon(c, f, P, tono, capa):
        if mats and c.mat not in mats: return
        m = np.linalg.norm((P - en) / forma, axis=-1) + (ondas(P, 1.7, 31) - .5) * roto < r
        tono[m] += sube
        if piel: capa[m] = piel
    return pon


def mella(en, r=1.6, piel=None):
    """Canto saltado: el corte, claro y reciente, y debajo una linea de sombra."""
    def pon(c, f, P, tono, capa):
        q = np.linalg.norm(P - en, axis=-1) + (ondas(P, 1.3, 33) - .5) * .8
        tono[q < r] = np.maximum(tono[q < r], 3.4) + 1.1
        if piel: capa[q < r] = piel
        tono[(q >= r) & (q < r + 1) & ((P[..., 1] > en[1]) | (abs(f.n[1]) == 1))] -= 1
    return pon


def raya(*puntos, hondo=-1.9, canto=.9, piel=None, cara=None, mats=None):
    """Una grieta que sigue unos puntos, con el labio de abajo claro. Con `piel`, una veta. Con `cara` (frente), a cualquier fondo."""
    def pon(c, f, P, tono, capa):
        if cara and f.nombre != cara or mats and c.mat not in mats: return
        if cara: P = P * [1, 1, 0]
        q = np.full(P.shape[:-1], 99.)
        for a, b in zip(puntos, puntos[1:]):
            a, b = np.array(a, float), np.array(b, float)
            t = np.clip((P - a) @ (b - a) / ((b - a) @ (b - a)), 0, 1)
            q = np.minimum(q, np.linalg.norm(P - a - t[..., None] * (b - a), axis=-1))
        m = q < .62
        labio = np.roll(m, 1, 0) & ~m
        labio[0] = False
        tono[m] += hondo
        tono[labio] += canto
        if piel: capa[m] = piel
    return pon


def nudo(en, cara, rx, ry, corte=False):
    """Un nudo en la corteza o, con corte, una rama serrada que ensena los anillos."""
    def pon(c, f, P, tono, capa):
        D = P - en
        if f.nombre != cara or np.abs(D @ np.array(f.n)).max() > .9: return
        q = np.hypot(D @ np.array(f.u) / rx, D @ np.array(f.v) / ry)
        if corte:
            tono[q < 1] = np.where(np.floor(q * max(rx, ry)) % 2 == 0, 2.2, 4.2)[q < 1]
            capa[q < 1] = "madera"
            tono[(q >= 1) & (q < 1 + 1.2 / max(rx, ry))] = .5
            return
        else:
            tono[q < 1] = np.where(q < .4, .2, np.where(q < .75, 3.8, 1.4))[q < 1]
        labio = (q >= 1) & (q < 1 + 1 / max(rx, ry))
        tono[labio] = np.where(D[labio] @ np.array(f.v) + D[labio] @ np.array(f.u) < 0, 4.6, 1.5)
    return pon


def pintar(cuerpo, sitios, ancho, alto):
    """(textura, brillo): el brillo va en blanco, y al dibujarlo toma el color del elemento."""
    img, bri = np.zeros((alto, ancho, 4), np.uint8), np.zeros((alto, ancho, 4), np.uint8)
    ao = contacto(cuerpo)
    for n, (p, c) in enumerate(cuerpo.cajas()):
        base = RAMPA_DE.get(c.mat, c.mat)
        ramp = np.array(RAMPAS[base])
        medio = len(ramp) / 2 - .05
        for f in caras(c):
            P = rejilla(f)
            sombra = np.clip((ao[n, f.nombre] - .72) * 2.6, -1.6, .35)
            piel = np.full((f.h, f.w), base, object)
            delta, hueco = material(c, f, P, n, ao[n, f.nombre], piel)
            tono = medio + LUZ[f.nombre] * .8 + sombra + delta
            if f.nombre not in ("arriba", "abajo") and f.h >= 5 and f.w >= 5 and base not in ("hueco", "junta") and "hoja" not in base:
                tono[0] += .55  # arista de arriba
            if base.startswith("piedra"): musgo(c, f, P, tono, piel, ao[n, f.nombre])
            for pon in cuerpo.acentos: pon(c, f, P, tono, piel)
            col = np.zeros((f.h, f.w, 3), int)
            for k in set(piel.flat):
                r = np.array(RAMPAS[k])
                m = piel == k
                col[m] = r[np.clip(np.floor(tono), 0, len(r) - 1).astype(int)][m]
            luz = np.full((f.h, f.w), .3 if c.mat == "junta" else 0.)  # la magia que une las piedras
            for mat, cara, fn in cuerpo.marcas:
                if mat == c.mat and cara == f.nombre:
                    for j in range(f.h):
                        for i in range(f.w):
                            m = fn(i, j)
                            if m is None: continue
                            if m == "luz": luz[j, i], col[j, i] = 1, RAMPAS["hueco"][0]
                            elif m == "tenue": luz[j, i], col[j, i] = .5, RAMPAS["junta"][0]
                            elif isinstance(m, tuple): col[j, i] = m
                            else: col[j, i] = ramp[m]
            u, v = sitios[n][0] + f.tx, sitios[n][1] + f.ty
            img[v:v + f.h, u:u + f.w, :3] = col
            img[v:v + f.h, u:u + f.w, 3] = np.where(hueco, 0, 255)
            bri[v:v + f.h, u:u + f.w] = np.stack([np.full(luz.shape, 255)] * 3 + [luz * 255], 2)
    bri[bri[..., 3] == 0] = 0
    return Image.fromarray(img, "RGBA"), Image.fromarray(bri, "RGBA")


def musgo(c, f, P, tono, piel, ao):
    """Musgo en manchas sobre las losas, que gotea por el canto, y en los rincones de las repisas."""
    m = ondas(P + 7, 5, 21)
    j = np.arange(f.h)[:, None]
    if c.mat in ("losa", "losa_rota"):
        mus = (m > .47) if f.nombre == "arriba" else (f.nombre != "abajo") & (j < (m - .5) * 9)
    else:
        mus = (f.nombre == "arriba") & (m + (.8 - ao) * .5 > .6)
    if not np.any(mus): return
    pie = np.roll(mus, 1, 0) & ~mus  # sombra al pie de cada mata
    pie[0] = False
    tono[pie] -= .8
    tono[mus] += ((ondas(P, 2.2, 3) - .5) * 2.6)[mus] + .2
    piel[mus] = "musgo"


# ---------------------------------------------------------------- Java

def num(x):
    return f"{round(float(x), 3):g}F"


def datos(todos):
    """Lo que el dibujo necesita saber de cada cuerpo: el sello y donde cae la ropa."""
    con = [(n, c) for n, (c, _, _) in todos.items() if c.ropa]
    caso = lambda n, v: f'            case "{n}" -> {v};'
    return ["", "    /** Medio lado del sello en bloques, pixeles de su trazo y fila de siegel.png. */", "    static float[] sello(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, f"new float[] {{{num(c.sello[0] / 32)}, {c.sello[1]}, {c.sello[2] * 16}}}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }", "",
            "    /** x, y, z desde el pivote de la pieza, y escala: sombrero (cabeza), mochila y bufanda (torso). */", "    static float[][] ropa(String cuerpo) {", "        return switch (cuerpo) {",
            *(caso(n, "new float[][] {" + ", ".join("{" + ", ".join(num(v) for v in q) + "}" for q in c.ropa) + "}") for n, c in con),
            "            default -> throw new IllegalArgumentException(cuerpo);", "        };", "    }"]


def metodos(todos):
    """Un metodo LayerDefinition por cuerpo."""
    s = []
    for nombre, (cuerpo, sitios, medida) in todos.items():
        s += ["", f"    static LayerDefinition {nombre}() {{", "        MeshDefinition malla = new MeshDefinition();",
              "        PartDefinition raiz = malla.getRoot();"]
        i = 0
        for p in cuerpo.piezas:
            hijas = any(q.padre is p for q in cuerpo.piezas)
            s.append(f"        {f'PartDefinition {p.nombre} = ' if hijas else ''}{p.padre.nombre if p.padre else 'raiz'}"
                     f".addOrReplaceChild(\"{p.nombre}\", CubeListBuilder.create()")
            for c in p.cajas:
                (u, v), en = sitios[i], [a - b for a, b in zip((c.x, c.y, c.z), p.pivote)]
                i += 1
                # Un plano solo lleva una cara: el render no descarta el dorso, y con dos parpadearia
                extra = (", Set.of(Direction.NORTH)" if not c.d else ", Set.of(Direction.WEST)" if not c.w else
                         f", new CubeDeformation({num(c.g)})" if c.g else "")
                s.append(f"            .texOffs({u}, {v}).addBox({', '.join(num(a) for a in (*en, c.w, c.h, c.d))}{extra})")
            en = [a - b for a, b in zip(p.pivote, p.padre.pivote if p.padre else (0, 0, 0))]
            pose = f"offsetAndRotation({', '.join(num(a) for a in (*en, *p.giro))})" if any(p.giro) else f"offset({', '.join(num(a) for a in en)})"
            s.append(f"            , PartPose.{pose});")
        s += [f"        return LayerDefinition.create(malla, {medida[0]}, {medida[1]});", "    }"]
    return s
