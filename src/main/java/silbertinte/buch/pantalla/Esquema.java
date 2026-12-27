package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

record Esquema(List<Integer> puntos, int ancho) implements Trozo { // el trazo de un sello
    private static final int PASO = 24;

    @Override
    public int alto() { return 68; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) {
        int px = x + ancho / 2 - 24, py = y + 12;
        for (int i = 1; i < puntos.size(); i++) tramo(g, px, py, puntos.get(i - 1), puntos.get(i));
        for (int n = 0; n < 9; n++) {
            int cx = px + n % 3 * PASO, cy = py + n / 3 * PASO;
            g.fill(cx - 2, cy - 2, cx + 3, cy + 3, puntos.contains(n) ? Colores.TINTA : Colores.SUAVE);
        }
    }

    private static void tramo(GuiGraphicsExtractor g, int x, int y, int a, int b) {
        int ax = x + a % 3 * PASO, ay = y + a / 3 * PASO;
        int dx = x + b % 3 * PASO - ax, dy = y + b / 3 * PASO - ay;
        int pasos = Math.max(Math.abs(dx), Math.abs(dy));
        for (int p = 0; p <= pasos; p++) {
            int px = ax + Math.round((float) dx * p / pasos), py = ay + Math.round((float) dy * p / pasos);
            g.fill(px - 1, py - 1, px + 2, py + 2, Colores.TRAZO);
        }
    }
}
