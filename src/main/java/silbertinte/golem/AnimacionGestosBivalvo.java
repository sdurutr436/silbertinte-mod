package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionGestosBivalvo { // lo que hace el bivalvo mientras espera
    private static final float ENTRADA = .2F;

    static void mover(GolemModelo m, GestoBivalvo g, float x) { // x: de 0 a 1
        float peso = Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / ENTRADA));
        switch (g) {
            case BOSTEZAR -> bostezar(m, x);
            case ESCONDERSE -> esconderse(m, x, peso);
            case ESCUPIR_EL_TAPON -> Concha.escupir(m, x);
        }
    }

    private static void bostezar(GolemModelo m, float x) { // abre despacio y cierra de golpe
        float abierto = Mth.smoothstep(tramo(x, 0, .5F)) * (1 - tramo(x, .74F, .82F));
        Concha.abrir(m, .6F * abierto + .03F * Mth.sin(x * Mth.TWO_PI * 9) * abierto);
        Concha.cerrar(m, Mth.sin(Mth.PI * tramo(x, .78F, 1)));
        m.torso.xRot -= .08F * abierto;
    }

    private static void esconderse(GolemModelo m, float x, float peso) { // se cierra y mira a los lados por la rendija
        float asoma = Mth.smoothstep(tramo(x, .3F, .4F)) * (1 - tramo(x, .72F, .76F));
        Concha.cerrar(m, peso * (1 - .55F * asoma));
        m.cabeza.yRot += .3F * Mth.sin(Mth.TWO_PI * tramo(x, .38F, .74F)) * asoma;
    }

    private AnimacionGestosBivalvo() {}
}
