package silbertinte.golem;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Siegel;

final class GolemEstado extends LivingEntityRenderState {
    @Nullable Siegel siegel;
    Element element = Element.SILBER;
    Tamano tamano = Tamano.PEQUENO;
    @Nullable Variante variante; // solo los que tienen varias
    Montaje montaje = Montaje.EROSION;
    float accion; // de 0 a 1
    boolean zurda; // que puno toca
    float guardia; // de 0 a 1, combatiendo
    float levantado; // de 0 a 1, al salir del reposo
    float herido; // de 0 a 1, desde el ultimo golpe
    float muerte; // de 0 a 1, en los que se despiden a su manera
    List<Rastro.Mancha> rastro = List.of();
    Estado estado = Estado.APAGADO;
    float ticks; // en este estado
    float pliegue; // 1 = cerrado del todo
    int gesto; // -1 = ninguno
    float hecho; // cuanto lleva del gesto, de 0 a 1
    final EnumSet<Tracht> ropa = EnumSet.noneOf(Tracht.class);

    void leer(Golem g, float parcial) {
        siegel = g.siegel();
        tamano = g.tamano();
        variante = g.variante();
        montaje = Montaje.de(g.estado());
        element = g.element();
        float queda = g.accion(parcial);
        accion = queda > 0 ? 1 - queda / g.caracter().accion() : 0;
        zurda = g.zurda();
        rastro = g.rastro.desde(g, parcial);
        guardia = g.guardia.en(parcial, false);
        levantado = estado == Estado.LEVANTANDOSE ? Math.min(1, ticks / Math.max(1, g.caracter().dura(estado, tamano))) : 0;
        herido = g.hurtTime > 0 && g.hurtDuration > 0 ? 1 - Math.max(0, g.hurtTime - parcial) / g.hurtDuration : 0;
        despedir(g);
        estado = g.estado();
        ticks = g.maquina.ticks() + parcial;
        pliegue = g.pliegue.en(parcial, estado.plegado);
        gesto = g.gestos.actual();
        hecho = gesto < 0 ? 0 : g.gestos.hecho(parcial);
        ropa.clear();
        for (Tracht t : Tracht.values()) if (g.lleva(t)) ropa.add(t);
    }

    private void despedir(Golem g) { // sin volcarse ni ponerse rojo
        muerte = 0;
        if (deathTime <= 0 || !Tipo.brota(g.tipo)) return;
        muerte = Math.min(1, deathTime / g.caracter().muerte());
        deathTime = 0;
        hasRedOverlay = g.hurtTime > 0;
    }

    float brasa() { return estado == Estado.DESPERTANDO ? Math.min(1, ticks / Tiempos.de(tamano).abre()) : 1 - pliegue; } // la tinta se enciende poco a poco

    float pecho() { return estado == Estado.DESPERTANDO ? brasa() : 1; } // en reposo no se apaga

    float alza() { return accion < .55F ? Mth.sin(accion / .55F * Mth.HALF_PI) : 1 - (accion - .55F) / .45F; } // sube despacio y cae
}
