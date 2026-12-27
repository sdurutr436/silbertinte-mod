package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.rohre.Anschluss;

/** Relleno invisible de una estructura. Los usos y las tolvas pasan al centro. */
public final class TeilBlock extends BaseEntityBlock implements WorldlyContainerHolder, Anschluss {
    public static final BooleanProperty BAJO = BooleanProperty.create("bajo");
    private static final VoxelShape LOSA = Block.box(0, 0, 0, 16, 6, 16);

    TeilBlock(Properties p) {
        super(p);
        registerDefaultState(stateDefinition.any().setValue(BAJO, false));
    }

    /** El Mondkolben da tinta por sus cuatro tomas: abajo, en el medio de cada lado (las que ensena su modelo). */
    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) {
        if (!(level.getBlockEntity(pos) instanceof TeilEntity t) || t.centro == null) return false;
        if (cara.getAxis().isVertical() || !pos.equals(t.centro.below().relative(cara))) return false;
        if (level instanceof LevelReader r && !r.hasChunkAt(t.centro)) return false;
        return level.getBlockState(t.centro).is(Strukturen.Typ.MONDKOLBEN.bloque.get());
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(BAJO); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new TeilEntity(pos, state); }
    @Override protected RenderShape getRenderShape(BlockState s) { return RenderShape.INVISIBLE; }
    @Override protected boolean propagatesSkylightDown(BlockState s) { return true; }
    @Override protected float getShadeBrightness(BlockState s, BlockGetter l, BlockPos p) { return 1; }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter l, BlockPos p, CollisionContext c) {
        return s.getValue(BAJO) ? LOSA : Shapes.block();
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.getBlockEntity(pos) instanceof TeilEntity t && t.centro != null && level.getBlockState(t.centro).getBlock() instanceof KernBlock)
            return level.getBlockState(t.centro).useItemOn(stack, level, player, hand, hit.withPosition(t.centro));
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.getBlockEntity(pos) instanceof TeilEntity t && t.centro != null && level.getBlockState(t.centro).getBlock() instanceof KernBlock)
            return level.getBlockState(t.centro).useWithoutItem(level, player, hit.withPosition(t.centro));
        return InteractionResult.PASS;
    }

    @Override
    public WorldlyContainer getContainer(BlockState state, LevelAccessor level, BlockPos pos) {
        // solo el matraz y el horno admiten tolvas por cualquier parte
        return level.getBlockEntity(pos) instanceof TeilEntity t && t.centro != null && level.getBlockEntity(t.centro) instanceof KernEntity k
            ? k : null;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (player.isCreative() && level.getBlockEntity(pos) instanceof TeilEntity t) t.sinBotin = true;
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override protected ItemStack getCloneItemStack(LevelReader l, BlockPos p, BlockState s, boolean data) { return ItemStack.EMPTY; }
}
