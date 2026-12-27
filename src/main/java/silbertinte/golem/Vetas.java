package silbertinte.golem;

import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.common.Tags;
import org.jspecify.annotations.Nullable;

final class Vetas implements Arbeit { // pica las menas a la vista
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (!Terreno.puedeDestrozar(g, l)) return null;
        BlockPos p = Busqueda.bloque(g, 6, 6, (q, s) -> s.is(Tags.Blocks.ORES) && !s.hasBlockEntity() && aLaVista(l, q));
        return p == null ? null : Ziel.bloque(this, g, p);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        if (!Terreno.puedeDestrozar(g, l)) return false;
        g.actuar();
        if (l.getBlockState(z.pos()).is(Tags.Blocks.ORES))
            BlockPos.betweenClosedStream(z.pos().offset(-1, -1, -1), z.pos().offset(1, 1, 1))
                .filter(p -> l.getBlockState(p).is(Tags.Blocks.ORES)).map(BlockPos::immutable)
                .sorted(Comparator.comparingDouble(p -> p.distSqr(z.pos()))).limit(Rendimiento.golpes(g) * Rendimiento.menasPorGolpe(g)).toList()
                .forEach(p -> Terreno.romper(g, l, p));
        return false;
    }

    @Override public int pausa() { return 10; }

    private static boolean aLaVista(ServerLevel l, BlockPos p) {
        for (Direction d : Direction.values())
            if (l.getBlockState(p.relative(d)).isAir()) return true;
        return false;
    }
}
