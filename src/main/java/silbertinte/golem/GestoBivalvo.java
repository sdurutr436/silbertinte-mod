package silbertinte.golem;

enum GestoBivalvo { // con lo que duran, en ticks
    BOSTEZAR(56), ESCONDERSE(84), ESCUPIR_EL_TAPON(64);

    static final float SALE = .34F, VUELVE = .74F; // el tapon, de 0 a 1

    final int dura;

    GestoBivalvo(int dura) { this.dura = dura; }
}
