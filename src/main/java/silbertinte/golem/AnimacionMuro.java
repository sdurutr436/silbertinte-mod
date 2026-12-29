package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionMuro implements Animacion { // el bivalvo sobre un cuerpo de sillares
    private static final float ZANCADA = .55F, RODILLA = .5F, GIRO = .4F, ALCANCE = 1;

    @Override public float cadencia() { return .5F; }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), vaiven = Mth.cos(fase) * paso, aire = Mth.sin(c.t() * .06F);
        m.andar(fase, paso, ZANCADA, RODILLA);
        m.torso.y += (Math.abs(vaiven) - .2F * aire) * .8F;
        m.torso.zRot += Mth.sin(fase) * paso * .06F;
        m.torso.yRot += vaiven * .1F;
        m.brazos(-.5F * vaiven, .5F * vaiven);
        m.brazoDer.zRot += .03F * aire;
        m.brazoIzq.zRot -= .03F * aire;
        m.mirar(s, GIRO);
        Concha.abrir(m, .03F * aire + .06F * Math.abs(Mth.sin(fase)) * paso);
        AnimacionPunos.guardia(m, s);
        if (s.accion <= 0) return;
        if (s.siegel == Siegel.WACHT) golpear(m, s);
        else trabajar(m, s, c.golpe());
    }

    private static void golpear(GolemModelo m, GolemEstado s) { // el brazo sale con el giro del cuerpo, a puno cerrado
        ModelPart brazo = s.zurda ? m.brazoIzq : m.brazoDer;
        AnimacionPunos.pivotar(m, s);
        brazo.yRot += (s.zurda ? 1 : -1) * ALCANCE * AnimacionPunos.suelta(s.accion);
        Mano.cerrar(m, s.zurda ? "izq" : "der", Math.min(1, s.accion / Caracter.LLEGA) * (1 - tramo(s.accion, .7F, 1)));
        Concha.cerrar(m, .5F * AnimacionPunos.suelta(s.accion));
    }

    private static void trabajar(GolemModelo m, GolemEstado s, float golpe) {
        AnimacionTrabajos.mover(m, s);
        for (String lado : new String[] {"der", "izq"}) {
            if (s.siegel == Siegel.FAELLER || s.siegel == Siegel.GRUBE) Mano.cerrar(m, lado, golpe);
            else Mano.abrir(m, lado, golpe);
        }
        if (s.siegel == Siegel.LATERNE) Concha.abrir(m, .4F * golpe); // enseña toda la luz
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosMuro.mover(m, GestoMuro.values()[gesto], hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) { Concha.abrir(m, .03F * (.5F + .5F * Mth.sin(s.ageInTicks * .06F))); } // respira por la rendija

    @Override public void despertar(GolemModelo m, GolemEstado s) { // tiembla el muro antes de deshacerse
        float x = 1 - s.pliegue;
        m.torso.x += .5F * Mth.sin(s.ticks * 2.5F) * Mth.sin(Mth.PI * tramo(x, 0, AnimacionMontarMuro.TRONCO + .05F));
        Concha.cerrar(m, -.4F * Mth.sin(Mth.PI * tramo(x, .02F, .3F))); // y asoma los ojos
    }

    @Override public void plegar(GolemModelo m, float cuanto) { if (cuanto > 0) AnimacionMontarMuro.mover(m, 1 - cuanto); }

    @Override public void levantar(GolemModelo m, float x) { // se sacude el polvo
        float onda = Mth.sin(x * Mth.TWO_PI * 4) * Mth.sin(Mth.PI * x);
        m.pieza("tapa").zRot += .08F * onda;
        m.torso.yRot += .12F * onda;
    }

    @Override public void herir(GolemModelo m, float x) { // cierra la tapa y se le aflojan los sillares
        float golpe = Mth.sin(Mth.PI * x);
        Concha.cerrar(m, 1 - x);
        m.torso.z += 2 * golpe;
        m.torso.xRot -= .14F * golpe;
        m.pieza("tronco_der").zRot += .12F * golpe;
        m.pieza("tronco_izq").zRot -= .12F * golpe;
        m.brazos(-.4F * golpe, -.4F * golpe);
    }

    @Override public float brasa(GolemEstado s) { return 1; } // cerrado, los ojos quedan dentro
}
