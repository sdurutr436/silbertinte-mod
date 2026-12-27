package silbertinte.golem;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

/** Los cinco tamanos: que se guardan, lo que ocupan y como se consiguen. */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaTamano {
    private static BlockPos p(int x, int y, int z) { return new BlockPos(x, y, z); }

    private static Golem golem(GameTestHelper h, Tipo t, Tamano g, int x, int z) {
        Golem e = h.spawn(Golems.entidad(t), p(x, 4, z));
        e.setTamano(g);
        return e;
    }

    private static CompoundTag guardar(GameTestHelper h, Golem g) {
        TagValueOutput salida = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, h.getLevel().registryAccess());
        g.saveWithoutId(salida);
        return salida.buildResult();
    }

    private static Golem cargar(GameTestHelper h, Tipo t, CompoundTag datos) {
        Golem g = Golems.entidad(t).create(h.getLevel(), EntitySpawnReason.LOAD);
        g.load(TagValueInput.create(ProblemReporter.DISCARDING, h.getLevel().registryAccess(), datos));
        return g;
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void guardado(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, Tamano.COLOSO, 12, 12);
        h.assertTrue(g.getMaxHealth() == 200 && g.inventario.getContainerSize() == 18, "crece: " + g.getMaxHealth());
        g.setHealth(150);
        g.inventario.setItem(17, new ItemStack(Items.DIAMOND));
        Golem copia = cargar(h, Tipo.LEHMLING, guardar(h, g));
        h.assertTrue(copia.tamano() == Tamano.COLOSO && copia.getBbWidth() == 2.9F && copia.getBbHeight() == 3, "tamano y caja");
        h.assertTrue(copia.getHealth() == 150 && copia.getMaxHealth() == 200, "vida: " + copia.getHealth());
        h.assertTrue(copia.inventario.countItem(Items.DIAMOND) == 1, "carga");
        // de antes de que hubiera tamanos
        for (Tipo t : Tipo.values()) {
            CompoundTag viejo = guardar(h, golem(h, t, t.habitual, 12, 12));
            viejo.remove("Tamano");
            Golem v = cargar(h, t, viejo);
            h.assertTrue(v.tamano() == t.habitual && v.getBbHeight() == t.habitual.alto && v.getHealth() == t.vida(t.habitual), "antiguo: " + t);
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 400)
    public static void caja(GameTestHelper h) {
        double vida = 0, dano = 0;
        for (Tamano t : Tamano.values()) {
            Golem g = golem(h, Tipo.MINERO, t, 12, 5);
            h.assertTrue(g.getBbWidth() == t.ancho && g.getBbHeight() == t.alto, "caja de " + t);
            h.assertTrue(g.getMaxHealth() > vida && Tipo.MINERO.dano(t) > dano && t.coloso() == t.ancho > 1.5, "crece con " + t);
            vida = g.getMaxHealth();
            dano = Tipo.MINERO.dano(t);
            g.discard();
        }
        // un corral con un hueco de un bloque: solo el diminuto entra a por el pan
        for (int x = 9; x <= 15; x++)
            for (int z = 11; z <= 17; z++)
                for (int y = 4; y <= 6; y++)
                    if ((x == 9 || x == 15 || z == 11 || z == 17) && !(x == 12 && z == 11 && y == 4)) h.setBlock(p(x, y, z), Blocks.STONE);
        h.spawnItem(Items.BREAD, new Vec3(12.5, 4, 14.5));
        Golem alto = golem(h, Tipo.LEHMLING, Tamano.PEQUENO, 14, 8), bajo = golem(h, Tipo.LEHMLING, Tamano.DIMINUTO, 10, 8);
        alto.instalar(Siegel.TRAEGER, Element.ERDE);
        bajo.instalar(Siegel.TRAEGER, Element.ERDE);
        h.succeedWhen(() -> h.assertTrue(bajo.inventario.countItem(Items.BREAD) == 1 && alto.inventario.isEmpty(), "entra por el hueco"));
    }

    private static ItemStack mesa(GameTestHelper h, ItemStack figura, Item material, int n) {
        List<ItemStack> cosas = new ArrayList<>(List.of(figura));
        for (int i = 0; i < 8; i++) cosas.add(i < n ? new ItemStack(material) : ItemStack.EMPTY);
        CraftingInput mesa = CraftingInput.of(3, 3, cosas);
        return h.getLevel().recipeAccess().getRecipeFor(RecipeType.CRAFTING, mesa, h.getLevel()).map(r -> r.value().assemble(mesa)).orElse(ItemStack.EMPTY);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void agrandar(GameTestHelper h) {
        Item[] material = {Items.CLAY, Registro.objeto("silberbretter"), Items.STONE, Items.OAK_LOG, Items.COBBLED_DEEPSLATE};
        for (Tipo t : Tipo.values()) {
            GolemItem objeto = (GolemItem) Registro.objeto("golem_" + t.id());
            ItemStack figura = objeto.con(new ItemStack(objeto), Tamano.DIMINUTO);
            figura.set(DataComponents.CUSTOM_NAME, Component.literal("Terron"));
            for (int i = 1; i < 5; i++) {
                h.assertTrue(mesa(h, figura, material[t.ordinal()], i * 2 - 1).isEmpty(), "con menos no");
                figura = mesa(h, figura, material[t.ordinal()], i * 2);
                h.assertTrue(figura.is(objeto) && objeto.tamano(figura) == Tamano.values()[i], t + " crece a " + Tamano.values()[i]);
                h.assertTrue(figura.has(Registro.TAMANO.get()) == (objeto.tamano(figura) != t.habitual), "el habitual no lleva dato, y apila");
            }
            h.assertTrue(figura.getHoverName().getString().equals("Terron"), "no pierde el nombre");
            h.assertTrue(mesa(h, figura, material[t.ordinal()], 8).isEmpty(), "el coloso ya no crece");
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void colocar(GameTestHelper h) {
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        GolemItem objeto = (GolemItem) Registro.objeto("golem_minero");
        BlockPos suelo = h.absolutePos(p(12, 3, 12));
        AABB sitio = new AABB(suelo).inflate(6);
        jugador.setItemInHand(InteractionHand.MAIN_HAND, objeto.con(new ItemStack(objeto), Tamano.GRANDE));
        jugador.getMainHandItem().useOn(new UseOnContext(jugador, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(suelo).add(0, .5, 0), Direction.UP, suelo, false)));
        Golem g = h.getLevel().getEntitiesOfClass(Golem.class, sitio).getFirst();
        h.assertTrue(g.tamano() == Tamano.GRANDE && objeto.tamano(g.getPickResult()) == Tamano.GRANDE, "sale del tamano de la figura");
        g.hurtServer(h.getLevel(), h.getLevel().damageSources().genericKill(), Float.MAX_VALUE);
        var suelto = h.getLevel().getEntitiesOfClass(ItemEntity.class, sitio, e -> e.getItem().is(objeto));
        h.assertTrue(suelto.size() == 1 && objeto.tamano(suelto.getFirst().getItem()) == Tamano.GRANDE, "y deja una igual");
        h.succeed();
    }
}
