package silbertinte.golem;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

final class EfectosMuro { // lo que se oye y salta mientras las losas cambian de sitio, a la par que AnimacionMontarMuro
    private static final ParticleOptions ARENILLA = new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.GRAVEL.defaultBlockState());
    private static final Vec3 CENTRO = new Vec3(0, .9, 0);
    private static final int CADA = 6; // ticks entre rozaduras

    static void montar(Golem g, ServerLevel l, Montaje como, int tick, int dura) {
        if (tick < 0) return;
        switch (como) {
            case EROSION -> erosionar(g, l, tick, dura);
            case ESTALLIDO -> { if (tick == tick(OrdenMuro.REVIENTA, dura)) estallar(g, l); }
            case BISAGRA -> { if (tick == 0) EfectosPiedra.rodar(g); }
        }
        if (OrdenMuro.PESADAS.stream().anyMatch(p -> tick == tick(OrdenMuro.de(p, como).llega(), dura))) encajar(g, tick, dura);
    }

    static void apilar(Golem g, Montaje como, int tick, int dura) { // al reves: cada losa llega al muro cuando deja el cuerpo
        if (tick == 0) EfectosPiedra.rodar(g);
        if (OrdenMuro.PESADAS.stream().anyMatch(p -> tick == dura - tick(OrdenMuro.de(p, como).sale(), dura))) encajar(g, tick, dura);
    }

    private static void erosionar(Golem g, ServerLevel l, int tick, int dura) { // cae arenilla mientras rozan
        if (tick > tick(OrdenMuro.ABRE, dura)) return;
        EfectosPiedra.soltar(g, l, ARENILLA, CENTRO, 3, .35);
        if (tick % CADA == 0) EfectosPiedra.sonar(g, SoundEvents.GRAVEL_BREAK, .35F, .6F);
    }

    private static void estallar(Golem g, ServerLevel l) { // solo se ve y se oye: no rompe nada
        EfectosPiedra.sonar(g, SoundEvents.DEEPSLATE_BREAK, 1.2F, .5F);
        EfectosPiedra.sonar(g, SoundEvents.MACE_SMASH_GROUND, .8F, .8F);
        EfectosPiedra.soltar(g, l, EfectosPiedra.PIEDRA, CENTRO, 50, .4);
        EfectosPiedra.soltar(g, l, EfectosPiedra.MUSGO, CENTRO.add(0, .8, 0), 12, .3);
        EfectosPiedra.soltar(g, l, ParticleTypes.POOF, CENTRO, 8, .35);
    }

    private static void encajar(Golem g, int tick, int dura) { EfectosPiedra.chocar(g, .7F + .6F * tick / dura); } // cada vez mas agudo

    static int tick(float x, int dura) { return (int) Math.round(dura * (.5 - Math.sin(Math.asin(1 - 2 * x) / 3))); } // Pliegue va suavizado: esto lo deshace

    private EfectosMuro() {}
}
