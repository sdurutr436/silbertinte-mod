package silbertinte.golem;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum Estado implements StringRepresentable { // en que esta un golem; el orden viaja por la red
    APAGADO(Fase.NINGUNA, true, true),
    DESPERTANDO(new FaseDePaso(), true, false),
    LEVANTANDOSE(new FaseDePaso(), true, false), // del reposo, mas corto
    ESPERANDO(new FaseEspera(), false, false),
    TRABAJANDO(Fase.NINGUNA, false, false),
    COMBATIENDO(Fase.NINGUNA, false, false),
    REPOSANDO(new FaseReposo(), false, true), // sigue buscando
    APAGANDOSE(new FaseDePaso(), true, true);

    static final Codec<Estado> CODEC = StringRepresentable.fromEnum(Estado::values);

    final Fase fase;
    final boolean inmovil, plegado;

    Estado(Fase fase, boolean inmovil, boolean plegado) {
        this.fase = fase;
        this.inmovil = inmovil;
        this.plegado = plegado;
    }

    boolean ocupado() { return this == TRABAJANDO || this == COMBATIENDO; }

    static Estado alCargar(boolean conSello, Estado guardado, boolean reposa) { // lo que estuviera a medias se da por hecho
        if (!conSello) return APAGADO;
        return guardado == REPOSANDO && reposa ? REPOSANDO : ESPERANDO;
    }

    @Override public String getSerializedName() { return name().toLowerCase(Locale.ROOT); }
}
