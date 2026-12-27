package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

final class Feuer implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 3);
        if (!p.k().sanft()) t.igniteForSeconds(5 * p.k().duracion());
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        Suelo.encender(p.level(), c, i.pos(), true);
        Suelo.encender(p.level(), c, i.delante(), true);
    }

    @Override public void propio(Poder p, Player c) {
        c.clearFire();
        c.setTicksFrozen(0);
        p.dar(c, MobEffects.FIRE_RESISTANCE, 600, 0);
    }

    @Override public SoundEvent sonido() { return SoundEvents.FIRECHARGE_USE; }
}
