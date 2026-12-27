package silbertinte.siegel.pantalla;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import silbertinte.pantalla.Casilla;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Tinteros(Zona hoja, Font font, Tintas tintas) implements Pieza {
    private Zona zona(int n, int total) { return new Zona(hoja.medio() - total * 8 + n * 16, hoja.y() + 177, 16, 18); }

    @Override
    public boolean clic(double x, double y) {
        List<Integer> ranuras = tintas.ranuras();
        for (int i = 0; i < ranuras.size(); i++)
            if (zona(i, ranuras.size()).contiene(x, y)) {
                tintas.elegir(ranuras.get(i).intValue());
                return true;
            }
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        List<Integer> ranuras = tintas.ranuras();
        for (int i = 0; i < ranuras.size(); i++) {
            Zona z = zona(i, ranuras.size());
            int ranura = ranuras.get(i);
            new Casilla(z.x(), z.y() + 1, Tintas.inventario().getItem(ranura), ranura == tintas.ranura())
                .pintar(g, font, mx, my, Pergamino.TINTA);
        }
    }
}
