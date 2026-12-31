package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionGestosMuro { // lo que hace el muro mientras espera
    static final float SUELTO = .3F, EMPUJA = .6F, ENCAJA = .7F; // la losa, de 0 a 1, a la par que CaracterMuro
    private static final float SALE = 4; // en pixeles

    private final Montador montador;

    AnimacionGestosMuro(Montador montador) { this.montador = montador; }

    void mover(GolemModelo m, GestoMuro g, float x) { // x: de 0 a 1
        switch (g) {
            case ESCUPIR_EL_TAPON -> Concha.escupir(m, x);
            case MIRARSE_EL_PUNO -> mirarseElPuno(m, x);
            case ENCAJARSE_UN_SILLAR -> encajar(m, x);
            case HACERSE_EL_MURO -> Encierro.mover(m, montador, 0, x);
        }
    }

    private static void mirarseElPuno(GolemModelo m, float x) { // lo sube y le da vueltas
        float peso = meseta(x, .2F);
        m.brazoDer.xRot -= 1.7F * peso;
        m.brazoDer.yRot -= .7F * peso;
        m.antebrazoDer.xRot -= .7F * peso;
        m.antebrazoDer.yRot += .9F * Mth.sin(tramo(x, .25F, .8F) * Mth.TWO_PI * 2) * peso;
        m.cabeza.yRot += .35F * peso;
        m.cabeza.xRot += .15F * peso;
    }

    private static void encajar(GolemModelo m, float x) { // se le sale la losa del centro y la mete de un manotazo
        float fuera = Mth.smoothstep(tramo(x, .05F, SUELTO)) * (1 - tramo(x, EMPUJA, ENCAJA));
        float mano = Mth.smoothstep(tramo(x, SUELTO, EMPUJA)) * (1 - Mth.smoothstep(tramo(x, .8F, 1))), golpe = Mth.sin(Mth.PI * tramo(x, ENCAJA, .85F));
        m.pieza("tronco").z -= SALE * fuera;
        m.brazoDer.xRot -= 1.3F * mano;
        m.brazoDer.yRot -= (1.1F + .25F * tramo(x, EMPUJA, ENCAJA)) * mano;
        m.cabeza.xRot += .2F * meseta(x, .2F);
        Concha.cerrar(m, .7F * golpe);
        m.torso.zRot += .06F * golpe;
    }

    private static float meseta(float x, float entrada) { return Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / entrada)); }
}
