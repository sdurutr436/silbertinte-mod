package silbertinte.siegel;

import java.util.List;
import net.minecraft.world.entity.player.Player;
import silbertinte.Rand;
import silbertinte.siegel.efecto.Hechizo;

final class Manto implements Forma {
    @Override
    public void golpear(Hechizo h, Player c, List<Rand> marcas) {
        h.propio(c);
        for (int i = 0; i < 32 && !h.kraft().still(); i++) {
            double a = i * Math.PI / 8;
            Polvo.en(h.level(), h.element(), c.position().add(Math.cos(a) * 0.6, i / 16.0, Math.sin(a) * 0.6), 1);
        }
    }
}
