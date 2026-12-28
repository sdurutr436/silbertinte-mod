package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class BrotarTocon implements Brotar { // la savia levanta el tocon, le da la vuelta y se lo pone de casco
    static final float ENCAJA = .78F;
    private static final float SUELO = 13.5F, ENCIMA = -7, SALTO = 7, GOLPE = .16F; // alturas del tocon respecto a ser casco

    @Override public void mover(GolemModelo m, float x) {
        float cuaja = tramo(x, .28F, .52F), vuelta = Mth.smoothstep(tramo(x, .54F, .72F)), alto = altura(x);
        Savia.charco(m, tramo(x, 0, .15F), cuaja);
        Savia.subir(m, tramo(x, .1F, .32F), cuaja);
        Savia.cuajar(m, m.pieza("bola"), cuaja, tramo(x, .82F, .88F), tramo(x, .86F, 1));
        Savia.brazos(m, tramo(x, .36F, .46F), tramo(x, .74F, .86F));
        tocon(m.pieza("tocon"), alto, vuelta);
        hoja(m.pieza("hoja"), x, alto);
        AnimacionBrote.estirar(m, -GOLPE * Mth.sin(Mth.PI * tramo(x, ENCAJA, .9F)));
    }

    @Override public void morir(GolemModelo m, float x) { // el casco baja con la bola y se queda en el suelo, boca abajo
        mover(m, 1);
        float cae = Savia.derretir(m, m.pieza("bola"), x), mustia = Mth.smoothstep(tramo(x, .55F, .8F));
        ModelPart t = m.pieza("tocon"), h = m.pieza("hoja");
        t.y += SUELO * cae;
        t.zRot += .12F * Mth.sin(Mth.PI * 3 * cae) * (1 - cae);
        h.y += SUELO * cae;
        h.zRot += .9F * mustia;
        Savia.desvanecer(m, x);
    }

    private static float altura(float x) { // lo sube la savia, salta al girar y cae encajado
        float subido = Mth.lerp(Mth.smoothstep(tramo(x, .12F, .5F)), SUELO, ENCIMA), cae = tramo(x, .66F, ENCAJA);
        return Mth.lerp(cae * cae, subido, 0) - SALTO * Mth.sin(Mth.PI * tramo(x, .52F, .74F));
    }

    private static void tocon(ModelPart t, float alto, float vuelta) {
        t.y += alto;
        t.zRot -= Mth.PI * (1 - vuelta);
        t.xRot *= vuelta;
    }

    private static void hoja(ModelPart h, float x, float alto) { // se esconde mientras gira y vuelve a brotar arriba
        boolean dePie = x < .6F;
        if (dePie) h.y += alto;
        Savia.inflar(h, dePie ? 1 - tramo(x, .48F, .54F) : Savia.rebote(tramo(x, .84F, .96F)));
        h.visible = h.yScale > .01F;
    }
}
