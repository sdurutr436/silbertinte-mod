package silbertinte.welt;

import com.google.common.collect.MapMaker;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import org.jspecify.annotations.Nullable;

/**
 * Biomas del mod en manchas de tamano minimo garantizado, en vez de casillas de clima (que dejan retales).
 * El mundo se divide en celdas; en cada una cabe como mucho un disco de borde ondulado, entero dentro de la celda.
 * El veredicto de una celda solo depende de sus coordenadas y del clima, asi que da igual quien pregunte primero.
 */
public final class Haine {
    /** Biomas del mod que salen asi. Cada mancha elige uno. */
    public static final List<ResourceKey<Biome>> BIOMAS = List.of(Welt.SILBERHAIN);
    public static final int CELDA = 1100, RADIO_MIN = 210, RADIO_MAX = 330;
    /** El borde oscila como mucho esta fraccion del radio. */
    private static final float ONDA = .2F;
    private static final int MARGEN = (int) (RADIO_MAX * (1 + ONDA)) + 1, INTENTOS = 16, PASO = 64, LIMITE = 4096;
    private static final Set<ResourceKey<Biome>> CUEVAS = Set.of(Biomes.LUSH_CAVES, Biomes.DRIPSTONE_CAVES, Biomes.DEEP_DARK, Biomes.SULFUR_CAVES);
    /** Una cache por semilla: el muestreador compilado es propio de cada mundo. Claves debiles por identidad. */
    private static final Map<DensitySampler, Map<Long, Optional<Mancha>>> MUNDOS = new MapMaker().weakKeys().makeMap();

    public record Mancha(int x, int z, int radio, float f1, float f2, float f3, int bioma) {
        public boolean dentro(int bx, int bz) {
            float dx = bx - x, dz = bz - z, d2 = dx * dx + dz * dz;
            float menor = radio * (1 - ONDA), mayor = radio * (1 + ONDA);
            if (d2 <= menor * menor) return true;
            if (d2 > mayor * mayor) return false;
            float a = (float) Mth.atan2(dz, dx);
            float r = radio * (1 + .10F * Mth.sin(3 * a + f1) + .06F * Mth.sin(5 * a + f2) + .03F * Mth.sin(11 * a + f3));
            return d2 <= r * r;
        }
    }

    /** El resolvedor vanilla con las manchas encima. {@code biomas} va en el orden de {@link #BIOMAS}. */
    public static BiomeResolver envolver(BiomeResolver base, Climate.Sampler clima, List<Holder<Biome>> biomas) {
        var celdas = MUNDOS.computeIfAbsent(clima.continentalness().sampler(), k -> new ConcurrentHashMap<>());
        return (quartX, quartY, quartZ) -> {
            Holder<Biome> vanilla = base.getNoiseBiome(quartX, quartY, quartZ);
            int x = QuartPos.toBlock(quartX), z = QuartPos.toBlock(quartZ);
            Mancha m = mancha(celdas, clima, Math.floorDiv(x, CELDA), Math.floorDiv(z, CELDA));
            if (m == null || !m.dentro(x, z) || vanilla.unwrapKey().filter(CUEVAS::contains).isPresent()) return vanilla;
            return biomas.get(m.bioma);
        };
    }

    private static final Map<RandomState, Climate.Sampler> CLIMAS = new MapMaker().weakKeys().makeMap();

    /** La mancha que cabe en la celda del bloque (x, z), si la hay. Para lo que no pasa por un resolvedor: el arbol gigante. */
    public static @Nullable Mancha mancha(RandomState estado, int x, int z) {
        Climate.Sampler clima = CLIMAS.computeIfAbsent(estado, e -> e.createClimateSampler(SamplerContext.EMPTY_UNCACHED));
        var celdas = MUNDOS.computeIfAbsent(clima.continentalness().sampler(), k -> new ConcurrentHashMap<>());
        return mancha(celdas, clima, Math.floorDiv(x, CELDA), Math.floorDiv(z, CELDA));
    }

    private static @Nullable Mancha mancha(Map<Long, Optional<Mancha>> celdas, Climate.Sampler clima, int cx, int cz) {
        Long clave = (long) cx << 32 ^ cz & 0xFFFFFFFFL;
        Optional<Mancha> m = celdas.get(clave);
        if (m == null) {
            // sin computeIfAbsent: es largo, y dos hilos calculando lo mismo llegan al mismo resultado
            m = Optional.ofNullable(buscar(clima, cx, cz));
            if (celdas.size() >= LIMITE) celdas.clear();
            celdas.put(clave, m);
        }
        return m.orElse(null);
    }

