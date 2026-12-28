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
    Variante variante = Variante.HABITUAL;
    float accion; // de 0 a 1
    float despertar; // en ticks
    final EnumSet<Tracht> ropa = EnumSet.noneOf(Tracht.class);

    void leer(Golem g, float parcial) {
        siegel = g.siegel();
        tamano = g.tamano();
        variante = g.variante();
        element = g.element();
        float queda = g.accion(parcial);
        accion = queda > 0 ? 1 - queda / Golem.DURA_ACCION : 0;
        despertar = g.despertar.tick(parcial);
        ropa.clear();
        for (Tracht t : Tracht.values()) if (g.lleva(t)) ropa.add(t);
    }

    float brasa() { return Math.min(1, despertar / Tiempos.de(tamano).abre()); } // la tinta se enciende poco a poco

    float alza() { return accion < .55F ? Mth.sin(accion / .55F * Mth.HALF_PI) : 1 - (accion - .55F) / .45F; } // sube despacio y cae
}
