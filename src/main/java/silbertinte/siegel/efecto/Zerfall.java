package silbertinte.siegel.efecto;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Zerfall implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.herir(c, t, 2);
        if (!p.k().sanft()) p.dar(t, MobEffects.WITHER, 120, 1);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        marchitar(p, c, i.pos());
        marchitar(p, c, i.delante());
    }

    @Override public void propio(Poder p, Player c) { p.dar(c, MobEffects.INVISIBILITY, 300, 0); }

    @Override public SoundEvent sonido() { return SoundEvents.WITHER_SHOOT; }

    private static void marchitar(Poder p, Player c, BlockPos pos) {
        if (p.k().sanft()) return;
        BlockState s = p.level().getBlockState(pos);
        if ((s.is(Blocks.SHORT_GRASS) || s.is(Blocks.TALL_GRASS) || s.is(Blocks.FERN) || s.is(BlockTags.FLOWERS) && s.getBlock() instanceof VegetationBlock)
            && Suelo.puedeRomper(p.level(), c, pos)) Suelo.romper(p, c, pos, false);
    }
}
