package silbertinte.golem;

import java.util.List;
import net.minecraft.util.Mth;

final class Erosion { // las piedras rozan unas con otras al deslizarse
    private static final float ROCE = .025F;

    static void rozar(GolemModelo m, Turnos turnos, List<String> piedras, float x) { // tiemblan, sin cambiar de tamano
        for (String p : piedras) m.pieza(p).zRot += ROCE * Mth.sin(x * 160) * turnos.viaje(p, Montaje.EROSION, x);
    }

    private Erosion() {}
}
