package silbertinte.golem;

import java.util.List;

final class TurnosBastion implements Turnos { // sube el cuerpo, las piernas salen de los brazos y se meten debajo, los brazos se apartan y se abren el pecho y la tapa
    private static final List<String> PESADAS = List.of("cintura", "pata_der", "pata_izq", "pie_der", "pie_izq", "puno_der", "puno_izq", "pecho_der", "pecho_izq");

    @Override public List<String> pesadas() { return PESADAS; }

    @Override public Orden de(String pieza, Montaje como) {
        float turno = Turnos.espera(pieza);
        return switch (Turnos.parte(pieza)) {
            case "torso", "cintura", "espalda" -> new Orden(como == Montaje.EROSION ? Orden.EMPIEZA : Orden.TIEMBLA, .42F);
            case "pie" -> new Orden(.12F + turno, .4F + turno);
            case "pata" -> new Orden(.36F + turno, .66F + turno);
            case "codo", "puno" -> new Orden(.45F + turno, .78F + turno);
            case "pecho" -> new Orden(.6F + turno, .86F + turno);
            default -> new Orden(Orden.ABRE, 1); // la tapa y la cara
        };
    }
}
