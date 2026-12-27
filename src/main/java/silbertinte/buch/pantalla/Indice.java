package silbertinte.buch.pantalla;

import java.util.Set;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Indice(Zona libro, Font font, Lectura lectura, Set<String> conocidas, IntConsumer alElegir) implements Pieza {
    private static final int FILA = 18;

    public static int filas(Zona libro) { return Math.max(1, (libro.alto() - 52) / FILA); }

    private Zona zona(int n) {
        return new Zona(libro.x() + 8, libro.y() + 24 + (n - lectura.primera()) * FILA, libro.ancho() / 2 - 16, FILA);
    }

    @Override
    public boolean clic(double x, double y) {
        for (int i = lectura.primera(); i < lectura.ultima(); i++)
            if (zona(i).contiene(x, y)) {
                alElegir.accept(i);
                return true;
            }
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        g.text(font, Component.translatable(lectura.categoria().clave()), libro.x() + 10, libro.y() + 8, Colores.TINTA, false);
        g.fill(libro.x() + 10, libro.y() + 18, libro.medio() - 10, libro.y() + 19, Colores.SUAVE);
        for (int i = lectura.primera(); i < lectura.ultima(); i++) {
            Zona z = zona(i);
            if (i == lectura.elegida()) g.fill(z.x(), z.y(), z.derecha(), z.abajo(), Colores.MARCA);
            else if (z.contiene(mx, my)) g.fill(z.x(), z.y(), z.derecha(), z.abajo(), Colores.ENCIMA);
            fila(g, lectura.entradas().get(i), z);
        }
    }

    private void fila(GuiGraphicsExtractor g, Eintrag e, Zona z) {
        boolean abierta = conocidas.contains(e.id());
        if (abierta) g.fakeItem(Iconos.de(e.icono()), z.x() + 1, z.y() + 1);
        else g.text(font, "?", z.x() + 7, z.y() + 5, Colores.SUAVE, false);
        String nombre = abierta ? recortar(Component.translatable(e.clave()).getString(), z.ancho() - 22) : "???";
        g.text(font, nombre, z.x() + 20, z.y() + 5, abierta ? Colores.TINTA : Colores.SUAVE, false);
    }

    private String recortar(String s, int cabe) {
        return font.width(s) <= cabe ? s : font.plainSubstrByWidth(s, cabe - font.width("...")) + "...";
    }
}
