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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.alchemie.Kristall;
import silbertinte.alchemie.Kristall.Roca;

public record Kristalle() implements Feature {
    public static final MapCodec<Kristalle> CODEC = MapCodec.unit(Kristalle::new);
    private static final List<Element> PRIMARIOS = Arrays.stream(Element.values()).filter(Element::primario).toList();
    private static final int ALCANCE = 60; // por encima y por debajo de su altura

    @Override public MapCodec<Kristalle> codec() { return CODEC; }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        for (int i = 0; i < 12; i++) {
            BlockPos pos = origin.below(i);
            Direction d = apoyo(level, pos, random);
            if (d == null) continue;
            Element e = elegir(pos.getY(), level.getBlockState(pos.relative(d.getOpposite())), random);
            colocar(level, pos, d, e);
            for (int n = random.nextInt(3); n > 0; n--) {
                BlockPos otro = pos.offset(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
                Direction o = apoyo(level, otro, random);
                if (o != null) colocar(level, otro, o, e);
            }
            return true;
        }
        return false;
    }

    static @Nullable Direction apoyo(WorldGenLevel level, BlockPos pos, RandomSource random) { // null si no hay hueco o roca
        if (!level.getBlockState(pos).isAir()) return null;
        for (Direction d : Util.shuffledCopy(Direction.values(), random)) {
            BlockPos p = pos.relative(d.getOpposite());
            BlockState s = level.getBlockState(p);
            if ((s.is(BlockTags.BASE_STONE_OVERWORLD) || delBosque(s)) && s.isFaceSturdy(level, p, d)) return d;
        }
        return null;
    }

    static void colocar(WorldGenLevel level, BlockPos pos, Direction d, Element e) {
        level.setBlock(pos, Registro.bloque("kristall_" + e.getSerializedName()).defaultBlockState().setValue(Kristall.FACING, d)
            .setValue(Kristall.ROCA, Roca.de(level.getBlockState(pos.relative(d.getOpposite())))), 2);
    }

    private static boolean delBosque(BlockState s) { return s.is(Welt.BLAUGRAS.get()) || s.is(Welt.BLAUERDE.get()); }

    static Element elegir(int y, BlockState roca, RandomSource random) { // en el bosque de plata, todos por igual
        int[] pesos = PRIMARIOS.stream().mapToInt(e -> delBosque(roca) ? 1 : peso(e, y, Roca.de(roca))).toArray();
        int total = Arrays.stream(pesos).sum(), n = total == 0 ? 0 : random.nextInt(total);
        if (total == 0) return y > 0 ? Element.WIND : Element.FEUER; // cumbres, fuera de todo alcance
        int i = 0;
        while ((n -= pesos[i]) >= 0) i++;
        return PRIMARIOS.get(i);
    }

    private static int peso(Element e, int y, Roca roca) { // cuatro veces mas en su roca
        return switch (e) {
            case WIND -> peso(75, Roca.ANDESITE, y, roca);
            case LICHT -> peso(50, Roca.DIORITE, y, roca);
            case WASSER -> peso(30, null, y, roca);
            case ERDE -> peso(10, Roca.GRANITE, y, roca);
            case ORDNUNG -> peso(-10, null, y, roca);
            case ZERFALL -> peso(-35, Roca.TUFF, y, roca);
            case FEUER -> peso(-55, null, y, roca);
            default -> 0;
        };
    }

    private static int peso(int altura, @Nullable Roca suya, int y, Roca roca) {
        return Math.max(0, ALCANCE - Math.abs(y - altura)) * (suya == roca ? 4 : 1);
    }
}
