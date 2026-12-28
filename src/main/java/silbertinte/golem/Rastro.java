package silbertinte.golem;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

final class Rastro { // la tinta que deja en el suelo el que se arrastra; solo en el cliente
    record Mancha(float x, float y, float z, float giro, float alfa) {} // desde el golem

    private record Gota(Vec3 sitio, float giro, int nace) {}

    private static final int DURA = 80; // en ticks
    private static final double CADA = .25, ALZADA = .02;

    private final Deque<Gota> gotas = new ArrayDeque<>();

    void tick(Golem g) {
        while (!gotas.isEmpty() && g.tickCount - gotas.peekFirst().nace > DURA) gotas.removeFirst();
        if (!g.onGround() || g.estado().plegado || !Tipo.arrastra(g.tipo, g.tamano())) return;
        double paso = CADA * Math.max(1, g.getBbWidth());
        if (gotas.isEmpty() ? g.walkAnimation.speed() < .05F : gotas.peekLast().sitio.distanceToSqr(g.position()) < paso * paso) return;
        gotas.addLast(new Gota(g.position(), g.getRandom().nextFloat() * Mth.TWO_PI, g.tickCount));
    }

    List<Mancha> desde(Golem g, float parcial) {
        Vec3 aqui = g.getPosition(parcial);
        return gotas.stream().map(q -> mancha(q, q.sitio.subtract(aqui), 1 - (g.tickCount + parcial - q.nace) / DURA)).toList();
    }

    private static Mancha mancha(Gota q, Vec3 d, float fresca) { // la altura, un pelo distinta en cada una: si no, parpadean
        return new Mancha((float) d.x, (float) (d.y + ALZADA + q.nace % 8 * .0015), (float) d.z, q.giro, Mth.clamp(fresca * 1.5F, 0, 1));
    }
}
