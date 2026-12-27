package silbertinte.siegel;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.level.ServerLevel;

final class Repeticion { // los segundos golpes de Rand.DOPPELT
    static final int ESPERA = 20;

    private record Pendiente(ServerLevel level, long cuando, Runnable golpe) {}

    private static final List<Pendiente> PENDIENTES = new ArrayList<>();

    static void despues(ServerLevel level, Runnable golpe) {
        PENDIENTES.add(new Pendiente(level, level.getGameTime() + ESPERA, golpe));
    }

    static void tick() {
        if (PENDIENTES.isEmpty()) return;
        List<Pendiente> tocan = PENDIENTES.stream().filter(p -> p.level().getGameTime() >= p.cuando()).toList();
        PENDIENTES.removeAll(tocan);
        tocan.forEach(p -> p.golpe().run());
    }

    static void olvidar() { PENDIENTES.clear(); }

    private Repeticion() {}
}
