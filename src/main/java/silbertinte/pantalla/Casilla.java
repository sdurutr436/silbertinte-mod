package silbertinte.pantalla;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public record Casilla(int x, int y, ItemStack pila, boolean elegida) {
    private static final int LADO = 16;

    public void pintar(GuiGraphicsExtractor g, Font font, int mx, int my, int borde) { pintar(g, font, mx, my, borde, pila.getHoverName()); }

    public void pintar(GuiGraphicsExtractor g, Font font, int mx, int my, int borde, Component rotulo) {
        if (elegida) g.outline(x - 1, y - 1, LADO + 2, LADO + 2, borde);
        g.item(pila, x, y);
        g.itemDecorations(font, pila, x, y);
        if (new Zona(x, y, LADO, LADO).contiene(mx, my)) g.setTooltipForNextFrame(font, rotulo, mx, my);
    }
}
