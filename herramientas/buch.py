"""Recursos del Reisebuch: textos, textura del libro, pergamino, receta y etiqueta de ateliers."""
import random, re
from base import *

# id: (titulo es, titulo en, pista es, pista en, texto es, texto en)
T = {}


def t(id, *v):
    assert id not in T and len(v) == 6, id
    T[id] = v


t("start", "Cuaderno de viaje", "Travel notebook",
  "Este cuaderno espera a quien lo abra.", "This notebook is waiting for its reader.",
  "Aquí anoto todo lo que voy descubriendo; cada hallazgo abre una página. Para empezar: busca el árbol de plata, uno solo y gigantesco en el corazón de cada Silberhain, destila su tronco en un Dekanter y llena un tintero. Con la Feder, esa tinta y papel se dibujan los sellos. Las páginas cerradas guardan una pista.",
  "I write down everything I find here, and each discovery opens a page. To begin: find the silver tree, a single giant at the heart of each Silberhain, distil its log in a Dekanter and fill an inkwell. With the Feder, that ink and some paper you can draw sigils. Closed pages keep a hint.")
t("silberhain", "Silberhain", "Silberhain",
  "Dicen que hay un bosque donde hasta la hierba es celeste.", "They say there is a forest where even the grass is pale blue.",
  "Un bosque de suelo cian pastel y hojas celestes, cian y azul eléctrico. En su corazón se alza un único árbol de plata, gigantesco; a su alrededor crecen grandes robles y robles corrientes. En superficie asoman cristales y a veces hay un atelier cerca.",
  "A forest with pastel cyan ground and leaves in sky blue, cyan and electric blue. At its heart stands a single, gigantic silver tree; giant oaks and ordinary oaks grow around it. Crystals show on the surface and sometimes an atelier stands nearby.")
t("silberbaum", "Árbol de plata", "Silver tree",
  "Uno solo, gigantesco, en el corazón de cada Silberhain.", "Only one, gigantic, at the heart of each Silberhain.",
  "Un gigante de tronco claro y copa celeste que da un poco de luz; hay uno por cada Silberhain y no se puede volver a plantar. Su tronco decantado es la base de toda la tinta: conviene no malgastarlo.",
  "A giant with a pale trunk and a sky blue crown that gives off a little light; there is one in each Silberhain and it cannot be planted again. Its distilled log is the base of all ink: better not waste it.")
t("atelier", "Atelier", "Atelier",
  "Alguien dibujaba en torres de piedra. Entra en una.", "Someone used to draw in stone towers. Step inside one.",
  "Torres de piedra repartidas por el mundo: bajas, altas o en ruinas. Dentro hay papeles, estanterías y un cofre con páginas de sellos. A veces espera dentro un gólem inerte.",
  "Stone towers scattered across the world: short, tall or ruined. Inside are papers, shelves and a chest with sigil pages. Sometimes a dormant golem waits inside.")
t("silbertinte", "Tinta de plata", "Silver ink",
  "Destila plata y acerca un tintero vacío.", "Distil some silver and bring an empty inkwell.",
  "La tinta base. Echa troncos de plata en el embudo de un Dekanter con combustible y usa en él un tintero vacío. Cada tintero da 32 trazos y después queda vacío, listo para rellenar. También despierta las estructuras.",
  "The base ink. Put silver logs into the funnel of a fuelled Dekanter and use an empty inkwell on it. Each inkwell gives 32 strokes and is then empty, ready to refill. It also awakens structures.")
t("dekanter", "Dekanter", "Dekanter",
  "Cobre, vidrio y un horno: un alambique con fuego propio.", "Copper, glass and a furnace: a still with a fire of its own.",
  "El alambique pequeño. Ocupa dos bloques y trae hornillo propio: se fabrica con cobre, vidrio y un horno. Abajo pon combustible, como en un horno; con la mano vacía verás qué contiene. Arriba echa troncos de plata u objetos con esencia en el embudo y gira la válvula con la mano vacía: un elemento, un compuesto o automático. Agachado y sin nada recuperas lo que espera. El tintero vale en cualquier mitad. Las tolvas llenan el embudo por arriba y el hornillo por los lados. Con tuberías hasta unos botes, los llena solo.",
  "The small still. It is two blocks tall with its own burner: craft it from copper, glass and a furnace. Put fuel below, as in a furnace; an empty hand shows its contents. Above, drop silver logs or essence items into the funnel and turn the valve with an empty hand: an element, a compound or automatic. Sneak empty handed to take back what is waiting. The inkwell works on either half. Hoppers fill the funnel from above and the burner from the sides. Piped to jars, it fills them by itself.")
