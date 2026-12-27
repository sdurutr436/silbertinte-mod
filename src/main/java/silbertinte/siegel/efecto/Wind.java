package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

final class Wind implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 1);
        p.empujar(c, t, 1.8, 0.7);
    }

    @Override public void propio(Poder p, Player c) {
        p.dar(c, MobEffects.SPEED, 300, 1);
        p.dar(c, MobEffects.JUMP_BOOST, 300, 1);
        p.dar(c, MobEffects.SLOW_FALLING, 300, 0);
    }

    @Override public SoundEvent sonido() { return SoundEvents.BREEZE_WIND_CHARGE_BURST.value(); }
}