    /** Prueba varios centros de la celda y se queda con el primero que vale. */
    private static Mancha buscar(Climate.Sampler clima, int cx, int cz) {
        // muestreadores sin cache propia: el resultado no depende del hilo ni del chunk que pregunte
        var temperatura = sinCache(clima.temperature());
        var humedad = sinCache(clima.humidity());
        var continentes = sinCache(clima.continentalness());
        var erosion = sinCache(clima.erosion());
        // el clima de la esquina hace de semilla del mundo: sin el, todos los mundos probarian los mismos centros
        long semilla = Mth.getSeed(cx, 0, cz) ^ mezclar(Float.floatToIntBits(temperatura.sampleValue(cx * CELDA, 0, cz * CELDA)));
        int hueco = CELDA - 2 * MARGEN;
        for (int intento = 0; intento < INTENTOS; intento++) {
            long h = mezclar(semilla + intento);
            int x = cx * CELDA + MARGEN + (int) Math.floorMod(h, (long) hueco);
            int z = cz * CELDA + MARGEN + (int) Math.floorMod(h >>> 20, (long) hueco);
            // templado, y de bosque o llanura
            float t = temperatura.sampleValue(x, 0, z), v = humedad.sampleValue(x, 0, z);
            if (t < -.45F || t > .2F || v < -.35F || v > .3F) continue;
            int radio = RADIO_MIN + (int) Math.floorMod(h >>> 40, (long) (RADIO_MAX - RADIO_MIN + 1));
            h = mezclar(h);
            Mancha m = new Mancha(x, z, radio, fase(h), fase(h >>> 16), fase(h >>> 32), (int) Math.floorMod(h >>> 48, (long) BIOMAS.size()));
            if (firme(m, continentes, erosion)) return m;
        }
        return null;
    }

    /** Todo el disco es tierra adentro (ni mar ni costa) y sin montanas. */
    private static boolean firme(Mancha m, DensitySampler.Bound continentes, DensitySampler.Bound erosion) {
        int r = (int) (m.radio * (1 + ONDA));
        for (int dx = -r; dx <= r; dx += PASO)
            for (int dz = -r; dz <= r; dz += PASO) {
                if (!m.dentro(m.x + dx, m.z + dz)) continue;
                if (continentes.sampleValue(m.x + dx, 0, m.z + dz) < -.11F || erosion.sampleValue(m.x + dx, 0, m.z + dz) < -.375F) return false;
            }
        return true;
    }

    private static DensitySampler.Bound sinCache(DensitySampler.Bound b) {
        return b.sampler().bind(SamplerContext.EMPTY_UNCACHED);
    }

    private static long mezclar(long v) {
        v = (v ^ v >>> 30) * 0xBF58476D1CE4E5B9L;
        v = (v ^ v >>> 27) * 0x94D049BB133111EBL;
        return v ^ v >>> 31;
    }

    private static float fase(long h) {
        return (h & 0xFFFF) / 65536F * Mth.TWO_PI;
    }

    /** Reparto vanilla que ademas deja libres las manchas y su orilla: el juego solo mira el bioma en el punto de arranque, y una torre ancha se metia dentro. */
    public static final class Fuera extends RandomSpreadStructurePlacement {
        public static final MapCodec<RandomSpreadStructurePlacement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            ExtraCodecs.POSITIVE_INT.fieldOf("spacing").forGetter(RandomSpreadStructurePlacement::spacing),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("separation").forGetter(RandomSpreadStructurePlacement::separation),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(p -> ((Fuera) p).salt())).apply(i, Fuera::new));
        /** La torre mas ancha mide 33 y el terreno se allana 12 mas alla. */
        public static final int ORILLA = 64;

        public Fuera(int cada, int separacion, int sal) {
            super(cada, separacion, RandomSpreadType.LINEAR, sal);
        }

        @Override public boolean isStructureChunk(ChunkGeneratorStructureState estado, int cx, int cz) {
            if (!super.isStructureChunk(estado, cx, cz)) return false;
            // nueve puntos bastan: la mancha mas pequena es mucho mayor que el hueco entre ellos
            for (int dx = -ORILLA; dx <= ORILLA; dx += ORILLA)
                for (int dz = -ORILLA; dz <= ORILLA; dz += ORILLA) {
                    int x = SectionPos.sectionToBlockCoord(cx) + dx, z = SectionPos.sectionToBlockCoord(cz) + dz;
                    Mancha m = mancha(estado.randomState(), x, z);
                    if (m != null && m.dentro(x, z)) return false;
                }
            return true;
        }

        @Override public MapCodec<RandomSpreadStructurePlacement> codec() {
            return CODEC;
        }
    }

    private Haine() {}
}
