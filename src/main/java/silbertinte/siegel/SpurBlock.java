package silbertinte.siegel;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.Element;

/** Sello pintado en el suelo que salta al pisarlo. */
final class SpurBlock extends Block implements EntityBlock {
    static final EnumProperty<Element> ELEMENTO = EnumProperty.create("element", Element.class);
    private static final VoxelShape FORMA = Block.column(14.0, 0.0, 1.0);

    SpurBlock(Properties p) {
        super(p);
        registerDefaultState(stateDefinition.any().setValue(ELEMENTO, Element.SILBER));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(ELEMENTO); }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState estado) { return new SpurEntidad(pos, estado); }

    @Override
    protected VoxelShape getShape(BlockState s, BlockGetter l, BlockPos p, CollisionContext c) { return FORMA; }

    @Override
    protected boolean canSurvive(BlockState s, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP);
    }

    @Override
    protected BlockState updateShape(BlockState s, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction dir,
                                     BlockPos vecino, BlockState estadoVecino, RandomSource r) {
        return dir == Direction.DOWN && !s.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState()
            : super.updateShape(s, level, ticks, pos, dir, vecino, estadoVecino, r);
    }

    @Override
    protected void entityInside(BlockState s, Level level, BlockPos pos, Entity e, InsideBlockEffectApplier efectos, boolean preciso) {
        if (level instanceof ServerLevel sl && e instanceof LivingEntity viva && viva.isAlive() && !viva.isSpectator()) {
            if (level.getBlockEntity(pos) instanceof SpurEntidad be
                    && Zauber.saltar(sl, be.duenio, viva, s.getValue(ELEMENTO), be.marcas)) level.removeBlock(pos, false);
        }
    }
}
