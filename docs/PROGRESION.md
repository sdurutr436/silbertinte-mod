# Progresión

La idea de Thaumcraft con lo nuestro: se mira, se practica, se estudia y se fabrica algo mejor.

## Cómo se aprende

- **Lupa** (cobre, cristal y palo): cada cosa nueva da 2 apuntes y cada criatura 4. Tres cosas del mismo elemento lo reconocen y abren su página.
- **Práctica**: cada rama tiene la suya y solo vale para ella.

| Rama | Da práctica |
| --- | --- |
| Tintas | tinta común en el alambique de Minecraft (1), tinta de plata (3), llenar un tintero en grifo o decantador (2), despertar el matraz (20) |
| Cobre | inscribir una pieza (la mitad de su tinta), sacar tuberías con la llave (2), despertar el horno (20) |
| Sellos | dibujar un sello (2, más 1 por marca); un borrón también enseña (1) |
| Cristales | lanzar con la varita (1), enlazar cristales guía (4), despertar el círculo (20) |
| Gólems | una de cada cinco tareas que haga un gólem tuyo (1) |

- **Estudiar** en el cuaderno: cuesta 8, 20, 40 u 80 según el grado (I a IV). Se gasta primero la práctica de la rama y luego los apuntes. Del grado II en adelante, al menos la mitad ha de ser práctica propia.
- Las páginas de grado 0 se abren solas al toparse con lo suyo. Las de los ateliers siguen enseñando sellos y marcas gratis; si ya se saben todos, dan 8 apuntes.
- En creativo se sabe todo. En un mundo anterior a esto, lo ya descubierto cuenta como estudiado.

## De lo tosco a lo fino

| | Tosco | Normal | Bueno |
| --- | --- | --- | --- |
| Dibujar | carboncillo: sin tinta, sellos de 2 usos, sin elemento ni marcas | pluma: sellos de 8 usos | pluma de cobre: la mitad de tinta |
| Lanzar | rama con esquirla: 12 de carga, se parte | varita de oro (II): 64, una marca, se recarga | vara de plata (IV): 160, tres marcas |
| Destilar | hornillo y alambique de Minecraft: 8 trazos | alambique de cobre (I), hornillo de brasas (II) | decantador (III), hornillo eterno (IV) |
| Echar cosas | a mano | embudo (II) | embudo de viento (III) |
| Agua | cubo | cristal de agua (II) | manantial (IV) |
| Guardar y mover | tinteros y tarros | grifo (I), extractor (II), depósito (III) | bomba (IV) |
| Gólems | barro (I) | plata (II) | piedra, roble y minero (III), barrenero (IV); despertar uno crecido por encima de su tamaño pide «Tamaños de gólem» (III) |

## Dónde está cada cosa

- `Estudio.java`: práctica, apuntes, estudiar y las puertas (`puede`, `sabe`).
- `buch/Reisebuch.java`: la lista de páginas, `rama id icono [grado requisitos]`. Cambiar aquí grados y requisitos; `COSTE` son los precios.
- `buch/pantalla/`: el cuaderno por piezas. `Progreso` dice qué se sabe y qué alcanza, `Precio` es el rótulo del botón de estudiar, `Indice` pinta los grados y `Contador`, la práctica.
- `buch/Lupa.java`, `buch/Rezept.java` (dibuja la receta de cada página), `siegel/Kristallstab.java` (las tres varitas).
- `buch/PruebaEstudio.java` comprueba que se llega a todo, que ningún grado depende de otro mayor y que ningún requisito es un callejón.

## Falta

- Ajustar precios jugando unas horas en supervivencia: están puestos a ojo.
