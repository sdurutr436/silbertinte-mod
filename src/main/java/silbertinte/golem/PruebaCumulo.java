package silbertinte.golem;

import java.util.List;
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
public final class PruebaCumulo { // la cantera y el penasco
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;

    private static Golem cumulo(GameTestHelper h, Tamano t, Siegel s) {
        Golem g = h.spawn(Golems.entidad(Tipo.STEINRIESE), SITIO);
        g.setTamano(t);
        g.instalar(s, Element.ERDE);
        return g;
    }

    private static void despertarYRecoger(GameTestHelper h, Tamano t) {
        Golem g = cumulo(h, t, Siegel.WACHT);
        h.assertTrue(g.estado() == Estado.DESPERTANDO && g.isImmobile(), "despierta quieto");
        h.runAfterDelay(g.caracter().dura(Estado.DESPERTANDO, t) + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.ESPERANDO, "y espera: " + g.estado());
            g.apagar();
            h.runAfterDelay(g.caracter().dura(Estado.APAGANDOSE, t) + HOLGURA, () -> {
                h.assertTrue(g.estado() == Estado.APAGADO, "del todo: " + g.estado());
                h.succeed();
            });
        });
    }

    private static void pegar(GameTestHelper h, Tamano t) { // nada mas armar el brazo, todavia no hiere
        Golem g = cumulo(h, t, Siegel.WACHT);
        g.maquina.poner(Estado.ESPERANDO);
        Husk m = h.spawn(EntityTypes.HUSK, new BlockPos(15, 4, 12));
        m.setNoAi(true);
        h.startSequence().thenWaitUntil(() -> h.assertTrue(g.accion(0) > 0, "arma el brazo"))
            .thenExecute(() -> h.assertTrue(m.getHealth() == m.getMaxHealth(), "aun no hiere"))
            .thenWaitUntil(() -> h.assertTrue(m.getHealth() < m.getMaxHealth(), "y pega"))
            .thenSucceed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 300)
    public static void despiertaLaCantera(GameTestHelper h) { despertarYRecoger(h, Tamano.GRANDE); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 300)
    public static void despiertaElPenasco(GameTestHelper h) { despertarYRecoger(h, Tamano.COLOSO); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void pegaLaCantera(GameTestHelper h) { pegar(h, Tamano.GRANDE); }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void pegaElPenasco(GameTestHelper h) { pegar(h, Tamano.COLOSO); }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cadaTamanoElSuyo(GameTestHelper h) {
        List<Caracter> suyos = List.of(Caracter.BIVALVO, Caracter.MURO, Caracter.BASTION, Caracter.CANTERA, Caracter.PENASCO);
        for (Tamano t : Tamano.values()) h.assertTrue(Caracter.de(Tipo.STEINRIESE, t) == suyos.get(t.ordinal()), "de piedra: " + t);
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cadaPiedraEncaja(GameTestHelper h) { // cerradas y de pie, donde dice el modelo
        for (Cumulo c : Cumulo.values()) {
            for (Montaje como : Montaje.values())
                c.recorridos.keySet().forEach(p -> {
                    Orden o = c.turnos.de(p, como);
                    h.assertTrue(o.puesta(0) == 0 && o.puesta(1) == 1 && Math.abs(c.turnos.viaje(p, como, 1)) < 1e-4, c + ": " + p);
                });
            h.assertTrue(c.recorridos.keySet().containsAll(c.turnos.pesadas()) && c.recorridos.containsKey(c.suelta), "existen: " + c);
        }
        h.succeed();
    }
}
