package silbertinte.buch;

import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.buch.pantalla.Colores;
import silbertinte.buch.pantalla.Contador;
import silbertinte.buch.pantalla.Contenido;
import silbertinte.buch.pantalla.Hoja;
import silbertinte.buch.pantalla.Indice;
import silbertinte.buch.pantalla.Lectura;
import silbertinte.buch.pantalla.Paginas;
import silbertinte.buch.pantalla.Pestanas;
import silbertinte.buch.pantalla.Tapas;
import silbertinte.pantalla.BotonGlifo;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;

final class ReisebuchClient extends Screen {
    private final Set<String> conocidas;
    private final Lectura lectura = new Lectura();
    private final Paginas paginas = new Paginas();
    private Zona libro;
    private List<Pieza> piezas = List.of(); // de abajo arriba

    private ReisebuchClient(List<String> descubiertas) {
        super(Component.translatable("item.silbertinte.reisebuch"));
        conocidas = Set.copyOf(descubiertas);
    }

    static void abrir(List<String> descubiertas) {
        Minecraft.getInstance().gui.setScreen(new ReisebuchClient(descubiertas));
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    protected void init() {
        int ancho = Math.min(width - 2 * (Pestanas.LADO + Pestanas.HUECO), 400), alto = Math.min(height - 16, 240);
        libro = new Zona((width - ancho) / 2, (height - alto) / 2, ancho, alto);
        lectura.caben(Indice.filas(libro));
        elegir(lectura.elegida());
        piezas = List.of(
            new Pestanas(libro, font, lectura, this::cambiar),
            new Tapas(libro),
            new Indice(libro, font, lectura, conocidas, this::tocar),
            new Contador(libro, font, conocidas),
            new Hoja(libro, font, paginas));
        piezas.forEach(this::addRenderableOnly);
        flechas();
    }

    private void flechas() {
        int medio = libro.medio(), pie = libro.abajo() - 18;
        addRenderableWidget(new BotonGlifo(font, "◀", new Zona(medio + 6, pie, 24, 18), 6, 5, Colores.TINTA, paginas::hayAntes, () -> pasar(-1)));
        addRenderableWidget(new BotonGlifo(font, "▶", new Zona(libro.derecha() - 30, pie, 26, 18), 12, 5, Colores.TINTA, paginas::hayDespues, () -> pasar(1)));
        addRenderableWidget(new BotonGlifo(font, "▲", new Zona(medio - 24, libro.y() + 4, 20, 16), 8, 4, Colores.SUAVE, lectura::hayEncima, () -> lectura.desplazar(-1)));
        addRenderableWidget(new BotonGlifo(font, "▼", new Zona(medio - 24, pie - 14, 20, 16), 8, 6, Colores.SUAVE, lectura::hayDebajo, () -> lectura.desplazar(1)));
    }

    private void elegir(int n) {
        lectura.elegir(n);
        Eintrag e = lectura.entrada();
        paginas.abrir(new Contenido(font, libro.ancho() / 2 - 20).de(e, conocidas.contains(e.id())), libro.alto() - 36);
    }

    private void tocar(int n) {
        elegir(n);
        sonar();
    }

    private void cambiar(Kategorie k) {
        if (lectura.cambiar(k)) tocar(0);
    }

    private void saltar(int n) { // a la categoria de al lado, si la hay
        cambiar(Kategorie.values()[Mth.clamp(lectura.categoria().ordinal() + n, 0, Kategorie.values().length - 1)]);
    }

    private void pasar(int n) {
        if (paginas.pasar(n)) sonar();
    }

    private void sonar() {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent ev, boolean doble) {
        return piezas.reversed().stream().anyMatch(p -> p.clic(ev.x(), ev.y())) || super.mouseClicked(ev, doble);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        int n = -(int) Math.signum(sy);
        if (mx < libro.medio()) lectura.desplazar(n);
        else if (mx < libro.derecha()) pasar(n);
        else saltar(n);
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent ev) {
        if (ev.isUp()) elegir(lectura.elegida() - 1);
        else if (ev.isDown()) elegir(lectura.elegida() + 1);
        else if (ev.isLeft()) retroceder();
        else if (ev.isRight()) avanzar();
        else return super.keyPressed(ev);
        return true;
    }

    private void retroceder() {
        if (paginas.hayAntes()) pasar(-1);
        else saltar(-1);
    }

    private void avanzar() {
        if (paginas.hayDespues()) pasar(1);
        else saltar(1);
    }
}
