package silbertinte.golem;

enum GestoBarro { // con lo que duran, en ticks
    ASOMARSE(70), SACUDIRSE(34), MIRARSE_LOS_PUNOS(80);

    final int dura;

    GestoBarro(int dura) { this.dura = dura; }
}
