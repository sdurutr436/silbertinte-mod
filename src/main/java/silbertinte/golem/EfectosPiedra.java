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

final class EfectosPiedra { // ruidos y polvo de los de losa
    static final ParticleOptions PIEDRA = trozos(Blocks.STONE), MUSGO = trozos(Blocks.MOSS_BLOCK);
    private static final int CHORRO = 9; // en ticks

    static void rodar(Golem g) { sonar(g, SoundEvents.GRINDSTONE_USE, .25F, .8F); }

    static void chocar(Golem g, float tono) { sonar(g, SoundEvents.STONE_PLACE, .7F, tono); }

    static void sonar(Golem g, SoundEvent s, float volumen, float tono) { g.playSound(s, volumen, tono); }

    static void soltar(Golem g, ServerLevel l, ParticleOptions que, Vec3 donde, int cuantas, double ancho) { // donde, mirando hacia +z
        if (g.isSilent()) return;
        Vec3 p = g.position().add(donde.yRot(-g.yBodyRot * Mth.DEG_TO_RAD));
        l.sendParticles(que, p.x, p.y, p.z, cuantas, ancho, ancho / 2, ancho, .05);
    }

    static void escupir(Golem g, ServerLevel l, int tick, int dura, Vec3 agujero) { // a la par que Concha.escupir
        int sale = Math.round(dura * Concha.SALE), vuelve = Math.round(dura * Concha.VUELVE);
        if (tick == sale) {
            sonar(g, SoundEvents.LLAMA_SPIT, .7F, 1.1F);
            sonar(g, SoundEvents.SLIME_SQUISH_SMALL, .8F, .8F);
        }
        if (tick >= sale && tick < sale + CHORRO) soltar(g, l, tinta(g), agujero.add(0, .12 * (tick - sale), 0), 5, .04);
        if (tick == vuelve) {
            chocar(g, 1.5F);
            soltar(g, l, tinta(g), agujero, 8, .12);
        }
    }

    private static ParticleOptions tinta(Golem g) { return new DustParticleOptions(g.element().color, 1); }

    private static ParticleOptions trozos(Block b) { return new BlockParticleOption(ParticleTypes.BLOCK, b.defaultBlockState()); }

    private EfectosPiedra() {}
}
