package silbertinte.welt;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/** Cambia tierra y hierba por las azules en las columnas del chunk que caen en el Silberhain. */
public record BlauerBoden() implements Feature {
    public static final MapCodec<BlauerBoden> CODEC = MapCodec.unit(BlauerBoden::new);
    private static final int HONDO = 32;

    @Override public MapCodec<BlauerBoden> codec() { return CODEC; }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int x0 = origin.getX() & ~15, z0 = origin.getZ() & ~15;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = x0; x < x0 + 16; x++)
            for (int z = z0; z < z0 + 16; z++) {
                int cima = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                for (int y = cima - 1; y >= cima - HONDO && y >= level.getMinY(); y--) {
                    pos.set(x, y, z);
                    if (level.getBiome(pos).is(Welt.SILBERHAIN)) azular(level, pos);
                }
            }
        return true;
    }

    static void azular(WorldGenLevel level, BlockPos pos) {
        BlockState s = level.getBlockState(pos);
        if (s.is(Blocks.GRASS_BLOCK))
            level.setBlock(pos, Welt.BLAUGRAS.get().defaultBlockState().setValue(SnowyBlock.SNOWY, s.getValue(SnowyBlock.SNOWY)), 2);
        else if (s.is(Blocks.DIRT) || s.is(Blocks.COARSE_DIRT) || s.is(Blocks.ROOTED_DIRT) || s.is(Blocks.PODZOL))
            level.setBlock(pos, Welt.BLAUERDE.get().defaultBlockState(), 2);
    }
}
