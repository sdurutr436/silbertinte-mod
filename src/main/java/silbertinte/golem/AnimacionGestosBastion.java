package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionGestosBastion { // lo que hace el bastion mientras espera
    static final float SENTADO = .25F, SE_ALZA = .78F; // de 0 a 1, a la par que CaracterBastion

    private static final float JUNTOS = 1; // al chocar los brazos, en radianes

    private final Montador montador;

    AnimacionGestosBastion(Montador montador) { this.montador = montador; }

    void mover(GolemModelo m, GestoBastion g, float x) { // x: de 0 a 1
        switch (g) {
            case ESCUPIR_EL_TAPON -> Concha.escupir(m, x);
            case CHOCAR_LOS_BRAZOS -> Palmada.mover(m, JUNTOS, x);
            case SENTARSE -> sentarse(m, x);
            case HACERSE_EL_BLOQUE -> Encierro.mover(m, montador, 0, x);
        }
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
