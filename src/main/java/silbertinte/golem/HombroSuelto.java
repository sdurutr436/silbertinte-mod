package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class HombroSuelto { // al levantar un brazo la tinta cede, y no se mete en la hombrera
    static void ceder(GolemModelo m, float hondo) { // hondo: medio fondo del brazo, en pixeles
        ceder(m.brazoDer, hondo);
        ceder(m.brazoIzq, hondo);
    }

    private static void ceder(ModelPart brazo, float hondo) {
        float alza = Math.max(0, -brazo.xRot);
        brazo.y += hondo * Math.max(0, Mth.sin(alza));
        brazo.z -= hondo * (1 - Mth.cos(alza));
    }

    private HombroSuelto() {}
}
