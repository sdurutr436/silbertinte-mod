package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaDespertar {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);

    private static Golem despierto(GameTestHelper h, Tipo t) {
        Golem g = h.spawn(Golems.entidad(t), SITIO);
        g.instalar(Siegel.WACHT, Element.ERDE);
        return g;
    }

    private static boolean despertando(Golem g) { return g.estado() == Estado.DESPERTANDO; }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void soloLosQueReposan(GameTestHelper h) {
        for (Tipo t : Tipo.values()) {
            Golem g = despierto(h, t);
            h.assertTrue(despertando(g) == g.caracter().reposa() && g.isImmobile() == despertando(g), "tarda en levantarse: " + t);
            g.discard();
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void unaVezPorEncendido(GameTestHelper h) {
        Golem g = despierto(h, Tipo.LEHMLING);
        h.runAfterDelay(Tiempos.de(g.tamano()).dura() + 2, () -> {
            h.assertTrue(!despertando(g) && !g.isImmobile(), "ya se mueve");
            g.instalar(Siegel.HIRTE, Element.WIND);
            h.assertTrue(!despertando(g), "cambiar el sello no lo duerme");
            g.apagar();
            h.assertTrue(g.isImmobile(), "apagado");
            g.instalar(Siegel.HIRTE, Element.WIND);
            h.assertTrue(despertando(g), "al encenderlo otra vez, si");
            h.succeed();
        });
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cuantoMayorMasTarda(GameTestHelper h) {
        int antes = 0;
        for (Tamano t : Tamano.values()) {
            Tiempos c = Tiempos.de(t);
            h.assertTrue(c.dura() >= antes && c.levanta() < c.pies() && c.brazos() < c.fuera() && c.fuera() <= c.abre(), "orden de " + t);
            h.assertTrue(c.porPartes() == (t.ordinal() >= Tamano.ANCHO.ordinal()), "por partes: " + t);
            h.assertTrue(!c.porPartes() || c.pisa() < c.brazos(), "los brazos esperan a que caiga: " + t);
            antes = c.dura();
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void elHaniwaEsMasAlto(GameTestHelper h) {
        for (Tipo t : Tipo.values()) {
            Golem g = h.spawn(Golems.entidad(t), SITIO);
            g.setTamano(Tamano.COLOSO);
            h.assertTrue(g.getBbHeight() == (t == Tipo.LEHMLING ? 4 : 3), "alto de " + t);
            g.discard();
        }
        h.succeed();
    }
}
