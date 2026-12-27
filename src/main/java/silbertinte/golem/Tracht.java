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

public enum Tracht {
    STROHHUT(EquipmentSlot.HEAD),
    GRUBENHELM(EquipmentSlot.HEAD),
    RUCKSACK(EquipmentSlot.CHEST),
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
