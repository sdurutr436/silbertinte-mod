package silbertinte.siegel.efecto;

import java.util.EnumMap;
import java.util.Map;
import silbertinte.Element;

final class Efectos {
    private static final Map<Element, Efecto> TODOS = new EnumMap<>(Element.class);

    static {
        for (Element e : Element.values()) TODOS.put(e, crear(e));
    }

    static Efecto de(Element e) { return TODOS.get(e); }

    private static Efecto crear(Element e) {
        return switch (e) {
            case SILBER -> new Silber();
            case FEUER -> new Feuer();
            case WASSER -> new Wasser();
            case ERDE -> new Erde();
            case WIND -> new Wind();
            case LICHT -> new Licht();
            case ORDNUNG -> new Ordnung();
            case ZERFALL -> new Zerfall();
            case BLITZ -> new Blitz();
            case FROST -> new Frost();
            case METALL -> new Metall();
            case LEBEN -> new Leben();
            case LEERE -> new Leere();
            case ZEIT -> new Zeit();
        };
    }

    private Efectos() {}
}
