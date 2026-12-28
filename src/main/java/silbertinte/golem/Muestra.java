package silbertinte.golem;

import java.util.Locale;
import net.minecraft.client.model.geom.ModelLayerLocation;
import org.jspecify.annotations.Nullable;
import silbertinte.Registro;

enum Muestra { // cuerpos por elegir para el barro ancho: lo escoge el nombre del golem
    A, B, C;

    static @Nullable Muestra de(Golem g) {
        if (g.tipo != Tipo.LEHMLING || g.tamano() != Tamano.ANCHO || g.getCustomName() == null) return null;
        String nombre = g.getCustomName().getString();
        for (Muestra m : values()) if (m.name().equals(nombre)) return m;
        return null;
    }

    String clave() { return GolemRutas.clave(Tipo.LEHMLING, Tamano.ANCHO) + "_" + name().toLowerCase(Locale.ROOT); }

    ModelLayerLocation capa() { return new ModelLayerLocation(Registro.id(clave()), "main"); }
}
