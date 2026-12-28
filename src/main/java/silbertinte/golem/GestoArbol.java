package silbertinte.golem;

import java.util.List;

enum GestoArbol { // con lo que duran, en ticks
    SACUDIR_LA_COPA(36), ESTIRARSE_AL_SOL(80), CHOCAR_LOS_PUNOS(40), ESCONDERSE(90), SALUDAR(50);

    private static final List<GestoArbol>
        GRANDE = List.of(SACUDIR_LA_COPA, ESTIRARSE_AL_SOL, CHOCAR_LOS_PUNOS),
        COLOSO = List.of(SACUDIR_LA_COPA, ESTIRARSE_AL_SOL, ESCONDERSE, SALUDAR); // con quien vive en el hueco

    final int dura;

    GestoArbol(int dura) { this.dura = dura; }

    static List<GestoArbol> de(Tamano t) { return t == Tamano.COLOSO ? COLOSO : GRANDE; }
}
