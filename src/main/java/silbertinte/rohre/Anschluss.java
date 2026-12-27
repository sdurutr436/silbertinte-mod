package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import silbertinte.Liquido;

public interface Anschluss {
    boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara);

    default int recibir(ServerLevel level, BlockPos pos, Liquido e, int n) { return 0; } // devuelve lo que ha cabido
}
