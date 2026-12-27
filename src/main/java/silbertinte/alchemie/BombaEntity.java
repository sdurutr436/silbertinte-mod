package silbertinte.alchemie;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import silbertinte.Essenz;
import silbertinte.Liquido;
import silbertinte.rohre.Rohre;
import silbertinte.rohre.Rohrnetz;
import silbertinte.rohre.Vasija;

/** Una vez por segundo empuja liquido a lo que toca y a sus tuberias. */
public class BombaEntity extends BlockEntity {
    /** Agua ya sacada de la fuente: cada bloque da un cubo. */
    private int agua;

    public BombaEntity(BlockPos pos, BlockState state) { super(Alchemie.BOMBA_ENTIDAD.get(), pos, state); }

    static void tick(Level level, BlockPos pos, BlockState state, BombaEntity b) {
        if (level.getGameTime() % 20 != 0 || !(level instanceof ServerLevel servidor)) return;
        var tipo = ((BombaBlock) state.getBlock()).tipo;
        int ritmo = tipo == BombaBlock.Tipo.EXTRACTOR ? Essenz.COSTE : 2 * Essenz.COSTE;
        if (tipo == BombaBlock.Tipo.MANANTIAL) {
            Rohrnetz.empujar(servidor, List.of(pos), Liquido.AGUA, ritmo);
            return;
        }
        if (tipo == BombaBlock.Tipo.BOMBA && level.getBlockEntity(pos.below()) instanceof Vasija v && v.liquido() != null && v.menge() > 0) {
            v.gastar(Rohrnetz.empujar(servidor, List.of(pos), v.liquido(), Math.min(ritmo, v.menge())));
            return;
        }
        if (b.agua == 0) b.sacar(servidor);
        int dado = Rohrnetz.empujar(servidor, List.of(pos), Liquido.AGUA, Math.min(ritmo, b.agua));
        if (dado > 0) {
            b.agua -= dado;
            b.setChanged();
        }
    }

    /** Se traga una fuente de agua que toque. En un rio o sobre un cristal de agua vuelve a salir sola. */
    private void sacar(ServerLevel level) {
        for (Direction d : Direction.values()) {
            BlockPos p = worldPosition.relative(d);
            BlockState s = level.getBlockState(p);
            if (!s.getFluidState().isSourceOfType(Fluids.WATER) || !(s.getBlock() instanceof BucketPickup cubo)
                || cubo.pickupBlock(null, level, p, s).isEmpty()) continue;
            agua = Rohre.CUBO;
            setChanged();
            Dekanter.sonar(level, worldPosition, SoundEvents.BUCKET_FILL);
            return;
        }
    }

    @Override protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.putInt("agua", agua);
    }

    @Override protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        agua = in.getIntOr("agua", 0);
    }
}
