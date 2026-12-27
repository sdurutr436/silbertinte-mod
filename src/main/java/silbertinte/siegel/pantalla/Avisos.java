package silbertinte.siegel.pantalla;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;
import silbertinte.siegel.Dibujo;

public record Avisos(Zona hoja, Font font, Guias guias, Trazado trazado, Tintas tintas, boolean papel) implements Pieza {
    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        boolean sinTinta = tintas.ranuras().isEmpty();
        if (sinTinta) escribir(g, Component.translatable("silbertinte.siegel.sin_tinta"), 181, Pergamino.AVISO);
        Component nombre = guias.nombreDe(trazado.todas());
        if (papel && !sinTinta && faltaPapel()) escribir(g, Component.translatable("silbertinte.siegel.sin_papel"), 165, Pergamino.AVISO);
        else if (nombre != null) escribir(g, nombre.copy().withColor(0x4A3420), papel ? 165 : 149, Pergamino.TINTA);
    }

    private static boolean faltaPapel() {
        return Dibujo.ranuraPapel(Tintas.inventario()) < 0 && !Minecraft.getInstance().player.hasInfiniteMaterials();
    }

    private void escribir(GuiGraphicsExtractor g, Component texto, int y, int color) { Pergamino.centrado(g, font, hoja, texto, y, color); }
}
