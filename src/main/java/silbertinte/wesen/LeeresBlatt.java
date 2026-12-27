package silbertinte.wesen;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Registro;

/** La hoja en blanco: puesta entre cuatro huellas Spur, a dos pasos cada una, llama al Loescher. */
final class LeeresBlatt extends Item {
    LeeresBlatt(Properties p) { super(p); }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (!(c.getLevel() instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        BlockPos p = c.getClickedPos();
        if (!l.getBlockState(p).getCollisionShape(l, p).isEmpty()) p = p.relative(c.getClickedFace());
        Component pega = llamar(l, p, c.getPlayer());
        if (pega != null) {
            if (c.getPlayer() != null) c.getPlayer().sendOverlayMessage(pega);
            return InteractionResult.FAIL;
        }
        c.getItemInHand().consume(1, c.getPlayer());
        return InteractionResult.SUCCESS_SERVER;
    }

    /** Hace el ritual, o dice que le falta. */
    static @Nullable Component llamar(ServerLevel l, BlockPos p, @Nullable Player quien) {
        List<Element> tintas = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            BlockState s = l.getBlockState(p.relative(Direction.from2DDataValue(i), 2));
            if (s.is(Registro.bloque("spur"))) s.getValues().filter(v -> v.property().getValueClass() == Element.class).forEach(v -> tintas.add((Element) v.value()));
        }
        if (tintas.size() < 4) return Component.translatable("silbertinte.loescher.huellas", tintas.size());
        if (l.getDifficulty() == Difficulty.PEACEFUL) return Component.translatable("silbertinte.loescher.paz");
        if (!l.getEntitiesOfClass(Loescher.class, new AABB(p).inflate(64)).isEmpty()) return Component.translatable("silbertinte.loescher.ya");
        Loescher b = Wesen.LOESCHER.get().create(l, EntitySpawnReason.TRIGGERED);
        if (b == null) return Component.translatable("silbertinte.loescher.sitio");
        b.snapTo(p.getX() + .5, p.getY(), p.getZ() + .5, quien == null ? 0 : quien.getYRot() + 180, 0);
        b.setYHeadRot(b.getYRot());
        b.setYBodyRot(b.getYRot());
        if (!l.noCollision(b)) return Component.translatable("silbertinte.loescher.sitio");
        for (int i = 0; i < 4; i++) l.removeBlock(p.relative(Direction.from2DDataValue(i), 2), false);
        b.llamar(tintas);
        l.addFreshEntity(b);
        if (quien != null) Entdeckung.descubrir(quien, "loescher");
        return null;
    }
}
