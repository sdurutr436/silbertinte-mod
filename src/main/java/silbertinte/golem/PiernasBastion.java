package silbertinte.golem;

import java.util.List;

final class PiernasBastion { // el bloque que duerme en la muesca del brazo y, de pie, va entre el pie y el vientre
    static final List<String> BLOQUES = List.of("pata_der", "pata_izq");
    private static final float SUBE = 6, ANTES = 2.2F; // SUBE: del suelo al alto del pie; en pixeles

    static void rodear(GolemModelo m, String bloque, float puesta) { // sube antes de meterse, y al reves: no atraviesa el pie
        m.pieza(bloque).y -= SUBE * (Math.min(1, ANTES * puesta) - puesta);
    }

    private PiernasBastion() {}
}
