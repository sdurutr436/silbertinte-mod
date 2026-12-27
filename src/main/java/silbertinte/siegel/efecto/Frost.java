package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

final class Frost implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 3);
        if (!p.k().sanft()) t.setTicksFrozen(t.getTicksRequiredToFreeze() + Math.round(160 * p.k().duracion()));
        p.dar(t, MobEffects.SLOWNESS, 100, 2);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        congelar(p.level(), c, i.pos());
        congelar(p.level(), c, i.delante());
    }

    @Override public void propio(Poder p, Player c) {
        c.clearFire();
        int r = Math.round(2 * p.k().radio());
        for (BlockPos q : BlockPos.betweenClosed(c.blockPosition().offset(-r, -1, -r), c.blockPosition().offset(r, -1, r)))
            congelar(p.level(), c, q);
    }

    @Override public SoundEvent sonido() { return SoundEvents.GLASS_BREAK; }

    @Override public boolean bajoLosPies() { return true; }

    @Override public ClipContext.Fluid fluido() { return ClipContext.Fluid.SOURCE_ONLY; }

    private static void congelar(ServerLevel level, Player c, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        if (s.is(Blocks.WATER) && s.getFluidState().isSourceOfType(Fluids.WATER) && Suelo.puede(level, c, pos))
            level.setBlockAndUpdate(pos, Blocks.ICE.defaultBlockState());
    }
}
