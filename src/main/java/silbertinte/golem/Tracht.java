package silbertinte.golem;

import java.util.List;
import java.util.Locale;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import org.jspecify.annotations.Nullable;
import silbertinte.Registro;

/** Golemtracht: lo que se le pone a un golem. Va en sus huecos de equipo, que ya se guardan, viajan al cliente y caen al morir. */
public enum Tracht {
    /** Cada planta cosechada da a veces una pieza mas; al coloso le crece mas el campo. */
    STROHHUT(EquipmentSlot.HEAD),
    /** Pica el doble de cada golpe. */
    GRUBENHELM(EquipmentSlot.HEAD),
    /** Tres veces mas sitio. */
    RUCKSACK(EquipmentSlot.CHEST),
    /** Porque si: toma el color de la tinta de su sello. */
    SCHAL(EquipmentSlot.LEGS);

    public final EquipmentSlot hueco;

    Tracht(EquipmentSlot hueco) { this.hueco = hueco; }

    public String id() { return name().toLowerCase(Locale.ROOT); }

    static @Nullable Tracht de(ItemStack s) {
        for (Tracht t : values()) if (s.is(Registro.objeto(t.id()))) return t;
        return null;
    }

    static void init() {
        for (Tracht t : values())
            Registro.objeto(t.id(), p -> new net.minecraft.world.item.Item(p.stacksTo(16)
                .component(DataComponents.LORE, new ItemLore(List.of(Component.translatable("item.silbertinte." + t.id() + ".ayuda"))))));
    }
}
