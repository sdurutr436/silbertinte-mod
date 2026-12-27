package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import silbertinte.Inschrift;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.rohre.TintenglasEntity;

public final class Grabado {
    public static boolean hacer(ServerLevel level, BlockPos pos, Inschrift i, Player p) { // false si falta algo alrededor
        BlockState antes = level.getBlockState(pos);
        Direction frente = antes.getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(p.getDirection().getOpposite());
        if (i == Inschrift.DEKANTER) return decantador(level, pos, frente);
        if (i.cantidad > 0) {
            level.removeBlock(pos, false);
            Block.popResource(level, pos, i.objeto().copyWithCount(i.cantidad));
            return true;
        }
        BlockState nuevo = Registro.bloque(i.id()).withPropertiesOf(antes); // hereda lo comun; cada familia conserva su contenido
        if (nuevo.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) nuevo = nuevo.setValue(BlockStateProperties.HORIZONTAL_FACING, frente);
        level.setBlockAndUpdate(pos, nuevo);
        if (level.getBlockEntity(pos) instanceof TintenglasEntity g) g.actualizar();
        return true;
    }

    private static boolean decantador(ServerLevel level, BlockPos pos, Direction frente) {
        BlockPos base = pos.below();
        if (!(level.getBlockEntity(base) instanceof HornilloEntity h) || !(level.getBlockEntity(pos) instanceof AlambiqueEntity a)) return false;
        ItemStack fuego = h.removeItemNoUpdate(0), madera = a.sacarMadera();
        Liquido tinta = a.liquido();
        int n = a.menge();
        BlockState d = Alchemie.DEKANTER.get().defaultBlockState().setValue(Dekanter.FACING, frente);
        level.setBlock(base, d, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        level.setBlockAndUpdate(pos, d.setValue(Dekanter.HALF, DoubleBlockHalf.UPPER));
        if (level.getBlockEntity(base) instanceof DekanterEntity e) {
            e.setItem(DekanterEntity.HORNILLO, fuego);
            e.setItem(DekanterEntity.EMBUDO, madera);
            if (tinta != null && tinta.element != null) e.essenz.sumar(tinta.element, n);
            e.cambiado();
        }
        level.updateNeighborsAt(base, d.getBlock());
        return true;
    }

    private Grabado() {}
}
