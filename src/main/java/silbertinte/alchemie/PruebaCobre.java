package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Inschrift;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.Silbertinte;
import silbertinte.rohre.TintenglasEntity;

/** Hornillo, alambique de cobre y sus piezas. */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaCobre {
    private static final BlockPos ABAJO = new BlockPos(1, 0, 1), MEDIO = ABAJO.above(), ARRIBA = MEDIO.above();

    private static ItemStack cosa(String id) { return new ItemStack(Registro.objeto(id)); }

    private static ItemStack cosa(String id, int n) { return new ItemStack(Registro.objeto(id), n); }

    private static ItemStack usar(GameTestHelper h, Player p, BlockPos pos, ItemStack s) {
        p.setItemInHand(InteractionHand.MAIN_HAND, s);
        h.useBlock(pos, p);
        return p.getMainHandItem();
    }

    /** Hornillo encendible y alambique encima. */
    private static AlambiqueEntity montar(GameTestHelper h, String hornillo) {
        h.setBlock(ABAJO, Registro.bloque(hornillo));
        if (!hornillo.equals("hornillo_eterno")) h.getBlockEntity(ABAJO, HornilloEntity.class).setTheItem(new ItemStack(Items.COAL));
        h.setBlock(MEDIO, Registro.bloque("alambique"));
        return h.getBlockEntity(MEDIO, AlambiqueEntity.class);
    }

    /** Los primeros pasos: agua, hollin y plata en el alambique de Minecraft, solo con el fuego del hornillo. */
    @GameTest(maxTicks = 500)
    public static void primeraTinta(GameTestHelper h) {
        h.setBlock(ABAJO, Registro.bloque("hornillo_brasas")); // va al doble
        h.getBlockEntity(ABAJO, HornilloEntity.class).setTheItem(new ItemStack(Items.COAL));
        h.setBlock(MEDIO, Blocks.BREWING_STAND);
        var a = h.getBlockEntity(MEDIO, BrewingStandBlockEntity.class);
        for (int i = 0; i < 3; i++) {
            h.assertTrue(a.canPlaceItem(i, cosa("tintero_agua")), "el tintero cabe");
            a.setItem(i, cosa("tintero_agua"));
        }
        a.setItem(3, new ItemStack(Items.CHARCOAL));
        h.startSequence()
            .thenWaitUntil(() -> h.assertTrue(a.getItem(0).is(Registro.objeto("tinta_comun")) && a.getItem(3).isEmpty(), "tinta comun"))
            .thenExecute(() -> a.setItem(3, cosa("silberstamm")))
            .thenWaitUntil(() -> {
                for (int i = 0; i < 3; i++) {
                    ItemStack s = a.getItem(i);
                    h.assertTrue(s.is(Registro.objeto("tinta_silber")) && s.getMaxDamage() - s.getDamageValue() == 8, "ocho trazos de plata");
                }
            })
            .thenSucceed();
    }

    /** Un hornillo sin nada encima, o con algo que no se destila, no gasta combustible. */
    @GameTest(maxTicks = 60)
    public static void hornilloEspera(GameTestHelper h) {
        AlambiqueEntity a = montar(h, "hornillo");
        a.echarAgua(8);
        h.runAfterDelay(40, () -> {
            h.assertTrue(h.getBlockEntity(ABAJO, HornilloEntity.class).getTheItem().getCount() == 1, "no arde en vano");
            h.assertBlockProperty(ABAJO, HornilloBlock.LIT, false);
            h.succeed();
        });
    }

    /** Dieciseis de agua dan para dos troncos; el tercero se quema. */
    @GameTest(maxTicks = 200)
    public static void aguaJusta(GameTestHelper h) {
        AlambiqueEntity a = montar(h, "hornillo");
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        for (int i = 0; i < 2; i++) h.assertTrue(usar(h, p, MEDIO, cosa("tintero_agua")).is(Registro.objeto("tintero")), "vacia el tintero");
        h.assertBlockProperty(MEDIO, AlambiqueBlock.AGUA, 2);
        p.setItemInHand(InteractionHand.MAIN_HAND, cosa("silberstamm", 5));
        for (int i = 0; i < 3; i++) h.useBlock(MEDIO, p);
        h.assertTrue(p.getMainHandItem().getCount() == 2 && a.madera().getCount() == 3, "un tronco por clic");
        h.succeedWhen(() -> {
            h.assertTrue(a.madera().isEmpty() && a.agua() == 0, "todo gastado");
            h.assertTrue(a.liquido() == Liquido.SILBER && a.menge() == 16, "dos troncos de tinta y hay " + a.menge());
            h.assertItemEntityCountIs(Items.CHARCOAL, ARRIBA, 2, 1);
            h.killAllEntities();
        });
    }

    /** El embudo solo echa la madera que el agua admite, sola o caida desde arriba. */
    @GameTest(maxTicks = 300)
    public static void embudoMide(GameTestHelper h) {
        AlambiqueEntity a = montar(h, "hornillo_eterno");
        h.setBlock(ARRIBA, Registro.bloque("embudo"));
        EmbudoEntity e = h.getBlockEntity(ARRIBA, EmbudoEntity.class);
        a.echarAgua(20);
        e.setTheItem(cosa("silberstamm", 4));
        h.spawnItem(Registro.objeto("silberstamm"), 1.5F, 3.2F, 1.5F);
        e.tragar(h.getLevel()); // ya: en la prueba de al lado hay golems que recogen cosas
        h.assertTrue(!e.canPlaceItem(0, new ItemStack(Items.COAL)), "el basico solo quiere madera");
        h.runAfterDelay(200, () -> {
            h.assertTrue(a.menge() == 16 && a.agua() == 4 && a.madera().isEmpty(), "dos troncos justos y hay " + a.menge());
            h.assertTrue(e.getTheItem().getCount() == 3, "quedan tres y hay " + e.getTheItem().getCount());
            h.succeed();
        });
    }

    /** Cristal -> agua -> extractor -> alambique, sin tocar nada. */
    @GameTest(maxTicks = 300)
    public static void aguaSinFin(GameTestHelper h) {
        h.setBlock(new BlockPos(0, 0, 1), Registro.bloque("cristal_de_agua"));
        h.setBlock(new BlockPos(0, 2, 1), Registro.bloque("extractor"));
        h.setBlock(new BlockPos(1, 2, 1), Registro.bloque("alambique"));
        AlambiqueEntity a = h.getBlockEntity(new BlockPos(1, 2, 1), AlambiqueEntity.class);
        h.startSequence()
            .thenWaitUntil(() -> h.assertTrue(a.agua() >= 16, "llega el agua"))
            .thenIdle(25)
            .thenExecute(() -> {
                h.assertBlockPresent(Blocks.WATER, new BlockPos(0, 1, 1));
                h.useBlock(new BlockPos(0, 0, 1), h.makeMockPlayer(GameType.SURVIVAL));
                h.assertBlockPresent(Blocks.AIR, new BlockPos(0, 1, 1));
            })
            .thenSucceed();
    }

    /** El grifo cae al bote, y la bomba saca de un bote y empuja por la tuberia. */
    @GameTest(maxTicks = 300)
    public static void grifoYBomba(GameTestHelper h) {
        BlockPos grifo = new BlockPos(1, 1, 0), bote = grifo.below(), otro = new BlockPos(2, 0, 2), bomba = otro.above(), tanque = new BlockPos(1, 1, 2);
        AlambiqueEntity a = montar(h, "hornillo_eterno");
        a.echarAgua(16);
        a.meter(cosa("silberstamm"), false);
        h.setBlock(grifo, Registro.bloque("grifo").defaultBlockState().setValue(GrifoBlock.FACING, Direction.NORTH));
        h.setBlock(bote, Registro.bloque("tintenglas"));
        h.setBlock(otro, Registro.bloque("tintenglas"));
        h.getBlockEntity(otro, TintenglasEntity.class).sumar(Liquido.FEUER, 40);
        h.setBlock(tanque, Registro.bloque("deposito"));
        h.setBlock(bomba, Registro.bloque("bomba"));
        h.useBlock(grifo, h.makeMockPlayer(GameType.SURVIVAL));
        h.assertBlockProperty(grifo, GrifoBlock.ABIERTO, true);
        h.succeedWhen(() -> {
            comprobar(h, bote, Liquido.SILBER, 8);
            comprobar(h, tanque, Liquido.FEUER, 40);
            h.assertTrue(h.getBlockEntity(otro, TintenglasEntity.class).menge() == 0, "vacio");
        });
    }

    private static void comprobar(GameTestHelper h, BlockPos pos, Liquido l, int n) {
        TintenglasEntity g = h.getBlockEntity(pos, TintenglasEntity.class);
        h.assertTrue(g.liquido() == l && g.menge() == n, pos.toShortString() + ": " + g.liquido() + " " + g.menge());
    }

    @GameTest
    public static void grifoLlena(GameTestHelper h) {
        BlockPos grifo = new BlockPos(1, 1, 0);
        h.setBlock(MEDIO, Registro.bloque("tintenglas"));
        TintenglasEntity g = h.getBlockEntity(MEDIO, TintenglasEntity.class);
        h.setBlock(grifo, Registro.bloque("grifo"));
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        g.sumar(Liquido.SILBER, 9);
        ItemStack s = usar(h, p, grifo, cosa("tintero"));
        h.assertTrue(s.is(Registro.objeto("tinta_silber")) && s.getDamageValue() == 0 && g.menge() == 1, "tintero de plata");
        h.assertTrue(usar(h, p, grifo, cosa("tintero")).is(Registro.objeto("tintero")), "no llega");
        g.gastar(1);
        g.sumar(Liquido.WIND, 16);
        h.assertTrue(usar(h, p, grifo, cosa("tintero")).is(Registro.objeto("tintero")), "sin base de plata no se agarra");
        s.setDamageValue(5);
        s = usar(h, p, grifo, s);
        h.assertTrue(s.is(Registro.objeto("tinta_wind")) && s.getDamageValue() == 5, "adhiere y conserva el gasto");
        h.assertTrue(usar(h, p, grifo, cosa("tinta_feuer")).is(Registro.objeto("tinta_blitz")) && g.menge() == 0, "compuesto");
        g.sumar(Liquido.AGUA, 72);
        h.assertTrue(usar(h, p, grifo, new ItemStack(Items.BUCKET)).is(Items.WATER_BUCKET), "cubo");
        h.assertTrue(usar(h, p, grifo, cosa("tintero")).is(Registro.objeto("tintero_agua")) && g.menge() == 0, "tintero de agua");
        h.setBlock(MEDIO, Blocks.AIR);
        h.assertBlockPresent(Blocks.AIR, grifo); // sin recipiente se cae
        h.killAllEntities();
        h.succeed();
    }

    /** Cada inscripcion deja su pieza, y las que mejoran conservan lo que llevaba la anterior. */
    @GameTest
    public static void grabados(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        for (Inschrift i : Inschrift.values()) {
            h.setBlock(ABAJO, i == Inschrift.DEKANTER ? Registro.bloque("hornillo") : Blocks.STONE);
            h.setBlock(MEDIO, i.base.equals("cobre") ? Blocks.COPPER_BLOCK.asList().getFirst() : Registro.bloque(i.base));
            h.assertTrue(Inschrift.para(h.getBlockState(MEDIO)).contains(i), i + " se puede hacer sobre su base");
            h.assertTrue(Inschrift.deTrazo(h.getBlockState(MEDIO), i.trazo) == i, i + " se reconoce y no se confunde");
            h.assertTrue(Grabado.hacer(h.getLevel(), h.absolutePos(MEDIO), i, p), i + " sale");
            Block sale = Registro.bloque(i.id());
            if (i.cantidad == 0) h.assertBlockPresent(sale, MEDIO);
            else h.assertItemEntityCountIs(Registro.objeto(i.id()), MEDIO, 2, i.cantidad);
            h.killAllEntities();
        }
        h.setBlock(MEDIO, Blocks.AIR);
        AlambiqueEntity a = montar(h, "hornillo");
        a.echarAgua(8);
        h.assertTrue(Grabado.hacer(h.getLevel(), h.absolutePos(ABAJO), Inschrift.HORNILLO_BRASAS, p)
            && h.getBlockEntity(ABAJO, HornilloEntity.class).getTheItem().is(Items.COAL), "el hornillo conserva el carbon");
        a.meter(cosa("silberstamm"), false);
        h.assertTrue(Grabado.hacer(h.getLevel(), h.absolutePos(MEDIO), Inschrift.DEKANTER, p), "decantador");
        DekanterEntity d = h.getBlockEntity(ABAJO, DekanterEntity.class);
        h.assertTrue(d.getItem(DekanterEntity.HORNILLO).is(Items.COAL) && !d.getItem(DekanterEntity.EMBUDO).isEmpty(), "se lleva carbon y madera");
        h.setBlock(ARRIBA, Registro.bloque("tintenglas"));
        h.getBlockEntity(ARRIBA, TintenglasEntity.class).sumar(Liquido.ZEIT, 128);
        Grabado.hacer(h.getLevel(), h.absolutePos(ARRIBA), Inschrift.DEPOSITO, p);
        comprobar(h, ARRIBA, Liquido.ZEIT, 128);
        h.assertBlockProperty(ARRIBA, silbertinte.rohre.TintenglasBlock.NIVEL, 1);
        h.succeed();
    }

    @GameTest
    public static void llave(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.setBlock(MEDIO, Blocks.COPPER_BLOCK.asList().getFirst());
        usar(h, p, MEDIO, cosa("llave_magica"));
        h.assertBlockPresent(Blocks.AIR, MEDIO);
        h.assertItemEntityCountIs(Registro.objeto("kupferrohr"), MEDIO, 2, LlaveMagica.TUBERIAS);
        h.killAllEntities();
        h.setBlock(MEDIO, Registro.bloque("alambique"));
        usar(h, p, MEDIO, cosa("llave_magica"));
        h.assertBlockProperty(MEDIO, AlambiqueBlock.FACING, Direction.EAST);
        p.setShiftKeyDown(true);
        usar(h, p, MEDIO, cosa("llave_magica"));
        h.assertBlockPresent(Blocks.AIR, MEDIO);
        h.assertItemEntityCountIs(Registro.objeto("alambique"), MEDIO, 2, 1);
        h.killAllEntities();
        h.succeed();
    }

    /** Una sola clase de tinta cada vez, y no se pierde nada al guardar. */
    @GameTest
    public static void noMezcla(GameTestHelper h) {
        AlambiqueEntity a = montar(h, "hornillo");
        a.meter(cosa("silberstamm"), false);
        h.assertTrue(!a.meter(new ItemStack(Items.FEATHER), false), "una cosa cada vez");
        a.echarAgua(100);
        h.assertTrue(a.agua() == AlambiqueEntity.TOPE, "no pasa del tope");
        var registros = h.getLevel().registryAccess();
        var copia = (AlambiqueEntity) net.minecraft.world.level.block.entity.BlockEntity.loadStatic(a.getBlockPos(), a.getBlockState(), a.saveWithFullMetadata(registros), registros);
        h.assertTrue(copia.agua() == 64 && copia.madera().getCount() == 1, "se conserva");
        h.succeed();
    }
}
