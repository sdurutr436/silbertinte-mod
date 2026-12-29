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
public final class PruebaBivalvo {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;

    private static Golem bivalvo(GameTestHelper h) {
        Golem g = h.spawn(Golems.entidad(Tipo.STEINRIESE), SITIO);
        g.setTamano(Tamano.DIMINUTO);
        return g;
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void despiertaYSeRecoge(GameTestHelper h) {
        Golem g = bivalvo(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        h.assertTrue(g.estado() == Estado.DESPERTANDO && g.isImmobile() && g.getBbHeight() < 1, "despierta quieto y a ras de suelo");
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
    public static void muerdeAlCerrar(GameTestHelper h) { // nada mas abrir la boca, todavia no
        Golem g = bivalvo(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        g.maquina.poner(Estado.ESPERANDO);
        Husk m = h.spawn(EntityTypes.HUSK, new BlockPos(14, 4, 12));
        m.setNoAi(true);
        h.startSequence().thenWaitUntil(() -> h.assertTrue(g.accion(0) > 0, "abre la boca"))
            .thenExecute(() -> h.assertTrue(m.getHealth() == m.getMaxHealth(), "aun no hiere"))
            .thenWaitUntil(() -> h.assertTrue(m.getHealth() < m.getMaxHealth(), "y muerde"))
            .thenExecute(() -> h.assertTrue(g.accion(0) > 0 && g.accion(0) <= g.caracter().accion() - g.caracter().impacto() + 1, "al cerrar: " + g.accion(0)))
            .thenSucceed();
    }
}
