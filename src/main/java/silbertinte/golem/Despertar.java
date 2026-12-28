package silbertinte.golem;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

final class Despertar { // lo que tarda uno de barro en levantarse y destaparse
    static final int LEVANTA = 12, ABRE = 27, CIERRA = 40, DURA = 46; // en ticks

    private final Golem golem;
    private int queda;

    Despertar(Golem golem) { this.golem = golem; }

    static boolean tiene(Tipo t) { return t == Tipo.LEHMLING; }

    void empezar() { queda = DURA; }

    void parar() { queda = 0; }

    boolean activo() { return queda > 0; }

    float tick(float parcial) { return activo() ? DURA - queda + parcial : DURA; }

    void avanzar() {
        if (!activo()) return;
        if (golem.level() instanceof ServerLevel l) sonar(l, DURA - queda);
        queda--;
    }

    private void sonar(ServerLevel l, int tick) {
        float tono = golem.tamano().tono();
        switch (tick) {
            case 0 -> golem.playSound(SonidosBarro.ARRASTRE.get(), .9F, tono);
            case LEVANTA -> golem.playSound(SonidosBarro.ARRASTRE.get(), .7F, tono * 1.15F);
            case ABRE -> {
                golem.playSound(SonidosBarro.TAPA.get(), 1, tono * 1.2F);
                salpicar(l);
            }
            case CIERRA -> golem.playSound(SonidosBarro.TAPA.get(), 1, tono * .85F);
            default -> {}
        }
    }

    private void salpicar(ServerLevel l) {
        if (golem.isSilent()) return;
        double y = golem.getY() + golem.getBbHeight(), ancho = golem.getBbWidth() * .15;
        int n = 6 + 5 * golem.tamano().ordinal();
        l.sendParticles(ParticleTypes.SQUID_INK, golem.getX(), y, golem.getZ(), n / 5, ancho * 1.6, .1, ancho * 1.6, .06);
        l.sendParticles(new DustParticleOptions(golem.element().color, 1.2F), golem.getX(), y + .2, golem.getZ(), n, ancho * 1.6, .25, ancho * 1.6, .02);
    }
}
