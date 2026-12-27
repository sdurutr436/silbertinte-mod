package silbertinte;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;

/** Alltagszauber: hechizos pequenos y casi inutiles, en paginas sueltas. Las ocho juntas abren un secreto. */
public enum Alltag implements StringRepresentable {
    TROCKNEN("shipwreck", "underwater_ruin"),
    WIESE("village_plains", "jungle_temple"),
    TEE("village_snowy", "village_taiga", "igloo"),
    OMELETT("village_butcher", "pillager_outpost", "abandoned_camp"),
    STREICHELN("village_savanna", "simple_dungeon"),
    STERNE("village_desert", "desert_pyramid"),
    KNOPF("abandoned_mineshaft"),
    FARBE("village_shepherd", "village_cartographer", "woodland_mansion");

    public static final Codec<Alltag> CODEC = StringRepresentable.fromEnum(Alltag::values);

    /** En que cofres del mundo sale, ademas de los ateliers: trozos de su id. */
    public final List<String> donde;

    Alltag(String... donde) { this.donde = List.of(donde); }

    /** Id con el que se guarda en {@link Entdeckung}. */
    public String entrada() { return "alltag/" + getSerializedName(); }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }

    public MutableComponent nombre() { return Component.translatable("reisebuch.silbertinte.alltag." + getSerializedName()); }
}
