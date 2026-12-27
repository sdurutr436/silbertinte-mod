import random, re
from base import *

T = {}  # id: (titulo es, titulo en, pista es, pista en, texto es, texto en)


def t(id, *v):
    assert id not in T and len(v) == 6, id
    T[id] = v


t("start", "Cuaderno de viaje", "Travel notebook",
  "Este cuaderno espera a quien lo abra.", "This notebook is waiting for its reader.",
  "Aquí queda todo lo que descubro y todo lo que estudio. Se aprende de dos maneras. Mirando con la lupa gano apuntes, que valen para cualquier rama. Practicando gano práctica en la mía: destilar enseña tintas; inscribir, cobre; dibujar, sellos; lanzar con la varita, cristales; y un gólem que trabaja, gólems. Con eso se estudian las páginas marcadas con un número, de la I a la IV. Los apuntes ayudan en todas, pero del grado II en adelante la mitad ha de ser práctica propia: conviene ahondar en la rama que más guste. Las cerradas dicen qué hay que saber antes.",
  "Everything I discover and everything I study ends up here. There are two ways to learn. Looking through the magnifier earns notes, good for any branch. Doing things earns practice in their own: distilling teaches inks; inscribing, copper; drawing, sigils; casting with a wand, crystals; and a golem at work, golems. With those I study the pages numbered I to IV. Notes help everywhere, but from grade II on half must be real practice: better go deep into the branch you like most. Closed pages say what must be known first.")
t("lupa", "La lupa", "The magnifier",
  "Todo empieza por mirar.", "It all starts with looking.",
  "Mira con ella bloques y criaturas, o lo que lleves en la otra mano. Cada cosa nueva da dos apuntes, y cada criatura, cuatro; repetir no da nada. También dice qué esencias guarda: con tres cosas distintas del mismo elemento, lo reconoces y se abre su página.",
  "Look through it at blocks and creatures, or at whatever is in your other hand. Each new thing gives two notes and each creature four; repeats give nothing. It also tells which essences a thing holds: after three different things of the same element, you recognise it and its page opens.")
t("silberhain", "Arboleda de plata", "Silver grove",
  "Dicen que hay un bosque donde hasta la hierba es celeste.", "They say there is a forest where even the grass is pale blue.",
  "Un bosque de suelo cian pastel y hojas celestes, cian y azul eléctrico. En su corazón se alza un único árbol de plata, gigantesco; a su alrededor crecen grandes robles y robles corrientes. En superficie asoman cristales. Nadie levantó nunca un atelier aquí: los magos dibujaban fuera y venían solo a por la madera.",
  "A forest with pastel cyan ground and leaves in sky blue, cyan and electric blue. At its heart stands a single, gigantic silver tree; giant oaks and ordinary oaks grow around it. Crystals show on the surface. Nobody ever built an atelier here: the mages drew elsewhere and came only for the wood.")
t("silberbaum", "Árbol de plata", "Silver tree",
  "Uno solo, gigantesco, en el corazón de cada arboleda.", "Only one, gigantic, at the heart of each grove.",
  "Un gigante de tronco claro y copa celeste que da un poco de luz; hay uno en cada arboleda y no se puede volver a plantar. Su madera es la base de toda la tinta: conviene no malgastarla. En el alambique de cobre, cada tronco rinde cuatro veces más que en uno corriente.",
  "A giant with a pale trunk and a sky blue crown that gives off a little light; there is one in each grove and it cannot be planted again. Its wood is the base of all ink: better not waste it. In a copper still, each log yields four times as much as in an ordinary stand.")
t("atelier", "Atelier", "Atelier",
  "Alguien dibujaba en torres repartidas por el mundo. Entra en una.", "Someone used to draw in towers scattered across the world. Step inside one.",
  "Los magos levantaban su torre con lo que había a mano, así que cada clima tiene las suyas. En bosques y llanuras: la torre del sombrero, la de entramado, el molino de tinta y el gran atelier. En pantanos y selvas, la torre rota; en la costa, el faro. En el frío, la torre de los tejados y el observatorio; en el calor seco, el minarete. Unos vivían en la torre y nada más; otros le añadieron un huerto, un patio o una casa. Dentro hay libros, talleres y cofres con páginas de sellos. A veces espera dentro un gólem inerte. En la Arboleda de plata no hay ninguna.",
  "The mages built their towers with whatever lay at hand, so each climate has its own. In forests and plains: the hat tower, the timbered tower, the ink windmill and the great atelier. In swamps and jungles, the broken tower; on the coast, the lighthouse. In the cold, the tower of roofs and the observatory; in the dry heat, the minaret. Some lived in the tower and nothing else; others added a garden, a courtyard or a house. Inside are books, workshops and chests with sigil pages. Sometimes a dormant golem waits inside. There are none in the Silver Grove.")
t("hornillo", "El hornillo y la primera tinta", "The burner and the first ink",
  "Un fuego pequeño y, encima, un alambique cualquiera.", "A small fire and, on top, any old brewing stand.",
  "Cobre, ladrillos y un horno. Dale combustible con la mano y pon encima un alambique corriente: arderá con ese calor, sin polvo de blaze. Si no tienes vara de blaze, el alambique también se hace con un lingote de cobre. La primera tinta sale en dos pasos: llena de agua los tinteros y destílalos con carbón, y tendrás tinta común; destila esa tinta con un tronco de plata, y tendrás tinta Silber aguada, de solo ocho trazos. Es la justa para inscribir tu primer cobre.",
  "Copper, bricks and a furnace. Feed it fuel by hand and set an ordinary brewing stand on top: it will run on that heat, with no blaze powder. If you have no blaze rod, a copper ingot makes a stand too. The first ink takes two steps: fill inkwells with water and brew them with coal for plain ink; then brew that ink with a silver log for thin Silber ink, with only eight strokes. It is just enough to inscribe your first copper.")
