package silbertinte.buch.pantalla;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Mth;

public final class Paginas {
    private List<List<Trozo>> hojas = List.of();
    private int numero;

    public void abrir(List<Trozo> trozos, int alto) {
        hojas = repartir(trozos, alto);
        numero = 0;
    }

    List<Trozo> actual() { return hojas.get(numero); }

    int numero() { return numero; }

    int total() { return hojas.size(); }

    public boolean hayAntes() { return numero > 0; }

    public boolean hayDespues() { return numero < hojas.size() - 1; }

    public boolean pasar(int n) {
        int antes = numero;
        numero = Mth.clamp(numero + n, 0, hojas.size() - 1);
        return numero != antes;
    }

    private static List<List<Trozo>> repartir(List<Trozo> trozos, int alto) {
        List<List<Trozo>> r = new ArrayList<>();
        List<Trozo> hoja = new ArrayList<>();
        int libre = alto;
        for (Trozo t : trozos) {
            if (t.alto() > libre && !hoja.isEmpty()) {
                r.add(hoja);
                hoja = new ArrayList<>();
                libre = alto;
            }
            hoja.add(t);
            libre -= t.alto();
        }
        r.add(hoja);
        return r;
    }
}
