package silbertinte.wesen;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import silbertinte.wesen.Loescher.Akt;

final class Acecho implements Acto { // persigue y elige el siguiente ataque
    private int descanso = 30, golpes;

    @Override
    public void tick(Loescher b, ServerLevel l, int pasado) {
        LivingEntity t = b.getTarget();
        if (t == null) return;
        b.getLookControl().setLookAt(t, 30, 30);
        if (b.tickCount % 5 == 0) b.getNavigation().moveTo(t, b.furioso() ? 1.25 : 1);
        if (--descanso > 0) return;
        b.rumbo = t.position().subtract(b.position()).multiply(1, 0, 1).normalize();
        Akt ataque = elegir(b, t);
        if (ataque == Akt.NADA) return;
        b.poner(ataque);
        if (ataque == Akt.BORRAR) b.playSound(SoundEvents.ILLUSIONER_PREPARE_BLINDNESS, 2.5F, .6F);
        if (ataque == Akt.TRAZO) b.playSound(SoundEvents.BRUSH_SAND, 2.5F, .5F);
        b.setYRot((float) (Mth.atan2(b.rumbo.z, b.rumbo.x) * Mth.RAD_TO_DEG) - 90);
        b.setYHeadRot(b.getYRot());
        golpes = ataque == Akt.BORRAR ? 0 : golpes + 1;
        descanso = b.furioso() ? 12 : 26;
    }

    private Akt elegir(Loescher b, LivingEntity t) {
        double d = b.distanceTo(t);
        if (golpes >= (b.furioso() ? 3 : 4) && d < Borrado.RADIO) return Akt.BORRAR;
        if (d < 3.8) return Akt.GOLPE;
        return d < Barrido.LARGO && b.hasLineOfSight(t) ? Akt.TRAZO : Akt.NADA;
    }
}
