package silbertinte.golem;

import java.util.function.Supplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import org.jspecify.annotations.Nullable;

record Voz(@Nullable Supplier<SoundEvent> paso, @Nullable Supplier<SoundEvent> golpe, Supplier<SoundEvent> herido, Supplier<SoundEvent> roto) { // sin paso, suena el suelo
    private static final Voz
        BARRO = new Voz(SonidosBarro.PASO, SonidosBarro.GOLPE, SonidosBarro.HERIDO, SonidosBarro.ROTO),
        SAVIA = new Voz(() -> SoundEvents.HONEY_BLOCK_STEP, () -> SoundEvents.SLIME_ATTACK, () -> SoundEvents.SLIME_HURT_SMALL, () -> SoundEvents.SLIME_DEATH_SMALL),
        ARBOL = new Voz(() -> SoundEvents.CHERRY_WOOD_STEP, () -> SoundEvents.PLAYER_ATTACK_STRONG, () -> SoundEvents.CHERRY_WOOD_HIT, () -> SoundEvents.CHERRY_WOOD_BREAK),
        LOSA = new Voz(() -> SoundEvents.STONE_STEP, () -> SoundEvents.STONE_BREAK, () -> SoundEvents.STONE_HIT, () -> SoundEvents.STONE_BREAK),
        MENUDA = new Voz(null, null, () -> SoundEvents.DECORATED_POT_HIT, () -> SoundEvents.DECORATED_POT_BREAK),
        COLOSAL = new Voz(() -> SoundEvents.IRON_GOLEM_STEP, null, () -> SoundEvents.IRON_GOLEM_HURT, () -> SoundEvents.IRON_GOLEM_DEATH);

    static Voz de(Tipo tipo, Tamano tamano) {
        if (tipo == Tipo.LEHMLING) return BARRO;
        if (Tipo.brota(tipo)) return Tipo.arrastra(tipo, tamano) ? SAVIA : ARBOL;
        if (Tipo.bivalvo(tipo, tamano) || Tipo.muro(tipo, tamano) || Tipo.bastion(tipo, tamano)) return LOSA;
        return tamano == Tamano.COLOSO ? COLOSAL : MENUDA;
    }
}
