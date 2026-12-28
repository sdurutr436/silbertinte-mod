package silbertinte.golem;

import java.util.List;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaVoz {
    @GameTest(structure = "silbertinte:golem_llano")
    public static void elBarroSuenaABarro(GameTestHelper h) {
        for (Tamano t : Tamano.values()) {
            Voz v = Voz.de(Tipo.LEHMLING, t);
            for (var sonido : List.of(v.paso(), v.golpe(), v.herido(), v.roto()))
                h.assertTrue(sonido.get().location().getNamespace().equals(Silbertinte.ID), "suena a otra cosa: " + t);
        }
        h.succeed();
    }

    private PruebaVoz() {}
}
