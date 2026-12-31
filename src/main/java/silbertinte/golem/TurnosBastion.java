package silbertinte.golem;

import java.util.List;

final class TurnosBastion implements Turnos { // sube el cuerpo, las piernas salen de los brazos y se meten debajo, los brazos se apartan y se abren el pecho y la tapa
    private static final List<String> PESADAS = List.of("cintura", "cadera", "pie_der", "pie_izq", "puno_der", "puno_izq", "pecho_der", "pecho_izq");

    @Override public List<String> pesadas() { return PESADAS; }

    @Override public Orden de(String pieza, Montaje como) {
        float turno = Turnos.espera(pieza);
        return switch (Turnos.parte(pieza)) {
            case "torso", "cintura", "cadera", "espalda" -> new Orden(como == Montaje.EROSION ? Orden.EMPIEZA : Orden.TIEMBLA, .5F);
            case "pie", "pata" -> new Orden(.15F + turno, .55F + turno);
            case "codo", "puno" -> new Orden(.35F + turno, .75F + turno);
            case "pecho" -> new Orden(.55F + turno, .85F + turno);
            default -> new Orden(Orden.ABRE, 1); // la tapa y la cara
        };
    }
}
