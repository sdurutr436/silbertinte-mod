package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

record Casillas(List<ItemStack> nueve) { // tres por fila
    static final int LADO = 18, ANCHO = 3 * LADO;

    void pintar(GuiGraphicsExtractor g, int x, int y) {
        for (int n = 0; n < nueve.size(); n++) {
            int px = x + n % 3 * LADO, py = y + n / 3 * LADO;
            g.fill(px, py, px + LADO - 1, py + LADO - 1, Colores.MARCA);
            g.fakeItem(nueve.get(n), px, py);
        }
    }
}
