package silbertinte.welt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaRiesenbaum {
    private static final long[] SEMILLAS = {2612, 1, 42, -7, 123456789, 987654321012L};

    /** En cada mancha arranca un arbol y solo uno, dentro de ella y en seco. */
    @GameTest
    public static void unoPorMancha(GameTestHelper h) {
        var registros = h.getLevel().registryAccess();
        var fuente = MultiNoiseBiomeSource.createFromPreset(registros.lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
            .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD));
        var ajustes = registros.lookupOrThrow(Registries.NOISE_SETTINGS).getOrThrow(NoiseGeneratorSettings.OVERWORLD);
        var generador = new NoiseBasedChunkGenerator(fuente, ajustes);
        var arbol = registros.lookupOrThrow(Registries.STRUCTURE).getOrThrow(Riesenbaum.CLAVE);
        var alturas = LevelHeightAccessor.create(-64, 384);
        var colocacion = new Riesenbaum.Colocacion();
        for (long semilla : SEMILLAS) {
            var estado = RandomState.create(registros.lookupOrThrow(Registries.NOISE), semilla, ajustes.value());
            int manchas = 0, mojados = 0;
            for (int cx = -3; cx < 3; cx++)
                for (int cz = -3; cz < 3; cz++) {
                    var m = Haine.mancha(estado, cx * Haine.CELDA, cz * Haine.CELDA);
                    int arranques = 0;
                    // los chunks cuyo centro cae en la celda (lo mismo que pregunta la colocacion)
                    for (int x = Math.floorDiv(cx * Haine.CELDA + 7, 16); x * 16 + 8 < (cx + 1) * Haine.CELDA; x++)
                        for (int z = Math.floorDiv(cz * Haine.CELDA + 7, 16); z * 16 + 8 < (cz + 1) * Haine.CELDA; z++) {
                            var donde = Haine.mancha(estado, x * 16 + 8, z * 16 + 8);
                            if (donde != null && donde.x() >> 4 == x && donde.z() >> 4 == z) arranques++;
                        }
                    h.assertTrue(arranques == (m == null ? 0 : 1), semilla + ": " + arranques + " arboles en la celda " + cx + " " + cz);
                    if (m == null) continue;
                    manchas++;
                    StructureStart inicio = arbol.value().generate(arbol, h.getLevel().dimension(), registros, generador, fuente,
                        estado.createClimateSampler(SamplerContext.EMPTY_UNCACHED), estado, h.getLevel().getStructureTemplateManager(), semilla,
                        ChunkPos.containing(new BlockPos(m.x(), 0, m.z())), 0, alturas, arbol.value().biomes()::contains);
                    h.assertTrue(inicio.isValid(), semilla + ": el arbol no sale en " + m.x() + " " + m.z());
                    BlockPos pie = ((Riesenbaum.Pieza) inicio.getPieces().getFirst()).pie();
                    h.assertTrue(m.dentro(pie.getX(), pie.getZ()), semilla + ": arbol fuera de la mancha " + pie);
                    int suelo = generador.getBaseHeight(pie.getX(), pie.getZ(), Heightmap.Types.OCEAN_FLOOR_WG, alturas, estado);
                    int cara = generador.getBaseHeight(pie.getX(), pie.getZ(), Heightmap.Types.WORLD_SURFACE_WG, alturas, estado);
                    if (suelo != cara || suelo <= generador.getSeaLevel()) mojados++;
                    h.assertTrue(pie.getY() <= suelo, semilla + ": tronco flotando " + pie + " suelo " + suelo);
                    var caja = inicio.getPieces().getFirst().getBoundingBox();
                    // el chunk de arranque tiene que alcanzar toda la pieza (las referencias llegan a 8 chunks)
                    h.assertTrue(Math.max(Math.max(Math.abs(caja.minX() - m.x()), Math.abs(caja.maxX() - m.x())),
                        Math.max(Math.abs(caja.minZ() - m.z()), Math.abs(caja.maxZ() - m.z()))) < 8 * 16, semilla + ": pieza demasiado lejos " + caja);
                }
            System.out.println("[baum] semilla " + semilla + ": manchas=" + manchas + " con un arbol cada una, en agua=" + mojados);
            h.assertTrue(manchas > 0 && mojados == 0, semilla + ": manchas=" + manchas + " arboles en agua=" + mojados);
        }
        h.succeed();
    }

    /** Es enorme, de una pieza, y sale igual se dibujen los chunks en el orden que se dibujen. */
    @GameTest
    public static void forma(GameTestHelper h) {
        BlockPos pie = new BlockPos(5, 70, -9);
        var anterior = new HashMap<BlockPos, BlockState>();
        for (long semilla : SEMILLAS) {
            var arbol = new Baumform(semilla);
            BoundingBox caja = arbol.caja.moved(pie.getX(), pie.getY(), pie.getZ());
            Map<BlockPos, BlockState> entero = dibujar(arbol, pie, List.of(caja));
            List<BoundingBox> chunks = new ArrayList<>();
            for (int x = caja.minX() >> 4; x <= caja.maxX() >> 4; x++)
                for (int z = caja.minZ() >> 4; z <= caja.maxZ() >> 4; z++)
                    chunks.add(new BoundingBox(x * 16, -64, z * 16, x * 16 + 15, 319, z * 16 + 15));
            Collections.shuffle(chunks, new Random(semilla));
            h.assertTrue(entero.equals(dibujar(new Baumform(semilla), pie, chunks)), semilla + ": cambia al dibujarlo por chunks");
            h.assertTrue(!entero.equals(anterior), "dos semillas dan el mismo arbol");

            var hojas = entero.entrySet().stream().filter(e -> e.getValue().is(Welt.HIMMELSLAUB.get())).map(Map.Entry::getKey).toList();
            var troncos = entero.entrySet().stream().filter(e -> e.getValue().is(Welt.SILBERSTAMM.get())).map(Map.Entry::getKey).toList();
            int alto = hojas.stream().mapToInt(BlockPos::getY).max().orElse(0) - pie.getY() + 1;
            var ancho = hojas.stream().mapToInt(BlockPos::getX).summaryStatistics();
            var fondo = hojas.stream().mapToInt(BlockPos::getZ).summaryStatistics();
            int copaX = ancho.getMax() - ancho.getMin() + 1, copaZ = fondo.getMax() - fondo.getMin() + 1;
            // seccion del fuste a media altura baja: un disco de 6 a 9 de diametro
            long seccion = troncos.stream().filter(p -> p.getY() == pie.getY() + 14 && Math.hypot(p.getX() - pie.getX(), p.getZ() - pie.getZ()) < 10).count();
            System.out.println("[baum] forma " + semilla + ": alto=" + alto + " copa=" + copaX + "x" + copaZ + " seccion=" + seccion + " troncos="
                + troncos.size() + " hojas=" + hojas.size());
            h.assertTrue(alto >= 60 && alto <= 78, semilla + ": alto " + alto);
            h.assertTrue(Math.min(copaX, copaZ) >= 40 && Math.max(copaX, copaZ) <= 66, semilla + ": copa " + copaX + "x" + copaZ);
            h.assertTrue(seccion >= 28 && seccion <= 80, semilla + ": fuste " + seccion);
            h.assertTrue(troncos.size() > 2000, semilla + ": troncos " + troncos.size());

            // ni un tronco suelto: todos se tocan (tambien en diagonal) partiendo del pie
            var quedan = new java.util.HashSet<>(troncos);
            var cola = new java.util.ArrayDeque<BlockPos>();
            cola.add(pie);
            quedan.remove(pie);
            while (!cola.isEmpty()) {
                BlockPos p = cola.poll();
                for (BlockPos q : BlockPos.betweenClosed(p.offset(-1, -1, -1), p.offset(1, 1, 1)))
                    if (quedan.remove(q)) cola.add(q.immutable());
            }
            h.assertTrue(quedan.isEmpty(), semilla + ": troncos sueltos " + quedan.size());
            anterior.clear();
            anterior.putAll(entero);
        }
        h.succeed();
    }

    private static Map<BlockPos, BlockState> dibujar(Baumform arbol, BlockPos pie, List<BoundingBox> recortes) {
        Map<BlockPos, BlockState> bloques = new HashMap<>();
        for (BoundingBox r : recortes) arbol.dibujar(pie, r, (p, s) -> bloques.put(p.immutable(), s));
        return bloques;
    }

    /** Limitado de verdad: las hojas de plata no sueltan planton y el bioma no siembra arboles de plata pequenos. */
    @GameTest
    public static void sinPlanton(GameTestHelper h) {
        var level = h.getLevel();
        var parametros = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(h.absolutePos(BlockPos.ZERO)))
            .withParameter(LootContextParams.TOOL, ItemStack.EMPTY);
        for (int i = 0; i < 2000; i++)
            for (ItemStack cosa : Welt.HIMMELSLAUB.get().defaultBlockState().getDrops(parametros))
                h.assertTrue(!cosa.is(Welt.SILBERSETZLING.get().asItem()), "las hojas de plata dan planton");
        var bioma = level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(Welt.SILBERHAIN);
        h.assertTrue(bioma.value().getGenerationSettings().features().stream().flatMap(paso -> paso.stream())
            .noneMatch(f -> f.unwrapKey().orElseThrow().identifier().getPath().equals("bosque_plata")), "el bioma sigue sembrando arboles de plata");
        h.succeed();
    }
}
