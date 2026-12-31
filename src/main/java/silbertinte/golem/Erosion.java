package silbertinte.golem;

import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class Erosion { // cada piedra se gasta al deslizarse sobre las demas y se rehace en su sitio
    private static final float DESGASTE = .22F, ROCE = .025F;

    static void gastar(GolemModelo m, Turnos turnos, List<String> piedras, float x) {
        for (String p : piedras) {
            float viaje = turnos.viaje(p, Montaje.EROSION, x);
            ModelPart piedra = m.pieza(p);
            piedra.xScale = piedra.yScale = piedra.zScale = 1 - DESGASTE * viaje;
            piedra.zRot += ROCE * Mth.sin(x * 160) * viaje;
        }
    }

    private Erosion() {}
}
