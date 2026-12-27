package silbertinte.siegel;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Netz;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

/** Pantalla de dibujo: pergamino con rejilla de 3x3 y las ocho marcas alrededor. Solo cliente. */
final class SiegelClient extends Screen {
    private static final int ANCHO = 240, ALTO = 230, PASO = 44, CENTRO = 92;
    /** Donde va cada marca respecto al centro de la rejilla, en el orden de {@link Rand}. */
    private static final int[][] ANILLO = {{0, -62}, {72, -54}, {86, 0}, {72, 54}, {0, 62}, {-72, 54}, {-86, 0}, {-72, -54}};

    private final Dibujo.Abrir datos;
    private final List<List<Integer>> lineas = new ArrayList<>();
    private final List<Siegel> guias = new ArrayList<>();
    private final EnumSet<Rand> marcas = EnumSet.noneOf(Rand.class);
    private @Nullable List<Integer> actual;
    private int guia = -1; // sin guia
    private int ranura = -1;
    private int x0, y0;

    static void abrir(Dibujo.Abrir datos) {
        Minecraft.getInstance().gui.setScreen(new SiegelClient(datos));
    }

    private SiegelClient(Dibujo.Abrir datos) {
        super(Component.translatable("silbertinte.siegel.pantalla.titulo"));
        this.datos = datos;
        for (Siegel s : Siegel.values()) if ((datos.conocidos() & 1 << s.ordinal()) != 0) guias.add(s);
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    protected void init() {
        x0 = (width - ANCHO) / 2;
        y0 = (height - ALTO) / 2;
        addRenderableWidget(Button.builder(textoGuia(), b -> {
            guia = guia + 1 >= guias.size() ? -1 : guia + 1;
            b.setMessage(textoGuia());
        }).bounds(x0 + 12, y0 + 204, 130, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("silbertinte.siegel.pantalla.terminar"), b -> terminar())
            .bounds(x0 + 148, y0 + 204, 80, 20).build());
    }

    private Component textoGuia() {
        return Component.translatable("silbertinte.siegel.pantalla.guia",
            guia < 0 ? Component.translatable("silbertinte.siegel.pantalla.sin_guia") : guias.get(guia).nombre());
    }

    /** Ranuras del inventario con tinta, una por elemento. */
    private List<Integer> tintas() {
        List<Integer> r = new ArrayList<>();
        List<Element> vistos = new ArrayList<>();
        var inv = minecraft.player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            Element e = Dibujo.tinta(inv.getItem(i));
            if (e != null && !vistos.contains(e)) {
                vistos.add(e);
                r.add(i);
            }
        }
        return r;
    }

    private int puntoX(int n) { return x0 + ANCHO / 2 + (n % 3 - 1) * PASO; }

    private int puntoY(int n) { return y0 + CENTRO + (n / 3 - 1) * PASO; }

    private int puntoEn(double x, double y, int radio) {
        for (int n = 0; n < 9; n++) {
            double dx = x - puntoX(n), dy = y - puntoY(n);
            if (dx * dx + dy * dy <= radio * radio) return n;
        }
        return -1;
    }

    private int marcaX(Rand r) { return x0 + ANCHO / 2 + ANILLO[r.ordinal()][0]; }

    private int marcaY(Rand r) { return y0 + CENTRO + ANILLO[r.ordinal()][1]; }

    private @Nullable Rand marcaEn(double x, double y) {
        for (Rand r : Rand.values()) {
            double dx = x - marcaX(r), dy = y - marcaY(r);
            if (dx * dx + dy * dy <= 81) return r;
        }
        return null;
    }

    /** Por que no se puede marcar, o null si se puede (o ya esta marcada). */
    private @Nullable String bloqueo(Rand r) {
        if ((datos.marcas() & 1 << r.ordinal()) == 0) return "silbertinte.siegel.pantalla.no_aprendida";
        if (marcas.contains(r)) return null;
        if (marcas.contains(r.opuesto())) return "silbertinte.siegel.pantalla.opuesta";
        return marcas.size() >= Rand.MAXIMO ? "silbertinte.siegel.pantalla.llena" : null;
    }

