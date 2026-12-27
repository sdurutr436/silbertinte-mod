package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Leere implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 3);
        if (!p.k().sanft()) p.dar(t, MobEffects.LEVITATION, 50, 0);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) { Salto.a(p.level(), c, Vec3.atBottomCenterOf(i.delante())); }

    @Override public void propio(Poder p, Player c) { Salto.adelante(p.level(), c, 8 * p.k().alcance()); }

    @Override public SoundEvent sonido() { return SoundEvents.ENDERMAN_TELEPORT; }

    @Override public boolean porBloque() { return false; }
}
