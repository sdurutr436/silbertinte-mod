package silbertinte.siegel;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class Trazos {
    public static Set<Integer> tramos(List<? extends List<Integer>> lineas) { // cada tramo es a*9+b, con a < b
        Set<Integer> r = new LinkedHashSet<>();
        for (List<Integer> l : lineas)
            for (int i = 1; i < l.size(); i++) {
                int x = l.get(i - 1), y = l.get(i);
                if (x == y) continue;
                boolean larga = Math.abs(x % 3 - y % 3) != 1 && Math.abs(x / 3 - y / 3) != 1;
                if (larga) {
                    int m = (x + y) / 2;
                    r.add(clave(x, m));
                    r.add(clave(m, y));
                } else r.add(clave(x, y));
            }
        return r;
    }

    private static int clave(int x, int y) { return Math.min(x, y) * 9 + Math.max(x, y); }

    static List<Integer> unir(List<? extends List<Integer>> lineas) { // vacio si hay trozos separados
        Set<Integer> quedan = tramos(lineas);
        List<Integer> camino = new ArrayList<>();
        if (quedan.isEmpty()) return camino;
        int inicio = quedan.iterator().next() / 9;
        camino.add(inicio);
        recorrer(inicio, quedan, camino);
        return quedan.isEmpty() ? camino : new ArrayList<>();
    }

    private static void recorrer(int punto, Set<Integer> quedan, List<Integer> camino) {
        for (int otro = 0; otro < 9; otro++)
            if (otro != punto && quedan.remove(clave(punto, otro))) {
                camino.add(otro);
                recorrer(otro, quedan, camino);
                camino.add(punto);
            }
    }

    private Trazos() {}
}
