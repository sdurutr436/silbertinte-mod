package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionMinero implements Animacion {
    @Override public float cadencia() { return .66F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        float braceo = Mth.cos(fase) * paso, vueltas = s.accion * Mth.TWO_PI * 3, respira = Mth.sin(t * .06F);
        m.andar(fase, paso, .55F, .6F);
        m.torso.y += (Mth.cos(fase) * braceo - .5F * paso - Mth.sin(t * .9F) * .08F) * m.k;
        m.torso.zRot += Mth.sin(fase) * paso * .07F;
        m.torso.xRot += .07F * paso;
        m.brazos(-braceo * .35F, braceo * .35F);
        m.brazoDer.zRot += .03F + respira * .02F;
        m.brazoIzq.zRot -= .03F + respira * .02F;
        m.mirar(s, m.tamano == Tamano.ANCHO ? .25F : m.tamano == Tamano.GRANDE ? .45F : .8F);
        m.pieza("broca").zRot += vueltas;
        m.pieza("quijada").xRot += respira * .05F + .5F * golpe;
        float abre = .04F + respira * .04F + .4F * golpe;
        m.pieza("fauce_der").yRot += abre;
        m.pieza("fauce_izq").yRot -= abre;
        m.pieza("cesta").y -= Math.abs(Mth.sin(fase - .5F)) * paso * .5F * m.k;
        if (s.accion <= 0) return;
        if (m.tamano == Tamano.DIMINUTO || m.tamano == Tamano.COLOSO) {
            m.brazoDer.z -= 4 * golpe * m.k;
            m.brazoDer.xRot -= .45F * golpe;
            m.brazoIzq.xRot -= (m.tamano == Tamano.COLOSO ? 1.3F : .5F) * s.alza();
            m.torso.yRot -= .15F * golpe;
        } else {
            m.brazoDer.xRot -= 1.9F * s.alza();
            m.antebrazoDer.xRot -= .3F * s.alza();
            m.brazoIzq.xRot -= .6F * golpe;
            m.torso.yRot += .2F * s.alza();
        }
        m.torso.xRot += .15F * golpe;
    }
}
