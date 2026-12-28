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
    public static void hastaElAncho(GameTestHelper h) {
        for (Tamano t : Tamano.values()) {
            Golem g = h.spawn(Golems.entidad(Tipo.SILBERLING), SITIO);
            g.setTamano(t);
            h.assertTrue((g.caracter() == Caracter.BROTE) == (t.ordinal() <= Tamano.ANCHO.ordinal()), "brota: " + t);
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

    @GameTest(structure = "silbertinte:golem_llano")
    public static void tresGestos(GameTestHelper h) {
        h.assertTrue(Caracter.BROTE.gestos() >= 3, "gestos de espera");
        for (int i = 0; i < Caracter.BROTE.gestos(); i++) h.assertTrue(Caracter.BROTE.duraGesto(i) > 0, "dura el gesto " + i);
        h.succeed();
    }
}
