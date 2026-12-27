package silbertinte.siegel.efecto;

import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.wesen.Loescher;

public final class Hechizo { // un elemento con la fuerza que le dan sus marcas
    private final Element element;
    private final Efecto efecto;
    private final Poder poder;

    public Hechizo(ServerLevel level, Element e, Rand.Kraft k) {
        element = e;
        efecto = Efectos.de(e);
        poder = new Poder(level, k);
    }

    public Hechizo(ServerLevel level, Element e, List<Rand> marcas) { this(level, e, Rand.Kraft.de(marcas)); }

    public ServerLevel level() { return poder.level(); }

    public Element element() { return element; }

    public Rand.Kraft kraft() { return poder.k(); }

    public void ser(@Nullable Player c, LivingEntity t) {
        if (t instanceof Loescher b) b.manchar(element); // la tinta mancha al Borrador antes de hacerle nada
        efecto.ser(poder, c, t);
    }

    public void bloque(Player c, Impacto i) { efecto.bloque(poder, c, i); }

    public void propio(Player c) { efecto.propio(poder, c); }

    public SoundEvent sonido() { return efecto.sonido(); }

    public boolean benefico() { return efecto.benefico(); }

    public boolean porBloque() { return efecto.porBloque(); }

    public boolean bajoLosPies() { return efecto.bajoLosPies(); }

    public ClipContext.Fluid fluido() { return efecto.fluido(); }
}
