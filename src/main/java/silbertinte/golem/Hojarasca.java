package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import silbertinte.Siegel;

final class Hojarasca implements Pasiva { // el coloso que tala se abre paso entre las hojas
    static boolean aparta(Golem g) { return g.coloso() && g.siegel() == Siegel.FAELLER && !g.kraft().sanft(); }

    @Override public void tick(Golem g, ServerLevel l) {
        if (!aparta(g) || !g.horizontalCollision || !Terreno.puedeRomper(g, l)) return;
        for (BlockPos p : BlockPos.betweenClosed(g.getBoundingBox().inflate(.4, 0, .4))) {
            BlockState s = l.getBlockState(p);
            if (s.is(BlockTags.LEAVES) && !(s.getBlock() instanceof LeavesBlock && s.getValue(LeavesBlock.PERSISTENT)))
                l.destroyBlock(p, true, g);
        }
    }
}
