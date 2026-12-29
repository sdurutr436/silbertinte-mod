package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import java.util.List;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionMontarMuro { // del muro al cuerpo, y al reves
    private static final List<String> LOSAS = List.of("tronco_der", "tronco_izq", "pierna_der", "pierna_izq", "espinilla_der", "espinilla_izq", "sillar_der", "sillar_izq"),
        CANTOS = List.of("cadera", "rodilla_der", "rodilla_izq", "codo_der", "codo_izq", "puno_der", "puno_izq");
    private static final List<String> BRAZOS = List.of("sillar_der", "sillar_izq", "codo_der", "codo_izq");
    private static final float FUERA = 13, ALTO = 12, HONDO = 7, BRINCO = 5; // en pixeles
    private static final float BARRIDO = 8; // lo que se adelanta un brazo al girar
    private static final float DESGASTE = .4F, TEMBLOR = .06F;

    static void mover(GolemModelo m, Montaje como, float x) { // x: de 0, muro, a 1, de pie
        m.apagar(p -> 1 - OrdenMuro.de(p, como).puesta(x));
        switch (como) {
            case EROSION -> erosionar(m, x);
            case ESTALLIDO -> estallar(m, x);
            case BISAGRA -> abrir(m, x);
        }
    }

    private static void erosionar(GolemModelo m, float x) { // cada losa se gasta al rozar con las demas y se rehace en su sitio
        for (String p : LOSAS) {
            float viaje = Mth.sin(Mth.PI * OrdenMuro.de(p, Montaje.EROSION).puesta(x));
            ModelPart losa = m.pieza(p);
            losa.xScale = losa.yScale = losa.zScale = 1 - DESGASTE * viaje;
            losa.zRot += TEMBLOR * Mth.sin(x * 160) * viaje;
        }
        for (String p : CANTOS) m.pieza(p).xRot += Mth.TWO_PI * OrdenMuro.de(p, Montaje.EROSION).puesta(x);
    }

    private static void estallar(GolemModelo m, float x) { // salen volando en circulo, dan una vuelta y caen en su sitio
        m.torso.y -= BRINCO * Mth.sin(Mth.PI * tramo(x, OrdenMuro.REVIENTA, .55F));
        lanzar(m, LOSAS, x, .4F);
        lanzar(m, CANTOS, x, 1);
    }

    private static void abrir(GolemModelo m, float x) { // los brazos giran por delante, como puertas
        for (String p : BRAZOS) m.pieza(p).z -= BARRIDO * Mth.sin(Mth.PI * OrdenMuro.de(p, Montaje.BISAGRA).puesta(x));
    }

    private static void lanzar(GolemModelo m, List<String> piezas, float x, float lejos) {
        for (int i = 0; i < piezas.size(); i++) {
            String p = piezas.get(i);
            OrdenMuro orden = OrdenMuro.de(p, Montaje.ESTALLIDO);
            float hecho = tramo(x, orden.sale(), orden.llega()), vuelo = Mth.sin(Mth.PI * Mth.sqrt(hecho)); // rapido al salir
            ModelPart pieza = m.pieza(p);
            pieza.x += (p.endsWith("_der") ? -1 : p.endsWith("_izq") ? 1 : 0) * FUERA * (.6F + .4F * lejos) * vuelo;
            pieza.y -= ALTO * (.3F + .7F * lejos) * vuelo;
            pieza.z += (i % 4 < 2 ? -1 : 1) * HONDO * vuelo;
            pieza.xRot += Mth.TWO_PI * Mth.smoothstep(hecho);
        }
    }

    private AnimacionMontarMuro() {}
}
