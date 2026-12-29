package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionBrote implements Animacion { // sin piernas: se desliza como un caracol
    private static final float ONDA = .13F, GIRO = .7F;

    private final Brotar brotar;

    AnimacionBrote(Brotar brotar) { this.brotar = brotar; }

    @Override public float cadencia() { return .8F; }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float paso = c.paso(), t = c.t(), onda = Mth.sin(c.fase()) * paso, aire = Mth.sin(t * .08F);
        ModelPart hoja = m.pieza("hoja");
        estirar(m, aire * .02F - .06F * paso);
        m.torso.zScale *= 1 + ONDA * onda + .08F * paso; // se alarga y recoge la cola
        m.torso.z -= ONDA * 6 * m.k * onda;
        m.torso.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -GIRO, GIRO);
        m.cabeza.xRot += Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -GIRO, GIRO) * .3F;
        m.brazos(-.2F * paso - .12F * onda, -.2F * paso + .12F * onda);
        hoja.xRot += .22F * paso + .16F * Mth.sin(c.fase() - 1) * paso + aire * .05F; // va con retraso
        hoja.zRot += Mth.sin(t * .055F) * .06F;
        AnimacionPunos.guardia(m, s);
        if (c.golpe() <= 0) return;
        if (s.siegel == Siegel.WACHT) AnimacionPunos.estirar(m, s);
        else AnimacionTrabajos.mover(m, s);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosBrote.mover(m, GestoBrote.values()[gesto], hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) {
        m.pieza("hoja").zRot += Mth.sin(s.ageInTicks * .05F) * .08F;
        m.pieza("planta").zRot += Mth.sin(s.ageInTicks * .05F) * .02F;
    }

    @Override public void despertar(GolemModelo m, GolemEstado s) {} // lo hace plegar(), al reves

    @Override public void plegar(GolemModelo m, GolemEstado s, float cuanto) { brotar.mover(m, 1 - cuanto); }

    @Override public void morir(GolemModelo m, float x) { brotar.morir(m, x); }

    @Override public void levantar(GolemModelo m, float x) { // se sacude el sueno como un flan
        float onda = Mth.sin(x * Mth.TWO_PI * 3) * Mth.sin(Mth.PI * x);
        estirar(m, .2F * onda);
        m.pieza("hoja").zRot += .6F * onda;
    }

    @Override public void herir(GolemModelo m, float x) { // se hunde y rebota
        float onda = Mth.cos(x * Mth.TWO_PI * 1.5F) * (1 - x) * Math.min(1, x * 6);
        estirar(m, -.3F * onda);
        m.pieza("hoja").xRot -= .5F * onda;
    }

    @Override public float brasa(GolemEstado s) { return s.estado == Estado.DESPERTANDO ? 1 - s.pliegue : 1; } // recogido, la hoja sigue encendida

    static void estirar(GolemModelo m, float cuanto) { // lo que gana de alto lo pierde de ancho
        m.torso.yScale *= 1 + cuanto;
        m.torso.xScale *= 1 - cuanto * .5F;
        m.torso.zScale *= 1 - cuanto * .5F;
    }
}
