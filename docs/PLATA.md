# Cómo se diseñaron los gólems de plata

De unas criaturas con cuernos a las cinco fases de un árbol. Aquí están todos los pasos en orden, también los que se descartaron. Las láminas a tamaño completo y su índice están en [capturas/golems](capturas/golems/README.md).

| Paso | Idea | Qué quedó |
|---|---|---|
| [1](#1-punto-de-partida) | ciervos con cuerna y máscara | nada; copia en `_old` |
| [2](#2-buscar-otra-silueta) | plumines, eclipses y manglares | nada |
| [3](#3-criaturas) | doce criaturas | nada |
| [4](#4-protectores) | armas, armaduras y cascos | nada, aunque el casco vuelve con el tocón |
| [5](#5-lodo-tinta-y-savia) | cuerpos blandos | la savia |
| [6](#6-empezar-de-cero-masas-del-árbol) | bolas y masas del árbol de plata | la bola |
| [7](#7-la-gota-y-el-dibujo) | gota con una hoja por pelo | el pequeño |
| [8](#8-los-otros-cuatro-tamaños) | familia del pequeño | el tocón |
| [9](#9-las-fases-del-árbol) | de la semilla al árbol joven | los cinco modelos |
| [10](#10-las-manos) | manos para los dos mayores | puño de savia y savia entre raíces |
| [11](#11-al-juego) | movimiento | las animaciones de los ocho estados |

## 1. Punto de partida

La plata tenía cuerna, máscara y capa de hojas, y recordaba a un wendigo. Ese parecido venía de la primera versión y no era una decisión de diseño.

[![la plata antes](capturas/golems/068-plata-antes.webp)](capturas/golems/068-plata-antes.webp)

El repaso previo encontró esto:

- El ancho, el grande y el coloso eran casi el mismo cuerpo a distinta escala.
- El trenzado del torso parecía un tablero de ajedrez.
- Al coloso se le veían huecos en el codo, los dedos y el cuello.
- Los cuernos atravesaban el sombrero y el casco.
- El sello iba en el cinturón y no había sonidos propios.

[![fallos del coloso](capturas/golems/069-plata-fallos.webp)](capturas/golems/069-plata-fallos.webp)

Se decidió no arreglarlos, sino cambiarlos por completo.

## 2. Buscar otra silueta

Tres familias sin nada del cuerpo anterior: **plumines**, por la plata y la tinta; **eclipses**, aros y medias lunas alrededor de una luz; y **manglares**, troncos que andan sobre raíces. Gustaron la luna y los manglares.

[![tres familias](capturas/golems/070-plata-tres-familias.webp)](capturas/golems/070-plata-tres-familias.webp)

Con la luna se probaron proporciones extremas: un arco que anda sobre sus puntas, un zancudo de cinco bloques. Se salían demasiado del espacio de un gólem.

[![lunas](capturas/golems/071-plata-lunas.webp)](capturas/golems/071-plata-lunas.webp)

De ahí salieron las medidas que se han mantenido, en bloques de ancho, alto y fondo:

| Diminuto | Pequeño | Ancho | Grande | Coloso |
|---|---|---|---|---|
| 1x1x1 | 1x2x1 | 2x2x2 | 2x3x2 | 3x4x3 |

Los manglares se rehicieron dentro de esas cajas. Un diminuto y un ancho lunares quedaron elegidos durante un tiempo.

[![manglares en sus bloques](capturas/golems/072-plata-manglares.webp)](capturas/golems/072-plata-manglares.webp)

El resto de la serie lunar se descartó: la luna se reservó a esos dos tamaños y los demás tenían que ser distintos entre sí.

[![el resto de la serie lunar](capturas/golems/073-plata-resto.webp)](capturas/golems/073-plata-resto.webp)

## 3. Criaturas

Cuatro ideas para el pequeño, el grande y el coloso. Partían de un repaso a los pueblos de Gormiti, buscando planteamientos y no modelos que copiar: una capucha vacía ([Spiritonero](https://gormiti.fandom.com/it/wiki/Spiritonero)), un guerrero de astillas ([Stalattite](https://gormiti.fandom.com/it/wiki/Stalattite)), un cuerpo a trozos ([Mutevole Sandis](https://gormiti.fandom.com/it/wiki/Mutevole_Sandis)) o un caballero con un abanico de luz ([Sommo Luminescente](https://gormiti.fandom.com/it/wiki/Sommo_Luminescente)).

[![criaturas](capturas/golems/074-plata-criaturas.webp)](capturas/golems/074-plata-criaturas.webp)

Siguieron el guerrero de astillas, el remolino, el despiezado y el caballero radiante. Del último se hicieron ocho versiones; gustaron la del manto de tablas y la del medio abanico con un brazo enorme.

[![radiantes](capturas/golems/075-plata-radiantes.webp)](capturas/golems/075-plata-radiantes.webp)

## 4. Protectores

El caballero llevó a las armas: escudo, espada, lanza, hacha, martillo y arsenal.

[![colosos armados](capturas/golems/076-plata-armados.webp)](capturas/golems/076-plata-armados.webp)

Solo eran colosos, y la idea tenía que servir para la tirada entera, como las vasijas en el barro. Se hicieron dos series completas: los modelos elegidos con armas, y otra en la que el cuerpo es la propia pieza (un yelmo con pies, una espada que anda, un escudo con brazos). Seguían resultando extrañas.

[![protectores](capturas/golems/077-plata-protectores.webp)](capturas/golems/077-plata-protectores.webp)

Último intento por ese camino: un monigote al que el casco de hojas le queda grande y le sigue quedando grande al crecer, el ancho lunar sin escudos, grandes a partir de una coraza vacía y colosos de proporciones heroicas, con cintura fina y antebrazos y gemelos enormes.

[![guardianes](capturas/golems/078-plata-guardianes.webp)](capturas/golems/078-plata-guardianes.webp)

## 5. Lodo, tinta y savia

Para quitarles rigidez se vistieron con tres materiales blandos, por separado y juntos. Cambiaban el color y los chorretones, pero debajo seguían los mismos guerreros.

[![lodo, tinta y savia](capturas/golems/079-plata-fluidos.webp)](capturas/golems/079-plata-fluidos.webp)

Aquí se descartaron **todos** los modelos, incluidos los dos lunares. La savia fue lo único que siguió adelante.

## 6. Empezar de cero: masas del árbol

La nueva regla: bolas y masas de troncos, ramas y savia del árbol de plata del mod. La savia es azul, porque de ese árbol sale la tinta. Cuatro familias: ovillos de ramas, montones de troncos, nudos y maraña.

[![masas del árbol de plata](capturas/golems/080-plata-masas.webp)](capturas/golems/080-plata-masas.webp)

Los nudos y la maraña se descartaron. El ovillo siguió una vuelta más.

## 7. La gota y el dibujo

El pequeño pasó a ser una gota gigante de savia con una hoja pegada a la cabeza a modo de pelo. La referencia era [Gulpin](https://www.pokemon.com/us/pokedex/gulpin), un Pokémon redondo y blando con una pluma en la cabeza. Debajo, las variantes del ovillo.

[![gotas y ovillos](capturas/golems/081-plata-gotas.webp)](capturas/golems/081-plata-gotas.webp)

Un dibujo a mano terminó de definirlo: despierto es una bola con los brazos pegados a la barriga; recogido, una planta sobre un charco. La hoja es la misma en los dos. Al despertar, la savia sube por el tallo, las hojas de los lados se vuelven brazos y la bola cuaja.

[![dibujo del pequeño](capturas/golems/102-plata-dibujo-del-pequeno.webp)](capturas/golems/102-plata-dibujo-del-pequeno.webp)

Pasado a bloques quedó aprobado a la primera. Los pasos del dibujo son la animación, y la hoja es la que brilla y lleva el sello.

[![brote de savia](capturas/golems/082-plata-brote.webp)](capturas/golems/082-plata-brote.webp)

En el juego:

[![despertar del brote](capturas/golems/083-brote-despertar.webp)](capturas/golems/083-brote-despertar.webp)

Más: [en marcha](capturas/golems/084-brote-en-marcha.webp) y [colores, reposo y ropa](capturas/golems/085-brote-colores-reposo-ropa.webp).

## 8. Los otros cuatro tamaños

Dos ideas por tamaño a partir del brote. La que se quedó fue la del ancho: un tocón que se da la vuelta al despertar y acaba de casco, sin ser gigante.

[![familia](capturas/golems/086-plata-familia.webp)](capturas/golems/086-plata-familia.webp)

[Por detrás](capturas/golems/087-plata-familia-dorso.webp).

## 9. Las fases del árbol

Faltaba algo que uniera los tamaños. Se tomó el crecimiento de un árbol, de la semilla al árbol joven ([Woodland Trust](https://woodlandtrust.org.uk/blog/2019/06/tree-lifecycle/), [UCAR](https://au1.ucar.edu/growth-of-a-tree)): en cada tamaño queda menos savia y se ve más madera. El tocón es la excepción y se queda como estaba.

| Tamaño | Fase | Savia |
|---|---|---|
| Diminuto | semilla que germina, con la cáscara en la cabeza | casi todo |
| Pequeño | brote | todo el cuerpo |
| Ancho | tocón, fuera de la serie | todo el cuerpo |
| Grande | brinzal | la barriga, entre ramas, y los puños |
| Coloso | árbol joven | la bola del principio, dentro del hueco, y las manos |

[![fases](capturas/golems/088-plata-fases.webp)](capturas/golems/088-plata-fases.webp)

El grande y el coloso tenían dos versiones y en ambos ganó la segunda. El grande cambió al final, para que tuviera piernas y hubiera menos gólems que se arrastran.

[![variantes del grande y el coloso](capturas/golems/089-plata-fases-b.webp)](capturas/golems/089-plata-fases-b.webp)

## 10. Las manos

Era lo único que no convencía. De cuatro opciones, el grande lleva el puño de savia y el coloso, savia agarrada por raíces.

[![manos](capturas/golems/090-plata-manos.webp)](capturas/golems/090-plata-manos.webp)

## 11. Al juego

Primero la semilla y el tocón: la savia lo levanta, le da la vuelta en el aire y se lo encaja.

[![semilla y tocón](capturas/golems/091-semilla-y-tocon.webp)](capturas/golems/091-semilla-y-tocon.webp)

Más: [en marcha](capturas/golems/092-semilla-y-tocon-en-marcha.webp) y [los tres con ropa](capturas/golems/093-semilla-brote-tocon.webp).

Después el grande y el coloso, y con ellos los cinco modelos finales, despiertos y en reposo:

[![los cinco](capturas/golems/094-plata-fases-en-el-juego.webp)](capturas/golems/094-plata-fases-en-el-juego.webp)

[El grande y el coloso con ropa](capturas/golems/099-plata-grande-y-coloso-con-ropa.webp).

### Andar

El brote andaba a saltitos. Ahora los tres que son una bola se deslizan como caracoles y dejan un rastro de tinta de su elemento. El grande y el coloso andan con las raíces.

[![andar](capturas/golems/095-plata-andar.webp)](capturas/golems/095-plata-andar.webp)

### Animaciones por estado

Las animaciones siguen la [máquina de estados](ESTADOS.md) común a todos los gólems.

| Estado | Qué se ve | Lámina |
|---|---|---|
| Apagado | la planta o el árbol en un charco oscuro | [088](capturas/golems/088-plata-fases.webp) |
| Despertando | la savia sube y cuaja; en los dos mayores el tronco se abre y se levanta sobre las raíces | [083](capturas/golems/083-brote-despertar.webp), [091](capturas/golems/091-semilla-y-tocon.webp), [098](capturas/golems/098-plata-grande-y-coloso-despiertan.webp) |
| Levantándose | un despertar más corto, con una sacudida | [101](capturas/golems/101-plata-estados.webp) |
| Esperando | las bolas tiemblan, se miran la hoja o la giran; los árboles sacuden la copa y se estiran al sol; el grande choca los puños; la bola del coloso saluda y se esconde | [092](capturas/golems/092-semilla-y-tocon-en-marcha.webp), [100](capturas/golems/100-plata-oficios-y-esperas.webp) |
| Trabajando | un gesto por oficio: segar, talar, picar, cuidar, cargar y alumbrar | [100](capturas/golems/100-plata-oficios-y-esperas.webp), [101](capturas/golems/101-plata-estados.webp) |
| Combatiendo | guardia alta e impulso atrás de boxeador; las bolas estiran el brazo y los dos mayores pivotan antes | [096](capturas/golems/096-plata-combate.webp), [101](capturas/golems/101-plata-estados.webp) |
| Reposando | la planta o el árbol con la hoja encendida, meciéndose | [094](capturas/golems/094-plata-fases-en-el-juego.webp) |
| Apagándose | el despertar al revés | [083](capturas/golems/083-brote-despertar.webp) |

### Morir

Es lenta: la savia se deshace, queda lo que cubría (la semilla, el brote, el tocón o el árbol) y luego desaparece.

[![muerte](capturas/golems/097-plata-muerte.webp)](capturas/golems/097-plata-muerte.webp)
