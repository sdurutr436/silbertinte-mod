package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionBrote implements Animacion { // sin piernas: va a saltitos
    private static final float SALTO = 3, GIRO = .7F;

    private final Brotar brotar;

    AnimacionBrote(Brotar brotar) { this.brotar = brotar; }

    @Override public float cadencia() { return .8F; }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float paso = c.paso(), t = c.t(), alto = Math.abs(Mth.sin(c.fase())) * paso, aire = Mth.sin(t * .08F);
        ModelPart hoja = m.pieza("hoja");
        m.torso.y -= SALTO * m.k * alto;
        estirar(m, (alto - .4F * paso) * .28F + aire * .02F);
        m.torso.xRot += .1F * paso;
        m.torso.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -GIRO, GIRO);
        m.cabeza.xRot += Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -GIRO, GIRO) * .3F;
        m.brazos(-.5F * alto, -.5F * alto);
        hoja.xRot += .3F * (alto - .3F * paso) + aire * .05F; // va con retraso
        hoja.zRot += Mth.sin(t * .055F) * .06F;
        if (c.golpe() <= 0) return;
        if (s.siegel == Siegel.WACHT) embestir(m, c.golpe());
        else trabajar(m, c.golpe());
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosBrote.mover(m, GestoBrote.values()[gesto], hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) {
        m.pieza("hoja").zRot += Mth.sin(s.ageInTicks * .05F) * .08F;
        m.pieza("planta").zRot += Mth.sin(s.ageInTicks * .05F) * .02F;
    }

    @Override public void despertar(GolemModelo m, GolemEstado s) {} // lo hace plegar(), al reves

    @Override public void plegar(GolemModelo m, float cuanto) { brotar.mover(m, 1 - cuanto); }

    @Override public float brasa(GolemEstado s) { return s.estado == Estado.DESPERTANDO ? 1 - s.pliegue : 1; } // recogido, la hoja sigue encendida

    static void estirar(GolemModelo m, float cuanto) { // lo que gana de alto lo pierde de ancho
        m.torso.yScale *= 1 + cuanto;
        m.torso.xScale *= 1 - cuanto * .5F;
        m.torso.zScale *= 1 - cuanto * .5F;
    }

    private static void embestir(GolemModelo m, float golpe) {
        m.torso.y -= 3 * golpe;
        m.torso.z -= 4 * golpe;
        m.torso.xRot += .35F * golpe;
        m.brazos(-1.2F * golpe, -1.2F * golpe);
        m.pieza("hoja").xRot += .9F * golpe;
    }

    private static void trabajar(GolemModelo m, float golpe) {
        estirar(m, -.18F * golpe);
        m.torso.xRot += .25F * golpe;
        m.brazos(-1.1F * golpe, -1.1F * golpe);
        m.pieza("hoja").xRot -= .3F * golpe;
    }
}
