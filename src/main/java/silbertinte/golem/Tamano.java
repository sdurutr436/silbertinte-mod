package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

/** Los cinco tamanos de golem, en bloques de ancho x alto x fondo: 1x1x1, 1x2x1, 2x2x1, 2x2x2 y 3x3x3. Todo crece con ellos. */
public enum Tamano implements StringRepresentable {
    /** Cabe por un hueco de un bloque. */
    DIMINUTO(.8F, .9F, .5, .6, .9, 5, 10, 2),
    PEQUENO(.7F, 1.95F, 1, 1, 1, 9, 16, 2),
    /** La base de una entidad es cuadrada: 1,4 es lo que queda entre los dos bloques de ancho y el de fondo. */
    ANCHO(1.4F, 1.95F, 1.75, 1.5, 1.03, 12, 18, 2.5),
    GRANDE(1.9F, 1.95F, 3, 2.2, 1.06, 15, 20, 3.5),
    COLOSO(2.9F, 3, 5, 3, 1.1, 18, 24, 5);

    public static final Codec<Tamano> CODEC = StringRepresentable.fromEnum(Tamano::values);

    public final float ancho, alto;
    /** Por cuanto multiplica lo de su tipo. */
    final double vida, dano, velocidad;
    /** Huecos que lleva encima (con mochila, el triple) y bloques a los que busca trabajo. */
    public final int bolsillos, radio;
    /** Distancia horizontal desde la que puede trabajar. */
    public final double alcance;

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

    /** Los dos mas grandes trabajan a lo bestia; los demas, de uno en uno. */
    public boolean coloso() { return ordinal() >= GRANDE.ordinal(); }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