t("inscripcion", "Inscribir el cobre", "Inscribing copper",
  "La pluma también escribe sobre metal.", "The quill writes on metal too.",
  "Usa la pluma sobre un bloque de cobre, o sobre una pieza que se pueda mejorar, y se abrirá la rejilla con las que admite. Elige una, sigue su trazo y el bloque se transformará. Cada pieza pide la tinta de un elemento, y todos los trazos salen del mismo tintero. Con Silber se hacen las primeras: llave mágica, grifo, alambique, embudo y extractor. Las demás crecen a partir de ellas. Un trazo equivocado es un borrón y gasta un trazo de tinta.",
  "Use the quill on a copper block, or on a piece that can be improved, and the grid opens with whatever it accepts. Pick one, follow its stroke and the block transforms. Each piece asks for the ink of one element, and all its strokes come from a single inkwell. Silber makes the first ones: magic wrench, tap, still, funnel and extractor. The rest grow out of those. A wrong stroke is a blot and costs one stroke of ink.")

# el coste sale de Inschrift.java
BASE = {"cobre": ("un bloque de cobre", "a copper block"), "hornillo": ("un hornillo", "a burner"), "hornillo_brasas": ("un hornillo de brasas", "an ember burner"),
        "embudo": ("un embudo mágico", "a magic funnel"), "tintenglas": ("un bote de tinta", "an ink jar"), "extractor": ("un extractor de agua", "a water extractor"),
        "alambique": ("un alambique de cobre que ya esté sobre un hornillo", "a copper still that already stands on a burner"), "cristal_de_agua": ("un cristal de agua", "a water crystal")}
PIEZA = {
    "llave_magica": ("Llave mágica", "Magic wrench", "Todo empieza por una buena llave.", "Everything starts with a good wrench.",
        "Convierte un bloque de cobre en dieciséis tuberías: no hay otra forma de hacerlas. También gira las piezas y, agachado, las desmonta de un toque.",
        "It turns a copper block into sixteen pipes: there is no other way to make them. It also turns pieces around and, while sneaking, takes them apart at a touch."),
    "grifo": ("Grifo", "Tap", "Sin él no sale ni una gota.", "Without it not a drop comes out.",
        "Va en el costado de un alambique, un bote o un depósito. Acerca un tintero, una tinta o un cubo y se llena. Con la mano vacía se abre o se cierra: abierto, cae solo al bote o a la tubería de debajo. Salen dos de cada inscripción.",
        "It goes on the side of a still, a jar or a tank. Bring an inkwell, an ink or a bucket and it fills. An empty hand opens or closes it: while open, it pours into the jar or pipe below by itself. Each inscription makes two."),
    "alambique": ("Alambique de cobre", "Copper still", "Un visor de cristal para no pasarse de agua.", "A glass sight, so you never overdo the water.",
        "Ponlo sobre un hornillo. El visor enseña el agua, y con la mano vacía te dice cuánta queda y para cuántos troncos da. Échale agua con un cubo, un tintero o tuberías, y la madera de plata con la mano: cada tronco gasta 8 de agua y da 8 de tinta, un tintero lleno. Sin agua, la madera se quema y solo queda carbón. También destila objetos con esencia. La tinta sale por un grifo.",
        "Set it on a burner. The sight shows the water, and an empty hand tells you how much is left and how many logs it is enough for. Add water with a bucket, an inkwell or pipes, and silver wood by hand: each log uses 8 water and gives 8 ink, one full inkwell. Without water the wood burns and only charcoal is left. It distils essence items too. The ink comes out through a tap."),
    "embudo": ("Embudo mágico", "Magic funnel", "Sabe contar mejor que tú.", "It can count better than you.",
        "Encima de un alambique de cobre. Suéltale madera de plata desde arriba, a mano o con una tolva: la guarda y solo echa la que admite el agua que haya, ni un tronco de más.",
        "On top of a copper still. Drop silver wood in from above, by hand or with a hopper: it keeps it and only lets in what the water allows, not one log too many."),
    "extractor": ("Extractor de agua", "Water extractor", "El agua también sube, si se le pide.", "Water climbs too, if you ask it.",
        "Colócalo tocando agua. Se traga una fuente cada vez y la empuja a las piezas que toque o por las tuberías. En un río no se acaba nunca; en un charco, sí.",
        "Place it touching water. It swallows one source at a time and pushes it into the pieces it touches or through pipes. A river never runs out; a puddle does."),
    "cristal_de_agua": ("Cristal de agua", "Water crystal", "Un bloque de cobre que llora.", "A copper block that weeps.",
        "Mantiene siempre un bloque de agua encima, por mucha que saques. El agua corre, así que hazle un hueco. Con un extractor al lado tienes para siempre. Tócalo con la mano vacía para dormirlo o despertarlo.",
        "It always keeps a block of water on top, however much you take. Water runs, so give it a basin. With an extractor beside it you are set for good. Touch it with an empty hand to put it to sleep or wake it."),
    "hornillo_brasas": ("Hornillo de brasas", "Ember burner", "El mismo carbón, con más ganas.", "The same coal, with more spirit.",
        "Calienta el doble: lo de encima tarda la mitad. Conserva el combustible que tuviera el hornillo.",
        "It heats twice as much, so whatever stands on it takes half the time. It keeps the fuel the burner had."),
    "embudo_viento": ("Embudo de viento", "Wind funnel", "Un remolino con buen gusto.", "A whirl with good taste.",
        "Atrae lo que caiga cerca y, además de madera, admite cualquier objeto con esencia.",
        "It draws in whatever falls nearby and, besides wood, takes any item with essence."),
    "deposito": ("Depósito de tinta", "Ink tank", "Un bote que ha comido tierra.", "A jar that ate earth.",
        "Guarda ocho veces más que un bote y se conecta por todas las caras. Al transformarlo no se derrama nada.",
        "It holds eight times as much as a jar and connects on every side. Nothing spills when it transforms."),
    "dekanter": ("Decantador", "Decanter", "Alambique y hornillo, puestos en orden.", "Still and burner, set in order.",
        "Une las dos piezas en una sola, que ya no necesita agua. Separa las esencias: arriba echa troncos u objetos en el embudo y gira la válvula con la mano vacía para elegir un elemento, un compuesto o dejarlo en automático. Abajo va el combustible. Llena tinteros a mano, o botes por tubería. Las tolvas cargan el embudo por arriba y el hornillo por los lados.",
        "It joins both pieces into one that no longer needs water. It separates essences: above, drop logs or items into the funnel and turn the valve with an empty hand to choose an element, a compound or automatic. Fuel goes below. It fills inkwells by hand, or jars through pipes. Hoppers load the funnel from above and the burner from the sides."),
    "hornillo_eterno": ("Hornillo eterno", "Everburning burner", "Un rayo que no quiso irse.", "A bolt that did not want to leave.",
        "Calienta como el de brasas y no gasta combustible.", "It heats like the ember one and uses no fuel."),
    "bomba": ("Bomba", "Pump", "Empuja lo que tenga debajo.", "It pushes whatever is below it.",
        "Ponla sobre un bote, un depósito o un alambique: lo vacía y manda el líquido por las tuberías. Va el doble de rápido y también saca agua, como el extractor.",
        "Set it on a jar, a tank or a still: it empties it and sends the liquid through the pipes. It is twice as fast and also draws water, like the extractor."),
    "manantial": ("Manantial", "Wellspring", "Agua sin río, sin lluvia y sin permiso.", "Water with no river, no rain and no permission.",
        "Hace agua de la nada y la empuja a lo que toque o por las tuberías. No necesita nada debajo.",
        "It makes water out of nothing and pushes it into whatever it touches or through pipes. It needs nothing below."),
}
assert PIEZA.keys() == INSCRIPCIONES.keys()
for k, (ne, nn, pe, pn, de, dn) in PIEZA.items():
    i = INSCRIPCIONES[k]
    e, (be, bn) = i["tinta"].capitalize(), BASE[i["base"]]
    t(f"cobre/{k}", ne, nn, pe, pn, f"{de} Se inscribe sobre {be} con {i['coste']} trazos de tinta {e}.", f"{dn} Inscribe it on {bn} with {i['coste']} strokes of {e} ink.")
