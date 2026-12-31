package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class Concha { // la tapa, la cara y el tapon, los lleve quien los lleve
    static final float SALE = .34F, VUELVE = .74F; // el tapon, de 0 a 1
    private static final float ALTURA = 20, TEMBLOR = .05F, MIRA_ARRIBA = .12F; // altura, en pixeles

    static void abrir(GolemModelo m, float cuanto) { m.pieza("tapa").xRot -= cuanto; } // en radianes, sobre lo que ya esta abierto

    static void asomar(GolemModelo m, float cuanto, float alto) { // los ojos por la rendija; alto, lo que hay que subir la tinta para que se vean
        cerrar(m, -cuanto);
        m.cabeza.y -= alto * cuanto;
    }

    static void cerrar(GolemModelo m, float cuanto) { // de 0 a 1; la losa de abajo no se mueve
        m.apagar(p -> switch (p) {
            case "tapa", "cabeza" -> cuanto;
            default -> 0;
        });
    }

    static void escupir(GolemModelo m, float x) { // se hincha, sale el tapon con la tinta y vuelve a su agujero
        float aprieta = Mth.smoothstep(tramo(x, 0, SALE)) * (1 - tramo(x, SALE, SALE + .06F));
        float encaja = Mth.sin(Mth.PI * tramo(x, VUELVE, 1)), vuelo = tramo(x, SALE, VUELVE);
        cerrar(m, .8F * aprieta + .45F * encaja);
        m.pieza("tapa").zRot += TEMBLOR * Mth.sin(x * Mth.TWO_PI * 16) * aprieta;
        m.cabeza.xRot -= MIRA_ARRIBA * Mth.sin(Mth.PI * vuelo);
        ModelPart tapon = m.pieza("casco");
        float alto = ALTURA * 4 * vuelo * (1 - vuelo), inclinada = m.torso.xRot + m.cabeza.xRot + m.pieza("tapa").xRot;
        tapon.y -= alto * Mth.cos(inclinada); // a plomo, aunque la tapa este inclinada
        tapon.z += alto * Mth.sin(inclinada);
        tapon.xRot -= Mth.TWO_PI * vuelo;
    }

    private Concha() {}
}
