package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

final class Leben implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        if (t.isInvertedHealAndHarm()) p.herir(c, t, 6);
        else t.heal(6 * p.k().fuerza());
    }

    @Override public void bloque(Poder p, Player c, Impacto i) { Suelo.abonar(p, c, i.pos()); }

    @Override public void propio(Poder p, Player c) {
        c.heal(6 * p.k().fuerza());
        p.dar(c, MobEffects.REGENERATION, 100, 0);
    }

    @Override public SoundEvent sonido() { return SoundEvents.BONE_MEAL_USE; }

    @Override public boolean benefico() { return true; }

    @Override public boolean bajoLosPies() { return true; }
}
