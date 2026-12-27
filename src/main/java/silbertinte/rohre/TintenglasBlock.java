package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Essenz;
import silbertinte.Registro;

/** Bote de vidrio que guarda un solo elemento y se llena por la tapa. */
public class TintenglasBlock extends BaseEntityBlock implements Anschluss {
    public static final EnumProperty<Element> ELEMENTO = EnumProperty.create("element", Element.class);
    public static final IntegerProperty NIVEL = IntegerProperty.create("nivel", 0, 8);
    public static final BooleanProperty ETIQUETA = BooleanProperty.create("etiqueta");
    public static final EnumProperty<Direction> FRENTE = HorizontalDirectionalBlock.FACING;
    /** Si baja una tuberia a su tapa. */
    public static final BooleanProperty TUBO = BooleanProperty.create("tubo");
    private static final VoxelShape FORMA = Shapes.or(Block.box(2, 0, 2, 14, 11, 14), Block.box(3, 11, 3, 13, 14, 13));
    private static final VoxelShape CON_TUBO = Shapes.or(FORMA, Block.box(6, 14, 6, 10, 16, 10));

    public TintenglasBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(ELEMENTO, Element.SILBER).setValue(NIVEL, 0)
            .setValue(ETIQUETA, false).setValue(FRENTE, Direction.NORTH).setValue(TUBO, false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(ELEMENTO, NIVEL, ETIQUETA, FRENTE, TUBO); }

    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) { return cara == Direction.UP; }

    @Override public int recibir(ServerLevel level, BlockPos pos, Element e, int n) {
        return level.getBlockEntity(pos) instanceof TintenglasEntity g ? g.sumar(e, n) : 0;
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new TintenglasEntity(pos, state); }

    private static boolean tubo(BlockState arriba) { return arriba.getBlock() instanceof RohrBlock; }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FRENTE, ctx.getHorizontalDirection().getOpposite())
            .setValue(TUBO, tubo(ctx.getLevel().getBlockState(ctx.getClickedPos().above())));
    }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState antes, boolean porPiston) {
        boolean t = tubo(level.getBlockState(pos.above()));
        if (state.getValue(TUBO) != t) level.setBlock(pos, state.setValue(TUBO, t), Block.UPDATE_ALL);
    }

    @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction d, BlockPos vecino, BlockState estadoVecino, RandomSource random) {
        return d == Direction.UP ? state.setValue(TUBO, tubo(estadoVecino)) : state;
    }

    @Override public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity quien, ItemStack s) {
        if (level.isClientSide()) return;
        if (level.getBlockEntity(pos) instanceof TintenglasEntity g) g.actualizar();
        if (quien instanceof Player p) Entdeckung.descubrir(p, "tintenglas");
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return s.getValue(TUBO) ? CON_TUBO : FORMA;
    }

    @Override protected boolean propagatesSkylightDown(BlockState s) { return true; }

    @Override protected float getShadeBrightness(BlockState s, BlockGetter l, BlockPos p) { return 1; }

    @Override protected boolean hasAnalogOutputSignal(BlockState s) { return true; }

    @Override protected int getAnalogOutputSignal(BlockState s, Level level, BlockPos pos, Direction d) {
        return level.getBlockEntity(pos) instanceof TintenglasEntity g && g.menge() > 0 ? 1 + g.menge() * 14 / TintenglasEntity.TOPE : 0;
    }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        Element tinta = Rohre.tinta(stack);
        boolean vacio = stack.is(Registro.objeto("tintero")), papel = stack.is(Items.PAPER);
        // con otra cosa (una tuberia, por ejemplo) se usa el objeto como siempre
        if (tinta == null && !vacio && !papel || !player.mayBuild()) return InteractionResult.PASS;
        if (!(level.getBlockEntity(pos) instanceof TintenglasEntity g)) return InteractionResult.PASS;
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        Entdeckung.descubrir(player, "tintenglas");
        if (papel) etiquetar(g, stack, level, pos, player, hit);
        else llenar(g, stack, tinta, level, pos, player, hand);
        return InteractionResult.SUCCESS;
    }

    private static void etiquetar(TintenglasEntity g, ItemStack papel, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (g.etikett()) {
            aviso(player, "reservado", g.element().nombre());
            return;
        }
        Element otra = Rohre.tinta(player.getOffhandItem());
        Element e = g.element() != null ? g.element() : otra;
        if (e == null) aviso(player, "sin_tinta");
        else if (otra != null && otra != e) aviso(player, "otra");
        else {
            Direction cara = hit.getDirection().getAxis().isHorizontal() ? hit.getDirection() : player.getDirection().getOpposite();
            level.setBlock(pos, level.getBlockState(pos).setValue(FRENTE, cara), Block.UPDATE_ALL);
            g.etiquetar(e);
            papel.consume(1, player);
            sonar(level, pos, SoundEvents.ITEM_FRAME_ADD_ITEM);
            aviso(player, "reservado", e.nombre());
        }
    }

    /** Un tintero vacio o una tinta sacan tinta del bote; nada la mete, para no perderla sin querer. */
    private static void llenar(TintenglasEntity g, ItemStack stack, @Nullable Element tinta, Level level, BlockPos pos, Player player, InteractionHand hand) {
        Element dentro = g.element(), sale = null;
        if (dentro != null) {
            if (tinta == null) sale = dentro == Element.SILBER ? dentro : null;
            else if (tinta == Element.SILBER) sale = dentro == Element.SILBER ? null : dentro;
            else sale = Element.mezclar(tinta, dentro);
        }
        if (sale == null) aviso(player, "no");
        else if (!g.gastar(Essenz.COSTE)) aviso(player, "falta");
        else {
            ItemStack frasco = new ItemStack(Registro.objeto("tinta_" + sale.getSerializedName()));
            // cambiar de color conserva los trazos gastados: no es una recarga
            if (tinta != null) frasco.setDamageValue(stack.getDamageValue());
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, frasco, false));
            sonar(level, pos, SoundEvents.BOTTLE_FILL);
            Entdeckung.descubrir(player, "element/" + sale.getSerializedName());
        }
    }

    /** Con la mano vacia dice lo que hay; agachado, quita la etiqueta. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof TintenglasEntity g) {
            Entdeckung.descubrir(player, "tintenglas");
            if (player.isSecondaryUseActive() && g.etikett() && player.mayBuild()) {
                g.quitarEtiqueta();
                if (!player.hasInfiniteMaterials()) player.getInventory().placeItemBackInInventory(new ItemStack(Items.PAPER), Prediction.SERVER_ONLY);
                sonar(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
            }
            Element e = g.element();
            MutableComponent texto = g.menge() == 0 ? Component.translatable("silbertinte.tintenglas.vacio")
                : Component.translatable("silbertinte.tintenglas.contiene", e.nombre(), g.menge(), TintenglasEntity.TOPE);
            if (g.etikett()) texto.append(" | ").append(Component.translatable("silbertinte.tintenglas.reservado", e.nombre()));
            player.sendOverlayMessage(texto);
        }
        return InteractionResult.SUCCESS;
    }

    private static void aviso(Player p, String clave, Object... datos) {
        p.sendOverlayMessage(Component.translatable("silbertinte.tintenglas." + clave, datos));
    }

    private static void sonar(Level level, BlockPos pos, SoundEvent s) { level.playSound(null, pos, s, SoundSource.BLOCKS, .7F, 1); }
}
