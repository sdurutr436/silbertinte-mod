package silbertinte.buch;

import silbertinte.Netz;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import silbertinte.Registro;
import silbertinte.Inschrift;
import silbertinte.Siegel;
import silbertinte.struktur.Strukturen;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;

final class ReisebuchClient extends Screen {
    private static final Identifier PERGAMINO = Registro.id("textures/gui/reisebuch.png");
    private static final int TINTA = 0xFF1C2A4A, SUAVE = 0xFF5A6E94, LISTO = 0xFF1F7A4A, CUERO = 0xFF1B2B52, PLATA = 0xFFC9D8EE, MARCA = 0x553D6FC4;
    private static final int FILA = 18, PESTANA = 24;

    private static Kategorie categoria = Kategorie.MUNDO; // se conservan entre aperturas
    private static int elegida;

    private static final String[] GRADO = {"", "I", "II", "III", "IV"};

    private final Set<String> conocidas;
    private final Map<String, Integer> practica;
    private int primera, pagina;
    private List<List<Trozo>> paginas = List.of();
    private int izq, arriba, ancho, alto;

    private record Trozo(int alto, Pintor pintor) {}

    private interface Pintor { void pintar(GuiGraphicsExtractor g, int x, int y); }

    private ReisebuchClient(Reisebuch.Libro m) {
        super(Component.translatable("item.silbertinte.reisebuch"));
        conocidas = Set.copyOf(m.descubiertas());
        practica = m.practica();
    }

    static void abrir(Reisebuch.Libro m) { Minecraft.getInstance().gui.setScreen(new ReisebuchClient(m)); }

    private boolean estudiable(Eintrag e) { return e.abierta(conocidas); }

    private boolean alcanza(Eintrag e) { return minecraft.player.hasInfiniteMaterials() || e.alcanza(practica); }

    private int practica(Kategorie k) { return practica.getOrDefault(k.id(), 0); }

    private boolean enBoton(double mx, double my) { return estudiable(actual()) && sobre(mx, my, izq + ancho / 2 + 10, arriba + alto - 36, anchoTexto(), 16); }

    private static List<List<ItemStack>> capas(String nombre) { // de abajo arriba, 9 casillas por capa
        return Strukturen.patron(nombre).stream()
            .map(capa -> capa.stream().flatMap(List::stream).map(b -> new ItemStack(b)).toList()).toList();
    }

    private static ItemStack icono(String id) {
        Item i = Registro.objeto(id);
        return new ItemStack(i == null || i == Items.AIR ? Items.BOOK : i);
    }

    private static List<Eintrag> de(Kategorie k) {
        return Reisebuch.EINTRAEGE.stream().filter(e -> e.kategorie() == k).toList();
    }

    private Eintrag actual() { return de(categoria).get(elegida); }

    private int filas() { return Math.max(1, (alto - 52) / FILA); }

    private int anchoTexto() { return ancho / 2 - 20; }

    @Override
    protected void init() {
        ancho = Math.min(width - 2 * (PESTANA + 4), 400);
        alto = Math.min(height - 16, 240);
        izq = (width - ancho) / 2;
        arriba = (height - alto) / 2;
        elegir(Mth.clamp(elegida, 0, de(categoria).size() - 1));
    }

    private void elegir(int i) {
        elegida = Mth.clamp(i, 0, de(categoria).size() - 1);
        primera = Mth.clamp(primera, Math.max(0, elegida - filas() + 1), elegida);
        desplazar(0);
        pagina = 0;
        paginas = maquetar(actual());
    }

    private void desplazar(int n) {
        primera = Mth.clamp(primera + n, 0, Math.max(0, de(categoria).size() - filas()));
    }

    private void cambiar(Kategorie k) {
        if (k == categoria) return;
        categoria = k;
        primera = 0;
        elegir(0);
        sonar();
    }

    private void pasar(int n) {
        int nueva = Mth.clamp(pagina + n, 0, paginas.size() - 1);
        if (nueva != pagina) sonar();
        pagina = nueva;
    }

