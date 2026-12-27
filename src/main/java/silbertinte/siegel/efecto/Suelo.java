package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.common.ForgeHooks;

public final class Suelo { // cambios en el mundo que comparten varios elementos, con sus permisos
    public static boolean puede(ServerLevel level, Player c, BlockPos pos) {
        return c.mayBuild() && level.mayInteract(c, pos);
    }

    static boolean puedeRomper(ServerLevel level, Player c, BlockPos pos) { // avisa a las protecciones de Forge
        return puede(level, c, pos)
            && !(c instanceof ServerPlayer sp && ForgeHooks.onBlockBreakEvent(level, sp.gameMode(), sp, pos) == -1);
    }

    static void romper(Poder p, Player c, BlockPos pos, boolean suelta) {
        ServerLevel level = p.level();
        if (!p.k().still()) level.destroyBlock(pos, suelta, c);
        else { // destroyBlock suena y salpica
            BlockState s = level.getBlockState(pos);
            if (suelta) Block.dropResources(s, level, pos, null, c, ItemStack.EMPTY);
            level.removeBlock(pos, false);
        }
    }

    static void encender(ServerLevel level, Player c, BlockPos pos, boolean si) {
        BlockState s = level.getBlockState(pos);
        if ((s.getBlock() instanceof CampfireBlock || s.getBlock() instanceof CandleBlock) && puede(level, c, pos)
            && s.getValue(BlockStateProperties.LIT) != si && level.getFluidState(pos).isEmpty())
            level.setBlockAndUpdate(pos, s.setValue(BlockStateProperties.LIT, si));
    }

    static void abonar(Poder p, Player c, BlockPos pos) {
        ServerLevel level = p.level();
        BlockState s = level.getBlockState(pos);
        if (s.getBlock() instanceof BonemealableBlock b && puede(level, c, pos)
            && b.isValidBonemealTarget(level, pos, s, BonemealSource.INTERACTION)) {
            if (b.isBonemealSuccess(level, level.getRandom(), pos, s, BonemealSource.INTERACTION))
                b.performBonemeal(level, level.getRandom(), pos, s, BonemealSource.INTERACTION);
            brotar(p, pos);
        }
    }

    static void brotar(Poder p, BlockPos pos) { // las motas verdes del abono
        if (!p.k().still()) p.level().levelEvent(1505, pos, 8);
    }

    private Suelo() {}
}
