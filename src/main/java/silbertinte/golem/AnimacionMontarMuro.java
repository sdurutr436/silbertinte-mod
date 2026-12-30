package silbertinte.golem;

import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionMontarMuro { // del muro al cuerpo, y al reves
    private static final List<String> GASTADAS = List.of("tronco", "muslo_der", "muslo_izq", "pie_der", "pie_izq", "hombro_der", "hombro_izq", "canto2_der", "canto2_izq", "canto3_der", "canto3_izq"),
        PUERTAS = List.of("hombro_der", "hombro_izq", "canto1_der", "canto1_izq");
    private static final float BARRIDO = 8; // lo que se adelanta un hombro al girar, en pixeles
    private static final float DESGASTE = .22F, ROCE = .025F;

    static void mover(GolemModelo m, Montaje como, float x) { // x: de 0, muro, a 1, de pie
        m.apagar(p -> 1 - OrdenMuro.de(p, como).puesta(x));
        for (String p : PUERTAS) m.pieza(p).z -= BARRIDO * viaje(p, como, x); // giran por delante, como puertas
        if (como == Montaje.EROSION) erosionar(m, x);
    }

    private static void erosionar(GolemModelo m, float x) { // cada piedra se gasta al deslizarse sobre las demas y se rehace en su sitio
        for (String p : GASTADAS) {
            float viaje = viaje(p, Montaje.EROSION, x);
            ModelPart piedra = m.pieza(p);
            piedra.xScale = piedra.yScale = piedra.zScale = 1 - DESGASTE * viaje;
            piedra.zRot += ROCE * Mth.sin(x * 160) * viaje;
        }
    }

    private static float viaje(String pieza, Montaje como, float x) { return Mth.sin(Mth.PI * OrdenMuro.de(pieza, como).puesta(x)); } // 0 en los dos extremos

    private AnimacionMontarMuro() {}
}
