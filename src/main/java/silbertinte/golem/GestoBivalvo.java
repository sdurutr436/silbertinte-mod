package silbertinte.golem;

enum GestoBivalvo { // con lo que duran, en ticks
    BOSTEZAR(56), ESCONDERSE(84), MECER_EL_GUIJARRO(70);

    final int dura;

    GestoBivalvo(int dura) { this.dura = dura; }
}