t("kristalle", "Cristales", "Crystals",
  "Algo brilla en las cuevas, cada uno de un color.", "Something glows in the caves, each in its own colour.",
  "Hay siete, uno por elemento primario. Crecen en cuevas y en el Silberhain y dan luz. Al romperlos sueltan esquirlas, que sirven de esencia y para fabricar la varita.",
  "There are seven, one for each primary element. They grow in caves and in the Silberhain and give light. Breaking them yields shards, useful as essence and for making the wand.")

t("tintenglas", "Una fila de botes", "A row of jars",
  "Cobre y vidrio: un sitio donde guardar cada tinta.", "Copper and glass: a place to keep each ink.",
  "Pon Tintenglas en fila, un bloque de tubería (Kupferrohr) encima de todos y llévala hasta el costado de un Dekanter o hasta la base de un Mondkolben: la tinta llena primero los botes que ya la tienen y luego abre uno vacío, sin mezclar. Papel en un bote, con una tinta en la otra mano, lo reserva. Válvula y filtro cortan o eligen el paso. Saca tinta con un tintero.",
  "Set Tintenglas jars in a row, run copper pipe (Kupferrohr) above them all and lead it to the side of a Dekanter or to the base of a Mondkolben: ink fills the jars that already hold it, then opens an empty one, never mixing. Paper on a jar, with an ink in the other hand, reserves it. Valves and filters stop or choose the flow. Draw ink out with an inkwell.")

COMO_PRIMARIO = ("Sobre un Dekanter que contenga sobre todo su esencia, usa tinta de plata.", "Use silver ink on a Dekanter that mostly holds its essence.")
NOMBRE = {"silber": ("Silber (plata)", "Silber (silver)"), "feuer": ("Feuer (fuego)", "Feuer (fire)"), "wasser": ("Wasser (agua)", "Wasser (water)"),
          "erde": ("Erde (tierra)", "Erde (earth)"), "wind": ("Wind (viento)", "Wind (wind)"), "licht": ("Licht (luz)", "Licht (light)"),
          "ordnung": ("Ordnung (orden)", "Ordnung (order)"), "zerfall": ("Zerfall (descomposición)", "Zerfall (decay)"),
          "blitz": ("Blitz (rayo)", "Blitz (lightning)"), "frost": ("Frost (hielo)", "Frost (frost)"), "metall": ("Metall (metal)", "Metall (metal)"),
          "leben": ("Leben (vida)", "Leben (life)"), "leere": ("Leere (vacío)", "Leere (void)"), "zeit": ("Zeit (tiempo)", "Zeit (time)")}

t("element/silber", *NOMBRE["silber"], "El color de la tinta antes de tener color.", "The colour of ink before it has a colour.",
  "La base neutra, sacada del tronco de plata. Sobre ella se adhiere cualquier elemento primario. Un sello necesita tinta, y el elemento de esa tinta decide cómo actúa.",
  "The neutral base, drawn from silver logs. Any primary element can be bound onto it. A sigil needs ink, and the element of that ink decides how it behaves.")

t("klecksling", "Klecksling (borrón vivo)", "Klecksling (living blot)", "No todos los borrones se quedan quietos.", "Not every blot stays put.",
  "Vive en el Silberhain y a veces sale de un Klecks. Come papel: si está escrito, aprende el sello; si está en blanco, devuelve una copia de un solo uso con su propia tinta, y luego digiere un minuto. Con dos borrones de papel se enamoran, y la cría mezcla los dos elementos. Un tintero vacío sirve para llevarlo. Cuidado: roba papeles de la mano.",
  "It lives in the Silberhain and sometimes climbs out of a Klecks. It eats paper: written, it learns the sigil; blank, it gives back a single-use copy in its own ink, then digests for a minute. Feed two of them a Klecks each and they fall in love; the young one mixes both elements. An empty inkwell carries it. Careful: it steals paper from your hand.")
