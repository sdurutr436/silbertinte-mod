package silbertinte.siegel.pantalla;

import java.util.function.IntConsumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import silbertinte.pantalla.Casilla;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Inscripciones(Zona hoja, Font font, Guias guias, IntConsumer alElegir) implements Pieza {
    private static final int VELO = 0xB0E0CCA0;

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
        for (int i = 0; i < guias.todas().size(); i++) pintar(g, guias.todas().get(i), zona(i).x() + 1, zona(i).y() + 1, i == guias.indice(), mx, my);
    }

    private void pintar(GuiGraphicsExtractor g, Guia guia, int x, int y, boolean elegida, int mx, int my) {
        ItemStack sale = guia.inscripcion().objeto();
        Component nombre = sale.getHoverName();
        new Casilla(x, y, sale, elegida).pintar(g, font, mx, my, Pergamino.TINTA,
            guia.sabida() ? nombre : Component.translatable("silbertinte.estudio.falta", nombre));
        if (!guia.sabida()) g.fill(x, y, x + 16, y + 16, VELO);
    }
}
