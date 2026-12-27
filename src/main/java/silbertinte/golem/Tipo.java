package silbertinte.golem;

import java.util.Locale;

/** Los cuatro golems: dos de tamano humano y dos colosos de 3x3x3 bloques. */
public enum Tipo {
    LEHMLING(false, 40, .28, 4),
    SILBERLING(false, 30, .34, 5),
    STEINRIESE(true, 200, .24, 14),
    EICHENRIESE(true, 160, .27, 12);

    public final boolean coloso;
    public final double vida, velocidad, dano;

    Tipo(boolean coloso, double vida, double velocidad, double dano) {
        this.coloso = coloso;
        this.vida = vida;
        this.velocidad = velocidad;
        this.dano = dano;
    }

    public float ancho() { return coloso ? 2.9F : .7F; }

    public float alto() { return coloso ? 3F : 1.95F; }

    /** Distancia horizontal desde la que puede trabajar. */
    public double alcance() { return coloso ? 5 : 2; }

    public String id() { return name().toLowerCase(Locale.ROOT); }
}
