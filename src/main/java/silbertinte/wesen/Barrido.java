package silbertinte.wesen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class Barrido implements Acto { // una raya de tiza que avisa y luego golpea
    static final double LARGO = 18;
    private static final int AVISO = 15;

    @Override
    public void tick(Loescher b, ServerLevel l, int pasado) {
        if (pasado < AVISO && pasado % 2 == 0)
            for (double d = 1; d < LARGO; d += .7) l.sendParticles(Loescher.TIZA, b.getX() + b.rumbo.x * d, b.getY() + .15, b.getZ() + b.rumbo.z * d, 1, .05, 0, .05, 0);
        if (pasado == AVISO) barrer(b, l);
    }

    private static void barrer(Loescher b, ServerLevel l) {
        b.playSound(SoundEvents.BRUSH_GENERIC, 3, .5F);
        for (LivingEntity e : b.victimas(l, LARGO)) {
            Vec3 v = e.position().subtract(b.position()).multiply(1, 0, 1);
            double d = Mth.clamp(v.dot(b.rumbo), 0, LARGO);
            if (v.subtract(b.rumbo.scale(d)).length() > 1.2 + e.getBbWidth() / 2) continue;
            e.hurtServer(l, b.damageSources().mobAttack(b), 8);
            e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1));
        }
        for (double d = 1; d < LARGO; d++) {
            BlockPos p = BlockPos.containing(b.position().add(b.rumbo.scale(d)));
            b.suelo.blanquear(l, p, 1);
            l.sendParticles(ParticleTypes.CLOUD, p.getX() + .5, b.getY() + .3, p.getZ() + .5, 3, .3, .1, .3, .02);
        }
    }
}
