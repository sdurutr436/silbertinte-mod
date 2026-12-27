package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

record Titulo(Font font, List<FormattedCharSequence> nombre, @Nullable ItemStack icono, int ancho) implements Trozo {
    static final int SANGRIA = 20; // lo que ocupa el icono

    private int raya() { return Math.max(20, nombre.size() * 10); }

    @Override
    public int alto() { return raya() + 4; }

    @Override
    public void pintar(GuiGraphicsExtractor g, int x, int y) {
        if (icono != null) g.fakeItem(icono, x, y);
        for (int i = 0; i < nombre.size(); i++) g.text(font, nombre.get(i), x + SANGRIA, y + 4 + i * 10, Colores.TINTA, false);
        g.fill(x, y + raya(), x + ancho, y + raya() + 1, Colores.SUAVE);
    }
}
