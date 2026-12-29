package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionTrabajos { // un gesto por oficio, para los que tienen brazos
    static void mover(GolemModelo m, GolemEstado s) {
        float x = s.accion, golpe = Mth.sin(x * Mth.PI), carga = Mth.smoothstep(tramo(x, 0, .35F)) * (1 - tramo(x, .4F, .55F)), suelta = tramo(x, .4F, .55F) * (1 - Mth.smoothstep(tramo(x, .7F, 1)));
        switch (s.siegel) {
            case ERNTE -> segar(m, x, golpe);
            case FAELLER -> talar(m, carga, suelta);
            case GRUBE -> picar(m, carga, suelta);
            case HIRTE -> cuidar(m, x, golpe);
            case LATERNE -> alumbrar(m, golpe);
            case null, default -> recoger(m, golpe);
        }
    }

    private static void segar(GolemModelo m, float x, float golpe) { // de un lado al otro, a ras de suelo
        m.torso.yRot += .8F * Mth.cos(x * Mth.PI) * golpe * 1.6F;
        m.torso.xRot += .3F * golpe;
        m.brazos(-.9F * golpe, -.9F * golpe);
    }

    private static void talar(GolemModelo m, float carga, float suelta) { // los dos brazos juntos, de costado
        m.torso.yRot += .8F * carga - .7F * suelta;
        m.torso.zRot += .08F * suelta;
        m.brazos(-1.4F * (carga + suelta), -1.4F * (carga + suelta));
        m.brazoDer.yRot -= .35F * suelta;
        m.brazoIzq.yRot += .35F * suelta;
    }

    private static void picar(GolemModelo m, float carga, float suelta) { // arriba y abajo
        m.torso.xRot += .4F * suelta - .2F * carga;
        m.brazos(-2.6F * carga - .8F * suelta, -2.6F * carga - .8F * suelta);
        AnimacionBrote.estirar(m, .1F * carga - .14F * suelta);
    }

    private static void cuidar(GolemModelo m, float x, float golpe) { // se inclina y acaricia
        m.torso.xRot += .22F * golpe;
        m.brazoDer.xRot -= 1.1F * golpe;
        m.brazoDer.yRot += .4F * Mth.sin(x * Mth.TWO_PI * 2) * golpe;
        m.pieza("hoja").zRot += .3F * golpe;
    }

    private static void alumbrar(GolemModelo m, float golpe) { // levanta la luz todo lo que puede
        AnimacionBrote.estirar(m, .1F * golpe);
        m.brazoDer.xRot -= 2.5F * golpe;
        m.pieza("hoja").xRot -= .25F * golpe;
    }

    private static void recoger(GolemModelo m, float golpe) { // abraza lo que tiene delante
        m.torso.xRot += .3F * golpe;
        m.brazos(-1.1F * golpe, -1.1F * golpe);
        m.brazoDer.yRot -= .4F * golpe;
        m.brazoIzq.yRot += .4F * golpe;
    }

    private AnimacionTrabajos() {}
}
