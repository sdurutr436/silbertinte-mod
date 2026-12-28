package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionGestosArbol { // lo que hace el arbol mientras espera
    private static final float ENTRADA = .2F;

    static void mover(GolemModelo m, GestoArbol g, float x) { // x: de 0 a 1
        float peso = Mth.smoothstep(Math.min(1, Math.min(x, 1 - x) / ENTRADA));
        switch (g) {
            case SACUDIR_LA_COPA -> sacudir(m, x, peso);
            case ESTIRARSE_AL_SOL -> estirarse(m, x, peso);
            case CHOCAR_LOS_PUNOS -> chocar(m, x, peso);
            case ESCONDERSE -> esconderse(m, x);
            case SALUDAR -> saludar(m, x, peso);
        }
    }

    private static void sacudir(GolemModelo m, float x, float peso) { // como un perro mojado, de lado a lado
        float onda = Mth.sin(x * Mth.TWO_PI * 5) * peso;
        m.cabeza.yRot += .35F * onda;
        m.cabeza.zRot += .1F * onda;
        m.torso.yRot -= .1F * onda;
        m.pieza("hoja").zRot -= .35F * onda;
    }

    private static void estirarse(GolemModelo m, float x, float peso) { // brazos en alto, como ramas
        float vaiven = Mth.sin(x * Mth.TWO_PI * 2);
        m.brazos(-2.5F * peso, -2.5F * peso);
        m.brazoDer.zRot += (.35F + .06F * vaiven) * peso;
        m.brazoIzq.zRot -= (.35F - .06F * vaiven) * peso;
        m.torso.xRot -= .1F * peso;
        m.torso.zRot += .05F * vaiven * peso;
        m.cabeza.y -= 1.5F * peso;
    }

    private static void chocar(GolemModelo m, float x, float peso) { // dos veces
        float junta = Math.abs(Mth.sin(x * Mth.TWO_PI)) * peso;
        m.brazos(-1.1F * peso, -1.1F * peso);
        m.brazoDer.yRot += .25F * peso - .85F * junta;
        m.brazoIzq.yRot -= .25F * peso - .85F * junta;
        m.torso.xRot += .06F * junta;
        m.pieza("hoja").xRot += .2F * junta;
    }

    private static void esconderse(GolemModelo m, float x) { // la bola se mete en el hueco y se asoma, primero un poco
        float dentro = Math.min(Mth.smoothstep(Savia.tramo(x, 0, .15F)), 1 - .45F * Savia.tramo(x, .5F, .58F) - .55F * Savia.tramo(x, .82F, .95F));
        m.pieza("bola").z += 5 * dentro;
        m.pieza("bola").y += dentro;
        m.pieza("bola").yRot += .3F * Mth.sin(Mth.TWO_PI * Savia.tramo(x, .58F, .82F));
        for (String b : new String[] {"bracito_der", "bracito_izq"}) Savia.inflar(m.pieza(b), 1 - .7F * dentro);
    }

    private static void saludar(GolemModelo m, float x, float peso) { // con un bracito
        m.pieza("bracito_izq").xRot -= 1.9F * peso;
        m.pieza("bracito_izq").zRot += (.3F + .45F * Mth.sin(x * Mth.TWO_PI * 4)) * peso;
        m.pieza("bola").zRot += .1F * peso;
        m.pieza("bola").z -= 1.5F * peso;
    }

    private AnimacionGestosArbol() {}
}
