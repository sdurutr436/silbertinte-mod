package silbertinte.siegel;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Alltag;
import silbertinte.Entdeckung;
import silbertinte.Registro;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaAlltag {
    /** Un jugador mirando al suelo en el centro del llano. */
    private static Player jugador(GameTestHelper h) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        p.setPos(Vec3.atBottomCenterOf(h.absolutePos(new BlockPos(12, 4, 12))));
        p.setXRot(90);
        return p;
    }

    private static List<ItemEntity> caidos(GameTestHelper h, Player p) {
        return h.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(p.position(), p.position()).inflate(5));
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void trucos(GameTestHelper h) {
        var l = h.getLevel();
        Player p = jugador(h);
        ItemStack nada = ItemStack.EMPTY;
        // sin con que, no hacen nada
        for (Alltag a : List.of(Alltag.WIESE, Alltag.TEE, Alltag.OMELETT, Alltag.STREICHELN, Alltag.KNOPF, Alltag.FARBE))
            h.assertTrue(!AlltagsSeite.wirken(l, p, a, nada), a + " sin nada que hacer");
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.STERNE, nada), "las estrellas salen siempre");
        h.setBlock(new BlockPos(13, 4, 12), Blocks.WET_SPONGE);
        p.igniteForSeconds(5);
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.TROCKNEN, nada) && !p.isOnFire(), "seca y apaga");
        h.assertBlockPresent(Blocks.SPONGE, new BlockPos(13, 4, 12));
        // prado
        for (int x = 10; x < 15; x++) for (int z = 10; z < 15; z++) h.setBlock(new BlockPos(x, 3, z), Blocks.GRASS_BLOCK);
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.WIESE, nada), "florece");
        long flores = BlockPos.betweenClosedStream(9, 4, 9, 15, 4, 15).filter(q -> h.getBlockState(q).is(net.minecraft.tags.BlockTags.SMALL_FLOWERS)).count();
        h.assertTrue(flores == 5, "cinco flores: " + flores);
        // te
        ItemStack agua = PotionContents.createItemStack(Items.POTION, Potions.WATER);
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.TEE, agua), "agua a te");
        h.assertTrue(agua.get(DataComponents.POTION_CONTENTS).customEffects().getFirst().is(MobEffects.REGENERATION), "reconforta");
        h.assertTrue(!AlltagsSeite.wirken(l, p, Alltag.TEE, agua), "el te no se recalienta");
        // tortilla
        ItemStack patata = new ItemStack(Items.POTATO, 2), huevo = new ItemStack(Items.EGG);
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.OMELETT, patata) && patata.getCount() == 1, "una patata");
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.OMELETT, huevo) && huevo.isEmpty(), "un huevo");
        h.assertTrue(!AlltagsSeite.wirken(l, p, Alltag.OMELETT, new ItemStack(Items.STICK)), "un palo no se cocina");
        h.assertTrue(caidos(h, p).stream().map(e -> e.getItem().getItem()).toList().containsAll(List.of(Items.BAKED_POTATO, Registro.objeto("omelett"))), "bajan hechas");
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.KNOPF, nada), "encuentra lo caido");
        // animales y color
        var oveja = h.spawnWithNoFreeWill(EntityTypes.SHEEP, new BlockPos(14, 4, 14));
        oveja.setColor(DyeColor.WHITE);
        for (int i = 0; i < 40; i++) {
            DyeColor antes = oveja.getColor();
            h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.FARBE, nada) && oveja.getColor() != antes, "siempre cambia de color");
        }
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.STREICHELN, nada), "acaricia");
        h.setBlock(new BlockPos(12, 3, 12), Blocks.WOOL.pick(DyeColor.WHITE));
        h.assertTrue(AlltagsSeite.wirken(l, p, Alltag.FARBE, nada) && !h.getBlockState(new BlockPos(12, 3, 12)).is(Blocks.WOOL.pick(DyeColor.WHITE)), "tine la lana");
        h.succeed();
    }

    /** Ocho paginas en blanco ensenan las ocho, sin gastarse, y abren el secreto. */
    @SuppressWarnings("removal")
    @GameTest
    public static void coleccion(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            for (int i = 0; i < 8; i++) {
                h.assertTrue(!Entdeckung.conoce(p, "geheimnis"), "aun no: " + i);
                ItemStack hoja = new ItemStack(Registro.objeto("alltagsseite"));
                p.setItemInHand(InteractionHand.MAIN_HAND, hoja);
                hoja.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
                h.assertTrue(hoja.getCount() == 1 && Entdeckung.conoce(p, hoja.get(Registro.ALLTAG.get()).entrada()), "se aprende y no se gasta");
            }
            h.assertTrue(Entdeckung.conoce(p, "geheimnis"), "con las ocho se abre el secreto");
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }

    /** Cada pagina sale en sus cofres del mundo, y todas en los ateliers. */
    @GameTest
    public static void dondeEstan(GameTestHelper h) {
        for (Alltag a : Alltag.values()) h.assertTrue(sale(h, a, cofre(a)), a + " no sale en " + cofre(a));
        for (Alltag a : Alltag.values()) h.assertTrue(sale(h, a, Registro.id("chests/atelier")), a + " no sale en el atelier");
        h.succeed();
    }

    private static Identifier cofre(Alltag a) {
        return Identifier.withDefaultNamespace(switch (a) {
            case TROCKNEN -> "chests/shipwreck_supply";
            case WIESE -> "chests/village/village_plains_house";
            case TEE -> "chests/igloo_chest";
            case OMELETT -> "chests/village/village_butcher";
            case STREICHELN -> "chests/simple_dungeon";
            case STERNE -> "chests/desert_pyramid";
            case KNOPF -> "chests/abandoned_mineshaft";
            case FARBE -> "chests/village/village_shepherd";
        });
    }

    private static boolean sale(GameTestHelper h, Alltag a, Identifier tabla) {
        var l = h.getLevel();
        var t = l.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, tabla));
        var params = new LootParams.Builder(l).withParameter(LootContextParams.ORIGIN, h.absoluteVec(Vec3.ZERO)).create(LootContextParamSets.CHEST);
        for (int i = 0; i < 400; i++)
            if (t.getRandomItems(params).stream().anyMatch(s -> s.get(Registro.ALLTAG.get()) == a)) return true;
        return false;
    }
}
