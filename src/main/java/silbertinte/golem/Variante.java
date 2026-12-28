package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum Variante implements StringRepresentable { // aspectos del barro ancho; solo cambian la figura
    CRATERA(Tamano.ANCHO, 1), TINAJA(Tamano.GRANDE, .8F); // la tinaja es el cuerpo del grande, encogido

    public static final Codec<Variante> CODEC = StringRepresentable.fromEnum(Variante::values);
    static final Variante HABITUAL = CRATERA;

    final Tamano cuerpo; // de que tamano toma el modelo
    final float escala;

    Variante(Tamano cuerpo, float escala) {
        this.cuerpo = cuerpo;
        this.escala = escala;
    }

    static boolean tiene(Tipo t, Tamano g) { return t == Tipo.LEHMLING && g == Tamano.ANCHO; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
