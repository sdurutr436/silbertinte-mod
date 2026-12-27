package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;

/** Tuberia con volante: se cierra a mano o con redstone. */
public class RohrventilBlock extends RohrBlock {
    public static final BooleanProperty ABIERTO = BooleanProperty.create("abierto");
    public static final BooleanProperty ACTIVADO = BooleanProperty.create("activado");
    /** El volante va en la primera cara libre, en este orden (como en rohre.py). */
    private static final Direction[] LIBRES = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};

    public RohrventilBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(ABIERTO, true).setValue(ACTIVADO, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        super.createBlockStateDefinition(b);
        b.add(ABIERTO, ACTIVADO);
    }

    @Override boolean deja(BlockState s, Element e) { return s.getValue(ABIERTO) && !s.getValue(ACTIVADO); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx).setValue(ACTIVADO, ctx.getLevel().hasNeighborSignal(ctx.getClickedPos()));
    }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState antes, boolean porPiston) {
        super.onPlace(state, level, pos, antes, porPiston);
        if (!antes.is(this)) redstone(level.getBlockState(pos), level, pos);
    }

    @Override protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation o, boolean porPiston) {
        redstone(state, level, pos);
    }

    private void redstone(BlockState state, Level level, BlockPos pos) {
        boolean senal = level.hasNeighborSignal(pos);
        if (!level.isClientSide() && state.is(this) && state.getValue(ACTIVADO) != senal)
            level.setBlock(pos, state.setValue(ACTIVADO, senal), Block.UPDATE_CLIENTS);
    }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        // con algo en la mano se construye a partir de la valvula
        return stack.isEmpty() ? InteractionResult.TRY_WITH_EMPTY_HAND : InteractionResult.PASS;
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.mayBuild()) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            BlockState nuevo = state.cycle(ABIERTO);
            level.setBlock(pos, nuevo, Block.UPDATE_CLIENTS);
            level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, .6F, nuevo.getValue(ABIERTO) ? 1.1F : .8F);
            String clave = !nuevo.getValue(ABIERTO) ? "cerrada" : nuevo.getValue(ACTIVADO) ? "redstone" : "abierta";
            player.sendOverlayMessage(Component.translatable("silbertinte.rohrventil." + clave));
        }
        return InteractionResult.SUCCESS;
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        VoxelShape f = Shapes.or(super.getShape(s, level, pos, ctx), Block.box(4, 4, 4, 12, 12, 12));
        for (Direction d : LIBRES)
            if (!s.getValue(LADOS.get(d))) // volante: disco de 8x8 a 1..2 px del borde
                return Shapes.or(f, Block.box(
                    d == Direction.WEST ? 1 : d == Direction.EAST ? 12 : 4, d == Direction.DOWN ? 1 : d == Direction.UP ? 12 : 4,
                    d == Direction.NORTH ? 1 : d == Direction.SOUTH ? 12 : 4,
                    d == Direction.EAST ? 15 : d == Direction.WEST ? 4 : 12, d == Direction.UP ? 15 : d == Direction.DOWN ? 4 : 12,
                    d == Direction.SOUTH ? 15 : d == Direction.NORTH ? 4 : 12));
        return f;
    }
}
