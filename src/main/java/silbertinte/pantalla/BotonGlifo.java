package silbertinte.pantalla;

import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;

public final class BotonGlifo extends Button { // solo el signo, sin marco, sonido ni foco
    private final Font font;
    private final int dx, dy, color;
    private final BooleanSupplier hay;

    public BotonGlifo(Font font, String glifo, Zona zona, int dx, int dy, int color, BooleanSupplier hay, Runnable accion) {
        super(zona.x(), zona.y(), zona.ancho(), zona.alto(), Component.literal(glifo), b -> accion.run(), DEFAULT_NARRATION);
        this.font = font;
        this.dx = dx;
        this.dy = dy;
        this.color = color;
        this.hay = hay;
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        if (hay.getAsBoolean()) g.text(font, getMessage(), getX() + dx, getY() + dy, color, false);
    }

    @Override
    protected void handleCursor(GuiGraphicsExtractor g) {}

    @Override
    protected boolean isValidClickButton(MouseButtonInfo boton) { return true; }

    @Override
    public void playDownSound(SoundManager sonidos) {}

    @Override
    public boolean shouldTakeFocusAfterInteraction() { return false; }

    @Override
    public @Nullable ComponentPath nextFocusPath(FocusNavigationEvent ev) { return null; }
}
