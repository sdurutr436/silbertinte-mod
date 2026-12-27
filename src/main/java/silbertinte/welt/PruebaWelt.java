package silbertinte.welt;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.commands.FillBiomeCommand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Silbertinte;
import silbertinte.alchemie.Kristall;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaWelt {
    @GameTest
    public static void plantonPlata(GameTestHelper h) {
        crecer(h, Welt.SILBERSETZLING.get(), Welt.SILBERSTAMM.get(), Welt.HIMMELSLAUB.get(), 40);
    }

    @GameTest
    public static void plantonRoble(GameTestHelper h) {
        crecer(h, Welt.RIESENEICHENSETZLING.get(), Blocks.OAK_LOG, Welt.ELEKTROLAUB.get(), 80);
    }

    private static void crecer(GameTestHelper h, SaplingBlock planton, Block tronco, Block hoja, int alto) {
        ServerLevel level = h.getLevel();
        BlockPos pos = h.absolutePos(new BlockPos(1, alto, 1));
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-2, -1, -2), pos.offset(2, -1, 2)))
            level.setBlock(p, Welt.BLAUERDE.get().defaultBlockState(), 2);
        level.setBlock(pos, planton.defaultBlockState(), 2);
        h.assertTrue(planton.defaultBlockState().canSurvive(level, pos), "el planton vive en tierra azul");
        for (int i = 0; i < 2; i++)
            if (level.getBlockState(pos).is(planton)) planton.advanceTree(level, pos, level.getBlockState(pos), level.getRandom());
        h.assertTrue(level.getBlockState(pos).is(tronco), "no ha crecido el tronco: " + level.getBlockState(pos));
        h.assertTrue(level.getBlockState(pos.below()).is(Welt.BLAUERDE.get()), "el tronco respeta la tierra azul");
        h.assertTrue(BlockPos.betweenClosedStream(pos.offset(-8, 0, -8), pos.offset(8, 34, 8)).anyMatch(p -> level.getBlockState(p).is(hoja)),
            "sin hojas de su color");
        h.succeed();
    }

    @GameTest
    public static void suelo(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos pos = h.absolutePos(new BlockPos(1, 200, 1));
        level.setBlock(pos, Blocks.GRASS_BLOCK.defaultBlockState(), 2);
        level.setBlock(pos.below(), Blocks.DIRT.defaultBlockState(), 2);
        // los mapas _WG no se actualizan fuera de la generacion
        Heightmap.primeHeightmaps(level.getChunkAt(pos), EnumSet.of(Heightmap.Types.WORLD_SURFACE_WG)); // muy arriba: las vecinas taparian la columna
        var rasgo = rasgo(h, "blauer_boden");
        rasgo.value().place(level, level.getChunkSource().getGenerator(), level.getRandom(), pos);
        h.assertTrue(level.getBlockState(pos).is(Blocks.GRASS_BLOCK), "fuera del Silberhain no se toca");
        FillBiomeCommand.fill(level, pos.offset(-4, -4, -4), pos.offset(4, 4, 4), bioma(h));
        rasgo.value().place(level, level.getChunkSource().getGenerator(), level.getRandom(), pos);
        h.assertTrue(level.getBlockState(pos).is(Welt.BLAUGRAS.get()), "hierba sin azular: " + level.getBlockState(pos));
        h.assertTrue(level.getBlockState(pos.below()).is(Welt.BLAUERDE.get()), "tierra sin azular");
        h.succeed();
    }

    @GameTest
    public static void cristales(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos roca = h.absolutePos(new BlockPos(1, 1, 1));
        level.setBlock(roca, Blocks.TUFF.defaultBlockState(), 2);
        h.assertTrue(rasgo(h, "kristalle").value().place(level, level.getChunkSource().getGenerator(), level.getRandom(), roca.above(3)), "no se coloca");
        BlockState cristal = level.getBlockState(roca.above());
        h.assertTrue(cristal.getValue(Kristall.FACING) == Direction.UP && cristal.getValue(Kristall.ROCA) == Kristall.Roca.TUFF, "mal puesto: " + cristal);
        for (int[] caso : new int[][] {{-55, Element.FEUER.ordinal(), Element.WIND.ordinal()}, {35, Element.WASSER.ordinal(), Element.FEUER.ordinal()}, {100, Element.WIND.ordinal(), Element.ERDE.ordinal()}}) {
            int[] n = new int[Element.values().length];
            for (int i = 0; i < 2000; i++) n[Kristalle.elegir(caso[0], Blocks.STONE.defaultBlockState(), level.getRandom()).ordinal()]++;
            h.assertTrue(n[caso[1]] == Arrays.stream(n).max().getAsInt() && n[caso[2]] == 0, "a " + caso[0] + ": " + Arrays.toString(n));
        }
        h.assertTrue(Kristalle.elegir(250, Blocks.STONE.defaultBlockState(), level.getRandom()) == Element.WIND, "en las cumbres, viento");
        h.succeed();
    }

    @GameTest
    public static void biomaEnElMundoNormal(GameTestHelper h) {
        var registros = h.getLevel().registryAccess();
        var preset = registros.lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
            .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
        var fuente = MultiNoiseBiomeSource.createFromPreset(preset);
        h.assertTrue(fuente.possibleBiomes().stream().anyMatch(b -> b.is(Welt.SILBERHAIN)), "el generador normal no tiene silberhain");
        // falla si hay un ciclo de rasgos con vanilla
        FeatureSorter.buildFeaturesPerStep(List.copyOf(fuente.possibleBiomes()), b -> b.value().getGenerationSettings().features(), true);
        ResourceKey<PlacedFeature> cueva = ResourceKey.create(Registries.PLACED_FEATURE, Registro.id("kristalle_hoehle"));
        for (var b : fuente.possibleBiomes())
            h.assertTrue(b.value().getGenerationSettings().features().stream().anyMatch(paso -> paso.stream().anyMatch(f -> f.is(cueva))),
                "sin cristales de cueva en " + b);
        h.succeed();
    }

    @GameTest
    public static void torres(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        int n = 0;
        for (String nombre : ATELIERS) {
            StructureTemplate plantilla = level.getStructureTemplateManager().get(Registro.id(nombre)).orElseThrow();
            BlockPos pos = h.absolutePos(new BlockPos(0, 120, 40 * n++));
            plantilla.placeInWorld(level, pos, pos, new StructurePlaceSettings(), level.getRandom(), 2);
            var size = plantilla.getSize();
            List<BlockPos> dentro = BlockPos.betweenClosedStream(pos, pos.offset(size.getX() - 1, size.getY() - 1, size.getZ() - 1))
                .map(BlockPos::immutable).toList();
            h.assertTrue(dentro.stream().anyMatch(p -> level.getBlockEntity(p) instanceof ChestBlockEntity c && c.getLootTable() != null),
                nombre + ": sin cofre con botin");
            h.assertTrue(dentro.stream().anyMatch(p -> level.getBlockEntity(p) instanceof LecternBlockEntity l && l.hasBook()),
                nombre + ": sin atril");
            // un nombre mal escrito se carga como aire
            h.assertTrue(dentro.stream().noneMatch(p -> level.getBlockState(p).is(Welt.SILBERBRETTER.get())), nombre + ": gasta madera de plata");
            int marcos = level.getEntitiesOfClass(ItemFrame.class, AABB.encapsulatingFullBlocks(pos, pos.offset(size))).size();
            System.out.println("[welt] " + nombre + " tam=" + size.toShortString() + " marcos=" + marcos);
            // en el mismo tick: la arena caeria
            level.getEntitiesOfClass(Entity.class, AABB.encapsulatingFullBlocks(pos, pos.offset(size)), e -> !(e instanceof Player)).forEach(Entity::discard);
            for (BlockPos p : dentro) level.setBlock(p, Blocks.AIR.defaultBlockState(),
                Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE | Block.UPDATE_SUPPRESS_DROPS | Block.UPDATE_SKIP_BLOCK_ENTITY_SIDEEFFECTS);

            var holder = level.registryAccess().lookupOrThrow(Registries.STRUCTURE)
                .getOrThrow(ResourceKey.create(Registries.STRUCTURE, Registro.id(nombre)));
            var fuente = level.getChunkSource().getGenerator().getBiomeSource();
            var estado = level.getChunkSource().randomState();
            var inicio = holder.value().generate(holder, level.dimension(), level.registryAccess(), level.getChunkSource().getGenerator(),
                fuente, estado.createClimateSampler(SamplerContext.EMPTY_UNCACHED), estado, level.getStructureTemplateManager(), level.getSeed(),
                ChunkPos.containing(pos), 0, level, b -> true);
            h.assertTrue(inicio.isValid(), nombre + ": la estructura no genera");
        }
        h.succeed();
    }

    @GameTest
    public static void torresPorClima(GameTestHelper h) {
        var registros = h.getLevel().registryAccess();
        var biomas = registros.lookupOrThrow(Registries.BIOME);
        var torres = ATELIERS.stream().map(n -> registros.lookupOrThrow(Registries.STRUCTURE)
            .getOrThrow(ResourceKey.create(Registries.STRUCTURE, Registro.id(n))).value()).toList();
        for (int i = 0; i < torres.size(); i++) {
            h.assertTrue(torres.get(i).biomes().size() > 0, ATELIERS.get(i) + " no sale en ningun bioma");
            h.assertFalse(torres.get(i).biomes().contains(bioma(h)), ATELIERS.get(i) + " sale en el silberhain");
        }
        for (var b : List.of(Biomes.FOREST, Biomes.PLAINS, Biomes.SWAMP, Biomes.BEACH, Biomes.TAIGA, Biomes.SNOWY_PLAINS, Biomes.DESERT, Biomes.SAVANNA, Biomes.BADLANDS))
            h.assertTrue(torres.stream().anyMatch(e -> e.biomes().contains(biomas.getOrThrow(b))), "sin torres en " + b);
        h.succeed();
    }

    @GameTest
    public static void botin(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        var tabla = level.getServer().reloadableRegistries()
            .getLootTable(ResourceKey.create(Registries.LOOT_TABLE, Registro.id("chests/atelier")));
        var parametros = new LootParams.Builder(level)
            .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(h.absolutePos(BlockPos.ZERO))).create(LootContextParamSets.CHEST);
        var cosas = tabla.getRandomItems(parametros);
        h.assertTrue(!cosas.isEmpty(), "el cofre sale vacio");
        System.out.println("[welt] botin: " + cosas);
        h.succeed();
    }

    private static final List<String> ATELIERS = Stream.of("klein", "klein_anexo", "ruine", "ruine_anexo", "llano", "molino", "taiga", "taiga_anexo",
        "faro", "faro_anexo", "minarete", "minarete_anexo", "observatorio", "observatorio_anexo", "hoch", "hoch_anexo").map(n -> "atelier_" + n).toList();

    private static Holder<Biome> bioma(GameTestHelper h) {
        return h.getLevel().registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(Welt.SILBERHAIN);
    }

    private static Holder<Feature> rasgo(GameTestHelper h, String nombre) {
        return h.getLevel().registryAccess().lookupOrThrow(Registries.FEATURE)
            .getOrThrow(ResourceKey.create(Registries.FEATURE, Registro.id(nombre)));
    }
}
