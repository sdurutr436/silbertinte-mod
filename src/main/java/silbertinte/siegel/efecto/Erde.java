package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

final class Erde implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 2);
        p.dar(t, MobEffects.SLOWNESS, 100, 6);
        t.setDeltaMovement(0, Math.min(0, t.getDeltaMovement().y), 0);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) { Suelo.abonar(p, c, i.pos()); }

    @Override public void propio(Poder p, Player c) { p.dar(c, MobEffects.RESISTANCE, 300, 1); }

    @Override public SoundEvent sonido() { return SoundEvents.GRAVEL_BREAK; }

    @Override public boolean bajoLosPies() { return true; }
}
