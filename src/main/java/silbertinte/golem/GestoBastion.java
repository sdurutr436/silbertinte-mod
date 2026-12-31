package silbertinte.golem;

enum GestoBastion { // con lo que duran, en ticks
    ESCUPIR_EL_TAPON(64), CHOCAR_LOS_BRAZOS(70), SENTARSE(150), HACERSE_EL_BLOQUE(130);

    final int dura;

    GestoBastion(int dura) { this.dura = dura; }
}
