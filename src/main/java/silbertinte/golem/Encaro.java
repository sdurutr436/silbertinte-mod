package silbertinte.golem;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Encaro { // mientras dura la accion, se vuelve hacia lo que golpea o trabaja; si no, solo giraria la cabeza
    private static final float GIRO = 25; // grados por tick
    private final Golem golem;
    private @Nullable Vec3 punto; // solo en el servidor; el cliente sigue a la cabeza

    Encaro(Golem golem) { this.golem = golem; }

    void mirar(Vec3 punto) {
        this.punto = punto;
        golem.getLookControl().setLookAt(punto);
    }

    void tick() {
        if (golem.accion(0) <= 0) {
            punto = null;
            return;
        }
        if (punto != null) golem.getLookControl().setLookAt(punto.x, punto.y, punto.z, GIRO, golem.getMaxHeadXRot());
        golem.yBodyRot = Mth.approachDegrees(golem.yBodyRot, golem.yHeadRot, GIRO);
    }
}
