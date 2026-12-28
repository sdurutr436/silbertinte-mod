package silbertinte.golem;

import net.minecraft.util.Mth;

final class Pliegue { // cuanto esta cerrado, de 0 a 1; solo para dibujar
    private float antes, ahora;
    private boolean visto;

    void tick(boolean plegado, int dura) {
        float meta = plegado ? 1 : 0;
        antes = ahora;
        ahora = !visto || dura <= 0 ? meta : Mth.approach(ahora, meta, 1F / dura);
        if (!visto) antes = ahora;
        visto = true;
    }

    float en(float parcial, boolean plegado) { return visto ? Mth.smoothstep(Mth.lerp(parcial, antes, ahora)) : plegado ? 1 : 0; }
}
