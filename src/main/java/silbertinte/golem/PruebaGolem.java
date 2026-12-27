package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import java.util.List;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

/** Todas sobre un llano de piedra de 24x24; se pisa en y = 4. */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaGolem {
    private static final int Y = 4;

    private static BlockPos p(int x, int z) { return new BlockPos(x, Y, z); }

    private static Golem golem(GameTestHelper h, Tipo t, int x, int z, Siegel s) {
        Golem g = h.spawn(Golems.entidad(t), p(x, z));
        g.setYRot(0); // mira a +z
        if (s != null) g.instalar(s, Element.ERDE);
        return g;
    }

    private static ChestBlockEntity cofre(GameTestHelper h, int x, int z) {
        h.setBlock(p(x, z), Blocks.CHEST);
        return h.getBlockEntity(p(x, z), ChestBlockEntity.class);
    }

    private static int cuantos(Golem g, ChestBlockEntity c, net.minecraft.world.item.Item i) {
        return g.inventario.countItem(i) + (c == null ? 0 : c.countItem(i));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 120)
    public static void inerte(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, 12, 12, null);
        ItemStack trigo = new ItemStack(Items.WHEAT);
        h.spawnItem(trigo.getItem(), p(15, 12));
        Vec3 antes = g.position();
        h.runAfterDelay(80, () -> {
            h.assertTrue(g.position().distanceToSqr(antes) < .01, "un golem sin sello no se mueve");
            h.assertTrue(g.inventario.isEmpty(), "ni trabaja");
            h.succeed();
        });
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void sello(GameTestHelper h) {
        Golem g = golem(h, Tipo.SILBERLING, 12, 12, null);
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        var otro = h.makeMockPlayer(GameType.SURVIVAL);
        otro.setUUID(java.util.UUID.randomUUID());
        ItemStack papel = new ItemStack(Items.PAPER, 2);
        papel.set(Registro.SIEGEL.get(), Siegel.PFEIL);
        papel.set(Registro.ELEMENTO.get(), Element.WIND);
        jugador.setItemInHand(InteractionHand.MAIN_HAND, papel);
        jugador.interactOn(g, InteractionHand.MAIN_HAND, g.position());
        h.assertTrue(g.siegel() == null, "un sello de hechizo no vale");
        papel.set(Registro.SIEGEL.get(), Siegel.TRAEGER);
        jugador.interactOn(g, InteractionHand.MAIN_HAND, g.position());
        h.assertTrue(g.siegel() == Siegel.TRAEGER && g.element() == Element.WIND, "se instala");
        h.assertTrue(papel.getCount() == 1, "gasta un papel");
        h.assertTrue(g.hasEffect(net.minecraft.world.effect.MobEffects.SPEED), "mejora del elemento");
        otro.setShiftKeyDown(true);
        otro.interactOn(g, InteractionHand.MAIN_HAND, g.position());
        h.assertTrue(g.siegel() != null, "solo el dueno lo retira");
        jugador.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        jugador.setShiftKeyDown(true);
        jugador.interactOn(g, InteractionHand.MAIN_HAND, g.position());
        h.assertTrue(g.siegel() == null && !g.hasEffect(net.minecraft.world.effect.MobEffects.SPEED), "se retira y se apaga");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void guardado(GameTestHelper h) {
        Golem g = golem(h, Tipo.STEINRIESE, 12, 12, Siegel.GRUBE);
        g.setDueno(h.makeMockPlayer(GameType.SURVIVAL));
        g.inventario.addItem(new ItemStack(Items.RAW_IRON, 7));
        var registros = h.getLevel().registryAccess();
        TagValueOutput salida = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registros);
        g.saveWithoutId(salida);
        Golem copia = Golems.entidad(Tipo.STEINRIESE).create(h.getLevel(), EntitySpawnReason.LOAD);
        copia.load(TagValueInput.create(ProblemReporter.DISCARDING, registros, salida.buildResult()));
        h.assertTrue(copia.siegel() == Siegel.GRUBE && copia.element() == Element.ERDE, "sello");
        h.assertTrue(copia.base().equals(g.base()) && copia.frente() == g.frente(), "base");
        h.assertTrue(g.dueno().equals(copia.dueno()), "dueno");
        h.assertTrue(copia.inventario.countItem(Items.RAW_IRON) == 7, "inventario");
        h.assertTrue(!copia.removeWhenFarAway(1e6), "no desaparece");
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void cosecha(GameTestHelper h) {
        ChestBlockEntity c = cofre(h, 9, 10);
        for (int x = 13; x <= 15; x++) {
            h.setBlock(p(x, 12).below(), Blocks.FARMLAND.defaultBlockState().setValue(FarmlandBlock.MOISTURE, 7));
            h.setBlock(p(x, 12), ((CropBlock) Blocks.WHEAT).getStateForAge(7));
        }
        Golem g = golem(h, Tipo.LEHMLING, 11, 12, Siegel.ERNTE);
        h.succeedWhen(() -> {
            for (int x = 13; x <= 15; x++) h.assertBlockPresent(Blocks.WHEAT, p(x, 12));
            h.assertTrue(c.countItem(Items.WHEAT) == 3, "tres de trigo en el cofre: " + c.countItem(Items.WHEAT) + "/" + g.inventario.countItem(Items.WHEAT));
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void cosechaColoso(GameTestHelper h) {
        for (int x = 14; x <= 16; x++)
            for (int z = 11; z <= 13; z++) {
                h.setBlock(p(x, z).below(), Blocks.FARMLAND.defaultBlockState().setValue(FarmlandBlock.MOISTURE, 7));
                h.setBlock(p(x, z), ((CropBlock) Blocks.WHEAT).getStateForAge(7));
            }
        Golem g = golem(h, Tipo.EICHENRIESE, 7, 12, Siegel.ERNTE);
        h.assertTrue(!g.canTrample(h.getLevel(), Blocks.FARMLAND.defaultBlockState(), BlockPos.ZERO, 5), "no pisotea");
        h.succeedWhen(() -> {
            // de 9 para arriba: abona al cosechar, y lo que rebrota tambien lo recoge
            h.assertTrue(g.inventario.countItem(Items.WHEAT) >= 9, "cosecha 3x3: " + g.inventario.countItem(Items.WHEAT));
            for (int x = 14; x <= 16; x++) h.assertBlockPresent(Blocks.FARMLAND, p(x, 11).below());
        });
    }

    /** Un roble de 4 troncos con copa; persistentes = false es lo natural. */
    private static void roble(GameTestHelper h, int x, int z) {
        h.setBlock(p(x, z).below(), Blocks.DIRT);
        for (int y = 3; y <= 4; y++)
            for (BlockPos q : BlockPos.betweenClosed(p(x - 1, z - 1).above(y), p(x + 1, z + 1).above(y)))
                h.setBlock(q, Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 1));
        for (int y = 0; y < 4; y++) h.setBlock(p(x, z).above(y), Blocks.OAK_LOG);
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void tala(GameTestHelper h) {
        // Un poste sin hojas y un tronco con hojas pegado a una pared de tablas: no son arboles.
        for (int y = 0; y < 3; y++) h.setBlock(p(9, 9).above(y), Blocks.OAK_LOG);
        roble(h, 8, 17);
        h.setBlock(p(7, 17), Blocks.OAK_PLANKS);
        h.setBlock(p(9, 9).below(), Blocks.DIRT);
        roble(h, 15, 12);
        Golem g = golem(h, Tipo.SILBERLING, 11, 12, Siegel.FAELLER);
        h.succeedWhen(() -> {
            h.assertBlockPresent(Blocks.OAK_SAPLING, p(15, 12));
            for (int y = 1; y < 4; y++) h.assertBlockPresent(Blocks.AIR, p(15, 12).above(y));
            h.assertTrue(g.inventario.countItem(Items.OAK_LOG) == 4, "4 troncos: " + g.inventario.countItem(Items.OAK_LOG));
            for (int y = 0; y < 3; y++) h.assertBlockPresent(Blocks.OAK_LOG, p(9, 9).above(y));
            h.assertBlockPresent(Blocks.OAK_LOG, p(8, 17));
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void talaColoso(GameTestHelper h) {
        roble(h, 17, 12);
        Golem g = golem(h, Tipo.EICHENRIESE, 7, 12, Siegel.FAELLER);
        h.succeedWhen(() -> {
            h.assertBlockPresent(Blocks.OAK_SAPLING, p(17, 12));
            h.assertTrue(g.inventario.countItem(Items.OAK_LOG) == 4, "4 troncos: " + g.inventario.countItem(Items.OAK_LOG));
        });
    }

    /** El arbol de plata gigante no lo tira ningun golem: pasa de 600 troncos, aunque tenga al lado hojas de otro arbol. */
    @GameTest
    public static void elGiganteNoSeTala(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos pie = h.absolutePos(new BlockPos(1, 100, 3000)); // lejos de las demas pruebas: mide 55 de ancho
        var arbol = new silbertinte.welt.Baumform(2612);
        arbol.dibujar(pie, arbol.caja.moved(pie.getX(), pie.getY(), pie.getZ()), (p, s) -> level.setBlock(p, s, 2));
        BlockPos raiz = pie.below(2);
        level.setBlock(raiz.above(12).east(6), Blocks.OAK_LEAVES.defaultBlockState(), 2);
        for (BlockPos p : List.of(pie, raiz, pie.above(10))) {
            h.assertTrue(level.getBlockState(p).is(BlockTags.LOGS), "sin tronco en " + p);
            h.assertTrue(Arbeiten.arbol(level, p) == null, "un golem puede tirar el arbol gigante desde " + p);
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void guardia(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, 10, 12, Siegel.WACHT);
        var aldeano = h.spawnWithNoFreeWill(EntityTypes.VILLAGER, p(11, 14));
        var lobo = h.spawnWithNoFreeWill(EntityTypes.WOLF, p(11, 10));
        lobo.tame(h.makeMockPlayer(GameType.SURVIVAL));
        var zombi = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(15, 12));
        h.assertTrue(!g.enemigo(aldeano) && !g.enemigo(lobo) && !g.enemigo(h.makeMockPlayer(GameType.SURVIVAL)), "respeta aliados");
        h.assertTrue(!g.enemigo(golem(h, Tipo.SILBERLING, 5, 5, null)), "respeta golems");
        h.succeedWhen(() -> {
            h.assertTrue(zombi.getHealth() < zombi.getMaxHealth(), "el guardia pega al zombi");
            h.assertTrue(aldeano.getHealth() == aldeano.getMaxHealth() && lobo.getHealth() == lobo.getMaxHealth(), "y a nadie mas");
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void guardiaColoso(GameTestHelper h) {
        golem(h, Tipo.STEINRIESE, 7, 12, Siegel.WACHT);
        var a = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(15, 12));
        var b = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(15, 13));
        h.succeedWhen(() -> h.assertTrue(a.getHealth() < a.getMaxHealth() && b.getHealth() < b.getMaxHealth(), "golpe de area"));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void porteador(GameTestHelper h) {
        ChestBlockEntity c = cofre(h, 9, 10);
        h.spawnItem(Items.DIAMOND, p(16, 12));
        h.spawnItem(Items.EMERALD, p(12, 17));
        golem(h, Tipo.SILBERLING, 11, 12, Siegel.TRAEGER);
        h.succeedWhen(() -> h.assertTrue(c.countItem(Items.DIAMOND) == 1 && c.countItem(Items.EMERALD) == 1, "al cofre"));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void porteadorColoso(GameTestHelper h) {
        Golem g = golem(h, Tipo.STEINRIESE, 8, 12, Siegel.TRAEGER);
        h.spawnItem(Items.DIAMOND, p(16, 12));
        h.spawnItem(Items.EMERALD, p(16, 16));
        h.succeedWhen(() -> h.assertTrue(g.inventario.countItem(Items.DIAMOND) == 1 && g.inventario.countItem(Items.EMERALD) == 1, "atrae todo"));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void pastor(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, 10, 12, Siegel.HIRTE);
        Sheep oveja = h.spawnWithNoFreeWill(EntityTypes.SHEEP, p(14, 12));
        h.succeedWhen(() -> {
            h.assertTrue(oveja.isSheared(), "esquilada");
            h.assertTrue(!g.inventario.isEmpty(), "recoge la lana");
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void cria(GameTestHelper h) {
        cofre(h, 9, 10).setItem(0, new ItemStack(Items.WHEAT, 4));
        golem(h, Tipo.LEHMLING, 10, 12, Siegel.HIRTE);
        var a = h.spawnWithNoFreeWill(EntityTypes.COW, p(14, 12));
        var b = h.spawnWithNoFreeWill(EntityTypes.COW, p(14, 14));
        h.succeedWhen(() -> h.assertTrue(a.isInLove() && b.isInLove(), "crian con trigo del cofre"));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void pastorColoso(GameTestHelper h) {
        golem(h, Tipo.EICHENRIESE, 6, 12, Siegel.HIRTE);
        var vaca = h.spawn(EntityTypes.COW, p(18, 12));
        BlockPos casa = h.absolutePos(p(6, 12));
        h.succeedWhen(() -> h.assertTrue(vaca.distanceToSqr(Vec3.atBottomCenterOf(casa)) < 81, "vuelve al rebano"));
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void mina(GameTestHelper h) {
        h.setBlock(p(15, 12), Blocks.IRON_ORE);
        h.setBlock(p(15, 15), Blocks.STONE);
        Golem g = golem(h, Tipo.LEHMLING, 11, 12, Siegel.GRUBE);
        h.succeedWhen(() -> {
            h.assertBlockPresent(Blocks.AIR, p(15, 12));
            h.assertTrue(g.inventario.countItem(Items.RAW_IRON) >= 1, "hierro en bruto");
            h.assertBlockPresent(Blocks.STONE, p(15, 15));
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void cantera(GameTestHelper h) {
        Golem g = golem(h, Tipo.STEINRIESE, 12, 8, Siegel.GRUBE);
        h.assertTrue(g.frente() == Direction.SOUTH, "mira al sur");
        // La cantera ocupa x 10..14, z 11..15 desde y 3 hacia abajo.
        h.setBlock(new BlockPos(12, 3, 13), Blocks.CHEST);
        h.setBlock(new BlockPos(11, 3, 13), Blocks.BEDROCK);
        h.succeedWhen(() -> {
            for (BlockPos q : BlockPos.betweenClosed(10, 2, 11, 14, 2, 15)) h.assertBlockPresent(Blocks.AIR, q);
            h.assertBlockPresent(Blocks.CHEST, new BlockPos(12, 3, 13));
            h.assertBlockPresent(Blocks.BEDROCK, new BlockPos(11, 3, 13));
            for (BlockPos q : new BlockPos[] {new BlockPos(9, 3, 13), new BlockPos(15, 3, 13), new BlockPos(12, 3, 10), new BlockPos(12, 3, 16)})
                h.assertBlockPresent(Blocks.STONE, q);
            h.assertTrue(g.getY() >= h.absolutePos(p(12, 8)).getY() - .1, "no se cae dentro");
            g.apagar(); // que no siga cavando bajo la prueba
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 500)
    public static void faro(GameTestHelper h) {
        ChestBlockEntity c = cofre(h, 9, 10);
        c.setItem(0, new ItemStack(Items.TORCH, 8));
        golem(h, Tipo.SILBERLING, 11, 12, Siegel.LATERNE);
        h.succeedWhen(() -> {
            int antorchas = 0;
            for (BlockPos q : BlockPos.betweenClosed(0, Y, 0, 23, Y, 23))
                if (h.getBlockState(q).is(Blocks.TORCH)) antorchas++;
            h.assertTrue(antorchas >= 2, "pone antorchas: " + antorchas);
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void faroColoso(GameTestHelper h) {
        golem(h, Tipo.STEINRIESE, 8, 12, Siegel.LATERNE);
        var zombi = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(18, 12));
        h.succeedWhen(() -> h.assertTrue(zombi.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING), "marca monstruos"));
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void colocarYRomper(GameTestHelper h) {
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        ItemStack figura = new ItemStack(Registro.objeto("golem_steinriese"));
        jugador.setItemInHand(InteractionHand.MAIN_HAND, figura);
        BlockPos suelo = h.absolutePos(p(12, 12).below());
        figura.useOn(new UseOnContext(jugador, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(suelo).add(0, .5, 0), Direction.UP, suelo, false)));
        var golems = h.getEntities(Golems.entidad(Tipo.STEINRIESE), p(12, 12), 3);
        h.assertTrue(golems.size() == 1 && figura.isEmpty(), "se coloca y se gasta");
        Golem g = golems.getFirst();
        h.assertTrue(jugador.getUUID().equals(g.dueno()) && g.siegel() == null, "con dueno e inerte");
        h.assertTrue(g.getBbWidth() > 2.8F && g.getBbHeight() == 3, "3x3x3");
        g.inventario.addItem(new ItemStack(Items.DIAMOND));
        g.hurtServer(h.getLevel(), h.getLevel().damageSources().genericKill(), Float.MAX_VALUE);
        h.succeedWhen(() -> {
            h.assertItemEntityPresent(Registro.objeto("golem_steinriese"), p(12, 12), 4);
            h.assertItemEntityPresent(Items.DIAMOND, p(12, 12), 4);
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void apartaHojas(GameTestHelper h) {
        for (int z = 0; z < 24; z++)
            for (int y = 0; y < 4; y++)
                h.setBlock(p(12, z).above(y), Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.DISTANCE, 1));
        roble(h, 18, 12);
        golem(h, Tipo.EICHENRIESE, 6, 12, Siegel.FAELLER);
        h.succeedWhen(() -> h.assertBlockPresent(Blocks.OAK_SAPLING, p(18, 12)));
    }

    private static void usar(Golem g, net.minecraft.world.entity.player.Player j, ItemStack s) {
        j.setItemInHand(InteractionHand.MAIN_HAND, s);
        g.mobInteract(j, InteractionHand.MAIN_HAND);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void ropa(GameTestHelper h) {
        var j = h.makeMockPlayer(GameType.SURVIVAL);
        Golem g = golem(h, Tipo.LEHMLING, 12, 12, Siegel.GRUBE);
        g.setNoAi(true);
        for (Tracht t : Tracht.values()) usar(g, j, new ItemStack(Registro.objeto(t.id()), 2));
        h.assertTrue(g.lleva(Tracht.GRUBENHELM) && !g.lleva(Tracht.STROHHUT) && g.lleva(Tracht.RUCKSACK) && g.lleva(Tracht.SCHAL), "una prenda por sitio");
        h.assertTrue(j.getInventory().countItem(Registro.objeto("strohhut")) == 1, "el sombrero cambiado vuelve");
        // mochila: tres veces mas sitio, tambien tras guardar; al quitarla, lo que sobra cae
        for (int i = 0; i < Tamano.PEQUENO.bolsillos * 3; i++) g.inventario.setItem(i, new ItemStack(Items.COBBLESTONE, 64));
        h.assertTrue(g.lleno() && g.inventario.countItem(Items.COBBLESTONE) == 27 * 64, "27 huecos");
        var salida = net.minecraft.world.level.storage.TagValueOutput.createWithContext(net.minecraft.util.ProblemReporter.DISCARDING, h.getLevel().registryAccess());
        g.saveWithoutId(salida);
        Golem copia = Golems.entidad(Tipo.LEHMLING).create(h.getLevel(), net.minecraft.world.entity.EntitySpawnReason.LOAD);
        copia.load(net.minecraft.world.level.storage.TagValueInput.create(net.minecraft.util.ProblemReporter.DISCARDING, h.getLevel().registryAccess(), salida.buildResult()));
        h.assertTrue(copia.lleva(Tracht.RUCKSACK) && copia.lleva(Tracht.SCHAL) && copia.inventario.countItem(Items.COBBLESTONE) == 27 * 64, "se guarda vestido y cargado");
        // el casco pica dos menas de un golpe
        h.setBlock(p(14, 12), Blocks.IRON_ORE);
        h.setBlock(p(14, 13), Blocks.IRON_ORE);
        Arbeiten.GRABEN.handeln(g, h.getLevel(), Arbeit.Ziel.bloque(Arbeiten.GRABEN, g, h.absolutePos(p(14, 12))));
        h.assertBlockNotPresent(Blocks.IRON_ORE, p(14, 12));
        h.assertBlockNotPresent(Blocks.IRON_ORE, p(14, 13));
        // desnudar: primero el sello, luego la ropa
        j.setShiftKeyDown(true);
        for (int i = 0; i < 4; i++) {
            h.assertTrue(g.siegel() == null == i > 0, "el sello sale primero");
            usar(g, j, ItemStack.EMPTY);
        }
        h.assertTrue(g.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).isEmpty() && g.inventario.getContainerSize() == Tamano.PEQUENO.bolsillos, "sin mochila");
        h.assertItemEntityPresent(Items.COBBLESTONE, p(12, 12), 4);
        usar(g, j, new ItemStack(Registro.objeto("strohhut")));
        g.hurtServer(h.getLevel(), h.getLevel().damageSources().genericKill(), Float.MAX_VALUE);
        h.assertItemEntityPresent(Registro.objeto("strohhut"), p(12, 12), 4);
        h.succeed();
    }

    /** Mil trigos con sombrero dan la mitad mas de trigo. */
    @GameTest(structure = "silbertinte:golem_llano")
    public static void sombrero(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, 12, 12, null);
        g.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, new ItemStack(Registro.objeto("strohhut")));
        BlockPos campo = p(14, 12);
        int total = 0;
        for (int i = 0; i < 200; i++) {
            h.setBlock(campo.below(), Blocks.FARMLAND);
            h.setBlock(campo, ((net.minecraft.world.level.block.CropBlock) Blocks.WHEAT).getStateForAge(7));
            Arbeiten.ERNTEN.handeln(g, h.getLevel(), Arbeit.Ziel.bloque(Arbeiten.ERNTEN, g, h.absolutePos(campo)));
            total += g.inventario.countItem(Items.WHEAT);
            g.inventario.clearContent();
        }
        h.assertTrue(total > 260 && total < 340, "200 plantas dan unos 300 trigos: " + total);
        h.succeed();
    }
}
