package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.rohre.Anschluss;
import silbertinte.rohre.Rohre;

/** Alambique de cobre: va sobre un hornillo, su visor dice cuanta agua queda y la tinta solo sale con un grifo. */
public class AlambiqueBlock extends BaseEntityBlock implements Anschluss {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    /** Agua en el visor, de tronco en tronco. */
    public static final IntegerProperty AGUA = IntegerProperty.create("agua", 0, 8);
    public static final IntegerProperty TINTA = IntegerProperty.create("tinta", 0, 4);
    public static final EnumProperty<Element> FARBE = Dekanter.FARBE;
    private static final VoxelShape FORMA = Block.box(2, 0, 2, 14, 16, 14);

    public AlambiqueBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(AGUA, 0).setValue(TINTA, 0).setValue(FARBE, Element.SILBER));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) { b.add(FACING, AGUA, TINTA, FARBE); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override protected BlockState rotate(BlockState s, Rotation r) { return s.setValue(FACING, r.rotate(s.getValue(FACING))); }

    @Override protected BlockState mirror(BlockState s, Mirror m) { return s.rotate(m.getRotation(s.getValue(FACING))); }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return FORMA; }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new AlambiqueEntity(pos, state); }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> tipo) {
        return level.isClientSide() ? null : createTickerHelper(tipo, Alchemie.ALAMBIQUE_ENTIDAD.get(), AlambiqueEntity::tick);
    }

    /** El agua entra por detras y por los lados. */
    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) {
        return cara.getAxis().isHorizontal() && cara != estado.getValue(FACING);
    }

    @Override public int recibir(ServerLevel level, BlockPos pos, Liquido e, int n) {
        return e == Liquido.AGUA && level.getBlockEntity(pos) instanceof AlambiqueEntity a ? a.echarAgua(n) : 0;
    }

    @Override protected boolean hasAnalogOutputSignal(BlockState s) { return true; }

    /** Un comparador lee el visor. */
    @Override protected int getAnalogOutputSignal(BlockState s, Level level, BlockPos pos, Direction d) { return s.getValue(AGUA); }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                                    InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        boolean agua = Rohre.agua(stack) > 0, madera = AlambiqueEntity.da(stack) > 0;
        boolean tintero = stack.is(Registro.objeto("tintero")) || Rohre.tinta(stack) != null;
        if (!agua && !madera && !tintero || !(level.getBlockEntity(pos) instanceof AlambiqueEntity a)) return InteractionResult.PASS;
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        Entdeckung.descubrir(player, "cobre/alambique");
        if (tintero) aviso(player, "grifo");
        else if (agua ? Rohre.verterAgua(level, pos, player, hand, a::echarAgua) : a.meter(stack, player.hasInfiniteMaterials())) {
            if (madera) Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
            player.sendOverlayMessage(contenido(a));
        } else aviso(player, agua ? "lleno" : a.madera().isEmpty() ? "otra_tinta" : "ocupado");
        return InteractionResult.SUCCESS;
    }

    /** Dice cuanta agua queda y para cuantos troncos da; agachado, devuelve lo que espera dentro. */
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof AlambiqueEntity a)) return InteractionResult.SUCCESS;
        Entdeckung.descubrir(player, "cobre/alambique");
        if (player.isSecondaryUseActive() && !a.madera().isEmpty()) {
            ItemStack s = a.sacarMadera();
            if (!player.getInventory().add(s)) Block.popResource(level, pos, s);
            Dekanter.sonar(level, pos, SoundEvents.ITEM_PICKUP);
        }
        player.sendOverlayMessage(contenido(a));
        return InteractionResult.SUCCESS;
    }

    private static Component contenido(AlambiqueEntity a) {
        MutableComponent t = Component.translatable("silbertinte.alambique.agua", a.agua(), AlambiqueEntity.TOPE, a.agua() / DekanterEntity.TRONCO);
        if (!a.madera().isEmpty()) t.append(" | ").append(a.madera().getHoverName()).append(" x" + a.madera().getCount());
        if (a.menge() > 0) t.append(" | ").append(Component.translatable("silbertinte.tintenglas.contiene", a.liquido().nombre(), a.menge(), AlambiqueEntity.TOPE));
        return t;
    }

    private static void aviso(Player p, String clave) { p.sendOverlayMessage(Component.translatable("silbertinte.alambique." + clave)); }
}
