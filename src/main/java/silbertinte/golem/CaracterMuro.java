package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterMuro implements Caracter {
    private static final int DESPERTAR = 110, PLEGAR = 44, ACCION = 14;
    private static final Vec3 AGUJERO = new Vec3(.19, 1.79, -.28), CENTRO = new Vec3(0, .8, 0); // mirando hacia +z

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> DESPERTAR;
            case LEVANTANDOSE, REPOSANDO, APAGANDOSE -> PLEGAR;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int accion() { return ACCION; }

    @Override public int impacto() { return Math.round(ACCION * LLEGA); }

    @Override public int gestos() { return GestoMuro.values().length; }

    @Override public int duraGesto(int gesto) { return GestoMuro.values()[gesto].dura; }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        Montaje como = Montaje.de(e);
        switch (e) {
            case DESPERTANDO -> {
                if (tick == 2) EfectosPiedra.rodar(g);
                EfectosMuro.montar(g, l, como, tick, DESPERTAR);
            }
            case LEVANTANDOSE -> EfectosMuro.montar(g, l, como, tick, PLEGAR);
            case REPOSANDO, APAGANDOSE -> EfectosMuro.apilar(g, como, tick, PLEGAR);
            default -> {}
        }
    }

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
            case HACERSE_EL_MURO -> {
                int entra = cual.dura * 3 / 10, sale = cual.dura * 74 / 100;
                EfectosMuro.apilar(g, Montaje.BISAGRA, tick, entra);
                EfectosMuro.montar(g, l, Montaje.BISAGRA, tick - sale, cual.dura - sale);
            }
        }
    }
}
