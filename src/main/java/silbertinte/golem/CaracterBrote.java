package silbertinte.golem;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

final class CaracterBrote implements Caracter {
    private static final int DESPERTAR = 50, CUAJA = 20, LISTO = 38; // en ticks, a la par que Brotar

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> DESPERTAR;
            case LEVANTANDOSE -> 22;
            case REPOSANDO, APAGANDOSE -> 30;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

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

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        if (tick != 0) return;
        switch (GestoBrote.values()[gesto]) {
            case TEMBLAR -> sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .3F, 1.3F);
            case MIRARSE_LA_HOJA, GIRAR_LA_HOJA -> sonar(g, SoundEvents.AZALEA_LEAVES_HIT, .4F, 1.2F);
        }
    }

    private static void despertar(Golem g, ServerLevel l, int tick) {
        switch (tick) {
            case 0 -> sonar(g, SoundEvents.HONEY_BLOCK_SLIDE, .8F, 1.2F);
            case CUAJA -> {
                sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .9F, .8F);
                sonar(g, SoundEvents.AZALEA_LEAVES_PLACE, .7F, 1.2F);
            }
            case LISTO -> {
                sonar(g, SoundEvents.SLIME_JUMP_SMALL, .8F, 1.2F);
                sonar(g, SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1.4F);
                destello(g, l);
            }
            default -> {}
        }
    }

    private static void destello(Golem g, ServerLevel l) {
        if (g.isSilent()) return;
        l.sendParticles(new DustParticleOptions(g.element().color, 1), g.getX(), g.getY() + .6, g.getZ(), 24, .5, .35, .5, .05);
    }

    private static void sonar(Golem g, SoundEvent s, float volumen, float tono) { g.playSound(s, volumen, tono); }
}
