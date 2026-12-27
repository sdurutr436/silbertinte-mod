package silbertinte.golem;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Cosecha implements Arbeit {
    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (!Terreno.puedeRomper(g, l)) return null;
        BlockPos p = Busqueda.bloque(g, 3, 3, (q, s) -> madura(s));
        if (p == null && g.coloso()) p = Busqueda.bloque(g, 3, 3, (q, s) -> s.getBlock() instanceof CropBlock);
        return p == null ? null : Ziel.bloque(this, g, p);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        g.actuar();
        int r = (g.coloso() ? 1 : 0) + (Rendimiento.breit(g) ? 1 : 0);
        for (BlockPos p : BlockPos.betweenClosed(z.pos().offset(-r, 0, -r), z.pos().offset(r, 0, r))) cosechar(g, l, p);
        if (g.coloso()) abonar(g, l, z.pos());
        return false;
    }

    @Override public int pausa() { return 30; }

    private static boolean madura(BlockState s) { return s.getBlock() instanceof CropBlock c && c.isMaxAge(s); }

    private static void cosechar(Golem g, ServerLevel l, BlockPos p) {
        BlockState s = l.getBlockState(p);
        if (!madura(s)) return;
        CropBlock c = (CropBlock) s.getBlock();
        List<ItemStack> botin = new ArrayList<>(Block.getDrops(s, l, p, null));
        ItemStack semilla = s.getCloneItemStack(l, p, false);
        for (ItemStack b : botin)
            if (b.is(semilla.getItem())) {
                b.shrink(1);
                break;
            }
        if (g.lleva(Tracht.STROHHUT) && !botin.isEmpty() && g.getRandom().nextBoolean()) botin.getFirst().grow(1);
        Terreno.evento(g, l, 2001, p, Block.getId(s));
        l.setBlockAndUpdate(p, c.getStateForAge(0));
        botin.forEach(g.bolsa::guardar);
    }

    private static void abonar(Golem g, ServerLevel l, BlockPos centro) {
        int r = Math.round(4 * g.kraft().radio());
        for (BlockPos p : BlockPos.betweenClosed(centro.offset(-r, -1, -r), centro.offset(r, 1, r))) {
            BlockState s = l.getBlockState(p);
            if (s.getBlock() instanceof CropBlock c && !c.isMaxAge(s) && g.getRandom().nextInt(g.lleva(Tracht.STROHHUT) ? 2 : 4) == 0) {
                c.growCrops(l, p, s);
                Terreno.evento(g, l, 1505, p, 5);
            }
        }
    }
}
