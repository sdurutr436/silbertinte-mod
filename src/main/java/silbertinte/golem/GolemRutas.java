package silbertinte.golem;

import java.util.Arrays;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import silbertinte.Registro;

final class GolemRutas { // nombres de modelos y texturas
    static final ModelLayerLocation ROPA = new ModelLayerLocation(Registro.id("golemtracht"), "main");

    static ModelLayerLocation capa(Tipo t, Tamano g) { return new ModelLayerLocation(Registro.id(t.id()), g.getSerializedName()); }

    static String clave(Tipo t, Tamano g) { return t.id() + "_" + g.getSerializedName(); }

    static Identifier textura(String nombre) { return Registro.id("textures/entity/golem/" + nombre + ".png"); }

    static Identifier[] texturas(Tipo t, String sufijo) { // una por tamano
        return Arrays.stream(Tamano.values()).map(g -> textura(clave(t, g) + sufijo)).toArray(Identifier[]::new);
    }

    private GolemRutas() {}
}
