package silbertinte.rohre;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

/** El bote como objeto: dice lo que lleva. */
public class TintenglasItem extends BlockItem {
    public TintenglasItem(Block b, Properties p) { super(b, p); }

    @Override public void appendHoverText(ItemStack s, TooltipContext ctx, TooltipDisplay display, Consumer<Component> texto, TooltipFlag flag) {
        Glas g = s.getOrDefault(Rohre.GLAS.get(), Glas.VACIO);
        g.element().ifPresent(e -> {
            if (g.menge() > 0) texto.accept(Component.translatable("silbertinte.tintenglas.contiene", e.nombre(), g.menge(), getBlock() instanceof DepositoBlock ? 8 * TintenglasEntity.TOPE : TintenglasEntity.TOPE));
            if (g.etikett()) texto.accept(Component.translatable("silbertinte.tintenglas.reservado", e.nombre()).withStyle(ChatFormatting.GRAY));
        });
    }
}
