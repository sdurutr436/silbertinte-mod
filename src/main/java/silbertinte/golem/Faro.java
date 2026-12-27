package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import silbertinte.Siegel;

final class Faro implements Pasiva { // el coloso que alumbra marca a los monstruos
    @Override public void tick(Golem g, ServerLevel l) {
        if (!g.coloso() || g.siegel() != Siegel.LATERNE || g.tickCount % 40 != 0) return;
        double r = 16 * g.kraft().radio();
        for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, g.getBoundingBox().inflate(r, 8, r), g::enemigo))
            e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, true, false));
    }
}
