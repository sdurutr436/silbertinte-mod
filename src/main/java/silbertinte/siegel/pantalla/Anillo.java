package silbertinte.siegel.pantalla;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import org.jspecify.annotations.Nullable;
import silbertinte.Rand;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

public record Anillo(Zona hoja, Font font, Marcas marcas, Tintas tintas) implements Pieza {
    private static final int[][] SITIOS = {{0, -62}, {72, -54}, {86, 0}, {72, 54}, {0, 62}, {-72, 54}, {-86, 0}, {-72, -54}}; // en el orden de Rand
    private static final int RADIO = 9;

    private int marcaX(Rand r) { return hoja.medio() + SITIOS[r.ordinal()][0]; }

    private int marcaY(Rand r) { return hoja.y() + Pergamino.CENTRO + SITIOS[r.ordinal()][1]; }

    private @Nullable Rand marcaEn(double x, double y) {
        for (Rand r : Rand.values()) {
            double dx = x - marcaX(r), dy = y - marcaY(r);
            if (dx * dx + dy * dy <= RADIO * RADIO) return r;
        }
        return null;
    }

    @Override
    public boolean clic(double x, double y) {
        Rand r = marcaEn(x, y);
        if (r != null && marcas.alternar(r)) Minecraft.getInstance().player.playSound(SoundEvents.BOOK_PAGE_TURN, 0.4F, 1.4F);
        return r != null;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        Rand encima = marcaEn(mx, my);
        for (Rand r : Rand.values()) rombo(g, r, r == encima);
        if (encima != null) g.setTooltipForNextFrame(font, ayuda(encima), mx, my);
    }

    private void rombo(GuiGraphicsExtractor g, Rand r, boolean encima) {
        int x = marcaX(r), y = marcaY(r), color = tintas.color();
        boolean apagada = marcas.bloqueo(r) != null;
        int borde = apagada ? 0x384A3420 : Pergamino.TINTA;
        int dentro = marcas.puestas().contains(r) ? color : apagada ? 0x30B89C74 : Pergamino.HUECO;
        if (encima && !apagada) g.fill(x - 8, y - 8, x + 9, y + 9, color & 0x60FFFFFF);
        for (int i = -6; i <= 6; i++) {
            int w = 6 - Math.abs(i);
            g.fill(x - w, y + i, x + w + 1, y + i + 1, borde);
            if (w > 1) g.fill(x - w + 2, y + i, x + w - 1, y + i + 1, dentro);
        }
    }

    private List<FormattedCharSequence> ayuda(Rand r) {
        List<FormattedCharSequence> lineas = new ArrayList<>(List.of(r.nombre().getVisualOrderText()));
        String porque = marcas.bloqueo(r);
        if (porque != null) lineas.add(Component.translatable(porque).withStyle(ChatFormatting.GRAY).getVisualOrderText());
        return lineas;
    }
}
