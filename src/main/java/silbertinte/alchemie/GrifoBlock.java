package silbertinte.alchemie;

import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Essenz;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.rohre.Anschluss;
import silbertinte.rohre.Rohre;
import silbertinte.rohre.Rohrnetz;
import silbertinte.rohre.Vasija;

/** Grifo: la unica forma basica de sacar un liquido. Va en el costado de un recipiente y cae a la mano, al bote o a la tuberia de abajo. */
public class GrifoBlock extends Block implements Anschluss {
    /** Hacia donde asoma; el recipiente esta detras. */
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty ABIERTO = BooleanProperty.create("abierto");
    private static final Map<Direction, VoxelShape> FORMAS = Shapes.rotateHorizontal(Block.box(5, 3, 7, 11, 13, 16));

    public GrifoBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH).setValue(ABIERTO, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(FACING, ABIERTO); }

    private static @Nullable Vasija detras(LevelReader level, BlockPos pos, BlockState s) {
        return level.getBlockEntity(pos.relative(s.getValue(FACING).getOpposite())) instanceof Vasija v ? v : null;
    }

    @Override protected boolean canSurvive(BlockState s, LevelReader level, BlockPos pos) { return detras(level, pos, s) != null; }

    @Override public @Nullable BlockState getStateForPlacement(BlockPlaceContext ctx) {
        for (Direction d : ctx.getNearestLookingDirections()) {
            if (d.getAxis().isVertical()) continue;
            BlockState s = defaultBlockState().setValue(FACING, d.getOpposite());
            if (s.canSurvive(ctx.getLevel(), ctx.getClickedPos())) return s;
        }
        return null;
    }

    @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction d, BlockPos vecino, BlockState estadoVecino, RandomSource random) {
        return d == state.getValue(FACING).getOpposite() && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override protected BlockState rotate(BlockState s, Rotation r) { return s.setValue(FACING, r.rotate(s.getValue(FACING))); }

    @Override protected BlockState mirror(BlockState s, Mirror m) { return s.rotate(m.getRotation(s.getValue(FACING))); }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return FORMAS.get(s.getValue(FACING)); }

    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) { return cara == Direction.DOWN; }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource r) {
        if (!state.getValue(ABIERTO)) return;
        level.scheduleTick(pos, this, 10);
        Vasija v = detras(level, pos, state);
        if (v == null || v.liquido() == null || v.menge() == 0) return;
        Liquido que = v.liquido();
        int dado = Rohrnetz.empujar(level, List.of(pos), que, Math.min(Essenz.COSTE, v.menge()));
        if (dado == 0) return;
        v.gastar(dado);
        level.sendParticles(new DustParticleOptions(que.color, .8F), pos.getX() + .5, pos.getY() + .1, pos.getZ() + .5, 3, .03, .1, .03, 0);
    }

    /** Con un tintero, una tinta o un cubo se sirve aunque este cerrado. */
    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!stack.is(Items.BUCKET) && !stack.is(Registro.objeto("tintero")) && Rohre.tinta(stack) == null) return InteractionResult.PASS;
        if (!level.isClientSide()) servir(stack, state, level, pos, player, hand);
        return InteractionResult.SUCCESS;
    }

    private static void servir(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand) {
        Entdeckung.descubrir(player, "cobre/grifo");
        Vasija v = detras(level, pos, state);
        Liquido dentro = v == null || v.menge() == 0 ? null : v.liquido();
        if (dentro == null) {
            aviso(player, "vacio");
            return;
        }
        ItemStack sale = llenar(stack, dentro);
        int n = stack.is(Items.BUCKET) ? Rohre.CUBO : Essenz.COSTE;
        if (sale.isEmpty()) aviso(player, stack.is(Registro.objeto("tintero")) ? "base" : "no");
        else if (!v.gastar(n)) aviso(player, "falta");
        else {
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, sale, false));
            Dekanter.sonar(level, pos, n == Rohre.CUBO ? SoundEvents.BUCKET_FILL : SoundEvents.BOTTLE_FILL);
            Element e = Rohre.tinta(sale);
            if (e == Element.SILBER) Entdeckung.descubrir(player, "silbertinte");
            if (e != null) Entdeckung.descubrir(player, "element/" + e.getSerializedName());
        }
    }

    /** Lo que sale al poner ese recipiente bajo el chorro; vacio si no pega. */
    static ItemStack llenar(ItemStack en, Liquido chorro) {
        Element e = chorro.element, tinta = Rohre.tinta(en), sale;
        if (en.is(Items.BUCKET)) return e == null ? new ItemStack(Items.WATER_BUCKET) : ItemStack.EMPTY;
        if (tinta == null) {
            if (e == null) return new ItemStack(Registro.objeto("tintero_agua"));
            sale = e == Element.SILBER ? e : null; // sin la base de plata, ningun elemento se queda en el tintero
        } else if (e == null) sale = null;
        else if (tinta == Element.SILBER) sale = e == Element.SILBER ? null : e;
        else sale = Element.mezclar(tinta, e);
        if (sale == null) return ItemStack.EMPTY;
        ItemStack frasco = new ItemStack(Registro.objeto("tinta_" + sale.getSerializedName()));
        // cambiar de color conserva los trazos gastados: no es una recarga
        if (tinta != null) frasco.setDamageValue(en.getDamageValue());
        return frasco;
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.mayBuild()) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            boolean abierto = !state.getValue(ABIERTO);
            level.setBlock(pos, state.setValue(ABIERTO, abierto), Block.UPDATE_ALL);
            if (abierto) level.scheduleTick(pos, this, 5);
            Dekanter.sonar(level, pos, SoundEvents.COPPER_TRAPDOOR_OPEN);
            Entdeckung.descubrir(player, "cobre/grifo");
            aviso(player, abierto ? "abierto" : "cerrado");
        }
        return InteractionResult.SUCCESS;
    }

    private static void aviso(Player p, String clave) { p.sendOverlayMessage(Component.translatable("silbertinte.grifo." + clave)); }
}
