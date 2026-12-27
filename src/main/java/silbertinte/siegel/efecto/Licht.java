package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

final class Licht implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, t.isInvertedHealAndHarm() ? 7 : 2);
        p.dar(t, MobEffects.GLOWING, 300, 0);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) { alumbrar(p.level(), c, i.delante()); }

    @Override public void propio(Poder p, Player c) {
        p.dar(c, MobEffects.NIGHT_VISION, 900, 0);
        alumbrar(p.level(), c, c.blockPosition().above());
    }

    @Override public SoundEvent sonido() { return SoundEvents.BEACON_ACTIVATE; }

    private static void alumbrar(ServerLevel level, Player c, BlockPos pos) {
        if (level.getBlockState(pos).isAir() && Suelo.puede(level, c, pos)) level.setBlockAndUpdate(pos, Blocks.LIGHT.defaultBlockState());
    }
}
