package silbertinte.golem;

import java.util.List;
import net.minecraft.util.Mth;

final class AnimacionMontarBastion implements Montador {
    private static final List<String> ROZAN = List.of("cintura", "pie_der", "pie_izq", "puno_der", "puno_izq", "pecho_der", "pecho_izq");
    private static final float VUELTA = Mth.PI;
    private static final Turnos TURNOS = new TurnosBastion();

    @Override public void montar(GolemModelo m, Montaje como, float x) {
        m.apagar(p -> 1 - TURNOS.de(p, como).puesta(x));
        for (String b : PiernasBastion.BLOQUES) PiernasBastion.rodear(m, b, TURNOS.de(b, como).puesta(x));
        rodar(m, "codo_der", -1, como, x);
        rodar(m, "codo_izq", 1, como, x);
        if (como == Montaje.EROSION) Erosion.rozar(m, TURNOS, ROZAN, x);
    }

    private static void rodar(GolemModelo m, String bola, int lado, Montaje como, float x) { // de encima del brazo a su lado de dentro
        m.pieza(bola).zRot += lado * VUELTA * (1 - TURNOS.de(bola, como).puesta(x));
    }
}
