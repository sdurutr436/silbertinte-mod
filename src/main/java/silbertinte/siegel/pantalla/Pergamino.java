package silbertinte.siegel.pantalla;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import silbertinte.Registro;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Pergamino(Zona hoja, Font font, Component titulo) implements Pieza {
    static final int TINTA = 0xFF4A3420, AVISO = 0xFF8A2A1A, HUECO = 0xFFB89C74;
    static final int CENTRO = 92; // altura del centro del dibujo

    private static final int ANCHO = 240, ALTO = 230;
    private static final Identifier FONDO = Registro.id("textures/gui/pergamino.png");

    public static Zona centrada(int ancho, int alto) { return new Zona((ancho - ANCHO) / 2, (alto - ALTO) / 2, ANCHO, ALTO); }

    static void centrado(GuiGraphicsExtractor g, Font font, Zona hoja, Component texto, int y, int color) {
        g.text(font, texto, hoja.x() + (hoja.ancho() - font.width(texto)) / 2, hoja.y() + y, color, false);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        g.blit(RenderPipelines.GUI_TEXTURED, FONDO, hoja.x(), hoja.y(), 0, 0, ANCHO, ALTO, 256, 256);
        centrado(g, font, hoja, titulo, 10, TINTA);
    }
}
