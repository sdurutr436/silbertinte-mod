package silbertinte.golem;

import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;

final class Reparto { // con que frecuencia sale cada variante, de cada cien
    static final WeightedList<Variante> PESOS = WeightedList.<Variante>builder()
        .add(Variante.CRATERA, 90)
        .add(Variante.BARRIL, 5)
        .add(Variante.GOLETTINAJA, 5)
        .build();

    static Variante sortear(RandomSource azar) { return PESOS.getRandomOrThrow(azar); }

    private Reparto() {}
}
