package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class Palmada { // adelanta los brazos y los choca dos veces
    static final float[] CHOQUES = {.4F, .62F}; // de 0 a 1, a la par que el Caracter
    private static final float ANTES = .1F, ESTIRA = 7, SEPARA = .45F; // ESTIRA, en pixeles

    static void mover(GolemModelo m, float juntos, float x) { // juntos: el giro con que se tocan, en radianes
        float peso = Mth.smoothstep(tramo(x, 0, .25F)) * (1 - Mth.smoothstep(tramo(x, .75F, 1))), junta = 0;
        for (float c : CHOQUES) junta += tramo(x, c - ANTES, c) * (1 - Mth.smoothstep(tramo(x, c, c + ANTES)));
        float gira = (juntos - SEPARA * (1 - junta)) * peso;
        m.brazos(-1.45F * peso, -1.45F * peso);
        m.brazoDer.yRot -= gira;
        m.brazoIzq.yRot += gira;
        m.antebrazoDer.y += ESTIRA * peso;
        m.antebrazoIzq.y += ESTIRA * peso;
        Concha.cerrar(m, .4F * junta * peso);
    }

    private Palmada() {}
}
