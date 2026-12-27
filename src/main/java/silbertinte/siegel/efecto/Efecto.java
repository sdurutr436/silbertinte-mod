package silbertinte.siegel.efecto;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import org.jspecify.annotations.Nullable;

interface Efecto { // lo que hace la tinta de un elemento
    void ser(Poder p, @Nullable Player c, LivingEntity t);

    default void bloque(Poder p, Player c, Impacto i) {}

    void propio(Poder p, Player c);

    SoundEvent sonido();

    default boolean benefico() { return false; }

    default boolean porBloque() { return true; } // false: la flor no lo repite en cada bloque

    default boolean bajoLosPies() { return false; } // la flor tambien toca el suelo

    default ClipContext.Fluid fluido() { return ClipContext.Fluid.NONE; } // donde se para la flecha
}
