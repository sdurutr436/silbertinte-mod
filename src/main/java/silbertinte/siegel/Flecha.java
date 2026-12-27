package silbertinte.siegel;

import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import silbertinte.Rand;
import silbertinte.siegel.efecto.Hechizo;
import silbertinte.siegel.efecto.Impacto;

final class Flecha implements Forma {
    private static final double ALCANCE = 24;

    @Override
    public void golpear(Hechizo h, Player c, List<Rand> marcas) {
        ServerLevel level = h.level();
        Rand.Kraft k = h.kraft();
        Vec3 ojos = c.getEyePosition(), fin = ojos.add(c.getLookAngle().scale(ALCANCE * k.alcance()));
        var choque = level.clip(new ClipContext(ojos, fin, ClipContext.Block.OUTLINE, h.fluido(), c));
        if (choque.getType() != HitResult.Type.MISS) fin = choque.getLocation();
        LivingEntity diana = null;
        double cerca = Double.MAX_VALUE;
        for (LivingEntity t : alcanzables(h, c, new AABB(ojos, fin).inflate(1))) {
            var punto = t.getBoundingBox().inflate(0.3).clip(ojos, fin);
            if (punto.isPresent() && punto.get().distanceToSqr(ojos) < cerca) {
                cerca = punto.get().distanceToSqr(ojos);
                diana = t;
                fin = punto.get();
            }
        }
        if (!k.still()) Polvo.estela(level, h.element(), ojos.add(0, -0.2, 0), fin);
        if (Zwilling.cruzar(level, c, ojos, fin, h.element(), marcas)) return;
        var alcanzados = new LinkedHashSet<LivingEntity>();
        if (diana != null) alcanzados.add(diana);
        if (k.radio() > 1) alcanzados.addAll(alcanzables(h, c, new AABB(fin, fin).inflate(2 * (k.radio() - 1))));
        alcanzados.forEach(t -> h.ser(c, t));
        if (diana == null && choque.getType() != HitResult.Type.MISS)
            h.bloque(c, new Impacto(choque.getBlockPos(), choque.getDirection()));
    }

    private static List<LivingEntity> alcanzables(Hechizo h, Player c, AABB caja) {
        return h.level().getEntitiesOfClass(LivingEntity.class, caja, t -> Bando.puedeAfectar(c, t, h.benefico()));
    }
}
