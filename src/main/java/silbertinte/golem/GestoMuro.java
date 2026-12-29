package silbertinte.golem;

enum GestoMuro { // con lo que duran, en ticks
    ESCUPIR_EL_TAPON(64), MIRARSE_EL_PUNO(80), ENCAJARSE_UN_SILLAR(64), HACERSE_EL_MURO(130);

    final int dura;

    GestoMuro(int dura) { this.dura = dura; }
}
