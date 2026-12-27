package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class Metall implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 6);
        p.empujar(c, t, 0.6, 0.1);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        if (!p.k().sanft() && blando(p.level(), i.pos()) && Suelo.puedeRomper(p.level(), c, i.pos())) Suelo.romper(p, c, i.pos(), true);
    }

    @Override public void propio(Poder p, Player c) { p.dar(c, MobEffects.ABSORPTION, 600, 1); }

    @Override public SoundEvent sonido() { return SoundEvents.ANVIL_LAND; }

    public static boolean blando(ServerLevel level, BlockPos pos) { // nunca obra, cofres ni irrompibles
        BlockState s = level.getBlockState(pos);
        float dureza = s.getDestroySpeed(level, pos);
        return dureza >= 0 && dureza <= 1.5F && !s.hasBlockEntity()
            && (s.is(BlockTags.MINEABLE_WITH_SHOVEL) || s.is(BlockTags.BASE_STONE_OVERWORLD));
    }
}
