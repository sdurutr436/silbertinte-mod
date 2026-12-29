package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.phys.Vec3;

final class CaracterBivalvo implements Caracter {
    private static final int DESPERTAR = 64, ACCION = 14;
    private static final int RUEDA = 9, ABRE = 25, CAE = 34, ESCUPE = 38, COLOCA = 46; // en ticks, a la par que AnimacionDespertarBivalvo
    private static final Vec3 AGUJERO = new Vec3(0.22, 0.46, -0.37); // mirando hacia +z

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> DESPERTAR;
            case LEVANTANDOSE -> 20;
            case REPOSANDO, APAGANDOSE -> 28;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int accion() { return ACCION; }

    @Override public int impacto() { return Math.round(ACCION * LLEGA); }

    @Override public int gestos() { return GestoBivalvo.values().length; }

    @Override public int duraGesto(int gesto) { return GestoBivalvo.values()[gesto].dura; }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        switch (e) {
            case DESPERTANDO -> despertar(g, l, tick);
            case LEVANTANDOSE -> { if (tick == 0) EfectosPiedra.rodar(g); }
            case REPOSANDO, APAGANDOSE -> {
                if (tick == 0) EfectosPiedra.rodar(g);
                if (tick == dura(e, g.tamano()) * 2 / 3) EfectosPiedra.chocar(g, .8F);
            }
            default -> {}
        }
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        switch (GestoBivalvo.values()[gesto]) {
            case BOSTEZAR -> { if (tick == GestoBivalvo.BOSTEZAR.dura * 4 / 5) EfectosPiedra.chocar(g, 1.1F); }
            case ESCONDERSE -> { if (tick == GestoBivalvo.ESCONDERSE.dura / 6) EfectosPiedra.chocar(g, 1.2F); }
            case ESCUPIR_EL_TAPON -> EfectosPiedra.escupir(g, l, tick, duraGesto(gesto), AGUJERO);
        }
    }

    private static void despertar(Golem g, ServerLevel l, int tick) {
        switch (tick) {
            case RUEDA -> EfectosPiedra.rodar(g);
            case ABRE -> {
                EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .7F, .7F);
                EfectosPiedra.soltar(g, l, EfectosPiedra.MUSGO, new Vec3(0, .45, 0), 14, .15);
            }
            case CAE -> { // el que cae se deshace
                EfectosPiedra.sonar(g, SoundEvents.STONE_BREAK, .6F, 1.5F);
                EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, new Vec3(0, .1, -.8), 12, .15);
            }
            case ESCUPE -> {
                EfectosPiedra.sonar(g, SoundEvents.LLAMA_SPIT, .7F, .8F);
                EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, new Vec3(0, .45, .45), 6, .15);
            }
            case COLOCA -> EfectosPiedra.sonar(g, SoundEvents.STONE_PLACE, .8F, 1.4F);
            default -> {}
        }
    }
}
