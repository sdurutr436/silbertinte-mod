package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import java.util.List;
import net.minecraft.util.Mth;

record OrdenMuro(float sale, float llega) { // cuando deja el muro una pieza y cuando encaja en el cuerpo, de 0 a 1
    static final float TIEMBLA = .1F, REVIENTA = .28F, ABRE = .8F;
    static final List<String> PESADAS = List.of("tronco_der", "tronco_izq", "pierna_der", "pierna_izq", "sillar_der", "sillar_izq", "puno_der", "puno_izq"); // las que se oyen
    private static final float TARDA = .18F, TURNO = .06F; // lo que tarda una pieza y lo que espera a su pareja

    static OrdenMuro de(String pieza, Montaje como) {
        String parte = pieza.split("_")[0];
        float turno = pieza.endsWith("_izq") ? TURNO : 0;
        return como == Montaje.ESTALLIDO ? estallido(parte, turno / 2) : erosion(parte, turno);
    }

    float puesta(float x) { return Mth.smoothstep(tramo(x, sale, llega)); }

    private static OrdenMuro erosion(String parte, float turno) { // de arriba abajo
        return switch (parte) {
            case "torso" -> new OrdenMuro(TIEMBLA, .5F);
            case "tapa", "cabeza" -> new OrdenMuro(ABRE, 1);
            default -> {
                float sale = turno + switch (parte) {
                    case "tronco" -> TIEMBLA;
                    case "cadera" -> TIEMBLA + 2 * TURNO;
                    case "pierna", "espinilla" -> .3F;
                    case "rodilla" -> .3F + TURNO;
                    case "sillar" -> .5F;
                    case "codo" -> .5F + TURNO;
                    default -> .64F;
                };
                yield new OrdenMuro(sale, sale + TARDA);
            }
        };
    }

    private static OrdenMuro estallido(String parte, float turno) { // salen todas a la vez y vuelven por turnos, de abajo arriba
        return switch (parte) {
            case "torso" -> new OrdenMuro(REVIENTA, .5F);
            case "tapa", "cabeza" -> new OrdenMuro(ABRE, .92F);
            default -> new OrdenMuro(REVIENTA, turno + switch (parte) {
                case "espinilla" -> .46F;
                case "pierna", "rodilla" -> .5F;
                case "cadera", "tronco" -> .55F;
                case "sillar" -> .66F;
                case "codo" -> .7F;
                default -> .76F;
            });
        };
    }
}
