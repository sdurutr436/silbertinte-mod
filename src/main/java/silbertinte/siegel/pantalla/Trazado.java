package silbertinte.siegel.pantalla;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;
import silbertinte.siegel.Dibujo;

public final class Trazado {
    private final List<List<Integer>> lineas = new ArrayList<>();
    private @Nullable List<Integer> actual;

    public List<List<Integer>> lineas() { return lineas; } // sin la que se esta trazando

    public boolean trazando() { return actual != null; }

    int ultimo() { return actual.getLast(); }

    List<List<Integer>> todas() {
        List<List<Integer>> r = new ArrayList<>(lineas);
        if (actual != null) r.add(actual);
        return r;
    }

    void empezar(int punto) { actual = new ArrayList<>(List.of(punto)); }

    boolean anadir(int punto) {
        if (actual == null || actual.getLast() == punto || actual.size() >= Dibujo.MAXIMO) return false;
        return actual.add(punto);
    }

    public void soltar() {
        if (actual.size() > 1) lineas.add(actual);
        actual = null;
    }

    public void limpiar() {
        lineas.clear();
        actual = null;
    }
}