t("loescher", "Der Löscher, el Borrador", "Der Löscher, the Eraser", "Solo viene si se le llama. Las ocho páginas cotidianas dicen cómo.", "It only comes when called. The eight everyday pages say how.",
  "Es una hoja en blanco, y en blanco apenas se le hiere. Una tinta lo mancha diez segundos y lo deja al descubierto, sobre todo a otros sellos, pero la misma dos veces seguidas se la limpia: alterna. Cuando se alza en su círculo va a borrar las huellas y un sello de tu barra. Mánchalo antes y quedará aturdido, o sal del círculo. Lo que borra vuelve al vencerlo. Deja la Weißfeder, que dibuja sin gastar tinta.",
  "It is a blank sheet, and while blank it is barely hurt. Ink stains it for ten seconds and lays it open, above all to other sigils, but the same ink twice in a row wipes it clean: alternate. When it rises inside its circle it will erase traces and one sigil from your hotbar. Stain it first and it is stunned, or leave the circle. What it erases returns when it falls. It leaves the Weißfeder, which draws without using ink.")
PRIMARIO = {
    "feuer": ("Algo que arda o queme guarda esta esencia.", "Things that burn keep this essence.", "Calor y llama.", "Heat and flame."),
    "wasser": ("Busca en ríos y mares.", "Look in rivers and seas.", "Corriente y humedad.", "Current and damp."),
    "erde": ("Está bajo tus pies.", "It lies under your feet.", "Peso y firmeza.", "Weight and firmness."),
    "wind": ("Pregunta a lo ligero, a lo que vuela.", "Ask light things, things that fly.", "Ligereza y empuje.", "Lightness and push."),
    "licht": ("Lo que brilla la lleva dentro.", "Whatever shines carries it.", "Claridad y brillo.", "Clarity and glow."),
    "ordnung": ("Se esconde en lo regular y lo bien hecho.", "It hides in regular, well made things.", "Forma y equilibrio.", "Shape and balance."),
    "zerfall": ("Lo podrido y lo muerto la sueltan.", "Rotten and dead things release it.", "Desgaste y ruina.", "Wear and ruin."),
}
for k, (pe, pn, de, dn) in PRIMARIO.items():
    t(f"element/{k}", *NOMBRE[k], pe, pn,
      f"{de} Es un elemento primario: los objetos que lo contienen lo indican en su texto de ayuda («Esencia»). {COMO_PRIMARIO[0]}",
      f"{dn} A primary element: items that hold it say so in their tooltip (\"Essence\"). {COMO_PRIMARIO[1]}")

COMPUESTO = {
    "blitz": ("Feuer", "Wind", "Fuego y aire, juntos y deprisa.", "Fire and air, joined in haste.", "Chispa y velocidad.", "Spark and speed."),
    "frost": ("Wasser", "Wind", "Agua que el aire enfría.", "Water chilled by air.", "Frío que detiene.", "Cold that holds still."),
    "metall": ("Erde", "Ordnung", "Tierra puesta en orden.", "Earth put in order.", "Dureza y filo.", "Hardness and edge."),
    "leben": ("Erde", "Wasser", "Riega la tierra.", "Water the soil.", "Brote y cura.", "Growth and healing."),
    "leere": ("Wind", "Zerfall", "Lo que queda cuando el aire se pudre.", "What is left when the air rots.", "Ausencia y atracción.", "Absence and pull."),
    "zeit": ("Licht", "Ordnung", "La luz, ordenada, cuenta las horas.", "Light, set in order, counts the hours.", "Ritmo y demora.", "Rhythm and delay."),
}
for k, (a, b, pe, pn, de, dn) in COMPUESTO.items():
    t(f"element/{k}", *NOMBRE[k], pe, pn,
      f"{de} Es compuesto: {a} + {b}. Usa tinta de {a} sobre un Dekanter con esencia de {b}, o tinta de {b} sobre esencia de {a}.",
      f"{dn} A compound: {a} + {b}. Use {a} ink on a Dekanter holding {b} essence, or {b} ink on {a} essence.")

