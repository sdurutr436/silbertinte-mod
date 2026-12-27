package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DepositoBlock extends TintenglasBlock {
    public DepositoBlock(Properties props) { super(props); }

    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) { return true; }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return Shapes.block(); }

    @Override protected boolean shouldChangedStateKeepBlockEntity(BlockState antes) { return antes.getBlock() instanceof TintenglasBlock; }
}
