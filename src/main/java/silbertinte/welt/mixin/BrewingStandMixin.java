package silbertinte.welt.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Deja que el hornillo de fuego al alambique de Minecraft. */
@Mixin(BrewingStandBlockEntity.class)
public interface BrewingStandMixin {
    @Accessor int getFuel();
    @Accessor void setFuel(int n);
    @Accessor int getBrewTime();
    @Accessor void setSpeedMultiplier(float n);
    @Invoker("isBrewable") static boolean destilable(ServerLevel level, BrewingStandBlockEntity a) { throw new AssertionError(); }
}
