# Silbertinte: diseño del prototipo

Mod original de magia para Minecraft 26.3 con Forge 66.1.13. Toma ideas de juego de dos géneros
(alquimia de esencias y magia dibujada), pero todo lo que se ve, se lee y se oye es propio:
nombres, sellos, texturas, modelos y textos. No se copia nada de otras obras.

El juego está en español e inglés. **Solo los elementos llevan nombre en alemán** (`unir.py` lo comprueba).
Los ids internos siguen en alemán para no romper partidas; en este documento se usan los ids:

| Id | En el juego | Id | En el juego |
|---|---|---|---|
| `dekanter` | Decantador | `mondkolben` | Matraz lunar |
| `kupferrohr` | Tubería de cobre | `glutschlund` | Fauces de ascuas |
| `rohrventil`, `rohrfilter` | Válvula, Filtro | `klangkreis` | Círculo resonante |
| `tintenglas` | Bote de tinta | `leitkristall` | Cristal guía |
| `feder` | Pluma | `silberhain` | Arboleda de plata |
| `klecks` | Papel emborronado | `klecksling` | Borrón vivo |
| `kristallstab` | Varita de cristal | `loescher` | El Borrador |
| `reisebuch` | Cuaderno de viaje | `leeres_blatt`, `weissfeder` | Hoja en blanco, Pluma blanca |

## 1. Elementos (`Element`)

La tinta base sale del árbol de plata. Después se le adhiere un elemento.

| Id | Qué es | Color | Se obtiene |
|---|---|---|---|
| `silber` | base neutra | `#D8E4F0` | decantar tronco de plata |
| `feuer` | fuego | `#FF6B35` | primario |
| `wasser` | agua | `#2E86DE` | primario |
| `erde` | tierra | `#8D6E4B` | primario |
| `wind` | aire | `#BFF0D4` | primario |
| `licht` | luz | `#FFE066` | primario |
| `ordnung` | orden | `#F4F1FF` | primario |
| `zerfall` | descomposición | `#5B4B6B` | primario |
| `blitz` | rayo | `#9D7BFF` | feuer + wind |
| `frost` | hielo | `#8FE3FF` | wasser + wind |
| `metall` | metal | `#A9B4BD` | erde + ordnung |
| `leben` | vida | `#5FD068` | erde + wasser |
| `leere` | vacío | `#2B1B4D` | wind + zerfall |
| `zeit` | tiempo | `#E0A84F` | licht + ordnung |

Un objeto suelta esencia si está en la etiqueta `silbertinte:essenz/<elemento primario>`.

## 2. Tinta y cobre (`alchemie`)

**Tintero** vacío, con agua, de tinta común y uno por elemento. La durabilidad es la tinta que queda (32 trazos). Al agotarse vuelve a ser tintero vacío.

De lo tosco a lo fino. Un tronco de plata son 8 de agua y 8 de tinta; un tintero lleno son 8.

1. **Alambique de Minecraft sobre un `hornillo`** (este se fabrica; el alambique también, con cobre). El hornillo hace de polvo de blaze. Agua + carbón: tinta común. Tinta común + tronco de plata: tinta `silber` aguada, 8 trazos por tintero (un tronco: 24).
2. **Piezas inscritas** (`Inschrift`): la pluma sobre un bloque de cobre, o sobre la pieza anterior, abre la rejilla. El servidor valida trazo, tinta, distancia y material; un borrón cuesta un trazo.