t("silbertinte", "Tinta de plata", "Silver ink",
  "Destila plata y acerca un tintero vacío.", "Distil some silver and bring an empty inkwell.",
  "La tinta base. Un tintero bien lleno da 32 trazos y después queda vacío, listo para rellenar. La del alambique corriente sale aguada y solo da ocho; la del alambique de cobre, sacada con un grifo, los da todos. También despierta las estructuras.",
  "The base ink. A full inkwell gives 32 strokes and is then empty, ready to refill. Ink from an ordinary brewing stand is thin and gives only eight; ink from a copper still, drawn with a tap, gives them all. It also awakens structures.")
t("kristalle", "Cristales", "Crystals",
  "Algo brilla en las cuevas, cada uno de un color.", "Something glows in the caves, each in its own colour.",
  "Hay siete, uno por elemento primario, y dan luz. Brotan de la roca de las cuevas: Feuer, Zerfall y Ordnung, en lo hondo; Erde y Wasser, a media altura; Licht, cerca de la superficie, y Wind, en lo más alto y en las montañas. La toba, el granito, la diorita y la andesita atraen a Zerfall, Erde, Licht y Wind. En la arboleda de plata salen todos. Al romperlos sueltan esquirlas, que sirven de esencia y para fabricar la varita.",
  "There are seven, one for each primary element, and they give light. They sprout from cave rock: Feuer, Zerfall and Ordnung deep down; Erde and Wasser halfway up; Licht near the surface, and Wind at the very top and in the mountains. Tuff, granite, diorite and andesite attract Zerfall, Erde, Licht and Wind. All of them grow in the silver grove. Breaking them yields shards, useful as essence and for making the wand.")

t("tintenglas", "Una fila de botes", "A row of jars",
  "Cobre y vidrio: un sitio donde guardar cada tinta.", "Copper and glass: a place to keep each ink.",
  "Pon botes en fila, una hilera de tuberías encima de todos y llévala hasta un decantador, una bomba o el pie de un matraz lunar: la tinta llena primero los botes que ya la tienen y luego abre uno vacío, sin mezclar. Sirven igual para agua. Un papel en un bote, con una tinta en la otra mano, lo reserva. La válvula corta el paso y el filtro elige qué pasa. Para sacar tinta, un grifo en el costado.",
  "Set jars in a row, run a line of pipe above them all and lead it to a decanter, a pump or the foot of a moon flask: ink fills the jars that already hold it, then opens an empty one, never mixing. They hold water just as well. Paper on a jar, with an ink in the other hand, reserves it. A valve stops the flow and a filter chooses it. To draw ink, put a tap on the side.")

