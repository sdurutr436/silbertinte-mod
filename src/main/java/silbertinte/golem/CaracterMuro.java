package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterMuro implements Caracter {
    private static final int DESPERTAR = 90, PLEGAR = 44, ACCION = 14;
    private static final int[] ENCAJES = {24, 30, 37, 42, 53, 58, 66, 70}; // en ticks, cuando llega cada losa segun AnimacionMontarMuro
    private static final int ABRE = 76;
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
        switch (e) {
            case DESPERTANDO -> {
                if (tick == 2) {
                    EfectosPiedra.rodar(g);
                    EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, CENTRO, 20, .3);
                }
                encajar(g, tick, DESPERTAR);
                if (tick == ABRE) EfectosPiedra.soltar(g, l, EfectosPiedra.MUSGO, AGUJERO, 10, .2);
            }
            case LEVANTANDOSE, REPOSANDO, APAGANDOSE -> {
                if (tick == 0) EfectosPiedra.rodar(g);
                encajar(g, tick, PLEGAR);
            }
            default -> {}
        }
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        GestoMuro cual = GestoMuro.values()[gesto];
        switch (cual) {
            case ESCUPIR_EL_TAPON -> EfectosPiedra.escupir(g, l, tick, cual.dura, AGUJERO);
            case MIRARSE_LA_MANO -> { if (tick == cual.dura / 5) EfectosPiedra.chocar(g, 1.6F); }
            case ENCAJARSE_UN_SILLAR -> {
                if (tick == 4) EfectosPiedra.rodar(g);
                if (tick == Math.round(cual.dura * AnimacionGestosMuro.ENCAJA)) {
                    EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .6F, .8F);
                    EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, CENTRO.add(0, .2, .3), 8, .15);
                }
            }
            case HACERSE_EL_MURO -> {
                int entra = cual.dura * 3 / 10, sale = cual.dura * 74 / 100;
                encajar(g, tick, entra);
                encajar(g, tick - sale, cual.dura - sale);
            }
        }
    }

    private static void encajar(Golem g, int tick, int dura) { // un golpe de piedra por losa, cada vez mas agudo
        for (int i = 0; i < ENCAJES.length; i++)
            if (tick == ENCAJES[i] * dura / DESPERTAR) EfectosPiedra.chocar(g, .7F + .08F * i);
    }
}
