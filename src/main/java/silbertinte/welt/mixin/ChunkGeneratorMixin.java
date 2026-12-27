package silbertinte.welt.mixin;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import silbertinte.welt.Riesenbaum;

/** /locate structure silbertinte:riesenbaum: su colocacion es propia y vanilla la saltaria. */
@Mixin(ChunkGenerator.class)
public class ChunkGeneratorMixin {
    @Inject(method = "findNearestMapStructure", at = @At("RETURN"), cancellable = true)
    private void silbertinte$riesenbaum(ServerLevel level, HolderSet<Structure> buscadas, BlockPos desde, int radio, boolean referencia,
                                        CallbackInfoReturnable<Pair<BlockPos, Holder<Structure>>> cir) {
        if (!level.getServer().getWorldGenSettings().options().generateStructures()) return;
        for (Holder<Structure> estructura : buscadas) {
            if (!estructura.is(Riesenbaum.CLAVE)) continue;
            var arbol = Riesenbaum.buscar(level, estructura, desde);
            var otra = cir.getReturnValue();
            if (arbol != null && (otra == null || desde.distSqr(arbol.getFirst()) < desde.distSqr(otra.getFirst()))) cir.setReturnValue(arbol);
        }
    }
}