DIBUJA = ("Dibuja este trazo con la Feder, con papel y tinta a mano.", "Draw this stroke with the Feder, keeping paper and ink at hand.")
HECHIZO = {
    "pfeil": ("Pfeil (flecha)", "Pfeil (arrow)", "Lanza un proyectil o rayo en línea recta.", "Fires a bolt or ray in a straight line."),
    "bluete": ("Blüte (flor)", "Blüte (bloom)", "Estalla alrededor de ti.", "Bursts all around you."),
    "mantel": ("Mantel (manto)", "Mantel (cloak)", "Actúa sobre ti.", "Acts on yourself."),
    "spur": ("Spur (huella)", "Spur (trace)", "Se coloca en el suelo y salta cuando alguien lo pisa.", "Is laid on the ground and springs when stepped on."),
}
for k, (ne, nn, de, dn) in HECHIZO.items():
    t(f"siegel/{k}", ne, nn, "Una página de sello, quizá en un atelier, te lo enseñará.", "A sigil page, perhaps in an atelier, will teach you.",
      f"Sello de hechizo. {de} El elemento de la tinta decide el efecto. {DIBUJA[0]} La varita puede lanzarlo sin gastar papel.",
      f"A spell sigil. {dn} The ink element decides the effect. {DIBUJA[1]} The wand can cast it without paper.")
GOLEM = {
    "ernte": ("Ernte (cosecha)", "Ernte (harvest)", "Un gólem pequeño cosecha y replanta planta a planta. Un coloso cosecha de 3x3 en 3x3 y hace crecer el campo.", "A small golem harvests and replants one by one. A colossus harvests 3x3 patches and makes the field grow."),
    "faeller": ("Fäller (leñador)", "Fäller (feller)", "Un gólem pequeño tala tronco a tronco y replanta. Un coloso derriba el árbol entero y replanta.", "A small golem chops log by log and replants. A colossus brings down the whole tree and replants."),
    "wacht": ("Wacht (guardia)", "Wacht (watch)", "Un gólem pequeño pelea cuerpo a cuerpo. Un coloso golpea en área y lanza lejos a los enemigos.", "A small golem fights hand to hand. A colossus strikes an area and sends enemies flying."),
    "traeger": ("Träger (porteador)", "Träger (carrier)", "Un gólem pequeño recoge objetos y los lleva al cofre. Un coloso atrae todo lo que hay cerca.", "A small golem picks up items and takes them to a chest. A colossus draws in everything nearby."),
    "hirte": ("Hirte (pastor)", "Hirte (shepherd)", "Un gólem pequeño esquila y cría animales. Un coloso reúne a los que se alejan.", "A small golem shears and breeds animals. A colossus herds back the strays."),
    "grube": ("Grube (cantera)", "Grube (quarry)", "Un gólem pequeño pica las menas visibles. Un coloso excava una cantera por capas.", "A small golem mines exposed ores. A colossus digs a quarry layer by layer."),
    "laterne": ("Laterne (farol)", "Laterne (lantern)", "Un gólem pequeño pone antorchas en lo oscuro. Un coloso ilumina y marca a los monstruos.", "A small golem places torches in the dark. A colossus lights up and marks monsters."),
}
for k, (ne, nn, de, dn) in GOLEM.items():
    t(f"siegel/{k}", ne, nn, "Una página de sello, quizá en un atelier, te lo enseñará.", "A sigil page, perhaps in an atelier, will teach you.",
      f"Sello de gólem: dibújalo y usa el papel en el pecho de uno. {de}",
      f"A golem sigil: draw it and use the paper on a golem's chest. {dn}")
