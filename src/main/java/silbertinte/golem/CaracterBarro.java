package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;

final class CaracterBarro implements Caracter {
    private static final int SACUDIDA = 8; // cada cuanto suelta polvo

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> Tiempos.de(t).dura();
            case LEVANTANDOSE -> 8 + 2 * t.ordinal();
            case REPOSANDO, APAGANDOSE -> 10 + 3 * t.ordinal();
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int gestos() { return GestoBarro.values().length; }

    @Override public int duraGesto(int gesto) { return GestoBarro.values()[gesto].dura; }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        switch (e) {
            case DESPERTANDO -> new EfectosDespertar(g).tick(l, tick, Tiempos.de(g.tamano()));
            case LEVANTANDOSE -> {
                if (tick != 0) return;
                sonar(g, SonidosBarro.TINTA.get(), .7F, 1.1F);
                sonar(g, SonidosBarro.TAPA.get(), .8F, 1.1F);
            }
            case APAGANDOSE -> { if (tick == 0) sonar(g, SonidosBarro.TAPA.get(), 1, .7F); }
            case REPOSANDO -> {
                if (tick == 0) sonar(g, SonidosBarro.ARRASTRE.get(), .5F, .9F);
                if (tick == dura(e, g.tamano())) sonar(g, SonidosBarro.TAPA.get(), .5F, .8F);
            }
            default -> {}
        }
    }

    @Override public void notarGesto(Golem g, ServerLevel l, int gesto, int tick) {
        switch (GestoBarro.values()[gesto]) {
            case ASOMARSE -> { if (tick == 0) sonar(g, SonidosBarro.TAPA.get(), .35F, 1.3F); }
            case SACUDIRSE -> {
                if (tick == 0) sonar(g, SonidosBarro.ARRASTRE.get(), .5F, 1.2F);
                if (tick % SACUDIDA == SACUDIDA / 2) new EfectosDespertar(g).polvo(l);
            }
            case MIRARSE_LOS_PUNOS -> { if (tick == 0) sonar(g, SonidosBarro.ARRASTRE.get(), .3F, 1); }
        }
    }

    private static void sonar(Golem g, SoundEvent s, float volumen, float tono) { g.playSound(s, volumen, g.tamano().tono() * tono); }
}
