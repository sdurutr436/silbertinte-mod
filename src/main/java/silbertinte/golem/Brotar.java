package silbertinte.golem;

interface Brotar { // de recogido en su charco (0) a despierto (1); al reves, se recoge
    void mover(GolemModelo m, float x);

    void morir(GolemModelo m, float x); // se deshace la savia, queda la planta y se va

    static Brotar de(Tamano t) {
        return switch (t) {
            case DIMINUTO -> new BrotarPlanta(0, 2);
            case ANCHO -> new BrotarTocon();
            case GRANDE -> new BrotarArbol(12, 2);
            case COLOSO -> new BrotarArbol(16, 0);
            case PEQUENO -> new BrotarPlanta(1.6F, -.8F);
        };
    }
}
