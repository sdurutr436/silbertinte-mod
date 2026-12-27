package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Regreso implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        BlockPos b = g.base();
        double lejos = g.coloso() ? 4 : 3;
        return g.distanceToSqr(Vec3.atBottomCenterOf(b)) <= lejos * lejos ? null : new Ziel(this, b, b, lejos - 1, null, null);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) { return false; }
}
