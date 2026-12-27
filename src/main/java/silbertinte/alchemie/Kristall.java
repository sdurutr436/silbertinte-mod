package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jspecify.annotations.Nullable;
import silbertinte.Entdeckung;

public class Kristall extends AmethystClusterBlock {
    public enum Roca implements StringRepresentable { // las mismas que en herramientas/kristalle.py
        STONE(Blocks.STONE), DEEPSLATE(Blocks.DEEPSLATE), GRANITE(Blocks.GRANITE), DIORITE(Blocks.DIORITE), ANDESITE(Blocks.ANDESITE), TUFF(Blocks.TUFF);

        private final Block bloque;

        Roca(Block bloque) { this.bloque = bloque; }

        public static Roca de(BlockState s) {
            for (Roca r : values()) if (s.is(r.bloque)) return r;
            return STONE;
        }

        @Override public String getSerializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
    }

    public static final EnumProperty<Roca> ROCA = EnumProperty.create("roca", Roca.class);

    public Kristall(Properties props) {
        super(12, 12, props);
        registerDefaultState(defaultBlockState().setValue(ROCA, Roca.STONE));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        super.createBlockStateDefinition(b);
        b.add(ROCA);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext c) {
        BlockState s = super.getStateForPlacement(c);
        return s == null ? null : s.setValue(ROCA, Roca.de(c.getLevel().getBlockState(c.getClickedPos().relative(c.getClickedFace().getOpposite()))));
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        Entdeckung.descubrir(player, "kristalle");
        return super.playerWillDestroy(level, pos, state, player);
    }
}
