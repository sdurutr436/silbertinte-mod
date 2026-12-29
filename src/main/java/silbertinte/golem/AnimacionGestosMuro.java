package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionGestosMuro { // lo que hace el muro mientras espera
    static final float SUELTO = .3F, EMPUJA = .6F, ENCAJA = .7F; // el sillar, de 0 a 1, a la par que CaracterMuro
    private static final float SALE = 4; // en pixeles

    static void mover(GolemModelo m, GestoMuro g, float x) { // x: de 0 a 1
        switch (g) {
            case ESCUPIR_EL_TAPON -> Concha.escupir(m, x);
            case MIRARSE_LA_MANO -> mirarseLaMano(m, x);
            case ENCAJARSE_UN_SILLAR -> encajar(m, x);
            case HACERSE_EL_MURO -> hacerseElMuro(m, x);
        }
    }

    private static void mirarseLaMano(GolemModelo m, float x) { // la sube, y abre y cierra los dedos
        float peso = meseta(x, .2F), dedos = Mth.sin(tramo(x, .25F, .8F) * Mth.TWO_PI * 2);
        m.brazoDer.xRot -= 1.7F * peso;
        m.brazoDer.yRot -= .7F * peso;
        m.antebrazoDer.xRot -= .7F * peso;
        Mano.abrir(m, "der", Math.max(0, dedos));
        Mano.cerrar(m, "der", Math.max(0, -dedos));
        m.cabeza.yRot += .35F * peso;
        m.cabeza.xRot += .15F * peso;
    }

    private static void encajar(GolemModelo m, float x) { // se le sale una losa del tronco y la mete de un manotazo
        float fuera = Mth.smoothstep(tramo(x, .05F, SUELTO)) * (1 - tramo(x, EMPUJA, ENCAJA));
        float mano = Mth.smoothstep(tramo(x, SUELTO, EMPUJA)) * (1 - Mth.smoothstep(tramo(x, .8F, 1))), golpe = Mth.sin(Mth.PI * tramo(x, ENCAJA, .85F));
        m.pieza("tronco_izq").z -= SALE * fuera;
        m.brazoDer.xRot -= 1.3F * mano;
        m.brazoDer.yRot -= (1.1F + .25F * tramo(x, EMPUJA, ENCAJA)) * mano;
        Mano.abrir(m, "der", mano);
        m.cabeza.xRot += .2F * meseta(x, .2F);
        Concha.cerrar(m, .7F * golpe);
        m.torso.zRot += .06F * golpe;
    }

    private static void hacerseElMuro(GolemModelo m, float x) { // se apila entero y mira a los lados por la rendija
        AnimacionMontarMuro.mover(m, 1 - tramo(x, 0, .3F) + tramo(x, .74F, 1));
        float asoma = Mth.smoothstep(tramo(x, .36F, .42F)) * (1 - tramo(x, .66F, .7F));
        Concha.cerrar(m, -.6F * asoma);
        m.cabeza.yRot += .3F * Mth.sin(Mth.TWO_PI * tramo(x, .42F, .68F)) * asoma;
    }

    private static float meseta(float x, float entrada) { return Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / entrada)); }

    private AnimacionGestosMuro() {}
}
