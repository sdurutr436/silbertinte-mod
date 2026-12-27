package silbertinte.siegel.pantalla;

import java.util.List;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import silbertinte.Inschrift;
import silbertinte.siegel.Trazos;

public final class Guias {
    private final List<Guia> todas;
    private int indice = -1; // -1 si no se quiere ninguna

    public Guias(List<Guia> todas) { this.todas = todas; }

    public List<Guia> todas() { return todas; }

    public int indice() { return indice; }

    public int siguiente() { return indice + 1 >= todas.size() ? -1 : indice + 1; }

    public void elegir(int n) { indice = n; }

    public @Nullable Guia elegida() { return indice < 0 ? null : todas.get(indice); }

    public @Nullable Inschrift inscripcion() { return indice < 0 ? null : todas.get(indice).inscripcion(); }

    public Component rotulo() {
        return Component.translatable("silbertinte.siegel.pantalla.guia",
            indice < 0 ? Component.translatable("silbertinte.siegel.pantalla.sin_guia") : todas.get(indice).nombre());
    }

    public @Nullable Component nombreDe(List<List<Integer>> lineas) {
        var tramos = Trazos.tramos(lineas);
        return todas.stream().filter(g -> Trazos.tramos(List.of(g.trazo())).equals(tramos))
            .map(Guia::nombre).reduce((a, b) -> b).orElse(null);
    }
}
