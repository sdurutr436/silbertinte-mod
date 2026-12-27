package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.Element;

/** Tuberia con mirilla: ajustada a un elemento, solo deja pasar ese. */
public class RohrfilterBlock extends RohrBlock {
    public static final BooleanProperty PUESTO = BooleanProperty.create("puesto");
    public static final EnumProperty<Element> ELEMENTO = EnumProperty.create("element", Element.class);

    public RohrfilterBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(PUESTO, false).setValue(ELEMENTO, Element.SILBER));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        super.createBlockStateDefinition(b);
        b.add(PUESTO, ELEMENTO);
    }

    @Override boolean deja(BlockState s, Element e) { return !s.getValue(PUESTO) || s.getValue(ELEMENTO) == e; }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        Element tinta = Rohre.tinta(stack), e = tinta != null ? tinta : Rohre.de(stack, "splitter_");
        if (e == null || !player.mayBuild()) return InteractionResult.PASS;
        if (!level.isClientSide()) ajustar(level, pos, player, state.setValue(PUESTO, true).setValue(ELEMENTO, e));
        return InteractionResult.SUCCESS;
    }

    /** Con la mano vacia dice lo que filtra; agachado, lo borra. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            if (player.isSecondaryUseActive() && player.mayBuild()) ajustar(level, pos, player, state.setValue(PUESTO, false).setValue(ELEMENTO, Element.SILBER));
            else decir(player, state);
        }
        return InteractionResult.SUCCESS;
    }

    private void ajustar(Level level, BlockPos pos, Player player, BlockState nuevo) {
        level.setBlock(pos, nuevo, Block.UPDATE_CLIENTS);
        level.playSound(null, pos, SoundEvents.ITEM_FRAME_ROTATE_ITEM, SoundSource.BLOCKS, 1, 1.2F);
        decir(player, nuevo);
    }

    private static void decir(Player p, BlockState s) {
        p.sendOverlayMessage(s.getValue(PUESTO) ? Component.translatable("silbertinte.rohrfilter.solo", s.getValue(ELEMENTO).nombre())
            : Component.translatable("silbertinte.rohrfilter.todo"));
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return Shapes.or(super.getShape(s, level, pos, ctx), Block.box(4, 4, 4, 12, 12, 12));
    }
}