    private void sonar() {
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BOOK_PAGE_TURN, 1.0F));
    }

    private List<List<Trozo>> maquetar(Eintrag e) {
        boolean abierta = conocidas.contains(e.id());
        List<Trozo> t = new ArrayList<>();
        boolean visible = abierta || estudiable(e);
        Component titulo = visible ? Component.translatable(e.clave()) : Component.literal("???");
        ItemStack icono = visible ? icono(e.icono()) : null;
        List<FormattedCharSequence> nombre = font.split(titulo, anchoTexto() - 20);
        t.add(new Trozo(Math.max(20, nombre.size() * 10) + 4, (g, x, y) -> {
            if (icono != null) g.fakeItem(icono, x, y);
            for (int i = 0; i < nombre.size(); i++) g.text(font, nombre.get(i), x + 20, y + 4 + i * 10, TINTA, false);
            g.fill(x, y + Math.max(20, nombre.size() * 10), x + anchoTexto(), y + Math.max(20, nombre.size() * 10) + 1, SUAVE);
        }));
        texto(t, Component.translatable(e.clave() + (abierta ? ".texto" : ".pista")), abierta ? TINTA : SUAVE);
        if (!visible && e.grado() > 0) {
            var faltan = e.antes().stream().filter(a -> !conocidas.contains(a)).map(a -> Reisebuch.titulo(a).getString()).toList();
            texto(t, Component.translatable("reisebuch.silbertinte.antes", String.join(", ", faltan)), SUAVE);
        }
        if (abierta) {
            List<ItemStack> receta = Rezept.de(e.icono());
            if (receta != null && !e.id().startsWith("siegel/")) t.add(new Trozo(68, (g, x, y) -> casillas(g, receta, x + anchoTexto() / 2 - 27, y + 10)));
            for (Siegel s : Siegel.values()) if (s.entrada().equals(e.id())) dibujo(t, s.trazo);
            for (Inschrift i : Inschrift.values()) if (i.entrada().equals(e.id())) dibujo(t, i.trazo);
        }
        if (abierta && e.id().startsWith("struktur/")) patron(t, capas(e.id().substring("struktur/".length())));

        List<List<Trozo>> r = new ArrayList<>();
        List<Trozo> hoja = new ArrayList<>();
        int libre = alto - 36;
        for (Trozo trozo : t) {
            if (trozo.alto() > libre && !hoja.isEmpty()) {
                r.add(hoja);
                hoja = new ArrayList<>();
                libre = alto - 36;
            }
            hoja.add(trozo);
            libre -= trozo.alto();
        }
        r.add(hoja);
        return r;
    }

    private void texto(List<Trozo> t, Component c, int color) {
        for (FormattedCharSequence linea : font.split(c, anchoTexto()))
            t.add(new Trozo(10, (g, x, y) -> g.text(font, linea, x, y + 2, color, false)));
    }

    private void dibujo(List<Trozo> t, List<Integer> puntos) {
        t.add(new Trozo(68, (g, x, y) -> trazo(g, puntos, x + anchoTexto() / 2 - 30, y + 6)));
    }

    private static void trazo(GuiGraphicsExtractor g, List<Integer> puntos, int x, int y) {
        for (int i = 1; i < puntos.size(); i++) {
            int a = puntos.get(i - 1), b = puntos.get(i);
            int ax = x + 6 + a % 3 * 24, ay = y + 6 + a / 3 * 24;
            int dx = x + 6 + b % 3 * 24 - ax, dy = y + 6 + b / 3 * 24 - ay;
            int pasos = Math.max(Math.abs(dx), Math.abs(dy));
            for (int p = 0; p <= pasos; p++) {
                int px = ax + Math.round((float) dx * p / pasos), py = ay + Math.round((float) dy * p / pasos);
                g.fill(px - 1, py - 1, px + 2, py + 2, 0xFF2A4FA8);
            }
        }
        for (int n = 0; n < 9; n++) {
            int px = x + 6 + n % 3 * 24, py = y + 6 + n / 3 * 24;
            g.fill(px - 2, py - 2, px + 3, py + 3, puntos.contains(n) ? TINTA : SUAVE);
        }
    }

    private void patron(List<Trozo> t, List<List<ItemStack>> capas) {
        for (int i = 0; i < capas.size(); i++) {
            List<ItemStack> capa = capas.get(i);
            Component rotulo = Component.translatable("reisebuch.silbertinte.capa", i + 1);
            t.add(new Trozo(68, (g, x, y) -> {
                g.text(font, rotulo, x, y + 2, SUAVE, false);
                casillas(g, capa, x + anchoTexto() / 2 - 27, y + 12);
            }));
        }
    }

    private void casillas(GuiGraphicsExtractor g, List<ItemStack> nueve, int x, int y) {
        for (int n = 0; n < nueve.size(); n++) {
            int px = x + n % 3 * 18, py = y + n / 3 * 18;
            g.fill(px, py, px + 17, py + 17, MARCA);
            g.fakeItem(nueve.get(n), px, py);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float a) {
        super.extractRenderState(g, mx, my, a);
        List<Eintrag> lista = de(categoria);
        int medio = izq + ancho / 2;

        for (Kategorie k : Kategorie.values()) {
            int y = arriba + 8 + k.ordinal() * (PESTANA + 4);
            boolean sel = k == categoria;
            int x1 = izq + ancho + PESTANA + (sel ? 2 : -2);
            g.fill(izq + ancho, y, x1, y + PESTANA, CUERO);
            g.fill(izq + ancho, y + 2, x1 - 2, y + PESTANA - 2, sel ? PLATA : 0xFF7F97C4);
            g.fakeItem(icono(k.icono), izq + ancho + 3, y + 4);
            if (sobre(mx, my, izq + ancho, y, PESTANA + 2, PESTANA))
                g.setTooltipForNextFrame(font, Component.translatable(k.clave()), mx, my);
        }

        g.fill(izq - 4, arriba - 4, izq + ancho + 4, arriba + alto + 4, CUERO);
        g.outline(izq - 3, arriba - 3, ancho + 6, alto + 6, PLATA);
        g.blit(RenderPipelines.GUI_TEXTURED, PERGAMINO, izq, arriba, 0, 0, ancho / 2, alto, 256, 256);
        g.blit(RenderPipelines.GUI_TEXTURED, PERGAMINO, medio, arriba, 40, 8, ancho - ancho / 2, alto, 256, 256);
        for (int i = 0; i < 6; i++) g.fill(medio - 6 + i, arriba, medio + 6 - i, arriba + alto, 0x12101C3C);

        g.text(font, Component.translatable(categoria.clave()), izq + 10, arriba + 8, TINTA, false);
        g.fill(izq + 10, arriba + 18, medio - 10, arriba + 19, SUAVE);
        for (int i = primera; i < Math.min(lista.size(), primera + filas()); i++) {
            Eintrag e = lista.get(i);
            int y = arriba + 24 + (i - primera) * FILA;
            boolean abierta = conocidas.contains(e.id()), estudiable = estudiable(e), visible = abierta || estudiable;
            if (i == elegida) g.fill(izq + 8, y, medio - 8, y + FILA, MARCA);
            else if (sobre(mx, my, izq + 8, y, ancho / 2 - 16, FILA)) g.fill(izq + 8, y, medio - 8, y + FILA, 0x283D6FC4);
            if (visible) g.fakeItem(icono(e.icono()), izq + 9, y + 1);
            else g.text(font, "?", izq + 15, y + 5, SUAVE, false);
            if (estudiable) g.fill(izq + 9, y + 1, izq + 25, y + 17, 0x90D6E3F3); // al alcance, pero sin estudiar
            if (!abierta && e.grado() > 0) g.text(font, GRADO[e.grado()], medio - 10 - font.width(GRADO[e.grado()]), y + 5, estudiable && alcanza(e) ? LISTO : SUAVE, false);
            String nombre = visible ? Component.translatable(e.clave()).getString() : "???";
            int cabe = ancho / 2 - 52;
            if (font.width(nombre) > cabe) nombre = font.plainSubstrByWidth(nombre, cabe - font.width("...")) + "...";
            g.text(font, nombre, izq + 28, y + 5, abierta ? TINTA : SUAVE, false);
        }
        if (primera > 0) g.text(font, "▲", medio - 16, arriba + 8, SUAVE, false);
        if (primera + filas() < lista.size()) g.text(font, "▼", medio - 16, arriba + alto - 26, SUAVE, false);
        String vistas = lista.stream().filter(e -> conocidas.contains(e.id())).count() + "/" + lista.size();
        g.text(font, vistas, medio - 22 - font.width(vistas), arriba + 8, SUAVE, false);
        boolean propia = lista.stream().anyMatch(e -> e.grado() > 0);
        Component apuntes = Component.translatable("reisebuch.silbertinte.apuntes", practica(Kategorie.MUNDO));
        g.text(font, propia ? Component.translatable("reisebuch.silbertinte.practica", practica(categoria), apuntes) : apuntes, izq + 10, arriba + alto - 13, SUAVE, false);
        if (estudiable(actual())) {
            int x = medio + 10, y = arriba + alto - 36, coste = actual().coste(), tiene = practica(categoria) + practica(Kategorie.MUNDO);
            boolean alcanza = alcanza(actual());
            g.fill(x, y, x + anchoTexto(), y + 16, alcanza ? enBoton(mx, my) ? 0xFF3D6FC4 : CUERO : 0x405A6E94);
            g.centeredText(font, alcanza ? Component.translatable("reisebuch.silbertinte.estudiar", coste) : practica(categoria) < actual().minimo()
                ? Component.translatable("reisebuch.silbertinte.practicar", practica(categoria), actual().minimo()) : Component.translatable("reisebuch.silbertinte.falta", tiene, coste),
                x + anchoTexto() / 2, y + 4, alcanza ? PLATA : 0xFFF2F6FC);
        }

        int y = arriba + 8;
        for (Trozo t : paginas.get(pagina)) {
            t.pintor().pintar(g, medio + 10, y);
            y += t.alto();
        }
        if (paginas.size() > 1) {
            int pie = arriba + alto - 13;
            g.centeredText(font, Component.literal((pagina + 1) + " / " + paginas.size()), medio + ancho / 4, pie, SUAVE);
            if (pagina > 0) g.text(font, "◀", medio + 12, pie, TINTA, false);
            if (pagina < paginas.size() - 1) g.text(font, "▶", izq + ancho - 18, pie, TINTA, false);
        }
    }

    private static boolean sobre(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent ev, boolean doble) {
        double mx = ev.x(), my = ev.y();
        for (Kategorie k : Kategorie.values())
            if (sobre(mx, my, izq + ancho, arriba + 8 + k.ordinal() * (PESTANA + 4), PESTANA + 2, PESTANA)) {
                cambiar(k);
                return true;
            }
        for (int i = primera; i < Math.min(de(categoria).size(), primera + filas()); i++)
            if (sobre(mx, my, izq + 8, arriba + 24 + (i - primera) * FILA, ancho / 2 - 16, FILA)) {
                elegir(i);
                sonar();
                return true;
            }
        if (enBoton(mx, my)) {
            if (alcanza(actual())) Netz.alServidor(new Reisebuch.Estudiar(actual().id()));
            return true;
        }
        int medio = izq + ancho / 2, pie = arriba + alto - 18;
        if (sobre(mx, my, medio + 6, pie, 24, 18)) { pasar(-1); return true; }
        if (sobre(mx, my, izq + ancho - 30, pie, 26, 18)) { pasar(1); return true; }
        if (sobre(mx, my, medio - 24, arriba + 4, 20, 16)) { desplazar(-1); return true; }
        if (sobre(mx, my, medio - 24, pie - 14, 20, 16)) { desplazar(1); return true; }
        return super.mouseClicked(ev, doble);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        int n = -(int) Math.signum(sy);
        if (mx < izq + ancho / 2) desplazar(n);
        else if (mx < izq + ancho) pasar(n);
        else cambiar(Kategorie.values()[Mth.clamp(categoria.ordinal() + n, 0, Kategorie.values().length - 1)]);
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent ev) {
        if (ev.isUp() || ev.isDown()) {
            elegir(elegida + (ev.isUp() ? -1 : 1));
        } else if (ev.isLeft()) {
            if (pagina > 0) pasar(-1);
            else if (categoria.ordinal() > 0) cambiar(Kategorie.values()[categoria.ordinal() - 1]);
        } else if (ev.isRight()) {
            if (pagina < paginas.size() - 1) pasar(1);
            else if (categoria.ordinal() < Kategorie.values().length - 1) cambiar(Kategorie.values()[categoria.ordinal() + 1]);
        } else {
            return super.keyPressed(ev);
        }
        return true;
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
