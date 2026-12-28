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
    Tamano cuerpo = Tamano.PEQUENO; // el del modelo; casi siempre, el suyo
    float escala = 1;
    float accion; // de 0 a 1
    Estado estado = Estado.APAGADO;
    float ticks; // en este estado
    float pliegue; // 1 = cerrado del todo
    int gesto; // -1 = ninguno
    float hecho; // cuanto lleva del gesto, de 0 a 1
    final EnumSet<Tracht> ropa = EnumSet.noneOf(Tracht.class);

    void leer(Golem g, float parcial) {
        siegel = g.siegel();
        tamano = g.tamano();
        boolean varia = Variante.tiene(g.tipo, tamano);
        cuerpo = varia ? g.variante().cuerpo : tamano;
        escala = varia ? g.variante().escala : 1;
        element = g.element();
        float queda = g.accion(parcial);
        accion = queda > 0 ? 1 - queda / Golem.DURA_ACCION : 0;
        estado = g.estado();
        ticks = g.maquina.ticks() + parcial;
        pliegue = g.pliegue.en(parcial, estado.plegado);
        gesto = g.gestos.actual();
        hecho = gesto < 0 ? 0 : g.gestos.hecho(parcial);
        ropa.clear();
        for (Tracht t : Tracht.values()) if (g.lleva(t)) ropa.add(t);
    }

    float brasa() { return estado == Estado.DESPERTANDO ? Math.min(1, ticks / Tiempos.de(tamano).abre()) : 1 - pliegue; } // la tinta se enciende poco a poco

    float pecho() { return estado == Estado.DESPERTANDO ? brasa() : 1; } // en reposo no se apaga

    float alza() { return accion < .55F ? Mth.sin(accion / .55F * Mth.HALF_PI) : 1 - (accion - .55F) / .45F; } // sube despacio y cae
}
