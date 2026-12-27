package silbertinte.golem;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Tala implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (!Terreno.puedeDestrozar(g, l)) return null;
        Set<BlockPos> descartados = new HashSet<>();
        BlockPos p = Busqueda.bloque(g, 3, 4, (q, s) -> {
            if (!s.is(BlockTags.LOGS) || descartados.contains(q)) return false;
            BlockState debajo = l.getBlockState(q.below());
            if (debajo.is(BlockTags.LOGS) || !debajo.isSolidRender()) return false;
            Set<BlockPos> vistos = new HashSet<>();
            if (Arbol.troncos(l, q.immutable(), vistos) != null) return true;
            descartados.addAll(vistos);
            return false;
        });
        List<BlockPos> troncos = p == null ? null : Arbol.troncos(l, p);
        return troncos == null ? null : new Ziel(this, p, p, g.tamano().alcance, null, troncos);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        if (!Terreno.puedeRomper(g, l)) return false;
        List<BlockPos> troncos = z.bloques();
        g.actuar();
        BlockState raiz = l.getBlockState(z.pos()); // la raiz manda y cae la ultima
        List<BlockPos> pie = troncos.stream().filter(p -> p.getY() == z.pos().getY()).toList();
        boolean fin = g.coloso() || troncos.size() <= pie.size();
        if (!fin) {
            for (int i = Math.min(Rendimiento.golpes(g), troncos.size() - pie.size()); i > 0; i--) Terreno.romper(g, l, troncos.removeFirst());
            return true;
        }
        troncos.forEach(p -> Terreno.romper(g, l, p));
        troncos.clear();
        replantar(l, raiz, pie.size() >= 4 ? pie.subList(0, 4) : List.of(z.pos()));
        return false;
    }

    @Override public int pausa() { return 15; }

    private static void replantar(ServerLevel l, BlockState raiz, List<BlockPos> donde) {
        BlockState planton = Arbol.planton(raiz).defaultBlockState();
        if (!raiz.is(BlockTags.LOGS) || planton.isAir()) return;
        for (BlockPos p : donde)
            if (l.getBlockState(p).isAir() && planton.canSurvive(l, p)) l.setBlockAndUpdate(p, planton);
    }
}
