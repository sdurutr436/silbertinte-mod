package silbertinte;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;

public enum Rand implements StringRepresentable { // en el sentido del reloj desde arriba; las opuestas no se combinan
    WEIT, SCHNELL, LANG, DOPPELT, BREIT, SANFT, STARK, STILL;

    public static final int MAXIMO = 3;

    // ordenada y sin repetidos, para que los papeles iguales se apilen
    public static final Codec<List<Rand>> CODEC = StringRepresentable.fromEnum(Rand::values).listOf(0, MAXIMO)
        .validate(l -> valido(l) ? DataResult.success(l) : DataResult.error(() -> "Marcas incompatibles: " + l))
        .xmap(Rand::ordenar, Rand::ordenar);

    public Rand opuesto() { return values()[(ordinal() + 4) % 8]; }

    public static boolean valido(Collection<Rand> marcas) {
        return marcas.size() <= MAXIMO && Set.copyOf(marcas).size() == marcas.size()
            && marcas.stream().noneMatch(r -> marcas.contains(r.opuesto()));
    }

    public static List<Rand> ordenar(Collection<Rand> marcas) {
        return marcas.isEmpty() ? List.of() : List.copyOf(EnumSet.copyOf(marcas));
    }

    public String entrada() { return "rand/" + getSerializedName(); }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    public MutableComponent nombre() { return Component.translatable("rand.silbertinte." + getSerializedName()); }

    // multiplican el valor normal del sello
    public record Kraft(float alcance, float radio, float duracion, float fuerza, float espera, boolean repite, boolean sanft, boolean still) {
        public static Kraft de(Collection<Rand> m) {
            return new Kraft(
                m.contains(WEIT) ? 2 : m.contains(BREIT) ? 0.75F : 1,
                m.contains(BREIT) ? 1.75F : 1,
                m.contains(LANG) ? 2.5F : m.contains(STARK) ? 0.6F : 1,
                (m.contains(STARK) ? 1.75F : 1) * (m.contains(DOPPELT) ? 0.6F : 1),
                (m.contains(SCHNELL) ? 0.5F : 1) * (m.contains(STARK) ? 1.5F : 1),
                m.contains(DOPPELT), m.contains(SANFT), m.contains(STILL));
        }
    }
}
