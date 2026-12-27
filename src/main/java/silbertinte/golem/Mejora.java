package silbertinte.golem;

import java.util.Map;
import java.util.UUID;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import silbertinte.Element;
import silbertinte.Rand;

final class Mejora implements Pasiva { // la que da la tinta del sello; con lang llega a los suyos
    private static final Map<Element, Holder<MobEffect>> POR_ELEMENTO = Map.ofEntries(
        Map.entry(Element.SILBER, MobEffects.ABSORPTION), Map.entry(Element.FEUER, MobEffects.FIRE_RESISTANCE),
        Map.entry(Element.WASSER, MobEffects.WATER_BREATHING), Map.entry(Element.ERDE, MobEffects.RESISTANCE),
        Map.entry(Element.WIND, MobEffects.SPEED), Map.entry(Element.LICHT, MobEffects.GLOWING),
        Map.entry(Element.ORDNUNG, MobEffects.HASTE), Map.entry(Element.ZERFALL, MobEffects.STRENGTH),
        Map.entry(Element.BLITZ, MobEffects.SPEED), Map.entry(Element.FROST, MobEffects.RESISTANCE),
        Map.entry(Element.METALL, MobEffects.STRENGTH), Map.entry(Element.LEBEN, MobEffects.REGENERATION),
        Map.entry(Element.LEERE, MobEffects.SLOW_FALLING), Map.entry(Element.ZEIT, MobEffects.HASTE));

    static void poner(Golem g) {
        g.addEffect(new MobEffectInstance(POR_ELEMENTO.get(g.element()), MobEffectInstance.INFINITE_DURATION, 0, true, false));
    }

    static void quitar(Golem g) {
        if (g.siegel() != null) g.removeEffect(POR_ELEMENTO.get(g.element()));
    }

    @Override public void tick(Golem g, ServerLevel l) {
        if (g.marcas().contains(Rand.LANG) && g.tickCount % 40 == 0) compartir(g, l);
    }

    static void compartir(Golem g, ServerLevel l) {
        for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, g.getBoundingBox().inflate(8 * g.kraft().radio()), x -> aliado(g, x)))
            e.addEffect(new MobEffectInstance(POR_ELEMENTO.get(g.element()), 100, 0, true, !g.kraft().still()));
    }

    private static boolean aliado(Golem g, LivingEntity e) {
        UUID dueno = g.dueno();
        if (e == g || dueno == null) return false;
        return e.getUUID().equals(dueno) || e instanceof Golem otro && dueno.equals(otro.dueno())
            || e instanceof OwnableEntity o && o.getOwnerReference() != null && dueno.equals(o.getOwnerReference().getUUID());
    }
}
