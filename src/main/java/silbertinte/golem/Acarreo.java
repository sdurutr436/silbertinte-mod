package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import org.jspecify.annotations.Nullable;

final class Acarreo implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        ItemEntity e = Busqueda.ente(g, ItemEntity.class, i -> !i.hasPickUpDelay() && g.bolsa.cosas().canAddItem(i.getItem()));
        return e == null ? null : Ziel.ente(this, g, e);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        g.actuar();
        double r = (g.coloso() ? 8 : 2) * g.kraft().radio();
        if (g.coloso() || Rendimiento.breit(g)) l.getEntitiesOfClass(ItemEntity.class, g.getBoundingBox().inflate(r, 3, r)).forEach(g.bolsa::recoger);
        else g.bolsa.recoger((ItemEntity) z.ente());
        return false;
    }

    @Override public int pausa() { return 10; }
}
