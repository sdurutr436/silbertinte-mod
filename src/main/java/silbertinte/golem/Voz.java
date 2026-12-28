package silbertinte.golem;

import java.util.function.Supplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import org.jspecify.annotations.Nullable;

record Voz(@Nullable Supplier<SoundEvent> paso, @Nullable Supplier<SoundEvent> golpe, Supplier<SoundEvent> herido, Supplier<SoundEvent> roto) { // sin paso, suena el suelo
    private static final Voz
        BARRO = new Voz(SonidosBarro.PASO, SonidosBarro.GOLPE, SonidosBarro.HERIDO, SonidosBarro.ROTO),
        MENUDA = new Voz(null, null, () -> SoundEvents.DECORATED_POT_HIT, () -> SoundEvents.DECORATED_POT_BREAK),
        COLOSAL = new Voz(() -> SoundEvents.IRON_GOLEM_STEP, null, () -> SoundEvents.IRON_GOLEM_HURT, () -> SoundEvents.IRON_GOLEM_DEATH);

    static Voz de(Tipo tipo, Tamano tamano) {
        if (tipo == Tipo.LEHMLING) return BARRO;
        return tamano == Tamano.COLOSO ? COLOSAL : MENUDA;
    }
}
