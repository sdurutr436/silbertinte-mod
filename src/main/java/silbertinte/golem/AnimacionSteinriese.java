package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionSteinriese implements Animacion {
    @Override public float cadencia() { return .38F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        float carga = Mth.sin(fase) * paso, aire = Mth.sin(t * .045F), pisa = Mth.cos(fase) * Mth.cos(fase) * paso;
        m.andar(fase, paso, .5F, .7F);
        m.torso.x += carga * 1.6F * m.k;
        m.torso.zRot += carga * .07F;
        m.torso.yRot += Mth.cos(fase) * paso * .1F;
        m.torso.y += (pisa * 1.6F - aire * .3F) * m.k;
        m.brazos(-Mth.cos(fase) * paso * .3F, Mth.cos(fase) * paso * .5F);
        m.mirar(s, .45F);
        float eriza = aire * .015F + pisa * .04F + .22F * golpe;
        m.pieza("losa_der").xRot += eriza;
        m.pieza("losa_izq").xRot -= eriza * .5F;
        m.pieza("losa_cola").xRot -= eriza * 1.4F;
        if (s.accion <= 0) return;
        float alza = s.alza();
        m.brazoDer.xRot -= 2.2F * alza;
        m.antebrazoDer.xRot -= .3F * alza;
        m.torso.xRot += s.accion < .55F ? -.12F * alza : .3F * golpe;
        m.torso.yRot += .2F * alza;
    }
}