| Pieza | Sobre | Tinta y trazos | Qué hace |
|---|---|---|---|
| `llave_magica` | cobre | silber 4 | bloque de cobre → 16 tuberías (única receta); gira piezas y agachado las desmonta |
| `grifo` (2) | cobre | silber 4 | única salida a mano: tintero, tinta, cubo; abierto, 8 cada medio segundo a lo de abajo |
| `alambique` | cobre | silber 8 | visor con agua y tinta; 64 de cada; tronco sin agua = carbón; esencias: 2 de tinta; comparador |
| `embudo` | cobre | silber 8 | guarda madera y echa la justa para el agua |
| `extractor` | cobre | silber 8 | se traga una fuente (64) y la empuja, 8 por segundo |
| `cristal_de_agua` | cobre | wasser 12 | siempre una fuente encima; con la mano se duerme |
| `hornillo_brasas` | hornillo | feuer 12 | el doble de calor |
| `embudo_viento` | embudo | wind 12 | atrae lo que cae y admite esencias |
| `deposito` | tintenglas | erde 12 | 1024 unidades, por todas las caras |
| `dekanter` | alambique sobre hornillo | ordnung 16 | une los dos: sin agua, separa esencias |
| `hornillo_eterno` | hornillo_brasas | blitz 24 | sin combustible |
| `bomba` | extractor | metall 24 | vacía el recipiente de abajo; doble ritmo |
| `manantial` | cristal_de_agua | leben 24 | agua de la nada, 16 por segundo |

3. **`dekanter`**, 1x1x2 con fuego propio:
   - Hornillo: quema lo mismo que un horno y solo enciende si hay algo que destilar y cabe.
   - Embudo: tronco de plata suma tinta base; objeto con esencia suma ese elemento. Uno por segundo.
   - Lo que es combustible y esencia va al embudo si se usa arriba y al hornillo si se usa abajo.
   - Válvula: automática (por defecto; al adherir, el más abundante), un elemento, o un compuesto posible (gasta uno y uno). Si lo elegido se agota, espera.
   - Tuberías: por detrás y los lados da tinta a los botes, hasta 8 por segundo y sin fuego.
   - Tolvas: por arriba al embudo, por los lados de abajo al hornillo; por debajo sacan el cubo vacío.
4. **`mondkolben`**: multibloque, sección 6. Se despierta con tinta `metall`.

La madera de plata ya no arde en ningún hornillo. Los líquidos (`Liquido`) son agua y los catorce elementos; lo que los guarda es una `Vasija`.

## 3. Sellos (`Siegel`)

Se dibujan con la **Feder** (pluma) sobre papel, uniendo puntos de una rejilla de 3x3 (0 a 8, de izquierda a derecha y de arriba abajo).
Da igual el orden y el sentido: cuenta el conjunto de líneas. Solo sale un sello aprendido.
Un trazo erróneo gasta tinta y da un **papel emborronado** de efecto aleatorio.

De hechizo (el elemento de la tinta decide el efecto):

- `pfeil`: proyectil o rayo en línea recta.
- `bluete`: explosión alrededor.
- `mantel`: efecto sobre uno mismo.
- `spur`: se coloca en el suelo y salta al pisarlo.

De gólem (el tamaño decide cómo se hace el trabajo):

| Sello | Tamaño humano | Coloso de 3x3x3 |
|---|---|---|
| `ernte` | cosecha y replanta una a una | cosecha 3x3 y hace crecer el campo |
| `faeller` | tala tronco a tronco y replanta | derriba el árbol entero y replanta |
| `wacht` | pelea cuerpo a cuerpo | golpe de área que lanza a los enemigos |
| `traeger` | recoge objetos y los lleva al cofre | atrae todo lo que hay cerca |
| `hirte` | esquila y cría | reúne a los animales que se alejan |
| `grube` | pica menas visibles | excava una cantera por capas |
| `laterne` | pone antorchas en zonas oscuras | ilumina y marca monstruos |

El elemento de la tinta también da al gólem una mejora pasiva.

## 4. Gólems

Brazos cortos y piernas largas. Inertes y encorvados hasta recibir un sello de gólem en el pecho.

Tamaño humano:

