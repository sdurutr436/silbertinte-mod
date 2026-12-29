package silbertinte.golem;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

final class CaracterBivalvo implements Caracter {
    private static final int DESPERTAR = 64, ACCION = 14;
    private static final int RUEDA = 9, ABRE = 25, CAE = 34, ESCUPE = 38, COLOCA = 46; // en ticks, a la par que AnimacionDespertarBivalvo
    private static final int SALE = tick(GestoBivalvo.SALE), VUELVE = tick(GestoBivalvo.VUELVE), CHORRO = 9;
    private static final Vec3 AGUJERO = new Vec3(0.22, 0.46, -0.37); // mirando hacia +z
    private static final ParticleOptions PIEDRA = trozos(Blocks.STONE), MUSGO = trozos(Blocks.MOSS_BLOCK);

    private static int tick(float hecho) { return Math.round(GestoBivalvo.ESCUPIR_EL_TAPON.dura * hecho); }

    private static ParticleOptions trozos(Block b) { return new BlockParticleOption(ParticleTypes.BLOCK, b.defaultBlockState()); }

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
            case LEVANTANDOSE -> { if (tick == 0) rodar(g); }
            case REPOSANDO, APAGANDOSE -> {
                if (tick == 0) rodar(g);
                if (tick == dura(e, g.tamano()) * 2 / 3) chocar(g, .8F);
            }
            default -> {}
        }
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        switch (GestoBivalvo.values()[gesto]) {
            case BOSTEZAR -> { if (tick == GestoBivalvo.BOSTEZAR.dura * 4 / 5) chocar(g, 1.1F); }
            case ESCONDERSE -> { if (tick == GestoBivalvo.ESCONDERSE.dura / 6) chocar(g, 1.2F); }
            case ESCUPIR_EL_TAPON -> escupir(g, l, tick);
        }
    }

    private static void escupir(Golem g, ServerLevel l, int tick) {
        if (tick == SALE) {
            sonar(g, SoundEvents.LLAMA_SPIT, .7F, 1.1F);
            sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .8F, .8F);
        }
        if (tick >= SALE && tick < SALE + CHORRO) soltar(g, l, tinta(g), AGUJERO.add(0, .12 * (tick - SALE), 0), 5, .04);
        if (tick == VUELVE) {
            chocar(g, 1.5F);
            soltar(g, l, tinta(g), AGUJERO, 8, .12);
        }
    }

    private static ParticleOptions tinta(Golem g) { return new DustParticleOptions(g.element().color, 1); }

    private static void despertar(Golem g, ServerLevel l, int tick) {
        switch (tick) {
            case RUEDA -> rodar(g);
            case ABRE -> {
                sonar(g, SoundEvents.STONE_BREAK, .7F, .7F);
                soltar(g, l, MUSGO, new Vec3(0, .45, 0), 14, .15);
            }
            case CAE -> { // el que cae se deshace
                sonar(g, SoundEvents.STONE_BREAK, .6F, 1.5F);
                soltar(g, l, PIEDRA, new Vec3(0, .1, -.8), 12, .15);
            }
            case ESCUPE -> {
                sonar(g, SoundEvents.LLAMA_SPIT, .7F, .8F);
                soltar(g, l, PIEDRA, new Vec3(0, .45, .45), 6, .15);
            }
            case COLOCA -> sonar(g, SoundEvents.STONE_PLACE, .8F, 1.4F);
            default -> {}
        }
    }

    private static void rodar(Golem g) { sonar(g, SoundEvents.GRINDSTONE_USE, .25F, .8F); }

    private static void chocar(Golem g, float tono) { sonar(g, SoundEvents.STONE_PLACE, .7F, tono); }

    private static void sonar(Golem g, SoundEvent s, float volumen, float tono) { g.playSound(s, volumen, tono); }

    private static void soltar(Golem g, ServerLevel l, ParticleOptions que, Vec3 donde, int cuantas, double ancho) { // donde, mirando hacia +z
        if (g.isSilent()) return;
        Vec3 p = g.position().add(donde.yRot(-g.yBodyRot * Mth.DEG_TO_RAD));
        l.sendParticles(que, p.x, p.y, p.z, cuantas, ancho, ancho / 2, ancho, .05);
    }
}
