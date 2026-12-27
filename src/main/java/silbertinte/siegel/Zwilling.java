package silbertinte.siegel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;

/**
 * Zwillingszauber: cada flecha, y cada golpe de un golem guardian, deja una estela que dura un momento. Si otra la
 * cruza y sus elementos combinan, las dos se funden y estalla el compuesto en el punto de cruce.
 */
public final class Zwilling {
    static final int VENTANA = 25;
    private static final double ROCE = 1.5, RADIO = 3;
    /** Quien se cruza consigo mismo necesita aire por medio: sus estelas nacen juntas. */
    private static final double PROPIA = 4;

    private record Estela(ServerLevel level, LivingEntity quien, Vec3 a, Vec3 b, Element e, List<Rand> marcas, long hasta) {}

    private static final List<Estela> ESTELAS = new ArrayList<>();

    public static void olvidar() { ESTELAS.clear(); }

    /** Pasa un hechizo de a hasta b. Devuelve true si se ha fundido con otro: entonces el suyo propio no actua. */
    public static boolean cruzar(ServerLevel level, LivingEntity quien, Vec3 a, Vec3 b, Element e, List<Rand> marcas) {
        long ahora = level.getGameTime();
        ESTELAS.removeIf(s -> s.level == level && s.hasta < ahora || s.quien.isRemoved());
        for (Estela s : ESTELAS) {
            Element junto = s.level == level ? Element.mezclar(e, s.e) : null;
            Vec3 punto = junto == null ? null : cruce(a, b, s, quien == s.quien ? PROPIA : 0);
            if (punto == null) continue;
            ESTELAS.remove(s);
            // las marcas de los dos se suman; las opuestas se anulan
            List<Rand> todas = Stream.concat(marcas.stream(), s.marcas.stream()).distinct().toList();
            Rand.Kraft k = Rand.Kraft.de(todas.stream().filter(r -> !todas.contains(r.opuesto())).toList());
            fundir(level, quien, s.quien, punto, junto, k);
            if (k.repite()) Zauber.despues(level, () -> fundir(level, quien, s.quien, punto, junto, k));
            return true;
        }
        ESTELAS.add(new Estela(level, quien, a, b, e, marcas, ahora + VENTANA));
        return false;
    }

    /** El punto de a-b mas lejano que roza la estela, o null. */
    private static @Nullable Vec3 cruce(Vec3 a, Vec3 b, Estela s, double lejos) {
        double largo = a.distanceTo(b);
        Vec3 v = s.b.subtract(s.a);
        for (double d = largo; d >= lejos; d -= .5) {
            Vec3 p = a.lerp(b, largo == 0 ? 0 : d / largo);
            double t = v.lengthSqr() == 0 ? 0 : Math.clamp(p.subtract(s.a).dot(v) / v.lengthSqr(), 0, 1);
            if (p.distanceTo(s.a.add(v.scale(t))) <= ROCE) return p;
        }
        return null;
    }

    private static void fundir(ServerLevel level, LivingEntity uno, LivingEntity otro, Vec3 punto, Element e, Rand.Kraft base) {
        var k = new Rand.Kraft(base.alcance(), base.radio(), base.duracion(), base.fuerza() * 1.5F, base.espera(), base.repite(), base.sanft(), base.still());
        Player c = uno instanceof Player p ? p : otro instanceof Player p ? p : null;
        Zauber.Efecto ef = Zauber.tabla(level, e, k);
        for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, new AABB(punto, punto).inflate(RADIO * k.radio()), t ->
                (ef.benefico() || t != uno && t != otro)
                && (c != null ? Zauber.puedeAfectar(c, t, ef.benefico()) : t.isAlive() && ef.benefico() != t instanceof Enemy))) {
            t.damageCooldownTime = 0; // la primera flecha acaba de darle
            ef.ser().accept(c, t);
        }
        // el vacio moveria a quien lanza hasta el estallido
        if (c != null && e != Element.LEERE) ef.bloque().accept(c, new Zauber.Impacto(BlockPos.containing(punto).below(), Direction.UP));
        if (!k.still()) {
            for (int i = 0; i < 40; i++) {
                double alto = 1 - 2 * (i + .5) / 40, r = Math.sqrt(1 - alto * alto), g = i * 2.4;
                Zauber.polvo(level, i % 3 == 0 ? e.a : i % 3 == 1 ? e.b : e, punto.add(new Vec3(Math.cos(g) * r, alto, Math.sin(g) * r).scale(RADIO * k.radio() * .6)), 2);
            }
            level.playSound(null, BlockPos.containing(punto), ef.sonido(), SoundSource.PLAYERS, 1.5F, .8F);
        }
        for (LivingEntity x : List.of(uno, otro))
            if (x instanceof Player p) {
                p.sendOverlayMessage(Component.translatable("silbertinte.zwilling", e.nombre()));
                Entdeckung.descubrir(p, "zwilling");
            }
    }

    private Zwilling() {}
}
