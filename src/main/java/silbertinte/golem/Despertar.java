package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;

final class Despertar { // lo que tarda uno de barro en levantarse y destaparse
    private final Golem golem;
    private final EfectosDespertar efectos;
    private int queda;

    Despertar(Golem golem) {
        this.golem = golem;
        efectos = new EfectosDespertar(golem);
    }

    static boolean tiene(Tipo t) { return t == Tipo.LEHMLING; }

    void empezar() { queda = tiempos().dura(); }

    void parar() { queda = 0; }

    boolean activo() { return queda > 0; }

    float tick(float parcial) { return tiempos().dura() - queda + (activo() ? parcial : 0); }

    private Tiempos tiempos() { return Tiempos.de(golem.tamano()); }

    void avanzar() {
        if (!activo()) return;
        if (golem.level() instanceof ServerLevel l) efectos.tick(l, tiempos().dura() - queda, tiempos());
        queda--;
    }
}
