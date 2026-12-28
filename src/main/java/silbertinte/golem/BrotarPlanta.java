package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

record BrotarPlanta(float hojaX, float hojaY) implements Brotar { // la savia sube por el tallo; donde tiene la hoja la planta
    private static final float VUELTAS = 2;

    @Override public void mover(GolemModelo m, float x) {
        float cuaja = tramo(x, .35F, .7F);
        Savia.charco(m, tramo(x, 0, .15F), cuaja);
        Savia.subir(m, tramo(x, .12F, .35F), cuaja);
        planta(m, x, cuaja);
        Savia.cuajar(m, m.cabeza, cuaja, tramo(x, .76F, .84F), tramo(x, .8F, 1));
        Savia.brazos(m, tramo(x, .4F, .52F), tramo(x, .55F, .78F));
        hoja(m, x, cuaja);
    }

    @Override public void morir(GolemModelo m, float x) {
        mover(m, 1);
        float cae = Savia.derretir(m, m.cabeza, x), mustia = Mth.smoothstep(tramo(x, .55F, .8F));
        ModelPart hoja = m.pieza("hoja"), planta = m.pieza("planta");
        planta.visible = true; // estaba debajo desde el principio
        planta.zRot += .25F * mustia;
        for (String h : new String[] {"hojita_der", "hojita_izq"}) Savia.inflar(m.pieza(h), cae);
        hoja.x += hojaX * cae + 3 * mustia;
        hoja.y += hojaY * cae + mustia;
        hoja.zRot += .7F * mustia;
        Savia.desvanecer(m, x);
    }

    private static void planta(GolemModelo m, float x, float cuaja) {
        ModelPart savia = m.pieza("savia_tallo");
        m.pieza("planta").visible = cuaja < 1;
        savia.yScale = tramo(x, .08F, .35F);
        savia.visible = savia.yScale > 0 && cuaja < 1;
        float cae = tramo(x, .35F, .48F);
        for (int lado : new int[] {-1, 1}) { // las hojas de los lados caen y pasan a ser los brazos
            ModelPart h = m.pieza(lado < 0 ? "hojita_der" : "hojita_izq");
            h.zRot += lado * .6F * cae;
            Savia.inflar(h, 1 - cae);
        }
    }

    private void hoja(GolemModelo m, float x, float cuaja) { // la misma de principio a fin
        ModelPart hoja = m.pieza("hoja");
        hoja.x += hojaX * (1 - cuaja);
        hoja.y += hojaY * (1 - cuaja);
        hoja.yRot += Mth.TWO_PI * VUELTAS * Mth.smoothstep(tramo(x, .35F, .85F));
    }
}
