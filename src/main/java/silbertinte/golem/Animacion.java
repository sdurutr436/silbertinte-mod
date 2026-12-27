package silbertinte.golem;

interface Animacion { // se suma a la postura de reposo
    float cadencia();

    void mover(GolemModelo m, GolemEstado s, Compas c);

    static Animacion de(Tipo t) {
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
