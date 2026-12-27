package silbertinte.siegel.pantalla;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.sounds.SoundEvents;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Rejilla(Zona hoja, Trazado trazado, Guias guias, Tintas tintas) implements Pieza {
    private static final int PASO = 44, PUNTOS = 9;

    private int puntoX(int n) { return hoja.medio() + (n % 3 - 1) * PASO; }

    private int puntoY(int n) { return hoja.y() + Pergamino.CENTRO + (n / 3 - 1) * PASO; }

    private int puntoEn(double x, double y, int radio) { // -1 si no hay
        for (int n = 0; n < PUNTOS; n++) {
            double dx = x - puntoX(n), dy = y - puntoY(n);
            if (dx * dx + dy * dy <= radio * radio) return n;
        }
        return -1;
    }

    @Override
    public boolean clic(double x, double y) {
        int n = puntoEn(x, y, 12);
        if (n >= 0) trazado.empezar(n);
        return n >= 0;
    }

    public void arrastrar(double x, double y) {
        int n = puntoEn(x, y, 10);
        if (n >= 0 && trazado.anadir(n)) Minecraft.getInstance().player.playSound(SoundEvents.BOOK_PAGE_TURN, 0.4F, 1.8F);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        int color = tintas.color();
        List<List<Integer>> lineas = trazado.todas();
        if (guias.elegida() != null) camino(g, guias.elegida().trazo(), 3, 0x504A3420);
        for (List<Integer> l : lineas) camino(g, l, 6, 0xC0302018); // borde oscuro para las tintas claras
        for (List<Integer> l : lineas) camino(g, l, 4, color);
        if (trazado.trazando()) linea(g, puntoX(trazado.ultimo()), puntoY(trazado.ultimo()), mx, my, 2, color & 0x90FFFFFF);

        int encima = puntoEn(mx, my, 12);
        for (int n = 0; n < PUNTOS; n++) {
            int punto = n;
            punto(g, puntoX(n), puntoY(n), n == encima, lineas.stream().anyMatch(l -> l.contains(punto)), color);
        }
    }

    private static void punto(GuiGraphicsExtractor g, int x, int y, boolean encima, boolean usado, int color) {
        int r = encima ? 6 : 4;
        if (encima) g.fill(x - r - 2, y - r - 2, x + r + 2, y + r + 2, color & 0x60FFFFFF);
        g.fill(x - r, y - r + 1, x + r, y + r - 1, Pergamino.TINTA);
        g.fill(x - r + 1, y - r, x + r - 1, y + r, Pergamino.TINTA);
        g.fill(x - r + 2, y - r + 2, x + r - 2, y + r - 2, usado || encima ? color : Pergamino.HUECO);
    }

    private void camino(GuiGraphicsExtractor g, List<Integer> l, int grosor, int color) {
        for (int i = 1; i < l.size(); i++)
            linea(g, puntoX(l.get(i - 1)), puntoY(l.get(i - 1)), puntoX(l.get(i)), puntoY(l.get(i)), grosor, color);
    }

    private static void linea(GuiGraphicsExtractor g, double ax, double ay, double bx, double by, int grosor, int color) {
        g.pose().pushMatrix();
        g.pose().translate((float) ax, (float) ay);
        g.pose().rotate((float) Math.atan2(by - ay, bx - ax));
        g.fill(0, -grosor / 2, (int) Math.round(Math.hypot(bx - ax, by - ay)), grosor - grosor / 2, color);
        g.pose().popMatrix();
    }
}
