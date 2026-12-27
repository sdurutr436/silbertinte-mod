package silbertinte.welt;

import com.mojang.serialization.MapCodec;
import java.util.Arrays;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import silbertinte.Element;
import silbertinte.Registro;

/** Un cristal de un elemento primario al azar, pegado a suelo, pared o techo de roca. */
public record Kristalle() implements Feature {
    public static final MapCodec<Kristalle> CODEC = MapCodec.unit(Kristalle::new);
    private static final List<Element> PRIMARIOS = Arrays.stream(Element.values()).filter(Element::primario).toList();

    @Override public MapCodec<Kristalle> codec() { return CODEC; }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        Element e = PRIMARIOS.get(random.nextInt(PRIMARIOS.size()));
        Block cristal = Registro.bloque("kristall_" + e.getSerializedName());
        if (cristal == null || cristal == Blocks.AIR) return false;
        // Baja hasta 12 bloques buscando un hueco con roca al lado
        for (int i = 0; i < 12; i++)
            if (colocar(level, origin.below(i), cristal, random)) return true;
        return false;
    }

    static boolean colocar(WorldGenLevel level, BlockPos pos, Block cristal, RandomSource random) {
        if (!level.getBlockState(pos).isAir()) return false;
        for (Direction d : Util.shuffledCopy(Direction.values(), random)) {
            BlockPos apoyo = pos.relative(d.getOpposite());
            BlockState s = level.getBlockState(apoyo);
            if (!(s.is(BlockTags.BASE_STONE_OVERWORLD) || s.is(Welt.BLAUGRAS.get()) || s.is(Welt.BLAUERDE.get()))
                || !s.isFaceSturdy(level, apoyo, d)) continue;
            BlockState nuevo = cristal.defaultBlockState();
            if (nuevo.hasProperty(BlockStateProperties.FACING)) nuevo = nuevo.setValue(BlockStateProperties.FACING, d);
            level.setBlock(pos, nuevo, 2);
            return true;
        }
        return false;
    }
}
