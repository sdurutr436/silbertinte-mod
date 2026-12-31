package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

record Orden(float sale, float llega) { // cuando deja una pieza el bloque cerrado y cuando encaja en el cuerpo, de 0 a 1
    static final float TIEMBLA = .1F, EMPIEZA = .03F, ABRE = .8F; // ABRE: la tapa, siempre la ultima

    float puesta(float x) { return Mth.smoothstep(tramo(x, sale, llega)); }
}
