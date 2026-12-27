package silbertinte.rohre;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Liquido;

/** Reparto de liquidos por las tuberias. */
public final class Rohrnetz {
    /** Tuberias que se recorren como mucho desde un aparato. */
    static final int LIMITE = 512;

    /**
     * Reparte hasta n de e entre los recipientes que tocan el aparato que ocupa esos bloques o le llegan por tuberias.
     * Devuelve lo repartido; quien llama lo descuenta despues de su reserva.
     * Primero los botes que ya tienen ese elemento o su etiqueta, del mas cercano al mas lejano;
     * despues un solo bote vacio sin etiqueta. Nunca mezcla.
     */
    public static int empujar(ServerLevel level, Collection<BlockPos> aparato, Liquido e, int n) {
        if (n <= 0) return 0;
        Set<BlockPos> propios = aparato.stream().map(BlockPos::immutable).collect(Collectors.toSet());
        // tuberia -> la anterior en el camino (null en las pegadas al aparato)
        Map<BlockPos, @Nullable BlockPos> camino = new HashMap<>();
        Queue<BlockPos> cola = new ArrayDeque<>();
        // bote -> tuberia por la que se llega (null si toca al aparato), en orden de cercania
        Map<BlockPos, @Nullable BlockPos> destinos = new LinkedHashMap<>();
        for (BlockPos pos : aparato) {
            if (!level.hasChunkAt(pos)) continue;
            BlockState s = level.getBlockState(pos);
            if (!(s.getBlock() instanceof Anschluss a)) continue;
            for (Direction d : Direction.values()) {
                BlockPos q = pos.relative(d);
                if (!a.conecta(level, pos, s, d) || !level.hasChunkAt(q)) continue;
                BlockState t = level.getBlockState(q);
                if (t.getBlock() instanceof RohrBlock r && r.deja(t, e) && !camino.containsKey(q)) {
                    camino.put(q, null);
                    cola.add(q);
                } else if (!propios.contains(q) && t.getBlock() instanceof Anschluss b && b.conecta(level, q, t, d.getOpposite())) destinos.putIfAbsent(q, null);
            }
        }
        while (!cola.isEmpty()) {
            BlockPos p = cola.poll();
            for (Direction d : Direction.values()) {
                BlockPos q = p.relative(d);
                if (camino.containsKey(q) || propios.contains(q) || !level.hasChunkAt(q)) continue;
                BlockState t = level.getBlockState(q);
                if (t.getBlock() instanceof RohrBlock r) {
                    if (r.deja(t, e) && camino.size() < LIMITE) {
                        camino.put(q, p);
                        cola.add(q);
                    }
                } else if (t.getBlock() instanceof Anschluss a && a.conecta(level, q, t, d.getOpposite())) destinos.putIfAbsent(q, p);
            }
        }
        int dado = 0;
        for (var destino : destinos.entrySet()) {
            if (dado >= n) return dado;
            if (vacio(level, destino.getKey())) continue;
            dado += dar(level, destino.getKey(), destino.getValue(), camino, e, n - dado);
        }
        for (var destino : destinos.entrySet()) {
            if (dado >= n) break;
            if (!vacio(level, destino.getKey())) continue;
            int cabe = dar(level, destino.getKey(), destino.getValue(), camino, e, n - dado);
            dado += cabe;
            if (cabe > 0) break; // se abre un solo bote cada vez
        }
        return dado;
    }

    public static int empujar(ServerLevel level, Collection<BlockPos> aparato, Element e, int n) {
        return empujar(level, aparato, Liquido.de(e), n);
    }

    private static boolean vacio(ServerLevel level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof TintenglasEntity g && g.liquido() == null;
    }

    private static int dar(ServerLevel level, BlockPos pos, @Nullable BlockPos tubo, Map<BlockPos, @Nullable BlockPos> camino, Liquido e, int n) {
        int cabe = ((Anschluss) level.getBlockState(pos).getBlock()).recibir(level, pos, e, n);
        if (cabe <= 0) return 0;
        // una gota en la tapa y unas motas por el camino
        var polvo = new DustParticleOptions(e.color, .7F);
        level.sendParticles(polvo, pos.getX() + .5, pos.getY() + .95, pos.getZ() + .5, 3, .05, .05, .05, 0);
        int i = 0;
        for (BlockPos p = tubo; p != null && i < 24; p = camino.get(p), i++)
            if (i % 2 == 0) level.sendParticles(polvo, p.getX() + .5, p.getY() + .7, p.getZ() + .5, 1, .1, .05, .1, 0);
        level.playSound(null, pos, SoundEvents.POINTED_DRIPSTONE_DRIP_WATER, SoundSource.BLOCKS, .25F, 1.3F);
        return cabe;
    }

    private Rohrnetz() {}
}
