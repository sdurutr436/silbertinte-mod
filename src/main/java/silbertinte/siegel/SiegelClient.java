package silbertinte.siegel;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import org.jspecify.annotations.Nullable;
import silbertinte.Netz;
import silbertinte.pantalla.Pieza;
import silbertinte.pantalla.Zona;
import silbertinte.siegel.pantalla.Anillo;
import silbertinte.siegel.pantalla.Avisos;
import silbertinte.siegel.pantalla.Gasto;
import silbertinte.siegel.pantalla.Guia;
import silbertinte.siegel.pantalla.Guias;
import silbertinte.siegel.pantalla.Inscripciones;
import silbertinte.siegel.pantalla.Marcas;
import silbertinte.siegel.pantalla.Pergamino;
import silbertinte.siegel.pantalla.Rejilla;
import silbertinte.siegel.pantalla.Tinteros;
import silbertinte.siegel.pantalla.Tintas;
import silbertinte.siegel.pantalla.Trazado;

final class SiegelClient extends Screen {
    private final Dibujo.Abrir datos;
    private final @Nullable BlockPos bloque; // null si se dibuja en papel
    private final Guias guias;
    private final Marcas marcas;
    private final Trazado trazado = new Trazado();
    private final Tintas tintas;
    private Rejilla rejilla;
    private List<Pieza> piezas = List.of(); // de abajo arriba

    static void abrir(Dibujo.Abrir datos) {
        Minecraft.getInstance().gui.setScreen(
            new SiegelClient(datos, null, "silbertinte.siegel.pantalla.titulo", Guia.deSellos(datos.conocidos())));
    }

    static void abrir(Dibujo.Inscribir m) {
        List<Guia> caben = Guia.deInscripciones(Minecraft.getInstance().level.getBlockState(m.pos()), m.sabidas());
        if (caben.isEmpty()) return;
        SiegelClient p = new SiegelClient(new Dibujo.Abrir(m.izquierda(), 0, 0), m.pos(), "silbertinte.inscripcion.titulo", caben);
        p.seguir(0);
        Minecraft.getInstance().gui.setScreen(p);
    }

    private SiegelClient(Dibujo.Abrir datos, @Nullable BlockPos bloque, String titulo, List<Guia> guias) {
        super(Component.translatable(titulo));
        this.datos = datos;
        this.bloque = bloque;
        this.guias = new Guias(guias);
        this.marcas = new Marcas(datos.marcas());
        this.tintas = new Tintas(datos.izquierda() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
    }

    private void seguir(int guia) {
        guias.elegir(guia);
        if (guias.inscripcion() != null) tintas.elegir(guias.inscripcion().tinta);
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    protected void init() {
        Zona hoja = Pergamino.centrada(width, height);
        boolean papel = bloque == null;
        rejilla = new Rejilla(hoja, trazado, guias, tintas);
        piezas = List.of(
            new Pergamino(hoja, font, title),
            rejilla,
            papel ? new Anillo(hoja, font, marcas, tintas) : new Inscripciones(hoja, font, guias, this::inscribir),
            new Gasto(hoja, font, guias, marcas, tintas, papel),
            new Avisos(hoja, font, guias, trazado, tintas, papel),
            new Tinteros(hoja, font, tintas));
        piezas.forEach(this::addRenderableOnly);
        addRenderableWidget(Button.builder(guias.rotulo(), b -> {
            seguir(guias.siguiente());
            b.setMessage(guias.rotulo());
        }).bounds(hoja.x() + 12, hoja.y() + 204, 130, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("silbertinte.siegel.pantalla.terminar"), b -> terminar())
            .bounds(hoja.x() + 148, hoja.y() + 204, 80, 20).build());
    }

    private void inscribir(int guia) {
        seguir(guia);
        rebuildWidgets();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        tintas.repasar();
        super.extractRenderState(g, mx, my, parcial);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent ev, boolean doble) {
        if (super.mouseClicked(ev, doble)) return true;
        if (ev.button() == InputConstants.MOUSE_BUTTON_RIGHT) {
            trazado.limpiar();
            marcas.puestas().clear();
            return true;
        }
        return ev.button() == InputConstants.MOUSE_BUTTON_LEFT && piezas.reversed().stream().anyMatch(p -> p.clic(ev.x(), ev.y()));
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent ev, double dx, double dy) {
        if (!trazado.trazando()) return super.mouseDragged(ev, dx, dy);
        rejilla.arrastrar(ev.x(), ev.y());
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent ev) {
        if (!trazado.trazando() || ev.button() != InputConstants.MOUSE_BUTTON_LEFT) return super.mouseReleased(ev);
        trazado.soltar();
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent ev) {
        if (!ev.isConfirmation()) return super.keyPressed(ev);
        terminar();
        return true;
    }

    private void terminar() {
        if (tintas.ranura() < 0 || Trazos.tramos(trazado.lineas()).isEmpty()) return;
        List<Integer> recorrido = Trazos.unir(trazado.lineas()); // vacio si quedan trozos sueltos: borron
        Dibujo.Trazo trazo = new Dibujo.Trazo(recorrido, tintas.ranura(), datos.izquierda(), Dibujo.mascara(marcas.puestas()));
        Netz.alServidor(bloque == null ? trazo : new Dibujo.Grabar(bloque, trazo));
        onClose();
    }
}
