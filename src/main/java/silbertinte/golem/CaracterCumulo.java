package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterCumulo extends CaracterLosas {
    CaracterCumulo(Cumulo cumulo) { super(cumulo.turnos, cumulo.despertar, cumulo.plegar, cumulo.accion); }

    @Override public int gestos() { return GestoCumulo.values().length; }

    @Override public int duraGesto(int gesto) { return GestoCumulo.values()[gesto].dura; }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        GestoCumulo cual = GestoCumulo.values()[gesto];
        double alto = g.getBbHeight();
        switch (cual) {
            case CHOCAR_LOS_BRAZOS -> {
                for (float choque : Palmada.CHOQUES) if (tick == Math.round(cual.dura * choque)) golpear(g, l, new Vec3(0, .7 * alto, .9 * g.getBbWidth()));
            }
            case RECOLOCAR_UNA_PIEDRA -> {
                if (tick == cual.dura / 10) EfectosPiedra.rodar(g);
                if (tick == Math.round(cual.dura * AnimacionGestosCumulo.CAE)) golpear(g, l, new Vec3(0, 1.4 * alto, -.4 * g.getBbWidth()));
            }
            case SACUDIRSE -> { if (tick % 10 == 5) golpear(g, l, new Vec3(0, .6 * alto, 0)); }
            case HACERSE_EL_BLOQUE -> EfectosMontar.encerrar(g, l, turnos, tick, cual.dura);
        }
    }

    private static void golpear(Golem g, ServerLevel l, Vec3 donde) {
        EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .7F, .5F);
        EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, donde, 12, g.getBbWidth() / 5);
    }
}