COMO_PRIMARIO = ("Destílalos en un alambique de cobre y acerca tinta Silber al grifo: el color se agarra a ella.", "Distil them in a copper still and bring Silber ink to the tap: the colour takes hold of it.")
NOMBRE = {"silber": ("Silber (plata)", "Silber (silver)"), "feuer": ("Feuer (fuego)", "Feuer (fire)"), "wasser": ("Wasser (agua)", "Wasser (water)"),
          "erde": ("Erde (tierra)", "Erde (earth)"), "wind": ("Wind (viento)", "Wind (wind)"), "licht": ("Licht (luz)", "Licht (light)"),
          "ordnung": ("Ordnung (orden)", "Ordnung (order)"), "zerfall": ("Zerfall (descomposición)", "Zerfall (decay)"),
          "blitz": ("Blitz (rayo)", "Blitz (lightning)"), "frost": ("Frost (hielo)", "Frost (frost)"), "metall": ("Metall (metal)", "Metall (metal)"),
          "leben": ("Leben (vida)", "Leben (life)"), "leere": ("Leere (vacío)", "Leere (void)"), "zeit": ("Zeit (tiempo)", "Zeit (time)")}

t("element/silber", *NOMBRE["silber"], "El color de la tinta antes de tener color.", "The colour of ink before it has a colour.",
  "La base neutra, sacada del tronco de plata. Sobre ella se adhiere cualquier elemento primario. Un sello necesita tinta, y el elemento de esa tinta decide cómo actúa.",
  "The neutral base, drawn from silver logs. Any primary element can be bound onto it. A sigil needs ink, and the element of that ink decides how it behaves.")

t("klecksling", "Borrón vivo", "Living blot", "No todos los borrones se quedan quietos.", "Not every blot stays put.",
  "Vive en la arboleda de plata y a veces sale de un papel emborronado. Come papel: si está escrito, aprende el sello; si está en blanco, devuelve una copia de un solo uso con su propia tinta, y luego digiere un minuto. Con un papel emborronado para cada uno se enamoran, y la cría mezcla los dos elementos. Un tintero vacío sirve para llevarlo. Cuidado: roba papeles de la mano.",
  "It lives in the silver grove and sometimes climbs out of a blotted paper. It eats paper: written, it learns the sigil; blank, it gives back a single-use copy in its own ink, then digests for a minute. Feed two of them a blotted paper each and they fall in love; the young one mixes both elements. An empty inkwell carries it. Careful: it steals paper from your hand.")
t("loescher", "El Borrador", "The Eraser", "Solo viene si se le llama. Las ocho páginas cotidianas dicen cómo.", "It only comes when called. The eight everyday pages say how.",
  "Es una hoja en blanco, y en blanco apenas se le hiere. Una tinta lo mancha diez segundos y lo deja al descubierto, sobre todo a otros sellos, pero la misma dos veces seguidas se la limpia: alterna. Cuando se alza en su círculo va a borrar las huellas y un sello de tu barra. Mánchalo antes y quedará aturdido, o sal del círculo. Lo que borra vuelve al vencerlo. Deja la pluma blanca, que dibuja sin gastar tinta.",
  "It is a blank sheet, and while blank it is barely hurt. Ink stains it for ten seconds and lays it open, above all to other sigils, but the same ink twice in a row wipes it clean: alternate. When it rises inside its circle it will erase traces and one sigil from your hotbar. Stain it first and it is stunned, or leave the circle. What it erases returns when it falls. It leaves the white quill, which draws without using ink.")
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
      f"{de} Es compuesto: {a} + {b}. Lleva tinta {a} a un grifo del que salga {b}, o tinta {b} a uno del que salga {a}. Un decantador también los combina.",
      f"{dn} A compound: {a} + {b}. Bring {a} ink to a tap that pours {b}, or {b} ink to one that pours {a}. A decanter combines them too.")

DIBUJA = ("Dibuja este trazo con la pluma, con papel y tinta a mano.", "Draw this stroke with the quill, keeping paper and ink at hand.")
HECHIZO = {
    "pfeil": ("Flecha", "Arrow", "Lanza un proyectil o rayo en línea recta.", "Fires a bolt or ray in a straight line."),
    "bluete": ("Flor", "Bloom", "Estalla alrededor de ti.", "Bursts all around you."),
    "mantel": ("Manto", "Cloak", "Actúa sobre ti.", "Acts on yourself."),
    "spur": ("Huella", "Trace", "Se coloca en el suelo y salta cuando alguien lo pisa.", "Is laid on the ground and springs when stepped on."),
}
for k, (ne, nn, de, dn) in HECHIZO.items():
    t(f"siegel/{k}", ne, nn, "Se estudia aquí, o lo enseña una página de sello, quizá en un atelier.", "Study it here, or let a sigil page, perhaps in an atelier, teach you.",
      f"Sello de hechizo. {de} El elemento de la tinta decide el efecto. {DIBUJA[0]} La varita puede lanzarlo sin gastar papel.",
      f"A spell sigil. {dn} The ink element decides the effect. {DIBUJA[1]} The wand can cast it without paper.")
