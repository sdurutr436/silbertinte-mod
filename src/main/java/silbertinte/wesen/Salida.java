package silbertinte.wesen;

import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import silbertinte.Element;

final class Salida implements Acto { // sale del papel mientras acuden las cuatro tintas
    @Override
    public void tick(Loescher b, ServerLevel l, int pasado) {
        List<Element> tintas = b.llamada;
        for (int i = 0; i < tintas.size(); i++) {
            Vec3 de = b.position().add(Vec3.atLowerCornerOf(Direction.from2DDataValue(i).getUnitVec3i()).scale(2));
            Vec3 p = de.lerp(b.position(), pasado % 20 / 20.0);
            l.sendParticles(new DustParticleOptions(tintas.get(i).color, 1.5F), p.x, p.y + .1, p.z, 3, .08, .02, .08, 0);
        }
        if (pasado % 3 == 0) b.hojas(l, 3);
        if (pasado == Loescher.Akt.SALIR.dura - 1) b.suelo.blanquear(l, b.blockPosition(), 6);
    }
}
