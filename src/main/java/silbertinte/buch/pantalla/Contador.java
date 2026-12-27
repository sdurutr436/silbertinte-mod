package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Contador(Zona libro, Font font, Lectura lectura, Progreso progreso) implements Pieza { // paginas y practica de la rama
    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        List<Eintrag> rama = lectura.entradas();
        String vistas = rama.stream().filter(progreso::conocida).count() + "/" + rama.size();
        g.text(font, vistas, libro.medio() - 22 - font.width(vistas), libro.y() + 8, Colores.SUAVE, false);
        g.text(font, practica(rama), libro.x() + 10, libro.abajo() - 13, Colores.SUAVE, false);
    }

    private Component practica(List<Eintrag> rama) {
        Component apuntes = Component.translatable("reisebuch.silbertinte.apuntes", progreso.de(Kategorie.MUNDO));
        if (rama.stream().noneMatch(e -> e.grado() > 0)) return apuntes; // nada que estudiar
        return Component.translatable("reisebuch.silbertinte.practica", progreso.de(lectura.categoria()), apuntes);
    }
}
