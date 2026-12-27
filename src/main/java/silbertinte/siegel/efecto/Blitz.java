package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class Blitz implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        rayo(p, t.position());
        p.herir(c, t, 7);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) { rayo(p, Vec3.atBottomCenterOf(i.delante())); }

    @Override public void propio(Poder p, Player c) {
        p.dar(c, MobEffects.SPEED, 200, 2);
        p.dar(c, MobEffects.HASTE, 200, 1);
    }

    @Override public SoundEvent sonido() { return SoundEvents.LIGHTNING_BOLT_THUNDER; }

    @Override public boolean porBloque() { return false; }

    private static void rayo(Poder p, Vec3 donde) {
        if (p.k().still()) return;
        LightningBolt r = EntityTypes.LIGHTNING_BOLT.create(p.level(), EntitySpawnReason.TRIGGERED);
        if (r == null) return;
        r.setPos(donde);
        r.setVisualOnly(true);
        p.level().addFreshEntity(r);
    }
}
