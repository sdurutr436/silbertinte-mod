package silbertinte.siegel;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import silbertinte.Entdeckung;

/** Papel emborronado: al usarlo hace una travesura sin consecuencias. */
final class Klecks extends Item {
    Klecks(Properties p) { super(p); }

    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        if (level instanceof ServerLevel sl) {
            // uno de cada tres borrones esta vivo
            if (level.getRandom().nextInt(3) == 0) silbertinte.wesen.Wesen.brotar(sl, p.position().add(p.getLookAngle().multiply(1, 0, 1)), p.getItemInHand(hand).get(silbertinte.Registro.ELEMENTO.get()));
            else travesura(sl, p, level.getRandom().nextInt(6));
            Entdeckung.descubrir(p, "klecks");
            p.getItemInHand(hand).consume(1, p);
        }
        return InteractionResult.SUCCESS;
    }

    static void travesura(ServerLevel level, Player p, int cual) {
        switch (cual) {
            case 0 -> p.addEffect(new MobEffectInstance(MobEffects.GLOWING, 300));
            case 1 -> p.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 160));
            case 2 -> p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60));
            case 3 -> {
                p.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 300, 2));
                p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 300));
            }
            case 4 -> p.addEffect(new MobEffectInstance(MobEffects.SPEED, 200, 2));
            default -> p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
        }
        level.sendParticles(ParticleTypes.SQUID_INK, p.getX(), p.getY() + 1, p.getZ(), 30, 0.4, 0.5, 0.4, 0.05);
        level.playSound(null, p.blockPosition(), SoundEvents.SLIME_SQUISH_SMALL, SoundSource.PLAYERS, 1, 0.7F);
    }
}
