package silbertinte.golem;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import silbertinte.Registro;

final class GolemRutas { // nombres de modelos y texturas
    static final ModelLayerLocation ROPA = new ModelLayerLocation(Registro.id("golemtracht"), "main"), TINTA = new ModelLayerLocation(Registro.id("golemtinta"), "main");

    static ModelLayerLocation capa(Tipo t, Tamano g) { return new ModelLayerLocation(Registro.id(t.id()), g.getSerializedName()); }

    static String clave(Tipo t, Tamano g) {
        Variante v = Variante.habitual(t, g);
        return v == null ? t.id() + "_" + g.getSerializedName() : v.modelo;
    }

    static ModelLayerLocation capa(Variante v) { return new ModelLayerLocation(Registro.id("variante_" + v.getSerializedName()), "main"); }

    static Identifier textura(String nombre) { return Registro.id("textures/entity/golem/" + nombre + ".png"); }

    private GolemRutas() {}
}
