package silbertinte.rohre;

import org.jspecify.annotations.Nullable;
import silbertinte.Liquido;

/** Entidad de bloque con un liquido que un grifo o una bomba pueden sacar. */
public interface Vasija {
    @Nullable Liquido liquido();

    int menge();

    /** Gasta n solo si hay suficiente. */
    boolean gastar(int n);
}
