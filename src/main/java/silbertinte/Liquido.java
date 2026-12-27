package silbertinte;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.Nullable;

public enum Liquido implements StringRepresentable { // mismo orden que Element
    AGUA, SILBER, FEUER, WASSER, ERDE, WIND, LICHT, ORDNUNG, ZERFALL, BLITZ, FROST, METALL, LEBEN, LEERE, ZEIT;

    public static final Codec<Liquido> CODEC = StringRepresentable.fromEnum(Liquido::values);

    public final @Nullable Element element = ordinal() == 0 ? null : Element.values()[ordinal() - 1]; // null = agua
    public final int color = element == null ? 0x3F76E4 : element.color;

    public static Liquido de(Element e) { return values()[e.ordinal() + 1]; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    public MutableComponent nombre() {
        return element != null ? element.nombre() : Component.translatable("silbertinte.agua").withColor(0x5B93F0);
    }
}