ALLTAG = {
    "trocknen": ('Trocknen (secar)', 'Trocknen (drying)', 'Los marineros vuelven siempre empapados.', 'Sailors always come home soaked.', 'Seca la ropa de un soplo, apaga lo que se te haya prendido y deja como nuevas las esponjas que tengas cerca.', 'Dries your clothes in one puff, puts you out if you are burning and wrings out any sponge nearby.'),
    "wiese": ('Wiese (prado)', 'Wiese (meadow)', 'En las casas de la llanura saben hacer brotar un jardín.', 'In the houses of the plains they can make a garden bloom.', 'Hace brotar un puñado de flores en la hierba que te rodea. Nadie sabe quién lo inventó, pero debía de querer a alguien.', 'Makes a handful of flowers bloom in the grass around you. Nobody knows who came up with it, but they must have loved someone.'),
    "tee": ('Tee (té)', 'Tee (tea)', 'Donde nieva, algo caliente vale más que el oro.', 'Where it snows, something hot is worth more than gold.', 'Convierte en té la botella de agua que lleves en la otra mano. Reconforta un poco y quita el frío.', 'Turns the water bottle in your other hand into tea. It comforts a little and drives off the cold.'),
    "omelett": ('Omelett (tortilla)', 'Omelett (omelette)', 'Pregunta a los carniceros, o a quien cocina en un puesto de guardia.', 'Ask the butchers, or whoever cooks at an outpost.', 'Lanza al aire una pieza cruda de tu otra mano: sube, da la vuelta y baja hecha. Un huevo baja en tortilla.', 'Tosses one raw piece from your other hand: it goes up, flips over and comes down cooked. An egg comes down as an omelette.'),
    "streicheln": ('Streicheln (caricia)', 'Streicheln (stroke)', 'En la sabana se saluda así a los animales. En las mazmorras, alguien lo echaba de menos.', 'On the savanna they greet animals this way. In the dungeons, someone missed it.', 'Acaricia a distancia a todos los animales que tengas cerca. Ellos sabrán quién ha sido.', 'Strokes every animal nearby from a distance. They will know who it was.'),
    "sterne": ('Sterne (estrellas)', 'Sterne (stars)', 'En el desierto, de noche, solo hay una cosa que mirar.', 'In the desert, at night, there is only one thing to look at.', 'Enciende un cielo pequeño sobre tu cabeza y te cuenta qué día es y cuánto falta para que cambie la luz.', 'Lights a small sky above your head and tells you what day it is and how long until the light turns.'),
    "knopf": ('Knopf (botón perdido)', 'Knopf (lost button)', 'En las minas abandonadas se perdió de todo.', 'All sorts of things were lost in the abandoned mines.', 'Tiende un hilo de luz hasta lo que se te haya caído más cerca, y te dice qué es.', 'Draws a thread of light to the nearest thing you dropped, and tells you what it is.'),
    "farbe": ('Farbe (color)', 'Farbe (colour)', 'Un pastor se aburrió de tanto blanco.', 'A shepherd grew tired of so much white.', 'Cambia de color la lana que miras o la oveja más cercana. El color lo elige ella.', 'Changes the colour of the wool you look at, or of the nearest sheep. The sheep picks the colour.'),
}
for k, (ne, nn, pe, pn, de, dn) in ALLTAG.items():
    t(f"alltag/{k}", ne, nn, pe + " También puede aparecer en un atelier.", pn + " It may turn up in an atelier too.",
      f"Alltagszauber, un hechizo cotidiano. {de} La página no se gasta.", f"Alltagszauber, an everyday spell. {dn} The page is never used up.")
t("geheimnis", "Lo que hay entre líneas", "Between the lines", "Quien reúna las ocho páginas cotidianas leerá lo que nadie escribió.", "Whoever gathers the eight everyday pages will read what nobody wrote.",
  "Las ocho páginas, juntas, dicen algo más: ninguna sirve para vencer a nadie, y por eso el Löscher las dejó para el final. Acude a lo dibujado, y se le puede llamar. Pon cuatro huellas Spur a dos pasos de un punto, una por lado, y usa en ese punto una Leeres Blatt, la hoja en blanco: un papel entre dos Klecks, con tinta de plata arriba y tinta Leere abajo. Vendrá a borrarlo todo.",
  "Together the eight pages say something else: none of them can defeat anyone, and that is why the Löscher left them for last. It comes to whatever is drawn, and it can be called. Lay four Spur traces two steps from one spot, one on each side, and use a Leeres Blatt, the blank sheet, on that spot: paper between two Klecks, silver ink above and Leere ink below. It will come to erase everything.")
