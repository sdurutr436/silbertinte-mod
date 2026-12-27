package silbertinte.alchemie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Registro;
import silbertinte.rohre.Anschluss;

/**
 * Alambique de dos bloques. Abajo, hornillo y deposito; arriba, caldera, embudo y valvula.
 * La entidad esta solo en la mitad de abajo.
 */
public class Dekanter extends BaseEntityBlock implements WorldlyContainerHolder, Anschluss {
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    /** Cuanto liquido se ve en el deposito. */
    public static final IntegerProperty NIVEL = IntegerProperty.create("nivel", 0, 3);
    /** De que color es: lo que deja salir la valvula. */
    public static final EnumProperty<Element> FARBE = EnumProperty.create("farbe", Element.class);

    private static final Map<Direction, VoxelShape> ABAJO = Shapes.rotateHorizontal(Block.box(0, 0, 3, 16, 16, 16));
    private static final Map<Direction, VoxelShape> ARRIBA = Shapes.rotateHorizontal(Block.box(0, 0, 3, 16, 14, 16));

    public Dekanter(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(HALF, DoubleBlockHalf.LOWER).setValue(FACING, Direction.NORTH)
            .setValue(LIT, false).setValue(NIVEL, 0).setValue(FARBE, Element.SILBER));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(HALF, FACING, LIT, NIVEL, FARBE); }

    private static boolean arriba(BlockState s) { return s.getValue(HALF) == DoubleBlockHalf.UPPER; }

    /** La posicion de la mitad de abajo, que es la que tiene la entidad. */
    private static BlockPos base(BlockState s, BlockPos pos) { return arriba(s) ? pos.below() : pos; }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return (arriba(s) ? ARRIBA : ABAJO).get(s.getValue(FACING));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockPos pos = ctx.getClickedPos();
        Level level = ctx.getLevel();
        if (pos.getY() >= level.getMaxY() || !level.getBlockState(pos.above()).canBeReplaced(ctx)) return null;
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity by, ItemStack stack) {
        level.setBlockAndUpdate(pos.above(), state.setValue(HALF, DoubleBlockHalf.UPPER));
    }

    /** Si falta una mitad, cae la otra. */
    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction hacia,
                                     BlockPos vecino, BlockState otro, RandomSource r) {
        if (hacia == (arriba(state) ? Direction.DOWN : Direction.UP) && !(otro.is(this) && otro.getValue(HALF) != state.getValue(HALF)))
            return Blocks.AIR.defaultBlockState();
        return super.updateShape(state, level, ticks, pos, hacia, vecino, otro, r);
    }

    /** En creativo, romper arriba no debe soltar el objeto de abajo. */
    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide() && player.preventsBlockDrops() && arriba(state) && level.getBlockState(pos.below()).is(this)) {
            level.setBlock(pos.below(), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override protected BlockState rotate(BlockState s, Rotation r) { return s.setValue(FACING, r.rotate(s.getValue(FACING))); }

    @Override protected BlockState mirror(BlockState s, Mirror m) { return s.rotate(m.getRotation(s.getValue(FACING))); }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return arriba(state) ? null : new DekanterEntity(pos, state); }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> tipo) {
        return level.isClientSide() ? null : createTickerHelper(tipo, Alchemie.DEKANTER_ENTIDAD.get(), DekanterEntity::tick);
    }

    /** Las tuberias entran por detras y por los lados; arriba y abajo son de las tolvas. */
    @Override
    public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) {
        return cara.getAxis().isHorizontal() && cara != estado.getValue(FACING);
    }

    /** Tolvas: la mitad de arriba solo da paso al embudo. */
    @Override
    public @Nullable WorldlyContainer getContainer(BlockState state, LevelAccessor level, BlockPos pos) {
        if (!(level.getBlockEntity(base(state, pos)) instanceof DekanterEntity d)) return null;
        return arriba(state) ? d.embudo() : d;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                          InteractionHand hand, BlockHitResult hit) {
        if (!(level.getBlockEntity(base(state, pos)) instanceof DekanterEntity d)) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        boolean vacio = stack.is(Registro.objeto("tintero"));
        Element tinta = tinta(stack);
        if (!vacio && tinta == null) {
            boolean esencia = DekanterEntity.destilable(stack), arde = HornilloEntity.combustible(stack);
            if (!esencia && !arde) return InteractionResult.PASS;
            if (!level.isClientSide()) {
                Entdeckung.descubrir(player, "cobre/dekanter");
                // lo que sirve para las dos cosas va segun la mitad que se use
                int ranura = esencia && (!arde || arriba(state)) ? DekanterEntity.EMBUDO : DekanterEntity.HORNILLO;
                if (Alchemie.meter(d, ranura, stack, player.hasInfiniteMaterials())) sonar(level, pos, SoundEvents.ITEM_PICKUP);
                else aviso(player, ranura == DekanterEntity.EMBUDO ? "ocupado" : "hornillo_ocupado");
            }
            return InteractionResult.SUCCESS;
        }
        if (!level.isClientSide()) {
            Entdeckung.descubrir(player, "cobre/dekanter");
            Element nueva = d.essenz.verter(tinta, d.valvula());
            if (nueva == null) aviso(player, "falta_esencia");
            else {
                Item item = Registro.objeto("tinta_" + nueva.getSerializedName());
                ItemStack resultado = new ItemStack(item);
                // al adherir se conservan los trazos gastados, para que no sirva de recarga
                if (!vacio) resultado.setDamageValue(stack.getDamageValue());
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, resultado, false));
                d.cambiado();
                sonar(level, pos, SoundEvents.BOTTLE_FILL);
                if (nueva == Element.SILBER) Entdeckung.descubrir(player, "silbertinte");
                Entdeckung.descubrir(player, "element/" + nueva.getSerializedName());
            }
        }
        return InteractionResult.SUCCESS;
    }

    /** Arriba, la valvula; abajo, dice lo que hay. Agachado, devuelve lo del embudo y luego el combustible. */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide() || !(level.getBlockEntity(base(state, pos)) instanceof DekanterEntity d)) return InteractionResult.SUCCESS;
        Entdeckung.descubrir(player, "cobre/dekanter");
        if (player.isSecondaryUseActive() && !d.isEmpty()) {
            ItemStack sacado = d.removeItemNoUpdate(d.getItem(DekanterEntity.EMBUDO).isEmpty() ? DekanterEntity.HORNILLO : DekanterEntity.EMBUDO);
            if (!player.getInventory().add(sacado)) Block.popResource(level, pos, sacado);
            d.setChanged();
            sonar(level, pos, SoundEvents.ITEM_PICKUP);
        } else if (arriba(state)) {
            girarValvula(level, pos, player, d);
        } else {
            player.sendOverlayMessage(contenido(d));
        }
        return InteractionResult.SUCCESS;
    }

    private static void girarValvula(Level level, BlockPos pos, Player player, DekanterEntity d) {
        Element elegido = d.girar();
        Element sale = d.sale();
        if (sale == null) aviso(player, "valvula_vacia");
        else {
            MutableComponent que = sale.nombre().append(" " + d.essenz.disponible(sale));
            player.sendOverlayMessage(Component.translatable("silbertinte.dekanter." + (elegido == null ? "valvula_auto" : "valvula"), que));
            sonar(level, pos, SoundEvents.COPPER_TRAPDOOR_OPEN);
        }
    }

    private static Component contenido(DekanterEntity d) {
        List<MutableComponent> partes = new ArrayList<>();
        for (Element e : Element.values())
            if (d.essenz.cantidad(e) > 0) partes.add(e.nombre().append(" " + d.essenz.cantidad(e)));
        MutableComponent texto = partes.isEmpty() ? Component.translatable("silbertinte.dekanter.vacio")
            : Component.translatable("silbertinte.dekanter.contiene", Alchemie.lista(partes));
        ItemStack espera = d.getItem(DekanterEntity.EMBUDO), fuego = d.getItem(DekanterEntity.HORNILLO);
        if (!espera.isEmpty()) texto.append(" | ").append(espera.getHoverName()).append(" x" + espera.getCount());
        return texto.append(" | ").append(combustible(fuego, d.encendido()));
    }

    static Component combustible(ItemStack s, boolean arde) {
        return s.isEmpty() ? Component.translatable("silbertinte.dekanter." + (arde ? "ardiendo" : "sin_combustible"))
            : Component.translatable("silbertinte.dekanter.combustible", s.getHoverName().copy().append(" x" + s.getCount()));
    }

    /** Fuego y chisporroteo en la boca del hornillo, que mira hacia FACING. */
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource r) {
        if (!state.getValue(LIT)) return;
        double x = pos.getX() + .5, y = pos.getY() + .24, z = pos.getZ() + .5;
        if (r.nextInt(8) == 0) level.playLocalSound(x, y, z, SoundEvents.FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 1, 1, false);
        Direction d = state.getValue(FACING), lado = d.getClockWise();
        // la boca esta a un lado y por delante del centro del bloque
        double h = 3.25 / 16 + (r.nextDouble() - .5) * .22, f = 3.6 / 16;
        double px = x + d.getStepX() * f + lado.getStepX() * h, pz = z + d.getStepZ() * f + lado.getStepZ() * h;
        level.addParticle(ParticleTypes.SMALL_FLAME, px, y + r.nextDouble() * .08, pz, 0, .004, 0);
        if (r.nextInt(3) == 0) level.addParticle(ParticleTypes.SMOKE, px, y + .2, pz, 0, .02, 0);
    }

    /** El elemento de un tintero lleno, o null si no lo es. */
    private static Element tinta(ItemStack s) {
        for (Element e : Element.values())
            if (!s.isEmpty() && s.is(Registro.objeto("tinta_" + e.getSerializedName()))) return e;
        return null;
    }

    private static void aviso(Player p, String clave) { p.sendOverlayMessage(Component.translatable("silbertinte.dekanter." + clave)); }

    static void sonar(Level level, BlockPos pos, SoundEvent s) { level.playSound(null, pos, s, SoundSource.BLOCKS, .7F, 1); }
}
