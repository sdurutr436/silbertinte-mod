package silbertinte.golem;

enum GestoBivalvo { // con lo que duran, en ticks
    BOSTEZAR(56), ESCONDERSE(84), ESCUPIR_EL_TAPON(64);

    final int dura;

    GestoBivalvo(int dura) { this.dura = dura; }
}
