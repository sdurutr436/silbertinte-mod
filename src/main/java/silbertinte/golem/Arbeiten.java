package silbertinte.golem;

import java.util.Map;
import silbertinte.Siegel;

final class Arbeiten { // que trabajo toca con cada sello
    static final Arbeit DEPOSITAR = new Descarga(), VOLVER = new Regreso();

    private static final Map<Siegel, Arbeit> POR_SELLO = Map.of(
        Siegel.ERNTE, new Cosecha(),
        Siegel.FAELLER, new Tala(),
        Siegel.WACHT, new Guardia(),
        Siegel.TRAEGER, new Acarreo(),
        Siegel.HIRTE, new SegunTamano(new Pastoreo(), new Rebano()),
        Siegel.GRUBE, new SegunTamano(new Vetas(), new Cantera()),
        Siegel.LATERNE, new Alumbrado());

    static Arbeit de(Siegel s) { return POR_SELLO.getOrDefault(s, VOLVER); }

    private Arbeiten() {}
}
