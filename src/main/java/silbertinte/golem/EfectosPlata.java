package silbertinte.golem;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;

final class EfectosPlata { // ruidos y destello, mas graves cuanto mas grande
    static void destello(Golem g, ServerLevel l) {
        if (g.isSilent()) return;
        l.sendParticles(new DustParticleOptions(g.element().color, 1), g.getX(), g.getY() + g.getBbHeight() * .3, g.getZ(), 24, g.getBbWidth() * .7, .35, g.getBbWidth() * .7, .05);
    }

    static void sonar(Golem g, SoundEvent s, float volumen, float tono) { g.playSound(s, volumen, tono * Math.max(.5F, 1.25F - .25F * g.tamano().ordinal())); }

    private EfectosPlata() {}
}
