package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;

interface Caracter { // lo que pone cada material: tiempos, gestos y ruidos. Por defecto, nada
    Caracter COMUN = new Caracter() {}, BARRO = new CaracterBarro();

    static Caracter de(Tipo t) { return t == Tipo.LEHMLING ? BARRO : COMUN; }

    default int dura(Estado e, Tamano t) { return 0; } // en los plegados, lo que tarda en cerrarse

    default boolean reposa() { return false; }

    default int gestos() { return 0; }

    default int duraGesto(int gesto) { return 0; }

    default void notar(Golem g, ServerLevel l, Estado e, int tick) {}

    default void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {}
}
