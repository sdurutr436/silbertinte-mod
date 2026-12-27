package silbertinte.welt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Registro;
import silbertinte.Silbertinte;

/**
 * Tamano minimo de las manchas. La version corta mide 2 semillas de 3200x3200; con la variable de entorno
 * HAINE_GRANDE=1 mide 8 semillas de 6000x6000 y los tres tipos de mundo normal.
 */
@GameTestNamespace(Silbertinte.ID)
public final class PruebaHaine {
    private static final boolean GRANDE = System.getenv("HAINE_GRANDE") != null;
    private static final long[] SEMILLAS = {2612, 1, 42, -7, 123456789, 987654321012L, 31337, -5555555};
    private static final int PASO = 16, MINIMO = 60_000;

    @GameTest
    public static void manchasGrandes(GameTestHelper h) {
        var fuente = MultiNoiseBiomeSource.createFromPreset(preset(h));
        List<ResourceKey<NoiseGeneratorSettings>> tipos = GRANDE
            ? List.of(NoiseGeneratorSettings.OVERWORLD, NoiseGeneratorSettings.LARGE_BIOMES, NoiseGeneratorSettings.AMPLIFIED)
            : List.of(NoiseGeneratorSettings.OVERWORLD);
        int lado = GRANDE ? 6000 : 3200;
        for (var tipo : tipos)
            for (long semilla : Arrays.copyOf(SEMILLAS, GRANDE ? SEMILLAS.length : 2))
                medir(h, fuente, estado(h, tipo, semilla), tipo.identifier().getPath() + " " + semilla, lado);
        h.succeed();
    }

    /** Ningun atelier arranca tan cerca de una mancha como para tocarla con los muros o con el terreno que allana. */
    @GameTest
    public static void torresFuera(GameTestHelper h) {
        var registros = h.getLevel().registryAccess();
        var conjuntos = registros.lookupOrThrow(Registries.STRUCTURE_SET);
        var reparto = (RandomSpreadStructurePlacement) conjuntos.getOrThrow(ResourceKey.create(Registries.STRUCTURE_SET, Registro.id("ateliers"))).value().placement();
        var fuente = MultiNoiseBiomeSource.createFromPreset(preset(h));
        int puestas = 0, quitadas = 0;
        for (long semilla : SEMILLAS) {
            var mundo = ChunkGeneratorStructureState.createForNormal(estado(h, NoiseGeneratorSettings.OVERWORLD, semilla), semilla, ChunkPos.ZERO, fuente, conjuntos);
            for (int rx = -10; rx < 10; rx++)
                for (int rz = -10; rz < 10; rz++) {
                    ChunkPos c = reparto.getPotentialStructureChunk(semilla, rx * reparto.spacing(), rz * reparto.spacing());
                    if (!reparto.isStructureChunk(mundo, c.x(), c.z())) {
                        quitadas++;
                        continue;
                    }
                    puestas++;
                    for (int dx = -45; dx <= 45; dx += 5)
                        for (int dz = -45; dz <= 45; dz += 5) {
                            int x = c.getMinBlockX() + dx, z = c.getMinBlockZ() + dz;
                            var m = Haine.mancha(mundo.randomState(), x, z);
                            h.assertTrue(m == null || !m.dentro(x, z), semilla + ": un atelier en " + c + " pisa la Arboleda");
                        }
                }
        }
        System.out.println("[haine] ateliers puestos=" + puestas + " quitados por la Arboleda=" + quitadas);
        h.assertTrue(quitadas > 0 && puestas > quitadas * 3, "reparto raro: " + puestas + " puestas, " + quitadas + " quitadas");
        h.succeed();
    }

