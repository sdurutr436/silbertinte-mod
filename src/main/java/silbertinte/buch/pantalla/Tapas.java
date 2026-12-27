package silbertinte.buch.pantalla;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import silbertinte.Registro;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Tapas(Zona libro) implements Pieza {
    private static final Identifier PAPEL = Registro.id("textures/gui/reisebuch.png");

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        int x = libro.x(), y = libro.y(), medio = libro.medio(), media = libro.ancho() / 2;
        g.fill(x - 4, y - 4, libro.derecha() + 4, libro.abajo() + 4, Colores.CUERO);
        g.outline(x - 3, y - 3, libro.ancho() + 6, libro.alto() + 6, Colores.PLATA);
        g.blit(RenderPipelines.GUI_TEXTURED, PAPEL, x, y, 0, 0, media, libro.alto(), 256, 256);
        g.blit(RenderPipelines.GUI_TEXTURED, PAPEL, medio, y, 40, 8, libro.ancho() - media, libro.alto(), 256, 256);
        for (int i = 0; i < 6; i++) g.fill(medio - 6 + i, y, medio + 6 - i, libro.abajo(), 0x12101C3C); // sombra del lomo
    }
}
