package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class Salto { // teletransporte a un sitio seguro
    public static boolean a(ServerLevel level, Player c, Vec3 destino) {
        AABB caja = c.getDimensions(c.getPose()).makeBoundingBox(destino);
        BlockPos pies = BlockPos.containing(destino);
        if (!level.getWorldBorder().isWithinBounds(pies) || !level.noCollision(c, caja) || level.containsAnyLiquid(caja)) return false;
        for (int i = 0; i <= 3; i++) {
            BlockPos abajo = pies.below(i);
            BlockState s = level.getBlockState(abajo);
            if (s.is(Blocks.LAVA) || s.is(Blocks.MAGMA_BLOCK) || s.is(BlockTags.FIRE) || s.is(BlockTags.CAMPFIRES)) return false;
            if (!s.getCollisionShape(level, abajo).isEmpty()) {
                c.teleportTo(destino.x, destino.y, destino.z);
                c.resetFallDistance();
                return true;
            }
        }
        return false;
    }

    static void adelante(ServerLevel level, Player c, double largo) {
        Vec3 mira = c.getLookAngle(), ojos = c.getEyePosition();
        var choque = level.clip(new ClipContext(ojos, ojos.add(mira.scale(largo)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, c));
        double tope = choque.getType() == HitResult.Type.MISS ? largo : choque.getLocation().distanceTo(ojos) - 0.5;
        for (double d = tope; d >= 1; d -= 0.5)
            if (a(level, c, c.position().add(mira.scale(d)))) return;
    }

    private Salto() {}
}
