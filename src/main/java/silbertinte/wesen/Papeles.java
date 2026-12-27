package silbertinte.wesen;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import silbertinte.Registro;

final class Papeles { // los sellos que ha borrado; los devuelve al irse o morir
    private final Loescher b;
    private final List<ItemStack> borrados = new ArrayList<>();

    Papeles(Loescher b) { this.b = b; }

    void borrar(Player p) { // uno de la barra, al azar
        List<Integer> escritos = new ArrayList<>();
        for (int i = 0; i < Inventory.getSelectionSize(); i++) if (dibujado(p.getInventory().getItem(i))) escritos.add(i);
        if (dibujado(p.getOffhandItem())) escritos.add(Inventory.SLOT_OFFHAND);
        if (escritos.isEmpty()) return;
        int i = escritos.get(b.getRandom().nextInt(escritos.size()));
        ItemStack s = p.getInventory().getItem(i);
        p.sendOverlayMessage(Component.translatable("silbertinte.loescher.borra", s.getHoverName()));
        borrados.add(s.copy());
        p.getInventory().setItem(i, new ItemStack(Items.PAPER, s.getCount()));
    }

    void soltar(ServerLevel l) {
        borrados.forEach(s -> b.spawnAtLocation(l, s));
        borrados.clear();
    }

    void escribir(ValueOutput out) {
        if (!borrados.isEmpty()) out.store("Borrados", ItemStack.CODEC.listOf(), borrados);
    }

    void leer(ValueInput in) {
        borrados.clear();
        borrados.addAll(in.read("Borrados", ItemStack.CODEC.listOf()).orElse(List.of()));
    }

    private static boolean dibujado(ItemStack s) { return s.is(Registro.objeto("siegelpapier")) && s.has(Registro.SIEGEL.get()); }
}