- `lehmling` (arcilla): una vasija que anda. Panza de ánfora, asas por hombros y tapa ladeada por sombrero; dentro de la boca, dos ojos. Lleva una grieta cosida con lañas y, en la espalda, la mano de quien lo modeló. Se bambolea y la tapa le baila. Apagado, el pequeño se sienta con las piernas estiradas y cierra la tapa; el ancho, el grande y el coloso se cierran como un bloque, con los pies dentro, los puños contra el tronco y la cabeza metida, y al despertar se abren por ese orden, en golpes bruscos: un salto, los brazos y la tapa. Pega girando la vasija sobre las piernas con el brazo estirado, sin apartar los ojos del enemigo. Los demás tamaños son otras vasijas, siempre con la tapa por la que asoma la tinta: el diminuto, un tarro de galletas; el ancho, una vasija Jomon con la planta de un guerrero Gormiti: cuello alto con la cara hundida, dos losas por pecho, llamas en la espalda y los hombros, antebrazos cuarteados con una púa; el grande, una tinaja de Cnosos con el cuerpo de Golett: panza redonda atada con sogas, tapa de pico, brazos finos, puños enormes con una greca y pies de bloque; el coloso, de cuatro bloques, un guerrero haniwa con el porte de Golurk: hombros de bola en punta con una luz, brazos finos, puños de roca, cinchas en muñecas y tobillos, faldón plisado y una grieta en el pecho por la que asoma la luz, cosida con lañas. La pintura busca caras grandes y tranquilas con pocas marcas fuertes: engobe que chorrea desde el borde y barro cuarteado solo en los puños.

  Suena a barro en todo lo que hace, en los cinco tamaños: al arrastrarse, al encajar la tapa, al andar, al despertar, al salir la tinta, al golpear, al agrietarse y al romperse. Cuanto mayor, más grave.
- `silberling` (madera de plata): sale de una planta, y cada tamaño es una fase del árbol, con menos savia y más madera que el anterior. El diminuto es una semilla que germina: casi todo savia, con la cáscara en la cabeza, dos hojitas y un punto de luz en vez de sello. El pequeño es un brote: una bola de savia con dos brazos pegados a la barriga y una hoja grande que brilla y lleva el sello. El ancho va aparte, es un tocón: la savia lo levanta, le da la vuelta y se lo pone de casco. El grande es un brinzal: la savia ya es solo la barriga, encerrada entre ramas, con puños de savia y piernas de raíz. El coloso es un árbol joven: la bola del principio vive en el hueco del tronco, y las manos son savia agarrada por raíces. Los tres primeros se deslizan como caracoles, dejan un rastro de tinta y pelean estirando los puños; los otros dos andan con las raíces y pivotan antes de golpear. Inerte o en reposo es la planta en un charco oscuro, con la hoja encendida; al despertar, el charco se vuelve azul y la savia sube y cuaja. Al morir se deshace la savia, queda la planta, se seca y desaparece.

Los otros cuatro toman ideas de los Gormiti y tienen un modelo distinto en cada tamaño (de 1x1x1 a 3x3x3):

- `steinriese` (piedra; pueblos de la Tierra y del Cristal): cuanto más grande, más piedras lleva encima, y la tinta las une. Bivalvo, dos losas con bisagra que andan sobre un guijarro, con musgo solo en la de arriba y los ojos en la rendija; muro, dos bloques de losas con el bivalvo encima: cada losa es un miembro, y los guijarros del pie, caderas, codos, rodillas y puños; hay cuatro modelos, según cuántos guijarros lleva a cada lado, despierta erosionándose, y del reposo sale abriéndose, con las piedras unidas por la tinta; bastión, un bloque de 2x2x1 con el bivalvo encima, cuyos costados son los brazos y guardan dentro las piernas; cantera, un cubo de 2x2x2 hecho de rocas sueltas, con los costados por brazos, y bajo una piedra que se levanta, la tinta y los ojos; peñasco, lo mismo en 3x3x3 y con más rocas: dos patas detrás, hombros dobles y dos espolones en la espalda.
- `eichenriese` (roble; pueblo del Bosque): piernas acampanadas de hojas con garras. Seta; flor carnívora, con un cepo y un látigo; piña; cañón, con dos troncos huecos al hombro; señor del roble, con barba de hojas, puño de capullo y liana de guerra.
- `minero` (cobre y acero; pueblos del Metal, la Lava y el Magma): armadura por piezas con la colada en las grietas, chimeneas que echan humo y una herramienta por puño. Vigía, con ojos de buey; cuchilla, con yelmo de hojas; fauces, con la boca en vertical en el pecho; clamor, con un horno por boca; rey de la forja, con cuernos de guadaña, broca y martillo.
- `barrenero` (cobre y hierro; Prismagon y Skorpios): gorila flaco con barrenas por cabeza y brazos. Giran despacio al despertar y a fondo al picar. Arranca tres menas de un golpe.

