package silbertinte;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.Nullable;

/** Elementos de la tinta. SILBER es la base; los compuestos nacen de dos elementos. */
public enum Element implements StringRepresentable {
    SILBER(0xD8E4F0),
    FEUER(0xFF6B35), WASSER(0x2E86DE), ERDE(0x8D6E4B), WIND(0xBFF0D4), LICHT(0xFFE066), ORDNUNG(0xF4F1FF), ZERFALL(0x5B4B6B),
    BLITZ(0x9D7BFF, FEUER, WIND), FROST(0x8FE3FF, WASSER, WIND), METALL(0xA9B4BD, ERDE, ORDNUNG),
    LEBEN(0x5FD068, ERDE, WASSER), LEERE(0x2B1B4D, WIND, ZERFALL), ZEIT(0xE0A84F, LICHT, ORDNUNG);

    public static final Codec<Element> CODEC = StringRepresentable.fromEnum(Element::values);

    /** RGB sin alfa. */
    public final int color;
    public final @Nullable Element a, b;

    Element(int color) { this(color, null, null); }

    Element(int color, @Nullable Element a, @Nullable Element b) {
        this.color = color;
        this.a = a;
        this.b = b;
    }

    public boolean primario() { return a == null && this != SILBER; }

    /** El compuesto de dos elementos, en cualquier orden, o null si no combinan. */
    public static @Nullable Element mezclar(Element x, Element y) {
        for (Element e : values())
            if (e.a != null && (e.a == x && e.b == y || e.a == y && e.b == x)) return e;
        return null;
    }

    public static Element de(int ordinal) {
        return ordinal >= 0 && ordinal < values().length ? values()[ordinal] : SILBER;
    }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    public MutableComponent nombre() {
        return Component.translatable("element.silbertinte." + getSerializedName()).withColor(color);
    }
}
