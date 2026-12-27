package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

/** Repetidor de magia sobre una peana. */
public final class LeitkristallBlock extends BaseEntityBlock {
    private static final VoxelShape FORMA = Block.box(4, 0, 4, 12, 15, 12);

    LeitkristallBlock(Properties p) { super(p); }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter l, BlockPos p, CollisionContext c) { return FORMA; }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new LeitkristallEntity(pos, state); }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? null : (l, p, s, e) -> ((LeitkristallEntity) e).tick((ServerLevel) l);
    }
}
