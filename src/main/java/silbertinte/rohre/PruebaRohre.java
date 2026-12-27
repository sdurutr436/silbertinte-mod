package silbertinte.rohre;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.Silbertinte;
import silbertinte.struktur.Strukturen;

/** Las pruebas usan un bote como aparato (FUENTE): se une por la tapa y no recibe de si mismo. */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaRohre {
    private static final BlockPos FUENTE = new BlockPos(0, 1, 1), A = new BlockPos(1, 1, 1), B = new BlockPos(2, 1, 1);
    private static final BlockPos MEDIO = A.above();

    /** Fuente y botes A (cerca) y B (lejos) bajo una tuberia de tres tramos. */
    private static void fila(GameTestHelper h) {
        for (BlockPos p : List.of(FUENTE, A, B)) h.setBlock(p, Rohre.GLASBLOCK.get());
        for (BlockPos p : List.of(FUENTE, A, B)) h.setBlock(p.above(), Rohre.ROHR.get());
    }

    private static TintenglasEntity bote(GameTestHelper h, BlockPos p) { return h.getBlockEntity(p, TintenglasEntity.class); }

    private static int empujar(GameTestHelper h, Liquido e, int n) {
        return Rohrnetz.empujar(h.getLevel(), List.of(h.absolutePos(FUENTE)), e, n);
    }

    private static ItemStack objeto(String id) { return new ItemStack(Registro.objeto(id)); }

    private static ItemStack usar(GameTestHelper h, Player p, BlockPos pos, ItemStack s) {
        p.setItemInHand(InteractionHand.MAIN_HAND, s);
        h.useBlock(pos, p);
        return p.getItemInHand(InteractionHand.MAIN_HAND);
    }

    private static boolean tiene(TintenglasEntity g, Liquido e, int n) { return g.liquido() == e && g.menge() == n; }

    @GameTest
    public static void repartoPorOrden(GameTestHelper h) {
        fila(h);
        h.assertBlockProperty(A, TintenglasBlock.TUBO, true);
        h.assertBlockProperty(MEDIO, RohrBlock.LADOS.get(Direction.DOWN), true);
        h.assertTrue(empujar(h, Liquido.FEUER, 200) == 128, "solo abre un bote vacio cada vez");
        h.assertTrue(tiene(bote(h, A), Liquido.FEUER, 128) && bote(h, B).liquido() == null, "primero el cercano");
        h.assertBlockProperty(A, TintenglasBlock.NIVEL, 8);
        h.assertTrue(empujar(h, Liquido.FEUER, 16) == 16 && tiene(bote(h, B), Liquido.FEUER, 16), "lleno: pasa al siguiente");
        h.assertBlockProperty(B, TintenglasBlock.NIVEL, 1);
        h.assertBlockProperty(B, TintenglasBlock.ELEMENTO, Liquido.FEUER);
        h.assertTrue(bote(h, FUENTE).menge() == 0, "el aparato no se llena a si mismo");
        h.succeed();
    }

    @GameTest
    public static void sinMezclar(GameTestHelper h) {
        fila(h);
        bote(h, A).sumar(Liquido.WASSER, 10);
        h.assertTrue(empujar(h, Liquido.FEUER, 16) == 16, "va al vacio");
        h.assertTrue(tiene(bote(h, A), Liquido.WASSER, 10) && tiene(bote(h, B), Liquido.FEUER, 16), "no mezcla");
        h.assertTrue(empujar(h, Liquido.ERDE, 16) == 0, "sin sitio para un tercero");
        h.assertTrue(bote(h, A).sumar(Liquido.FEUER, 1) == 0, "un bote guarda un solo elemento");
        h.succeed();
    }

    @GameTest
    public static void etiquetaYCompuestos(GameTestHelper h) {
        fila(h);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(usar(h, p, B, new ItemStack(Items.PAPER)).getCount() == 1 && !bote(h, B).etikett(), "vacio y sin tinta no se etiqueta");
        p.setItemInHand(InteractionHand.OFF_HAND, objeto("tinta_blitz"));
        h.assertTrue(usar(h, p, B, new ItemStack(Items.PAPER)).isEmpty(), "gasta el papel");
        h.assertTrue(p.getOffhandItem().is(Registro.objeto("tinta_blitz")), "no gasta la tinta");
        h.assertTrue(bote(h, B).etikett() && bote(h, B).liquido() == Liquido.BLITZ, "reservado");
        h.assertBlockProperty(B, TintenglasBlock.ETIQUETA, true);
        h.assertTrue(empujar(h, Liquido.BLITZ, 8) == 8 && tiene(bote(h, B), Liquido.BLITZ, 8), "la etiqueta manda sobre la cercania");
        h.assertTrue(empujar(h, Liquido.ZEIT, 8) == 8 && tiene(bote(h, A), Liquido.ZEIT, 8), "compuesto al vacio sin etiqueta");
        // agachado y con las manos vacias se quita
        p.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
        p.setShiftKeyDown(true);
        usar(h, p, B, ItemStack.EMPTY);
        h.assertTrue(!bote(h, B).etikett() && tiene(bote(h, B), Liquido.BLITZ, 8), "se quita y conserva la tinta");
        h.assertTrue(p.getInventory().countItem(Items.PAPER) == 1, "devuelve el papel");
        h.succeed();
    }

    @GameTest
    public static void valvula(GameTestHelper h) {
        fila(h);
        h.setBlock(MEDIO, Rohre.VENTIL.get());
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 8, "abierta");
        usar(h, p, MEDIO, ItemStack.EMPTY);
        h.assertBlockProperty(MEDIO, RohrventilBlock.ABIERTO, false);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 0, "cerrada a mano");
        usar(h, p, MEDIO, ItemStack.EMPTY);
        h.setBlock(MEDIO.north(), Blocks.REDSTONE_BLOCK);
        h.assertBlockProperty(MEDIO, RohrventilBlock.ACTIVADO, true);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 0, "cerrada por redstone");
        h.setBlock(MEDIO.north(), Blocks.AIR);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 8, "abierta de nuevo");
        h.setBlock(MEDIO.north(), Blocks.REDSTONE_BLOCK);
        h.setBlock(MEDIO, Blocks.AIR);
        h.setBlock(MEDIO, Rohre.VENTIL.get());
        h.assertBlockProperty(MEDIO, RohrventilBlock.ACTIVADO, true); // puesta junto a una senal
        h.succeed();
    }

    @GameTest
    public static void filtro(GameTestHelper h) {
        fila(h);
        h.setBlock(MEDIO, Rohre.FILTRO.get());
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(empujar(h, Liquido.WASSER, 8) == 8, "sin ajustar pasa todo");
        ItemStack esquirla = usar(h, p, MEDIO, objeto("splitter_feuer"));
        h.assertTrue(esquirla.getCount() == 1, "la esquirla no se gasta");
        h.assertBlockProperty(MEDIO, RohrfilterBlock.ELEMENTO, Liquido.FEUER);
        h.assertTrue(empujar(h, Liquido.WASSER, 8) == 0 && empujar(h, Liquido.FEUER, 8) == 8, "solo fuego");
        ItemStack tinta = usar(h, p, MEDIO, objeto("tinta_frost"));
        h.assertTrue(tinta.is(Registro.objeto("tinta_frost")) && tinta.getDamageValue() == 0, "la tinta no se gasta");
        h.assertBlockProperty(MEDIO, RohrfilterBlock.ELEMENTO, Liquido.FROST);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 0, "ahora solo hielo");
        p.setShiftKeyDown(true);
        usar(h, p, MEDIO, ItemStack.EMPTY);
        h.assertBlockProperty(MEDIO, RohrfilterBlock.PUESTO, false);
        h.assertTrue(empujar(h, Liquido.FEUER, 8) == 8, "borrado");
        h.succeed();
    }

    @GameTest
    public static void bucle(GameTestHelper h) {
        h.setBlock(FUENTE, Rohre.GLASBLOCK.get());
        h.setBlock(A, Rohre.GLASBLOCK.get());
        for (int x = 0; x < 3; x++)
            for (int z = 0; z < 3; z++)
                for (int y = 2; y < 4; y++) h.setBlock(new BlockPos(x, y, z), Rohre.ROHR.get());
        h.assertTrue(empujar(h, Liquido.LICHT, 8) == 8 && tiene(bote(h, A), Liquido.LICHT, 8), "una vez y sin colgarse");
        h.succeed();
    }

    @GameTest
    public static void redesSeparadas(GameTestHelper h) {
        BlockPos lejos = new BlockPos(2, 1, 2);
        h.setBlock(new BlockPos(0, 1, 0), Rohre.GLASBLOCK.get());
        h.setBlock(lejos, Rohre.GLASBLOCK.get());
        for (int x = 0; x < 3; x++) {
            if (x < 2) h.setBlock(new BlockPos(x, 2, 0), Rohre.ROHR.get());
            h.setBlock(new BlockPos(x, 2, 2), Rohre.ROHR.get());
        }
        BlockPos origen = h.absolutePos(new BlockPos(0, 1, 0));
        h.assertTrue(Rohrnetz.empujar(h.getLevel(), List.of(origen), Liquido.FEUER, 8) == 0, "no salta a la otra red");
        h.assertTrue(bote(h, lejos).menge() == 0, "intacto");
        h.succeed();
    }

    @GameTest
    public static void romperYRecolocar(GameTestHelper h) {
        h.setBlock(A.below(), Blocks.STONE);
        h.setBlock(A, Rohre.GLASBLOCK.get());
        bote(h, A).sumar(Liquido.LEBEN, 70);
        bote(h, A).etiquetar(Liquido.LEBEN);
        h.getLevel().destroyBlock(h.absolutePos(A), true);
        var zona = new AABB(h.absolutePos(A)).inflate(2);
        ItemEntity suelto = h.getLevel().getEntitiesOfClass(ItemEntity.class, zona).getFirst();
        ItemStack objeto = suelto.getItem().copy();
        suelto.discard();
        h.assertTrue(objeto.get(Rohre.GLAS.get()) != null && objeto.get(Rohre.GLAS.get()).menge() == 70, "el objeto conserva");
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        p.setItemInHand(InteractionHand.MAIN_HAND, objeto);
        BlockPos suelo = h.absolutePos(A.below());
        h.useBlock(A.below(), p, new BlockHitResult(Vec3.atCenterOf(suelo).add(0, .5, 0), Direction.UP, suelo, false));
        h.assertTrue(tiene(bote(h, A), Liquido.LEBEN, 70) && bote(h, A).etikett(), "recolocado");
        h.assertBlockProperty(A, TintenglasBlock.NIVEL, 5);
        h.assertBlockProperty(A, TintenglasBlock.ETIQUETA, true);
        h.assertBlockProperty(A, TintenglasBlock.ELEMENTO, Liquido.LEBEN);
        h.succeed();
    }

    /** El bote no se vacia a mano: hace falta un grifo. Agua si se le puede echar. */
    @GameTest
    public static void soloConGrifo(GameTestHelper h) {
        h.setBlock(A, Rohre.GLASBLOCK.get());
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        TintenglasEntity g = bote(h, A);
        g.sumar(Liquido.SILBER, 16);
        h.assertTrue(usar(h, p, A, objeto("tintero")).is(Registro.objeto("tintero")) && g.menge() == 16, "sin grifo no sale");
        h.assertTrue(usar(h, p, A, new ItemStack(Items.WATER_BUCKET)).is(Items.WATER_BUCKET), "no mezcla agua y tinta");
        g.gastar(16);
        h.assertTrue(usar(h, p, A, new ItemStack(Items.WATER_BUCKET)).is(Items.BUCKET) && tiene(g, Liquido.AGUA, 64), "un cubo son 64");
        h.assertTrue(usar(h, p, A, objeto("tintero_agua")).is(Registro.objeto("tintero")) && tiene(g, Liquido.AGUA, 72), "un tintero son 8");
        h.succeed();
    }

    /** El deposito traga por cualquier cara, sin tuberia de por medio, y guarda ocho veces mas. */
    @GameTest
    public static void deposito(GameTestHelper h) {
        h.setBlock(A, Rohre.DEPOSITO.get());
        TintenglasEntity g = bote(h, A);
        h.assertTrue(g.sumar(Liquido.AGUA, 2000) == 1024, "caben 1024");
        h.assertBlockProperty(A, TintenglasBlock.NIVEL, 8);
        g.gastar(1000);
        h.assertBlockProperty(A, TintenglasBlock.NIVEL, 1);
        h.succeed();
    }

    @GameTest
    public static void guardarYComparador(GameTestHelper h) {
        h.setBlock(A, Rohre.GLASBLOCK.get());
        TintenglasEntity g = bote(h, A);
        var pos = h.absolutePos(A);
        h.assertTrue(h.getBlockState(A).getAnalogOutputSignal(h.getLevel(), pos, Direction.NORTH) == 0, "vacio");
        g.sumar(Liquido.ZEIT, 128);
        h.assertTrue(h.getBlockState(A).getAnalogOutputSignal(h.getLevel(), pos, Direction.NORTH) == 15, "lleno");
        var registros = h.getLevel().registryAccess();
        var copia = (TintenglasEntity) BlockEntity.loadStatic(g.getBlockPos(), g.getBlockState(), g.saveWithFullMetadata(registros), registros);
        h.assertTrue(tiene(copia, Liquido.ZEIT, 128), "se conserva");
        h.succeed();
    }

    @GameTest(maxTicks = 100)
    public static void mondkolben(GameTestHelper h) {
        var capas = Strukturen.patron("mondkolben");
        for (int y = 0; y < 3; y++)
            for (int z = 0; z < 3; z++)
                for (int x = 0; x < 3; x++) h.setBlock(new BlockPos(x, y, z), capas.get(y).get(z).get(x));
        // tuberia puesta antes de despertar, en la toma de un lado; la de arriba no es toma
        BlockPos toma = new BlockPos(3, 0, 1), sobre = new BlockPos(1, 3, 1), bote = new BlockPos(4, 0, 1);
        h.setBlock(sobre, Rohre.ROHR.get());
        h.setBlock(toma, Rohre.ROHR.get());
        h.setBlock(toma.above(), Rohre.ROHR.get());
        h.setBlock(bote, Rohre.GLASBLOCK.get());
        h.setBlock(bote.above(), Rohre.ROHR.get());
        h.assertBlockProperty(toma, RohrBlock.LADOS.get(Direction.WEST), false);
        BlockPos centro = new BlockPos(1, 1, 1);
        h.assertTrue(Strukturen.activar(h.getLevel(), h.absolutePos(centro)), "se activa");
        h.assertBlockProperty(toma, RohrBlock.LADOS.get(Direction.WEST), true);
        h.assertBlockProperty(sobre, RohrBlock.LADOS.get(Direction.DOWN), false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        bote(h, bote).sumar(Liquido.FEUER, 115); // solo le caben 13
        for (int i = 0; i < 5; i++) usar(h, p, centro, new ItemStack(Items.COAL)); // 20 de fuego
        h.runAfterDelay(70, () -> {
            h.assertTrue(tiene(bote(h, bote), Liquido.FEUER, 128), "llega fuego hasta llenar");
            var matraz = h.getBlockEntity(centro, BlockEntity.class).saveCustomOnly(h.getLevel().registryAccess());
            int queda = matraz.getCompoundOrEmpty("essenz").getIntOr("feuer", 0);
            h.assertTrue(queda == 7, "descuenta justo lo entregado: " + queda);
            h.getLevel().destroyBlock(h.absolutePos(new BlockPos(0, 0, 0)), false);
            h.assertBlockProperty(toma, RohrBlock.LADOS.get(Direction.WEST), false);
            h.succeed();
        });
    }
}
