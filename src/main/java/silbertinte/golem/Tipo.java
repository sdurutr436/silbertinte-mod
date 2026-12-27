package silbertinte.golem;

import java.util.Locale;

/** De que esta hecho un golem. Vida, velocidad y dano son los de su tamano habitual, que es el que tiene si no se dice otro. */
public enum Tipo {
    LEHMLING(Tamano.PEQUENO, 40, .28, 4),
    SILBERLING(Tamano.PEQUENO, 30, .34, 5),
    STEINRIESE(Tamano.COLOSO, 200, .24, 14),
    EICHENRIESE(Tamano.COLOSO, 160, .27, 12),
    /** Pica como si llevara casco, descansa menos en la mina y alumbra por donde va. */
    MINERO(Tamano.PEQUENO, 50, .27, 5);

    public final Tamano habitual;
    private final double vida, velocidad, dano;

    Tipo(Tamano habitual, double vida, double velocidad, double dano) {
        this.habitual = habitual;
        this.vida = vida;
        this.velocidad = velocidad;
        this.dano = dano;
    }

    public double vida(Tamano g) { return vida * g.vida / habitual.vida; }

    public double velocidad(Tamano g) { return velocidad * g.velocidad / habitual.velocidad; }

    public double dano(Tamano g) { return dano * g.dano / habitual.dano; }

    public String id() { return name().toLowerCase(Locale.ROOT); }
}
