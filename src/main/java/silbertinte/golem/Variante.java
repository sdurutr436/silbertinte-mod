package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum Variante implements StringRepresentable { // aspectos del barro ancho; solo cambian la figura
    CRATERA("clay_ancho_a_cratera", Tamano.ANCHO, 1),
    BARRIL("clay_ancho_b_barril", Tamano.ANCHO, 1),
    GOLETTINAJA("lehmling_grande", Tamano.GRANDE, .8F); // modelo c: el cuerpo del grande, encogido

    public static final Codec<Variante> CODEC = StringRepresentable.fromEnum(Variante::values);
    static final Variante HABITUAL = CRATERA;

    final String modelo;
    final Tamano cuerpo; // de que tamano toma el modelo
    final float escala;

    Variante(String modelo, Tamano cuerpo, float escala) {
        this.modelo = modelo;
        this.cuerpo = cuerpo;
        this.escala = escala;
    }

    static boolean tiene(Tipo t, Tamano g) { return t == Tipo.LEHMLING && g == Tamano.ANCHO; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
