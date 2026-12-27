package silbertinte.golem;

import java.util.Comparator;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.jspecify.annotations.Nullable;

final class Cofres {
    static @Nullable Container en(ServerLevel l, BlockPos p) {
        var be = l.getBlockEntity(p);
        return be instanceof ChestBlockEntity || be instanceof BarrelBlockEntity ? (Container) be : null;
    }

    static @Nullable BlockPos cercano(Golem g, ServerLevel l, Predicate<Container> vale) {
        BlockPos base = g.base();
        return BlockPos.betweenClosedStream(base.offset(-8, -3, -8), base.offset(8, 3, 8))
            .filter(p -> en(l, p) != null && !g.trabajo.apartado(p) && vale.test(en(l, p)))
            .map(BlockPos::immutable).min(Comparator.comparingDouble(p -> p.distSqr(base))).orElse(null);
    }

    private Cofres() {}
}
