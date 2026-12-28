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
| tiempos, gestos y ruidos de cada material | `golem/Caracter`; el barro, en `CaracterBarro`; el plata hasta el ancho, en `CaracterBrote`, y el grande y el coloso, en `CaracterArbol` |
| cómo se ven los gestos y el reposo | `golem/Animacion`; el barro, en `AnimacionGestosBarro`; el plata hasta el ancho, en `AnimacionGestosBrote`, y el grande y el coloso, en `AnimacionGestosArbol`; el paso de planta a gólem y la muerte, en `Brotar` y las suyas |
| puñetazos y oficios del plata | `AnimacionPunos` y `AnimacionTrabajos`; cuánto tarda en llegar el golpe, en `Caracter.impacto` y `Golpe` |
| rastro de tinta de los que se arrastran | `Rastro` y `GolemRastro` |

## Gestos del barro

| Gesto | Qué hace |
|---|---|
| asomarse | la tinta levanta la tapa y mira a los lados |
| sacudirse | gira la vasija a tirones y suelta polvo |
| mirarse los puños | sube un puño, lo mira, y luego el otro |

## Añadir otro material

Una clase que implemente `Caracter` y su entrada en `Caracter.de`; los gestos se dibujan en la `Animacion` de ese tipo. Lo que no se define queda como en el común: enciende y apaga al momento, sin gestos ni reposo. La máquina no se toca.
