package silbertinte.golem;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

final class Atributos { // vida, paso y aguante segun el tipo y el tamano
    static AttributeSupplier.Builder de(Tipo t) {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, t.vida(t.habitual))
            .add(Attributes.MOVEMENT_SPEED, t.velocidad(t.habitual))
            .add(Attributes.ATTACK_DAMAGE, t.dano(t.habitual))
            .add(Attributes.KNOCKBACK_RESISTANCE, aguante(t.habitual))
            .add(Attributes.STEP_HEIGHT, escalon(t.habitual))
            .add(Attributes.SAFE_FALL_DISTANCE, caida(t.habitual));
    }

    static void ajustar(Golem g) { // el dano va con las marcas
        Tamano t = g.tamano();
        g.getAttribute(Attributes.MAX_HEALTH).setBaseValue(g.tipo.vida(t));
        g.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(g.tipo.velocidad(t));
        g.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(aguante(t));
        g.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(escalon(t));
        g.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(caida(t));
    }

    private static double aguante(Tamano t) { return t.coloso() ? 1 : .4; }

    private static double escalon(Tamano t) { return t.coloso() ? 1.5 : 1; }

    private static double caida(Tamano t) { return t.coloso() ? 8 : 4; }

    private Atributos() {}
}
