package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;

final class Terreno { // que puede romper un golem y como lo rompe
    static boolean puedeRomper(Golem g, ServerLevel l) { return ForgeEventFactory.getMobGriefingEvent(l, g); }

    static boolean puedeDestrozar(Golem g, ServerLevel l) { return !g.kraft().sanft() && puedeRomper(g, l); }

    static boolean rompible(ServerLevel l, BlockPos p) {
        BlockState s = l.getBlockState(p);
        return !s.isAir() && !s.hasBlockEntity() && s.getDestroySpeed(l, p) >= 0 && !(s.getBlock() instanceof LiquidBlock);
    }

    static void romper(Golem g, ServerLevel l, BlockPos p) {
        if (!rompible(l, p)) return;
        List<ItemStack> botin = Block.getDrops(l.getBlockState(p), l, p, null);
        if (g.kraft().still()) l.removeBlock(p, false); // destroyBlock suena y salpica
        else l.destroyBlock(p, false, g);
        botin.forEach(g.bolsa::guardar);
    }

    static void evento(Golem g, ServerLevel l, int evento, BlockPos p, int dato) {
        if (!g.kraft().still()) l.levelEvent(evento, p, dato);
    }

    private Terreno() {}
}
