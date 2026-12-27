package silbertinte.wesen;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class Golpe implements Acto { // el secante, a los que tiene delante
    @Override
    public void tick(Loescher b, ServerLevel l, int pasado) {
        if (pasado != 9) return;
        b.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 2, .5F);
        for (LivingEntity e : b.victimas(l, 3)) {
            Vec3 v = e.position().subtract(b.position()).multiply(1, 0, 1);
            if (v.length() > 4.2 || v.normalize().dot(b.rumbo) < .1) continue;
            b.doHurtTarget(l, e);
            e.knockback(1.4, -v.x, -v.z, b.damageSources().mobAttack(b), 9);
        }
    }
}