El detalle va en la forma y la silueta; la piel es lisa, de pocos tonos cercanos (`herramientas/golems/` y `herramientas/figuras/`).
Ojos, juntas y sello brillan con el color del elemento, también de noche. El trazo sale de una sola hoja común, `siegel.png`.

Clic con sello: lo instala. Agachado con la mano vacía: lo retira y el gólem se apaga.

## 5. Cristales, varitas y canalizado

- Siete cristales, uno por elemento primario. Sueltan **esquirlas**. Son modelos 3D (`herramientas/kristalle.py`) que brotan de un mogote con la textura de la roca donde están pegados: piedra, pizarra profunda, granito, diorita, andesita o toba. Cada uno crece a su manera: Feuer en lenguas, Wasser en gotas, Erde en cubos, Wind en agujas peinadas, Licht en estrella, Ordnung en columnas iguales y Zerfall en columnas partidas.
- Salen en vetas de uno a tres, en suelo, pared o techo de cueva y en roca al aire. El elemento depende de la altura (hasta 60 bloques arriba o abajo de la suya) y cuatro veces más si la roca es la suya (`welt/Kristalle.java`):

| Elemento | Altura | Su roca |
|---|---|---|
| Wind | 75 | andesita |
| Licht | 50 | diorita |
| Wasser | 30 | |
| Erde | 10 | granito |
| Ordnung | -10 | |
| Zerfall | -35 | toba |
| Feuer | -55 | |

  En el bosque de plata salen todos por igual, sobre un mogote de piedra.
- **Kristallstab** (varita): se fabrica con esquirlas, tiene elemento y carga. Lanza los sellos de hechizo aprendidos sin gastar papel. Agachado y usar: cambia de sello.
- **Leitkristall**: repetidor que canaliza la magia con un haz visible. Se enlaza con la varita (origen, luego destino). Recarga lo que haya en un Klangkreis.

## 6. Estructuras multibloque

Se construyen con bloques normales y se despiertan tocando cualquiera de sus bloques con la pluma y tinta de plata (el Mondkolben, con tinta `metall`).
Los bloques desaparecen y surge un modelo único de 3x3x3. Al romperlo se recuperan los bloques.

- **Mondkolben** (gran alambique): Dekanter de gran capacidad. Admite tolvas y no necesita rellenarse a mano.
- **Glutschlund** (horno de brasas): funde por lotes lo que se le lanza dentro, con opción a pepitas extra.
- **Klangkreis** (círculo de resonancia): imbuye varitas y las recarga desde Leitkristalle.

## 7. Bioma Silberhain

- Suelo **cian pastel** (tierra y hierba propias).
- **Un solo árbol de plata, gigantesco**, por mancha; alrededor, gran roble y robles normales.
- Hojas **celeste, cian y azul eléctrico**, con bloque propio para cada color.
- Cristales en superficie. **Ningún atelier**: están prohibidos en la Arboleda.

**Tamaño mínimo** (vale para cualquier bioma del mod, lista `Haine.BIOMAS`): no sale por casillas de clima, sino en manchas.
El mundo se divide en celdas de 1100 bloques; en una celda con centro templado y de bosque o llanura, y con todo el disco
tierra adentro y sin montañas, sale un disco de radio 210 a 330 con borde ondulado. Dentro sustituye también a los ríos;
las cuevas especiales se respetan. Solo en el preset normal (también biomas grandes y amplificado).

Medido en 8 semillas de 6000x6000 (normal): de 2 a 13 manchas enteras por semilla, área mínima 139.000 bloques², medianas de
163.000 a 307.000, máxima 344.000, la más cercana al origen entre 390 y 1500 bloques. En 300 semillas la más cercana quedó
siempre a menos de 3000 (mediana 630). Con biomas grandes el clima es 4 veces mayor y una de cada cinco semillas no tiene
ninguna a menos de 3000. Resolver los biomas de un chunk cuesta casi lo mismo que en vanilla (0,44 ms).

