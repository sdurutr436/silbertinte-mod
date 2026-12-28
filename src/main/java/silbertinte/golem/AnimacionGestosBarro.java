package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionGestosBarro { // lo que hace uno de barro mientras espera
    private static final float SUBE = 3, HUELGO = .7F, GIRO = .75F, ENTRADA = .18F;

    static void mover(GolemModelo m, GestoBarro g, float x) { // x: de 0 a 1
        switch (g) {
            case ASOMARSE -> asomarse(m, x, peso(x));
            case SACUDIRSE -> sacudirse(m, x, peso(x));
            case MIRARSE_LOS_PUNOS -> {
                mirarse(m, true, peso(Math.min(1, x * 2)));
                mirarse(m, false, peso(Math.max(0, x * 2 - 1)));
            }
        }
    }

    private static void asomarse(GolemModelo m, float x, float peso) { // la tinta levanta la tapa y mira a los lados
        m.pieza("dentro").y -= SUBE * m.k * peso;
        m.pieza("tapa").y -= (SUBE + HUELGO) * m.k * peso;
        m.pieza("tapa").xRot -= .12F * peso;
        m.cabeza.yRot += GIRO * Mth.sin(Mth.TWO_PI * x) * peso;
    }

    private static void sacudirse(GolemModelo m, float x, float peso) { // como un perro mojado
        float vaiven = Mth.sin(x * Mth.TWO_PI * 5);
        m.torso.yRot += .24F * vaiven * peso;
        m.brazoDer.zRot += (.35F + .15F * vaiven) * peso;
        m.brazoIzq.zRot -= (.35F - .15F * vaiven) * peso;
        m.pieza("tapa").y -= HUELGO * 1.5F * m.k * Math.abs(vaiven) * peso;
        m.pieza("tapa").yRot -= .3F * vaiven * peso;
    }

    private static void mirarse(GolemModelo m, boolean der, float peso) { // sube un puno y baja la vista hacia el
        int lado = der ? 1 : -1;
        (der ? m.brazoDer : m.brazoIzq).xRot -= 1.05F * peso;
        (der ? m.brazoDer : m.brazoIzq).yRot -= .2F * lado * peso;
        (der ? m.antebrazoDer : m.antebrazoIzq).xRot -= .45F * peso;
        m.cabeza.yRot += .5F * lado * peso;
        m.cabeza.xRot += .22F * peso;
        m.torso.yRot += .1F * lado * peso;
    }

    private static float peso(float x) { return Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / ENTRADA)); } // entra y sale suave

    private AnimacionGestosBarro() {}
}
