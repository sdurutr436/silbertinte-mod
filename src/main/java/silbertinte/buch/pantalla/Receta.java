package silbertinte.buch.pantalla;

import net.minecraft.client.gui.GuiGraphicsExtractor;

record Receta(Casillas mesa, int ancho) implements Trozo {
    @Override
    public int alto() { return 68; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) { mesa.pintar(g, x + (ancho - Casillas.ANCHO) / 2, y + 10); }
}