**El árbol de plata** es una estructura (`silbertinte:riesenbaum`, también con `/locate`), una por mancha, en suelo seco a menos
de 64 bloques de su centro: 60 a 75 bloques de alto, fuste de 7 a 9 de grueso con raíces, copa de 40 a 55. Cada uno sale de la
semilla y es algo distinto. Los demás árboles dejan sitio al pie y las torres se quedan fuera de la mancha y a más de 45 bloques de su orilla. Es **limitado**:
las hojas de plata no sueltan plantón, los gólems no lo replantan y ninguno puede talar el gigante (pasa de 600 troncos).
El plantón solo se consigue en creativo y da el árbol pequeño.

## 8. Ateliers

Dieciséis torres de mago repartidas por el mundo: ocho diseños, cada uno **con y sin anexos**. Tienen varias plantas amuebladas, atril, cofres con páginas de sellos y a veces un gólem inerte. Solo gastan materiales corrientes del mundo normal: nada de otras dimensiones ni madera de plata.

| Torre | Alto | Familia | Biomas | Con anexos |
|---|---|---|---|---|
| del sombrero (`klein`) | 34 | normal | bosques, prados, llanuras y colinas | más baja, con huerto (27) |
| de entramado (`llano`) | 49 | normal | llanuras, colinas, prados y cerezos | es un molino de tinta con cobertizo y trigal (`molino`, 33) |
| gran atelier (`hoch`) | 69 | normal | como la del sombrero, más rara | estanque en el jardín (69) |
| rota (`ruine`) | 41 | húmeda | pantanos, manglar, selvas y bosque oscuro | cabaña sobre zancos (24) |
| del faro (`faro`) | 51 | costa | playas y costa de piedra | casa del farero y muelle (42) |
| de los tejados (`taiga`) | 52 | fría | taigas, nieve y arboledas de montaña | galería porticada (39) |
| observatorio (`observatorio`) | 49 | fría | los mismos | torreta desde el suelo (49) |
| minarete (`minarete`) | 54 | cálida y árida | desierto, sabanas y tierras baldías | sala baja y patio con alberca (48) |

Cada pareja comparte biomas y sale con la misma frecuencia; la versión con anexos se llama igual acabada en `_anexo`. Las construyen `herramientas/ateliers.py` y `ateliers_anexo.py` con las piezas de `obra.py`, que se niega a usar un material prohibido y comprueba que se llega andando a cada peldaño, puerta, cofre y atril.

## 9. Reisebuch (manual)

Libro que se rellena solo. Cada entrada se desbloquea al descubrir algo; las cerradas muestran una pista.
Las entradas de sello dibujan su trazo una vez aprendido.

## 10. Randzeichen (tanda 1)

Ocho puntos rodean la rejilla de dibujo. Tras trazar el sello se marcan hasta tres con un clic.
Cada marca gasta un trazo más de tinta y se aprende con páginas de atelier. Las opuestas no se combinan.

| Punto | Marca | Hechizo | Gólem |
|---|---|---|---|
| arriba | `weit` | doble alcance (flecha, salto del vacío y pintar la huella a distancia) | busca trabajo el doble de lejos |
| arriba derecha | `schnell` | mitad de espera | descansa la mitad y vuelve a buscar antes |
| derecha | `lang` | efectos 2,5 veces más largos | su mejora pasiva llega también al dueño, sus mascotas y sus gólems cercanos |
| abajo derecha | `doppelt` | se repite al segundo; los dos golpes más flojos; la huella repite al saltar | dos tareas seguidas antes de descansar, más flojas |
| abajo | `breit` | flor más ancha; flecha que salpica y llega a tres cuartos; huella que salpica | cada acción abarca más (cosecha, recoge, pega, esquila, tala y pica de tres en tres) |
| abajo izquierda | `sanft` | sin daño ni destrozos | no pelea, tala ni pica; cosecha, recoge, cuida e ilumina |
| izquierda | `stark` | más fuerte, dura menos, más espera | golpea y pica más fuerte, descansa más |
| arriba izquierda | `still` | sin sonido ni partículas del sello (quien recibe daño se queja igual) | trabaja en silencio |

