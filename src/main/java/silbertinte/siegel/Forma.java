package silbertinte.siegel;

import java.util.List;
import net.minecraft.world.entity.player.Player;
import silbertinte.Rand;
import silbertinte.siegel.efecto.Hechizo;

interface Forma { // como sale el hechizo de quien lo lanza
    void golpear(Hechizo h, Player c, List<Rand> marcas);
}
