package silbertinte.rohre;

import org.jspecify.annotations.Nullable;
import silbertinte.Liquido;

public interface Vasija {
    @Nullable Liquido liquido();

    int menge();

    boolean gastar(int n);
}
