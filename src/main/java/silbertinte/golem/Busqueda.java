package silbertinte.golem;

import java.util.Comparator;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Busqueda { // lo mas cercano al golem, dentro de su radio
    static @Nullable BlockPos bloque(Golem g, int abajo, int arriba, BiPredicate<BlockPos, BlockState> vale) {
        int r = Rendimiento.radio(g);
        BlockPos base = g.base(), mejor = null;
        double dist = Double.MAX_VALUE;
        for (BlockPos p : BlockPos.betweenClosed(base.offset(-r, -abajo, -r), base.offset(r, arriba, r))) {
            double d = g.distanceToSqr(Vec3.atBottomCenterOf(p));
            if (d < dist && g.level().isLoaded(p) && vale.test(p, g.level().getBlockState(p)) && !g.trabajo.apartado(p)) {
                mejor = p.immutable();
                dist = d;
            }
        }
        return mejor;
    }

    static <T extends Entity> @Nullable T ente(Golem g, Class<T> clase, Predicate<T> vale) {
        int r = Rendimiento.radio(g);
        return g.level().getEntitiesOfClass(clase, new AABB(g.base()).inflate(r, 8, r),
                e -> e.isAlive() && vale.test(e) && !g.trabajo.apartado(e.getUUID()))
            .stream().min(Comparator.comparingDouble(g::distanceToSqr)).orElse(null);
    }

    private Busqueda() {}
}
