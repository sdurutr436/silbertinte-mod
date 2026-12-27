package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum Tamano implements StringRepresentable {
    DIMINUTO(.8F, .9F, .5, .6, .9, 5, 10, 2),
    PEQUENO(.7F, 1.95F, 1, 1, 1, 9, 16, 2),
    ANCHO(1.4F, 1.95F, 1.75, 1.5, 1.03, 12, 18, 2.5), // la base es cuadrada: entre dos bloques y uno
    GRANDE(1.9F, 1.95F, 3, 2.2, 1.06, 15, 20, 3.5),
    COLOSO(2.9F, 3, 5, 3, 1.1, 18, 24, 5);

    public static final Codec<Tamano> CODEC = StringRepresentable.fromEnum(Tamano::values);

    public final float ancho, alto;
    final double vida, dano, velocidad;
    public final int bolsillos, radio;
    public final double alcance; // en horizontal

    Tamano(float ancho, float alto, double vida, double dano, double velocidad, int bolsillos, int radio, double alcance) {
        this.ancho = ancho;
        this.alto = alto;
        this.vida = vida;
        this.dano = dano;
        this.velocidad = velocidad;
        this.bolsillos = bolsillos;
        this.radio = radio;
        this.alcance = alcance;
    }

    float tono() { return 1.3F - .14F * ordinal(); } // cuanto mayor, mas grave

    public boolean coloso() { return ordinal() >= GRANDE.ordinal(); }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
