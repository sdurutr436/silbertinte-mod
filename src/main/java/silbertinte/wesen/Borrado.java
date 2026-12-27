package silbertinte.wesen;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import silbertinte.Registro;
import silbertinte.siegel.Zwilling;

final class Borrado implements Acto { // se alza y borra huellas, estelas y sellos a su alrededor
    static final double RADIO = 12;

    @Override
    public void tick(Loescher b, ServerLevel l, int pasado) {
        if (pasado % 2 == 0)
            for (int i = 0; i < 40; i++) {
                double g = i * Math.TAU / 40, r = RADIO * Math.min(1, pasado / 25.0);
                l.sendParticles(Loescher.TIZA, b.getX() + Math.cos(g) * r, b.getY() + .15, b.getZ() + Math.sin(g) * r, 1, .05, .05, .05, 0);
            }
        if (pasado == Loescher.Akt.BORRAR.dura - 1) borrar(b, l);
    }

    static void borrar(Loescher b, ServerLevel l) {
        b.playSound(SoundEvents.WARDEN_SONIC_BOOM, 2, 1.6F);
        int r = (int) RADIO;
        b.suelo.blanquear(l, b.blockPosition(), r);
        Block spur = Registro.bloque("spur");
        for (BlockPos p : BlockPos.betweenClosed(b.blockPosition().offset(-r, -3, -r), b.blockPosition().offset(r, 3, r)))
            if (l.getBlockState(p).is(spur)) l.removeBlock(p, false);
        Zwilling.olvidar();
        for (ServerPlayer p : l.getPlayers(p -> p.isAlive() && !p.isSpectator() && b.distanceTo(p) < RADIO)) {
            b.papeles.borrar(p);
            if (b.furioso()) b.papeles.borrar(p);
            p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30));
        }
    }
}
