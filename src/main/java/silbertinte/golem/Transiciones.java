package silbertinte.golem;

import java.util.EnumMap;
import java.util.Map;
import org.jspecify.annotations.Nullable;

final class Transiciones { // la unica tabla: lo que no esta aqui no cambia nada
    private static final Map<Estado, Map<Causa, Estado>> TABLA = new EnumMap<>(Estado.class);

    static {
        en(Estado.APAGADO, Map.of(
            Causa.ENCENDER, Estado.DESPERTANDO));
        en(Estado.DESPERTANDO, Map.of(
            Causa.TERMINA, Estado.ESPERANDO,
            Causa.APAGAR, Estado.APAGANDOSE));
        en(Estado.LEVANTANDOSE, Map.of(
            Causa.TERMINA, Estado.ESPERANDO,
            Causa.APAGAR, Estado.APAGANDOSE));
        en(Estado.ESPERANDO, Map.of(
            Causa.PELIGRO, Estado.COMBATIENDO,
            Causa.TRABAJO, Estado.TRABAJANDO,
            Causa.ESPERA_AGOTADA, Estado.REPOSANDO,
            Causa.APAGAR, Estado.APAGANDOSE));
        en(Estado.TRABAJANDO, Map.of(
            Causa.PELIGRO, Estado.COMBATIENDO,
            Causa.SIN_TAREA, Estado.ESPERANDO,
            Causa.APAGAR, Estado.APAGANDOSE));
        en(Estado.COMBATIENDO, Map.of( // el trabajo espera a que no quede peligro
            Causa.SIN_TAREA, Estado.ESPERANDO,
            Causa.APAGAR, Estado.APAGANDOSE));
        en(Estado.REPOSANDO, Map.of(
            Causa.PELIGRO, Estado.LEVANTANDOSE,
            Causa.TRABAJO, Estado.LEVANTANDOSE,
            Causa.GOLPE, Estado.LEVANTANDOSE,
            Causa.ENCENDER, Estado.LEVANTANDOSE,
            Causa.APAGAR, Estado.APAGADO)); // ya esta plegado
        en(Estado.APAGANDOSE, Map.of(
            Causa.TERMINA, Estado.APAGADO,
            Causa.ENCENDER, Estado.DESPERTANDO));
    }

    static @Nullable Estado tras(Estado e, Causa c) { return TABLA.get(e).get(c); }

    private static void en(Estado e, Map<Causa, Estado> salidas) { TABLA.put(e, salidas); }

    private Transiciones() {}
}
