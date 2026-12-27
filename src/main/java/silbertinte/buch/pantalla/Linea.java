package silbertinte.buch.pantalla;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.FormattedCharSequence;

record Linea(Font font, FormattedCharSequence texto, int color) implements Trozo {
    @Override
    public int alto() { return 10; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) { g.text(font, texto, x, y + 2, color, false); }
}
