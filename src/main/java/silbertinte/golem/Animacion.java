package silbertinte.golem;

interface Animacion { // se suma a la postura de reposo
    float cadencia();

    void mover(GolemModelo m, GolemEstado s, Compas c);

    default void gesto(GolemModelo m, int gesto, float hecho) {}

    default void reposar(GolemModelo m, GolemEstado s) {} // plegado y con el pecho encendido

    default void despertar(GolemModelo m, GolemEstado s) { AnimacionDespertar.mover(m, s); }

    default void levantar(GolemModelo m, float x) {} // de 0 a 1, al salir del reposo

    default void plegar(GolemModelo m, GolemEstado s, float cuanto) { if (cuanto > 0) m.apagar(p -> cuanto); }

    default void morir(GolemModelo m, float x) {} // de 0 a 1; si el material no se despide, cae como todos

    default void herir(GolemModelo m, float x) {} // de 0 a 1, al recibir un golpe

    default float brasa(GolemEstado s) { return s.brasa(); }

    static Animacion de(Tipo t, Tamano g) {
        return switch (t) {
            case LEHMLING -> new AnimacionLehmling();
            case SILBERLING -> Tipo.arrastra(t, g) ? new AnimacionBrote(Brotar.de(g)) : new AnimacionArbol(Brotar.de(g));
            case STEINRIESE -> Tipo.bivalvo(t, g) ? new AnimacionBivalvo() : Tipo.muro(t, g) ? new AnimacionMuro() : Tipo.bastion(t, g) ? new AnimacionBastion() : new AnimacionCumulo(Cumulo.de(g));
            case EICHENRIESE -> new AnimacionEichenriese();
            case MINERO -> new AnimacionMinero();
            case BARRENERO -> new AnimacionBarrenero();
        };
    }
}
