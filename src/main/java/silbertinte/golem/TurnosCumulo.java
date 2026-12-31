package silbertinte.golem;

import java.util.List;
import java.util.Map;

record TurnosCumulo(Map<String, Recorrido> recorridos, List<String> pesadas) implements Turnos { // el mismo orden siempre: con otro, las piedras se cruzarian
    @Override public Orden de(String pieza, Montaje como) { return recorridos.get(pieza).orden(); }
}
