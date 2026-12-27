package silbertinte.rohre;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.Element;

/** Tuberia de cobre: se une por sus seis caras a otras tuberias y a los bloques Anschluss. */
public class RohrBlock extends Block {
    static final Map<Direction, BooleanProperty> LADOS = PipeBlock.PROPERTY_BY_DIRECTION;
    /** Forma por combinacion de brazos (un bit por direccion). */
    private static final VoxelShape[] FORMAS = new VoxelShape[64];

    static {
        for (int bits = 0; bits < 64; bits++) {
            VoxelShape f = Block.box(5, 5, 5, 11, 11, 11);
            for (Direction d : Direction.values())
                if ((bits & 1 << d.ordinal()) != 0)
                    f = Shapes.or(f, Block.box(
                        d == Direction.WEST ? 0 : d == Direction.EAST ? 8 : 6, d == Direction.DOWN ? 0 : d == Direction.UP ? 8 : 6,
                        d == Direction.NORTH ? 0 : d == Direction.SOUTH ? 8 : 6,
                        d == Direction.EAST ? 16 : d == Direction.WEST ? 8 : 10, d == Direction.UP ? 16 : d == Direction.DOWN ? 8 : 10,
                        d == Direction.SOUTH ? 16 : d == Direction.NORTH ? 8 : 10));
            FORMAS[bits] = f;
        }
    }

    public RohrBlock(Properties props) {
        super(props);
        BlockState s = stateDefinition.any();
        for (BooleanProperty p : LADOS.values()) s = s.setValue(p, false);
        registerDefaultState(s);
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        LADOS.values().forEach(b::add);
    }

    /** Si la tinta de ese elemento puede atravesar esta pieza. */
    boolean deja(BlockState s, Element e) { return true; }

    private static boolean unido(BlockGetter level, BlockPos vecino, BlockState s, Direction hacia) {
        return s.getBlock() instanceof RohrBlock
            || s.getBlock() instanceof Anschluss a && a.conecta(level, vecino, s, hacia.getOpposite());
    }

    BlockState unir(BlockState s, BlockGetter level, BlockPos pos) {
        for (Direction d : Direction.values()) {
            BlockPos q = pos.relative(d);
            s = s.setValue(LADOS.get(d), unido(level, q, level.getBlockState(q), d));
        }
        return s;
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return unir(defaultBlockState(), ctx.getLevel(), ctx.getClickedPos());
    }

    /** Puesta por orden o por codigo tambien se une. */
    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState antes, boolean porPiston) {
        BlockState unida = unir(state, level, pos);
        if (unida != state) level.setBlock(pos, unida, Block.UPDATE_ALL);
    }

    @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction d, BlockPos vecino, BlockState estadoVecino, RandomSource random) {
        return state.setValue(LADOS.get(d), unido(level, vecino, estadoVecino, d));
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        int bits = 0;
        for (Direction d : Direction.values()) if (s.getValue(LADOS.get(d))) bits |= 1 << d.ordinal();
        return FORMAS[bits];
    }

    @Override protected boolean propagatesSkylightDown(BlockState s) { return true; }
}
