package silbertinte.siegel;

import java.util.UUID;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;
import silbertinte.Silbertinte;

final class Bando { // a quien puede alcanzar un hechizo
    static boolean propio(@Nullable UUID duenio, LivingEntity t) {
        if (t instanceof ArmorStand || deCasa(t)) return true;
        if (duenio == null) return false;
        return t.getUUID().equals(duenio)
            || t instanceof OwnableEntity m && m.getOwnerReference() != null && m.getOwnerReference().getUUID().equals(duenio);
    }

    static boolean puedeAfectar(Player c, LivingEntity t, boolean benefico) {
        if (t == c || !t.isAlive() || t.isSpectator() || t instanceof ArmorStand) return false;
        if (benefico) return true;
        return !propio(c.getUUID(), t) && !c.isAlliedTo(t) && !(t instanceof Player otro && !c.canHarmPlayer(otro));
    }

    private static boolean deCasa(LivingEntity t) { // los golems y los Borrones
        return !(t instanceof Enemy) && BuiltInRegistries.ENTITY_TYPE.getKey(t.getType()).getNamespace().equals(Silbertinte.ID);
    }

    private Bando() {}
}