GOLEM = {
    "ernte": ("Cosecha", "Harvest", "Un gólem pequeño cosecha y replanta planta a planta. Un coloso cosecha de 3x3 en 3x3 y hace crecer el campo.", "A small golem harvests and replants one by one. A colossus harvests 3x3 patches and makes the field grow."),
    "faeller": ("Leñador", "Feller", "Un gólem pequeño tala tronco a tronco y replanta. Un coloso derriba el árbol entero y replanta.", "A small golem chops log by log and replants. A colossus brings down the whole tree and replants."),
    "wacht": ("Guardia", "Watch", "Un gólem pequeño pelea cuerpo a cuerpo. Un coloso golpea en área y lanza lejos a los enemigos.", "A small golem fights hand to hand. A colossus strikes an area and sends enemies flying."),
    "traeger": ("Porteador", "Carrier", "Un gólem pequeño recoge objetos y los lleva al cofre. Un coloso atrae todo lo que hay cerca.", "A small golem picks up items and takes them to a chest. A colossus draws in everything nearby."),
    "hirte": ("Pastor", "Shepherd", "Un gólem pequeño esquila y cría animales. Un coloso reúne a los que se alejan.", "A small golem shears and breeds animals. A colossus herds back the strays."),
    "grube": ("Cantera", "Quarry", "Un gólem pequeño pica las menas visibles. Un coloso excava una cantera por capas.", "A small golem mines exposed ores. A colossus digs a quarry layer by layer."),
    "laterne": ("Farol", "Lantern", "Un gólem pequeño pone antorchas en lo oscuro. Un coloso ilumina y marca a los monstruos.", "A small golem places torches in the dark. A colossus lights up and marks monsters."),
}
for k, (ne, nn, de, dn) in GOLEM.items():
    t(f"siegel/{k}", ne, nn, "Se estudia aquí, o lo enseña una página de sello, quizá en un atelier.", "Study it here, or let a sigil page, perhaps in an atelier, teach you.",
      f"Sello de gólem: dibújalo delante de uno o úsale el papel en el pecho. {de}",
      f"A golem sigil: draw it and use the paper on a golem's chest. {dn}")
ALLTAG = {
    "trocknen": ('Secar', 'Drying', 'Los marineros vuelven siempre empapados.', 'Sailors always come home soaked.', 'Seca la ropa de un soplo, apaga lo que se te haya prendido y deja como nuevas las esponjas que tengas cerca.', 'Dries your clothes in one puff, puts you out if you are burning and wrings out any sponge nearby.'),
    "wiese": ('Prado', 'Meadow', 'En las casas de la llanura saben hacer brotar un jardín.', 'In the houses of the plains they can make a garden bloom.', 'Hace brotar un puñado de flores en la hierba que te rodea. Nadie sabe quién lo inventó, pero debía de querer a alguien.', 'Makes a handful of flowers bloom in the grass around you. Nobody knows who came up with it, but they must have loved someone.'),
    "tee": ('Té', 'Tea', 'Donde nieva, algo caliente vale más que el oro.', 'Where it snows, something hot is worth more than gold.', 'Convierte en té la botella de agua que lleves en la otra mano. Reconforta un poco y quita el frío.', 'Turns the water bottle in your other hand into tea. It comforts a little and drives off the cold.'),
    "omelett": ('Tortilla', 'Omelette', 'Pregunta a los carniceros, o a quien cocina en un puesto de guardia.', 'Ask the butchers, or whoever cooks at an outpost.', 'Lanza al aire una pieza cruda de tu otra mano: sube, da la vuelta y baja hecha. Un huevo baja en tortilla.', 'Tosses one raw piece from your other hand: it goes up, flips over and comes down cooked. An egg comes down as an omelette.'),
    "streicheln": ('Caricia', 'Petting', 'En la sabana se saluda así a los animales. En las mazmorras, alguien lo echaba de menos.', 'On the savanna they greet animals this way. In the dungeons, someone missed it.', 'Acaricia a distancia a todos los animales que tengas cerca. Ellos sabrán quién ha sido.', 'Pets every animal nearby from a distance. They will know who it was.'),
    "sterne": ('Estrellas', 'Stars', 'En el desierto, de noche, solo hay una cosa que mirar.', 'In the desert, at night, there is only one thing to look at.', 'Enciende un cielo pequeño sobre tu cabeza y te cuenta qué día es y cuánto falta para que cambie la luz.', 'Lights a small sky above your head and tells you what day it is and how long until the light turns.'),
    "knopf": ('Botón perdido', 'Lost button', 'En las minas abandonadas se perdió de todo.', 'All sorts of things were lost in the abandoned mines.', 'Tiende un hilo de luz hasta lo que se te haya caído más cerca, y te dice qué es.', 'Draws a thread of light to the nearest thing you dropped, and tells you what it is.'),
    "farbe": ('Color', 'Colour', 'Un pastor se aburrió de tanto blanco.', 'A shepherd grew tired of so much white.', 'Cambia de color la lana que miras o la oveja más cercana. El color lo elige ella.', 'Changes the colour of the wool you look at, or of the nearest sheep. The sheep picks the colour.'),
}
for k, (ne, nn, pe, pn, de, dn) in ALLTAG.items():
    t(f"alltag/{k}", ne, nn, pe + " También puede aparecer en un atelier.", pn + " It may turn up in an atelier too.",
      f"Un hechizo cotidiano. {de} La página no se gasta.", f"An everyday spell. {dn} The page is never used up.")
t("geheimnis", "Lo que hay entre líneas", "Between the lines", "Quien reúna las ocho páginas cotidianas leerá lo que nadie escribió.", "Whoever gathers the eight everyday pages will read what nobody wrote.",
  "Las ocho páginas, juntas, dicen algo más: ninguna sirve para vencer a nadie, y por eso el Borrador las dejó para el final. Acude a lo dibujado, y se le puede llamar. Pon cuatro huellas a dos pasos de un punto, una por lado, y usa en ese punto una hoja en blanco: un papel entre dos papeles emborronados, con tinta Silber arriba y tinta Leere abajo. Vendrá a borrarlo todo.",
  "Together the eight pages say something else: none of them can defeat anyone, and that is why the Eraser left them for last. It comes to whatever is drawn, and it can be called. Lay four traces two steps from one spot, one on each side, and use a blank sheet on that spot: paper between two blotted papers, Silber ink above and Leere ink below. It will come to erase everything.")
