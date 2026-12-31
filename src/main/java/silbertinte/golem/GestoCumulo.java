package silbertinte.golem;

enum GestoCumulo { // con lo que duran, en ticks
    CHOCAR_LOS_BRAZOS(80), RECOLOCAR_UNA_PIEDRA(90), SACUDIRSE(60), HACERSE_EL_BLOQUE(150);

    final int dura;

    GestoCumulo(int dura) { this.dura = dura; }
}
