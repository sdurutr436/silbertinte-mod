package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaStruktur {
    private static final BlockPos CENTRO = new BlockPos(1, 1, 1);

    private static void construir(GameTestHelper h, String nombre) {
        var capas = Strukturen.patron(nombre);
        for (int y = 0; y < 3; y++)
            for (int z = 0; z < 3; z++)
                for (int x = 0; x < 3; x++) h.setBlock(new BlockPos(x, y, z), capas.get(y).get(z).get(x));
    }

    private static void comprobarBloques(GameTestHelper h, String nombre, BlockPos salvo) {
        var capas = Strukturen.patron(nombre);
        for (int y = 0; y < 3; y++)
            for (int z = 0; z < 3; z++)
                for (int x = 0; x < 3; x++) {
                    BlockPos p = new BlockPos(x, y, z);
                    var esperado = p.equals(salvo) ? Blocks.AIR : capas.get(y).get(z).get(x);
                    h.assertTrue(h.getBlockState(p).is(esperado), nombre + " en " + p + ": " + h.getBlockState(p));
                }
    }

    private static int sueltos(GameTestHelper h) {
        AABB zona = new AABB(h.absolutePos(CENTRO)).inflate(3);
        return h.getLevel().getEntitiesOfClass(ItemEntity.class, zona).stream().mapToInt(e -> e.getItem().getCount()).sum();
    }

    private static void limpiar(GameTestHelper h) {
        h.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(h.absolutePos(CENTRO)).inflate(3)).forEach(ItemEntity::discard);
    }

    private static void despertarYRomper(GameTestHelper h, String nombre, BlockPos parte) {
        Level level = h.getLevel();
        for (BlockPos roto : new BlockPos[] {parte, CENTRO}) {
            construir(h, nombre);
            h.assertTrue(Strukturen.activar(level, h.absolutePos(CENTRO)), "se activa " + nombre);
            h.assertTrue(h.getBlockState(CENTRO).getBlock() instanceof KernBlock k && k.typ.nombre().equals(nombre), "centro " + nombre);
            h.assertTrue(h.getBlockState(parte).is(Strukturen.teil.get()), "parte " + nombre);
            h.assertTrue(h.getBlockState(parte).getPistonPushReaction() == PushReaction.IMMOVEABLE, "no se empuja");
            limpiar(h);
            var original = Strukturen.patron(nombre).get(roto.getY()).get(roto.getZ()).get(roto.getX());
            level.destroyBlock(h.absolutePos(roto), true);
            comprobarBloques(h, nombre, roto);
            h.assertTrue(sueltos(h) == 1, "suelta solo el roto, no " + sueltos(h));
            h.assertItemEntityPresent(original.asItem(), roto, 2);
            limpiar(h);
        }
        h.succeed();
    }

    @GameTest
    public static void mondkolben(GameTestHelper h) { despertarYRomper(h, "mondkolben", new BlockPos(0, 0, 0)); }

    @GameTest
    public static void glutschlund(GameTestHelper h) { despertarYRomper(h, "glutschlund", new BlockPos(1, 2, 0)); }

    @GameTest
    public static void klangkreis(GameTestHelper h) { despertarYRomper(h, "klangkreis", new BlockPos(0, 2, 2)); }

    @GameTest
    public static void incompleto(GameTestHelper h) {
        for (String n : new String[] {"mondkolben", "glutschlund", "klangkreis"}) {
            construir(h, n);
            h.setBlock(new BlockPos(0, 0, 0), Blocks.DIRT);
            h.assertFalse(Strukturen.activar(h.getLevel(), h.absolutePos(CENTRO)), "incompleto " + n);
            h.assertTrue(h.getBlockState(new BlockPos(2, 0, 2)).is(Strukturen.patron(n).get(0).get(2).get(2)), "no toca nada");
        }
        h.succeed();
    }

    /** La pluma necesita tinta, gasta un trazo y al agotarse deja el tintero; en creativo no suelta nada. */
    @GameTest
    public static void pluma(GameTestHelper h) {
        construir(h, "glutschlund");
        var p = h.makeMockPlayer(GameType.SURVIVAL);
        BlockPos centro = h.absolutePos(CENTRO);
        h.assertTrue(Strukturen.despertarCon(p, centro, Items.IRON_SHOVEL, Items.BOWL), "usa el clic");
        h.assertTrue(h.getBlockState(CENTRO).is(Blocks.MAGMA_BLOCK), "sin tinta no despierta");
        ItemStack tinta = new ItemStack(Items.IRON_SHOVEL);
        tinta.setDamageValue(tinta.getMaxDamage() - 2);
        p.getInventory().setItem(5, tinta);
        Strukturen.despertarCon(p, centro, Items.IRON_SHOVEL, Items.BOWL);
        h.assertTrue(h.getBlockState(CENTRO).getBlock() instanceof KernBlock, "despierta");
        h.assertTrue(tinta.getDamageValue() == tinta.getMaxDamage() - 1, "gasta un trazo");
        h.getLevel().destroyBlock(centro, false);
        construir(h, "glutschlund");
        limpiar(h);
        Strukturen.despertarCon(p, centro.offset(1, -1, 1), Items.IRON_SHOVEL, Items.BOWL);
        h.assertTrue(h.getBlockState(CENTRO).getBlock() instanceof KernBlock, "despierta tocando una esquina");
        h.assertTrue(p.getInventory().getItem(5).is(Items.BOWL), "agotada queda el tintero");
        var creativo = h.makeMockPlayer(GameType.CREATIVE);
        limpiar(h);
        BlockPos abs = h.absolutePos(new BlockPos(0, 0, 0));
        var estado = h.getLevel().getBlockState(abs);
        estado.getBlock().playerWillDestroy(h.getLevel(), abs, estado, creativo);
        h.getLevel().destroyBlock(abs, false);
        h.assertTrue(sueltos(h) == 0, "en creativo no suelta");
        comprobarBloques(h, "glutschlund", new BlockPos(0, 0, 0));
        h.succeed();
    }

    /** Una explosion no la deshace y guardar y cargar conserva centro y bloque original. */
    @GameTest
    public static void resiste(GameTestHelper h) {
        construir(h, "mondkolben");
        Level level = h.getLevel();
        BlockPos centro = h.absolutePos(CENTRO), parte = h.absolutePos(new BlockPos(0, 0, 0));
        Strukturen.activar(level, centro);
        level.explode(null, parte.getX() + .5, parte.getY() + 1.5, parte.getZ() - .5, 4, Level.ExplosionInteraction.TNT);
        h.assertTrue(level.getBlockState(parte).is(Strukturen.teil.get()), "aguanta la explosion");
        h.assertTrue(level.getBlockState(centro).is(Strukturen.Typ.MONDKOLBEN.bloque.get()), "el centro tambien");
        var antes = (TeilEntity) level.getBlockEntity(parte);
        var tag = antes.saveWithFullMetadata(level.registryAccess());
        var leida = (TeilEntity) BlockEntity.loadStatic(parte, antes.getBlockState(), tag, level.registryAccess());
        h.assertTrue(centro.equals(leida.centro) && leida.original == antes.original, "se conserva al guardar");
        var matraz = (MondkolbenEntity) level.getBlockEntity(centro);
        matraz.essenz.sumar(Element.WIND, 30);
        var leido = (MondkolbenEntity) BlockEntity.loadStatic(centro, matraz.getBlockState(),
            matraz.saveWithFullMetadata(level.registryAccess()), level.registryAccess());
        h.assertTrue(leido.essenz.cantidad(Element.WIND) == 30 && leido.original.is(Blocks.AMETHYST_BLOCK), "esencia guardada");
        h.succeed();
    }

    /** Verter tintero y tintas usa la reserva. Se usan objetos vanilla en lugar de los de alquimia. */
    @GameTest
    public static void matraz(GameTestHelper h) {
        construir(h, "mondkolben");
        Strukturen.activar(h.getLevel(), h.absolutePos(CENTRO));
        var m = h.getBlockEntity(CENTRO, MondkolbenEntity.class);
        java.util.function.Function<String, net.minecraft.world.item.Item> objeto = n -> switch (n) {
            case "tintero" -> Items.BOWL;
            case "tinta_silber" -> Items.IRON_SHOVEL;
            case "tinta_wind" -> Items.STONE_SHOVEL;
            default -> Items.AIR;
        };
        h.assertTrue(m.verter(new ItemStack(Items.BOWL), objeto).isEmpty(), "sin esencia no llena");
        h.assertTrue(m.verter(new ItemStack(Items.DIRT), objeto) == null, "otra cosa no es tinta");
        m.destilar(java.util.Map.of(Element.SILBER, 8, Element.WIND, 8));
        h.assertTrue(m.verter(new ItemStack(Items.BOWL), objeto).is(Items.IRON_SHOVEL), "llena de plata");
        ItemStack gastada = new ItemStack(Items.IRON_SHOVEL);
        gastada.setDamageValue(7);
        ItemStack sale = m.verter(gastada, objeto);
        h.assertTrue(sale.is(Items.STONE_SHOVEL) && sale.getDamageValue() == 7, "adhiere sin rellenar");
        h.assertFalse(m.canPlaceItem(0, new ItemStack(Items.BUCKET)), "la tolva no mete basura");
        h.succeed();
    }

    @GameTest(maxTicks = 200)
    public static void horno(GameTestHelper h) {
        construir(h, "glutschlund");
        Strukturen.activar(h.getLevel(), h.absolutePos(CENTRO));
        h.spawnItem(Items.RAW_IRON, new net.minecraft.world.phys.Vec3(1.5, 2.2, 1.5));
        h.succeedWhen(() -> h.assertItemEntityPresent(Items.IRON_INGOT, CENTRO, 4));
    }

    /** Los usos sobre una parte pasan al centro: poner y quitar la varita tocando el anillo. */
    @GameTest
    public static void partes(GameTestHelper h) {
        construir(h, "klangkreis");
        Level level = h.getLevel();
        Strukturen.activar(level, h.absolutePos(CENTRO));
        var p = h.makeMockPlayer(GameType.SURVIVAL);
        ItemStack vara = new ItemStack(Items.IRON_PICKAXE);
        vara.set(Registro.ELEMENTO.get(), Element.FROST);
        p.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, vara);
        BlockPos parte = h.absolutePos(new BlockPos(0, 0, 0));
        var golpe = new net.minecraft.world.phys.BlockHitResult(net.minecraft.world.phys.Vec3.atCenterOf(parte),
            net.minecraft.core.Direction.UP, parte, false);
        level.getBlockState(parte).useItemOn(p.getMainHandItem(), level, p, net.minecraft.world.InteractionHand.MAIN_HAND, golpe);
        var circulo = h.getBlockEntity(CENTRO, KlangkreisEntity.class);
        h.assertTrue(circulo.getItem(0).is(Items.IRON_PICKAXE) && p.getMainHandItem().isEmpty(), "la varita queda en el circulo");
        level.getBlockState(parte).useWithoutItem(level, p, golpe);
        h.assertTrue(circulo.isEmpty() && p.getInventory().contains(x -> x.is(Items.IRON_PICKAXE)), "se recupera");
        circulo.setItem(0, vara.isEmpty() ? new ItemStack(Items.IRON_SHOVEL) : vara);
        limpiar(h);
        level.destroyBlock(parte, false);
        h.assertTrue(sueltos(h) == 2, "al romper salen lo sostenido y el bloque: " + sueltos(h));
        h.succeed();
    }

    /** Cristal, dos repetidores y el circulo: la varita se recarga; no se admiten bucles ni distancias largas. */
    @GameTest(maxTicks = 100)
    public static void haz(GameTestHelper h) {
        Level level = h.getLevel();
        BlockPos k = new BlockPos(0, 0, 0), b = new BlockPos(1, 0, 2), a = new BlockPos(2, 0, 2), c = new BlockPos(5, 0, 2);
        h.setBlock(k, Strukturen.Typ.KLANGKREIS.bloque.get());
        h.setBlock(b, Strukturen.leitkristall.get());
        h.setBlock(c, Strukturen.leitkristall.get());
        // el cristal solo esta cerca de c: la magia pasa c -> b -> circulo
        h.setBlock(c.east(2), Blocks.AMETHYST_CLUSTER);
        h.assertTrue(LeitkristallEntity.enlazar(level, h.absolutePos(c), h.absolutePos(b)), "c -> b");
        h.assertFalse(LeitkristallEntity.enlazar(level, h.absolutePos(b), h.absolutePos(c)), "sin bucles");
        h.assertFalse(LeitkristallEntity.enlazar(level, h.absolutePos(b), h.absolutePos(b.east(20))), "muy lejos");
        var p = h.makeMockPlayer(GameType.SURVIVAL);
        h.assertTrue(Strukturen.usarVara(p, h.absolutePos(b)), "origen");
        h.assertTrue(Strukturen.usarVara(p, h.absolutePos(k)), "destino");
        ItemStack vara = new ItemStack(Items.IRON_PICKAXE);
        vara.set(Registro.ELEMENTO.get(), Element.FEUER);
        vara.setDamageValue(20);
        var circulo = h.getBlockEntity(k, KlangkreisEntity.class);
        h.assertTrue(circulo.canPlaceItem(0, vara), "admite la varita");
        h.assertTrue(circulo.canPlaceItem(0, new ItemStack(Registro.objeto("kristallstab"))), "y la de la pestana de creativo");
        h.assertFalse(circulo.canPlaceItem(0, new ItemStack(Items.IRON_PICKAXE)), "sin elemento no");
        circulo.setItem(0, vara);
        h.succeedWhen(() -> h.assertTrue(circulo.getItem(0).getDamageValue() <= 17, "recarga: " + circulo.getItem(0).getDamageValue()));
    }
}
