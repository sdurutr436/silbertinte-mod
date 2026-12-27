package silbertinte.buch.pantalla;

import java.util.Map;
import java.util.Set;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;

public record Progreso(Set<String> conocidas, Map<String, Integer> practica, boolean gratis) { // gratis: en creativo
    boolean conocida(Eintrag e) { return conocidas.contains(e.id()); }

    public boolean estudiable(Eintrag e) { return e.abierta(conocidas); }

    boolean visible(Eintrag e) { return conocida(e) || estudiable(e); }

    public boolean alcanza(Eintrag e) { return gratis || e.alcanza(practica); }

    int de(Kategorie k) { return practica.getOrDefault(k.id(), 0); }
}
