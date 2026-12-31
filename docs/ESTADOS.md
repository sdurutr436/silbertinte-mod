# Estados de los gólems

Los seis tipos pasan por la misma máquina. Decide el servidor; el cliente recibe el estado y lo dibuja.

```mermaid
stateDiagram-v2
    [*] --> Apagado
    Apagado --> Despertando: encender
    Despertando --> Esperando: termina
    Esperando --> Trabajando: trabajo
    Esperando --> Combatiendo: peligro
    Esperando --> Reposando: espera agotada
    Trabajando --> Combatiendo: peligro
    Trabajando --> Esperando: sin tarea
    Combatiendo --> Esperando: sin tarea
    Reposando --> Levantandose: trabajo, peligro, golpe o encender
    Levantandose --> Esperando: termina
    Reposando --> Apagado: apagar
    Apagandose --> Apagado: termina
    Apagandose --> Despertando: encender
    Despertando --> Apagandose: apagar
    Levantandose --> Apagandose: apagar
    Esperando --> Apagandose: apagar
    Trabajando --> Apagandose: apagar
    Combatiendo --> Apagandose: apagar
```

- **Prioridad**: combate, trabajo, espera. Un gólem de guardia que vuelve a su sitio lo deja en cuanto ve un enemigo; el trabajo no lo saca de un combate.
- **Reposo**: tras `FaseEspera.ANTES_DE_REPOSAR` (600 ticks, 30 s) sin nada que hacer. Se cierra como apagado, con el pecho encendido, y sigue buscando trabajo o enemigos.
- **Al cargar**: con sello, `Reposando` se conserva y lo demás pasa a `Esperando`; sin sello, `Apagado`. Los mundos anteriores, que no guardaban estado, siguen la misma regla.

## Dónde está cada cosa

| Qué | Dónde |
|---|---|
| los estados, y si dejan moverse o van plegados | `golem/Estado` |
| por qué se cambia | `golem/Causa` |
| la tabla de transiciones | `golem/Transiciones` |
| estado actual y cuenta de ticks | `golem/Maquina` |
| lo que hace un estado al entrar, durar y salir | `golem/Fase` y las suyas |
| gestos de la espera: azar, pausas y corte | `golem/Gestos` |
| tiempos, gestos y ruidos de cada material | `golem/Caracter`; el barro, en `CaracterBarro`; el plata hasta el ancho, en `CaracterBrote`, y el grande y el coloso, en `CaracterArbol`; el de piedra diminuto, en `CaracterBivalvo`; el pequeño, en `CaracterMuro`, y el ancho, en `CaracterBastion`; el grande y el coloso, en `CaracterCumulo`; los cuatro, sobre `CaracterLosas` |
| cómo se ven los gestos y el reposo | `golem/Animacion`; el barro, en `AnimacionGestosBarro`; el plata hasta el ancho, en `AnimacionGestosBrote`, y el grande y el coloso, en `AnimacionGestosArbol`; el paso de planta a gólem y la muerte, en `Brotar` y las suyas; el de piedra diminuto, en `AnimacionGestosBivalvo`, y su despertar, en `AnimacionDespertarBivalvo`; el de piedra pequeño, en `AnimacionGestosMuro` y `AnimacionMontarMuro`, y el ancho, en `AnimacionGestosBastion` y `AnimacionMontarBastion`; el grande y el coloso, en `AnimacionGestosCumulo` y `AnimacionMontarCumulo`; lo común a los cuatro, en `AnimacionLosas` |
| puñetazos y oficios del plata | `AnimacionPunos` y `AnimacionTrabajos`; cuánto tarda en llegar el golpe, en `Caracter.impacto` y `Golpe` |
| volverse hacia lo que golpea o trabaja | `Encaro`, para todos |
| rastro de tinta de los que se arrastran | `Rastro` y `GolemRastro` |

## El bivalvo

El de piedra diminuto son dos losas con bisagra detrás, un guijarro encima y otro en el suelo. Al despertar:

1. El guijarro del suelo rueda bajo la losa de abajo y la levanta por delante.
2. La tapa se abre del todo; el guijarro de encima cae por detrás y se deshace.
3. Aprieta la tapa y escupe otro guijarro, que cae en el sitio del primero.
4. La tapa vuelve a su abertura.

Anda rodando sobre el guijarro de delante. Muerde y trabaja con la tapa. Mientras espera bosteza, se esconde y asoma los ojos o escupe con tinta el guijarro de encima, que es el tapón del agujero de la tapa, y vuelve a caer en su sitio. En reposo se cierra, con el sello encendido en la tapa.

## El muro

El de piedra pequeño es un muro de dos bloques con el bivalvo encima. Al despertar tiembla, asoma los ojos y **se erosiona**: entre arenilla, las piedras rozan al deslizarse unas sobre otras hasta su sitio, sin cambiar de tamaño, primero las piernas, luego los hombros y tras ellos los guijarros. Al final abre la tapa. Al apagarse hace lo mismo al revés.

Para entrar y salir del reposo **se cierra y se abre**, como el bivalvo, con el mismo recorrido, más deprisa y sin arenilla: las piernas, en V, se juntan, son las dos hiladas de abajo y tapan la piedra de en medio; los hombros giran por delante como puertas y son las otras dos. Al abrirse, los hombros suben los guijarros que cuelgan de ellos.

