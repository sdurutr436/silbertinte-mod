package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

abstract class AnimacionLosas implements Animacion { // el bivalvo sobre un cuerpo de losas
    private static final float BARRE = 1; // lo que cruza el brazo al golpear
    protected final Montador montador;
    private final Porte porte;

    AnimacionLosas(Montador montador, Porte porte) {
        this.montador = montador;
        this.porte = porte;
    }

    protected float asoma() { return 0; } // en pixeles, como en Concha

    @Override public float cadencia() { return porte.cadencia(); }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), vaiven = Mth.cos(fase) * paso, aire = Mth.sin(c.t() * .06F);
        m.andar(fase, paso, porte.zancada(), porte.rodilla());
        m.torso.y += (Math.abs(vaiven) - .2F * aire) * .8F;
        m.torso.zRot += Mth.sin(fase) * paso * porte.balanceo();
        m.torso.yRot += vaiven * .1F;
        m.brazos(-.5F * vaiven, .5F * vaiven);
        m.brazoDer.zRot += .03F * aire;
        m.brazoIzq.zRot -= .03F * aire;
        m.mirar(s, porte.giro());
        Concha.abrir(m, .03F * aire + .06F * Math.abs(Mth.sin(fase)) * paso);
        AnimacionPunos.guardia(m, s);
        if (s.accion <= 0) return;
        if (s.siegel == Siegel.WACHT) golpear(m, s);
        else trabajar(m, s, c.golpe());
    }

    private void golpear(GolemModelo m, GolemEstado s) { // el brazo sale con el giro del cuerpo
        ModelPart brazo = s.zurda ? m.brazoIzq : m.brazoDer;
        float suelta = AnimacionPunos.suelta(s.accion);
        AnimacionPunos.pivotar(m, s);
        brazo.yRot += (s.zurda ? 1 : -1) * BARRE * suelta;
        (s.zurda ? m.antebrazoIzq : m.antebrazoDer).y += porte.alcance() * suelta;
        Concha.cerrar(m, .5F * suelta);
    }

    private static void trabajar(GolemModelo m, GolemEstado s, float golpe) {
        AnimacionTrabajos.mover(m, s);
        if (s.siegel == Siegel.LATERNE) Concha.abrir(m, .4F * golpe); // enseña toda la luz
    }

    @Override public void reposar(GolemModelo m, GolemEstado s) { Concha.abrir(m, .03F * (.5F + .5F * Mth.sin(s.ageInTicks * .06F))); } // respira por la rendija

    @Override public void despertar(GolemModelo m, GolemEstado s) { // tiembla el bloque antes de deshacerse
        float x = 1 - s.pliegue;
        m.torso.x += .5F * Mth.sin(s.ticks * 2.5F) * Mth.sin(Mth.PI * tramo(x, 0, 2 * Orden.TIEMBLA));
        Concha.asomar(m, .4F * Mth.sin(Mth.PI * tramo(x, .02F, .3F)), asoma()); // y asoma los ojos
    }

    @Override public void plegar(GolemModelo m, GolemEstado s, float cuanto) { if (cuanto > 0) montador.montar(m, s.montaje, 1 - cuanto); }

    @Override public void levantar(GolemModelo m, float x) { // se sacude el polvo
        float onda = Mth.sin(x * Mth.TWO_PI * 4) * Mth.sin(Mth.PI * x);
        m.pieza("tapa").zRot += .08F * onda;
        m.torso.yRot += .12F * onda;
    }

    @Override public void herir(GolemModelo m, float x) { // cierra la tapa y se le aflojan los hombros
        float golpe = Mth.sin(Mth.PI * x);
        Concha.cerrar(m, 1 - x);
        m.torso.z += 2 * golpe;
        m.torso.xRot -= .14F * golpe;
        m.pieza(porte.hombro() + "_der").zRot += .12F * golpe;
        m.pieza(porte.hombro() + "_izq").zRot -= .12F * golpe;
        m.brazos(-.4F * golpe, -.4F * golpe);
    }

    @Override public float brasa(GolemEstado s) { return 1; } // cerrado, los ojos quedan dentro
}
