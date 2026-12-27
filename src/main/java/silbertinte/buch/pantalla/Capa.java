package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

record Capa(Font font, Component rotulo, List<ItemStack> bloques, int ancho) implements Trozo { // 9 casillas de una estructura
    private static final int LADO = 18;

    @Override
    public int alto() { return 68; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) {
        g.text(font, rotulo, x, y + 2, Colores.SUAVE, false);
        for (int n = 0; n < bloques.size(); n++) {
            int px = x + ancho / 2 - 27 + n % 3 * LADO, py = y + 12 + n / 3 * LADO;
            g.fill(px, py, px + LADO - 1, py + LADO - 1, Colores.MARCA);
            g.fakeItem(bloques.get(n), px, py);
        }
    }
}
