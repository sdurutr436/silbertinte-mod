package silbertinte.golem;

import java.util.List;
import net.minecraft.world.Container;
import net.minecraft.world.entity.animal.Animal;
import org.jspecify.annotations.Nullable;

final class Cria { // cuando y con quien se cria un animal
    private static final int LLENO = 12;

    static boolean lista(Animal a) { return !a.isBaby() && a.getAge() == 0 && a.canFallInLove(); }

    static boolean alcanza(Container c, Animal a) { // comida para los dos
        int n = 0;
        for (int i = 0; i < c.getContainerSize(); i++)
            if (a.isFood(c.getItem(i))) n += c.getItem(i).getCount();
        return n >= 2;
    }

    static @Nullable Animal pareja(Animal a) {
        List<Animal> suyos = a.level().getEntitiesOfClass(Animal.class, a.getBoundingBox().inflate(8), o -> o.getType() == a.getType());
        if (suyos.size() >= LLENO) return null;
        return suyos.stream().filter(o -> o != a && lista(o)).findFirst().orElse(null);
    }

    static void criar(Container comida, Animal a) {
        Animal otro = pareja(a);
        if (otro == null) return;
        cebar(comida, a);
        cebar(comida, otro);
    }

    private static void cebar(Container comida, Animal a) {
        for (int i = 0; i < comida.getContainerSize(); i++)
            if (a.isFood(comida.getItem(i))) {
                comida.removeItem(i, 1);
                break;
            }
        a.setInLove(null);
    }

    private Cria() {}
}
