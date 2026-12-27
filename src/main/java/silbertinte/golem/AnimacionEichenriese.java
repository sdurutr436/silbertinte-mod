package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionEichenriese implements Animacion {
    @Override public float cadencia() { return .42F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        float vaiven = Mth.sin(fase) * paso, viento = Mth.sin(t * .04F), tarde = Mth.sin(t * .04F - .9F);
        ModelPart copa = m.pieza("copa"), barba = m.pieza("barba");
        m.andar(fase, paso, .52F, .7F);
        m.torso.zRot += vaiven * .09F + viento * .022F;
        m.torso.xRot += .06F * paso;
        m.torso.y += (Math.abs(Mth.cos(fase)) * paso * 1.1F - viento * .3F) * m.k;
        m.brazos(-Mth.cos(fase) * paso * .45F, Mth.cos(fase) * paso * .45F);
        m.brazoDer.zRot += .03F + viento * .03F;
        m.brazoIzq.zRot -= .03F + viento * .03F;
        m.mirar(s, .55F);
        copa.zRot -= Mth.sin(fase - .8F) * paso * .05F + tarde * .02F;
        barba.xRot += tarde * .07F + Mth.sin(fase * 2) * paso * .12F;
        barba.zRot -= vaiven * .1F + viento * .03F;
        for (int i = 0; i < 3; i++) {
            ModelPart l = m.pieza("liana_" + i);
            l.xRot += Mth.sin(t * .05F + i * 1.7F) * .05F + .2F * paso;
            l.zRot -= Mth.sin(fase - .6F - i * .3F) * paso * .06F;
        }
        for (int i = 0; i < 5; i++) {
            ModelPart l = m.pieza("latigo_" + i);
            l.xRot += Mth.sin(t * .07F - i * .9F) * .09F + .4F * golpe;
            l.zRot += Mth.sin(fase - i * .7F) * paso * .1F;
        }
        float boca = Mth.sin(t * .05F) * .06F + (s.accion > .5F ? -.5F : .45F) * golpe;
        m.pieza("cepo_a").xRot -= boca;
        m.pieza("cepo_b").xRot += boca;
        m.pieza("canon_der").z += 3 * golpe;
        m.pieza("canon_izq").z += 3 * golpe;
        if (golpe <= 0) return;
        m.brazos(-1.9F * golpe, -1.9F * golpe);
        m.antebrazoDer.xRot -= .3F * golpe;
        m.antebrazoIzq.xRot -= .3F * golpe;
        m.torso.xRot += (s.accion > .5F ? .28F : -.12F) * golpe;
        copa.zRot += Mth.sin(s.accion * 28) * .05F * golpe;
    }
}
