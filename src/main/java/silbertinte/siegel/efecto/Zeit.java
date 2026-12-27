package silbertinte.siegel.efecto;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

final class Zeit implements Efecto {
    @Override public void ser(Poder p, @Nullable Player c, LivingEntity t) {
        p.dar(t, MobEffects.SLOWNESS, 200, 3);
        p.dar(t, MobEffects.WEAKNESS, 200, 0);
        if (t instanceof AgeableMob joven && joven.isBaby()) joven.setAge(0);
    }

    @Override public void bloque(Poder p, Player c, Impacto i) {
        ServerLevel level = p.level();
        Block b = level.getBlockState(i.pos()).getBlock();
        if (!(b instanceof VegetationBlock || b instanceof CactusBlock || b instanceof SugarCaneBlock) || !Suelo.puede(level, c, i.pos())) return;
        for (int n = 0; n < 40; n++) {
            BlockState s = level.getBlockState(i.pos());
            if (!s.is(b) || !s.isRandomlyTicking()) break;
            s.randomTick(level, i.pos(), level.getRandom());
        }
        Suelo.brotar(p, i.pos());
    }

    @Override public void propio(Poder p, Player c) {
        p.dar(c, MobEffects.SPEED, 300, 0);
        p.dar(c, MobEffects.HASTE, 300, 1);
    }

    @Override public SoundEvent sonido() { return SoundEvents.AMETHYST_BLOCK_CHIME; }

    @Override public boolean bajoLosPies() { return true; }
}
