package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import silbertinte.Element;

/** Lo cumple el bloque al que se une una tuberia de tinta: alambiques (dan) y botes (reciben). Las cantidades son las de Essenz. */
public interface Anschluss {
    /** Si una tuberia puede unirse por esa cara de este bloque. */
    boolean conecta(BlockGetter level, BlockPos pos, BlockState estado, Direction cara);

    /** Recibe hasta n de e y devuelve lo que ha cabido. Los que solo dan no lo cambian. */
    default int recibir(ServerLevel level, BlockPos pos, Element e, int n) { return 0; }
}
