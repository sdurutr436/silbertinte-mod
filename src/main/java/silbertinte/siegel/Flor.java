package silbertinte.siegel;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import silbertinte.Rand;
import silbertinte.siegel.efecto.Hechizo;
import silbertinte.siegel.efecto.Impacto;

final class Flor implements Forma {
    private static final double RADIO = 4;

    @Override
    public void golpear(Hechizo h, Player c, List<Rand> marcas) {
        double radio = RADIO * h.kraft().radio();
        for (LivingEntity t : h.level().getEntitiesOfClass(LivingEntity.class, c.getBoundingBox().inflate(radio, 2, radio), t -> Bando.puedeAfectar(c, t, h.benefico())))
            h.ser(c, t);
        if (h.porBloque()) {
            BlockPos centro = c.blockPosition();
            int r = Math.round(3 * h.kraft().radio());
            cubrir(h, c, centro.offset(-r, 0, -r), centro.offset(r, 1, r));
            if (h.bajoLosPies()) cubrir(h, c, centro.offset(-r, -1, -r), centro.offset(r, -1, r));
        }
        for (int i = 0; i < 48 && !h.kraft().still(); i++) {
            double a = i * Math.PI / 24;
            Polvo.en(h.level(), h.element(), c.position().add(Math.cos(a) * radio * 0.8, 0.3, Math.sin(a) * radio * 0.8), 2);
        }
    }

    private static void cubrir(Hechizo h, Player c, BlockPos de, BlockPos a) {
        for (BlockPos p : BlockPos.betweenClosed(de, a)) h.bloque(c, new Impacto(p.immutable(), Direction.UP));
    }
}
