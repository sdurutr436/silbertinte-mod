package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionMontarMuro { // los sillares salen del muro de arriba abajo; al reves, se vuelven a apilar
    private static final String[] CANTOS = {"cadera", "rodilla_der", "rodilla_izq", "codo_der", "codo_izq"};
    static final float TRONCO = .1F, PIERNAS = .3F, BRAZOS = .5F, MANOS = .66F, ABRE = .86F; // cuando empieza cada parte, a la par que CaracterMuro
    private static final float TARDA = .18F, TURNO = .06F; // lo que tarda una pieza y lo que espera a su pareja

    static void mover(GolemModelo m, float x) { // x: de 0, muro, a 1, de pie
        m.apagar(p -> 1 - puesta(p, x));
        for (String c : CANTOS) rodar(m.pieza(c), puesta(c, x));
    }

    private static float puesta(String p, float x) {
        if (p.equals("torso")) return Mth.smoothstep(tramo(x, TRONCO, BRAZOS));
        float de = p.endsWith("_izq") ? TURNO : 0;
        de += switch (p.substring(0, p.indexOf('_') < 0 ? p.length() : p.indexOf('_'))) {
            case "tronco" -> TRONCO;
            case "cadera" -> TRONCO + 2 * TURNO;
            case "pierna", "espinilla" -> PIERNAS;
            case "rodilla" -> PIERNAS + TURNO;
            case "brazo" -> BRAZOS;
            case "codo" -> BRAZOS + TURNO;
            case "antebrazo" -> MANOS;
            default -> ABRE - TURNO; // la tapa y los dedos
        };
        return Mth.smoothstep(tramo(x, de, de + TARDA));
    }

    private static void rodar(ModelPart canto, float x) { canto.xRot += Mth.TWO_PI * x; }

    private AnimacionMontarMuro() {}
}
