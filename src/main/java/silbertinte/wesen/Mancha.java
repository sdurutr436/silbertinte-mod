package silbertinte.wesen;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.wesen.Loescher.Akt;

final class Mancha { // la tinta que lleva encima y cuanto dano deja pasar
    private static final int DURA = 200, ECO = 25;
    private final Loescher b;
    private @Nullable Element ultima;
    private int queda;

    Mancha(Loescher b) { this.b = b; }

    void recibir(ServerLevel l, Element e) {
        if (e != ultima) tenir(l, e);
        else if (queda <= DURA - ECO) limpiar(l); // repetir tinta la borra, salvo el eco del mismo hechizo
    }

    private void tenir(ServerLevel l, Element e) {
        ultima = e;
        queda = DURA;
        b.mostrar(e);
        l.sendParticles(new DustParticleOptions(e.color, 2), b.getX(), b.getY() + 2, b.getZ(), 30, .6, .9, .6, 0);
        b.playSound(SoundEvents.SLIME_SQUISH, 1.5F, .8F);
        if (b.akt() == Akt.BORRAR) {
            b.poner(Akt.ATURDIDO);
            b.playSound(SoundEvents.SHIELD_BREAK.value(), 2, .7F);
        }
    }

    private void limpiar(ServerLevel l) {
        queda = 0;
        b.mostrar(null);
        l.sendParticles(ParticleTypes.WHITE_ASH, b.getX(), b.getY() + 2, b.getZ(), 40, .6, 1, .6, 0);
        b.playSound(SoundEvents.BRUSH_GENERIC, 1.5F, .7F);
    }

    void tick() {
        if (queda > 0 && --queda == 0) b.mostrar(null);
    }

    void secar(int n) { queda -= n; } // solo para las pruebas

    boolean fresca() { return queda > 0; }

    float dano(DamageSource s) { // en blanco, un cuarto; con sellos, el triple
        return queda == 0 ? .25F : s.is(DamageTypes.INDIRECT_MAGIC) || s.is(DamageTypes.MAGIC) ? 3 : 1;
    }

    void escribir(ValueOutput out) { out.storeNullable("Ultima", Element.CODEC, ultima); }

    void leer(ValueInput in) { ultima = in.read("Ultima", Element.CODEC).orElse(null); }
}
