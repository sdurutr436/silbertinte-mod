package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;

final class Mano { // la de mano.py: tres dedos y pulgar, con dos falanges
    private static final String[] DEDOS = {"0", "1", "2", "pulgar"};
    private static final float ABIERTA = .4F, PUNO = .95F; // lo que gira cada falange

    static void abrir(GolemModelo m, String lado, float cuanto) { doblar(m, lado, -ABIERTA * cuanto); }

    static void cerrar(GolemModelo m, String lado, float cuanto) { doblar(m, lado, PUNO * cuanto); }

    private static void doblar(GolemModelo m, String lado, float giro) {
        for (String d : DEDOS) {
            ModelPart dedo = m.pieza("dedo_" + lado + "_" + d), yema = m.pieza("yema_" + lado + "_" + d);
            dedo.xRot += giro;
            yema.xRot += giro;
        }
    }

    private Mano() {}
}
