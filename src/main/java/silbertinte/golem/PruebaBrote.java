package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaBrote { // los de plata que salen de una planta
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;

    private static Golem brote(GameTestHelper h, Siegel s) { return brote(h, s, Tamano.PEQUENO); }

    private static Golem brote(GameTestHelper h, Siegel s, Tamano t) {
        Golem g = h.spawn(Golems.entidad(Tipo.SILBERLING), SITIO);
        g.setTamano(t);
        g.instalar(s, Element.ERDE);
        return g;
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cadaFaseSuCaracter(GameTestHelper h) {
        for (Tamano t : Tamano.values()) {
            Golem g = h.spawn(Golems.entidad(Tipo.SILBERLING), SITIO);
            g.setTamano(t);
            h.assertTrue((g.caracter() == Caracter.BROTE) == Tipo.arrastra(g.tipo, t), "sin patas: " + t);
            h.assertTrue(g.caracter().reposa() && g.caracter().gestos() >= 3, "reposo y tres gestos: " + t);
            for (int i = 0; i < g.caracter().gestos(); i++) h.assertTrue(g.caracter().duraGesto(i) > 0, "dura el gesto " + i);
            g.discard();
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void despiertaYSeRecoge(GameTestHelper h) { despiertaYSeRecoge(h, Tamano.PEQUENO); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void despiertaLaSemilla(GameTestHelper h) { despiertaYSeRecoge(h, Tamano.DIMINUTO); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void despiertaElTocon(GameTestHelper h) { despiertaYSeRecoge(h, Tamano.ANCHO); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 300)
    public static void despiertaElBrinzal(GameTestHelper h) { despiertaYSeRecoge(h, Tamano.GRANDE); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 300)
    public static void despiertaElArbol(GameTestHelper h) { despiertaYSeRecoge(h, Tamano.COLOSO); }

    private static void despiertaYSeRecoge(GameTestHelper h, Tamano t) {
        Golem g = brote(h, Siegel.WACHT, t);
        h.assertTrue(g.estado() == Estado.DESPERTANDO && g.isImmobile(), "brota quieto: " + g.estado());
        h.runAfterDelay(g.caracter().dura(Estado.DESPERTANDO, g.tamano()) + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.ESPERANDO && !g.isImmobile(), "ya es bola: " + g.estado());
            g.apagar();
            h.runAfterDelay(g.caracter().dura(Estado.APAGANDOSE, g.tamano()) + HOLGURA, () -> {
                h.assertTrue(g.estado() == Estado.APAGADO, "vuelve a ser planta: " + g.estado());
                h.succeed();
            });
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 800)
    public static void reposaYUnGolpeLoLevanta(GameTestHelper h) {
        Golem g = brote(h, Siegel.ERNTE);
        g.maquina.poner(Estado.ESPERANDO);
        h.runAfterDelay(FaseEspera.ANTES_DE_REPOSAR + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.REPOSANDO && g.siegel() == Siegel.ERNTE, "reposa con su sello: " + g.estado());
            g.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1);
            h.assertTrue(g.estado() == Estado.LEVANTANDOSE, "se levanta: " + g.estado());
            h.runAfterDelay(g.caracter().dura(Estado.LEVANTANDOSE, g.tamano()) + HOLGURA, () -> {
                h.assertTrue(g.estado() == Estado.ESPERANDO, "y espera: " + g.estado());
                h.succeed();
            });
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void mueren(GameTestHelper h) { // despacio, y acaban por irse
        Golem g = brote(h, Siegel.ERNTE);
        g.maquina.poner(Estado.ESPERANDO);
        g.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1000);
        h.runAfterDelay(40, () -> h.assertTrue(!g.isRemoved() && g.isDeadOrDying(), "todavia se deshace"));
        h.runAfterDelay(g.caracter().muerte() + HOLGURA, () -> {
            h.assertTrue(g.isRemoved(), "ya no queda nada");
            h.succeed();
        });
    }
}
