package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Rebano implements Arbeit { // el coloso reune a los que se alejan
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        Animal a = Busqueda.ente(g, Animal.class, x -> extraviado(g, x));
        return a == null ? null : Ziel.ente(this, g, a);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        g.actuar();
        Vec3 casa = Vec3.atBottomCenterOf(g.base());
        double r = 10 * g.kraft().radio();
        for (Animal a : l.getEntitiesOfClass(Animal.class, g.getBoundingBox().inflate(r, 4, r), x -> extraviado(g, x)))
            a.getNavigation().moveTo(casa.x, casa.y, casa.z, 1.2);
        return false;
    }

    @Override public int pausa() { return 40; }

    private static boolean extraviado(Golem g, Animal a) { return a.distanceToSqr(Vec3.atBottomCenterOf(g.base())) > 64; }
}
