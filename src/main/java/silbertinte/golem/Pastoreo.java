package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;

final class Pastoreo implements Arbeit { // esquila y, si no hay lana, cria
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        Animal a = Busqueda.ente(g, Sheep.class, Sheep::readyForShearing);
        if (a == null) a = Busqueda.ente(g, Animal.class, x -> Cria.lista(x) && Cria.alcanza(g.bolsa.cosas(), x) && Cria.pareja(x) != null);
        return a != null ? Ziel.ente(this, g, a) : porComida(g, l);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        g.actuar();
        if (z.ente() instanceof Sheep s && s.readyForShearing()) {
            List<Sheep> ovejas = Rendimiento.breit(g) ? l.getEntitiesOfClass(Sheep.class, s.getBoundingBox().inflate(3), Sheep::readyForShearing) : List.of(s);
            ovejas.forEach(o -> esquilar(g, l, o));
        } else if (z.ente() instanceof Animal a && Cria.lista(a) && Cria.alcanza(g.bolsa.cosas(), a)) Cria.criar(g.bolsa.cosas(), a);
        return false;
    }

    @Override public int pausa() { return 40; }

    @Override public boolean conserva(ItemStack s) { return s.is(Items.WHEAT) || s.is(Items.CARROT) || s.is(Items.WHEAT_SEEDS); }

    private static @Nullable Ziel porComida(Golem g, ServerLevel l) {
        Animal hambriento = Busqueda.ente(g, Animal.class, x -> Cria.lista(x) && Cria.pareja(x) != null);
        if (hambriento == null) return null;
        BlockPos p = Cofres.cercano(g, l, c -> Cria.alcanza(c, hambriento));
        return p == null ? null : Ziel.bloque(new Recado(hambriento::isFood), g, p);
    }

    private static void esquilar(Golem g, ServerLevel l, Sheep oveja) {
        boolean callada = oveja.isSilent();
        oveja.setSilent(callada || g.kraft().still());
        oveja.shear(l, SoundSource.NEUTRAL, new ItemStack(Items.SHEARS));
        oveja.setSilent(callada);
        for (ItemEntity e : l.getEntitiesOfClass(ItemEntity.class, oveja.getBoundingBox().inflate(2))) {
            e.setNoPickUpDelay();
            g.bolsa.recoger(e);
        }
    }
}
