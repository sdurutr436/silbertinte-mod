package silbertinte.golem;

import java.util.List;
import net.minecraft.util.Mth;

interface Turnos { // en que orden se mueven las piedras de una figura
    float PAREJA = .06F; // lo que espera la izquierda a la derecha

    Orden de(String pieza, Montaje como);

    List<String> pesadas(); // las que se oyen

    default float viaje(String pieza, Montaje como, float x) { return Mth.sin(Mth.PI * de(pieza, como).puesta(x)); } // 0 en los dos extremos

    static String parte(String pieza) { return pieza.split("_")[0]; }

    static float espera(String pieza) { return pieza.endsWith("_izq") ? PAREJA : 0; }
}