    private void anadir(int n) {
        if (actual == null || n < 0 || actual.getLast() == n || actual.size() >= Dibujo.MAXIMO) return;
        actual.add(n);
        minecraft.player.playSound(SoundEvents.BOOK_PAGE_TURN, 0.4F, 1.8F);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent ev, boolean doble) {
        if (super.mouseClicked(ev, doble)) return true;
        if (ev.button() == InputConstants.MOUSE_BUTTON_RIGHT) {
            lineas.clear();
            actual = null;
            marcas.clear();
            return true;
        }
        if (ev.button() != InputConstants.MOUSE_BUTTON_LEFT) return false;
        Rand marca = marcaEn(ev.x(), ev.y());
        if (marca != null) {
            if (bloqueo(marca) == null) {
                if (!marcas.remove(marca)) marcas.add(marca);
                minecraft.player.playSound(SoundEvents.BOOK_PAGE_TURN, 0.4F, 1.4F);
            }
            return true;
        }
        List<Integer> tintas = tintas();
        for (int i = 0; i < tintas.size(); i++) {
            int x = tintaX(i, tintas.size());
            if (ev.x() >= x && ev.x() < x + 16 && ev.y() >= y0 + 177 && ev.y() < y0 + 195) {
                ranura = tintas.get(i);
                return true;
            }
        }
        int n = puntoEn(ev.x(), ev.y(), 12);
        if (n < 0) return false;
        actual = new ArrayList<>(List.of(n));
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent ev, double dx, double dy) {
        if (actual == null) return super.mouseDragged(ev, dx, dy);
        anadir(puntoEn(ev.x(), ev.y(), 10));
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent ev) {
        if (actual == null || ev.button() != InputConstants.MOUSE_BUTTON_LEFT) return super.mouseReleased(ev);
        if (actual.size() > 1) lineas.add(actual);
        actual = null;
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent ev) {
        if (ev.isConfirmation()) {
            terminar();
            return true;
        }
        return super.keyPressed(ev);
    }

    private void terminar() {
        // Sin lineas o sin tinta no se envia nada: no se gasta nada.
        if (ranura < 0 || Trazos.tramos(lineas).isEmpty()) return;
        List<Integer> recorrido = Trazos.unir(lineas); // vacio si quedan trozos sueltos: borron
        Netz.alServidor(new Dibujo.Trazo(recorrido, ranura, datos.izquierda(), Dibujo.mascara(marcas)));
        onClose();
    }

    private int tintaX(int i, int total) { return x0 + ANCHO / 2 - total * 8 + i * 16; }

    private static void linea(GuiGraphicsExtractor g, double ax, double ay, double bx, double by, int grosor, int color) {
        g.pose().pushMatrix();
        g.pose().translate((float) ax, (float) ay);
        g.pose().rotate((float) Math.atan2(by - ay, bx - ax));
        g.fill(0, -grosor / 2, (int) Math.round(Math.hypot(bx - ax, by - ay)), grosor - grosor / 2, color);
        g.pose().popMatrix();
    }

    private void camino(GuiGraphicsExtractor g, List<Integer> t, int grosor, int color) {
        for (int i = 1; i < t.size(); i++)
            linea(g, puntoX(t.get(i - 1)), puntoY(t.get(i - 1)), puntoX(t.get(i)), puntoY(t.get(i)), grosor, color);
    }

