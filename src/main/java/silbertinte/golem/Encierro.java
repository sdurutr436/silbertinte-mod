package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class Encierro { // la espera en que se cierra entero y mira a los lados por la rendija
    static final float ENTRA = .3F, SALE = .74F; // de 0 a 1, a la par que EfectosMontar.encerrar

    static void mover(GolemModelo m, Montador montador, float alto, float x) {
        montador.montar(m, Montaje.BISAGRA, 1 - tramo(x, 0, ENTRA) + tramo(x, SALE, 1));
        float asoma = Mth.smoothstep(tramo(x, .36F, .42F)) * (1 - tramo(x, .66F, .7F));
        Concha.asomar(m, .6F * asoma, alto);
        m.cabeza.yRot += .3F * Mth.sin(Mth.TWO_PI * tramo(x, .42F, .68F)) * asoma;
    }

    private Encierro() {}
}
