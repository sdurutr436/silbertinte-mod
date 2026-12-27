package silbertinte.golem;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags;
import org.jspecify.annotations.Nullable;

final class Arbol { // distingue un arbol natural de una casa de madera
    private static final int MAXIMO = 600, ANCHO = 8;

    static @Nullable List<BlockPos> troncos(ServerLevel l, BlockPos raiz) { // null si no es un arbol natural
        return troncos(l, raiz, new HashSet<>());
    }

    // vistos: troncos que no hay que volver a recorrer
    static @Nullable List<BlockPos> troncos(ServerLevel l, BlockPos raiz, Set<BlockPos> vistos) {
        Set<BlockPos> troncos = new HashSet<>();
        ArrayDeque<BlockPos> cola = new ArrayDeque<>();
        troncos.add(raiz);
        vistos.add(raiz);
        cola.add(raiz);
        boolean hojas = false;
        while (!cola.isEmpty()) {
            BlockPos p = cola.poll();
            for (Direction d : Direction.values()) {
                BlockState s = l.getBlockState(p.relative(d));
                if (deCasa(s)) return null;
                hojas |= s.getBlock() instanceof LeavesBlock && !s.getValue(LeavesBlock.PERSISTENT);
            }
            for (BlockPos q : BlockPos.betweenClosed(p.offset(-1, 0, -1), p.offset(1, 1, 1))) {
                if (Math.abs(q.getX() - raiz.getX()) > ANCHO || Math.abs(q.getZ() - raiz.getZ()) > ANCHO || !l.getBlockState(q).is(BlockTags.LOGS)) continue;
                BlockPos n = q.immutable();
                if (troncos.add(n)) {
                    vistos.add(n);
                    cola.add(n);
                }
            }
            if (troncos.size() > MAXIMO) return null;
        }
        if (!hojas) return null;
        List<BlockPos> lista = new ArrayList<>(troncos);
        lista.sort(Comparator.comparingInt((BlockPos p) -> p.getY()).reversed());
        return lista;
    }

    static Block planton(BlockState tronco) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(tronco.getBlock());
        String n = id.getPath().replace("stripped_", "").replace("_log", "").replace("_wood", "");
        if (n.equals("silberstamm")) return Blocks.AIR; // su planton no se consigue en supervivencia
        String planton = n.equals("mangrove") ? "mangrove_propagule" : n + "_sapling";
        return BuiltInRegistries.BLOCK.getValue(Identifier.fromNamespaceAndPath(id.getNamespace(), planton));
    }

    private static boolean deCasa(BlockState s) {
        return s.is(BlockTags.PLANKS) || s.is(BlockTags.STAIRS) || s.is(BlockTags.SLABS) || s.is(BlockTags.DOORS)
            || s.is(BlockTags.WALLS) || s.is(Tags.Blocks.GLASS_BLOCKS) || s.is(Tags.Blocks.GLASS_PANES) || s.hasBlockEntity() && !s.is(Blocks.BEE_NEST);
    }

    private Arbol() {}
}