PISTA_MARCA = ("Ocho puntos rodean el dibujo. Este se estudia, o lo enseña una página de atelier.", "Eight points surround the drawing. This one can be studied, or a page from an atelier will teach it.")
MARCA = {
    "weit": ("Lejos (arriba)", "Far (top)", "Sellos: el doble de alcance.", "Spells: twice the reach.",
             "Gólems: buscan trabajo el doble de lejos.", "Golems: look for work twice as far."),
    "schnell": ("Deprisa (arriba a la derecha)", "Quick (top right)", "Sellos: la mitad de espera.", "Spells: half the cooldown.",
                "Gólems: descansan la mitad entre tareas.", "Golems: rest half as long between tasks."),
    "lang": ("Duradero (derecha)", "Lasting (right)", "Sellos: los efectos duran dos veces y media.", "Spells: effects last two and a half times as long.",
             "Gólems: su mejora alcanza también a ti, a tus animales y a tus otros gólems cercanos.", "Golems: their bonus also reaches you, your pets and your other golems nearby."),
    "doppelt": ("Doble (abajo a la derecha)", "Twofold (bottom right)", "Sellos: se repiten al segundo, y los dos golpes son más flojos.", "Spells: repeat a second later, both hits weaker.",
                "Gólems: hacen dos tareas seguidas antes de descansar.", "Golems: do two tasks in a row before resting."),
    "breit": ("Ancho (abajo)", "Wide (bottom)", "Sellos: más radio; la flecha salpica y llega menos lejos.", "Spells: wider; the arrow splashes and flies less far.",
              "Gólems: cada acción abarca más.", "Golems: each action covers more."),
    "sanft": ("Suave (abajo a la izquierda)", "Gentle (bottom left)", "Sellos: sin daño ni destrozos.", "Spells: no damage and no breakage.",
              "Gólems: no pelean, talan ni pican; solo recogen y cuidan.", "Golems: no fighting, felling or mining; they only gather and tend."),
    "stark": ("Fuerte (izquierda)", "Strong (left)", "Sellos: más fuertes, duran menos y hay que esperar más.", "Spells: stronger, shorter, with a longer cooldown.",
              "Gólems: golpean y pican más fuerte, y descansan más.", "Golems: hit and mine harder, and rest longer."),
    "still": ("Callado (arriba a la izquierda)", "Silent (top left)", "Sellos: sin ruido ni brillo.", "Spells: no sound or glow.",
              "Gólems: trabajan en silencio.", "Golems: work in silence."),
}
for k, (ne, nn, he, hn, ge, gn) in MARCA.items():
    t(f"rand/{k}", ne, nn, *PISTA_MARCA,
      f"Marca de borde. Tras trazar un sello, pulsa su punto; caben tres, sin juntar opuestas, y cada una gasta un trazo más. {he} {ge}",
      f"An edge mark. After drawing a sigil, click its point; three fit, never opposite ones, and each costs one more stroke. {hn} {gn}")
t("carboncillo", "El carboncillo", "The charcoal stick",
  "Antes de la tinta, un palo quemado.", "Before ink, a burnt stick.",
  "Lo más tosco para dibujar. No necesita tinta: con papel saca hechizos sin elemento, de solo dos usos, frente a los ocho de la tinta. No admite marcas, no sirve para gólems ni escribe sobre cobre, pero con él se aprende a dibujar. Da para dieciséis dibujos.",
  "The crudest way to draw. It needs no ink: on paper it makes spells with no element and only two uses, against eight with ink. It takes no marks, will not do for golems and cannot write on copper, but it is how one learns to draw. It lasts sixteen drawings.")
t("plumin", "Pluma de cobre", "Copper-nib quill",
  "A una buena pluma le cunde la tinta.", "A good quill makes ink go further.",
  "Una pluma con punta de cobre y un poco de amatista. Hace lo mismo que la corriente y gasta la mitad de tinta, tanto al dibujar como al inscribir.",
  "A quill with a copper nib and a touch of amethyst. It does all an ordinary one does with half the ink, both for drawing and for inscribing.")
t("kristallast", "Rama con esquirla", "Shard twig",
  "Un palo, una cuerda y algo que brilla.", "A stick, some string and something that glows.",
  "La primera varita. Lanza los hechizos que sepas con el elemento de su esquirla y sin gastar papel. Tiene doce de carga, no se puede recargar y al final se parte. Agáchate y úsala para cambiar de sello.",
  "The first wand. It casts the spells you know with the element of its shard, spending no paper. It holds twelve charge, cannot be recharged and breaks in the end. Sneak and use it to switch sigils.")
t("silberstab", "Vara de plata", "Silver staff",
  "Madera del árbol único y un cristal entero.", "Wood from the one tree, and a whole crystal.",
  "Lo mejor que se puede empuñar: 160 de carga y hasta tres marcas de borde. Pide un cristal entero, arrancado con toque de seda. Para ponerle las marcas, agáchate y úsala con un papel marcado en la otra mano.",
  "The finest thing to wield: 160 charge and up to three edge marks. It takes a whole crystal, picked with silk touch. To give it marks, sneak and use it with a marked paper in your other hand.")
t("klecks", "Papel emborronado", "Blotted paper", "Nadie acierta todos los trazos a la primera.", "Nobody gets every stroke right first time.",
  "Un papel emborronado. Sale si el trazo no coincide con ningún sello aprendido, y la tinta se gasta igual. Tiene un efecto al azar, entre travieso e inofensivo.",
  "A smudged paper. You get one when a stroke matches no sigil you know, and the ink is still spent. Its effect is random, somewhere between harmless and mischievous.")
t("spur", "Huella en el suelo", "Trace on the ground", "Deja un sello donde alguien vaya a pisar.", "Leave a sigil where someone will tread.",
  "La marca plana que deja el sello Huella. Espera en el suelo y salta al pisarla. Su efecto depende del elemento de la tinta, así que conviene recordar dónde la pusiste.",
  "The flat mark left by the Trace sigil. It waits on the ground and springs when stepped on. Its effect depends on the ink element, so remember where you put it.")
