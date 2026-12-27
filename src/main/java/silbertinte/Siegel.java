package silbertinte;

import com.mojang.serialization.Codec;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.Nullable;

/**
 * Sellos y su trazo sobre la rejilla de 3x3:
 * <pre>0 1 2
 * 3 4 5
 * 6 7 8</pre>
 */
public enum Siegel implements StringRepresentable {
    // De hechizo
    PFEIL(false, 7, 4, 1, 3, 1, 5),
    BLUETE(false, 1, 5, 7, 3, 1, 4, 7),
    MANTEL(false, 6, 3, 1, 5, 8),
    SPUR(false, 0, 4, 8, 6, 4, 2),
    // De golem
    ERNTE(true, 6, 7, 8, 7, 4, 0, 4, 2),
    FAELLER(true, 7, 4, 3, 1, 5, 4),
    WACHT(true, 0, 2, 5, 7, 3, 0),
    TRAEGER(true, 0, 3, 6, 8, 5, 2),
    HIRTE(true, 7, 4, 5, 2, 1),
    GRUBE(true, 0, 1, 4, 5, 8),
    LATERNE(true, 1, 3, 7, 5, 1, 4);

    public static final Codec<Siegel> CODEC = StringRepresentable.fromEnum(Siegel::values);

    public final boolean golem;
    public final List<Integer> trazo;

    Siegel(boolean golem, Integer... trazo) {
        this.golem = golem;
        this.trazo = List.of(trazo);
    }

    /** Lineas del trazo como conjunto: no importan ni el orden ni el sentido. */
    static Set<Integer> lineas(List<Integer> t) {
        Set<Integer> r = new HashSet<>();
        for (int i = 1; i < t.size(); i++) {
            int x = t.get(i - 1), y = t.get(i);
            if (x == y) continue;
            int medio = medio(x, y);
            if (medio < 0) r.add(clave(x, y));
            else { // una linea larga equivale a sus dos mitades
                r.add(clave(x, medio));
                r.add(clave(medio, y));
            }
        }
        return r;
    }

    private static int clave(int x, int y) { return Math.min(x, y) * 9 + Math.max(x, y); }

    private static int medio(int x, int y) {
        int dx = x % 3 + y % 3, dy = x / 3 + y / 3;
        boolean larga = Math.abs(x % 3 - y % 3) != 1 && Math.abs(x / 3 - y / 3) != 1;
        return larga ? dy / 2 * 3 + dx / 2 : -1;
    }

    /** Si el recorrido cabe en la rejilla. */
    static boolean valido(List<Integer> t) { return t.size() > 1 && t.size() <= 64 && t.stream().allMatch(n -> n >= 0 && n < 9); }

    public static @Nullable Siegel deTrazo(List<Integer> t) {
        if (!valido(t)) return null;
        Set<Integer> l = lineas(t);
        for (Siegel s : values()) if (lineas(s.trazo).equals(l)) return s;
        return null;
    }

    /** Id con el que se guarda en {@link Entdeckung}. */
    public String entrada() { return "siegel/" + getSerializedName(); }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    public MutableComponent nombre() { return Component.translatable("siegel.silbertinte." + getSerializedName()); }

    /** Comprueba que no hay trazos repetidos ni irreconocibles. La llama PruebaBase. */
    public static void comprobar() {
        Set<Set<Integer>> vistos = new HashSet<>();
        for (Siegel s : values()) {
            if (!vistos.add(lineas(s.trazo))) throw new IllegalStateException("Trazo repetido: " + s);
            if (deTrazo(s.trazo.reversed()) != s) throw new IllegalStateException("No se reconoce: " + s);
        }
    }
}
