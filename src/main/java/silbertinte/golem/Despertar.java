package silbertinte.golem;

import java.util.function.Supplier;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;

final class Despertar { // lo que tarda uno de barro en levantarse y destaparse
    private final Golem golem;
    private int queda;

    Despertar(Golem golem) { this.golem = golem; }

    static boolean tiene(Tipo t) { return t == Tipo.LEHMLING; }

    void empezar() { queda = tiempos().dura(); }

    void parar() { queda = 0; }

    boolean activo() { return queda > 0; }

    float tick(float parcial) { return tiempos().dura() - queda + (activo() ? parcial : 0); }

    private Tiempos tiempos() { return Tiempos.de(golem.tamano()); }

    void avanzar() {
        if (!activo()) return;
        if (golem.level() instanceof ServerLevel l) sonar(l, tiempos().dura() - queda, tiempos());
        queda--;
    }

    private void sonar(ServerLevel l, int tick, Tiempos t) {
        if (tick == 0) sonar(SonidosBarro.ARRASTRE, .9F, 1);
        if (tick == t.levanta()) {
            sonar(SonidosBarro.MAGIA, .8F, 1);
            sonar(SonidosBarro.ARRASTRE, .7F, 1.15F);
        }
        if (t.porPartes() && tick == t.pies()) sonar(SonidosBarro.PASO, 1, .8F);
        if (t.porPartes() && tick == t.brazos()) sonar(SonidosBarro.ARRASTRE, .8F, .95F);
        if (tick == t.abre()) {
            sonar(SonidosBarro.TINTA, 1, 1);
            sonar(SonidosBarro.TAPA, .7F, 1.2F);
            salpicar(l);
        }
        if (tick == t.cierra()) sonar(SonidosBarro.TAPA, 1, .85F);
    }

    private void sonar(Supplier<SoundEvent> sonido, float volumen, float tono) { golem.playSound(sonido.get(), volumen, golem.tamano().tono() * tono); }

    private void salpicar(ServerLevel l) {
        if (golem.isSilent()) return;
        double y = golem.getY() + golem.getBbHeight(), ancho = golem.getBbWidth() * .15;
        int n = 6 + 5 * golem.tamano().ordinal();
        l.sendParticles(ParticleTypes.SQUID_INK, golem.getX(), y, golem.getZ(), n / 5, ancho * 1.6, .1, ancho * 1.6, .06);
        l.sendParticles(new DustParticleOptions(golem.element().color, 1.2F), golem.getX(), y + .2, golem.getZ(), n, ancho * 1.6, .25, ancho * 1.6, .02);
    }
}