    /** Muestrea a la altura del suelo y agrupa por relleno las casillas de cada bioma del mod. */
    private static void medir(GameTestHelper h, MultiNoiseBiomeSource fuente, RandomState estado, String nombre, int lado) {
        var clima = estado.createClimateSampler(SamplerContext.builder().enableCaches().build());
        BiomeResolver resolvedor = fuente.createResolver(clima);
        int n = lado / PASO;
        boolean[] dentro = new boolean[n * n];
        double cerca = Double.MAX_VALUE;
        for (int i = 0; i < n * n; i++) {
            int x = i % n * PASO - lado / 2, z = i / n * PASO - lado / 2;
            // profundidad = 1 - y/128 + desnivel, asi que el suelo esta donde vale cero
            int y = Math.max(63, (int) (128 * clima.depth().sampleValue(x, 0, z)));
            dentro[i] = resolvedor.getNoiseBiome(QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z)).is(Welt.SILBERHAIN);
            if (dentro[i]) cerca = Math.min(cerca, Math.hypot(x, z));
        }
        List<Integer> areas = new ArrayList<>();
        int cortadas = 0;
        int[] pila = new int[n * n];
        for (int i = 0; i < n * n; i++) {
            if (!dentro[i]) continue;
            int tope = 0, casillas = 0;
            boolean borde = false;
            dentro[i] = false;
            pila[tope++] = i;
            while (tope > 0) {
                int c = pila[--tope], x = c % n, z = c / n;
                casillas++;
                borde |= x == 0 || z == 0 || x == n - 1 || z == n - 1;
                for (int v : new int[] {x > 0 ? c - 1 : c, x < n - 1 ? c + 1 : c, z > 0 ? c - n : c, z < n - 1 ? c + n : c})
                    if (dentro[v]) {
                        dentro[v] = false;
                        pila[tope++] = v;
                    }
            }
            if (borde) cortadas++; else areas.add(casillas * PASO * PASO);
        }
        areas.sort(null);
        System.out.printf("[haine] %s: manchas=%d (+%d cortadas) area min=%d mediana=%d max=%d mas cercana=%.0f%n", nombre, areas.size(), cortadas,
            areas.isEmpty() ? 0 : areas.getFirst(), areas.isEmpty() ? 0 : areas.get(areas.size() / 2), areas.isEmpty() ? 0 : areas.getLast(), cerca);
        h.assertTrue(areas.isEmpty() || areas.getFirst() >= MINIMO, nombre + ": mancha pequena de " + (areas.isEmpty() ? 0 : areas.getFirst()));
        h.assertTrue(cerca < 3000, nombre + ": sin silberhain a menos de 3000");
    }

    /** Generacion (por chunk) y /locate o estructuras (punto a punto) ven lo mismo; y de paso, cuanto cuesta. */
    @GameTest
    public static void resolvedoresIguales(GameTestHelper h) {
        var preset = preset(h);
        var fuente = MultiNoiseBiomeSource.createFromPreset(preset);
        // una lista directa no es el preset: es el resolvedor vanilla sin manchas
        var vanilla = MultiNoiseBiomeSource.createFromList(preset.value().parameters());
        var estado = estado(h, NoiseGeneratorSettings.OVERWORLD, SEMILLAS[0]);
        var suelto = fuente.createUncachedResolver(estado);
        var buscador = fuente.createCachingResolver(estado);
        // chunks repartidos, y una tira que cruza el borde de una mancha
        var punto = buscador.getNoiseBiome(0, 20, 0);
        h.assertTrue(punto != null, "sin bioma");
        var mancha = fuente.findClosestBiome3d(net.minecraft.core.BlockPos.ZERO.above(80), 3000, 32, 64, b -> b.is(Welt.SILBERHAIN), estado, h.getLevel());
        h.assertTrue(mancha != null, "no se encuentra el silberhain");
        int cx = mancha.getFirst().getX() >> 4, cz = mancha.getFirst().getZ() >> 4, nuestros = 0, ajenos = 0;
        for (int i = -12; i <= 28; i++) {
            var porChunk = chunk(fuente, estado, cx + i, cz);
            for (int x = 0; x < 4; x++)
                for (int z = 0; z < 4; z++)
                    for (int y = -16; y < 80; y += 3) {
                        int qx = (cx + i) * 4 + x, qz = cz * 4 + z;
                        Holder<Biome> uno = porChunk.getNoiseBiome(qx, y, qz);
                        h.assertTrue(uno == suelto.getNoiseBiome(qx, y, qz) && uno == buscador.getNoiseBiome(qx, y, qz),
                            "los resolvedores difieren en " + qx + " " + y + " " + qz);
                        if (uno.is(Welt.SILBERHAIN)) nuestros++; else ajenos++;
                    }
        }
        h.assertTrue(nuestros > 0 && ajenos > 0, "la tira no cruza el borde: " + nuestros + "/" + ajenos);

        for (int i = 0; i < 100; i++) { // calentar
            recorrer(fuente, estado, i);
            recorrer(vanilla, estado, i);
        }
        long con = 0, sin = 0;
        int chunks = GRANDE ? 2000 : 200;
        for (int i = 0; i < chunks; i++) {
            long t0 = System.nanoTime();
            recorrer(vanilla, estado, i);
            long t1 = System.nanoTime();
            recorrer(fuente, estado, i);
            sin += t1 - t0;
            con += System.nanoTime() - t1;
        }
        System.out.printf("[haine] biomas de un chunk: vanilla %.3f ms, con manchas %.3f ms%n", sin / 1e6 / chunks, con / 1e6 / chunks);
        h.succeed();
    }

    private static BiomeResolver chunk(MultiNoiseBiomeSource fuente, RandomState estado, int cx, int cz) {
        var clima = estado.createClimateSampler(SamplerContext.builder().enableCaches().build());
        return fuente.createResolverForChunk(clima, cx * 4, -16, cz * 4, 4, 96, 4);
    }

    /** Resuelve un chunk entero, en sitios que van cambiando de celda. */
    private static void recorrer(MultiNoiseBiomeSource fuente, RandomState estado, int i) {
        int cx = i % 40 * 7, cz = i / 40 * 11;
        var r = chunk(fuente, estado, cx, cz);
        for (int x = 0; x < 4; x++)
            for (int z = 0; z < 4; z++)
                for (int y = -16; y < 80; y++) r.getNoiseBiome(cx * 4 + x, y, cz * 4 + z);
    }

    private static Holder<MultiNoiseBiomeSourceParameterList> preset(GameTestHelper h) {
        return h.getLevel().registryAccess().lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
            .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
    }

    private static RandomState estado(GameTestHelper h, ResourceKey<NoiseGeneratorSettings> tipo, long semilla) {
        var registros = h.getLevel().registryAccess();
        return RandomState.create(registros.lookupOrThrow(Registries.NOISE), semilla,
            registros.lookupOrThrow(Registries.NOISE_SETTINGS).getOrThrow(tipo).value());
    }
}
