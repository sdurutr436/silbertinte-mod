package silbertinte.golem;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Siegel;

final class Farol { // la luz que el minero lleva consigo
    private @Nullable BlockPos luz;

    void seguir(Golem g, ServerLevel l) {
        boolean apagado = g.siegel() == null || g.siegel() == Siegel.LATERNE; // la suya no le deja ver lo oscuro
        mover(l, apagado ? null : BlockPos.containing(g.getEyePosition()), g.coloso() ? 15 : 12);
    }

    void apagar(ServerLevel l) { mover(l, null, 0); }

    private void mover(ServerLevel l, @Nullable BlockPos nueva, int brillo) {
        if (nueva != null && luz != null && !l.isEmptyBlock(nueva) && luz.closerThan(nueva, 3)) return; // sigue valiendo la que hay
        if (luz != null && l.isLoaded(luz) && l.getBlockState(luz).is(Blocks.LIGHT)) l.removeBlock(luz, false);
        luz = nueva != null && l.isEmptyBlock(nueva) ? nueva : null;
        if (luz != null) l.setBlockAndUpdate(luz, Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, brillo));
    }

    void escribir(ValueOutput out) { out.storeNullable("Luz", BlockPos.CODEC, luz); }

    void leer(ValueInput in) { luz = in.read("Luz", BlockPos.CODEC).orElse(null); }
}
