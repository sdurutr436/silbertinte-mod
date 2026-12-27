package silbertinte.golem;

import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

final class Bolsa { // lo que carga un golem
    private final Golem g;
    private SimpleContainer cosas = new SimpleContainer(Tamano.PEQUENO.bolsillos);

    Bolsa(Golem g) { this.g = g; }

    SimpleContainer cosas() { return cosas; }

    void ajustar() { // al cambiar de tamano o de mochila
        int n = g.tamano().bolsillos * (g.lleva(Tracht.RUCKSACK) ? 3 : 1);
        if (n == cosas.getContainerSize()) return;
        List<ItemStack> antes = cosas.removeAllItems();
        cosas = new SimpleContainer(n);
        antes.forEach(this::guardar);
    }

    boolean conserva(ItemStack s) { return g.siegel() != null && Arbeiten.de(g.siegel()).conserva(s); }

    boolean tieneCarga() { return cosas.getItems().stream().anyMatch(s -> !s.isEmpty() && !conserva(s)); }

    boolean llena() { return cosas.getItems().stream().noneMatch(ItemStack::isEmpty); }

    void guardar(ItemStack s) { // lo que no cabe cae al suelo
        ItemStack resto = cosas.addItem(s);
        if (!resto.isEmpty()) g.spawnAtLocation((ServerLevel) g.level(), resto);
    }

    void recoger(ItemEntity e) {
        if (!e.isAlive() || e.hasPickUpDelay()) return;
        ItemStack s = e.getItem();
        ItemStack resto = cosas.addItem(s.copy());
        if (resto.getCount() == s.getCount()) return;
        g.take(e, s.getCount() - resto.getCount());
        if (resto.isEmpty()) e.discard();
        else e.setItem(resto);
    }

    void soltar(ServerLevel l) { cosas.removeAllItems().forEach(s -> g.spawnAtLocation(l, s)); }

    void escribir(ValueOutput out) { ContainerHelper.saveAllItems(out, cosas.getItems()); }

    void leer(ValueInput in) {
        cosas.clearContent();
        ajustar();
        ContainerHelper.loadAllItems(in, cosas.getItems());
    }
}
