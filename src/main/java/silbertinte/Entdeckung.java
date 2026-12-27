package silbertinte;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

/** Lo que cada jugador ha descubierto. Se guarda con el jugador y sobrevive a la muerte. Solo servidor. */
public final class Entdeckung {
    private static final String CLAVE = "silbertinte_descubierto";
    private static final Codec<List<String>> CODEC = Codec.STRING.listOf();

    public static List<String> de(Player p) {
        return p.getPersistentData().getCompoundOrEmpty(ServerPlayer.PERSISTED_NBT_TAG).read(CLAVE, CODEC).orElse(List.of());
    }

    public static boolean conoce(Player p, String entrada) { return de(p).contains(entrada); }

    /** Desbloquea una entrada del Reisebuch. Devuelve true solo la primera vez. */
    public static boolean descubrir(Player p, String entrada) {
        if (!(p instanceof ServerPlayer sp) || conoce(p, entrada)) return false;
        List<String> lista = new ArrayList<>(de(p));
        lista.add(entrada);
        CompoundTag persistente = p.getPersistentData().getCompoundOrEmpty(ServerPlayer.PERSISTED_NBT_TAG);
        persistente.store(CLAVE, CODEC, lista);
        p.getPersistentData().put(ServerPlayer.PERSISTED_NBT_TAG, persistente);
        sp.sendSystemMessage(Component.translatable("silbertinte.descubierto",
            Component.translatable("reisebuch.silbertinte." + entrada.replace('/', '.'))).withStyle(ChatFormatting.AQUA), true);
        sp.level().playSound(null, sp.blockPosition(), SoundEvents.BOOK_PAGE_TURN, SoundSource.PLAYERS, 1, 1.2F);
        return true;
    }

    private Entdeckung() {}
}