PISTA_MARCA = ("Ocho puntos rodean el dibujo. Una página de atelier te enseñará este.", "Eight points surround the drawing. A page from an atelier will teach you this one.")
MARCA = {
    "weit": ("Weit (arriba)", "Weit (top)", "Sellos: el doble de alcance.", "Spells: twice the reach.",
             "Gólems: buscan trabajo el doble de lejos.", "Golems: look for work twice as far."),
    "schnell": ("Schnell (arriba a la derecha)", "Schnell (top right)", "Sellos: la mitad de espera.", "Spells: half the cooldown.",
                "Gólems: descansan la mitad entre tareas.", "Golems: rest half as long between tasks."),
    "lang": ("Lang (derecha)", "Lang (right)", "Sellos: los efectos duran dos veces y media.", "Spells: effects last two and a half times as long.",
             "Gólems: su mejora alcanza también a ti, a tus animales y a tus otros gólems cercanos.", "Golems: their bonus also reaches you, your pets and your other golems nearby."),
    "doppelt": ("Doppelt (abajo a la derecha)", "Doppelt (bottom right)", "Sellos: se repiten al segundo, y los dos golpes son más flojos.", "Spells: repeat a second later, both hits weaker.",
                "Gólems: hacen dos tareas seguidas antes de descansar.", "Golems: do two tasks in a row before resting."),
    "breit": ("Breit (abajo)", "Breit (bottom)", "Sellos: más radio; la flecha salpica y llega menos lejos.", "Spells: wider; the arrow splashes and flies less far.",
              "Gólems: cada acción abarca más.", "Golems: each action covers more."),
    "sanft": ("Sanft (abajo a la izquierda)", "Sanft (bottom left)", "Sellos: sin daño ni destrozos.", "Spells: no damage and no breakage.",
              "Gólems: no pelean, talan ni pican; solo recogen y cuidan.", "Golems: no fighting, felling or mining; they only gather and tend."),
    "stark": ("Stark (izquierda)", "Stark (left)", "Sellos: más fuertes, duran menos y hay que esperar más.", "Spells: stronger, shorter, with a longer cooldown.",
              "Gólems: golpean y pican más fuerte, y descansan más.", "Golems: hit and mine harder, and rest longer."),
    "still": ("Still (arriba a la izquierda)", "Still (top left)", "Sellos: sin ruido ni brillo.", "Spells: no sound or glow.",
              "Gólems: trabajan en silencio.", "Golems: work in silence."),
}
for k, (ne, nn, he, hn, ge, gn) in MARCA.items():
    t(f"rand/{k}", ne, nn, *PISTA_MARCA,
      f"Marca de borde. Tras trazar un sello, pulsa su punto; caben tres, sin juntar opuestas, y cada una gasta un trazo más. {he} {ge}",
      f"An edge mark. After drawing a sigil, click its point; three fit, never opposite ones, and each costs one more stroke. {hn} {gn}")
t("klecks", "Klecks (borrón)", "Klecks (blot)", "Nadie acierta todos los trazos a la primera.", "Nobody gets every stroke right first time.",
  "Un papel emborronado. Sale si el trazo no coincide con ningún sello aprendido, y la tinta se gasta igual. Tiene un efecto al azar, entre travieso e inofensivo.",
  "A smudged paper. You get one when a stroke matches no sigil you know, and the ink is still spent. Its effect is random, somewhere between harmless and mischievous.")
t("spur", "Huella en el suelo", "Trace on the ground", "Deja un sello donde alguien vaya a pisar.", "Leave a sigil where someone will tread.",
  "La marca plana que deja el sello Spur. Espera en el suelo y salta al pisarla. Su efecto depende del elemento de la tinta, así que conviene recordar dónde la pusiste.",
  "The flat mark left by the Spur sigil. It waits on the ground and springs when stepped on. Its effect depends on the ink element, so remember where you put it.")
t("zwilling", "Zwillingszauber (gemelos)", "Zwillingszauber (twins)", "Dos hechizos que se cruzan en el aire dejan de ser dos.", "Two spells that cross in the air stop being two.",
  "Cada flecha deja un momento su estela. Si otra la cruza y sus elementos combinan, se funden y estalla el compuesto: Feuer y Wind dan Blitz. Vale con otro mago, con un gólem en guardia o contigo mismo, con la varita en una mano y un papel en la otra. Las marcas de los dos se suman.",
  "Each arrow leaves its trail for a moment. If another crosses it and their elements combine, they merge and the compound bursts: Feuer and Wind make Blitz. It works with another mage, with a golem on watch, or alone, with the wand in one hand and a paper in the other. Marks from both add up.")
t("kristallstab", "Kristallstab (varita)", "Kristallstab (wand)", "Un bastón que bebe de los cristales.", "A rod that drinks from crystals.",
  "Varita hecha en la mesa de trabajo con esquirlas; tiene un elemento y una carga. Lanza los sellos de hechizo aprendidos sin gastar papel. Agáchate y úsala para cambiar de sello. Se recarga en un Klangkreis.",
  "A wand made at the crafting table with shards; it has an element and a charge. It casts the spell sigils you know without spending paper. Sneak and use it to switch sigils. Recharge it in a Klangkreis.")