t("zwilling", "Hechizos gemelos", "Twin spells", "Dos hechizos que se cruzan en el aire dejan de ser dos.", "Two spells that cross in the air stop being two.",
  "Cada flecha deja un momento su estela. Si otra la cruza y sus elementos combinan, se funden y estalla el compuesto: Feuer y Wind dan Blitz. Vale con otro mago, con un gólem en guardia o contigo mismo, con la varita en una mano y un papel en la otra. Las marcas de los dos se suman.",
  "Each arrow leaves its trail for a moment. If another crosses it and their elements combine, they merge and the compound bursts: Feuer and Wind make Blitz. It works with another mage, with a golem on watch, or alone, with the wand in one hand and a paper in the other. Marks from both add up.")
t("kristallstab", "Varita de cristal", "Crystal wand", "Un bastón que bebe de los cristales.", "A rod that drinks from crystals.",
  "Varita con punta de oro y 64 de carga. Lanza los hechizos aprendidos sin gastar papel. Agáchate y úsala para cambiar de sello; si llevas en la otra mano un papel con una marca de borde, se queda con ella. Se recarga en un círculo resonante.",
  "A wand with a gold tip and 64 charge. It casts the spells you know without spending paper. Sneak and use it to switch sigils; with a paper bearing one edge mark in your other hand, it takes the mark. Recharge it in a resonant circle.")

PONER = ("Para despertarlo, dibuja ante él un sello de gólem o úsale el papel en el pecho; agachado y con la mano vacía se lo quitas. El elemento de la tinta le da una mejora.",
         "To wake it, draw a golem sigil facing it or use the paper on its chest; sneak with an empty hand to take it back. The ink element grants it a bonus.")
for k, ne, nn, pe, pn, de, dn in [
        ("lehmling", "Gólem de barro", "Clay golem", "El barro puede ponerse de pie.", "Clay can stand up.", "Gólem de arcilla de tamaño humano.", "A human sized clay golem."),
        ("silberling", "Gólem de plata", "Silver golem", "La madera de plata sirve para algo más que tinta.", "Silver wood is good for more than ink.", "Gólem de madera de plata de tamaño humano.", "A human sized silver wood golem."),
        ("steinriese", "Gólem de piedra", "Stone golem", "Un gigante de piedra espera a su constructor.", "A stone giant waits for its builder.", "Coloso de piedra de 3x3x3: necesita sitio.", "A 3x3x3 stone colossus: it needs room."),
        ("eichenriese", "Gólem de roble", "Oak golem", "Un roble con piernas largas.", "An oak with long legs.", "Coloso de roble de 3x3x3: necesita sitio.", "A 3x3x3 oak colossus: it needs room.")]:
    t(f"golem/{k}", ne, nn, pe, pn, f"{de} {PONER[0]}", f"{dn} {PONER[1]}")

t("golem/minero", "Gólem minero", "Miner golem", "En la mina hay algo que echa humo y no es fuego.", "Something in the mine is smoking, and it is not a fire.",
  f"Armadura de cobre y acero, con una herramienta en cada puño. Con el sello de cantera pica el doble y descansa menos. Despierto, alumbra. {PONER[0]}",
  f"Copper and steel armour, with a tool in each fist. With the quarry sigil it digs twice as much and rests less. While awake, it gives light. {PONER[1]}")
t("golem/barrenero", "Gólem barrenero", "Driller golem", "Un gólem con brocas en lugar de manos.", "A golem with drills instead of hands.",
  f"Cobre y hierro, con tres brocas: una en cada brazo y otra en la cabeza. Con el sello de cantera arranca tres menas de un golpe, pero no alumbra ni descansa menos. {PONER[0]}",
  f"Copper and iron, with three drills: one on each arm and one on the head. With the quarry sigil it breaks three ores per blow, but it gives no light and rests as long as any other. {PONER[1]}")
t("tamanos", "Tamaños de gólem", "Golem sizes", "Un gólem puede crecer.", "A golem can grow.",
  "En la mesa, el gólem con 2, 4, 6 u 8 de su material pasa al tamaño siguiente: arcilla, madera de plata, piedra, tronco de roble, pizarra profunda o lingotes de cobre. El diminuto cabe por un hueco de un bloque; el grande y el coloso trabajan a lo bestia. Cuanto mayor es, más vida tiene, más carga lleva y más lejos busca.",
  "On the crafting table, a golem plus 2, 4, 6 or 8 of its material grows one size: clay, silver wood, stone, oak log, deepslate or copper ingots. The tiny one fits through a one-block gap; the large and the colossal work with brute force. The bigger it is, the more health it has, the more it carries and the farther it searches.")

t("golemtracht", "Ropa de gólem", "Golem clothing", "Un gólem con sombrero trabaja mejor. O eso parece.", "A golem with a hat works better. Or so it seems.",
  "Usa la prenda sobre un gólem para vestirlo; agachado y con la mano vacía le quitas primero el sello y luego la ropa. El sombrero de paja hace cosechar más; el casco de minero, picar el doble; la mochila, llevar el triple. La bufanda solo abriga, y toma el color de su tinta.",
  "Use a garment on a golem to dress it; sneak with an empty hand to take the sigil first and then the clothes. The straw hat brings bigger harvests; the miner's helmet mines twice as much; the backpack carries three times as much. The scarf is just warm, in the colour of its ink.")
