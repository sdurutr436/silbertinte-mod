package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum Variante implements StringRepresentable { // aspectos del barro ancho; solo cambian la figura
    CRATERA, LLAMA;

    public static final Codec<Variante> CODEC = StringRepresentable.fromEnum(Variante::values);
    static final Variante HABITUAL = CRATERA;

    static boolean tiene(Tipo t, Tamano g) { return t == Tipo.LEHMLING && g == Tamano.ANCHO; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
