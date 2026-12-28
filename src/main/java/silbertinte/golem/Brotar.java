package silbertinte.golem;

interface Brotar { // de recogido en su charco (0) a despierto (1); al reves, se recoge
    void mover(GolemModelo m, float x);

    static Brotar de(Tamano t) {
        return switch (t) {
            case DIMINUTO -> new BrotarPlanta(0, 2);
            case ANCHO -> new BrotarTocon();
            default -> new BrotarPlanta(1.6F, -.8F);
        };
    }
}
