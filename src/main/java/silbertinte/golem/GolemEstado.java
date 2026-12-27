package silbertinte.golem;

import java.util.EnumSet;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Siegel;

final class GolemEstado extends LivingEntityRenderState {
    @Nullable Siegel siegel;
    Element element = Element.SILBER;
    Tamano tamano = Tamano.PEQUENO;
    float accion; // de 0 a 1
    final EnumSet<Tracht> ropa = EnumSet.noneOf(Tracht.class);

    void leer(Golem g, float parcial) {
        siegel = g.siegel();
        tamano = g.tamano();
        element = g.element();
        float queda = g.accion(parcial);
        accion = queda > 0 ? 1 - queda / Golem.DURA_ACCION : 0;
        ropa.clear();
        for (Tracht t : Tracht.values()) if (g.lleva(t)) ropa.add(t);
    }

    float alza() { return accion < .55F ? Mth.sin(accion / .55F * Mth.HALF_PI) : 1 - (accion - .55F) / .45F; } // sube despacio y cae
}
