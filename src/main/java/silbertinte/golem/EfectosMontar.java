package silbertinte.golem;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

final class EfectosMontar { // lo que se oye y salta mientras las losas cambian de sitio, a la par que su Montador
    private static final ParticleOptions ARENILLA = new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.GRAVEL.defaultBlockState());
    private static final double MEDIO = .46; // del alto
    private static final int CADA = 6; // ticks entre rozaduras

    static void montar(Golem g, ServerLevel l, Turnos turnos, Montaje como, int tick, int dura) {
        if (tick < 0) return;
        switch (como) {
            case EROSION -> erosionar(g, l, tick, dura);
            case BISAGRA -> { if (tick == 0) EfectosPiedra.rodar(g); }
        }
        if (turnos.pesadas().stream().anyMatch(p -> tick == tick(turnos.de(p, como).llega(), dura))) encajar(g, tick, dura);
    }

    static void apilar(Golem g, Turnos turnos, Montaje como, int tick, int dura) { // al reves: cada losa llega al bloque cuando deja el cuerpo
        if (tick == 0) EfectosPiedra.rodar(g);
        if (turnos.pesadas().stream().anyMatch(p -> tick == dura - tick(turnos.de(p, como).sale(), dura))) encajar(g, tick, dura);
    }

    static void encerrar(Golem g, ServerLevel l, Turnos turnos, int tick, int dura) { // a la par que Encierro
        int entra = Math.round(dura * Encierro.ENTRA), sale = Math.round(dura * Encierro.SALE);
        apilar(g, turnos, Montaje.BISAGRA, tick, entra);
        montar(g, l, turnos, Montaje.BISAGRA, tick - sale, dura - sale);
    }

    private static void erosionar(Golem g, ServerLevel l, int tick, int dura) { // cae arenilla mientras rozan
        if (tick > tick(Orden.ABRE, dura)) return;
        EfectosPiedra.soltar(g, l, ARENILLA, new Vec3(0, g.getBbHeight() * MEDIO, 0), 3, Math.max(.35, g.getBbWidth() / 4));
        if (tick % CADA == 0) EfectosPiedra.sonar(g, SoundEvents.GRAVEL_BREAK, .35F, .6F);
    }

    private static void encajar(Golem g, int tick, int dura) { EfectosPiedra.chocar(g, .7F + .6F * tick / dura); } // cada vez mas agudo

    static int tick(float x, int dura) { return (int) Math.round(dura * (.5 - Math.sin(Math.asin(1 - 2 * x) / 3))); } // Pliegue va suavizado: esto lo deshace

    private EfectosMontar() {}
}
