package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionPunetazo { // la vasija da una vuelta entera con el brazo estirado; la cabeza no pierde de vista al enemigo
    private static final float TOPE = 40 * Mth.DEG_TO_RAD;

    static void mover(GolemModelo m, GolemEstado s) {
        float resta = 1 - s.accion, giro = Mth.TWO_PI * (1 - resta * resta); // rapido al salir, frena al volver
        float estira = Math.min(1, Math.min(s.accion * 8, resta * 5));
        float punteria = Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -TOPE, TOPE); // a la altura del enemigo
        m.torso.yRot -= giro;
        m.cabeza.yRot += giro;
        m.torso.z -= 2 * m.k * estira;
        m.brazoDer.zRot += (Mth.HALF_PI - punteria) * estira;
        m.brazoIzq.zRot -= .6F * estira;
        m.pieza("tapa").y -= 1.4F * m.k * estira;
    }

    private AnimacionPunetazo() {}
}
