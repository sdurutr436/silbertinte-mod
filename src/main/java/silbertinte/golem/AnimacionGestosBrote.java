package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionGestosBrote { // lo que hace el brote mientras espera
    private static final float ENTRADA = .2F, VUELTAS = 3;

    static void mover(GolemModelo m, GestoBrote g, float x) { // x: de 0 a 1
        float peso = Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / ENTRADA));
        switch (g) {
            case TEMBLAR -> temblar(m, x);
            case MIRARSE_LA_HOJA -> mirarse(m, x, peso);
            case GIRAR_LA_HOJA -> girar(m, x, peso);
        }
    }

    private static void temblar(GolemModelo m, float x) { // como un flan, cada vez menos
        float onda = Mth.sin(x * Mth.TWO_PI * 5) * (1 - x);
        AnimacionBrote.estirar(m, .22F * onda);
        m.pieza("hoja").zRot += .25F * onda;
    }

    private static void mirarse(GolemModelo m, float x, float peso) { // se echa atras y levanta los brazos hacia ella
        ModelPart hoja = m.pieza("hoja");
        float vaiven = Mth.sin(x * Mth.TWO_PI * 3);
        m.torso.xRot -= .18F * peso;
        m.pieza("ojos").y -= 1.4F * peso;
        m.brazos((-1.9F + .15F * vaiven) * peso, (-1.9F - .15F * vaiven) * peso);
        hoja.xRot += .5F * peso;
        hoja.zRot += .12F * vaiven * peso;
    }

    private static void girar(GolemModelo m, float x, float peso) { // la hoja hace de helice y casi despega
        m.pieza("hoja").yRot += Mth.TWO_PI * VUELTAS * Mth.smoothstep(x);
        AnimacionBrote.estirar(m, .1F * peso);
        m.torso.y -= 2 * Math.max(0, Mth.sin(Mth.PI * (x - .3F) / .4F)) * (x > .3F && x < .7F ? 1 : 0);
        m.brazoDer.zRot += .3F * peso;
        m.brazoIzq.zRot -= .3F * peso;
    }

    private AnimacionGestosBrote() {}
}
