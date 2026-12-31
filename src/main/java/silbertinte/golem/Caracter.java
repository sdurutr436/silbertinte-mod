package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;

interface Caracter { // lo que pone cada material: tiempos, gestos y ruidos. Por defecto, nada
    Caracter COMUN = new Caracter() {}, BARRO = new CaracterBarro(), BROTE = new CaracterBrote(), BIVALVO = new CaracterBivalvo(), MURO = new CaracterMuro(), BASTION = new CaracterBastion(),
        CANTERA = new CaracterCumulo(Cumulo.CANTERA), PENASCO = new CaracterCumulo(Cumulo.PENASCO),
        BRINZAL = new CaracterArbol(90, 54, GestoArbol.de(Tamano.GRANDE)), ARBOL = new CaracterArbol(120, 72, GestoArbol.de(Tamano.COLOSO));
    float LLEGA = .42F; // en que momento de la accion llega el puno

    static Caracter de(Tipo t, Tamano g) {
        if (t == Tipo.LEHMLING) return BARRO;
        if (Tipo.bivalvo(t, g)) return BIVALVO;
        if (Tipo.muro(t, g)) return MURO;
        if (Tipo.bastion(t, g)) return BASTION;
        if (Tipo.cumulo(t, g)) return g == Tamano.COLOSO ? PENASCO : CANTERA;
        if (t != Tipo.SILBERLING) return COMUN;
        return switch (g) {
            case GRANDE -> BRINZAL;
            case COLOSO -> ARBOL;
            default -> BROTE;
        };
    }

    default int dura(Estado e, Tamano t) { return 0; } // en los plegados, lo que tarda en cerrarse

    default boolean reposa() { return false; }

    default int gestos() { return 0; }

    default int duraGesto(int gesto) { return 0; }

    default void notar(Golem g, ServerLevel l, Estado e, int tick) {}

    default int accion() { return 12; } // ticks de un gesto de trabajo o de un golpe

    default int impacto() { return 0; } // ticks desde que levanta el puno hasta que llega

    default int muerte() { return 20; } // en ticks

    default void morir(Golem g, ServerLevel l, int tick) {}

    default void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {}
}
