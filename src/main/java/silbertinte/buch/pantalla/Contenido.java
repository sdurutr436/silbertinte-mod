package silbertinte.buch.pantalla;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import silbertinte.Inschrift;
import silbertinte.Siegel;
import silbertinte.buch.Reisebuch;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Rezept;
import silbertinte.struktur.Strukturen;

public record Contenido(Font font, int ancho, Progreso progreso) { // lo que se cuenta de cada entrada
    private static final String ESTRUCTURA = "struktur/", SELLO = "siegel/";

    public List<Trozo> de(Eintrag e) {
        List<Trozo> t = new ArrayList<>();
        t.add(titulo(e));
        if (progreso.conocida(e)) abierta(t, e);
        else cerrada(t, e);
        return t;
    }

    private Titulo titulo(Eintrag e) {
        boolean visible = progreso.visible(e);
        Component nombre = visible ? Component.translatable(e.clave()) : Component.literal("???");
        return new Titulo(font, font.split(nombre, ancho - Titulo.SANGRIA), visible ? Iconos.de(e.icono()) : null, ancho);
    }

    private void cerrada(List<Trozo> t, Eintrag e) {
        texto(t, Component.translatable(e.clave() + ".pista"), Colores.SUAVE);
        if (e.grado() == 0 || progreso.visible(e)) return;
        List<String> faltan = e.antes().stream().filter(a -> !progreso.conocidas().contains(a)).map(a -> Reisebuch.titulo(a).getString()).toList();
        texto(t, Component.translatable("reisebuch.silbertinte.antes", String.join(", ", faltan)), Colores.SUAVE);
    }

    private void abierta(List<Trozo> t, Eintrag e) {
        texto(t, Component.translatable(e.clave() + ".texto"), Colores.TINTA);
        List<ItemStack> receta = e.id().startsWith(SELLO) ? null : Rezept.de(e.icono());
        if (receta != null) t.add(new Receta(new Casillas(receta), ancho));
        for (Siegel s : Siegel.values()) if (s.entrada().equals(e.id())) t.add(new Esquema(s.trazo, ancho));
        for (Inschrift i : Inschrift.values()) if (i.entrada().equals(e.id())) t.add(new Esquema(i.trazo, ancho));
        if (e.id().startsWith(ESTRUCTURA)) capas(t, e.id().substring(ESTRUCTURA.length()));
    }

    private void texto(List<Trozo> t, Component c, int color) {
        font.split(c, ancho).forEach(linea -> t.add(new Linea(font, linea, color)));
    }

    private void capas(List<Trozo> t, String estructura) { // de abajo arriba
        int n = 1;
        for (var capa : Strukturen.patron(estructura)) {
            List<ItemStack> bloques = capa.stream().flatMap(List::stream).map(b -> new ItemStack(b)).toList();
            t.add(new Capa(font, Component.translatable("reisebuch.silbertinte.capa", n++), new Casillas(bloques), ancho));
        }
    }
}
