package silbertinte.welt;

import com.google.common.collect.MapMaker;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import org.jspecify.annotations.Nullable;

/**
 * El arbol de plata gigante: exactamente uno por mancha de Silberhain. Es una estructura (una pieza por codigo que
 * se dibuja chunk a chunk) colocada en el chunk del centro de la mancha.
 */
public final class Riesenbaum {
    public static final ResourceKey<Structure> CLAVE = ResourceKey.create(Registries.STRUCTURE, silbertinte.Registro.id("riesenbaum"));
    /** Cuanto puede apartarse del centro para buscar suelo seco y llano. */
    private static final int BUSCA = 64, PASO = 16;

    /** Pie del arbol de cada mancha, por mundo. */
    private static final Map<RandomState, Map<Long, BlockPos>> SITIOS = new MapMaker().weakKeys().makeMap();

    /** Tierra firme y seca cerca del centro de la mancha: el primer sitio bueno, de dentro afuera. */
    public static BlockPos sitio(ChunkGenerator generador, LevelHeightAccessor alturas, RandomState estado, Haine.Mancha m) {
        var mundo = SITIOS.computeIfAbsent(estado, k -> new ConcurrentHashMap<>());
        Long clave = ChunkPos.pack(m.x(), m.z());
        BlockPos hecho = mundo.get(clave);
        if (hecho != null) return hecho;
        List<int[]> vueltas = new ArrayList<>();
        for (int dx = -BUSCA; dx <= BUSCA; dx += PASO)
            for (int dz = -BUSCA; dz <= BUSCA; dz += PASO) vueltas.add(new int[] {dx, dz});
        vueltas.sort(Comparator.comparingInt(d -> d[0] * d[0] + d[1] * d[1]));
        BlockPos mejor = null;
        int peor = Integer.MAX_VALUE;
        for (int[] d : vueltas) {
            int x = m.x() + d[0], z = m.z() + d[1], bajo = Integer.MAX_VALUE, alto = 0, mojado = 0;
            for (int[] o : new int[][] {{0, 0}, {6, 0}, {-6, 0}, {0, 6}, {0, -6}}) {
                int suelo = generador.getBaseHeight(x + o[0], z + o[1], Heightmap.Types.OCEAN_FLOOR_WG, alturas, estado);
                int cara = generador.getBaseHeight(x + o[0], z + o[1], Heightmap.Types.WORLD_SURFACE_WG, alturas, estado);
                if (cara != suelo || suelo <= generador.getSeaLevel()) mojado++;
                bajo = Math.min(bajo, suelo);
                alto = Math.max(alto, suelo);
            }
            int pega = mojado * 1000 + alto - bajo;
            if (pega < peor) {
                peor = pega;
                mejor = new BlockPos(x, bajo, z); // en la parte baja: en cuesta el pie se hunde en vez de flotar
            }
            if (pega <= 6) break;
        }
        mundo.put(clave, mejor);
        return mejor;
    }

    private static long semilla(long mundo, BlockPos pie) {
        return mundo ^ BlockPos.asLong(pie.getX(), 0, pie.getZ()) * 0x9E3779B97F4A7C15L;
    }

    // ---------- estructura ----------

    public static final class Estructura extends Structure {
        public static final MapCodec<Estructura> CODEC = simpleCodec(Estructura::new);

        public Estructura(StructureSettings ajustes) {
            super(ajustes);
        }

        @Override protected Optional<GenerationStub> findGenerationPoint(GenerationContext c) {
            ChunkPos chunk = c.chunkPos();
            Haine.Mancha m = Haine.mancha(c.randomState(), chunk.getMiddleBlockX(), chunk.getMiddleBlockZ());
            if (m == null || m.x() >> 4 != chunk.x() || m.z() >> 4 != chunk.z()) return Optional.empty();
            BlockPos pie = sitio(c.chunkGenerator(), c.heightAccessor(), c.randomState(), m);
            return Optional.of(new GenerationStub(pie, piezas -> piezas.addPiece(new Pieza(pie, semilla(c.seed(), pie)))));
        }

        @Override public StructureType<?> type() {
            return Welt.TIPO_ARBOL.get();
        }
    }

    public static final class Pieza extends StructurePiece {
        private final BlockPos pie;
        private final long semilla;
        private volatile Baumform forma;

        public Pieza(BlockPos pie, long semilla) {
            this(pie, semilla, new Baumform(semilla));
        }

        private Pieza(BlockPos pie, long semilla, Baumform forma) {
            super(Welt.PIEZA_ARBOL.get(), 0, forma.caja.moved(pie.getX(), pie.getY(), pie.getZ()));
            this.pie = pie;
            this.semilla = semilla;
            this.forma = forma;
        }

        public Pieza(StructurePieceSerializationContext contexto, CompoundTag tag) {
            super(Welt.PIEZA_ARBOL.get(), tag);
            pie = new BlockPos(tag.getIntOr("X", 0), tag.getIntOr("Y", 0), tag.getIntOr("Z", 0));
            semilla = tag.getLongOr("Semilla", 0);
        }

