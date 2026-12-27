package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.state.BlockState;
import silbertinte.Entdeckung;

/** Racimo de cristal: se comporta como el de amatista. */
public class Kristall extends AmethystClusterBlock {
    public Kristall(Properties props) { super(7, 10, props); }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        Entdeckung.descubrir(player, "kristalle");
        return super.playerWillDestroy(level, pos, state, player);
    }
}
