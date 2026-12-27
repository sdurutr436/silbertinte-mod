package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.jspecify.annotations.Nullable;

final class Cantera implements Arbeit { // el coloso excava por capas delante de su sitio
    private static final int HONDO = 24;

    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (!Terreno.puedeDestrozar(g, l) || capa(g, l).isEmpty()) return null;
        return new Ziel(this, centro(g), g.base(), 1.5, null, null);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        if (!Terreno.puedeDestrozar(g, l)) return false;
        g.actuar();
        List<BlockPos> quedan = capa(g, l);
        int cuantos = Math.round(5 * g.kraft().fuerza() * g.kraft().radio()) * Rendimiento.menasPorGolpe(g);
        for (BlockPos p : quedan.subList(0, Math.min(cuantos, quedan.size()))) Terreno.romper(g, l, p);
        return !quedan.isEmpty() && !g.bolsa.llena();
    }

    @Override public int pausa() { return 10; }

    private static BlockPos centro(Golem g) { return g.base().relative(g.frente(), 5); }

    private static List<BlockPos> capa(Golem g, ServerLevel l) {
        BlockPos centro = centro(g);
        for (int dy = 0; dy <= HONDO; dy++) {
            List<BlockPos> quedan = BlockPos.betweenClosedStream(centro.offset(-2, -dy, -2), centro.offset(2, -dy, 2))
                .filter(p -> Terreno.rompible(l, p)).map(BlockPos::immutable).toList();
            if (!quedan.isEmpty()) return quedan;
        }
        return List.of();
    }
}
