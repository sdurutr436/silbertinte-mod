package silbertinte.buch;

import io.netty.buffer.ByteBuf;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Prediction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.network.NetworkDirection;
import silbertinte.Entdeckung;
import silbertinte.Estudio;
import silbertinte.Netz;
import silbertinte.Registro;

public final class Reisebuch {
    public enum Kategorie {
        MUNDO("blaugras"), TINTAS("tinta_silber"), COBRE("grifo"), SELLOS("feder"), CRISTALES("kristallstab"), GOLEMS("golem_lehmling"), ALLTAG("alltagsseite");

        public final String icono;

        Kategorie(String icono) { this.icono = icono; }

        public String id() { return name().toLowerCase(Locale.ROOT); }

        public String clave() { return "reisebuch.silbertinte.kategorie." + id(); }
    }

    private static final int[] COSTE = {0, 8, 20, 40, 80}; // por grado; las de grado 0 se abren solas

    public record Eintrag(String id, Kategorie kategorie, String icono, int grado, List<String> antes) {
        public String clave() { return "reisebuch.silbertinte." + id.replace('/', '.'); }

        public int coste() { return COSTE[grado]; }

        public int minimo() { return grado < 2 ? 0 : COSTE[grado] / 2; } // del grado II en adelante no basta con mirar

        // si ya se sabe todo lo de antes
        public boolean abierta(Collection<String> sabidas) { return grado > 0 && !sabidas.contains(id) && sabidas.containsAll(antes); }

        public boolean alcanza(Map<String, Integer> practica) {
            int propia = practica.getOrDefault(kategorie.id(), 0);
            return propia >= minimo() && propia + practica.getOrDefault(Kategorie.MUNDO.id(), 0) >= coste();
        }
    }

    public static Component titulo(String id) { return Component.translatable("reisebuch.silbertinte." + id.replace('/', '.')); }

    // lo lee herramientas/buch.py
    private static final String LISTA = """
        mundo start reisebuch
        mundo lupa lupa
        mundo silberhain blaugras
        mundo silberbaum silberstamm
        mundo atelier siegelseite
        mundo klecksling klecksling
        mundo loescher leeres_blatt
        tintas hornillo hornillo
        tintas silbertinte tinta_silber
        tintas cobre/alambique alambique 1 cobre/llave_magica
        tintas cobre/embudo embudo 2 cobre/alambique
        tintas cobre/hornillo_brasas hornillo_brasas 2 cobre/alambique
        tintas cobre/embudo_viento embudo_viento 3 cobre/embudo,element/wind
        tintas cobre/dekanter dekanter 3 cobre/hornillo_brasas,element/ordnung
        tintas cobre/hornillo_eterno hornillo_eterno 4 cobre/dekanter,element/blitz
        tintas struktur/mondkolben mondkolben 4 cobre/dekanter,element/metall
        tintas element/silber tinta_silber
        tintas element/feuer tinta_feuer
        tintas element/wasser tinta_wasser
        tintas element/erde tinta_erde
        tintas element/wind tinta_wind
        tintas element/licht tinta_licht
        tintas element/ordnung tinta_ordnung
        tintas element/zerfall tinta_zerfall
        tintas element/blitz tinta_blitz
        tintas element/frost tinta_frost
        tintas element/metall tinta_metall
        tintas element/leben tinta_leben
        tintas element/leere tinta_leere
        tintas element/zeit tinta_zeit
        cobre inscripcion feder
        cobre cobre/llave_magica llave_magica 1 hornillo
        cobre cobre/grifo grifo 1 cobre/llave_magica
        cobre tintenglas tintenglas
        cobre cobre/extractor extractor 2 cobre/grifo
        cobre cobre/cristal_de_agua cristal_de_agua 2 cobre/extractor,element/wasser
        cobre cobre/deposito deposito 3 tintenglas,element/erde
        cobre struktur/glutschlund glutschlund 3 cobre/extractor,element/feuer
        cobre cobre/bomba bomba 4 cobre/deposito,element/wind
        cobre cobre/manantial manantial 4 cobre/cristal_de_agua,element/ordnung
        sellos carboncillo carboncillo
        sellos siegel/pfeil siegelpapier 1 start
        sellos siegel/bluete siegelpapier 2 siegel/pfeil
        sellos siegel/mantel siegelpapier 2 siegel/pfeil
        sellos siegel/spur siegelpapier 3 siegel/bluete
        sellos klecks klecks
        sellos spur feder
        sellos zwilling tinta_blitz
        sellos plumin plumin
        sellos rand/weit siegelseite 2 siegel/pfeil
        sellos rand/lang siegelseite 2 siegel/pfeil
        sellos rand/sanft siegelseite 2 siegel/pfeil
        sellos rand/breit siegelseite 3 siegel/bluete
        sellos rand/schnell siegelseite 3 siegel/bluete
        sellos rand/stark siegelseite 3 siegel/mantel
        sellos rand/still siegelseite 3 siegel/mantel
        sellos rand/doppelt siegelseite 4 rand/schnell,rand/stark
        cristales kristalle splitter_licht
        cristales kristallast kristallast
        cristales kristallstab kristallstab 2 kristalle
        cristales leitkristall leitkristall 3 kristallstab
        cristales struktur/klangkreis klangkreis 3 leitkristall
        cristales silberstab silberstab 4 struktur/klangkreis
        golems golem/lehmling golem_lehmling 1 start
        golems siegel/traeger siegelpapier 1 golem/lehmling
        golems siegel/ernte siegelpapier 1 golem/lehmling
        golems golem/silberling golem_silberling 2 golem/lehmling
        golems siegel/laterne siegelpapier 2 siegel/traeger
        golems siegel/faeller siegelpapier 2 siegel/ernte
        golems siegel/hirte siegelpapier 2 siegel/ernte
        golems golemtracht strohhut
        golems golem/steinriese golem_steinriese 3 golem/silberling
        golems golem/eichenriese golem_eichenriese 3 golem/silberling
        golems golem/minero golem_minero 3 golem/silberling
        golems golem/barrenero golem_barrenero 5 golem/minero
        golems tamanos golem_silberling 3 golem/silberling
        golems siegel/wacht siegelpapier 3 siegel/laterne
        golems siegel/grube siegelpapier 3 siegel/faeller
        alltag alltag/trocknen alltagsseite
        alltag alltag/wiese alltagsseite
        alltag alltag/tee alltagsseite
        alltag alltag/omelett alltagsseite
        alltag alltag/streicheln alltagsseite
        alltag alltag/sterne alltagsseite
        alltag alltag/knopf alltagsseite
        alltag alltag/farbe alltagsseite
        alltag geheimnis alltagsseite
        """;

