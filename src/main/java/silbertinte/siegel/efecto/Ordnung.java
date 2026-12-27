package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Ordnung implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) { serenar(t); }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        BlockState s = p.level().getBlockState(i.pos());
        Block limpio = s.is(Blocks.CRACKED_STONE_BRICKS) || s.is(Blocks.MOSSY_STONE_BRICKS) ? Blocks.STONE_BRICKS
            : s.is(Blocks.MOSSY_COBBLESTONE) ? Blocks.COBBLESTONE : null;
        if (limpio != null && Suelo.puedeRomper(p.level(), c, i.pos())) p.level().setBlockAndUpdate(i.pos(), limpio.defaultBlockState());
    }

    @Override public void propio(Poder p, Player c) { serenar(c); }

    @Override public SoundEvent sonido() { return SoundEvents.BELL_RESONATE; }

    @Override public boolean benefico() { return true; }

    private static void serenar(LivingEntity t) {
        t.removeAllEffects();
        t.clearFire();
        t.setTicksFrozen(0);
    }
}