Cuál de las dos toca lo dice `Montaje`, y los turnos de cada pieza están en `TurnosMuro`.

La tinta, negra, une las piedras (`Hilo`, el mismo que en el barro) y se estira cuando se separan. Sin sello no hay tinta, y las piedras quedan sueltas.

El pecho son tres losas: la del centro y los dos hombros. Lleva seis guijarros, repartidos de cuatro maneras (`Variante`): parejo, 3 y 3; diestro, 4 y 2; zurdo, 2 y 4; manco, 5 y 1. También cambia cómo van puestas las losas de las piernas. Apagados son el mismo muro. Se sortea al colocarlo, y la figura lo conserva al recogerlo.

| Gesto | Qué hace |
|---|---|
| escupir el tapón | como el bivalvo |
| mirarse el puño | lo sube y le da vueltas |
| encajarse una losa | se le sale una del tronco y la mete de un manotazo |
| hacerse el muro | se cierra entero, mira a los lados por la rendija y se vuelve a levantar |

Pega con un puño cada vez, girando el cuerpo; en los oficios mueve los dos brazos. En reposo es el muro, con el sello encendido en la tapa.

## El bastión

El de piedra ancho es un bloque de 2x2x1 con el bivalvo encima, a su tamaño. Las piedras son rígidas: miden lo mismo cerradas que abiertas y durante todo el movimiento. Al despertar y al apagarse rozan entre arenilla, y para el reposo se cierra y se abre, más deprisa. Sus turnos están en `TurnosBastion`: sube el vientre; las piernas, un bloque metido en cada brazo, suben y se meten entre el vientre y los pies, que son la hilada de abajo partida en dos (`PiernasBastion`); se apartan los brazos, y la bola que llevan encima rueda hasta quedar entre ellos y el pecho; se levantan un poco las dos losas del pecho, solo esas, porque las rocas de detrás siguen posadas, y se abre la tapa.

| Gesto | Qué hace |
|---|---|
| escupir el tapón | como el bivalvo |
| chocar los brazos | los adelanta y da dos palmadas de piedra |
| sentarse | saca las piernas, apoya el vientre en los pies y mira alrededor |
| hacerse el bloque | como el muro: se cierra, mira por la rendija y se levanta |

Al andar, los pies avanzan planos. Al golpear, la tinta se estira y el brazo sale despedido hacia delante.

## La cantera y el peñasco

Los de piedra grande y coloso son un cubo de rocas, de 2x2x2 y de 3x3x3. Lo que cambia de uno a otro está en `Cumulo` y en `Porte`; lo demás lo comparten. Cada roca mide lo mismo cerrada, de pie y mientras se mueve.

Cuándo sale cada roca, cuándo llega y cuánto se aparta a medio camino para no cruzarse con las demás se escribe junto al modelo (`cantera.py`, `penasco.py`), y el generador lo pasa a `Recorridos`. El orden es el mismo al despertar que al salir del reposo; al despertar va más despacio, con las rocas rozando entre arenilla. La última en moverse es la piedra que tapa la cara.

| Gesto | Qué hace |
|---|---|
| chocar los brazos | los adelanta y da dos palmadas de piedra (`Palmada`) |
| recolocar una piedra | la tinta levanta una de la espalda, la gira y la deja caer en su sitio |
| sacudirse | gira el cuerpo a tirones y suelta polvo |
| hacerse el bloque | como el muro: se cierra, asoma los ojos y se levanta |

Al levantar un brazo la tinta cede para que no se meta en la hombrera (`HombroSuelto`). Los pies avanzan planos, y las patas de atrás del peñasco van al contrario que las de delante (`PasoPlano`).

## Gestos del barro

| Gesto | Qué hace |
|---|---|
| asomarse | la tinta levanta la tapa y mira a los lados |
| sacudirse | gira la vasija a tirones y suelta polvo |
| mirarse los puños | sube un puño, lo mira, y luego el otro |

## Estados de la plata

| Estado | Bolas (hasta el ancho) | Grande y coloso |
|---|---|---|
| Apagado | planta en un charco oscuro | árbol en un charco oscuro |
| Despertando | la savia sube y cuaja | el tronco se abre y se levanta sobre las raíces |
| Levantándose | lo mismo, más corto, y se sacude como un flan | lo mismo, más corto, y sacude la copa |
| Esperando | temblar, mirarse la hoja, girarla | sacudir la copa, estirarse al sol; el grande choca los puños y la bola del coloso saluda y se esconde |
| Trabajando | un gesto por sello: segar, talar, picar, cuidar, cargar y alumbrar | los mismos |
| Combatiendo | guardia alta y puñetazo que se estira | guardia alta, pivote y puñetazo |
| Reposando | planta con la hoja encendida, mecida | árbol con la hoja encendida, mecido |
| Apagándose | se recoge en su planta | se recoge en su árbol |

Fuera de la máquina, en cualquier estado: andar, recibir un golpe y morir.

## Añadir otro material

Una clase que implemente `Caracter` y su entrada en `Caracter.de`; los gestos se dibujan en la `Animacion` de ese tipo. Lo que no se define queda como en el común: enciende y apaga al momento, sin gestos ni reposo. La máquina no se toca.
