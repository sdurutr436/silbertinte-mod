package silbertinte.golem;

import java.util.List;

final class AnimacionMontarBastion implements Montador {
    private static final List<String> GASTADAS = List.of("cintura", "cadera", "pie_der", "pie_izq", "puno_der", "puno_izq", "pecho_der", "pecho_izq");
    private static final Turnos TURNOS = new TurnosBastion();

    @Override public void montar(GolemModelo m, Montaje como, float x) {
        m.apagar(p -> 1 - TURNOS.de(p, como).puesta(x));
        if (como == Montaje.EROSION) Erosion.gastar(m, TURNOS, GASTADAS, x);
    }
}
