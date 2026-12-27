package silbertinte.siegel.pantalla;

import java.util.function.IntConsumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import silbertinte.pantalla.Casilla;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Inscripciones(Zona hoja, Font font, Guias guias, IntConsumer alElegir) implements Pieza {
    private Zona zona(int n) { return new Zona(hoja.x() + 14, hoja.y() + 28 + n * 20, 18, 18); }

    @Override
    public boolean clic(double x, double y) {
        for (int i = 0; i < guias.todas().size(); i++)
            if (zona(i).contiene(x, y)) {
                alElegir.accept(i);
                return true;
            }
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        for (int i = 0; i < guias.todas().size(); i++)
            new Casilla(zona(i).x() + 1, zona(i).y() + 1, guias.todas().get(i).inscripcion().objeto(), i == guias.indice())
                .pintar(g, font, mx, my, Pergamino.TINTA);
    }
}
