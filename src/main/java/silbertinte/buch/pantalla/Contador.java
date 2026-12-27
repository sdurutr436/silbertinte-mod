package silbertinte.buch.pantalla;

import java.util.Set;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.buch.Reisebuch;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Contador(Zona libro, Font font, Set<String> conocidas) implements Pieza {
    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        long vistas = Reisebuch.EINTRAEGE.stream().filter(e -> conocidas.contains(e.id())).count();
        g.text(font, Component.translatable("reisebuch.silbertinte.contador", vistas, Reisebuch.EINTRAEGE.size()),
            libro.x() + 10, libro.abajo() - 13, Colores.SUAVE, false);
    }
}
