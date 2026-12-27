package silbertinte.siegel.efecto;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Rand;

record Poder(ServerLevel level, Rand.Kraft k) { // como se nota la fuerza de las marcas en un ser
    void herir(@Nullable Player c, LivingEntity t, float base) {
        if (k.sanft()) return;
        t.hurtServer(level, c == null ? level.damageSources().magic() : level.damageSources().indirectMagic(c, c), base * k.fuerza());
    }

    void dar(LivingEntity t, Holder<MobEffect> cual, int ticks, int nivel) {
        t.addEffect(new MobEffectInstance(cual, Math.round(ticks * k.duracion()), Math.max(0, Math.round((nivel + 1) * k.fuerza()) - 1),
            false, !k.still(), true));
    }

    void empujar(@Nullable Player c, LivingEntity t, double base, double arriba) {
        double fuerza = base * k.fuerza();
        Vec3 d = c == null ? Vec3.ZERO : t.position().subtract(c.position()).multiply(1, 0, 1).normalize().scale(fuerza);
        t.push(d.x, arriba, d.z);
        t.syncVelocity = true;
    }
}
