package silbertinte.welt.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.function.Consumer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import silbertinte.welt.Haine;

/**
 * Apunta los biomas del mod en la tabla del mundo normal con un clima que no gana nunca. Asi salen en possibleBiomes
 * (rasgos, estructuras, /locate) sin ocupar casillas; donde aparecen lo decide {@link Haine}.
 */
@Mixin(OverworldBiomeBuilder.class)
public class OverworldBiomeBuilderMixin {
    @Inject(method = "addBiomes", at = @At("TAIL"))
    private void silbertinte$apuntar(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> biomas, CallbackInfo ci) {
        for (ResourceKey<Biome> bioma : Haine.BIOMAS) biomas.accept(Pair.of(Climate.parameters(2, 2, 2, 2, 2, 2, 1), bioma));
    }
}
