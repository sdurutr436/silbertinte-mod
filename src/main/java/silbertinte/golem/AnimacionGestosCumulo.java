package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionGestosCumulo { // lo que hacen mientras esperan
    static final float CAE = .72F; // de 0 a 1, a la par que CaracterCumulo
    private static final float FLOTA = 7, VUELTA = Mth.HALF_PI; // en pixeles y radianes

    private final Montador montador;
    private final Cumulo cumulo;

    AnimacionGestosCumulo(Montador montador, Cumulo cumulo) {
        this.montador = montador;
        this.cumulo = cumulo;
    }

    void mover(GolemModelo m, GestoCumulo g, float x) { // x: de 0 a 1
        switch (g) {
            case CHOCAR_LOS_BRAZOS -> Palmada.mover(m, cumulo.juntos, x);
            case RECOLOCAR_UNA_PIEDRA -> recolocar(m, x);
            case SACUDIRSE -> sacudirse(m, x);
            case HACERSE_EL_BLOQUE -> Encierro.mover(m, montador, cumulo.asoma, x);
        }
    }

    private void recolocar(GolemModelo m, float x) { // la tinta la levanta, le da media vuelta y la deja caer en su sitio
        float arriba = Mth.smoothstep(tramo(x, .08F, .4F)) * (1 - tramo(x, CAE - .07F, CAE)), asienta = Mth.sin(Mth.PI * tramo(x, CAE, CAE + .12F));
        ModelPart piedra = m.pieza(cumulo.suelta);
        piedra.y -= FLOTA * arriba;
        piedra.yRot += VUELTA * Mth.sin(Mth.TWO_PI * tramo(x, .3F, .62F)) * arriba;
        m.cabeza.yRot += .3F * arriba;
        m.torso.y += asienta;
        Concha.cerrar(m, .5F * asienta);
    }

    private static void sacudirse(GolemModelo m, float x) {
        float onda = Mth.sin(x * Mth.TWO_PI * 6) * Mth.sin(Mth.PI * x);
        m.torso.yRot += .13F * onda;
        m.brazoDer.zRot += .12F * Math.abs(onda);
        m.brazoIzq.zRot -= .12F * Math.abs(onda);
        m.pieza("tapa").zRot -= .07F * onda;
    }
}
