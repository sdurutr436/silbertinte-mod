package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import org.jspecify.annotations.Nullable;

final class Descarga implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        BlockPos p = Cofres.cercano(g, l, c -> true);
        return p == null ? null : Ziel.bloque(this, g, p);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        Container c = Cofres.en(l, z.pos());
        if (c == null) return false;
        boolean sobra = false;
        for (int i = 0; i < g.bolsa.cosas().getContainerSize(); i++) {
            ItemStack s = g.bolsa.cosas().getItem(i);
            if (s.isEmpty() || g.bolsa.conserva(s)) continue;
            ItemStack resto = HopperBlockEntity.addItem(null, c, s, null);
            g.bolsa.cosas().setItem(i, resto);
            sobra |= !resto.isEmpty();
        }
        if (sobra) g.trabajo.apartar(z.pos());
        return false;
    }
}
