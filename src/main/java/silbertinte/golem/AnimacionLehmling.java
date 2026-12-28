package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionLehmling implements Animacion {
    @Override public float cadencia() { return .75F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        float vaiven = Mth.sin(fase) * paso, aire = Mth.sin(t * .09F);
        ModelPart tapa = m.pieza("tapa");
        m.andar(fase, paso, .75F, 1);
        m.torso.zRot += vaiven * .15F;
        m.torso.x += vaiven * .8F * m.k;
        m.torso.y -= (Math.abs(Mth.cos(fase)) * paso * .7F + aire * .15F) * m.k;
        m.brazos(-Mth.cos(fase) * paso * .5F, Mth.cos(fase) * paso * .5F);
        m.brazoDer.zRot += .1F * paso + aire * .03F;
        m.brazoIzq.zRot -= .1F * paso + aire * .03F;
        m.mirar(s, .6F);
        tapa.zRot -= Mth.sin(fase - .7F) * paso * .16F;
        tapa.y -= (Math.max(0, aire) * .35F + Math.abs(Mth.cos(fase - .5F)) * paso * .7F) * m.k;
        if (golpe <= 0) return;
        if (s.siegel == Siegel.WACHT) AnimacionPunetazo.mover(m, s);
        else trabajar(m, tapa, golpe);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosBarro.mover(m, GestoBarro.values()[gesto], hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) { // respira: la tapa sube un pelo
        m.pieza("tapa").y -= (.5F + .5F * Mth.sin(s.ageInTicks * .07F)) * .6F * m.k;
    }

    private static void trabajar(GolemModelo m, ModelPart tapa, float golpe) {
        m.brazoDer.xRot -= 1.9F * golpe;
        tapa.y -= 1.4F * golpe * m.k;
        tapa.xRot -= .25F * golpe;
        m.torso.yRot -= .2F * golpe;
        m.torso.xRot += .4F * golpe;
    }
}
