package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

record SegunTamano(Arbeit humano, Arbeit coloso) implements Arbeit {
    private Arbeit de(Golem g) { return g.coloso() ? coloso : humano; }

    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) { return de(g).suchen(g, l); }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) { return de(g).handeln(g, l, z); }

    @Override public int pausa() { return humano.pausa(); }

    @Override public boolean conserva(ItemStack s) { return humano.conserva(s); }
}
