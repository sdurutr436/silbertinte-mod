package silbertinte.wesen;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

final class SueloBlanco { // solo lo ven los jugadores: el mundo no cambia
    private static final int DURA = 300;
    private final Loescher b;
    private final Map<BlockPos, Integer> blanco = new LinkedHashMap<>(); // cuando se repinta cada uno

    SueloBlanco(Loescher b) { this.b = b; }

    void blanquear(ServerLevel l, BlockPos centro, int r) {
        for (int x = -r; x <= r; x++)
            for (int z = -r; z <= r; z++) {
                if (x * x + z * z > r * r + 1) continue;
                BlockPos.MutableBlockPos p = centro.offset(x, 1, z).mutable();
                for (int i = 0; i < 5 && !l.getBlockState(p).isSolidRender(); i++) p.move(Direction.DOWN);
                BlockState s = l.getBlockState(p);
                if (!s.isSolidRender() || s.hasBlockEntity()) continue;
                pintar(l, p.immutable(), Blocks.CONCRETE.pick(DyeColor.WHITE).defaultBlockState());
                BlockState planta = l.getBlockState(p.move(Direction.UP));
                if (!planta.isAir() && planta.getCollisionShape(l, p).isEmpty() && planta.getFluidState().isEmpty() && !planta.hasBlockEntity()) pintar(l, p.immutable(), Blocks.AIR.defaultBlockState());
            }
    }

    void repintar(ServerLevel l, boolean todo) {
        for (Iterator<Map.Entry<BlockPos, Integer>> i = blanco.entrySet().iterator(); i.hasNext(); ) {
            Map.Entry<BlockPos, Integer> e = i.next();
            if (!todo && e.getValue() > b.tickCount) return; // van por orden
            mandar(l, new ClientboundBlockUpdatePacket(l, e.getKey()));
            i.remove();
        }
    }

    private void pintar(ServerLevel l, BlockPos p, BlockState s) {
        if (blanco.remove(p) == null) mandar(l, new ClientboundBlockUpdatePacket(p, s));
        blanco.put(p, b.tickCount + DURA);
    }

    private void mandar(ServerLevel l, ClientboundBlockUpdatePacket m) {
        for (ServerPlayer p : l.getPlayers(p -> b.distanceTo(p) < 128)) p.connection.send(m);
    }
}
