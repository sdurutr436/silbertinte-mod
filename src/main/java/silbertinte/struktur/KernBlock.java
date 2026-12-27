package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

/** Bloque central de una estructura despierta: lleva el modelo de 3x3x3. */
public final class KernBlock extends BaseEntityBlock {
    public static final EnumProperty<Direction> FRENTE = HorizontalDirectionalBlock.FACING;
    private static final VoxelShape ESTRADO = Block.box(0, 0, 0, 16, 6, 16);
    final Strukturen.Typ typ;

    KernBlock(Properties p, Strukturen.Typ typ) {
        super(p);
        this.typ = typ;
        registerDefaultState(stateDefinition.any().setValue(FRENTE, Direction.NORTH));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(FRENTE); }

    /** Entero para poder apuntarle; el Klangkreis solo choca en su estrado. */
    @Override protected VoxelShape getShape(BlockState s, BlockGetter l, BlockPos p, CollisionContext c) { return Shapes.block(); }

    @Override protected VoxelShape getCollisionShape(BlockState s, BlockGetter l, BlockPos p, CollisionContext c) {
        return typ == Strukturen.Typ.KLANGKREIS ? ESTRADO : Shapes.block();
    }

    @Override protected boolean propagatesSkylightDown(BlockState s) { return true; }

    @Override protected float getShadeBrightness(BlockState s, BlockGetter l, BlockPos p) { return 1; }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return typ.entidad.get().create(pos, state); }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? null : (l, p, s, e) -> ((KernEntity) e).tick((ServerLevel) l);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return level.getBlockEntity(pos) instanceof KernEntity k ? k.usar(stack, player, hand) : InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return level.getBlockEntity(pos) instanceof KernEntity k ? k.usarVacio(player) : InteractionResult.PASS;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (player.isCreative() && level.getBlockEntity(pos) instanceof KernEntity k) k.sinBotin = true;
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override protected ItemStack getCloneItemStack(LevelReader l, BlockPos p, BlockState s, boolean data) { return ItemStack.EMPTY; }
}
