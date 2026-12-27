package silbertinte.buch.pantalla;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Hoja(Zona libro, Font font, Paginas paginas) implements Pieza { // la derecha
    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        int y = libro.y() + 8;
        for (Trozo t : paginas.actual()) {
            t.pintar(g, libro.medio() + 10, y);
            y += t.alto();
        }
        if (paginas.total() > 1) g.centeredText(font, Component.literal((paginas.numero() + 1) + " / " + paginas.total()),
            libro.medio() + libro.ancho() / 4, libro.abajo() - 13, Colores.SUAVE);
    }
}
