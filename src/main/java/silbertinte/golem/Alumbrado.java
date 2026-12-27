package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Alumbrado implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (!Terreno.puedeRomper(g, l)) return null;
        BlockPos p = Busqueda.bloque(g, 4, 4, (q, s) -> oscuro(l, q, s));
        if (p == null) return null;
        if (g.bolsa.cosas().countItem(Items.TORCH) > 0) return Ziel.bloque(this, g, p);
        BlockPos c = Cofres.cercano(g, l, x -> x.countItem(Items.TORCH) > 0);
        return c == null ? null : Ziel.bloque(new Recado(s -> s.is(Items.TORCH)), g, c);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        if (Terreno.puedeRomper(g, l) && oscuro(l, z.pos(), l.getBlockState(z.pos())) && g.bolsa.cosas().removeItemType(Items.TORCH, 1).getCount() == 1) {
            g.actuar();
            l.setBlockAndUpdate(z.pos(), Blocks.TORCH.defaultBlockState());
        }
        return false;
    }

    @Override public boolean conserva(ItemStack s) { return s.is(Items.TORCH); }

    private static boolean oscuro(ServerLevel l, BlockPos p, BlockState s) {
        return s.isAir() && l.getBrightness(LightLayer.BLOCK, p) < 4
            && l.getBlockState(p.below()).isFaceSturdy(l, p.below(), Direction.UP) && Blocks.TORCH.defaultBlockState().canSurvive(l, p);
    }
}
