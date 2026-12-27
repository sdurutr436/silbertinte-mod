package silbertinte.golem;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

final class Motas implements Pasiva {
    @Override public void tick(Golem g, ServerLevel l) {
        if (g.tickCount % 10 == 0 && !g.kraft().still())
            l.sendParticles(ParticleTypes.ENCHANT, g.getX(), g.getY() + g.getBbHeight() * .7, g.getZ(), g.coloso() ? 4 : 1, g.getBbWidth() / 3, .2, g.getBbWidth() / 3, 0);
    }

    static void humo(Golem g) { // en el cliente
        if ((g.tipo == Tipo.MINERO || g.tipo == Tipo.BARRENERO) && g.siegel() != null && g.getRandom().nextInt(g.coloso() ? 3 : 7) == 0)
            g.level().addParticle(ParticleTypes.SMOKE, g.getRandomX(.35), g.getY() + g.getBbHeight(), g.getRandomZ(.35), 0, .04, 0);
    }
}
