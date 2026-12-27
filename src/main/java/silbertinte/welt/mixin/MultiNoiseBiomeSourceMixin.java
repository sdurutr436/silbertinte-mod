package silbertinte.welt.mixin;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import silbertinte.welt.Haine;

/** Pone las manchas de {@link Haine} en los dos resolvedores del preset normal (tambien grandes y amplificado). */
@Mixin(MultiNoiseBiomeSource.class)
public class MultiNoiseBiomeSourceMixin {
    @Unique
    private volatile List<Holder<Biome>> silbertinte$biomas;

    @Inject(method = "createResolver", at = @At("RETURN"), cancellable = true)
    private void silbertinte$manchas(Climate.Sampler clima, CallbackInfoReturnable<BiomeResolver> cir) {
        silbertinte$envolver(clima, cir);
    }

    @Inject(method = "createResolverForChunk", at = @At("RETURN"), cancellable = true)
    private void silbertinte$manchasDelChunk(Climate.Sampler clima, int x, int y, int z, int ancho, int alto, int largo,
                                            CallbackInfoReturnable<BiomeResolver> cir) {
        silbertinte$envolver(clima, cir);
    }

    @Unique
    private void silbertinte$envolver(Climate.Sampler clima, CallbackInfoReturnable<BiomeResolver> cir) {
        MultiNoiseBiomeSource fuente = (MultiNoiseBiomeSource) (Object) this;
        if (!fuente.stable(MultiNoiseBiomeSourceParameterLists.OVERWORLD)) return;
        List<Holder<Biome>> biomas = silbertinte$biomas;
        if (biomas == null)
            silbertinte$biomas = biomas = Haine.BIOMAS.stream()
                .flatMap(clave -> fuente.possibleBiomes().stream().filter(b -> b.is(clave))).toList();
        // un datapack puede haber cambiado la tabla y quitado los nuestros
        if (biomas.size() == Haine.BIOMAS.size()) cir.setReturnValue(Haine.envolver(cir.getReturnValue(), clima, biomas));
    }
}
