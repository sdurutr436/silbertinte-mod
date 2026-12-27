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
import silbertinte.siegel.efecto.Hechizo;
import silbertinte.siegel.efecto.Impacto;

public final class Zwilling {
    static final int VENTANA = 25;
    private static final double ROCE = 1.5, RADIO = 3;
    private static final double PROPIA = 4; // consigo mismo, las estelas nacen juntas

    private record Estela(ServerLevel level, LivingEntity quien, Vec3 a, Vec3 b, Element e, List<Rand> marcas, long hasta) {}

    private static final List<Estela> ESTELAS = new ArrayList<>();

    public static void olvidar() { ESTELAS.clear(); }

    // true = se ha fundido: el suyo no actua
    public static boolean cruzar(ServerLevel level, LivingEntity quien, Vec3 a, Vec3 b, Element e, List<Rand> marcas) {
        long ahora = level.getGameTime();
        ESTELAS.removeIf(s -> s.level == level && s.hasta < ahora || s.quien.isRemoved());
        for (Estela s : ESTELAS) {
            Element junto = s.level == level ? Element.mezclar(e, s.e) : null;
            Vec3 punto = junto == null ? null : cruce(a, b, s, quien == s.quien ? PROPIA : 0);
            if (punto == null) continue;
            ESTELAS.remove(s);
            List<Rand> todas = Stream.concat(marcas.stream(), s.marcas.stream()).distinct().toList(); // las opuestas se anulan
            Rand.Kraft k = Rand.Kraft.de(todas.stream().filter(r -> !todas.contains(r.opuesto())).toList());
            fundir(level, quien, s.quien, punto, junto, k);
            if (k.repite()) Repeticion.despues(level, () -> fundir(level, quien, s.quien, punto, junto, k));
            return true;
        }
        ESTELAS.add(new Estela(level, quien, a, b, e, marcas, ahora + VENTANA));
        return false;
    }

    private static @Nullable Vec3 cruce(Vec3 a, Vec3 b, Estela s, double lejos) { // null si no la roza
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
        Hechizo h = new Hechizo(level, e, k);
        for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, new AABB(punto, punto).inflate(RADIO * k.radio()), t ->
                (h.benefico() || t != uno && t != otro)
                && (c != null ? Bando.puedeAfectar(c, t, h.benefico()) : t.isAlive() && h.benefico() != t instanceof Enemy))) {
            t.damageCooldownTime = 0; // la primera flecha acaba de darle
            h.ser(c, t);
        }
        // el vacio moveria a quien lanza
        if (c != null && e != Element.LEERE) h.bloque(c, new Impacto(BlockPos.containing(punto).below(), Direction.UP));
        if (!k.still()) {
            for (int i = 0; i < 40; i++) {
                double alto = 1 - 2 * (i + .5) / 40, r = Math.sqrt(1 - alto * alto), g = i * 2.4;
                Polvo.en(level, i % 3 == 0 ? e.a : i % 3 == 1 ? e.b : e, punto.add(new Vec3(Math.cos(g) * r, alto, Math.sin(g) * r).scale(RADIO * k.radio() * .6)), 2);
            }
            level.playSound(null, BlockPos.containing(punto), h.sonido(), SoundSource.PLAYERS, 1.5F, .8F);
        }
        for (LivingEntity x : List.of(uno, otro))
            if (x instanceof Player p) {
                p.sendOverlayMessage(Component.translatable("silbertinte.zwilling", e.nombre()));
                Entdeckung.descubrir(p, "zwilling");
            }
    }

    private Zwilling() {}
}
