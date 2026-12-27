package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public record Impacto(BlockPos pos, Direction cara) {
    BlockPos delante() { return pos.relative(cara); }
}
