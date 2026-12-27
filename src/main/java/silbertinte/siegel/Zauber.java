package silbertinte.siegel;

import java.util.List;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.Siegel;
import silbertinte.siegel.efecto.Hechizo;

final class Zauber { // lanza un sello con su tinta y sus marcas
    private static final Map<Siegel, Forma> FORMAS = Map.of(Siegel.PFEIL, new Flecha(), Siegel.BLUETE, new Flor(), Siegel.MANTEL, new Manto());

    static boolean lanzar(ServerLevel level, Player c, Siegel sello, Element e, List<Rand> marcas) { // false si no se pudo
        if (sello == Siegel.SPUR) return Huella.pintar(level, c, e, marcas); // se repite al saltar, no al pintarla
        Forma forma = FORMAS.get(sello);
        if (forma == null) return false;
        Hechizo h = new Hechizo(level, e, marcas);
        golpear(h, forma, c, marcas);
        if (h.kraft().repite()) Repeticion.despues(level, () -> {
            if (!c.isRemoved() && c.isAlive() && c.level() == level) golpear(h, forma, c, marcas); // si ya no esta, no hay segundo
        });
        return true;
    }

    private static void golpear(Hechizo h, Forma forma, Player c, List<Rand> marcas) {
        forma.golpear(h, c, marcas);
        if (!h.kraft().still()) h.level().playSound(null, c.getX(), c.getY(), c.getZ(), h.sonido(), SoundSource.PLAYERS, 0.7F, 1.2F);
    }

    private Zauber() {}
}
