package silbertinte.buch.pantalla;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import silbertinte.Inschrift;
import silbertinte.Siegel;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.struktur.Strukturen;

public record Contenido(Font font, int ancho) { // lo que se cuenta de cada entrada
    private static final String ESTRUCTURA = "struktur/";

    public List<Trozo> de(Eintrag e, boolean abierta) {
        List<Trozo> t = new ArrayList<>();
        if (!abierta) {
            t.add(new Titulo(font, font.split(Component.literal("???"), ancho - Titulo.SANGRIA), null, ancho));
            texto(t, e.clave() + ".pista", Colores.SUAVE);
            return t;
        }
        t.add(new Titulo(font, font.split(Component.translatable(e.clave()), ancho - Titulo.SANGRIA), Iconos.de(e.icono()), ancho));
        texto(t, e.clave() + ".texto", Colores.TINTA);
        for (Siegel s : Siegel.values()) if (s.entrada().equals(e.id())) t.add(new Esquema(s.trazo, ancho));
        for (Inschrift i : Inschrift.values()) if (i.entrada().equals(e.id())) t.add(new Esquema(i.trazo, ancho));
        if (e.id().startsWith(ESTRUCTURA)) capas(t, e.id().substring(ESTRUCTURA.length()));
        return t;
    }

    private void texto(List<Trozo> t, String clave, int color) {
        font.split(Component.translatable(clave), ancho).forEach(linea -> t.add(new Linea(font, linea, color)));
    }

    private void capas(List<Trozo> t, String estructura) { // de abajo arriba
        int n = 1;
        for (var capa : Strukturen.patron(estructura)) {
            List<ItemStack> bloques = capa.stream().flatMap(List::stream).map(b -> new ItemStack(b)).toList();
            t.add(new Capa(font, Component.translatable("reisebuch.silbertinte.capa", n++), bloques, ancho));
        }
    }
}
