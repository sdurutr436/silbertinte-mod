package silbertinte.golem;

enum GestoBrote { // con lo que duran, en ticks
    TEMBLAR(34), MIRARSE_LA_HOJA(70), GIRAR_LA_HOJA(44);

    final int dura;

    GestoBrote(int dura) { this.dura = dura; }
}
