package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.Nullable;

public enum Variante implements StringRepresentable { // aspectos de un mismo golem; solo cambian la figura. La primera de cada uno es la habitual
    CRATERA(Tipo.LEHMLING, Tamano.ANCHO, 90, "clay_ancho_a_cratera"),
    BARRIL(Tipo.LEHMLING, Tamano.ANCHO, 5, "clay_ancho_b_barril"),
    GOLETTINAJA(Tipo.LEHMLING, Tamano.ANCHO, 5, "lehmling_grande", Tamano.GRANDE, .8F), // modelo c: el cuerpo del grande, encogido
    PAREJO(Tipo.STEINRIESE, Tamano.PEQUENO, 25, "steinriese_pequeno"), // el muro, segun reparte las losas entre los brazos
    GARROTE(Tipo.STEINRIESE, Tamano.PEQUENO, 25, "steinriese_pequeno_garrote"),
    CADENA(Tipo.STEINRIESE, Tamano.PEQUENO, 25, "steinriese_pequeno_cadena"),
    MAZO(Tipo.STEINRIESE, Tamano.PEQUENO, 25, "steinriese_pequeno_mazo");

    public static final Codec<Variante> CODEC = StringRepresentable.fromEnum(Variante::values);

    final Tipo tipo;
    final Tamano tamano;
    final int peso; // de cada cien
    final String modelo;
    final Tamano cuerpo; // de que tamano toma el modelo
    final float escala;

    Variante(Tipo tipo, Tamano tamano, int peso, String modelo) { this(tipo, tamano, peso, modelo, tamano, 1); }

    Variante(Tipo tipo, Tamano tamano, int peso, String modelo, Tamano cuerpo, float escala) {
        this.tipo = tipo;
        this.tamano = tamano;
        this.peso = peso;
        this.modelo = modelo;
        this.cuerpo = cuerpo;
        this.escala = escala;
    }

    static List<Variante> de(Tipo t, Tamano g) { return Arrays.stream(values()).filter(v -> v.es(t, g)).toList(); }

    static @Nullable Variante habitual(Tipo t, Tamano g) {
        for (Variante v : values()) if (v.es(t, g)) return v;
        return null;
    }

    boolean es(Tipo t, Tamano g) { return tipo == t && tamano == g; }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