Salen 65 combinaciones válidas por sello. Lógica en `Rand`, componente `Registro.RAND`, multiplicadores en `Rand.Kraft`.
`weit` no cambia la flor ni el manto, `breit` casi no cambia el manto ni el farol pequeño. La varita de cristal lleva una marca y la vara de plata, tres.

## 11. Tuberías y botes (`rohre`)

- `kupferrohr`: tubería por las seis caras. Une aparatos (`Anschluss`) con botes.
- `rohrventil`: se cierra con la mano o con redstone (testigo y volante verdes o rojos).
- `rohrfilter`: ajustado con una tinta o una esquirla (no se gastan) solo deja pasar ese elemento; agachado y sin nada, se borra.
- `tintenglas`: un solo elemento, 128 unidades, comparador. Se llena por la tapa. También guarda agua. Se vacía con un `grifo`:
  tintero en un chorro de plata, tinta de plata; tinta de plata en otro elemento o primaria en su pareja, esa tinta o el compuesto, con los mismos trazos gastados.
  Papel reserva el bote (con una tinta en la otra mano si está vacío); al romperlo conserva contenido y etiqueta.
- Reparto (`Rohrnetz.empujar`): búsqueda en anchura de hasta 512 tuberías, sin caché ni carga de chunks. Primero los botes con ese
  elemento o su etiqueta, del más cercano al más lejano; luego un solo bote vacío. Nunca mezcla.
- El Mondkolben da por sus cuatro tomas de cobre (abajo, en el medio de cada lado), hasta 16 por segundo.

## 12. Zwillingszauber (`siegel/Zwilling`)

Dos flechas que se cruzan en 25 ticks se funden: si sus elementos combinan (`Element.mezclar`), sale el compuesto con 1,5 de fuerza, en área y con las marcas de ambas; las opuestas se anulan. Vale entre jugadores, con las dos manos o con un gólem guardián.

## 13. Golemtracht (`golem/Tracht`)

| Prenda | Sitio | Ventaja |
|---|---|---|
| `strohhut` | cabeza | mitad de las veces, una cosecha más; el coloso abona el doble |
| `grubenhelm` | cabeza | pica el doble |
| `rucksack` | espalda | 27 huecos en vez de 9 |
| `schal` | cuello | ninguna: es adorno y toma el color de la tinta de su sello |

Se pone usando la prenda sobre el gólem. Agachado y con la mano vacía se quita primero el sello y luego la ropa.

## 14. Alltagszauber (`Alltag`)

Ocho páginas que no se gastan y no sirven para pelear. Salen en ateliers y en cofres de Minecraft. Al reunirlas se abre `geheimnis`, la página que explica cómo llamar al Löscher.

## 15. Kleckslinge (`wesen/Klecksling`)

- Viven en el Silberhain; uno de cada tres Klecks usados también suelta uno.
- Comen papel del suelo o de la mano. Escrito: aprenden sello y marcas. En blanco: devuelven una copia de un uso con **su** elemento, y digieren un minuto.
- Se crían con Klecks: la cría mezcla los elementos de los padres, o sale a uno de los dos.
- Un tintero vacío los guarda enteros (objeto `klecksling`). Al recibir un golpe ciegan un momento.

## 16. Löscher (`wesen/Loescher`)

**Solo aparece invocado**: cuatro huellas Spur a dos bloques de un punto, una por lado, y una `leeres_blatt` usada en ese punto.

- 160 de vida. En blanco recibe un cuarto del daño. Una tinta lo mancha 10 s: daño entero, y el triple con sellos. La misma tinta dos veces seguidas lo limpia.
- Ataques: golpe de secante, barrido en línea de 18 bloques y borrado en círculo de 12. El borrado quita huellas, estelas y un sello de la barra (dos por debajo de media vida). Mancharlo mientras se alza lo aturde.
- Lo que borra lo guarda y lo devuelve al irse o morir. El suelo blanco solo lo ven los clientes: el mundo no cambia.
- Sin nadie a 48 bloques durante un minuto se marcha y deja la hoja.
- Deja la `weissfeder`, que dibuja sin gastar tinta, y cuatro Leitkristalle.
