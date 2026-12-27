package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import silbertinte.rohre.Anschluss;

/** Lo que mete liquido en las tuberias: extractor de agua, bomba y manantial. La boca es la cara de abajo. */
public class BombaBlock extends BaseEntityBlock implements Anschluss {
    /** EXTRACTOR saca agua de una fuente que toque; BOMBA, ademas, vacia el recipiente de abajo; MANANTIAL no necesita nada. */
    public enum Tipo { EXTRACTOR, BOMBA, MANANTIAL }

    private static final VoxelShape FORMA = Block.box(2, 0, 2, 14, 16, 14);
    final Tipo tipo;

    public BombaBlock(Properties props, Tipo tipo) {
        super(props);
        this.tipo = tipo;
    }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return FORMA; }

    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) { return cara != Direction.DOWN; }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new BombaEntity(pos, state); }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> tipo) {
        return level.isClientSide() ? null : createTickerHelper(tipo, Alchemie.BOMBA_ENTIDAD.get(), BombaEntity::tick);
    }

    @Override protected boolean shouldChangedStateKeepBlockEntity(BlockState antes) { return antes.getBlock() instanceof BombaBlock; }
}
