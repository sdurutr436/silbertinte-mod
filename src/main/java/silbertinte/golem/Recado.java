package silbertinte.golem;

import java.util.function.Predicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

record Recado(Predicate<ItemStack> que) implements Arbeit { // coger algo de un cofre para otro trabajo
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) { return null; }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        Container c = Cofres.en(l, z.pos());
        if (c == null) return false;
        for (int i = 0; i < c.getContainerSize(); i++)
            if (que.test(c.getItem(i))) {
                c.setItem(i, g.bolsa.cosas().addItem(c.getItem(i).copy()));
                c.setChanged();
                break;
            }
        return false;
    }
}
