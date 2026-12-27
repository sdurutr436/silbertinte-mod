package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import silbertinte.Entdeckung;

/** Hornillo: da calor al alambique que tenga encima, sea el de Minecraft o el de cobre. */
public class HornilloBlock extends BaseEntityBlock {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    final int potencia;
    /** Arde solo, sin combustible. */
    final boolean eterno;

    public HornilloBlock(Properties props, int potencia, boolean eterno) {
        super(props);
        this.potencia = potencia;
        this.eterno = eterno;
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(LIT, eterno));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(FACING, LIT); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override protected BlockState rotate(BlockState s, Rotation r) { return s.setValue(FACING, r.rotate(s.getValue(FACING))); }

    @Override protected BlockState mirror(BlockState s, Mirror m) { return s.rotate(m.getRotation(s.getValue(FACING))); }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new HornilloEntity(pos, state); }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> tipo) {
        return level.isClientSide() ? null : createTickerHelper(tipo, Alchemie.HORNILLO_ENTIDAD.get(), HornilloEntity::tick);
    }

    /** Al mejorarlo conserva el combustible y el fuego. */
    @Override protected boolean shouldChangedStateKeepBlockEntity(BlockState antes) { return antes.getBlock() instanceof HornilloBlock; }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (eterno || !HornilloEntity.combustible(stack) || !(level.getBlockEntity(pos) instanceof HornilloEntity h)) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            Entdeckung.descubrir(player, "hornillo");
            if (Alchemie.meter(h, 0, stack, player.hasInfiniteMaterials())) Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
            else player.sendOverlayMessage(Component.translatable("silbertinte.dekanter.hornillo_ocupado"));
        }
        return InteractionResult.SUCCESS;
    }

    /** Dice lo que queda; agachado, devuelve el combustible. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof HornilloEntity h)) return InteractionResult.SUCCESS;
        Entdeckung.descubrir(player, "hornillo");
        ItemStack s = h.getTheItem();
        if (player.isSecondaryUseActive() && !s.isEmpty()) {
            h.setTheItem(ItemStack.EMPTY);
            if (!player.getInventory().add(s)) Block.popResource(level, pos, s);
            Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
        } else player.sendOverlayMessage(eterno ? Component.translatable("silbertinte.hornillo.eterno") : Dekanter.combustible(s, state.getValue(LIT)));
        return InteractionResult.SUCCESS;
    }

    /** Fuego y chisporroteo en la boca. */
    @Override public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource r) {
        if (!state.getValue(LIT)) return;
        double x = pos.getX() + .5, y = pos.getY() + .3, z = pos.getZ() + .5;
        if (r.nextInt(8) == 0) level.playLocalSound(x, y, z, SoundEvents.FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 1, 1, false);
        Direction d = state.getValue(FACING), lado = d.getClockWise();
        double h = (r.nextDouble() - .5) * .4, f = .42;
        double px = x + d.getStepX() * f + lado.getStepX() * h, pz = z + d.getStepZ() * f + lado.getStepZ() * h;
        level.addParticle(eterno ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.SMALL_FLAME, px, y + r.nextDouble() * .1, pz, 0, .004, 0);
        if (!eterno && r.nextInt(4) == 0) level.addParticle(ParticleTypes.SMOKE, px, y + .2, pz, 0, .02, 0);
    }
}
