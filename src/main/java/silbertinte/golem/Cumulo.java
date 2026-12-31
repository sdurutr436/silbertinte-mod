package silbertinte.golem;

import java.util.List;
import java.util.Map;

enum Cumulo { // los que son un monton de rocas: cada uno, el anterior con mas piedras
    CANTERA(Recorridos.cantera(), List.of("vientre", "pie_der", "pie_izq", "puno_der", "puno_izq", "hombro_der", "hombro_izq", "tejo_der", "tejo_izq", "pecho_der"), "tejo_izq", 130, 54, 18, 7.5F, .6F, 0),
    PENASCO(Recorridos.penasco(), List.of("vientre", "espolon_der", "espolon_izq", "puno_der", "humero_der", "humero_izq", "trasera_der", "trasera_izq", "pie_der", "pie_izq", "pecho_der"), "nuca", 160, 68, 22, 10, .7F, 9);

    final Turnos turnos;
    final Map<String, Recorrido> recorridos;
    final String suelta; // la que se recoloca de vez en cuando
    final int despertar, plegar, accion; // en ticks
    final float hondo, juntos, asoma; // medio fondo del brazo; giro con que se tocan los punos; y lo de Concha.asomar

    Cumulo(Map<String, Recorrido> recorridos, List<String> pesadas, String suelta, int despertar, int plegar, int accion, float hondo, float juntos, float asoma) {
        this.recorridos = recorridos;
        turnos = new TurnosCumulo(recorridos, pesadas);
        this.suelta = suelta;
        this.despertar = despertar;
        this.plegar = plegar;
        this.accion = accion;
        this.hondo = hondo;
        this.juntos = juntos;
        this.asoma = asoma;
    }

    static Cumulo de(Tamano t) { return t == Tamano.COLOSO ? PENASCO : CANTERA; }
}
