package silbertinte.pantalla;

import net.minecraft.client.gui.components.Renderable;

public interface Pieza extends Renderable {
    default boolean clic(double x, double y) { return false; } // true si era para ella
}
