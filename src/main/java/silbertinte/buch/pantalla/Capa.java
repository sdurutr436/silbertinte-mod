package silbertinte.buch.pantalla;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

record Capa(Font font, Component rotulo, Casillas bloques, int ancho) implements Trozo { // un piso de una estructura
    @Override
    public int alto() { return 68; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) {
        g.text(font, rotulo, x, y + 2, Colores.SUAVE, false);
        bloques.pintar(g, x + (ancho - Casillas.ANCHO) / 2, y + 12);
    }
}
