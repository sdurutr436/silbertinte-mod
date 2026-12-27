package silbertinte.alchemie;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Essenz;
import silbertinte.Registro;
import silbertinte.Silbertinte;
import silbertinte.rohre.RohrfilterBlock;
import silbertinte.rohre.RohrventilBlock;
import silbertinte.rohre.TintenglasEntity;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaAlchemie {
    private static final BlockPos POS = new BlockPos(1, 1, 1), ARRIBA = POS.above(), DEBAJO = POS.below();
    private static final int EMBUDO = DekanterEntity.EMBUDO, HORNILLO = DekanterEntity.HORNILLO;

    private static DekanterEntity montar(GameTestHelper h, boolean carbon) {
        BlockState estado = Alchemie.DEKANTER.get().defaultBlockState();
        h.setBlock(DEBAJO, Blocks.AIR);
        h.setBlock(POS, estado);
        h.setBlock(ARRIBA, estado.setValue(Dekanter.HALF, DoubleBlockHalf.UPPER));
        DekanterEntity d = h.getBlockEntity(POS, DekanterEntity.class);
        if (carbon) d.setItem(HORNILLO, new ItemStack(Items.COAL));
        return d;
    }

    private static ItemStack usar(GameTestHelper h, Player p, ItemStack s, BlockPos mitad) {
        p.setItemInHand(InteractionHand.MAIN_HAND, s);
        h.useBlock(mitad, p);
        return p.getItemInHand(InteractionHand.MAIN_HAND);
    }

    private static ItemStack objeto(String id) { return new ItemStack(Registro.objeto(id)); }

    private static void tolva(GameTestHelper h, BlockPos pos, Direction hacia, ItemStack dentro) {
        h.setBlock(pos, Blocks.HOPPER.defaultBlockState().setValue(HopperBlock.FACING, hacia));
        h.getBlockEntity(pos, HopperBlockEntity.class).setItem(0, dentro);
    }

    @GameTest(maxTicks = 80)
    public static void decantarTronco(GameTestHelper h) {
        DekanterEntity d = montar(h, true);
        ItemStack tronco = objeto("silberstamm");
        if (tronco.isEmpty()) { // sin el modulo welt: se suma directo
            d.essenz.sumar(Element.SILBER, DekanterEntity.TRONCO);
            h.assertTrue(!DekanterEntity.destilable(ItemStack.EMPTY), "la mano vacia no es tronco");
            h.succeed();
            return;
        }
        d.setItem(EMBUDO, tronco);
        h.succeedWhen(() -> h.assertTrue(d.essenz.cantidad(Element.SILBER) == DekanterEntity.TRONCO, "tinta del tronco"));
    }

    @GameTest(maxTicks = 80)
    public static void destilaConSuCombustible(GameTestHelper h) {
        DekanterEntity d = montar(h, true);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(usar(h, p, new ItemStack(Items.FEATHER), ARRIBA).isEmpty(), "la pluma entra");
        h.succeedWhen(() -> {
            h.assertTrue(d.essenz.cantidad(Element.WIND) == 2 && d.getItem(EMBUDO).isEmpty(), "pluma da 2 de viento");
            h.assertTrue(d.getItem(HORNILLO).isEmpty(), "gasta un carbon");
            h.assertBlockProperty(POS, Dekanter.LIT, true);
            h.assertBlockProperty(POS, Dekanter.NIVEL, 1);
            h.assertBlockProperty(POS, Dekanter.FARBE, Element.WIND);
        });
    }

    @GameTest(maxTicks = 80)
    public static void sinCombustible(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        d.setItem(EMBUDO, new ItemStack(Items.COAL));
        h.setBlock(DEBAJO, Blocks.MAGMA_BLOCK); // el calor de fuera ya no vale
        h.runAfterDelay(50, () -> {
            h.assertTrue(d.essenz.cantidad(Element.FEUER) == 0 && d.getItem(EMBUDO).getCount() == 1, "sin combustible no destila");
            h.assertBlockProperty(POS, Dekanter.LIT, false);
            h.succeed();
        });
    }

    @GameTest(maxTicks = 80)
    public static void noGastaSinTrabajo(GameTestHelper h) {
        DekanterEntity d = montar(h, true);
        h.runAfterDelay(25, () -> {
            h.assertTrue(d.getItem(HORNILLO).getCount() == 1 && !d.encendido(), "sin nada que destilar no enciende");
            d.essenz.sumar(Element.FEUER, 64);
            d.setItem(EMBUDO, new ItemStack(Items.COAL));
        });
        h.runAfterDelay(55, () -> {
            h.assertTrue(d.getItem(HORNILLO).getCount() == 1 && !d.encendido(), "si no cabe no enciende");
            h.succeed();
        });
    }

    @GameTest(maxTicks = 80)
    public static void cuboDeLava(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(usar(h, p, new ItemStack(Items.LAVA_BUCKET), ARRIBA).isEmpty(), "el cubo va al hornillo aunque se use arriba");
        h.assertTrue(d.getItem(HORNILLO).is(Items.LAVA_BUCKET), "en el hornillo");
        tolva(h, DEBAJO, Direction.DOWN, ItemStack.EMPTY);
        d.setItem(EMBUDO, new ItemStack(Items.FEATHER));
        h.succeedWhen(() -> {
            h.assertTrue(d.essenz.cantidad(Element.WIND) == 2 && d.getItem(HORNILLO).isEmpty(), "arde y la tolva saca el cubo");
            h.assertTrue(h.getBlockEntity(DEBAJO, HopperBlockEntity.class).getItem(0).is(Items.BUCKET), "cubo vacio");
        });
    }

    @GameTest
    public static void carbonArribaYAbajo(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        usar(h, p, new ItemStack(Items.COAL, 2), ARRIBA);
        usar(h, p, new ItemStack(Items.COAL, 3), POS);
        h.assertTrue(d.getItem(EMBUDO).getCount() == 2 && d.getItem(HORNILLO).getCount() == 3, "cada carbon en su sitio");
        usar(h, p, new ItemStack(Items.STICK), ARRIBA);
        h.assertTrue(p.getMainHandItem().is(Items.STICK), "con carbon en el hornillo no entra el palo");
        h.assertTrue(usar(h, p, new ItemStack(Items.FEATHER), POS).is(Items.FEATHER), "el embudo estaba ocupado");
        p.setShiftKeyDown(true);
        usar(h, p, ItemStack.EMPTY, POS);
        h.assertTrue(d.getItem(EMBUDO).isEmpty() && d.getItem(HORNILLO).getCount() == 3, "primero sale lo del embudo");
        p.getInventory().clearContent();
        usar(h, p, ItemStack.EMPTY, POS);
        h.assertTrue(d.getItem(HORNILLO).isEmpty(), "luego el combustible");
        h.succeed();
    }

    @GameTest
    public static void llenarAdherirYMezclar(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        ItemStack s = usar(h, p, objeto("tintero"), POS);
        h.assertTrue(s.is(Registro.objeto("tintero")), "sin base no se llena");
        d.essenz.sumar(Element.SILBER, 8);
        d.essenz.sumar(Element.WIND, 9);
        d.essenz.sumar(Element.FEUER, 8);
        s = usar(h, p, s, ARRIBA);
        h.assertTrue(s.is(Registro.objeto("tinta_silber")) && s.getDamageValue() == 0, "tintero lleno");
        s.setDamageValue(5);
        s = usar(h, p, s, POS);
        h.assertTrue(s.is(Registro.objeto("tinta_wind")) && s.getDamageValue() == 5, "adhiere wind y conserva el gasto");
        s = usar(h, p, s, POS);
        h.assertTrue(s.is(Registro.objeto("tinta_blitz")), "compuesto blitz");
        h.assertTrue(usar(h, p, s, POS).is(Registro.objeto("tinta_blitz")), "un compuesto no cambia");
        h.assertBlockProperty(POS, Dekanter.NIVEL, 1);
        h.succeed();
    }

    @GameTest
    public static void nivelYColor(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        int[][] casos = {{1, 1}, {20, 1}, {1, 2}, {20, 2}, {1, 3}};
        h.assertBlockProperty(POS, Dekanter.NIVEL, 0);
        for (int[] c : casos) {
            d.essenz.sumar(Element.SILBER, c[0]);
            d.cambiado();
            h.assertBlockProperty(POS, Dekanter.NIVEL, c[1]);
        }
        h.assertBlockProperty(POS, Dekanter.FARBE, Element.SILBER);
        d.essenz.sumar(Element.ERDE, 2);
        d.cambiado();
        h.assertBlockProperty(POS, Dekanter.FARBE, Element.ERDE);
        h.succeed();
    }

    @GameTest
    public static void valvula(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        d.essenz.sumar(Element.SILBER, 8);
        d.essenz.sumar(Element.FEUER, 24);
        d.essenz.sumar(Element.WIND, 8);
        d.cambiado();
        girar(h, p, d, Element.SILBER);
        girar(h, p, d, Element.FEUER);
        girar(h, p, d, Element.WIND);
        h.assertBlockProperty(POS, Dekanter.FARBE, Element.WIND);
        var registros = h.getLevel().registryAccess();
        var copia = (DekanterEntity) BlockEntity.loadStatic(d.getBlockPos(), d.getBlockState(), d.saveWithFullMetadata(registros), registros);
        h.assertTrue(copia.valvula() == Element.WIND, "la valvula se guarda");
        ItemStack s = usar(h, p, objeto("tinta_silber"), POS);
        h.assertTrue(s.is(Registro.objeto("tinta_wind")), "sale el elegido, no el mas abundante");
        h.assertTrue(d.valvula() == Element.WIND, "agotado, la valvula no se mueve sola");
        h.assertTrue(usar(h, p, objeto("tinta_silber"), POS).is(Registro.objeto("tinta_silber")), "agotado, no sale otro");
        girar(h, p, d, null);
        h.assertBlockProperty(POS, Dekanter.FARBE, Element.FEUER);
        girar(h, p, d, Element.SILBER);
        girar(h, p, d, Element.FEUER);
        girar(h, p, d, null);
        h.succeed();
    }

    private static void girar(GameTestHelper h, Player p, DekanterEntity d, Element esperado) {
        usar(h, p, ItemStack.EMPTY, ARRIBA);
        h.assertTrue(d.valvula() == esperado, "la valvula queda en " + esperado + " y esta en " + d.valvula());
    }

    @GameTest
    public static void adherirCompuesto(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        d.essenz.sumar(Element.FEUER, 8);
        d.essenz.sumar(Element.WIND, 10);
        girar(h, p, d, Element.FEUER);
        girar(h, p, d, Element.WIND);
        girar(h, p, d, Element.BLITZ);
        h.assertBlockProperty(POS, Dekanter.FARBE, Element.BLITZ);
        h.assertTrue(usar(h, p, objeto("tinta_silber"), POS).is(Registro.objeto("tinta_blitz")), "8 y 8 dan el compuesto");
        h.assertTrue(d.essenz.cantidad(Element.FEUER) == 0 && d.essenz.cantidad(Element.WIND) == 2 && d.valvula() == Element.BLITZ, "gasta de los dos");
        h.succeed();
    }

    @GameTest
    public static void repartePorTuberias(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        d.essenz.sumar(Element.SILBER, 10);
        d.essenz.sumar(Element.FEUER, 20);
        d.essenz.sumar(Element.WIND, 9);
        h.assertTrue(d.repartir((e, n) -> 0) == 0 && d.essenz.cantidad(Element.SILBER) == 10
            && d.essenz.cantidad(Element.FEUER) == 20, "si nadie acepta no se pierde nada");
        List<Element> orden = new ArrayList<>();
        for (int i = 0; i < 3; i++) d.repartir((e, n) -> { orden.add(e); return n; });
        h.assertTrue(orden.equals(List.of(Element.SILBER, Element.FEUER, Element.WIND)), "un elemento tras otro: " + orden);
        for (int i = 0; i < 20; i++) d.repartir((e, n) -> n);
        h.assertTrue(d.essenz.guardar().values().stream().allMatch(n -> n == 0), "automatico reparte todo");

        d.essenz.sumar(Element.FEUER, 20);
        d.essenz.sumar(Element.WIND, 5);
        d.girar();
        d.repartir((e, n) -> 3);
        h.assertTrue(d.essenz.cantidad(Element.FEUER) == 17 && d.essenz.cantidad(Element.WIND) == 5, "elegido, solo ese");
        d.girar();
        d.girar();
        h.assertTrue(d.valvula() == Element.BLITZ, "hay blitz");
        d.repartir((e, n) -> e == Element.BLITZ && n == 5 ? 2 : 0);
        h.assertTrue(d.essenz.cantidad(Element.FEUER) == 15 && d.essenz.cantidad(Element.WIND) == 3, "compuesto descuenta de los dos");
        d.repartir((e, n) -> n);
        h.assertTrue(d.essenz.cantidad(Element.WIND) == 0 && d.essenz.cantidad(Element.FEUER) == 12, "compuesto hasta agotar una parte");
        h.assertTrue(d.repartir((e, n) -> n) == 0 && d.essenz.cantidad(Element.FEUER) == 12, "agotado, no suelta la parte que sobra");
        h.succeed();
    }

    @GameTest
    public static void bocasDeTuberia(GameTestHelper h) {
        montar(h, false);
        for (BlockPos mitad : List.of(POS, ARRIBA)) {
            BlockState s = h.getBlockState(mitad);
            for (Direction cara : Direction.values())
                h.assertTrue(Alchemie.DEKANTER.get().conecta(h.getLevel(), h.absolutePos(mitad), s, cara)
                    == (cara.getAxis().isHorizontal() && cara != s.getValue(Dekanter.FACING)), "boca " + cara);
        }
        h.succeed();
    }

    @GameTest
    public static void guardaAlRecargar(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        d.essenz.sumar(Element.LICHT, 7);
        d.setItem(EMBUDO, new ItemStack(Items.COAL, 3));
        d.setItem(HORNILLO, new ItemStack(Items.STICK, 2));
        var registros = h.getLevel().registryAccess();
        var copia = (DekanterEntity) BlockEntity.loadStatic(d.getBlockPos(), d.getBlockState(), d.saveWithFullMetadata(registros), registros);
        h.assertTrue(copia.essenz.cantidad(Element.LICHT) == 7 && copia.getItem(EMBUDO).getCount() == 3
            && copia.getItem(HORNILLO).getCount() == 2, "se conserva");
        h.succeed();
    }

    @GameTest(maxTicks = 100)
    public static void tolvaArribaYAlLado(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        tolva(h, ARRIBA.above(), Direction.DOWN, new ItemStack(Items.FEATHER));
        tolva(h, POS.east(), Direction.WEST, new ItemStack(Items.COAL));
        h.succeedWhen(() -> h.assertTrue(d.essenz.cantidad(Element.WIND) == 2, "las tolvas alimentan embudo y hornillo"));
    }

    @GameTest(maxTicks = 60)
    public static void tolvaAlLadoDeArriba(GameTestHelper h) {
        DekanterEntity d = montar(h, false);
        tolva(h, ARRIBA.east(), Direction.WEST, new ItemStack(Items.COAL));
        h.succeedWhen(() -> h.assertTrue(d.getItem(EMBUDO).is(Items.COAL) && d.getItem(HORNILLO).isEmpty(), "arriba todo va al embudo"));
    }

    private static void romper(GameTestHelper h, BlockPos mitad, GameType modo, int alambiques) {
        DekanterEntity d = montar(h, false);
        d.setItem(EMBUDO, new ItemStack(Items.FEATHER, 2));
        d.setItem(HORNILLO, new ItemStack(Items.STICK, 3));
        ServerPlayer p = (ServerPlayer) h.makeMockServerPlayer(modo);
        p.gameMode.destroyBlock(h.absolutePos(mitad));
        h.assertBlockPresent(Blocks.AIR, POS);
        h.assertBlockPresent(Blocks.AIR, ARRIBA);
        h.assertItemEntityCountIs(Registro.objeto("dekanter"), POS, 2, alambiques);
        h.assertItemEntityCountIs(Items.FEATHER, POS, 2, 2);
        h.assertItemEntityCountIs(Items.STICK, POS, 2, 3);
        h.killAllEntities();
        h.succeed();
    }

    @GameTest public static void romperAbajo(GameTestHelper h) { romper(h, POS, GameType.SURVIVAL, 1); }
    @GameTest public static void romperArriba(GameTestHelper h) { romper(h, ARRIBA, GameType.SURVIVAL, 1); }
    @GameTest public static void romperAbajoCreativo(GameTestHelper h) { romper(h, POS, GameType.CREATIVE, 0); }
    @GameTest public static void romperArribaCreativo(GameTestHelper h) { romper(h, ARRIBA, GameType.CREATIVE, 0); }

    @GameTest
    public static void colocarNecesitaHueco(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.setBlock(DEBAJO, Blocks.STONE);
        h.setBlock(ARRIBA, Blocks.STONE);
        ItemStack s = objeto("dekanter");
        p.setItemInHand(InteractionHand.MAIN_HAND, s);
        h.placeAt(p, s, DEBAJO, Direction.UP);
        h.assertBlockPresent(Blocks.AIR, POS);
        h.setBlock(ARRIBA, Blocks.AIR);
        h.placeAt(p, s, DEBAJO, Direction.UP);
        h.assertBlockProperty(POS, Dekanter.HALF, DoubleBlockHalf.LOWER);
        h.assertBlockProperty(ARRIBA, Dekanter.HALF, DoubleBlockHalf.UPPER);
        h.assertBlockProperty(POS, Dekanter.FACING, p.getDirection().getOpposite());
        h.assertTrue(h.getBlockState(ARRIBA).getPistonPushReaction() == PushReaction.IMMOVEABLE, "los pistones no lo parten");
        h.succeed();
    }

    @GameTest(maxTicks = 400)
    public static void llenaBotesPorTuberias(GameTestHelper h) {
        BlockPos alambique = new BlockPos(0, 0, 0), valvula = new BlockPos(1, 1, 0), filtro = new BlockPos(2, 1, 0);
        BlockPos a = filtro.below(), b = new BlockPos(1, 0, 2), c = new BlockPos(2, 0, 2);
        BlockState estado = Alchemie.DEKANTER.get().defaultBlockState();
        h.setBlock(alambique, estado);
        h.setBlock(alambique.above(), estado.setValue(Dekanter.HALF, DoubleBlockHalf.UPPER));
        for (BlockPos p : List.of(a, b, c)) h.setBlock(p, Registro.bloque("tintenglas"));
        h.setBlock(valvula, Registro.bloque("rohrventil").defaultBlockState().setValue(RohrventilBlock.ABIERTO, false));
        h.setBlock(filtro, Registro.bloque("rohrfilter").defaultBlockState()
            .setValue(RohrfilterBlock.PUESTO, true).setValue(RohrfilterBlock.ELEMENTO, silbertinte.Liquido.WIND));
        for (BlockPos p : List.of(new BlockPos(1, 1, 1), b.above(), c.above())) h.setBlock(p, Registro.bloque("kupferrohr"));
        DekanterEntity d = h.getBlockEntity(alambique, DekanterEntity.class);
        d.setItem(HORNILLO, new ItemStack(Items.COAL));
        d.setItem(EMBUDO, new ItemStack(Items.COAL, 3));
        h.startSequence()
            .thenIdle(90)
            .thenExecute(() -> {
                h.assertTrue(d.essenz.cantidad(Element.FEUER) == 6, "destila con la valvula cerrada");
                for (BlockPos p : List.of(a, b, c)) comprobar(h, p, null, 0);
                h.useBlock(valvula, h.makeMockPlayer(GameType.SURVIVAL));
                h.assertBlockProperty(valvula, RohrventilBlock.ABIERTO, true);
            })
            .thenIdle(25)
            .thenExecute(() -> {
                comprobar(h, b, Element.FEUER, 6);
                comprobar(h, a, null, 0);
                h.assertTrue(d.essenz.cantidad(Element.FEUER) == 0, "descuenta lo repartido");
                d.setItem(EMBUDO, new ItemStack(Items.FEATHER, 3));
            })
            .thenIdle(100)
            .thenExecute(() -> {
                comprobar(h, a, Element.WIND, 6);
                comprobar(h, b, Element.FEUER, 6);
                comprobar(h, c, null, 0);
                h.assertTrue(d.essenz.guardar().values().stream().allMatch(n -> n == 0), "no queda nada ni sobra nada");
            })
            .thenSucceed();
    }

    private static void comprobar(GameTestHelper h, BlockPos bote, Element e, int n) {
        TintenglasEntity g = h.getBlockEntity(bote, TintenglasEntity.class);
        h.assertTrue(g.liquido() == (e == null ? null : silbertinte.Liquido.de(e)) && g.menge() == n, "bote " + bote.toShortString() + ": " + g.liquido() + " " + g.menge());
    }

    @GameTest
    public static void esenciasYCristales(GameTestHelper h) {
        for (Element e : Element.values()) {
            if (!e.primario()) continue;
            String n = e.getSerializedName();
            h.assertTrue(Essenz.de(objeto("splitter_" + n)).contains(e), "esquirla " + n);
            h.assertTrue(Essenz.de(objeto("kristall_" + n)).contains(e), "cristal " + n);
        }
        h.setBlock(DEBAJO, Blocks.STONE);
        h.setBlock(POS, Registro.bloque("kristall_feuer"));
        h.getLevel().destroyBlock(h.absolutePos(POS), true);
        h.assertItemEntityPresent(Registro.objeto("splitter_feuer"), POS, 2);
        h.setBlock(DEBAJO, Blocks.GRANITE);
        BlockPos roca = h.absolutePos(DEBAJO);
        var puesto = Registro.bloque("kristall_erde").getStateForPlacement(new BlockPlaceContext(h.getLevel(), null, InteractionHand.MAIN_HAND,
            new ItemStack(Registro.objeto("kristall_erde")), new BlockHitResult(Vec3.atCenterOf(roca), Direction.UP, roca, false)));
        h.assertTrue(puesto != null && puesto.getValue(Kristall.ROCA) == Kristall.Roca.GRANITE, "sobre granito: " + puesto);
        h.succeed();
    }
}
