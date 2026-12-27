package silbertinte.siegel;

import com.mojang.serialization.JsonOps;
import io.netty.buffer.Unpooled;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

/** Las marcas de borde en papel, huella, paquete de dibujo, paginas y botin. */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaRandSiegel {
    /** Muy por encima de la prueba, para que los radios grandes no toquen a las vecinas. */
    private static final int ALTO = 40;

    /** Lanzador en el aire mirando hacia arriba. */
    private static Player mago(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        Vec3 v = h.absoluteVec(new Vec3(1.5, ALTO, 1.5));
        p.setPos(v.x, v.y, v.z);
        p.setXRot(-90);
        return p;
    }

    private static LivingEntity cerdo(GameTestHelper h, double dx, double dy) {
        var c = h.spawnWithNoFreeWill(EntityTypes.PIG, new BlockPos(1, ALTO, 1));
        Vec3 v = h.absoluteVec(new Vec3(1.5 + dx, ALTO + dy, 1.5));
        c.setPos(v.x, v.y, v.z);
        c.setNoGravity(true);
        return c;
    }

    /** Vida que pierde un cerdo (de 10) con ese sello de plata. */
    private static float dano(GameTestHelper h, Siegel s, double dx, double dy, Rand... marcas) {
        LivingEntity c = cerdo(h, dx, dy);
        Zauber.lanzar(h.getLevel(), mago(h), s, Element.SILBER, List.of(marcas));
        float r = c.getMaxHealth() - c.getHealth();
        c.discard();
        return r;
    }

    private static boolean cerca(float a, float b) { return Math.abs(a - b) < .01F; }

    /** En un llano ancho: el cerdo se aparta 5 bloques y en una prueba pequena puede caer en un chunk sin cargar. */
    @GameTest(structure = "silbertinte:golem_llano")
    public static void alcanceYRadio(GameTestHelper h) {
        h.assertTrue(dano(h, Siegel.PFEIL, 0, 30) == 0 && dano(h, Siegel.PFEIL, 0, 30, Rand.WEIT) > 0, "weit: llega a 30");
        h.assertTrue(dano(h, Siegel.PFEIL, 0, 23) > 0 && dano(h, Siegel.PFEIL, 0, 23, Rand.BREIT) == 0, "breit: menos alcance");
        h.assertTrue(dano(h, Siegel.PFEIL, 1.6, 6) == 0 && dano(h, Siegel.PFEIL, 1.6, 26) == 0, "la flecha normal no salpica");
        h.assertTrue(dano(h, Siegel.PFEIL, 1.4, 18.5, Rand.BREIT) > 0, "breit: salpica en el impacto");
        h.assertTrue(dano(h, Siegel.BLUETE, 5.5, 0) == 0 && dano(h, Siegel.BLUETE, 5.5, 0, Rand.BREIT) > 0, "breit: flor mas ancha");
        h.succeed();
    }

    @GameTest
    public static void fuerzaYDuracion(GameTestHelper h) {
        h.assertTrue(cerca(dano(h, Siegel.PFEIL, 0, 5), 4), "normal");
        h.assertTrue(cerca(dano(h, Siegel.PFEIL, 0, 5, Rand.STARK), 7), "stark pega mas");
        h.assertTrue(cerca(dano(h, Siegel.PFEIL, 0, 5, Rand.SANFT), 0), "sanft no hace dano");
        for (var caso : List.of(List.of(100, 6), List.of(250, 6, Rand.LANG), List.of(60, 11, Rand.STARK))) {
            var marcas = caso.stream().filter(o -> o instanceof Rand).map(o -> (Rand) o).toList();
            LivingEntity c = cerdo(h, 0, 5);
            Zauber.lanzar(h.getLevel(), mago(h), Siegel.PFEIL, Element.ERDE, marcas);
            var lento = c.getEffect(MobEffects.SLOWNESS);
            h.assertTrue(lento != null && lento.getDuration() == (int) caso.get(0) && lento.getAmplifier() == (int) caso.get(1),
                marcas + ": " + lento);
            c.discard();
        }
        LivingEntity c = cerdo(h, 0, 5);
        Zauber.lanzar(h.getLevel(), mago(h), Siegel.PFEIL, Element.ERDE, List.of(Rand.STILL));
        h.assertTrue(!c.getEffect(MobEffects.SLOWNESS).isVisible(), "still: sin particulas");
        c.discard();
        // sanft tampoco rompe.
        BlockPos tierra = new BlockPos(1, 1, 1);
        h.setBlock(tierra, Blocks.DIRT);
        var impacto = new Zauber.Impacto(h.absolutePos(tierra), Direction.UP);
        Zauber.tabla(h.getLevel(), Element.METALL, Rand.Kraft.de(List.of(Rand.SANFT))).bloque().accept(mago(h), impacto);
        h.assertBlockPresent(Blocks.DIRT, tierra);
        Zauber.tabla(h.getLevel(), Element.METALL, Rand.Kraft.de(List.of(Rand.STILL))).bloque().accept(mago(h), impacto);
        h.assertBlockPresent(Blocks.AIR, tierra);
        h.succeed();
    }

    @GameTest
    public static void espera(GameTestHelper h) {
        for (var caso : List.of(List.of(20), List.of(10, Rand.SCHNELL), List.of(30, Rand.STARK))) {
            var marcas = caso.stream().filter(o -> o instanceof Rand).map(o -> (Rand) o).toList();
            Player p = mago(h);
            ItemStack papel = Dibujo.resultado(Siegel.MANTEL, Element.SILBER, true, marcas);
            p.setItemInHand(InteractionHand.MAIN_HAND, papel);
            papel.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
            int ticks = 0;
            while (p.getCooldowns().isOnCooldown(papel) && ticks < 100) {
                p.getCooldowns().tick();
                ticks++;
            }
            h.assertTrue(ticks == (int) caso.get(0), marcas + ": espera " + ticks);
        }
        h.succeed();
    }

    @GameTest(maxTicks = 80)
    public static void doppelt(GameTestHelper h) {
        LivingEntity c = cerdo(h, 0, 5);
        Zauber.lanzar(h.getLevel(), mago(h), Siegel.PFEIL, Element.SILBER, List.of(Rand.DOPPELT));
        h.assertTrue(cerca(c.getHealth(), 7.6F), "primer golpe flojo: " + c.getHealth());
        // Quien lanza se va antes del segundo golpe: no pasa nada.
        LivingEntity otro = cerdo(h, 0, 15);
        Player ido = mago(h);
        ido.setPos(ido.getX(), ido.getY() + 8, ido.getZ());
        Zauber.lanzar(h.getLevel(), ido, Siegel.PFEIL, Element.SILBER, List.of(Rand.DOPPELT));
        ido.discard();
        // El golpe empuja: antes de repetir, los cerdos vuelven a la linea de tiro.
        Vec3 aqui = c.position(), alli = otro.position();
        h.runAfterDelay(Zauber.REPITE - 2, () -> {
            c.setPos(aqui.x, aqui.y, aqui.z);
            c.setDeltaMovement(Vec3.ZERO);
            otro.setPos(alli.x, alli.y, alli.z);
            otro.setDeltaMovement(Vec3.ZERO);
        });
        h.runAfterDelay(Zauber.REPITE + 5, () -> {
            h.assertTrue(cerca(c.getHealth(), 5.2F), "se repite: " + c.getHealth());
            h.assertTrue(cerca(otro.getHealth(), 7.6F), "sin lanzador no se repite: " + otro.getHealth());
        });
        h.runAfterDelay(Zauber.REPITE * 3, () -> {
            h.assertTrue(cerca(c.getHealth(), 5.2F), "solo una vez: " + c.getHealth());
            h.succeed();
        });
    }

    @GameTest(maxTicks = 80)
    public static void huella(GameTestHelper h) {
        h.setBlock(1, 0, 1, Blocks.STONE);
        Player p = mago(h);
        BlockPos suelo = h.absolutePos(new BlockPos(1, 0, 1));
        var marcas = List.of(Rand.DOPPELT, Rand.STARK);
        h.assertTrue(Zauber.ponerHuella(h.getLevel(), p, suelo, Direction.UP, Element.SILBER, marcas), "se coloca");
        var be = (SpurEntidad) h.getLevel().getBlockEntity(suelo.above());
        var copia = new SpurEntidad(be.getBlockPos(), be.getBlockState());
        var registros = h.getLevel().registryAccess();
        copia.loadWithComponents(net.minecraft.world.level.storage.TagValueInput.create(
            net.minecraft.util.ProblemReporter.DISCARDING, registros, be.saveWithoutMetadata(registros)));
        h.assertTrue(copia.marcas.equals(marcas) && p.getUUID().equals(copia.duenio), "se guarda: " + copia.marcas);
        LivingEntity c = h.spawnWithNoFreeWill(EntityTypes.PIG, new BlockPos(1, 1, 1));
        h.runAfterDelay(Zauber.REPITE + 20, () -> {
            // 4 * 1,75 * 0,6 = 4,2 por golpe.
            h.assertTrue(cerca(c.getHealth(), 1.6F), "salta con sus marcas y repite: " + c.getHealth());
            h.assertBlockPresent(Blocks.AIR, new BlockPos(1, 1, 1));
            h.succeed();
        });
    }

    @SuppressWarnings("removal")
    @GameTest
    public static void paquete(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            p.setGameMode(GameType.SURVIVAL);
            var inv = p.getInventory();
            inv.clearContent();
            p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("feder")));
            var tinta = Registro.objeto("tinta_silber");
            // Sin el modulo de tinta no hay nada que probar aqui.
            h.assertTrue(tinta != Items.AIR, "falta la tinta");
            inv.setItem(1, new ItemStack(tinta));
            inv.setItem(2, new ItemStack(Items.PAPER, 8));
            Entdeckung.descubrir(p, Siegel.PFEIL.entrada());
            for (Rand r : List.of(Rand.WEIT, Rand.LANG, Rand.BREIT, Rand.STARK, Rand.SANFT)) Entdeckung.descubrir(p, r.entrada());

            rechazado(h, p, Dibujo.mascara(List.of(Rand.WEIT, Rand.SANFT, Rand.STARK, Rand.LANG)), "cuatro");
            rechazado(h, p, Dibujo.mascara(List.of(Rand.LANG, Rand.STARK)), "opuestas");
            rechazado(h, p, Dibujo.mascara(List.of(Rand.STILL)), "no aprendida");
            rechazado(h, p, 1 << 8, "fuera de la mascara");
            int max = inv.getItem(1).getMaxDamage();
            inv.getItem(1).setDamageValue(max - 2);
            rechazado(h, p, Dibujo.mascara(List.of(Rand.WEIT, Rand.LANG)), "sin tinta para tres");
            inv.getItem(1).setDamageValue(0);

            // El mensaje viaja entero.
            var b = new FriendlyByteBuf(Unpooled.buffer());
            new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, Dibujo.mascara(List.of(Rand.STARK, Rand.WEIT))).escribir(b);
            Dibujo.recibir(p, Dibujo.Trazo.leer(b));
            h.assertTrue(inv.getItem(1).getDamageValue() == 3, "gasta 1 + marcas: " + inv.getItem(1).getDamageValue());
            h.assertTrue(inv.getItem(2).getCount() == 7, "un papel");
            ItemStack papel = sacado(p);
            h.assertTrue(List.of(Rand.WEIT, Rand.STARK).equals(papel.get(Registro.RAND.get())), "papel con marcas: " + papel);
            var ops = RegistryOps.create(JsonOps.INSTANCE, h.getLevel().registryAccess());
            var ida = ItemStack.CODEC.encodeStart(ops, papel).getOrThrow();
            h.assertTrue(ItemStack.isSameItemSameComponents(papel, ItemStack.CODEC.parse(ops, ida).getOrThrow()), "se guarda y se carga");

            // La pluma blanca del Loescher gasta papel, pero no tinta.
            p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("weissfeder")));
            Dibujo.recibir(p, new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, Dibujo.mascara(List.of(Rand.WEIT))));
            h.assertTrue(inv.getItem(1).getDamageValue() == 3 && inv.getItem(2).getCount() == 6 && !sacado(p).isEmpty(), "la blanca no gasta tinta");
            p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("feder")));

            // Justo la tinta necesaria: queda el tintero vacio.
            inv.getItem(1).setDamageValue(max - 2);
            Dibujo.recibir(p, new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, Dibujo.mascara(List.of(Rand.WEIT))));
            h.assertTrue(inv.getItem(1).is(Registro.objeto("tintero")), "se agota");
            sacado(p);

            // En creativo se conocen todas y no se gasta.
            p.setGameMode(GameType.CREATIVE);
            inv.setItem(1, new ItemStack(tinta));
            Dibujo.recibir(p, new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, Dibujo.mascara(List.of(Rand.STILL))));
            h.assertTrue(inv.getItem(1).getDamageValue() == 0 && List.of(Rand.STILL).equals(sacado(p).get(Registro.RAND.get())), "creativo");
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }

    private static void rechazado(GameTestHelper h, ServerPlayer p, int mascara, String porque) {
        var inv = p.getInventory();
        int tinta = inv.getItem(1).getDamageValue();
        Dibujo.recibir(p, new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, mascara));
        h.assertTrue(inv.getItem(1).getDamageValue() == tinta && inv.getItem(2).getCount() == 8, porque + ": gasta");
        h.assertTrue(inv.countItem(Registro.objeto("siegelpapier")) == 0 && inv.countItem(Registro.objeto("klecks")) == 0, porque + ": da algo");
    }

    /** Saca del inventario el ultimo papel dibujado. */
    private static ItemStack sacado(ServerPlayer p) {
        var inv = p.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++)
            if (inv.getItem(i).is(Registro.objeto("siegelpapier"))) return inv.removeItemNoUpdate(i);
        return ItemStack.EMPTY;
    }

    @SuppressWarnings("removal")
    @GameTest
    public static void pagina(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            p.setGameMode(GameType.SURVIVAL);
            ItemStack hoja = new ItemStack(Registro.objeto("siegelseite"), 2);
            hoja.set(Registro.RAND.get(), List.of(Rand.BREIT));
            p.setItemInHand(InteractionHand.MAIN_HAND, hoja);
            hoja.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
            h.assertTrue(Entdeckung.conoce(p, "rand/breit") && hoja.getCount() == 1, "ensena la marca");
            hoja.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
            h.assertTrue(hoja.getCount() == 1, "la sabida no se gasta");
            for (Siegel s : Siegel.values()) h.assertFalse(Entdeckung.conoce(p, s.entrada()), "no ensena sellos");
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }

    @GameTest
    public static void botin(GameTestHelper h) {
        var tabla = h.getLevel().getServer().reloadableRegistries()
            .getLootTable(ResourceKey.create(Registries.LOOT_TABLE, Registro.id("chests/atelier")));
        var params = new LootParams.Builder(h.getLevel())
            .withParameter(LootContextParams.ORIGIN, h.absoluteVec(Vec3.ZERO)).create(LootContextParamSets.CHEST);
        var vistas = java.util.EnumSet.noneOf(Rand.class);
        for (int i = 0; i < 200; i++)
            for (ItemStack s : tabla.getRandomItems(params))
                if (s.is(Registro.objeto("siegelseite")) && s.has(Registro.RAND.get())) vistas.addAll(s.get(Registro.RAND.get()));
        h.assertTrue(vistas.size() == Rand.values().length, "faltan paginas de marca: " + vistas);
        h.succeed();
    }

    /** Dos flechas de magos distintos que se cruzan sobre un cerdo: la segunda se funde con la primera. */
    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 80)
    public static void gemelos(GameTestHelper h) {
        LivingEntity cerdo = cerdo(h, 0, 0);
        Vec3 en = cerdo.getBoundingBox().getCenter();
        Player uno = h.makeMockPlayer(GameType.SURVIVAL), otro = h.makeMockPlayer(GameType.SURVIVAL);
        var l = h.getLevel();
        Vec3 a = en.add(-6, 0, 0), b = en.add(0, 0, 6);
        h.assertTrue(!Zwilling.cruzar(l, uno, a, en, Element.FEUER, List.of()), "la primera pasa");
        h.assertTrue(!Zwilling.cruzar(l, otro, b, en, Element.ERDE, List.of()), "fuego y tierra no combinan");
        h.assertTrue(!Zwilling.cruzar(l, otro, b, b.add(0, 0, 5), Element.WIND, List.of()), "si no se tocan, nada");
        h.assertTrue(cerca(cerdo.getHealth(), cerdo.getMaxHealth()), "aun sin dano");
        h.assertTrue(Zwilling.cruzar(l, otro, b, en, Element.WIND, List.of(Rand.SANFT)), "fuego y viento se funden");
        h.assertTrue(cerca(cerdo.getHealth(), cerdo.getMaxHealth()), "sanft vale para los dos: sin dano");
        h.assertTrue(!Zwilling.cruzar(l, otro, b, en, Element.WIND, List.of()), "la estela solo sirve una vez");
        // consigo mismo: no junto a los ojos, si a lo lejos
        Zwilling.olvidar();
        h.assertTrue(!Zwilling.cruzar(l, uno, a, a.add(0, 10, 0), Element.FEUER, List.of()) && !Zwilling.cruzar(l, uno, a, en, Element.WIND, List.of()),
            "dos flechas propias hacia otro lado no se funden");
        h.assertTrue(Zwilling.cruzar(l, uno, a, en, Element.FEUER, List.of()), "las dos al mismo sitio, si");
        h.assertTrue(cerdo.getHealth() <= 0, "un rayo gemelo: 7 por 1,5 mata a un cerdo de 10");
        // un golem de guardia tambien deja estela; caducada, no vale
        LivingEntity golem = h.spawnWithNoFreeWill(silbertinte.golem.Golems.entidad(silbertinte.golem.Tipo.LEHMLING), new BlockPos(3, 2, 3));
        Zwilling.cruzar(l, golem, a, en, Element.WASSER, List.of());
        h.runAfterDelay(Zwilling.VENTANA + 2, () -> {
            h.assertTrue(!Zwilling.cruzar(l, otro, b, en, Element.WIND, List.of()), "la estela caduca");
            h.assertTrue(Zwilling.cruzar(l, golem, a, en, Element.WASSER, List.of()), "mago y golem: hielo");
            h.succeed();
        });
    }
}
