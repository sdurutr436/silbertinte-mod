package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionCumulo extends AnimacionLosas {
    private final Cumulo cumulo;
    private final AnimacionGestosCumulo gestos;

    AnimacionCumulo(Cumulo cumulo) {
        super(new AnimacionMontarCumulo(cumulo), cumulo == Cumulo.PENASCO ? Porte.PENASCO : Porte.CANTERA);
        this.cumulo = cumulo;
        gestos = new AnimacionGestosCumulo(montador, cumulo);
    }

    @Override protected float asoma() { return cumulo.asoma; }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        super.mover(m, s, c);
        PasoPlano.deslizar(m);
        ModelPart der = m.pieza("trasera_der"), izq = m.pieza("trasera_izq");
        PasoPlano.arrastrar(der, c.fase() + Mth.PI, c.paso()); // al reves que la de delante
        PasoPlano.arrastrar(izq, c.fase(), c.paso());
        PasoPlano.acompanar(der, m.torso.yRot);
        PasoPlano.acompanar(izq, m.torso.yRot);
        HombroSuelto.ceder(m, cumulo.hondo);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) {
        gestos.mover(m, GestoCumulo.values()[gesto], hecho);
        HombroSuelto.ceder(m, cumulo.hondo);
    }
}
