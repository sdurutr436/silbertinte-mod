package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionBarrenero implements Animacion {
    @Override public float cadencia() { return .56F; }

    @Override
    public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), t = c.t(), golpe = c.golpe();
        float braceo = Mth.cos(fase) * paso, gira = t * .12F + s.walkAnimationPos * .8F + s.accion * Mth.TWO_PI * 5;
        m.pieza("broca").zRot += gira;
        m.pieza("broca_izq").zRot -= gira;
        m.pieza("broca_cabeza").zRot += gira * .7F;
        m.andar(fase, paso, .6F, .6F);
        m.brazos(-braceo * .55F, braceo * .55F);
        m.torso.xRot += .1F * paso + .3F * golpe;
        m.torso.zRot += Mth.sin(fase) * paso * .08F;
        m.torso.y += (Math.abs(Mth.sin(fase)) * paso * .9F - Mth.sin(t * .07F) * .15F + Mth.sin(t * 1.7F) * .5F * golpe) * m.k;
        m.mirar(s, .5F);
        if (golpe <= 0) return;
        float una = Mth.sin(Math.min(s.accion * 1.6F, 1) * Mth.PI), otra = Mth.sin(Math.max(s.accion * 1.6F - .6F, 0) * Mth.PI);
        m.brazos(-1.1F * una, -1.1F * otra);
        m.brazoDer.z -= 3 * una * m.k;
        m.brazoIzq.z -= 3 * otra * m.k;
        m.pieza("craneo").xRot += .75F * golpe;
        m.torso.yRot += .2F * (una - otra);
    }
}
