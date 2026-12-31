package silbertinte.golem;

import java.util.List;

final class AnimacionMontarMuro implements Montador {
    private static final List<String> GASTADAS = List.of("tronco", "muslo_der", "muslo_izq", "pie_der", "pie_izq", "hombro_der", "hombro_izq", "canto2_der", "canto2_izq", "canto3_der", "canto3_izq"),
        PUERTAS = List.of("hombro_der", "hombro_izq", "canto1_der", "canto1_izq");
    private static final float BARRIDO = 8; // lo que se adelanta un hombro al girar, en pixeles
    private static final Turnos TURNOS = new TurnosMuro();

    @Override public void montar(GolemModelo m, Montaje como, float x) {
        m.apagar(p -> 1 - TURNOS.de(p, como).puesta(x));
        for (String p : PUERTAS) m.pieza(p).z -= BARRIDO * TURNOS.viaje(p, como, x); // giran por delante, como puertas
        if (como == Montaje.EROSION) Erosion.gastar(m, TURNOS, GASTADAS, x);
    }
}
