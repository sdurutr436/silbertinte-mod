package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterMuro extends CaracterLosas {
    private static final Vec3 AGUJERO = new Vec3(.19, 1.79, -.28), CENTRO = new Vec3(0, .8, 0); // mirando hacia +z

    CaracterMuro() { super(new TurnosMuro(), 110, 44, 14); }

    @Override public int gestos() { return GestoMuro.values().length; }

    @Override public int duraGesto(int gesto) { return GestoMuro.values()[gesto].dura; }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        GestoMuro cual = GestoMuro.values()[gesto];
        switch (cual) {
            case ESCUPIR_EL_TAPON -> EfectosPiedra.escupir(g, l, tick, cual.dura, AGUJERO);
            case MIRARSE_EL_PUNO -> { if (tick == cual.dura / 5) EfectosPiedra.chocar(g, 1.6F); }
            case ENCAJARSE_UN_SILLAR -> {
                if (tick == 4) EfectosPiedra.rodar(g);
                if (tick == Math.round(cual.dura * AnimacionGestosMuro.ENCAJA)) {
                    EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .6F, .8F);
                    EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, CENTRO.add(0, .2, .3), 8, .15);
                }
            }
            case HACERSE_EL_MURO -> EfectosMontar.encerrar(g, l, turnos, tick, cual.dura);
        }
    }
}
