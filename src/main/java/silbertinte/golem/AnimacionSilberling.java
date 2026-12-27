package silbertinte.golem;

import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionSilberling implements Animacion {
    @Override public float cadencia() { return .62F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        boolean pelea = s.siegel == Siegel.WACHT;
        float escucha = Mth.sin(t * .031F), onda = Mth.sin(t * .08F), vuelo = Mth.sin(fase) * paso;
        m.andar(fase, paso, .7F, .8F);
        m.pieza("cana_der").xRot += Math.min(0, vuelo) * .7F;
        m.pieza("cana_izq").xRot -= Math.max(0, vuelo) * .7F;
        m.torso.y -= (Math.abs(vuelo) * 1.1F + onda * .12F) * m.k;
        m.torso.xRot += .08F * paso;
        m.torso.yRot += vuelo * .08F;
        m.brazos(-Mth.cos(fase) * paso * .55F, Mth.cos(fase) * paso * .55F);
        m.brazoDer.zRot += onda * .03F;
        m.brazoIzq.zRot -= onda * .03F;
        m.mirar(s, 1.2F);
        m.cabeza.xRot -= .08F * paso;
        m.cabeza.zRot += escucha * escucha * escucha * .32F;
        m.pieza("costillar").xRot += onda * .025F;
        m.pieza("capa").xRot += .38F * paso + onda * .04F;
        m.pieza("capa2").xRot += .22F * paso + Mth.sin(t * .08F - .9F) * .06F;
        m.pieza("faldon").zRot -= vuelo * .12F;
        if (golpe <= 0) return;
        if (pelea) {
            m.torso.xRot += .55F * golpe;
            m.cabeza.xRot += .55F * golpe;
            m.brazos(.7F * golpe, .7F * golpe);
        } else {
            m.torso.xRot += .5F * golpe;
            m.cabeza.xRot -= .3F * golpe;
            m.brazos(-1.3F * golpe, -1.3F * golpe);
        }
    }
}
