package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaBastion {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;
    private static final Turnos TURNOS = new TurnosBastion();

    private static Golem bastion(GameTestHelper h) {
        Golem g = h.spawn(Golems.entidad(Tipo.STEINRIESE), SITIO);
        g.setTamano(Tamano.GRANDE);
        return g;
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 240)
    public static void despiertaYSeRecoge(GameTestHelper h) {
        Golem g = bastion(h);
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
        Golem g = bastion(h);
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

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void seVuelveHaciaElEnemigo(GameTestHelper h) { // aunque le quede de costado y no tenga que andar
        Golem g = bastion(h);
        g.instalar(Siegel.WACHT, Element.ERDE);
        g.maquina.poner(Estado.ESPERANDO);
        Husk m = h.spawn(EntityTypes.HUSK, new BlockPos(9, 4, 12));
        m.setNoAi(true);
        h.succeedWhen(() -> {
            h.assertTrue(m.getHealth() < m.getMaxHealth(), "pega");
            Vec3 hacia = m.position().subtract(g.position());
            float falta = Mth.degreesDifferenceAbs(g.yBodyRot, (float) Math.toDegrees(Math.atan2(-hacia.x, hacia.z)));
            h.assertTrue(falta < 30, "de cara: " + falta);
        });
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void soloElGrande(GameTestHelper h) {
        for (Tamano t : Tamano.values()) h.assertTrue((Caracter.de(Tipo.STEINRIESE, t) == Caracter.BASTION) == (t == Tamano.GRANDE), "bastion: " + t);
        h.assertTrue(Caracter.BASTION.reposa() && Caracter.BASTION.gestos() >= 3, "reposo y tres gestos");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void cadaPiezaLlegaATiempo(GameTestHelper h) {
        for (Montaje como : Montaje.values())
            for (String p : TURNOS.pesadas()) {
                Orden o = TURNOS.de(p, como);
                h.assertTrue(o.sale() < o.llega() && o.puesta(0) == 0 && o.puesta(1) == 1, como + ": " + p);
            }
        h.succeed();
    }
}
