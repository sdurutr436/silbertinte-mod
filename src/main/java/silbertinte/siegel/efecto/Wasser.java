package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Wasser implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 2);
        t.clearFire();
        p.empujar(c, t, 0.9, 0.2);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        mojar(p.level(), c, i.pos());
        mojar(p.level(), c, i.delante());
    }

    @Override public void propio(Poder p, Player c) {
        c.clearFire();
        p.dar(c, MobEffects.WATER_BREATHING, 900, 0);
    }

    @Override public SoundEvent sonido() { return SoundEvents.PLAYER_SPLASH; }

    @Override public boolean bajoLosPies() { return true; }

    private static void mojar(ServerLevel level, Player c, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        Suelo.encender(level, c, pos, false);
        if (!Suelo.puede(level, c, pos)) return;
        if (s.is(BlockTags.FIRE)) level.removeBlock(pos, false);
        else if (s.getBlock() instanceof FarmlandBlock) level.setBlockAndUpdate(pos, s.setValue(FarmlandBlock.MOISTURE, 7));
    }
}
