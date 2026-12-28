package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionPunos { // toma impulso hacia atras y suelta el brazo, cada vez uno
    private static final float LLEGA = Caracter.LLEGA, SALE = LLEGA - .1F, VUELVE = LLEGA + .25F;

    static void guardia(GolemModelo m, GolemEstado s) { // entre golpe y golpe: punos arriba y balanceo
        float peso = s.guardia * (1 - Math.min(1, atras(s.accion) + suelta(s.accion))), vaiven = Mth.sin(s.ageInTicks * .35F);
        m.brazos((-.6F + .08F * vaiven) * peso, (-.6F - .08F * vaiven) * peso);
        m.antebrazoDer.xRot -= .7F * peso;
        m.antebrazoIzq.xRot -= .7F * peso;
        m.torso.xRot += .07F * peso;
        m.torso.zRot += .04F * vaiven * peso;
    }

    static void estirar(GolemModelo m, GolemEstado s) { // la bola: el brazo es de savia y se alarga
        float atras = atras(s.accion), suelta = suelta(s.accion);
        int lado = s.zurda ? 1 : -1;
        ModelPart brazo = s.zurda ? m.brazoIzq : m.brazoDer;
        m.torso.yRot -= lado * (.6F * atras - .35F * suelta);
        m.torso.xRot += .08F * suelta - .18F * atras;
        m.torso.z -= (2 * suelta - 1.5F * atras) * m.k;
        m.brazos(-.5F * (atras + suelta), -.5F * (atras + suelta)); // la otra mano, en guardia
        brazo.yRot -= lado * (2.4F * atras + .4F * suelta);
        brazo.xRot -= .15F * suelta; // sumado a la guardia, queda recto
        brazo.zScale = 1 + 2.8F * suelta + .25F * atras;
        brazo.yScale = brazo.xScale = 1 + .35F * suelta + .2F * atras;
        m.pieza("hoja").xRot += .5F * suelta - .4F * atras;
    }

    static void pivotar(GolemModelo m, GolemEstado s) { // el arbol: gira el cuerpo sobre un pie, y el puno sale con el giro
        float atras = atras(s.accion), suelta = suelta(s.accion);
        int lado = s.zurda ? 1 : -1;
        ModelPart brazo = s.zurda ? m.brazoIzq : m.brazoDer, otro = s.zurda ? m.brazoDer : m.brazoIzq;
        ModelPart antebrazo = s.zurda ? m.antebrazoIzq : m.antebrazoDer, apoyo = s.zurda ? m.piernaDer : m.piernaIzq, detras = s.zurda ? m.piernaIzq : m.piernaDer;
        m.torso.yRot -= lado * (1.1F * atras - .75F * suelta);
        m.torso.xRot += .16F * suelta - .08F * atras;
        m.torso.z -= 3 * suelta - 2 * atras;
        m.cabeza.yRot += lado * (.9F * atras - .6F * suelta); // no pierde de vista al enemigo
        apoyo.xRot -= .45F * (atras + suelta); // el pie de delante
        detras.xRot += .4F * suelta;
        detras.yRot -= lado * .6F * (atras + suelta);
        brazo.xRot += .8F * atras - 1.65F * suelta;
        brazo.zRot -= lado * .3F * atras;
        antebrazo.xRot -= 1.3F * atras + .1F * suelta;
        otro.xRot -= .7F * (atras + suelta);
        m.pieza("hoja").xRot += .35F * suelta - .2F * atras;
    }

    private static float atras(float x) { return Mth.smoothstep(tramo(x, 0, SALE - .06F)) * (1 - tramo(x, SALE, LLEGA)); }

    private static float suelta(float x) { return tramo(x, SALE, LLEGA) * (1 - Mth.smoothstep(tramo(x, VUELVE, 1))); }

    private AnimacionPunos() {}
}
