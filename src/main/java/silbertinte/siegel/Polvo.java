package silbertinte.siegel;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import silbertinte.Element;

final class Polvo { // motas del color de la tinta
    static void en(ServerLevel level, Element e, Vec3 p, int cuantos) {
        level.sendParticles(new DustParticleOptions(e.color, 1.2F), p.x, p.y, p.z, cuantos, 0.08, 0.08, 0.08, 0);
    }

    static void estela(ServerLevel level, Element e, Vec3 de, Vec3 a) {
        int pasos = (int) (de.distanceTo(a) * 3) + 1;
        for (int i = 2; i <= pasos; i++) en(level, e, de.lerp(a, (double) i / pasos), 1);
    }

    private Polvo() {}
}
