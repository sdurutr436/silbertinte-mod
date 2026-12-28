package silbertinte.golem;

import static silbertinte.golem.EfectosPlata.destello;
import static silbertinte.golem.EfectosPlata.sonar;

import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;

record CaracterArbol(int despertar, int recoger, List<GestoArbol> posturas) implements Caracter { // la plata que ya anda; los momentos, a la par que BrotarArbol
    private static final int ACCION = 20, MUERTE = 120;
    private static final float CUAJA = .34F, SE_LEVANTA = .5F, LISTO = .82F, CAE = .8F;

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> despertar;
            case LEVANTANDOSE -> recoger * 3 / 4;
            case REPOSANDO, APAGANDOSE -> recoger;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int accion() { return ACCION; }

    @Override public int impacto() { return Math.round(ACCION * LLEGA); }

    @Override public int muerte() { return MUERTE; }

    @Override public int gestos() { return posturas.size(); }

    @Override public int duraGesto(int gesto) { return posturas.get(gesto).dura; }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        switch (e) {
            case DESPERTANDO -> despertar(g, l, tick);
            case LEVANTANDOSE -> { if (tick == 0) sonar(g, SoundEvents.CHERRY_WOOD_PLACE, 1, 1); }
            case REPOSANDO, APAGANDOSE -> {
                if (tick == 0) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, .8F, 1);
                if (tick == recoger) sonar(g, SoundEvents.CHERRY_WOOD_PLACE, .9F, .9F);
            }
            default -> {}
        }
    }

    @Override public void morir(Golem g, ServerLevel l, int tick) {
        if (tick == 2) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, 1, .8F);
        if (tick == MUERTE * 3 / 5) sonar(g, SoundEvents.CHERRY_LEAVES_FALL, 1, .8F);
        if (tick == Math.round(MUERTE * CAE)) sonar(g, SoundEvents.CHERRY_WOOD_FALL, 1.2F, .7F);
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        GestoArbol p = posturas.get(gesto);
        switch (p) {
            case SACUDIR_LA_COPA -> { if (tick == 0) sonar(g, SoundEvents.CHERRY_LEAVES_HIT, .7F, 1); }
            case ESTIRARSE_AL_SOL -> { if (tick == 0) sonar(g, SoundEvents.CHERRY_WOOD_STEP, .7F, .8F); }
            case CHOCAR_LOS_PUNOS -> { if (tick == p.dura / 4 || tick == p.dura * 3 / 4) sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .6F, 1); }
            case ESCONDERSE, SALUDAR -> { if (tick == 0) sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .5F, 2); }
        }
    }

    private void despertar(Golem g, ServerLevel l, int tick) {
        if (tick == 0) sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, 1, 1.2F);
        if (tick == Math.round(despertar * CUAJA)) sonar(g, SoundEvents.SLIME_SQUISH, 1, 1);
        if (tick == Math.round(despertar * SE_LEVANTA)) sonar(g, SoundEvents.CHERRY_WOOD_BREAK, 1, .8F);
        if (tick == Math.round(despertar * LISTO)) {
            sonar(g, SoundEvents.CHERRY_LEAVES_PLACE, 1, 1);
            sonar(g, SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1.6F);
            destello(g, l);
        }
    }
}
