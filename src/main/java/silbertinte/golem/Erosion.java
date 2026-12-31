package silbertinte.golem;

import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class Erosion { // las piedras rozan unas con otras al deslizarse
    private static final float DESGASTE = .22F, ROCE = .025F;

    static void rozar(GolemModelo m, Turnos turnos, List<String> piedras, float x) { // tiemblan, sin cambiar de tamano
        for (String p : piedras) m.pieza(p).zRot += ROCE * Mth.sin(x * 160) * turnos.viaje(p, Montaje.EROSION, x);
    }

    static void gastar(GolemModelo m, Turnos turnos, List<String> piedras, float x) { // ademas se gastan, y se rehacen en su sitio
        rozar(m, turnos, piedras, x);
        for (String p : piedras) {
            ModelPart piedra = m.pieza(p);
            piedra.xScale = piedra.yScale = piedra.zScale = 1 - DESGASTE * turnos.viaje(p, Montaje.EROSION, x);
        }
    }

    private Erosion() {}
}