PONER = ("Colócalo y usa en su pecho un papel con un sello de gólem para despertarlo; agachado y con la mano vacía se lo quitas. El elemento de la tinta le da una mejora.",
         "Place it and use a golem sigil paper on its chest to wake it; sneak with an empty hand to take it back. The ink element grants it a bonus.")
for k, ne, nn, pe, pn, de, dn in [
        ("lehmling", "Lehmling", "Lehmling", "El barro puede ponerse de pie.", "Clay can stand up.", "Gólem de arcilla de tamaño humano.", "A human sized clay golem."),
        ("silberling", "Silberling", "Silberling", "La madera de plata sirve para algo más que tinta.", "Silver wood is good for more than ink.", "Gólem de madera de plata de tamaño humano.", "A human sized silver wood golem."),
        ("steinriese", "Steinriese", "Steinriese", "Un gigante de piedra espera a su constructor.", "A stone giant waits for its builder.", "Coloso de piedra de 3x3x3: necesita sitio.", "A 3x3x3 stone colossus: it needs room."),
        ("eichenriese", "Eichenriese", "Eichenriese", "Un roble con piernas largas.", "An oak with long legs.", "Coloso de roble de 3x3x3: necesita sitio.", "A 3x3x3 oak colossus: it needs room.")]:
    t(f"golem/{k}", ne, nn, pe, pn, f"{de} {PONER[0]}", f"{dn} {PONER[1]}")

t("golemtracht", "Golemtracht (ropa)", "Golemtracht (clothing)", "Un gólem con sombrero trabaja mejor. O eso parece.", "A golem with a hat works better. Or so it seems.",
  "Usa la prenda sobre un gólem para vestirlo; agachado y con la mano vacía le quitas primero el sello y luego la ropa. Strohhut, sombrero: cosecha más. Grubenhelm, casco: pica el doble. Rucksack, mochila: lleva el triple. Schal, bufanda: solo abriga, y toma el color de su tinta.",
  "Use a garment on a golem to dress it; sneak with an empty hand to take the sigil first and then the clothes. Strohhut, a hat: bigger harvests. Grubenhelm, a helmet: mines twice as much. Rucksack, a backpack: carries three times as much. Schal, a scarf: just warm, in the colour of its ink.")
LEVANTA = ("Se construye en 3x3x3 con bloques normales; toca cualquiera de ellos con la Feder teniendo tinta de plata. Al romperla recuperas los bloques.",
           "Build it as a 3x3x3 of ordinary blocks, then touch any of them with the Feder while carrying silver ink. Breaking it gives the blocks back.")
for k, ne, nn, pe, pn, de, dn in [
        ("mondkolben", "Mondkolben (gran alambique)", "Mondkolben (great still)", "Un matraz tan grande como una cabaña, con forma de luna.", "A flask as big as a hut, shaped like the moon.",
         "Hace lo mismo que el Dekanter con mucha más reserva, tolvas y sin gastar combustible.", "Does what the Dekanter does with far more storage, hopper input and no fuel needed."),
        ("glutschlund", "Glutschlund (horno)", "Glutschlund (furnace)", "Una boca de brasas que come por montones.", "A mouth of embers that eats in heaps.",
         "Lanza cosas dentro y las funde por lotes, a veces con una pepita de más.", "Throw things in and it smelts them in batches, sometimes with a bonus nugget."),
        ("klangkreis", "Klangkreis (resonancia)", "Klangkreis (resonance)", "Un anillo de piedra y cristal que zumba.", "A ring of stone and crystal that hums.",
         "Sostiene tu varita y la recarga con lo que le traen los Leitkristalle.", "Holds your wand and recharges it with what Leitkristalle bring.")]:
    t(f"struktur/{k}", ne, nn, pe, pn, f"{de} {LEVANTA[0]}", f"{dn} {LEVANTA[1]}")
t("leitkristall", "Leitkristall (repetidor)", "Leitkristall (relay)", "La magia también puede viajar de cristal en cristal.", "Magic can travel from crystal to crystal too.",
  "Repetidor que canaliza la magia en un haz visible. Con la varita, toca primero el origen y luego el destino, a 16 bloques como mucho. Lleva la carga de los cristales cercanos hasta el Klangkreis.",
  "A relay that channels magic as a visible beam. With the wand, touch the source and then the target, up to 16 blocks apart. It carries charge from nearby crystals to the Klangkreis.")

