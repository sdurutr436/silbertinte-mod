package silbertinte.buch.pantalla;

import net.minecraft.network.chat.Component;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;

public record Precio(Progreso progreso, Eintrag entrada) { // lo que dice el boton de estudiar
    public Component rotulo() {
        int propia = progreso.de(entrada.kategorie());
        if (progreso.alcanza(entrada)) return Component.translatable("reisebuch.silbertinte.estudiar", entrada.coste());
        if (propia < entrada.minimo()) return Component.translatable("reisebuch.silbertinte.practicar", propia, entrada.minimo());
        return Component.translatable("reisebuch.silbertinte.falta", propia + progreso.de(Kategorie.MUNDO), entrada.coste());
    }
}
