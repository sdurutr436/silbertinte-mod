package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionGestosBastion { // lo que hace el bastion mientras espera
    static final float SENTADO = .25F, SE_ALZA = .78F; // de 0 a 1, a la par que CaracterBastion
    static final float[] CHOQUES = {.4F, .62F};
    private static final float ANTES = .1F, ESTIRA = 7, ABIERTOS = .55F, JUNTOS = 1; // ESTIRA, en pixeles

    private final Montador montador;

    AnimacionGestosBastion(Montador montador) { this.montador = montador; }

    void mover(GolemModelo m, GestoBastion g, float x) { // x: de 0 a 1
        switch (g) {
            case ESCUPIR_EL_TAPON -> Concha.escupir(m, x);
            case CHOCAR_LOS_BRAZOS -> chocar(m, x);
            case SENTARSE -> sentarse(m, x);
            case HACERSE_EL_BLOQUE -> Encierro.mover(m, montador, x);
        }
    }

    private static void chocar(GolemModelo m, float x) { // los adelanta y da dos palmadas de piedra
        float peso = Mth.smoothstep(tramo(x, 0, .25F)) * (1 - Mth.smoothstep(tramo(x, .75F, 1))), junta = 0;
        for (float c : CHOQUES) junta += tramo(x, c - ANTES, c) * (1 - Mth.smoothstep(tramo(x, c, c + ANTES)));
        float gira = (ABIERTOS + (JUNTOS - ABIERTOS) * junta) * peso;
        m.brazos(-1.45F * peso, -1.45F * peso);
        m.brazoDer.yRot -= gira;
        m.brazoIzq.yRot += gira;
        m.antebrazoDer.y += ESTIRA * peso;
        m.antebrazoIzq.y += ESTIRA * peso;
        Concha.cerrar(m, .4F * junta * peso);
    }

    private static void sentarse(GolemModelo m, float x) { // saca las piernas y apoya el vientre; mira alrededor
        float baja = tramo(x, .03F, SENTADO), peso = baja * (1 - Mth.smoothstep(tramo(x, SE_ALZA, 1)));
        float aparta = Math.min(1, 2 * peso); // los bloques salen antes de que el vientre llegue abajo
        m.apagar(p -> switch (Turnos.parte(p)) {
            case "torso", "cintura", "espalda", "pie" -> peso;
            case "pata" -> aparta;
            default -> 0;
        });
        for (String b : PiernasBastion.BLOQUES) PiernasBastion.rodear(m, b, 1 - aparta);
        m.cabeza.yRot += .4F * Mth.sin(Mth.TWO_PI * tramo(x, .35F, .75F)) * peso;
        Concha.cerrar(m, .5F * Mth.sin(Mth.PI * tramo(x, SENTADO, SENTADO + .1F)));
    }
}