# Todas las entradas declaradas en Java tienen que tener textos, y al reves.
java = (RAIZ / "src/main/java/silbertinte/buch/Reisebuch.java").read_text(encoding="utf-8")
lista = re.findall(r"^\s+(?:mundo|alquimia|sellos|alltag|golems|estructuras) (\S+) \S+$", java, re.M)
assert len(lista) == len(set(lista)) and set(lista) == T.keys(), f"sin texto o sobrantes: {set(lista) ^ T.keys()}"
assert {f"element/{e}" for e in ELEMENTOS} | {f"siegel/{s}" for s in SIEGEL} <= T.keys()

es = {"item.silbertinte.reisebuch": "Reisebuch", "reisebuch.silbertinte.contador": "Descubierto: %s de %s", "reisebuch.silbertinte.capa": "Capa %s"}
en = {"item.silbertinte.reisebuch": "Reisebuch", "reisebuch.silbertinte.contador": "Found: %s of %s", "reisebuch.silbertinte.capa": "Layer %s"}
for k, a, b in [("mundo", "Mundo", "World"), ("alquimia", "Alquimia", "Alchemy"), ("sellos", "Sellos", "Sigils"), ("alltag", "Cotidianos", "Everyday"), ("golems", "Gólems", "Golems"), ("estructuras", "Estructuras", "Structures")]:
    es[f"reisebuch.silbertinte.kategorie.{k}"], en[f"reisebuch.silbertinte.kategorie.{k}"] = a, b
for id, v in T.items():
    c = "reisebuch.silbertinte." + id.replace("/", ".")
    es[c], en[c], es[c + ".pista"], en[c + ".pista"], es[c + ".texto"], en[c + ".texto"] = v
fragmento("buch", es, en, {"silbertinte:worldgen/structure/atelier": [
    {"id": f"silbertinte:atelier_{n}", "required": False} for n in ("klein", "hoch", "ruine")]})

# Libro: cuero azul noche, canto de paginas, cantoneras de plata y una hoja en la cubierta.
cuero, hoja, plata = rampa("33559A"), rampa("35D0D8"), rampa("D8E4F0")
libro = dibujo([
    "................",
    "...kkkkkkkkkk...",
    "..kPCCBBBBBBPk..",
    "..kcBBBBBBBBbk..",
    "..kcBBBBhHBBbk..",
    "..kcBBBhHHBBbk..",
    "..kcBBhHHhBBbk..",
    "..kcBBhHhBBBbk..",
    "..kcBBshBBBBbk..",
    "..kcBsBBBBBBbk..",
    "..kcBBBBBBBBbk..",
    "..kPbbbbbbbbPk..",
    "..kckkkkkkkkkk..",
    "..kcwwwwwwwwwk..",
    "...kkkkkkkkkk...",
    "................"],
    {"k": cuero[0], "b": cuero[1], "B": cuero[2], "c": cuero[3], "C": cuero[3], "h": hoja[2], "H": hoja[3], "s": plata[1], "P": plata[3], "w": plata[4]})
textura("item/reisebuch", libro)
modelo_objeto("reisebuch")

# Pergamino azulado: grano fino sobre manchas suaves y bordes algo tostados.
r = random.Random(7)
gruesa = Image.new("L", (17, 17))
gruesa.putdata([r.randrange(256) for _ in range(17 * 17)])
manchas = gruesa.resize((256, 256), Image.BICUBIC)
papel = Image.new("RGB", (256, 256))
papel.putdata([tuple(max(0, min(255, c + (m - 128) // 14 + g)) for c in (214, 227, 243))
               for m, g in ((manchas.getpixel((x, y)), r.choice((-5, -2, 0, 0, 0, 2, 3))) for y in range(256) for x in range(256))])
for _ in range(260):  # fibras
    x, y = r.randrange(250), r.randrange(256)
    for i in range(r.randrange(2, 6)):
        papel.putpixel((x + i, y), mezcla(papel.getpixel((x + i, y)), (120, 140, 180), .22))
textura("gui/reisebuch", papel)

escribir(f"data/{ID}/recipe/reisebuch.json", {"type": "minecraft:crafting_shapeless", "category": "misc",
    "ingredients": ["minecraft:book", "minecraft:lapis_lazuli"], "result": {"id": f"{ID}:reisebuch"}})
print(f"reisebuch: {len(T)} entradas")