LEVANTA = ("Se construye en 3x3x3 con bloques normales; toca cualquiera de ellos con la pluma y {0} encima. Al romperla recuperas los bloques.",
           "Build it as a 3x3x3 of ordinary blocks, then touch any of them with the quill while carrying {0}. Breaking it gives the blocks back.")
for k, ne, nn, pe, pn, de, dn in [
        ("mondkolben", "Matraz lunar", "Moon flask", "Un matraz tan grande como una cabaña, con forma de luna.", "A flask as big as a hut, shaped like the moon.",
         "Hace lo mismo que el decantador con mucha más reserva, tolvas y sin gastar combustible.", "Does what the decanter does with far more storage, hopper input and no fuel needed."),
        ("glutschlund", "Fauces de ascuas", "Ember maw", "Una boca de brasas que come por montones.", "A mouth of embers that eats in heaps.",
         "Lanza cosas dentro y las funde por lotes, a veces con una pepita de más.", "Throw things in and it smelts them in batches, sometimes with a bonus nugget."),
        ("klangkreis", "Círculo resonante", "Resonant circle", "Un anillo de piedra y cristal que zumba.", "A ring of stone and crystal that hums.",
         "Sostiene tu varita y la recarga con lo que le traen los cristales guía.", "Holds your wand and recharges it with what guide crystals bring.")]:
    tinta = ("tinta Metall", "Metall ink") if k == "mondkolben" else ("tinta Silber", "Silber ink")
    t(f"struktur/{k}", ne, nn, pe, pn, f"{de} {LEVANTA[0].format(tinta[0])}", f"{dn} {LEVANTA[1].format(tinta[1])}")
t("leitkristall", "Cristal guía", "Guide crystal", "La magia también puede viajar de cristal en cristal.", "Magic can travel from crystal to crystal too.",
  "Repetidor que canaliza la magia en un haz visible. Con la varita, toca primero el origen y luego el destino, a 16 bloques como mucho. Lleva la carga de los cristales cercanos hasta el círculo resonante.",
  "A relay that channels magic as a visible beam. With the wand, touch the source and then the target, up to 16 blocks apart. It carries charge from nearby crystals to the resonant circle.")

java = (RAIZ / "src/main/java/silbertinte/buch/Reisebuch.java").read_text(encoding="utf-8")  # cada entrada de Java necesita textos, y al reves
lista = re.findall(r"^ {8}(?:mundo|tintas|cobre|sellos|cristales|golems|alltag) (\S+) \S+(?: \d \S+)?$", java, re.M)
assert len(lista) == len(set(lista)) and set(lista) == T.keys(), f"sin texto o sobrantes: {set(lista) ^ T.keys()}"
assert {f"element/{e}" for e in ELEMENTOS} | {f"siegel/{s}" for s in SIEGEL} <= T.keys()

es = {"item.silbertinte.reisebuch": "Cuaderno de viaje", "reisebuch.silbertinte.capa": "Capa %s", "reisebuch.silbertinte.apuntes": "Apuntes: %s",
      "reisebuch.silbertinte.practica": "Práctica: %s · %s", "reisebuch.silbertinte.antes": "Antes hay que saber: %s", "reisebuch.silbertinte.estudiar": "Estudiar (%s)", "reisebuch.silbertinte.falta": "Te falta: %s de %s", "reisebuch.silbertinte.practicar": "Practica esta rama: %s de %s"}
en = {"item.silbertinte.reisebuch": "Travel Notebook", "reisebuch.silbertinte.capa": "Layer %s", "reisebuch.silbertinte.apuntes": "Notes: %s",
      "reisebuch.silbertinte.practica": "Practice: %s · %s", "reisebuch.silbertinte.antes": "You must know first: %s", "reisebuch.silbertinte.estudiar": "Study (%s)", "reisebuch.silbertinte.falta": "Not enough: %s of %s", "reisebuch.silbertinte.practicar": "Practise this branch: %s of %s"}
for k, a, b in [("mundo", "Mundo", "World"), ("tintas", "Tintas", "Inks"), ("cobre", "Cobre", "Copper"), ("sellos", "Sellos", "Sigils"), ("cristales", "Cristales", "Crystals"), ("golems", "Gólems", "Golems"), ("alltag", "Cotidianos", "Everyday")]:
    es[f"reisebuch.silbertinte.kategorie.{k}"], en[f"reisebuch.silbertinte.kategorie.{k}"] = a, b
for id, v in T.items():
    c = "reisebuch.silbertinte." + id.replace("/", ".")
    es[c], en[c], es[c + ".pista"], en[c + ".pista"], es[c + ".texto"], en[c + ".texto"] = v
fragmento("buch", es, en)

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

r = random.Random(7)
gruesa = Image.new("L", (17, 17))
gruesa.putdata([r.randrange(256) for _ in range(17 * 17)])
manchas = gruesa.resize((256, 256), Image.BICUBIC)
papel = Image.new("RGB", (256, 256))
papel.putdata([tuple(max(0, min(255, c + (m - 128) // 14 + g)) for c in (214, 227, 243))
               for m, g in ((manchas.getpixel((x, y)), r.choice((-5, -2, 0, 0, 0, 2, 3))) for y in range(256) for x in range(256))])
for _ in range(260):
    x, y = r.randrange(250), r.randrange(256)
    for i in range(r.randrange(2, 6)):
        papel.putpixel((x + i, y), mezcla(papel.getpixel((x + i, y)), (120, 140, 180), .22))
textura("gui/reisebuch", papel)

escribir(f"data/{ID}/recipe/reisebuch.json", {"type": "minecraft:crafting_shapeless", "category": "misc",
    "ingredients": ["minecraft:book", "minecraft:lapis_lazuli"], "result": {"id": f"{ID}:reisebuch"}})
print(f"reisebuch: {len(T)} entradas")
