package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaMuro {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;

    private static Golem muro(GameTestHelper h) {
        Golem g = h.spawn(Golems.entidad(Tipo.STEINRIESE), SITIO);
        g.setTamano(Tamano.PEQUENO);
        return g;
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 240)
    public static void despiertaYSeRecoge(GameTestHelper h) {
        Golem g = muro(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        h.assertTrue(g.estado() == Estado.DESPERTANDO && g.isImmobile(), "despierta quieto");
        h.runAfterDelay(g.caracter().dura(Estado.DESPERTANDO, g.tamano()) + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.ESPERANDO, "y espera: " + g.estado());
            g.apagar();
            h.assertTrue(g.estado() == Estado.APAGANDOSE, "se recoge: " + g.estado());
            h.runAfterDelay(g.caracter().dura(Estado.APAGANDOSE, g.tamano()) + HOLGURA, () -> {
                h.assertTrue(g.estado() == Estado.APAGADO, "del todo: " + g.estado());
                h.succeed();
            });
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void hiereAlLlegarElPuno(GameTestHelper h) { // nada mas armar el brazo, todavia no
        Golem g = muro(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        g.maquina.poner(Estado.ESPERANDO);
        Husk m = h.spawn(EntityTypes.HUSK, new BlockPos(14, 4, 12));
        m.setNoAi(true);
        h.startSequence().thenWaitUntil(() -> h.assertTrue(g.accion(0) > 0, "arma el brazo"))
            .thenExecute(() -> h.assertTrue(m.getHealth() == m.getMaxHealth(), "aun no hiere"))
            .thenWaitUntil(() -> h.assertTrue(m.getHealth() < m.getMaxHealth(), "y pega"))
            .thenExecute(() -> h.assertTrue(g.accion(0) > 0 && g.accion(0) <= g.caracter().accion() - g.caracter().impacto() + 1, "al llegar: " + g.accion(0)))
            .thenSucceed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void soloElDeDosBloques(GameTestHelper h) {
        for (Tamano t : Tamano.values()) h.assertTrue((Caracter.de(Tipo.STEINRIESE, t) == Caracter.MURO) == (t == Tamano.PEQUENO), "muro: " + t);
        h.assertTrue(Caracter.MURO.reposa() && Caracter.MURO.gestos() >= 3, "reposo y tres gestos");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void delReposoSaleSinDeshacerse(GameTestHelper h) { // solo al despertar estalla o se erosiona
        Golem g = muro(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        for (Estado e : Estado.values()) {
            g.maquina.poner(e);
            boolean reposo = e == Estado.REPOSANDO || e == Estado.LEVANTANDOSE;
            h.assertTrue((Montaje.de(g) == Montaje.BISAGRA) == reposo, "como se mueve: " + e);
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cadaPiezaLlegaATiempo(GameTestHelper h) {
        for (Montaje como : Montaje.values())
            for (String p : OrdenMuro.PESADAS) {
                OrdenMuro o = OrdenMuro.de(p, como);
                h.assertTrue(o.sale() < o.llega() && o.puesta(0) == 0 && o.puesta(1) == 1, como + ": " + p);
            }
        h.succeed();
    }
}