    /** Texto centrado y sin sombra: sobre pergamino se lee mejor. */
    private void centrado(GuiGraphicsExtractor g, Component texto, int y, int color) {
        g.text(font, texto, x0 + (ANCHO - font.width(texto)) / 2, y0 + y, color, false);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float parcial) {
        g.blit(RenderPipelines.GUI_TEXTURED, Registro.id("textures/gui/pergamino.png"), x0, y0, 0, 0, ANCHO, ALTO, 256, 256);
        centrado(g, title, 10, 0xFF4A3420);

        List<Integer> tintas = tintas();
        if (!tintas.contains(ranura)) ranura = tintas.isEmpty() ? -1 : tintas.getFirst();
        var inv = minecraft.player.getInventory();
        Element elemento = ranura < 0 ? null : Dibujo.tinta(inv.getItem(ranura));
        int color = 0xFF000000 | (elemento == null ? 0x6B5A45 : elemento.color);

        if (guia >= 0) camino(g, guias.get(guia).trazo, 3, 0x504A3420);

        List<List<Integer>> todas = new ArrayList<>(lineas);
        if (actual != null) todas.add(actual);
        // Borde oscuro para que las tintas claras se vean sobre el pergamino.
        for (List<Integer> t : todas) camino(g, t, 6, 0xC0302018);
        for (List<Integer> t : todas) camino(g, t, 4, color);
        if (actual != null) {
            int ultimo = actual.getLast();
            linea(g, puntoX(ultimo), puntoY(ultimo), mx, my, 2, color & 0x90FFFFFF);
        }

        int encima = puntoEn(mx, my, 12);
        for (int n = 0; n < 9; n++) {
            int x = puntoX(n), y = puntoY(n), r = n == encima ? 6 : 4;
            boolean usado = false;
            for (List<Integer> t : todas) usado |= t.contains(n);
            if (n == encima) g.fill(x - r - 2, y - r - 2, x + r + 2, y + r + 2, color & 0x60FFFFFF);
            g.fill(x - r, y - r + 1, x + r, y + r - 1, 0xFF4A3420);
            g.fill(x - r + 1, y - r, x + r - 1, y + r, 0xFF4A3420);
            g.fill(x - r + 2, y - r + 2, x + r - 2, y + r - 2, usado || n == encima ? color : 0xFFB89C74);
        }

        Siegel sello = Siegel.deTrazo(Trazos.unir(todas));
        Component nombre = null;
        if (sello != null && guias.contains(sello))
            nombre = sello.nombre().withColor(0x4A3420);

        for (Rand r : Rand.values()) {
            int x = marcaX(r), y = marcaY(r);
            boolean marcada = marcas.contains(r), apagada = bloqueo(r) != null, sobre = marcaEn(mx, my) == r;
            int borde = apagada ? 0x384A3420 : 0xFF4A3420;
            if (sobre && !apagada) g.fill(x - 8, y - 8, x + 9, y + 9, color & 0x60FFFFFF);
            // Rombos, para no confundirlas con los puntos de la rejilla.
            for (int i = -6; i <= 6; i++) {
                int w = 6 - Math.abs(i);
                g.fill(x - w, y + i, x + w + 1, y + i + 1, borde);
                if (w > 1) g.fill(x - w + 2, y + i, x + w - 1, y + i + 1, marcada ? color : apagada ? 0x30B89C74 : 0xFFB89C74);
            }
            if (sobre) {
                List<FormattedCharSequence> ayuda = new ArrayList<>(List.of(r.nombre().getVisualOrderText()));
                String porque = bloqueo(r);
                if (porque != null) ayuda.add(Component.translatable(porque).withStyle(ChatFormatting.GRAY).getVisualOrderText());
                g.setTooltipForNextFrame(font, ayuda, mx, my);
            }
        }

        boolean infinito = minecraft.player.hasInfiniteMaterials();
        int trazos = 1 + marcas.size();
        boolean falta = !infinito && ranura >= 0 && Dibujo.quedan(inv.getItem(ranura)) < trazos;
        g.text(font, Component.translatable("silbertinte.siegel.pantalla.tinta", trazos), x0 + 12, y0 + 165, falta ? 0xFF8A2A1A : 0xFF4A3420, false);

        if (tintas.isEmpty()) centrado(g, Component.translatable("silbertinte.siegel.sin_tinta"), 181, 0xFF8A2A1A);
        if (!tintas.isEmpty() && Dibujo.ranuraPapel(inv) < 0 && !infinito)
            centrado(g, Component.translatable("silbertinte.siegel.sin_papel"), 165, 0xFF8A2A1A);
        else if (nombre != null) centrado(g, nombre, 165, 0xFF4A3420);
        for (int i = 0; i < tintas.size(); i++) {
            int x = tintaX(i, tintas.size()), y = y0 + 178;
            ItemStack pila = inv.getItem(tintas.get(i));
            if (tintas.get(i) == ranura) g.outline(x - 1, y - 1, 18, 18, 0xFF4A3420);
            g.item(pila, x, y);
            g.itemDecorations(font, pila, x, y);
            if (mx >= x && mx < x + 16 && my >= y && my < y + 16) g.setTooltipForNextFrame(font, pila.getHoverName(), mx, my);
        }
        super.extractRenderState(g, mx, my, parcial);
    }
}
