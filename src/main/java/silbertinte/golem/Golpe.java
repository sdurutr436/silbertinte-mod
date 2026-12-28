package silbertinte.golem;

import org.jspecify.annotations.Nullable;

final class Golpe { // el que ya se ha lanzado y todavia no ha llegado
    private @Nullable Runnable efecto;
    private int faltan;

    void lanzar(int ticks, Runnable alLlegar) {
        if (ticks <= 0) {
            alLlegar.run();
            return;
        }
        efecto = alLlegar;
        faltan = ticks;
    }

    void tick() {
        if (efecto == null || --faltan > 0) return;
        Runnable r = efecto;
        efecto = null;
        r.run();
    }
}
