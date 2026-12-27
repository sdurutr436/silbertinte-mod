package silbertinte.siegel;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Inschrift;
import silbertinte.Entdeckung;
import silbertinte.Estudio;
import silbertinte.Registro;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaInschrift {
    private static final BlockPos POS = new BlockPos(1, 1, 1);
    private static final Block COBRE = Blocks.COPPER_BLOCK.asList().getFirst();

    private static ItemStack tinta(String elemento, int quedan) {
        ItemStack s = new ItemStack(Registro.objeto("tinta_" + elemento));
        s.setDamageValue(s.getMaxDamage() - quedan);
        return s;
    }

    @SuppressWarnings("removal")
    @GameTest
    public static void inscribir(GameTestHelper h) {
        h.setBlock(POS, COBRE);
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        p.setGameMode(GameType.SURVIVAL);
        Vec3 aqui = Vec3.atCenterOf(h.absolutePos(POS.south()));
        p.setPos(aqui);
        var inv = p.getInventory();
        inv.clearContent();
        var alambique = Inschrift.ALAMBIQUE;
        inv.setItem(5, tinta("silber", 8));
        grabar(h, p, alambique);
        h.assertBlockPresent(COBRE, POS); // sin pluma
        p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("feder")));
        p.setPos(aqui.add(40, 0, 0));
        grabar(h, p, alambique);
        h.assertBlockPresent(COBRE, POS); // lejos
        p.setPos(aqui);
        grabar(h, p, Inschrift.BOMBA); // no va sobre cobre: borron
        h.assertBlockPresent(COBRE, POS);
        h.assertTrue(Dibujo.quedan(inv.getItem(5)) == 7, "el borron cuesta un trazo");
        grabar(h, p, alambique);
        h.assertBlockPresent(COBRE, POS); // ya no llega
        inv.setItem(5, tinta("feuer", 32));
        grabar(h, p, alambique);
        h.assertBlockPresent(COBRE, POS); // otra tinta
        h.assertTrue(Dibujo.quedan(inv.getItem(5)) == 32, "con otra tinta no gasta");
        inv.setItem(5, tinta("silber", 8));
        grabar(h, p, alambique);
        h.assertBlockPresent(COBRE, POS); // sin estudiarla
        h.assertTrue(Dibujo.quedan(inv.getItem(5)) == 8, "lo que no se sabe no gasta");
        Entdeckung.descubrir(p, alambique.entrada());
        grabar(h, p, alambique);
        h.assertBlockPresent(Registro.bloque("alambique"), POS);
        h.assertTrue(Estudio.practica(p).get("cobre") == alambique.coste / 2, "practica de cobre");
        h.assertTrue(inv.getItem(5).is(Registro.objeto("tintero")), "agotada, queda el tintero");
        h.getLevel().getServer().getPlayerList().remove(p);
        h.succeed();
    }

    private static void grabar(GameTestHelper h, ServerPlayer p, Inschrift i) {
        Dibujo.grabar(p, new Dibujo.Grabar(h.absolutePos(POS), new Dibujo.Trazo(i.trazo, 5, false, 0)));
    }
}
