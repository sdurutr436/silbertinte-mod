package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionGestosBivalvo { // lo que hace el bivalvo mientras espera
    private static final float ENTRADA = .2F, ALTURA = 20, TEMBLOR = .05F, MIRA_ARRIBA = .12F; // altura, en pixeles

    static void mover(GolemModelo m, GestoBivalvo g, float x) { // x: de 0 a 1
        float peso = Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / ENTRADA));
        switch (g) {
            case BOSTEZAR -> bostezar(m, x);
            case ESCONDERSE -> esconderse(m, x, peso);
            case ESCUPIR_EL_TAPON -> escupir(m, x);
        }
    }

    private static void bostezar(GolemModelo m, float x) { // abre despacio y cierra de golpe
        float abierto = Mth.smoothstep(tramo(x, 0, .5F)) * (1 - tramo(x, .74F, .82F));
        AnimacionBivalvo.abrir(m, .6F * abierto + .03F * Mth.sin(x * Mth.TWO_PI * 9) * abierto);
        AnimacionBivalvo.cerrar(m, Mth.sin(Mth.PI * tramo(x, .78F, 1)));
        m.torso.xRot -= .08F * abierto;
    }

    private static void esconderse(GolemModelo m, float x, float peso) { // se cierra y mira a los lados por la rendija
        float asoma = Mth.smoothstep(tramo(x, .3F, .4F)) * (1 - tramo(x, .72F, .76F));
        AnimacionBivalvo.cerrar(m, peso * (1 - .55F * asoma));
        m.cabeza.yRot += .3F * Mth.sin(Mth.TWO_PI * tramo(x, .38F, .74F)) * asoma;
    }

    private static void escupir(GolemModelo m, float x) { // se hincha, sale el tapon con la tinta y vuelve a su agujero
        float aprieta = Mth.smoothstep(tramo(x, 0, GestoBivalvo.SALE)) * (1 - tramo(x, GestoBivalvo.SALE, GestoBivalvo.SALE + .06F));
        float encaja = Mth.sin(Mth.PI * tramo(x, GestoBivalvo.VUELVE, 1)), vuelo = tramo(x, GestoBivalvo.SALE, GestoBivalvo.VUELVE);
        AnimacionBivalvo.cerrar(m, .8F * aprieta + .45F * encaja);
        m.pieza("tapa").zRot += TEMBLOR * Mth.sin(x * Mth.TWO_PI * 16) * aprieta;
        m.cabeza.xRot -= MIRA_ARRIBA * Mth.sin(Mth.PI * vuelo);
        ModelPart tapon = m.pieza("casco");
        float alto = ALTURA * 4 * vuelo * (1 - vuelo), inclinada = m.torso.xRot + m.cabeza.xRot + m.pieza("tapa").xRot;
        tapon.y -= alto * Mth.cos(inclinada); // a plomo, aunque la tapa este inclinada
        tapon.z += alto * Mth.sin(inclinada);
        tapon.xRot -= Mth.TWO_PI * vuelo;
    }

    private AnimacionGestosBivalvo() {}
}
