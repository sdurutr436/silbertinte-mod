package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionArbol implements Animacion { // anda con las raices; la copa va con retraso
    private static final float ZANCADA = .6F, ALZA = 2.4F, GIRO = .5F;

    private final Brotar brotar;

    AnimacionArbol(Brotar brotar) { this.brotar = brotar; }

    @Override public float cadencia() { return .55F; }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), aire = Mth.sin(t * .06F), carga = Mth.sin(fase) * paso;
        ModelPart hoja = m.pieza("hoja");
        m.andar(fase, paso, ZANCADA, 0);
        m.piernaDer.y -= Math.max(0, carga) * ALZA;
        m.piernaIzq.y -= Math.max(0, -carga) * ALZA;
        m.torso.zRot += carga * .08F;
        m.torso.y += (Math.abs(Mth.cos(fase)) * paso - aire * .2F) * .9F;
        m.torso.yRot += Mth.cos(fase) * paso * .12F;
        m.brazos(-Mth.cos(fase) * paso * .5F, Mth.cos(fase) * paso * .5F);
        m.brazoDer.zRot += .03F * aire;
        m.brazoIzq.zRot -= .03F * aire;
        m.mirar(s, GIRO);
        m.cabeza.zRot -= Mth.sin(fase - .8F) * paso * .1F;
        m.pieza("fronda").zRot += Mth.sin(t * .04F) * .02F;
        hoja.xRot += .1F * paso + aire * .04F;
        hoja.zRot += Mth.sin(t * .055F) * .05F;
        m.pieza("bola").yScale *= 1 + aire * .02F; // la savia respira
        AnimacionPunos.guardia(m, s);
        if (s.accion <= 0) return;
        if (s.siegel == Siegel.WACHT) AnimacionPunos.pivotar(m, s);
        else AnimacionTrabajos.mover(m, s);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosArbol.mover(m, GestoArbol.de(m.tamano).get(gesto), hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) { // el viento
        float viento = Mth.sin(s.ageInTicks * .04F);
        m.pieza("fronda").zRot += viento * .03F;
        m.pieza("hoja").zRot += Mth.sin(s.ageInTicks * .05F) * .08F;
    }

    @Override public void despertar(GolemModelo m, GolemEstado s) {} // lo hace plegar(), al reves

    @Override public void plegar(GolemModelo m, GolemEstado s, float cuanto) { brotar.mover(m, 1 - cuanto); }

    @Override public void morir(GolemModelo m, float x) { brotar.morir(m, x); }

    @Override public void levantar(GolemModelo m, float x) { // sacude la copa para despejarse
        float onda = Mth.sin(x * Mth.TWO_PI * 3) * Mth.sin(Mth.PI * x);
        m.cabeza.yRot += .3F * onda;
        m.torso.zRot += .05F * onda;
        m.pieza("hoja").zRot -= .4F * onda;
    }

    @Override public void herir(GolemModelo m, float x) { // un paso atras, y tiembla la copa
        float golpe = Mth.sin(Mth.PI * x);
        m.torso.z += 2.5F * golpe;
        m.torso.xRot -= .16F * golpe;
        m.piernaIzq.xRot += .35F * golpe;
        m.brazos(-.4F * golpe, -.4F * golpe);
        m.cabeza.zRot += .1F * Mth.sin(x * 18) * (1 - x);
        m.pieza("bola").zScale *= 1 - .15F * golpe;
    }

    @Override public float brasa(GolemEstado s) { return s.estado == Estado.DESPERTANDO ? 1 - s.pliegue : 1; }
}
