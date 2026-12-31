package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class PasoPlano { // los pies de piedra no se inclinan: avanzan planos
    private static final float DESLIZA = 6, INCLINA = .4F, ARRASTRA = 4, ALZA = 1.5F; // en pixeles, menos INCLINA

    static void deslizar(GolemModelo m) {
        deslizar(m.piernaDer, m.espinillaDer);
        deslizar(m.piernaIzq, m.espinillaIzq);
    }

    static void arrastrar(ModelPart pata, float fase, float paso) { // de una sola piedra
        pata.z += ARRASTRA * Mth.cos(fase) * paso;
        pata.y -= ALZA * Math.max(0, Mth.sin(fase)) * paso;
    }

    static void acompanar(ModelPart pata, float giro) { // la grupa da la vuelta con el cuerpo
        float x = pata.x, z = pata.z, c = Mth.cos(giro), s = Mth.sin(giro);
        pata.x = x * c + z * s;
        pata.z = z * c - x * s;
        pata.yRot += giro;
    }

    private static void deslizar(ModelPart pierna, ModelPart pie) {
        pie.z += DESLIZA * Mth.sin(pierna.xRot);
        pierna.xRot *= INCLINA;
        pie.xRot = -pierna.xRot;
    }

    private PasoPlano() {}
}
