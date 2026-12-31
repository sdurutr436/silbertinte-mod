package silbertinte.golem;

import java.util.Locale;

public enum Tipo {
    LEHMLING(Tamano.PEQUENO, 40, .28, 4),
    SILBERLING(Tamano.PEQUENO, 30, .34, 5),
    STEINRIESE(Tamano.COLOSO, 200, .24, 14),
    EICHENRIESE(Tamano.COLOSO, 160, .27, 12),
    MINERO(Tamano.PEQUENO, 50, .27, 5),
    BARRENERO(Tamano.ANCHO, 100, .25, 9);

    public final Tamano habitual;
    private final double vida, velocidad, dano;

    Tipo(Tamano habitual, double vida, double velocidad, double dano) {
        this.habitual = habitual;
        this.vida = vida;
        this.velocidad = velocidad;
        this.dano = dano;
    }

    static boolean brota(Tipo t) { return t == SILBERLING; } // savia que sale de una planta

    static boolean arrastra(Tipo t, Tamano g) { return brota(t) && g.ordinal() <= Tamano.ANCHO.ordinal(); } // sin patas

    static boolean bivalvo(Tipo t, Tamano g) { return t == STEINRIESE && g == Tamano.DIMINUTO; } // dos losas a ras de suelo

    static boolean muro(Tipo t, Tamano g) { return t == STEINRIESE && g == Tamano.PEQUENO; } // el bivalvo sobre un muro de losas

    static boolean bastion(Tipo t, Tamano g) { return t == STEINRIESE && g == Tamano.ANCHO; } // y sobre un bloque de 2x2x1

    static boolean cumulo(Tipo t, Tamano g) { return t == STEINRIESE && g.coloso(); } // un monton de rocas

    public float alto(Tamano g) { return this == LEHMLING && g == Tamano.COLOSO ? 4 : g.alto; } // el haniwa saca un bloque a los demas

    public double vida(Tamano g) { return vida * g.vida / habitual.vida; }

    public double velocidad(Tamano g) { return velocidad * g.velocidad / habitual.velocidad; }

    public double dano(Tamano g) { return dano * g.dano / habitual.dano; }

    public String id() { return name().toLowerCase(Locale.ROOT); }
}
