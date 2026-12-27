package silbertinte;

import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaBase {
    @GameTest
    public static void trazos(GameTestHelper h) {
        Siegel.comprobar();
        h.assertTrue(Element.mezclar(Element.WIND, Element.FEUER) == Element.BLITZ, "wind + feuer = blitz");
        h.assertTrue(Element.mezclar(Element.WIND, Element.WIND) == null, "un elemento no se mezcla consigo mismo");
        h.succeed();
    }

    @GameTest
    public static void marcas(GameTestHelper h) {
        int validas = 0;
        for (int bits = 0; bits < 256; bits++) {
            List<Rand> m = new ArrayList<>();
            for (Rand r : Rand.values()) if ((bits >> r.ordinal() & 1) == 1) m.add(r);
            boolean opuestas = (bits & bits >> 4 & 15) != 0;
            h.assertTrue(Rand.valido(m) == (m.size() <= Rand.MAXIMO && !opuestas), "validez de " + m);
            if (Rand.valido(m)) validas++;
        }
        h.assertValueEqual(65, validas, "combinaciones", "marcas validas");
        h.assertFalse(Rand.valido(List.of(Rand.WEIT, Rand.WEIT)), "sin repetir");
        var ida = Rand.CODEC.encodeStart(JsonOps.INSTANCE, List.of(Rand.STARK, Rand.WEIT)).getOrThrow();
        h.assertTrue(Rand.CODEC.parse(JsonOps.INSTANCE, ida).getOrThrow().equals(List.of(Rand.WEIT, Rand.STARK)), "se guarda ordenado");
        var malo = JsonOps.INSTANCE.createList(java.util.stream.Stream.of("weit", "breit").map(JsonOps.INSTANCE::createString));
        h.assertTrue(Rand.CODEC.parse(JsonOps.INSTANCE, malo).isError(), "rechaza opuestas al cargar");
        Rand.Kraft nada = Rand.Kraft.de(List.of());
        h.assertTrue(nada.equals(new Rand.Kraft(1, 1, 1, 1, 1, false, false, false)), "sin marcas no cambia nada");
        for (Rand r : Rand.values()) h.assertFalse(Rand.Kraft.de(List.of(r)).equals(nada), r + " cambia algo");
        h.succeed();
    }

    @GameTest
    public static void tintas(GameTestHelper h) {
        Essenz r = new Essenz(16);
        h.assertTrue(r.verter(null) == null, "sin tinta base no se llena");
        h.assertTrue(r.sumar(Element.SILBER, 20) == 16, "respeta el tope");
        r.sumar(Element.WIND, 9);
        r.sumar(Element.FEUER, 8);
        h.assertTrue(r.verter(null) == Element.SILBER, "llena de plata");
        h.assertTrue(r.verter(Element.SILBER) == Element.WIND, "adhiere el dominante");
        h.assertTrue(r.verter(Element.WIND) == Element.BLITZ, "crea el compuesto");
        h.assertTrue(r.cantidad(Element.FEUER) == 0 && r.verter(Element.WIND) == null, "gasta la esencia");
        h.succeed();
    }
}
