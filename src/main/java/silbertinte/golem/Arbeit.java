package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;

/** Un trabajo: buscar un objetivo y, al llegar, actuar sobre el. */
interface Arbeit {
    @Nullable Ziel suchen(Golem g, ServerLevel l);

    /** Devuelve true si hay que seguir con el mismo objetivo. */
    boolean handeln(Golem g, ServerLevel l, Ziel z);

    /** Ticks de descanso despues de actuar. */
    default int pausa() { return 20; }

    /**
     * Objetivo de un trabajo.
     * @param pos     lo que se trabaja
     * @param puesto  adonde hay que ir
     * @param ente    entidad que se persigue, o null
     * @param bloques bloques pendientes (tala), o null
     */
    record Ziel(Arbeit arbeit, BlockPos pos, BlockPos puesto, double alcance, @Nullable Entity ente, @Nullable List<BlockPos> bloques) {
        static Ziel bloque(Arbeit a, Golem g, BlockPos pos) { return new Ziel(a, pos, pos, g.tamano().alcance, null, null); }

        static Ziel ente(Arbeit a, Golem g, Entity e) {
            double alcance = g.coloso() ? g.tamano().alcance : .85 + g.getBbWidth() / 2 + e.getBbWidth() / 2;
            return new Ziel(a, e.blockPosition(), e.blockPosition(), alcance, e, null);
        }

        BlockPos destino() { return ente != null ? ente.blockPosition() : puesto; }

        /** Lo que identifica el objetivo para apartarlo si no se puede alcanzar. */
        Object clave() { return ente != null ? ente.getUUID() : pos; }
    }
}
