package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class AnimacionBivalvo implements Animacion { // dos losas con bisagra; el guijarro de delante hace de rueda
    static final float RADIO = 1.5F; // del guijarro
    private static final float RUEDA = 4 / RADIO, DE_LADO = 4.6F / RADIO, HACIA_DENTRO = 2.9F / RADIO, GIRO = .3F; // las distancias, de RINCON en bivalvo.py

    @Override public float cadencia() { return .55F; } // con este ritmo, la fase es lo andado

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        float fase = c.fase(), paso = c.paso(), aire = .5F + .5F * Mth.sin(c.t() * .08F);
        m.pieza("rodante").xRot += fase * RUEDA;
        m.torso.zRot += Mth.sin(fase) * paso * .07F;
        m.torso.xRot -= Math.abs(Mth.cos(fase)) * paso * .05F;
        m.mirar(s, GIRO);
        abrir(m, .04F * aire + .09F * Math.abs(Mth.sin(fase)) * paso + .15F * s.guardia);
        if (c.golpe() <= 0) return;
        if (s.siegel == Siegel.WACHT) AnimacionTrabajosBivalvo.morder(m, s.accion);
        else AnimacionTrabajosBivalvo.mover(m, s);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { AnimacionGestosBivalvo.mover(m, GestoBivalvo.values()[gesto], hecho); }

    @Override public void reposar(GolemModelo m, GolemEstado s) { abrir(m, .03F * (.5F + .5F * Mth.sin(s.ageInTicks * .06F))); } // respira por la rendija

    @Override public void despertar(GolemModelo m, GolemEstado s) { AnimacionDespertarBivalvo.mover(m, 1 - s.pliegue); }

    @Override public void plegar(GolemModelo m, float cuanto) { // el guijarro rueda bajo la losa, la levanta y se abre; al reves, se recoge
        float x = 1 - cuanto, rueda = Mth.smoothstep(tramo(x, .06F, .4F)), alza = tramo(x, .06F, .36F), abre = Mth.smoothstep(tramo(x, .34F, .5F));
        m.apagar(p -> 1 - switch (p) {
            case "rodante" -> rueda;
            case "torso" -> alza;
            default -> abre;
        });
        ModelPart g = m.pieza("rodante");
        g.zRot -= DE_LADO * (1 - rueda);
        g.xRot += HACIA_DENTRO * (1 - rueda);
    }

    @Override public void levantar(GolemModelo m, float x) { // se sacude el polvo
        float onda = Mth.sin(x * Mth.TWO_PI * 4) * Mth.sin(Mth.PI * x);
        m.pieza("tapa").zRot += .08F * onda;
        m.torso.zRot -= .05F * onda;
    }

    @Override public void herir(GolemModelo m, float x) { cerrar(m, 1 - x); }

    @Override public float brasa(GolemEstado s) { return 1; } // cerrado, los ojos quedan dentro

    static void abrir(GolemModelo m, float cuanto) { m.pieza("tapa").xRot -= cuanto; } // en radianes, sobre lo que ya esta abierto

    static void cerrar(GolemModelo m, float cuanto) { // de 0 a 1; la losa de abajo no se mueve
        m.apagar(p -> switch (p) {
            case "tapa", "cabeza" -> cuanto;
            default -> 0;
        });
    }
}
