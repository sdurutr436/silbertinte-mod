package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.Entdeckung;

/** Embudo magico: guarda madera y echa al alambique de abajo la justa para el agua que haya. */
public class EmbudoBlock extends BaseEntityBlock {
    private static final VoxelShape FORMA = Shapes.or(Block.box(6, 0, 6, 10, 5, 10), Block.box(4, 5, 4, 12, 9, 12),
        Shapes.joinUnoptimized(Block.box(1, 9, 1, 15, 16, 15), Block.box(3, 11, 3, 13, 16, 13), net.minecraft.world.phys.shapes.BooleanOp.ONLY_FIRST));

    /** El de viento atrae lo que cae cerca y admite cualquier cosa con esencia. */
    final boolean viento;

    public EmbudoBlock(Properties props, boolean viento) {
        super(props);
        this.viento = viento;
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return FORMA; }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new EmbudoEntity(pos, state); }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> tipo) {
        return level.isClientSide() ? null : createTickerHelper(tipo, Alchemie.EMBUDO_ENTIDAD.get(), EmbudoEntity::tick);
    }

    @Override protected boolean shouldChangedStateKeepBlockEntity(BlockState antes) { return antes.getBlock() instanceof EmbudoBlock; }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level.getBlockEntity(pos) instanceof EmbudoEntity e) || !e.canPlaceItem(0, stack)) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            Entdeckung.descubrir(player, "cobre/embudo");
            if (Alchemie.meter(e, 0, stack, player.hasInfiniteMaterials())) Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
            decir(player, e);
        }
        return InteractionResult.SUCCESS;
    }

    /** Dice lo que guarda; agachado, lo devuelve. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof EmbudoEntity e)) return InteractionResult.SUCCESS;
        ItemStack s = e.getTheItem();
        if (player.isSecondaryUseActive() && !s.isEmpty()) {
            e.setTheItem(ItemStack.EMPTY);
            if (!player.getInventory().add(s)) Block.popResource(level, pos, s);
            Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
        }
        decir(player, e);
        return InteractionResult.SUCCESS;
    }

    private static void decir(Player p, EmbudoEntity e) {
        ItemStack s = e.getTheItem();
        p.sendOverlayMessage(s.isEmpty() ? Component.translatable("silbertinte.tintenglas.vacio") : s.getHoverName().copy().append(" x" + s.getCount()));
    }
}