        @Override protected void addAdditionalSaveData(StructurePieceSerializationContext contexto, CompoundTag tag) {
            tag.putInt("X", pie.getX());
            tag.putInt("Y", pie.getY());
            tag.putInt("Z", pie.getZ());
            tag.putLong("Semilla", semilla);
        }

        public BlockPos pie() {
            return pie;
        }

        public Baumform forma() {
            Baumform f = forma;
            if (f == null) forma = f = new Baumform(semilla);
            return f;
        }

        @Override public void postProcess(WorldGenLevel level, StructureManager estructuras, ChunkGenerator generador, RandomSource azar,
                                          BoundingBox chunkBB, ChunkPos chunk, BlockPos referencia) {
            forma().dibujar(pie, chunkBB, (p, estado) -> {
                BlockState hay = level.getBlockState(p);
                if (estado.getBlock() instanceof LeavesBlock ? hay.canBeReplaced() || hay.is(BlockTags.LEAVES)
                    : hay.getDestroySpeed(level, p) >= 0 && !level.getBlockState(p).hasBlockEntity())
                    level.setBlock(p, estado, 2);
            });
        }
    }

    // ---------- colocacion ----------

    /** Arranca en el chunk del centro de cada mancha. */
    public static final class Colocacion implements StructurePlacement {
        public static final MapCodec<Colocacion> CODEC = MapCodec.unit(Colocacion::new);

        @Override public boolean isStructureChunk(ChunkGeneratorStructureState estado, int x, int z) {
            Haine.Mancha m = Haine.mancha(estado.randomState(), SectionPos.sectionToBlockCoord(x, 8), SectionPos.sectionToBlockCoord(z, 8));
            return m != null && m.x() >> 4 == x && m.z() >> 4 == z;
        }

        @Override public MapCodec<Colocacion> codec() {
            return CODEC;
        }
    }

    /** Despeja alrededor del fuste: los arboles de la decoracion no brotan a menos de {@code radio}. */
    public record Claro(int radio) implements PlacementFilter {
        public static final MapCodec<Claro> CODEC = com.mojang.serialization.Codec.INT.fieldOf("radius").xmap(Claro::new, Claro::radio);

        @Override public boolean shouldPlace(PlacementContext c, RandomSource azar, BlockPos p) {
            ServerLevel level = c.getLevel().getLevel();
            RandomState estado = level.getChunkSource().randomState();
            Haine.Mancha m = Haine.mancha(estado, p.getX(), p.getZ());
            if (m == null || !m.dentro(p.getX(), p.getZ())) return true;
            BlockPos pie = sitio(c.generator(), level, estado, m);
            long dx = p.getX() - pie.getX(), dz = p.getZ() - pie.getZ();
            return dx * dx + dz * dz > (long) radio * radio;
        }

        @Override public MapCodec<Claro> codec() {
            return CODEC;
        }
    }

    // ---------- /locate ----------

    /** El arbol mas cercano. Vanilla solo sabe buscar sus dos tipos de colocacion. */
    public static @Nullable Pair<BlockPos, Holder<Structure>> buscar(ServerLevel level, Holder<Structure> estructura, BlockPos desde) {
        RandomState estado = level.getChunkSource().randomState();
        BlockPos mejor = null;
        double cerca = Double.MAX_VALUE;
        // anillos de celdas hasta que el siguiente ya no pueda mejorar lo hallado
        for (int anillo = 0; anillo <= 8 && (anillo - 1) * (double) Haine.CELDA < cerca; anillo++)
            for (int cx = -anillo; cx <= anillo; cx++)
                for (int cz = -anillo; cz <= anillo; cz++) {
                    if (Math.max(Math.abs(cx), Math.abs(cz)) != anillo) continue;
                    Haine.Mancha m = Haine.mancha(estado, desde.getX() + cx * Haine.CELDA, desde.getZ() + cz * Haine.CELDA);
                    if (m == null || Math.hypot(m.x() - desde.getX(), m.z() - desde.getZ()) - 2 * BUSCA > cerca) continue;
                    var chunk = level.getChunk(m.x() >> 4, m.z() >> 4, ChunkStatus.STRUCTURE_STARTS);
                    StructureStart inicio = level.structureManager().getStartForStructure(estructura.value(), chunk);
                    if (inicio == null || !inicio.isValid() || !(inicio.getPieces().getFirst() instanceof Pieza pieza)) continue;
                    double d = Math.hypot(pieza.pie().getX() - desde.getX(), pieza.pie().getZ() - desde.getZ());
                    if (d < cerca) {
                        cerca = d;
                        mejor = pieza.pie();
                    }
                }
        return mejor == null ? null : Pair.of(mejor, estructura);
    }

    private Riesenbaum() {}
}
