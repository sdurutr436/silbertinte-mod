package silbertinte.buch.pantalla;

import java.util.List;
import net.minecraft.util.Mth;
import silbertinte.buch.Reisebuch;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;

public final class Lectura {
    private static Kategorie categoria = Kategorie.MUNDO; // se conservan entre aperturas
    private static int elegida;

    private int filas = 1, primera;

    public Kategorie categoria() { return categoria; }

    public int elegida() { return elegida; }

    int primera() { return primera; }

    int ultima() { return Math.min(entradas().size(), primera + filas); } // sin incluirla

    List<Eintrag> entradas() { return Reisebuch.EINTRAEGE.stream().filter(e -> e.kategorie() == categoria).toList(); }

    public Eintrag entrada() { return entradas().get(elegida); }

    public boolean hayEncima() { return primera > 0; }

    public boolean hayDebajo() { return ultima() < entradas().size(); }

    public void caben(int n) { filas = n; }

    public void elegir(int n) {
        elegida = Mth.clamp(n, 0, entradas().size() - 1);
        primera = Mth.clamp(primera, Math.max(0, elegida - filas + 1), elegida);
        desplazar(0);
    }

    public void desplazar(int n) { primera = Mth.clamp(primera + n, 0, Math.max(0, entradas().size() - filas)); }

    public boolean cambiar(Kategorie k) {
        if (k == categoria) return false;
        categoria = k;
        primera = 0;
        elegir(0);
        return true;
    }
}
