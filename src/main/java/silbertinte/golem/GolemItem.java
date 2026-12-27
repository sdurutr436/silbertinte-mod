package silbertinte.golem;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import silbertinte.Entdeckung;

/** Coloca un golem inerte mirando al reves que el jugador. */
public class GolemItem extends Item {
    private final Supplier<EntityType<Golem>> tipo;

    public GolemItem(Properties p, Supplier<EntityType<Golem>> tipo) {
        super(p);
        this.tipo = tipo;
    }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (!(c.getLevel() instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        Direction cara = c.getClickedFace();
        BlockPos p = l.getBlockState(c.getClickedPos()).getCollisionShape(l, c.getClickedPos()).isEmpty()
            ? c.getClickedPos() : c.getClickedPos().relative(cara);
        Golem g = tipo.get().create(l, EntitySpawnReason.SPAWN_ITEM_USE);
        if (g == null) return InteractionResult.FAIL;
        // Un coloso puesto contra una pared se aparta lo que ocupa su medio cuerpo.
        if (g.tipo.coloso && cara.getAxis().isHorizontal()) p = p.relative(cara);
        float giro = c.getPlayer() == null ? 0 : Direction.fromYRot(c.getRotation()).getOpposite().toYRot();
        g.snapTo(p.getX() + .5, p.getY(), p.getZ() + .5, giro, 0);
        g.setYHeadRot(giro);
        g.setYBodyRot(giro);
        if (!l.noCollision(g)) return InteractionResult.FAIL;
        if (c.getPlayer() != null) {
            g.setDueno(c.getPlayer());
            Entdeckung.descubrir(c.getPlayer(), "golem/" + g.tipo.id());
        }
        l.addFreshEntity(g);
        l.playSound(null, p, SoundEvents.DECORATED_POT_PLACE, SoundSource.BLOCKS, 1, g.tipo.coloso ? .5F : 1);
        c.getItemInHand().consume(1, c.getPlayer());
        return InteractionResult.SUCCESS_SERVER;
    }
}
