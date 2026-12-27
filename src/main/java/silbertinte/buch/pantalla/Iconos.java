package silbertinte.buch.pantalla;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import silbertinte.Registro;

final class Iconos {
    static ItemStack de(String id) { // un libro si no existe
        Item i = Registro.objeto(id);
        return new ItemStack(i == null || i == Items.AIR ? Items.BOOK : i);
    }

    private Iconos() {}
}
