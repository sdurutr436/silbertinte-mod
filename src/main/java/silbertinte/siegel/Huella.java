package silbertinte.siegel;

import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.siegel.efecto.Hechizo;
import silbertinte.siegel.efecto.Suelo;

final class Huella { // se pinta en el suelo y salta al pisarla
    static boolean pintar(ServerLevel level, Player c, Element e, List<Rand> marcas) { // donde mira
        Vec3 ojos = c.getEyePosition();
        double largo = c.blockInteractionRange() * Rand.Kraft.de(marcas).alcance();
        var choque = level.clip(new ClipContext(ojos, ojos.add(c.getLookAngle().scale(largo)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, c));
        return choque.getType() != HitResult.Type.MISS && poner(level, c, choque.getBlockPos(), choque.getDirection(), e, marcas);
    }

    static boolean poner(ServerLevel level, Player p, BlockPos bloque, Direction cara, Element e, List<Rand> marcas) {
        BlockPos pos = bloque.above();
        BlockState huella = Siegelkunst.spur.get().defaultBlockState().setValue(SpurBlock.ELEMENTO, e);
        if (cara != Direction.UP || !Suelo.puede(level, p, pos) || !level.getBlockState(pos).canBeReplaced()
            || !level.getFluidState(pos).isEmpty() || !huella.canSurvive(level, pos)) return false;
        level.setBlockAndUpdate(pos, huella);
        if (level.getBlockEntity(pos) instanceof SpurEntidad be) {
            be.duenio = p.getUUID();
            be.marcas = marcas;
            be.setChanged();
        }
        if (!marcas.contains(Rand.STILL)) level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1, 0.8F);
        Entdeckung.descubrir(p, "spur");
        return true;
    }

    static boolean saltar(ServerLevel level, @Nullable UUID duenio, LivingEntity pisa, Element e, List<Rand> marcas) { // false si no la dispara
        Hechizo h = new Hechizo(level, e, marcas);
        if (!golpear(h, duenio, pisa)) return false;
        if (h.kraft().repite()) Repeticion.despues(level, () -> {
            if (pisa.isAlive() && pisa.level() == level) golpear(h, duenio, pisa);
        });
        return true;
    }

    private static boolean golpear(Hechizo h, @Nullable UUID duenio, LivingEntity pisa) {
        if (Bando.propio(duenio, pisa)) return false;
        ServerLevel level = h.level();
        Rand.Kraft k = h.kraft();
        Player c = duenio == null ? null : level.getPlayerByUUID(duenio);
        if (c != null && !Bando.puedeAfectar(c, pisa, h.benefico())) return false;
        h.ser(c, pisa);
        if (k.radio() > 1)
            for (LivingEntity t : level.getEntitiesOfClass(LivingEntity.class, pisa.getBoundingBox().inflate(2 * (k.radio() - 1)),
                    t -> t != pisa && t.isAlive() && !Bando.propio(duenio, t) && (c == null || Bando.puedeAfectar(c, t, h.benefico()))))
                h.ser(c, t);
        if (!k.still()) {
            for (int i = 0; i < 24; i++) Polvo.en(level, h.element(), pisa.position().add(0, i / 12.0, 0), 3);
            level.playSound(null, pisa.blockPosition(), h.sonido(), SoundSource.BLOCKS, 0.7F, 1.2F);
        }
        return true;
    }

    private Huella() {}
}
