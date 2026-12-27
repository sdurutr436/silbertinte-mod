package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Bote grande de cobre y tierra: ocho veces mas y tomas en todas las caras. */
public class DepositoBlock extends TintenglasBlock {
    public DepositoBlock(Properties props) { super(props); }

    @Override public boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara) { return true; }

    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos pos, CollisionContext ctx) { return Shapes.block(); }

    /** Al inscribir un bote conserva lo que llevaba. */
    @Override protected boolean shouldChangedStateKeepBlockEntity(BlockState antes) { return antes.getBlock() instanceof TintenglasBlock; }
}
