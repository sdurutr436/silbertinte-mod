package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

interface Arbeit {
    @Nullable Ziel suchen(Golem g, ServerLevel l);

    boolean handeln(Golem g, ServerLevel l, Ziel z); // true = sigue con el mismo objetivo

    default int pausa() { return 20; } // en ticks

    default Causa causa() { return Causa.TRABAJO; }

    default boolean conserva(ItemStack s) { return false; } // lo que no lleva al cofre porque lo gasta

    // puesto = adonde ir; ente y bloques pueden ser null
    record Ziel(Arbeit arbeit, BlockPos pos, BlockPos puesto, double alcance, @Nullable Entity ente, @Nullable List<BlockPos> bloques) {
        static Ziel bloque(Arbeit a, Golem g, BlockPos pos) { return new Ziel(a, pos, pos, g.tamano().alcance, null, null); }

        static Ziel ente(Arbeit a, Golem g, Entity e) {
            double alcance = g.coloso() ? g.tamano().alcance : .85 + g.getBbWidth() / 2 + e.getBbWidth() / 2;
            return new Ziel(a, e.blockPosition(), e.blockPosition(), alcance, e, null);
        }

        BlockPos destino() { return ente != null ? ente.blockPosition() : puesto; }

        Object clave() { return ente != null ? ente.getUUID() : pos; }
    }
}
