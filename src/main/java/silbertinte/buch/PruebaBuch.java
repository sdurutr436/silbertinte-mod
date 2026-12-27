package silbertinte.buch;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaBuch {
    @GameTest
    public static void textos(GameTestHelper h) {
        List<String> contrato = new ArrayList<>(List.of("klecksling", "loescher", "start", "silberhain", "silberbaum", "atelier", "silbertinte", "hornillo", "inscripcion",
            "kristalle", "tintenglas", "klecks", "spur", "lupa", "carboncillo", "plumin", "kristallast", "kristallstab", "silberstab", "leitkristall"));
        for (Element e : Element.values()) contrato.add("element/" + e.getSerializedName());
        for (silbertinte.Inschrift i : silbertinte.Inschrift.values()) contrato.add(i.entrada());
        for (Siegel s : Siegel.values()) contrato.add(s.entrada());
        for (silbertinte.Rand r : silbertinte.Rand.values()) contrato.add(r.entrada());
        for (silbertinte.Alltag a : silbertinte.Alltag.values()) contrato.add(a.entrada());
        for (String g : List.of("lehmling", "silberling", "steinriese", "eichenriese", "minero", "barrenero")) contrato.add("golem/" + g);
        for (String s : List.of("mondkolben", "glutschlund", "klangkreis")) contrato.add("struktur/" + s);
        List<String> ids = Reisebuch.EINTRAEGE.stream().map(Reisebuch.Eintrag::id).toList();
        h.assertTrue(ids.containsAll(contrato), "la lista no coincide con el contrato");
        for (String idioma : List.of("es_es", "en_us")) { // el servidor no carga los idiomas: se leen los JSON
            var in = PruebaBuch.class.getResourceAsStream("/assets/silbertinte/lang/" + idioma + ".json");
            h.assertTrue(in != null, "no se encuentra " + idioma);
            var textos = GsonHelper.parse(new InputStreamReader(in, StandardCharsets.UTF_8));
            for (var e : Reisebuch.EINTRAEGE)
                for (String sufijo : List.of("", ".texto", ".pista"))
                    h.assertTrue(textos.has(e.clave() + sufijo), idioma + ": falta " + e.clave() + sufijo);
        }
        h.succeed();
    }

    @SuppressWarnings("removal")
    @GameTest
    public static void entrega(GameTestHelper h) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            var libro = Registro.objeto("reisebuch");
            h.assertTrue(Entdeckung.conoce(p, "start"), "al entrar se descubre start");
            h.assertTrue(p.getInventory().countItem(libro) == 1, "al entrar se recibe el libro");
            Reisebuch.entregar(p);
            h.assertTrue(p.getInventory().countItem(libro) == 1, "solo se entrega una vez");
            p.getInventory().clearContent();
            Reisebuch.entregar(p);
            h.assertTrue(p.getInventory().countItem(libro) == 0, "no se repone al perderlo");
            Reisebuch.explorar(p);
            h.assertTrue(!Entdeckung.conoce(p, "silberhain") && !Entdeckung.conoce(p, "atelier"), "fuera no se descubre nada");
            new net.minecraft.world.item.ItemStack(libro).use(h.getLevel(), p, InteractionHand.MAIN_HAND);
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }
}
