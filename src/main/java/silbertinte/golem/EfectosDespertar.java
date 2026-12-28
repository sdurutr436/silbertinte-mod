package silbertinte.golem;

import java.util.function.Supplier;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Blocks;

final class EfectosDespertar { // lo que se oye y salta mientras se abre
    private static final ParticleOptions CASCOTE = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.TERRACOTTA.defaultBlockState());

    private final Golem golem;

    EfectosDespertar(Golem golem) { this.golem = golem; }

    void tick(ServerLevel l, int tick, Tiempos t) {
        if (tick == 0) sonar(SonidosBarro.ARRASTRE, .9F, 1);
        if (tick == t.levanta()) {
            sonar(SonidosBarro.MAGIA, .8F, 1);
            if (t.porPartes()) reventar(l, .1);
            else sonar(SonidosBarro.ARRASTRE, .7F, 1.15F);
        }
        if (t.porPartes()) porPartes(l, tick, t);
        if (tick == t.abre()) {
            sonar(SonidosBarro.TINTA, 1, 1);
            sonar(SonidosBarro.TAPA, .7F, 1.2F);
            salpicar(l);
        }
        if (tick == t.cierra()) sonar(SonidosBarro.TAPA, 1, .85F);
    }

    void polvo(ServerLevel l) { soltar(l, CASCOTE, .5, 4 + 8 / Math.max(1, golem.tamano().ordinal()), .08); }

    private void porPartes(ServerLevel l, int tick, Tiempos t) {
        if (tick == t.pisa()) {
            sonar(SonidosBarro.PASO, 1, .7F);
            sonar(SonidosBarro.TAPA, 1, .7F);
            soltar(l, CASCOTE, .05, 20, .1);
        }
        if (tick == t.brazos()) reventar(l, .6);
    }

    private void reventar(ServerLevel l, double altura) {
        sonar(() -> SoundEvents.DECORATED_POT_SHATTER, 1, .8F);
        sonar(SonidosBarro.TAPA, 1, .75F);
        soltar(l, CASCOTE, altura, 25, .25);
        soltar(l, ParticleTypes.POOF, altura, 5, .08);
    }

    private void sonar(Supplier<SoundEvent> sonido, float volumen, float tono) { golem.playSound(sonido.get(), volumen, golem.tamano().tono() * tono); }

    private void soltar(ServerLevel l, ParticleOptions que, double altura, int cuantas, double fuerza) {
        if (golem.isSilent()) return;
        double ancho = golem.getBbWidth() * .4;
        l.sendParticles(que, golem.getX(), golem.getY() + golem.getBbHeight() * altura, golem.getZ(), cuantas * golem.tamano().ordinal() / 2, ancho, .15, ancho, fuerza);
    }

    private void salpicar(ServerLevel l) {
        if (golem.isSilent()) return;
        double y = golem.getY() + golem.getBbHeight(), ancho = golem.getBbWidth() * .15;
        int n = 6 + 5 * golem.tamano().ordinal();
        l.sendParticles(ParticleTypes.SQUID_INK, golem.getX(), y, golem.getZ(), n / 5, ancho * 1.6, .1, ancho * 1.6, .06);
        l.sendParticles(new DustParticleOptions(golem.element().color, 1.2F), golem.getX(), y + .2, golem.getZ(), n, ancho * 1.6, .25, ancho * 1.6, .02);
    }
}
