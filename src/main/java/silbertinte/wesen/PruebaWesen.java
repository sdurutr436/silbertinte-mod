package silbertinte.wesen;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaWesen {
    private static final BlockPos CENTRO = new BlockPos(12, 4, 12);

    private static Klecksling bicho(GameTestHelper h, Element e, boolean quieto) {
        Klecksling k = quieto ? h.spawnWithNoFreeWill(Wesen.KLECKSLING.get(), CENTRO) : h.spawn(Wesen.KLECKSLING.get(), CENTRO);
        k.setElement(e);
        return k;
    }

    private static ItemStack sello(Siegel s, Element e, Rand... marcas) {
        ItemStack p = new ItemStack(Registro.objeto("siegelpapier"));
        p.set(Registro.SIEGEL.get(), s);
        p.set(Registro.ELEMENTO.get(), e);
        if (marcas.length > 0) p.set(Registro.RAND.get(), List.of(marcas));
        return p;
    }

    private static List<ItemStack> suelo(GameTestHelper h) {
        return h.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(h.absolutePos(CENTRO)).inflate(6)).stream().map(ItemEntity::getItem).toList();
    }

    private static void dar(Klecksling k, Player p, ItemStack s) {
        p.setItemInHand(InteractionHand.MAIN_HAND, s);
        k.mobInteract(p, InteractionHand.MAIN_HAND);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void kleckslingCopia(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        Klecksling k = bicho(h, Element.BLITZ, true);
        k.comer(h.getLevel(), new ItemStack(Items.PAPER)); // sin sello, solo se lo come
        h.assertTrue(suelo(h).isEmpty() && k.siegel() == null, "sin sello no copia");
        ItemStack hoja = new ItemStack(Items.PAPER, 2);
        dar(k, p, hoja);
        h.assertTrue(hoja.getCount() == 2, "lleno no come mas papel en blanco");
        ItemStack pfeil = sello(Siegel.PFEIL, Element.FEUER, Rand.STARK);
        dar(k, p, pfeil);
        h.assertTrue(pfeil.isEmpty() && k.siegel() == Siegel.PFEIL, "lo escrito se lo traga siempre");
        k.comer(h.getLevel(), hoja);
        ItemStack copia = suelo(h).getFirst();
        h.assertTrue(hoja.getCount() == 1 && copia.get(Registro.SIEGEL.get()) == Siegel.PFEIL && copia.get(Registro.ELEMENTO.get()) == Element.BLITZ
            && copia.get(Registro.RAND.get()).equals(List.of(Rand.STARK)), "copia con su tinta y las mismas marcas: " + copia);
        h.assertTrue(copia.getDamageValue() == copia.getMaxDamage() - 1, "para un solo uso");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void kleckslingCria(GameTestHelper h) {
        Klecksling a = bicho(h, Element.FEUER, true), b = bicho(h, Element.WIND, true);
        h.assertTrue(((Klecksling) a.getBreedOffspring(h.getLevel(), b)).element() == Element.BLITZ, "fuego y viento crian rayo");
        b.setElement(Element.WASSER);
        for (int i = 0; i < 20; i++) {
            Element e = ((Klecksling) a.getBreedOffspring(h.getLevel(), b)).element();
            h.assertTrue(e == Element.FEUER || e == Element.WASSER, "si no combinan, sale a uno de los dos: " + e);
        }
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(a.isFood(new ItemStack(Registro.objeto("klecks"))), "se enamoran con borrones");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void kleckslingEnTintero(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        Klecksling k = bicho(h, Element.ZEIT, true);
        k.comer(h.getLevel(), sello(Siegel.ERNTE, Element.ERDE, Rand.WEIT));
        k.setAge(-500);
        dar(k, p, new ItemStack(Registro.objeto("tintero")));
        ItemStack frasco = p.getInventory().getNonEquipmentItems().stream().filter(s -> s.is(Registro.objeto("klecksling"))).findFirst().orElse(ItemStack.EMPTY);
        h.assertTrue(k.isRemoved() && !frasco.isEmpty(), "cabe en el tintero");
        BlockPos piso = h.absolutePos(CENTRO.below());
        p.setItemInHand(InteractionHand.MAIN_HAND, frasco);
        frasco.useOn(new UseOnContext(p, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(piso).add(0, .5, 0), Direction.UP, piso, false)));
        Klecksling otro = h.getEntities(Wesen.KLECKSLING.get(), CENTRO, 3).getFirst();
        h.assertTrue(otro.element() == Element.ZEIT && otro.siegel() == Siegel.ERNTE && otro.isBaby(), "sale igual que entro");
        h.assertTrue(p.getInventory().countItem(Registro.objeto("tintero")) == 1 && frasco.isEmpty(), "devuelve el tintero");
        h.succeed();
    }

    /** Suelto: encuentra el sello y el papel del suelo y deja la copia, que nadie se come. */
    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 600)
    public static void kleckslingBuscaPapel(GameTestHelper h) {
        Klecksling k = bicho(h, Element.FROST, false);
        h.spawnItem(Items.PAPER, new Vec3(15.5, 4, 12.5));
        h.getLevel().addFreshEntity(new ItemEntity(h.getLevel(), h.absoluteVec(new Vec3(9, 4, 12)).x, h.absolutePos(CENTRO).getY(), h.absoluteVec(new Vec3(9, 4, 12)).z, sello(Siegel.BLUETE, Element.ERDE)));
        h.succeedWhen(() -> {
            h.assertTrue(k.siegel() == Siegel.BLUETE, "aprende del suelo; queda " + suelo(h));
            if (suelo(h).stream().noneMatch(s -> s.is(Items.PAPER)) && suelo(h).isEmpty()) h.spawnItem(Items.PAPER, new Vec3(13.5, 4, 13.5));
            h.assertTrue(suelo(h).stream().anyMatch(s -> s.isDamaged() && s.get(Registro.ELEMENTO.get()) == Element.FROST) || k.tickCount > 0 && forzar(k), "copia");
        });
    }

    /** La digestion dura un minuto: en la prueba se la saltamos. */
    private static boolean forzar(Klecksling k) {
        k.vaciar();
        return false;
    }

    @SuppressWarnings("removal")
    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 60)
    public static void kleckslingRoba(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        p.setGameMode(GameType.SURVIVAL);
        p.setPos(h.absoluteVec(new Vec3(12.5, 4, 12.5)));
        p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.PAPER, 3));
        p.setShiftKeyDown(true);
        Klecksling k = bicho(h, Element.SILBER, true);
        k.setNoAi(false);
        h.runAfterDelay(20, () -> {
            h.assertTrue(p.getMainHandItem().getCount() == 3, "agachado no te roba");
            p.setShiftKeyDown(false);
            k.setPos(p.position());
        });
        h.runAfterDelay(45, () -> {
            try {
                h.assertTrue(p.getMainHandItem().getCount() == 2, "roba uno y se queda lleno: " + p.getMainHandItem());
            } finally {
                h.getLevel().getServer().getPlayerList().remove(p);
            }
            h.succeed();
        });
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void kleckslingDeBorron(GameTestHelper h) {
        Wesen.brotar(h.getLevel(), Vec3.atBottomCenterOf(h.absolutePos(CENTRO)), Element.LEERE);
        h.assertTrue(h.getEntities(Wesen.KLECKSLING.get(), CENTRO, 2).getFirst().element() == Element.LEERE, "sale del color de la tinta");
        h.succeed();
    }

    // ---------- Loescher ----------

    private static Loescher jefe(GameTestHelper h) {
        Loescher b = h.spawn(Wesen.LOESCHER.get(), CENTRO);
        b.setNoAi(true);
        return b;
    }

    private static float golpe(GameTestHelper h, Loescher b) {
        float antes = b.getHealth();
        b.damageCooldownTime = 0;
        b.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 8);
        return antes - b.getHealth();
    }

    private static void huella(GameTestHelper h, BlockPos p, Element e) {
        h.getLevel().setBlockAndUpdate(p, Registro.bloque("spur").getStateDefinition().getPossibleStates().stream().filter(s -> s.getValues().anyMatch(v -> v.value() == e)).findFirst().orElseThrow());
    }

    /** El jefe solo viene invocado: cuatro huellas y la hoja en blanco. */
    @GameTest(structure = "silbertinte:golem_llano")
    public static void loescherInvocado(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        BlockPos centro = h.absolutePos(CENTRO), piso = centro.below();
        ItemStack hoja = new ItemStack(Registro.objeto("leeres_blatt"));
        p.setItemInHand(InteractionHand.MAIN_HAND, hoja);
        UseOnContext uso = new UseOnContext(p, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(piso).add(0, .5, 0), Direction.UP, piso, false));
        Element[] tintas = {Element.FEUER, Element.WASSER, Element.WIND, Element.ERDE};
        for (int i = 0; i < 3; i++) huella(h, centro.relative(Direction.from2DDataValue(i), 2), tintas[i]);
        hoja.useOn(uso);
        h.assertTrue(!hoja.isEmpty() && h.getEntities(Wesen.LOESCHER.get(), CENTRO, 6).isEmpty(), "con tres huellas no viene");
        huella(h, centro.relative(Direction.from2DDataValue(3), 2), tintas[3]);
        hoja.useOn(uso);
        Loescher b = h.getEntities(Wesen.LOESCHER.get(), CENTRO, 6).getFirst();
        h.assertTrue(hoja.isEmpty() && b.akt() == Loescher.Akt.SALIR, "con cuatro sale del papel");
        for (int i = 0; i < 4; i++) h.assertTrue(h.getLevel().isEmptyBlock(centro.relative(Direction.from2DDataValue(i), 2)), "gasta las huellas");
        h.assertTrue(golpe(h, b) == 0, "saliendo no se le puede herir");
        h.runAfterDelay(Loescher.Akt.SALIR.dura + 5, () -> {
            h.assertTrue(b.akt() != Loescher.Akt.SALIR && golpe(h, b) > 0, "y luego si");
            b.discard();
            h.succeed();
        });
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void loescherTintas(GameTestHelper h) {
        Loescher b = jefe(h);
        h.assertTrue(golpe(h, b) == 2, "en blanco recibe la cuarta parte");
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        p.setPos(b.position().add(0, 0, -6));
        p.setYRot(0);
        p.setXRot(0);
        ItemStack pfeil = sello(Siegel.PFEIL, Element.FEUER);
        p.setItemInHand(InteractionHand.MAIN_HAND, pfeil);
        pfeil.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
        h.assertTrue(b.mancha() == Element.FEUER, "un sello lo mancha");
        float todo = golpe(h, b);
        h.assertTrue(todo == 8, "manchado, todo: " + todo);
        b.manchar(Element.WIND);
        b.poner(Loescher.Akt.BORRAR);
        b.manchar(Element.ERDE);
        h.assertTrue(b.akt() == Loescher.Akt.ATURDIDO && golpe(h, b) == 12, "mancharlo mientras se alza lo aturde");
        b.poner(Loescher.Akt.NADA);
        b.secar(30);
        b.manchar(Element.ERDE);
        h.assertTrue(b.mancha() == null && golpe(h, b) == 2, "la misma tinta dos veces se la limpia");
        b.manchar(Element.FROST);
        h.assertTrue(b.mancha() == Element.FROST, "otra lo mancha de nuevo");
        b.discard();
        h.succeed();
    }

    @SuppressWarnings("removal")
    @GameTest(structure = "silbertinte:golem_llano")
    public static void loescherBorra(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            p.setGameMode(GameType.SURVIVAL);
            p.setPos(h.absoluteVec(new Vec3(15.5, 4, 12.5)));
            p.getInventory().setItem(4, sello(Siegel.PFEIL, Element.FEUER, Rand.STARK));
            p.getInventory().setItem(20, sello(Siegel.PFEIL, Element.WIND));
            BlockPos cerca = h.absolutePos(CENTRO.east(5)), piso = h.absolutePos(CENTRO.below());
            huella(h, cerca, Element.LICHT);
            var suelo = h.getLevel().getBlockState(piso);
            Loescher b = jefe(h);
            b.borrar(h.getLevel());
            h.assertTrue(p.getInventory().getItem(4).is(Items.PAPER), "deja en blanco un sello de la barra");
            h.assertTrue(p.getInventory().getItem(20).has(Registro.SIEGEL.get()), "lo guardado en la mochila no lo ve");
            h.assertTrue(h.getLevel().isEmptyBlock(cerca), "borra las huellas");
            h.assertTrue(h.getLevel().getBlockState(piso) == suelo, "el suelo de verdad no cambia");
            b.discard();
            ItemStack vuelve = suelo(h).stream().filter(s -> s.has(Registro.SIEGEL.get())).findFirst().orElse(ItemStack.EMPTY);
            h.assertTrue(vuelve.get(Registro.SIEGEL.get()) == Siegel.PFEIL && vuelve.get(Registro.RAND.get()).equals(List.of(Rand.STARK)), "al irse devuelve lo borrado");
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }
}
