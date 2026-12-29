package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.util.Mth;

final class AnimacionTrabajosBivalvo { // sin brazos: todo lo hace con la boca y con el peso
    static void morder(GolemModelo m, float x) { // cierra cuando llega el golpe
        float cierra = tramo(x, Caracter.LLEGA - .1F, Caracter.LLEGA), carga = Mth.smoothstep(tramo(x, 0, .3F)) * (1 - cierra), muerde = cierra * suelta(x);
        AnimacionBivalvo.abrir(m, .75F * carga);
        AnimacionBivalvo.cerrar(m, muerde);
        m.root().z += 1.5F * carga - 6 * muerde;
        m.torso.xRot -= .1F * carga;
    }

    static void mover(GolemModelo m, GolemEstado s) {
        float x = s.accion, golpe = Mth.sin(x * Mth.PI), baja = tramo(x, .35F, Caracter.LLEGA + .05F), carga = Mth.smoothstep(tramo(x, 0, .3F)) * (1 - baja), cae = baja * suelta(x);
        switch (s.siegel) {
            case ERNTE -> segar(m, x, golpe);
            case FAELLER -> talar(m, carga, cae);
            case GRUBE -> picar(m, carga, cae);
            case HIRTE -> cuidar(m, x, golpe);
            case LATERNE -> AnimacionBivalvo.abrir(m, .7F * golpe); // enseña toda la luz
            case null, default -> tragar(m, carga, cae);
        }
    }

    private static void segar(GolemModelo m, float x, float golpe) { // barre a ras de suelo, a bocados
        m.root().yRot += Mth.cos(x * Mth.PI) * golpe;
        AnimacionBivalvo.abrir(m, .4F * Math.abs(Mth.sin(x * Mth.TWO_PI * 1.5F)));
    }

    private static void talar(GolemModelo m, float carga, float cae) { // muerde de costado
        m.root().yRot += .5F * carga - .4F * cae;
        m.torso.zRot += .35F * (carga + cae);
        AnimacionBivalvo.abrir(m, .6F * carga);
        AnimacionBivalvo.cerrar(m, cae);
    }

    private static void picar(GolemModelo m, float carga, float cae) { // se empina y se deja caer
        m.torso.xRot += .2F * cae - .5F * carga;
        AnimacionBivalvo.cerrar(m, Math.min(1, carga + cae));
    }

    private static void cuidar(GolemModelo m, float x, float golpe) { // asiente
        m.cabeza.xRot += .1F * Mth.sin(x * Mth.TWO_PI * 2) * golpe;
        m.torso.xRot += .1F * golpe;
    }

    private static void tragar(GolemModelo m, float carga, float cae) {
        AnimacionBivalvo.abrir(m, .7F * carga);
        AnimacionBivalvo.cerrar(m, cae);
        m.torso.xRot += .15F * carga - .1F * cae;
    }

    private static float suelta(float x) { return 1 - Mth.smoothstep(tramo(x, .6F, 1)); }

    private AnimacionTrabajosBivalvo() {}
}