    public static final List<Eintrag> EINTRAEGE = LISTA.lines().map(l -> l.split(" "))
        .map(p -> new Eintrag(p[1], Kategorie.valueOf(p[0].toUpperCase(Locale.ROOT)), p[2],
            p.length > 3 ? Integer.parseInt(p[3]) : 0, p.length > 4 ? List.of(p[4].split(",")) : List.of())).toList();

    public record Libro(List<String> descubiertas, Map<String, Integer> practica) {
        static final StreamCodec<ByteBuf, Libro> CODEC = StreamCodec.composite(
            ByteBufCodecs.stringUtf8(64).apply(ByteBufCodecs.list(256)), Libro::descubiertas,
            ByteBufCodecs.map(HashMap::new, ByteBufCodecs.stringUtf8(64), ByteBufCodecs.VAR_INT, 64), Libro::practica, Libro::new);
    }

    record Estudiar(String id) {
        static final StreamCodec<ByteBuf, Estudiar> CODEC = ByteBufCodecs.stringUtf8(64).map(Estudiar::new, Estudiar::id);
    }

    private static final List<String> INICIO = List.of("lupa", "hornillo", "carboncillo", "start");

    private static final ResourceKey<Biome> SILBERHAIN = ResourceKey.create(Registries.BIOME, Registro.id("silberhain"));
    private static final TagKey<Structure> ATELIER = TagKey.create(Registries.STRUCTURE, Registro.id("atelier"));

    public static void init() {
        Registro.objeto("reisebuch", p -> new ReisebuchItem(p.stacksTo(1)));
        Registro.objeto("lupa", p -> new Lupa(p.stacksTo(1)));
        Netz.CANAL.messageBuilder(Libro.class, NetworkDirection.PLAY_TO_CLIENT) // solo se carga en el cliente
            .codec(Libro.CODEC.cast())
            .consumerMainThread((m, ctx) -> ReisebuchClient.abrir(m))
            .add();
        Netz.CANAL.messageBuilder(Estudiar.class, NetworkDirection.PLAY_TO_SERVER)
            .codec(Estudiar.CODEC.cast())
            .consumerMainThread((m, ctx) -> {
                if (ctx.getSender() != null && Estudio.estudiar(ctx.getSender(), m.id())) abrir(ctx.getSender());
            })
            .add();
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(e -> {
            if (e.getEntity() instanceof ServerPlayer p) entregar(p);
        });
        TickEvent.PlayerTickEvent.Post.BUS.addListener(e -> {
            if (e.player() instanceof ServerPlayer p && p.tickCount % 40 == 0) explorar(p);
        });
        Registro.pruebas(PruebaBuch.class);
        Registro.pruebas(PruebaEstudio.class);
    }

    static void abrir(ServerPlayer p) {
        // solo ids conocidos: acota el mensaje
        Netz.alJugador(p, new Libro(EINTRAEGE.stream().map(Eintrag::id).filter(Entdeckung.de(p)::contains).toList(), Estudio.practica(p)));
    }

    static void entregar(ServerPlayer p) { // "start" hace de marca: se regala una vez
        boolean primera = !Entdeckung.conoce(p, "start");
        INICIO.forEach(id -> Entdeckung.descubrir(p, id));
        if (!primera) return;
        ItemStack libro = new ItemStack(Registro.objeto("reisebuch"));
        p.getInventory().placeItemBackInInventory(libro, Prediction.SERVER_ONLY);
    }

    static void explorar(ServerPlayer p) {
        if (p.isSpectator()) return;
        if (p.level().getBiome(p.blockPosition()).is(SILBERHAIN)) Entdeckung.descubrir(p, "silberhain");
        if (!Entdeckung.conoce(p, "atelier")
                && p.level().structureManager().getStructureWithPieceAt(p.blockPosition(), ATELIER).isValid())
            Entdeckung.descubrir(p, "atelier");
    }

    private Reisebuch() {}
}
