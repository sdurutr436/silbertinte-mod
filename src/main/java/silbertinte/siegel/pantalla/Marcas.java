package silbertinte.siegel.pantalla;

import java.util.EnumSet;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import silbertinte.Rand;

public final class Marcas {
    private final int aprendidas; // un bit por Rand
    private final Set<Rand> puestas = EnumSet.noneOf(Rand.class);

    public Marcas(int aprendidas) { this.aprendidas = aprendidas; }

    public Set<Rand> puestas() { return puestas; }

    @Nullable String bloqueo(Rand r) { // null si se puede
        if ((aprendidas & 1 << r.ordinal()) == 0) return "silbertinte.siegel.pantalla.no_aprendida";
        if (puestas.contains(r)) return null;
        if (puestas.contains(r.opuesto())) return "silbertinte.siegel.pantalla.opuesta";
        return puestas.size() >= Rand.MAXIMO ? "silbertinte.siegel.pantalla.llena" : null;
    }

    boolean alternar(Rand r) {
        if (bloqueo(r) != null) return false;
        return puestas.remove(r) || puestas.add(r);
    }
}
