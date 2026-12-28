package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.siegel.Zwilling;
import silbertinte.wesen.Loescher;

final class Guardia implements Arbeit {
    private static final double ESCAPA = 1.5;

    @Override public @Nullable Ziel suchen(Golem g, ServerLevel l) {
        if (g.kraft().sanft()) return null;
        LivingEntity e = Busqueda.ente(g, LivingEntity.class, g::enemigo);
        return e == null ? null : Ziel.ente(this, g, e);
    }

    @Override public boolean handeln(Golem g, ServerLevel l, Ziel z) {
        if (g.kraft().sanft()) return false;
        g.actuar();
        g.golpe.lanzar(g.caracter().impacto(), () -> pegar(g, l, z.ente()));
        return z.ente().isAlive();
    }

    @Override public int pausa() { return 20; }

    @Override public Causa causa() { return Causa.PELIGRO; }

    private static void pegar(Golem g, ServerLevel l, Entity e) {
        g.sonarGolpe();
        if (!e.isAlive() || g.distanceTo(e) > g.tamano().alcance + g.getBbWidth() + ESCAPA) return; // se ha apartado
        if (e instanceof Loescher b) b.manchar(g.element());
        Zwilling.cruzar(l, g, g.getEyePosition(), e.getBoundingBox().getCenter(), g.element(), g.marcas());
        if (g.coloso() || Rendimiento.breit(g)) barrer(g, l);
        else g.doHurtTarget(l, e);
    }

    private static void barrer(Golem g, ServerLevel l) {
        double r = (g.coloso() ? 4 : 1.5) * g.kraft().radio(), empuje = g.coloso() ? g.kraft().fuerza() : 0;
        for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, g.getBoundingBox().inflate(r, 1, r), g::enemigo))
            if (g.doHurtTarget(l, e) && g.coloso()) {
                Vec3 v = e.position().subtract(g.position()).multiply(1, 0, 1).normalize();
                e.setDeltaMovement(v.x * 1.2 * empuje, .6, v.z * 1.2 * empuje);
                e.needsSync = true;
            }
        if (g.coloso()) Terreno.evento(g, l, 2001, g.getOnPos(), Block.getId(l.getBlockState(g.getOnPos())));
    }
}
