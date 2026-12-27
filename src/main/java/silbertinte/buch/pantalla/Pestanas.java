package silbertinte.buch.pantalla;

import java.util.function.Consumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Pestanas(Zona libro, Font font, Lectura lectura, Consumer<Kategorie> alElegir) implements Pieza {
    public static final int LADO = 24, HUECO = 4;

    private Zona zona(Kategorie k) {
        return new Zona(libro.derecha(), libro.y() + 8 + k.ordinal() * (LADO + HUECO), LADO + 2, LADO);
    }

    @Override
    public boolean clic(double x, double y) {
        for (Kategorie k : Kategorie.values())
            if (zona(k).contiene(x, y)) {
                alElegir.accept(k);
                return true;
            }
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        for (Kategorie k : Kategorie.values()) {
            Zona z = zona(k);
            boolean abierta = k == lectura.categoria();
            int borde = z.x() + LADO + (abierta ? 2 : -2);
            g.fill(z.x(), z.y(), borde, z.abajo(), Colores.CUERO);
            g.fill(z.x(), z.y() + 2, borde - 2, z.abajo() - 2, abierta ? Colores.PLATA : Colores.APAGADA);
            g.fakeItem(Iconos.de(k.icono), z.x() + 3, z.y() + 4);
            if (z.contiene(mx, my)) g.setTooltipForNextFrame(font, Component.translatable(k.clave()), mx, my);
        }
    }
}
