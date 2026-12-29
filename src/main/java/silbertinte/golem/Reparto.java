package silbertinte.golem;

import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import org.jspecify.annotations.Nullable;

final class Reparto { // que variante sale al colocar un golem
    static @Nullable Variante sortear(Tipo t, Tamano g, RandomSource azar) {
        WeightedList.Builder<Variante> pesos = WeightedList.builder();
        for (Variante v : Variante.de(t, g)) pesos.add(v, v.peso);
        return pesos.build().getRandom(azar).orElse(null);
    }

    private Reparto() {}
}
