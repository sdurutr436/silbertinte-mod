package silbertinte.golem;

import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class PiernasBastion { // el bloque que duerme en la muesca del brazo y, de pie, va entre el pie y el vientre
    static final List<String> BLOQUES = List.of("pata_der", "pata_izq");
    private static final float SUBE = 6, ANTES = 2.2F, DESLIZA = 6, INCLINA = .4F; // SUBE: del suelo al alto del pie; en pixeles

    static void rodear(GolemModelo m, String bloque, float puesta) { // sube antes de meterse, y al reves: no atraviesa el pie
        m.pieza(bloque).y -= SUBE * (Math.min(1, ANTES * puesta) - puesta);
    }

    static void deslizar(GolemModelo m) { // los pies no se inclinan: avanzan planos
        deslizar(m.piernaDer, m.espinillaDer);
        deslizar(m.piernaIzq, m.espinillaIzq);
    }

    private static void deslizar(ModelPart pierna, ModelPart pie) {
        pie.z += DESLIZA * Mth.sin(pierna.xRot);
        pierna.xRot *= INCLINA;
        pie.xRot = -pierna.xRot;
    }

    private PiernasBastion() {}
}
