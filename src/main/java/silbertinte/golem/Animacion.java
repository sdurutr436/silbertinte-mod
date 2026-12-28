package silbertinte.golem;

interface Animacion { // se suma a la postura de reposo
    float cadencia();

    void mover(GolemModelo m, GolemEstado s, Compas c);

    default void gesto(GolemModelo m, int gesto, float hecho) {}

    default void reposar(GolemModelo m, GolemEstado s) {} // plegado y con el pecho encendido

    default void despertar(GolemModelo m, GolemEstado s) { AnimacionDespertar.mover(m, s); }

    default void plegar(GolemModelo m, float cuanto) { if (cuanto > 0) m.apagar(p -> cuanto); }

    default float brasa(GolemEstado s) { return s.brasa(); }

    static Animacion de(Tipo t, Tamano g) {
        if (Tipo.brota(t, g)) return new AnimacionBrote(Brotar.de(g));
        return switch (t) {
            case LEHMLING -> new AnimacionLehmling();
            case SILBERLING -> new AnimacionSilberling();
            case STEINRIESE -> new AnimacionSteinriese();
            case EICHENRIESE -> new AnimacionEichenriese();
            case MINERO -> new AnimacionMinero();
            case BARRENERO -> new AnimacionBarrenero();
        };
    }
}
