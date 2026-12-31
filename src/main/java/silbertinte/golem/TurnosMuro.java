package silbertinte.golem;

import java.util.List;

final class TurnosMuro implements Turnos {
    private static final List<String> PESADAS = List.of("tronco", "muslo_der", "muslo_izq", "hombro_der", "hombro_izq", "canto3_der", "canto3_izq");
    private static final float TARDA = .5F; // en deslizarse una piedra

    @Override public List<String> pesadas() { return PESADAS; }

    @Override public Orden de(String pieza, Montaje como) {
        String parte = Turnos.parte(pieza);
        float turno = Turnos.espera(pieza);
        return switch (como) {
            case EROSION -> erosion(parte, turno);
            case BISAGRA -> bisagra(parte, turno);
        };
    }

    private static Orden erosion(String parte, float turno) { // una piedra detras de otra, sin prisa
        return switch (parte) {
            case "torso", "tronco", "cadera" -> new Orden(Orden.EMPIEZA, .6F);
            case "tapa", "cabeza" -> new Orden(Orden.ABRE, 1);
            default -> {
                float sale = turno + switch (parte) {
                    case "muslo", "pie", "rodilla" -> Orden.EMPIEZA;
                    case "hombro" -> .18F;
                    case "canto1" -> .22F;
                    case "canto2" -> .3F;
                    default -> .36F;
                };
                yield new Orden(sale, sale + TARDA);
            }
        };
    }

    private static Orden bisagra(String parte, float turno) { // se separan las piernas, suben los hombros y tras ellos los cantos
        return switch (parte) {
            case "torso", "tronco", "cadera", "muslo", "pie" -> new Orden(Orden.TIEMBLA, .5F);
            case "rodilla" -> new Orden(Orden.TIEMBLA + turno, .55F + turno);
            case "hombro" -> new Orden(.3F + turno, .75F + turno);
            case "canto1" -> new Orden(.35F + turno, .8F + turno);
            case "tapa", "cabeza" -> new Orden(Orden.ABRE, 1);
            default -> new Orden(.45F + turno, .88F + turno);
        };
    }
}
