package silbertinte.buch;

import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.registries.Registries;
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
import silbertinte.Netz;
import silbertinte.Registro;

/** Manual y descubrimientos. */
public final class Reisebuch {
    public enum Kategorie {
        MUNDO("blaugras"), ALQUIMIA("dekanter"), SELLOS("feder"), ALLTAG("alltagsseite"), GOLEMS("golem_lehmling"), ESTRUCTURAS("mondkolben");

        public final String icono;

        Kategorie(String icono) { this.icono = icono; }

        public String clave() { return "reisebuch.silbertinte.kategorie." + name().toLowerCase(Locale.ROOT); }
    }

    /** Una pagina del libro: id de descubrimiento, categoria e id del objeto que sirve de icono. */
    public record Eintrag(String id, Kategorie kategorie, String icono) {
        public String clave() { return "reisebuch.silbertinte." + id.replace('/', '.'); }
    }

    // herramientas/buch.py lee este bloque para comprobar que hay textos de todas.
    private static final String LISTA = """
        mundo start reisebuch
        mundo silberhain blaugras
        mundo silberbaum silberstamm
        mundo atelier siegelseite
        mundo klecksling klecksling
        mundo loescher leeres_blatt
        alquimia hornillo hornillo
        alquimia silbertinte tinta_silber
        alquimia kristalle splitter_licht
        alquimia inscripcion feder
        alquimia cobre/llave_magica llave_magica
        alquimia cobre/grifo grifo
        alquimia cobre/alambique alambique
        alquimia cobre/embudo embudo
        alquimia cobre/extractor extractor
        alquimia cobre/cristal_de_agua cristal_de_agua
        alquimia cobre/hornillo_brasas hornillo_brasas
        alquimia cobre/embudo_viento embudo_viento
        alquimia cobre/deposito deposito
        alquimia cobre/dekanter dekanter
        alquimia cobre/hornillo_eterno hornillo_eterno
        alquimia cobre/bomba bomba
        alquimia cobre/manantial manantial
        alquimia tintenglas tintenglas
        alquimia element/silber tinta_silber
        alquimia element/feuer tinta_feuer
        alquimia element/wasser tinta_wasser
        alquimia element/erde tinta_erde
        alquimia element/wind tinta_wind
        alquimia element/licht tinta_licht
        alquimia element/ordnung tinta_ordnung
        alquimia element/zerfall tinta_zerfall
        alquimia element/blitz tinta_blitz
        alquimia element/frost tinta_frost
        alquimia element/metall tinta_metall
        alquimia element/leben tinta_leben
        alquimia element/leere tinta_leere
        alquimia element/zeit tinta_zeit
        sellos siegel/pfeil siegelpapier
        sellos siegel/bluete siegelpapier
        sellos siegel/mantel siegelpapier
        sellos siegel/spur siegelpapier
        sellos siegel/ernte siegelpapier
        sellos siegel/faeller siegelpapier
        sellos siegel/wacht siegelpapier
        sellos siegel/traeger siegelpapier
        sellos siegel/hirte siegelpapier
        sellos siegel/grube siegelpapier
        sellos siegel/laterne siegelpapier
        sellos klecks klecks
        sellos spur feder
        sellos zwilling tinta_blitz
        sellos kristallstab kristallstab
        sellos rand/weit siegelseite
        sellos rand/schnell siegelseite
        sellos rand/lang siegelseite
        sellos rand/doppelt siegelseite
        sellos rand/breit siegelseite
        sellos rand/sanft siegelseite
        sellos rand/stark siegelseite
        sellos rand/still siegelseite
        alltag alltag/trocknen alltagsseite
        alltag alltag/wiese alltagsseite
        alltag alltag/tee alltagsseite
        alltag alltag/omelett alltagsseite
        alltag alltag/streicheln alltagsseite
        alltag alltag/sterne alltagsseite
        alltag alltag/knopf alltagsseite
        alltag alltag/farbe alltagsseite
        alltag geheimnis alltagsseite
        golems golem/lehmling golem_lehmling
        golems golem/silberling golem_silberling
        golems golem/steinriese golem_steinriese
        golems golem/eichenriese golem_eichenriese
        golems golem/minero golem_minero
        golems tamanos golem_silberling
        golems golemtracht strohhut
        estructuras struktur/mondkolben mondkolben
        estructuras struktur/glutschlund glutschlund
        estructuras struktur/klangkreis klangkreis
        estructuras leitkristall leitkristall
        """;

    public static final List<Eintrag> EINTRAEGE = LISTA.lines().map(l -> l.split(" "))
        .map(p -> new Eintrag(p[1], Kategorie.valueOf(p[0].toUpperCase(Locale.ROOT)), p[2])).toList();

    /** Servidor a cliente: abre el libro con lo que el jugador ya ha descubierto. */
    public record Libro(List<String> descubiertas) {
        static final StreamCodec<ByteBuf, Libro> CODEC = ByteBufCodecs.stringUtf8(64)
            .apply(ByteBufCodecs.list(128)).map(Libro::new, Libro::descubiertas);
    }

    private static final ResourceKey<Biome> SILBERHAIN = ResourceKey.create(Registries.BIOME, Registro.id("silberhain"));
    private static final TagKey<Structure> ATELIER = TagKey.create(Registries.STRUCTURE, Registro.id("atelier"));

    public static void init() {
        Registro.objeto("reisebuch", p -> new ReisebuchItem(p.stacksTo(1)));
        // ReisebuchClient solo se carga cuando el mensaje llega al cliente.
        Netz.CANAL.messageBuilder(Libro.class, NetworkDirection.PLAY_TO_CLIENT)
            .codec(Libro.CODEC.cast())
            .consumerMainThread((m, ctx) -> ReisebuchClient.abrir(m.descubiertas()))
            .add();
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(e -> {
            if (e.getEntity() instanceof ServerPlayer p) entregar(p);
        });
        TickEvent.PlayerTickEvent.Post.BUS.addListener(e -> {
            if (e.player() instanceof ServerPlayer p && p.tickCount % 40 == 0) explorar(p);
        });
        Registro.pruebas(PruebaBuch.class);
    }

    static void abrir(ServerPlayer p) {
        // Solo ids conocidos: el mensaje queda acotado aunque el guardado tenga basura.
        Netz.alJugador(p, new Libro(EINTRAEGE.stream().map(Eintrag::id).filter(Entdeckung.de(p)::contains).toList()));
    }

    /** El libro se regala una sola vez: el descubrimiento "start" hace de marca. */
    static void entregar(ServerPlayer p) {
        if (!Entdeckung.descubrir(p, "start")) return;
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
