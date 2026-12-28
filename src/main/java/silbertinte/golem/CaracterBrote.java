package silbertinte.golem;

import static silbertinte.golem.EfectosPlata.destello;
import static silbertinte.golem.EfectosPlata.sonar;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;

final class CaracterBrote implements Caracter {
    private record Tiempos(int despertar, int cuaja, int encaja, int listo, int recoger) {} // en ticks, a la par que Brotar

    private static final int NUNCA = -1, ACCION = 14, MUERTE = 90;
    private static final Tiempos PLANTA = new Tiempos(50, 20, NUNCA, 38, 30), TOCON = new Tiempos(80, 26, 62, 70, 48);

    private static Tiempos tiempos(Tamano t) { return t == Tamano.ANCHO ? TOCON : PLANTA; }

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> tiempos(t).despertar;
            case LEVANTANDOSE -> tiempos(t).recoger * 3 / 4;
            case REPOSANDO, APAGANDOSE -> tiempos(t).recoger;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int accion() { return ACCION; }

    @Override public int impacto() { return Math.round(accion() * LLEGA); }

    @Override public int muerte() { return MUERTE; }

    @Override public int gestos() { return GestoBrote.values().length; }

    @Override public int duraGesto(int gesto) { return GestoBrote.values()[gesto].dura; }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        switch (e) {
            case DESPERTANDO -> despertar(g, l, tick);
            case LEVANTANDOSE -> { if (tick == 0) sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .7F, 1); }
            case REPOSANDO, APAGANDOSE -> {
                if (tick == 0) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, .6F, 1);
                if (tick == dura(e, g.tamano())) sonar(g, SoundEvents.AZALEA_LEAVES_FALL, .5F, 1);
            }
            default -> {}
        }
    }

    @Override public void morir(Golem g, ServerLevel l, int tick) { // se deshace, la planta toca suelo y se marchita
        if (tick == 2) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, .9F, .7F);
        if (tick == MUERTE * 3 / 5) sonar(g, g.tamano() == Tamano.ANCHO ? SoundEvents.WOOD_FALL : SoundEvents.AZALEA_LEAVES_FALL, .9F, .8F);
        if (tick == MUERTE * 4 / 5) sonar(g, SoundEvents.AZALEA_LEAVES_BREAK, .7F, .8F);
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        if (tick != 0) return;
        switch (GestoBrote.values()[gesto]) {
            case TEMBLAR -> sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .3F, 1.3F);
            case MIRARSE_LA_HOJA, GIRAR_LA_HOJA -> sonar(g, SoundEvents.AZALEA_LEAVES_HIT, .4F, 1.2F);
        }
    }

    private static void despertar(Golem g, ServerLevel l, int tick) {
        Tiempos t = tiempos(g.tamano());
        if (tick == 0) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, .8F, 1.2F);
        if (tick == t.cuaja) {
            sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .9F, .8F);
            sonar(g, SoundEvents.AZALEA_LEAVES_PLACE, .7F, 1.2F);
        }
        if (tick == t.encaja) sonar(g, SoundEvents.WOOD_PLACE, 1, .8F);
        if (tick == t.listo) {
            sonar(g, SoundEvents.SLIME_JUMP_SMALL, .8F, 1.2F);
            sonar(g, SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1.4F);
            destello(g, l);
        }
    }
}
