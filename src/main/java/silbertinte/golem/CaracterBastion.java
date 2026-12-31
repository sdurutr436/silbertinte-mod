package silbertinte.golem;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterBastion extends CaracterLosas {
    private static final Vec3 AGUJERO = new Vec3(.19, 1.95, -.29), MANOS = new Vec3(0, 1.3, .9), SUELO = new Vec3(0, .1, 0); // mirando hacia +z

    CaracterBastion() { super(new TurnosBastion(), 120, 46, 16); }

    @Override public int gestos() { return GestoBastion.values().length; }

    @Override public int duraGesto(int gesto) { return GestoBastion.values()[gesto].dura; }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        GestoBastion cual = GestoBastion.values()[gesto];
        switch (cual) {
            case ESCUPIR_EL_TAPON -> EfectosPiedra.escupir(g, l, tick, cual.dura, AGUJERO);
            case CHOCAR_LOS_BRAZOS -> {
                for (float choque : AnimacionGestosBastion.CHOQUES) if (tick == Math.round(cual.dura * choque)) golpear(g, l, MANOS, EfectosPiedra.MUSGO);
            }
            case SENTARSE -> {
                if (tick == 0 || tick == Math.round(cual.dura * AnimacionGestosBastion.SE_ALZA)) EfectosPiedra.rodar(g);
                if (tick == Math.round(cual.dura * AnimacionGestosBastion.SENTADO)) golpear(g, l, SUELO, EfectosPiedra.PIEDRA);
            }
            case HACERSE_EL_BLOQUE -> EfectosMontar.encerrar(g, l, turnos, tick, cual.dura);
        }
    }

    private static void golpear(Golem g, ServerLevel l, Vec3 donde, ParticleOptions que) {
        EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .7F, .6F);
        EfectosPiedra.soltar(g, l, que, donde, 10, .25);
    }
}
