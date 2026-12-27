package silbertinte.buch.pantalla;

import net.minecraft.client.gui.GuiGraphicsExtractor;

interface Trozo {
    int alto();

    void pintar(GuiGraphicsExtractor g, int x, int y);
}
