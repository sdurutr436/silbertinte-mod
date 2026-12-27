package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;

/** Cristal generador: mientras esta despierto, encima siempre hay un bloque de agua. */
public class CristalAguaBlock extends Block {
    public static final BooleanProperty ACTIVO = BooleanProperty.create("activo");

    public CristalAguaBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(ACTIVO, true));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(ACTIVO); }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState antes, boolean porPiston) {
        if (!level.isClientSide()) level.scheduleTick(pos, this, 5);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource r) {
        if (!state.getValue(ACTIVO)) return;
        level.scheduleTick(pos, this, 20);
        BlockPos sobre = pos.above();
        BlockState s = level.getBlockState(sobre);
        if (s.getFluidState().isSourceOfType(Fluids.WATER) || !s.isAir() && !(s.getBlock() instanceof LiquidBlock && s.getFluidState().is(Fluids.FLOWING_WATER))) return;
        level.setBlockAndUpdate(sobre, Blocks.WATER.defaultBlockState());
        level.sendParticles(ParticleTypes.SPLASH, pos.getX() + .5, pos.getY() + 1.2, pos.getZ() + .5, 12, .3, .1, .3, 0);
        Dekanter.sonar(level, pos, SoundEvents.AMETHYST_BLOCK_CHIME);
    }

    /** Con la mano vacia se duerme (y recoge su agua) o se despierta. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.mayBuild()) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            boolean activo = !state.getValue(ACTIVO);
            level.setBlockAndUpdate(pos, state.setValue(ACTIVO, activo));
            BlockPos sobre = pos.above();
            if (!activo && level.getBlockState(sobre).is(Blocks.WATER)) level.setBlockAndUpdate(sobre, Blocks.AIR.defaultBlockState());
            Dekanter.sonar(level, pos, SoundEvents.AMETHYST_BLOCK_RESONATE);
            player.sendOverlayMessage(Component.translatable("silbertinte.cristal_de_agua." + (activo ? "despierto" : "dormido")));
        }
        return InteractionResult.SUCCESS;
    }
}
