package silbertinte.golem;

import java.util.List;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;

final class Reparto { // con que frecuencia sale cada variante
    private static final int HABITUAL = 90, SORPRESA = 10; // de cada cien
    static final List<Variante> SORPRESAS = List.of(Variante.TINAJA); // se reparten a partes iguales

    static final WeightedList<Variante> PESOS = pesar();

    static Variante sortear(RandomSource azar) { return PESOS.getRandomOrThrow(azar); }

    private static WeightedList<Variante> pesar() {
        WeightedList.Builder<Variante> pesos = WeightedList.builder();
        pesos.add(Variante.HABITUAL, HABITUAL * SORPRESAS.size());
        SORPRESAS.forEach(v -> pesos.add(v, SORPRESA));
        return pesos.build();
    }

    private Reparto() {}
}
