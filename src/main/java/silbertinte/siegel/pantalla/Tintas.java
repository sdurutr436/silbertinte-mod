package silbertinte.siegel.pantalla;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.siegel.Dibujo;

public final class Tintas {
    private static final int SIN_TINTA = 0x6B5A45;

    private int ranura = -1; // -1 si no hay ninguna

    static Inventory inventario() { return Minecraft.getInstance().player.getInventory(); }

    List<Integer> ranuras() { // la primera de cada elemento
        List<Integer> r = new ArrayList<>();
        Set<Element> vistos = EnumSet.noneOf(Element.class);
        for (int i = 0; i < inventario().getContainerSize(); i++) {
            Element e = Dibujo.tinta(inventario().getItem(i));
            if (e != null && vistos.add(e)) r.add(i);
        }
        return r;
    }

    public int ranura() { return ranura; }

    void elegir(int nueva) { ranura = nueva; }

    public void elegir(Element e) {
        for (int i : ranuras()) if (Dibujo.tinta(inventario().getItem(i)) == e) ranura = i;
    }

    public void repasar() { // por si el tintero elegido ya no esta
        List<Integer> hay = ranuras();
        if (!hay.contains(ranura)) ranura = hay.isEmpty() ? -1 : hay.getFirst();
    }

    @Nullable Element elemento() { return ranura < 0 ? null : Dibujo.tinta(pila()); }

    int color() {
        Element e = elemento();
        return 0xFF000000 | (e == null ? SIN_TINTA : e.color);
    }

    boolean alcanza(int trazos) { return ranura < 0 || Dibujo.quedan(pila()) >= trazos; }

    private ItemStack pila() { return inventario().getItem(ranura); }
}
