package silbertinte.siegel;

import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Rand;

/** Recuerda quien pinto la huella, para que no le salte a el, y sus marcas. */
final class SpurEntidad extends BlockEntity {
    @Nullable UUID duenio;
    List<Rand> marcas = List.of();

    SpurEntidad(BlockPos pos, BlockState estado) { super(Siegelkunst.spurEntidad.get(), pos, estado); }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        if (duenio != null) out.store("duenio", UUIDUtil.CODEC, duenio);
        if (!marcas.isEmpty()) out.store("rand", Rand.CODEC, marcas);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        duenio = in.read("duenio", UUIDUtil.CODEC).orElse(null);
        marcas = in.read("rand", Rand.CODEC).orElse(List.of());
    }
}
