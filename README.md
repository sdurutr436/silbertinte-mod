# Silbertinte

Mod de magia para Minecraft 26.3 con Forge. Se saca tinta de un árbol de plata, se le añade un elemento y con ella se dibujan sellos: unos lanzan hechizos, otros despiertan gólems y otros convierten bloques de cobre en aparatos.

Toma ideas de juego de Thaumcraft, Witch Hat Atelier, Frieren y Black Clover; varios gólems parten de los Gormiti. Los nombres, textos, sellos, texturas y modelos son propios.

- [Datos básicos](#datos-básicos)
- [Cómo se juega](#cómo-se-juega)
- [Elementos](#elementos)
- [Tinta y piezas de cobre](#tinta-y-piezas-de-cobre)
- [Sellos](#sellos)
- [Marcas de borde](#marcas-de-borde)
- [Gólems](#gólems)
- [Cristales y varita](#cristales-y-varita)
- [Estructuras de 3x3x3](#estructuras-de-3x3x3)
- [Tuberías y botes](#tuberías-y-botes)
- [Mundo](#mundo)
- [Criaturas](#criaturas)
- [Hechizos cotidianos](#hechizos-cotidianos)
- [Cuaderno de viaje](#cuaderno-de-viaje)
- [Recetas](#recetas)
- [Desarrollo](#desarrollo)
- [Estado y pendientes](#estado-y-pendientes)

## Datos básicos

| | |
|---|---|
| Id del mod | `silbertinte` |
| Versión | 0.1.0 (prototipo) |
| Minecraft | 26.3 |
| Forge | 66.1.13 |
| Java | 25 |
| Idiomas | español e inglés; solo los elementos llevan nombre en alemán |
| Licencia declarada | todos los derechos reservados (`mods.toml`) |

Los ids internos siguen en alemán para no romper partidas. La tabla de equivalencias está en [docs/DISENO.md](docs/DISENO.md), que explica además el porqué de cada sistema.

## Cómo se juega

1. Busca una **Arboleda de plata** y su árbol gigante. Hay uno por bosque y no se replanta.
2. Fabrica un **hornillo** y pon encima un alambique corriente. Agua y carbón dan tinta común; tinta común y tronco de plata, tinta Silber.
3. Con la **lupa** toma apuntes de lo que veas y con el **carboncillo** haz los primeros dibujos. Lo que practicas y apuntas se gasta en **estudiar** páginas del cuaderno.
4. Fabrica la **pluma**. Con tinta y papel dibuja sellos; sobre un bloque de cobre inscribe piezas.
5. Entra en las **torres de mago**: sus páginas enseñan sellos y marcas.
6. Monta el alambique de cobre y ve cambiando piezas por otras mejores. Con esencias salen las tintas de elemento.
7. Fabrica **gólems** y despiértalos con un sello en el pecho.
8. Junta esquirlas para la **varita** y levanta las estructuras de 3x3x3.
9. Al final se puede invocar a **El Borrador**.

## Elementos

La tinta Silber es la base. A ella se le adhiere uno de los siete elementos primarios, y dos primarios concretos dan un compuesto. En la tabla, la flecha o el toque es lo que recibe el objetivo, y el manto, lo que recibe quien lanza.

| Elemento | De dónde sale | Al objetivo | Sobre uno mismo | Mejora del gólem |
|---|---|---|---|---|
| Silber (plata) | tronco de plata | daño | resistencia | absorción |
| Feuer (fuego) | primario | daño y arde | resistencia al fuego | resistencia al fuego |
| Wasser (agua) | primario | daño, apaga y empuja | respirar bajo el agua | respirar bajo el agua |
| Erde (tierra) | primario | daño y lo clava al suelo | resistencia II | resistencia |
| Wind (viento) | primario | lo lanza lejos | velocidad, salto y caída lenta | velocidad |
| Licht (luz) | primario | más daño a no muertos, lo marca | visión nocturna y una luz | se ve brillar |
| Ordnung (orden) | primario | lo serena | se serena | prisa |
| Zerfall (descomposición) | primario | daño y marchitar | invisibilidad | fuerza |
| Blitz (rayo) | Feuer + Wind | rayo y mucho daño | velocidad III y prisa II | velocidad |
| Frost (hielo) | Wasser + Wind | daño, congela y frena | apaga y congela el agua cercana | resistencia |
| Metall (metal) | Erde + Ordnung | mucho daño y empuja | absorción II | fuerza |
| Leben (vida) | Erde + Wasser | cura; hiere a no muertos | cura y regeneración | regeneración |
| Leere (vacío) | Wind + Zerfall | daño y levitación | salto hacia delante | caída lenta |
| Zeit (tiempo) | Licht + Ordnung | frena y debilita; hace crecer a las crías | velocidad y prisa II | prisa |

Sobre un bloque, Feuer enciende, Wasser moja, Erde y Leben abonan, Licht alumbra, Ordnung ordena, Zerfall marchita, Blitz llama a un rayo, Frost congela, Metall pica, Leere teletransporta y Zeit acelera.

**Esencias**: qué objetos dan cada elemento primario al destilarlos. Las esquirlas y los cristales de su color también valen. Se cambian en las etiquetas `silbertinte:essenz/<elemento>`.

| Elemento | Objetos |
|---|---|
| Feuer | polvo y vara de blaze, crema de magma, carga ígnea, carbón, carbón vegetal, bloque de magma, antorcha, netherrack, hongo carmesí |
| Wasser | algas, algas secas, hierba marina, nenúfar, fragmento de prismarina, bacalao, salmón, saco de tinta, esponja, caña de azúcar, caparazón de nautilo |
| Erde | tierra, tierra estéril, bola de arcilla, grava, arena, roca, barro, pedernal, terracota |
| Wind | pluma, membrana de fantasma, carga de viento, vara de breeze, hilo, papel, diente de león, telaraña |
| Licht | polvo de piedra luminosa, piedra luminosa, saco de tinta brillante, bayas luminosas, flor antorcha, linterna del mar, champiluz, girasol, farol |
| Ordnung | cuarzo, fragmento de amatista, lapislázuli, pepita de hierro, ladrillos de piedra, piedra lisa, lingote de cobre, panal |
| Zerfall | carne podrida, hueso, ojo de araña, ojo de araña fermentado, patata venenosa, setas marrón y roja, pólvora, arena de almas |

## Tinta y piezas de cobre

Un **tintero** lleno da 32 trazos y al acabarse vuelve a quedar vacío. La tinta del alambique corriente sale aguada y da 8 por tintero.

Las piezas no se fabrican en la mesa: se **inscriben**. Con la pluma sobre el bloque de base se abre la rejilla y se traza su dibujo. Cada pieza mejora a otra anterior y hay que estudiarla antes.

La rejilla, para los sellos y para las piezas:

```
0 1 2
3 4 5
6 7 8
```

| Pieza | Sobre | Tinta | Trazo | Qué hace |
|---|---|---|---|---|
| Llave mágica | bloque de cobre | Silber, 4 | 0-4-2-4-7 | convierte cobre en 16 tuberías, gira piezas y agachado las desmonta |
| Grifo (salen 2) | bloque de cobre | Silber, 4 | 3-5-8 | llena tinteros, tintas y cubos; abierto, cae a lo de abajo |
| Alambique de cobre | bloque de cobre | Silber, 8 | 1-3-6-8-5-1 | 8 de agua y un tronco dan 8 de tinta; guarda 64 de cada |
| Embudo mágico | bloque de cobre | Silber, 8 | 7-4-0-2-4 | guarda madera y echa solo la que admite el agua |
| Extractor de agua | bloque de cobre | Silber, 8 | 6-8-7-1-2 | se traga fuentes de agua y las empuja |
| Cristal de agua | bloque de cobre | Wasser, 12 | 1-3-7-5-1 | mantiene una fuente encima |
| Hornillo de brasas | hornillo | Feuer, 12 | 7-3-1-5-7-4 | calienta el doble |
| Embudo de viento | embudo mágico | Wind, 12 | 3-0-2-5-4 | atrae lo que cae y admite esencias |
| Depósito de tinta | bote de tinta | Erde, 12 | 0-6-8-2-5-3 | 1024 unidades, por todas las caras |
| Decantador | alambique sobre un hornillo | Ordnung, 16 | 0-2-8-6-0 | sin agua; separa esencias y combina compuestos |
| Hornillo eterno | hornillo de brasas | Blitz, 24 | 1-3-5-7 | sin combustible |
| Bomba | extractor | Metall, 24 | 0-2-8-6-0-8 | vacía lo que tiene debajo, al doble de ritmo |
| Manantial | cristal de agua | Leben, 24 | 3-7-5-1-3-5 | agua de la nada |

El **decantador** mide 1x1x2 y lleva fuego propio. Arriba van los troncos y las esencias, y abajo el combustible. La válvula, con la mano vacía, elige un elemento, un compuesto o el modo automático. Guarda 64 de cada elemento.

## Sellos

Se dibujan con la pluma sobre papel. Da igual el orden y el sentido: cuentan las líneas. Solo salen los sellos aprendidos, en páginas de las torres o estudiando. El **carboncillo** no gasta tinta, pero da sellos de dos usos, sin elemento ni marcas; la **pluma de cobre** gasta la mitad de tinta. Un trazo equivocado gasta la tinta y deja un **papel emborronado**, con un efecto corto al azar; uno de cada tres suelta un Borrón vivo.

| Sello | Trazo | De hechizo |
|---|---|---|
| Flecha | 7-4-1-3-1-5 | proyectil o rayo en línea recta |
| Flor | 1-5-7-3-1-4-7 | estalla alrededor |
| Manto | 6-3-1-5-8 | actúa sobre quien lo lanza |
| Huella | 0-4-8-6-4-2 | queda en el suelo y salta al pisarla |

| Sello | Trazo | Gólem diminuto, pequeño o ancho | Gólem grande o coloso |
|---|---|---|---|
| Cosecha | 6-7-8-7-4-0-4-2 | cosecha y replanta una a una | de 3x3 en 3x3 y abona |
| Leñador | 7-4-3-1-5-4 | tala tronco a tronco y replanta | derriba el árbol entero y replanta |
| Guardia | 0-2-5-7-3-0 | cuerpo a cuerpo | golpe de área que lanza a los enemigos |
| Porteador | 0-3-6-8-5-2 | recoge objetos y los lleva al cofre | atrae todo lo que hay cerca |
| Pastor | 7-4-5-2-1 | esquila y cría | reúne a los animales que se alejan |
| Cantera | 0-1-4-5-8 | pica las menas a la vista | excava por capas |
| Farol | 1-3-7-5-1-4 | pone antorchas en lo oscuro | ilumina y marca monstruos |

**Hechizos gemelos**: dos flechas que se cruzan en menos de 25 ticks se funden si sus elementos combinan. Sale el compuesto, en área, con vez y media de fuerza y las marcas de las dos. Vale entre jugadores, con un gólem de guardia o usando las dos manos.

## Marcas de borde

Tras trazar un sello se pueden pulsar hasta tres puntos del borde. Cada una gasta un trazo más y las opuestas no se combinan.

| Marca | Punto | En un hechizo | En un gólem |
|---|---|---|---|
| Lejos | arriba | doble alcance | busca trabajo el doble de lejos |
| Deprisa | arriba derecha | mitad de espera | descansa la mitad |
| Duradero | derecha | efectos 2,5 veces más largos | su mejora alcanza al dueño, sus mascotas y otros gólems |
| Doble | abajo derecha | se repite al segundo, más flojo | dos tareas seguidas |
| Ancho | abajo | más radio, menos alcance | cada acción abarca más |
| Suave | abajo izquierda | sin daño ni destrozos | no pelea, tala ni pica |
| Fuerte | izquierda | más fuerte, dura menos, más espera | pega y pica más, descansa más |
| Callado | arriba izquierda | sin ruido ni brillo | trabaja en silencio |

## Gólems

Para despertar uno hay que haber estudiado su página. Si se dibuja un sello de gólem mirando a uno, se le pone directamente.

Se colocan apagados. Al usar en su pecho un papel con un sello de gólem se despiertan; agachado y con la mano vacía se les quita. Hay seis tipos y todos existen en cinco tamaños.

Los de barro, si no hay nada que hacer, se asoman, se sacuden el polvo o se miran los puños. A los 30 segundos se cierran y descansan con el pecho encendido, y se levantan en cuanto hay trabajo o un enemigo. Los de plata hasta el ancho tiemblan como un flan, se miran la hoja o la hacen girar, y descansan hechos una planta con la hoja encendida. El grande y el coloso sacuden la copa, se estiran al sol o chocan los puños, y la bola que vive en el hueco del coloso saluda y se esconde. Los que son una bola se deslizan y dejan un rastro de tinta que se seca solo. Al morir, la savia se deshace, queda la planta y luego desaparece.

| Tamaño | Bloques | Huecos | Busca a | Vida | Daño |
|---|---|---|---|---|---|
| Diminuto | 1x1x1 | 5 | 10 | x0,5 | x0,6 |
| Pequeño | 1x2x1 | 9 | 16 | x1 | x1 |
| Ancho | 2x2x1 | 12 | 18 | x1,75 | x1,5 |
| Grande | 2x2x2 | 15 | 20 | x3 | x2,2 |
| Coloso | 3x3x3 (el de barro, 4 de alto) | 18 | 24 | x5 | x3 |

Vida / daño de cada uno. En negrita, el tamaño que sale de su receta normal.

| Gólem | Diminuto | Pequeño | Ancho | Grande | Coloso | Velocidad |
|---|---|---|---|---|---|---|
| Barro | 20 / 2,4 | **40 / 4** | 70 / 6 | 120 / 8,8 | 200 / 12 | 0,28 |
| Plata | 15 / 3 | **30 / 5** | 52,5 / 7,5 | 90 / 11 | 150 / 15 | 0,34 |
| Piedra | 20 / 2,8 | 40 / 4,7 | 70 / 7 | 120 / 10,3 | **200 / 14** | 0,24 |
| Roble | 16 / 2,4 | 32 / 4 | 56 / 6 | 96 / 8,8 | **160 / 12** | 0,27 |
| Minero | 25 / 3 | **50 / 5** | 87,5 / 7,5 | 150 / 11 | 250 / 15 | 0,27 |
| Barrenero | 28,6 / 3,6 | 57,1 / 6 | **100 / 9** | 171,4 / 13,2 | 285,7 / 18 | 0,25 |

La velocidad es la de su tamaño normal; cambia poco con los demás.

**Crecer**: en la mesa, el gólem con 2, 4, 6 u 8 de su material pasa al tamaño siguiente. El material es bloque de arcilla, tablones de plata, piedra, tronco de roble, pizarra profunda (también en roca) o lingote de cobre.

**Aspecto**. Cada tipo tiene un modelo propio en cada tamaño. La plata sigue las fases de un árbol: cuanto más grande, menos savia y más madera ([cómo se diseñó](docs/PLATA.md)). La piedra añade rocas con cada tamaño ([cómo se diseñó](docs/PIEDRA.md)).

| Gólem | Diminuto | Pequeño | Ancho | Grande | Coloso |
|---|---|---|---|---|---|
| Barro | tarro de galletas | ánfora con asas | crátera de asas anchas | tinaja redonda atada con sogas, de puños enormes | guerrero haniwa de hombros en punta, con una grieta de luz |
| Plata | semilla que germina, con la cáscara en la cabeza | brote: bola de savia con una hoja que lleva el sello | bola de savia con un tocón por casco | brinzal: barriga de savia entre ramas, piernas de raíz y puños de savia | árbol joven: la bola vive en el hueco del tronco; manos de savia agarrada por raíces |
| Piedra | bivalvo: dos losas con bisagra | muro de losas con el bivalvo encima | bastión: un bloque de 2x2x1 que se abre, con el bivalvo encima | cantera: un cubo de 2x2x2 hecho de rocas | peñasco: uno de 3x3x3, con más rocas y dos patas detrás |
| Roble | seta | flor carnívora, con cepo y látigo | piña | cañón, con dos troncos al hombro | señor del roble |
| Minero | vigía, con ojos de buey y broca | cuchilla, con pico y martillo | fauces, con la boca en el pecho | clamor, con un horno por boca | rey de la forja |
| Barrenero | gorila flaco con brocas por cabeza y brazos | = | = | = | = |

El barrenero mantiene la idea en los cinco tamaños, con proporciones distintas en cada uno.

**Particularidades**:

- El de barro tarda en despertar, y no trabaja mientras: de algo más de dos segundos el diminuto a tres y medio el coloso. Tiembla, se levanta, sale disparada la tapa y asoma la tinta. El ancho, el grande y el coloso descansan cerrados como un bloque: se levantan de un salto, sueltan cascotes y sacan los brazos de golpe. Tiene sonidos propios al arrastrarse, al andar, al encajar la tapa, al despertar la tinta, al golpear, al agrietarse y al romperse.
- El de barro que vigila pega girando la vasija entera con el brazo estirado, a la altura del enemigo.
- El minero pica dos menas por golpe con el sello de cantera, descansa menos en ese trabajo y alumbra mientras está despierto.
- El barrenero pica tres menas por golpe. No alumbra ni descansa menos.
- Los dos echan humo cuando están despiertos.

**Ropa**: se usa la prenda sobre el gólem.

| Prenda | Efecto |
|---|---|
| Sombrero de paja | la mitad de las veces cosecha una más; a un coloso le abona el doble |
| Casco de minero | pica el doble |
| Mochila | triplica los huecos |
| Bufanda | adorno; toma el color de la tinta de su sello |

## Cristales y varita

Hay un cristal por elemento primario. Son modelos 3D que brotan de un montón de roca con la textura del bloque donde están pegados: piedra, pizarra profunda, granito, diorita, andesita o toba. En cualquier otro bloque, la base es de piedra.

Crecen en suelo, pared y techo, en grupos de uno a tres. Cada elemento abunda cerca de su altura, llega hasta 60 bloques por encima y por debajo, y tiene cuatro veces más peso en su roca.

| Elemento | Altura | Su roca | Forma |
|---|---|---|---|
| Wind | 75 | andesita | agujas hacia un lado |
| Licht | 50 | diorita | estrella |
| Wasser | 30 | – | gotas |
| Erde | 10 | granito | cubos |
| Ordnung | -10 | – | columnas iguales |
| Zerfall | -35 | toba | columnas partidas |
| Feuer | -55 | – | lenguas |

En la Arboleda de plata salen los siete en superficie, sin importar la altura. En un mundo de prueba (semilla 777, 1.369 chunks) salieron 4.296 cristales, unos 3 por chunk: Zerfall 985, Ordnung 921, Erde 775, Feuer 608, Wasser 514, Licht 343 y Wind 150.

Al romperlos sueltan de 2 a 4 esquirlas, más con Fortuna; con Toque de seda, el cristal.

- **Rama con esquirla**: la primera varita. Tiene 12 de carga, no se recarga y al final se parte.
- **Varita de cristal**: hay que estudiarla. Tiene el elemento de su esquirla y 64 de carga. Lanza los sellos de hechizo aprendidos sin papel. Agachado y usar cambia de sello; con un papel marcado en la otra mano, le pone su marca. Lleva una.
- **Vara de plata**: 160 de carga y hasta tres marcas.
- **Cristal guía**: repetidor con un haz visible. Con la varita se toca el origen y luego el destino, a 16 bloques como mucho. Lleva la carga de los cristales cercanos al círculo resonante.

## Estructuras de 3x3x3

Se construyen con bloques normales y se despiertan tocando cualquiera de ellos con la pluma. Al romperlas se recuperan los bloques. Las capas van de abajo arriba; el punto es hueco.

| Estructura | Capa 1 | Capa 2 | Capa 3 | Tinta |
|---|---|---|---|---|
| Matraz lunar | `KVK VMV KVK` | `VVV VAV VVV` | `.V. V.V .V.` | Metall |
| Fauces de ascuas | `DDD DDD DDD` | `DDD DMD DDD` | `.D. D.D .D.` | Silber |
| Círculo resonante | `SSS SSS SSS` | `C.C .A. C.C` | `X.X ... X.X` | Silber |

K bloque de cobre (cualquier estado), V vidrio, M bloque de magma, A bloque de amatista, D ladrillos de pizarra profunda, S ladrillos de piedra, C ladrillos de piedra cincelados, X racimo de amatista.

- **Matraz lunar**: decantador grande, con 256 de cada elemento, tolvas y sin combustible. Da por sus cuatro tomas hasta 16 por segundo.
- **Fauces de ascuas**: funde de 16 en 16 lo que se le lanza dentro. Al fundir hierro, oro o cobre, una de cada cuatro veces da una pepita de más.
- **Círculo resonante**: sostiene la varita y la recarga con lo que le traen los cristales guía.

## Tuberías y botes

- **Tubería de cobre**: une aparatos y botes por las seis caras. Sale con la llave mágica sobre un bloque de cobre.
- **Válvula**: se cierra con la mano o con redstone.
- **Filtro**: ajustado con una tinta o una esquirla, solo deja pasar ese elemento.
- **Bote de tinta**: 128 unidades de un solo líquido, también agua. Un papel lo reserva para una tinta y al romperlo conserva el contenido.

Cada red llega a 512 tuberías. Primero se llenan los botes que ya tienen ese líquido o su etiqueta, del más cercano al más lejano, y luego uno vacío. Nunca se mezclan.

## Mundo

**Arboleda de plata** (`silberhain`): suelo cian pastel y hojas celestes, cian y azul eléctrico. No sale por casillas de clima, sino en manchas de 420 a 660 bloques de lado a lado. En el centro hay un solo árbol de plata, de 60 a 75 bloques de alto; alrededor, robles grandes y normales. Las hojas de plata no dan plantones y los gólems no pueden talar el gigante. Se busca con `/locate structure silbertinte:riesenbaum`.

**Torres de mago**: ocho diseños, cada uno con y sin anexos. Llevan varias plantas amuebladas, atril, cofres con páginas y a veces un gólem apagado. Solo usan materiales corrientes del mundo normal. No aparecen en la Arboleda ni en su orilla.

| Torre | Id | Alto | Biomas | Con anexos |
|---|---|---|---|---|
| del sombrero | `atelier_klein` | 34 | bosques, prados, llanuras y colinas | con huerto (27) |
| de entramado | `atelier_llano` | 49 | llanuras, colinas, prados y cerezos | `atelier_molino`, un molino de tinta (33) |
| gran atelier | `atelier_hoch` | 69 | como la del sombrero, más rara | con estanque (69) |
| rota | `atelier_ruine` | 41 | pantanos, manglar, selvas y bosque oscuro | cabaña sobre zancos (24) |
| del faro | `atelier_faro` | 51 | playas y costa de piedra | casa del farero y muelle (42) |
| de los tejados | `atelier_taiga` | 52 | taigas, nieve y arboledas de montaña | galería porticada (39) |
| observatorio | `atelier_observatorio` | 49 | los mismos | torreta desde el suelo (49) |
| minarete | `atelier_minarete` | 54 | desierto, sabanas y tierras baldías | sala baja y patio con alberca (48) |

Salvo el molino, la versión con anexos lleva el mismo id acabado en `_anexo`.

## Criaturas

**Borrón vivo** (`klecksling`): vive en la Arboleda y a veces sale de un papel emborronado. Come papel. Si está escrito, aprende el sello y sus marcas; si está en blanco, devuelve una copia de un uso con su propio elemento y digiere un minuto. Se cría con papeles emborronados. Un tintero vacío lo guarda entero.

**El Borrador** (`loescher`): solo aparece si se le invoca. Se ponen cuatro huellas a dos bloques de un punto, una por lado, y se usa una hoja en blanco en ese punto.

- Tiene 160 de vida. En blanco recibe un cuarto del daño. Una tinta lo mancha 10 segundos: entonces recibe el daño entero, y el triple con sellos. Repetir la misma tinta lo limpia.
- Ataca con un golpe, un barrido en línea de 18 bloques y un borrado en círculo de 12, que quita huellas y un sello de la barra. Mancharlo mientras se alza lo aturde.
- Devuelve lo que borró al morir o al irse. No cambia los bloques del mundo.
- Deja la pluma blanca, que dibuja sin gastar tinta, y cuatro cristales guía.

## Hechizos cotidianos

Ocho páginas que no se gastan y no sirven para pelear. Salen en las torres y en cofres de Minecraft: secar, hacer brotar flores, té, tortilla al vuelo, acariciar a distancia, cielo de estrellas, encontrar lo caído y cambiar el color de la lana. Al reunirlas, el cuaderno explica cómo llamar a El Borrador.

## Cuaderno de viaje

Tiene 87 entradas en siete ramas. Unas se abren al descubrir algo; las demás se estudian, por grados del I al IV, con la práctica de su rama y los apuntes de la lupa. Las cerradas muestran una pista y lo que falta por saber. En creativo se sabe todo. Los precios y lo que da práctica están en [docs/PROGRESION.md](docs/PROGRESION.md). Las de sello dibujan su trazo una vez aprendido.

## Recetas

Cada línea es una fila de la mesa; el punto es un hueco.

| Objeto | Filas | Ingredientes |
|---|---|---|
| Cuaderno de viaje | sin forma | libro, lapislázuli |
| Lupa | `.C` `GC` `S.` | C lingote de cobre, G panel de vidrio, S palo |
| Carboncillo | sin forma | carbón o carbón vegetal, palo |
| Tintero | `C` `B` | C bola de arcilla, B botella de vidrio |
| Pluma | `..F` `.N.` `S..` | F pluma, N pepita de hierro, S palo |
| Pluma de cobre | `.F` `CA` | F pluma del mod, C lingote de cobre, A fragmento de amatista |
| Hornillo | `CCC` `LHL` | C lingote de cobre, L ladrillos, H horno |
| Alambique corriente | `.C.` `SSS` | C lingote de cobre, S roca |
| Bote de tinta | `.C.` `G.G` `GGG` | C lingote de cobre, G vidrio |
| Válvula | sin forma | tubería de cobre, palanca |
| Filtro | sin forma | tubería de cobre, panel de vidrio, fragmento de amatista |
| Tablones de plata (4) | sin forma | tronco de plata |
| Rama con esquirla | `.X` `SC` | X esquirla, S palo, C hilo |
| Varita de cristal | `..X` `.N.` `S..` | X esquirla, N lingote de oro, S palo |
| Vara de plata | `.CX` `.SC` `S..` | X cristal entero, C lingote de cobre, S tronco de plata |
| Cristal guía (2) | `.A.` `.V.` `CCC` | A fragmento de amatista, V vidrio, C lingote de cobre |
| Hoja en blanco | `.S.` `KPK` `.L.` | S tinta Silber, K papel emborronado, P papel, L tinta Leere |
| Sombrero de paja | `.W.` `WWW` `S.S` | W trigo, S hilo |
| Casco de minero | `CLC` `C.C` | C lingote de cobre, L farol |
| Mochila | `LSL` `LCL` `LWL` | L cuero, S hilo, C cofre, W lana |
| Bufanda | `WWW` `W..` | W lana |
| Gólem de barro | `.A.` `CAC` `C.C` | A bloque de arcilla, C bola de arcilla |
| Gólem de plata | `.M.` `SMS` `S.S` | M tablones de plata, S palo |
| Gólem de piedra | `SPS` `SIS` `S.S` | S piedra, P calabaza tallada, I bloque de hierro |
| Gólem de roble | `LPL` `LIL` `L.L` | L tronco de roble, P calabaza tallada, I bloque de hierro |
| Gólem minero | `ILI` `DID` `D.D` | I lingote de hierro, L farol, D pizarra profunda |
| Gólem barrenero | `PCP` `CIC` `C.C` | P espeleotema puntiagudo, C lingote de cobre, I bloque de hierro |

Los diminutos tienen receta propia:

| Gólem diminuto | Filas | Ingredientes |
|---|---|---|
| Barro | `AMA` | A bola de arcilla, M bloque de arcilla |
| Plata | `AMA` | A palo, M tablones de plata |
| Los demás | `A` `I` `M` | I lingote de hierro, M su material, A calabaza tallada (piedra y roble), farol (minero) o espeleotema (barrenero) |

En el alambique corriente:

| Entra | Con | Sale |
|---|---|---|
| tintero con agua | carbón, carbón vegetal o saco de tinta | tinta común |
| tinta común | tronco de plata | tinta Silber aguada, 8 trazos |

## Desarrollo

Hace falta Java 25. Los comandos, desde la raíz:

| Qué | Comando |
|---|---|
| Compilar el jar (`build/libs`) | `./gradlew build` |
| Abrir el juego | `./gradlew runClient` |
| Pasar las pruebas | `python herramientas/unir.py && ./gradlew runGameTestServer` |
| Regenerar un módulo | `python herramientas/<modulo>.py` y después `python herramientas/unir.py` |

`welt.py` necesita además `--completo`. No pases las pruebas con el juego abierto desde la misma carpeta: recompilan y el juego se cierra.

**Código** (`src/main/java/silbertinte`):

| Paquete | Contenido |
|---|---|
| raíz | registro, elementos, sellos, marcas, inscripciones, red y descubrimientos |
| `alchemie` | tinteros, piezas de cobre, decantador y cristales |
| `rohre` | tuberías, válvula, filtro, botes y depósito |
| `siegel` | pluma, papeles, hechizos, varita, huellas y hechizos gemelos |
| `golem` | tipos, tamaños, trabajos, ropa, modelos y animaciones |
| `struktur` | estructuras de 3x3x3 y cristal guía |
| `welt` | bioma, árboles, cristales y torres; `welt/mixin` tiene los cuatro mixins del mod |
| `wesen` | Borrón vivo y El Borrador |
| `buch` | cuaderno de viaje |
| `pantalla` | piezas que comparten las pantallas: zona, casilla y botón de un solo signo |
| `spiel` | jugador por órdenes, solo para pruebas |

**Recursos generados**: texturas, modelos, recetas, textos, estructuras, `GolemModelle.java` y `WesenModelle.java` salen de los programas de Python de `herramientas/`. No se editan a mano, porque se sobrescriben.

| Programa | Genera |
|---|---|
| `alchemie.py`, `cobre.py`, `rohre.py` | tinteros, piezas de cobre y tuberías |
| `kristalle.py` | los siete cristales y su base de roca |
| `golem.py` | cuerpos, objetos y recetas de los gólems; un fichero por tipo en `golems/` |
| `figuras/` | lo que comparten gólems y criaturas: cajas, materiales y pintura; no se ejecuta solo |
| `sonidos.py` | mezcla los sonidos de los gólems de barro a partir de `sonidos/`; necesita `ffmpeg` |
| `siegel.py`, `kern.py`, `buch.py` | sellos, textos comunes y cuaderno |
| `struktur.py` | estructuras de 3x3x3 |
| `welt.py` | bloques del bioma, árboles y generación |
| `ateliers.py`, `ateliers_anexo.py`, `obra.py` | las dieciséis torres |
| `wesen.py` | criaturas |
| `unir.py` | junta idiomas y etiquetas, revisa que no haya nombres en alemán y registra las pruebas |

**Pruebas**: 148 GameTests en los ficheros `Prueba*.java`; al ejecutarlas salen 149 porque Minecraft suma una suya.

**Probar jugando**: `herramientas/juego/abrir.sh jugar <mundo>` abre el juego en la segunda pantalla sin quitar el foco, y `abrir.sh robot` atiende a las órdenes de `jugar.sh`.

**Etiquetas de git**: `golems-pecho-abierto` y `golems-humanoides` guardan modelos de gólem anteriores, cada una como una foto suelta del proyecto. Los modelos sueltos que ya no se usan están en [`_old`](_old/README.md).

**Sonidos de terceros**: los de barro salen de grabaciones de TinyWorlds, pauliuw, JaggedStone, EZduzziteh, farfadet46 y rubberduck (CC0) y de «Push Stone Boulder (Yo Frankie!)», de Blender Foundation ([CC BY 3.0](https://creativecommons.org/licenses/by/3.0/)), modificadas. Enlaces y cambios en [creditos.txt](herramientas/sonidos/creditos.txt).

**Otros documentos**:

- [docs/DISENO.md](docs/DISENO.md): diseño de cada sistema, con sus reglas y medidas.
- [docs/ESTADOS.md](docs/ESTADOS.md): en qué puede estar un gólem y qué lo hace cambiar.
- [docs/PROGRESION.md](docs/PROGRESION.md): cómo se aprende y lo que cuesta.
- [docs/capturas](docs/capturas/README.md): lo que se ha visto en el juego, por temas.

## Estado y pendientes

Es un prototipo. Casi todo se ha probado en creativo y con pruebas automáticas; falta supervivencia.

- Jugar una partida desde cero en supervivencia y ajustar costes.
- Un duelo completo contra El Borrador sin órdenes, también con varios jugadores.
- Ver Borrones vivos salvajes en una Arboleda recién generada.
- Ajustar los precios de estudio jugando en supervivencia: están puestos a ojo.
- Agrandar un gólem paso a paso gasta menos hierro que la receta directa del coloso.
- El cristal de agua inunda lo de alrededor si no se le hace un hueco.
- Con biomas grandes, una de cada cinco semillas no tiene Arboleda a menos de 3.000 bloques del origen.
