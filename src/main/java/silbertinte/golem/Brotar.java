package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class Brotar { // de planta en un charco (0) a bola de savia (1); al reves, se recoge
    private static final float VUELTAS = 2, HOJA_X = 1.6F, HOJA_Y = -.8F, ALZADOS = 2.1F;

    static void mover(GolemModelo m, float x) {
        float cuaja = tramo(x, .35F, .7F), abre = tramo(x, .76F, .84F);
        charco(m, x, cuaja);
        planta(m, x, cuaja);
        cuerpo(m, x, cuaja, abre);
        brazos(m, x);
        hoja(m, x, cuaja);
    }

    private static void charco(GolemModelo m, float x, float cuaja) { // se vuelve azul desde el centro y lo absorbe
        float queda = 1 - cuaja;
        extender(m.pieza("charco"), queda);
        extender(m.pieza("charco_vivo"), tramo(x, 0, .15F) * queda);
    }

    private static void planta(GolemModelo m, float x, float cuaja) {
        ModelPart savia = m.pieza("savia_tallo");
        m.pieza("planta").visible = cuaja < 1;
        savia.yScale = tramo(x, .08F, .35F);
        savia.visible = savia.yScale > 0 && cuaja < 1;
        inflar(m.pieza("yema"), cuaja < 1 ? rebote(tramo(x, .12F, .35F)) : 0);
        float cae = tramo(x, .35F, .48F);
        for (int lado : new int[] {-1, 1}) { // las hojas de los lados caen y pasan a ser los brazos
            ModelPart h = m.pieza(lado < 0 ? "hojita_der" : "hojita_izq");
            h.zRot += lado * .6F * cae;
            inflar(h, 1 - cae);
        }
    }

    private static void cuerpo(GolemModelo m, float x, float cuaja, float abre) {
        inflar(m.cabeza, cuaja > 0 ? .4F + .6F * rebote(cuaja) : 0);
        m.torso.zRot += .06F * Mth.sin(x * 90) * Mth.sin(Mth.PI * cuaja);
        m.pieza("esfuerzo").visible = abre <= 0;
        m.pieza("ojos").visible = abre > 0;
        m.pieza("ojos").yScale = abre + Mth.sin(Mth.PI * tramo(x, .8F, 1)); // de par en par, y se calman
    }

    private static void brazos(GolemModelo m, float x) {
        float salen = tramo(x, .4F, .52F), arriba = ALZADOS * (1 - Mth.smoothstep(tramo(x, .55F, .78F)));
        inflar(m.brazoDer, salen);
        inflar(m.brazoIzq, salen);
        m.brazoDer.xRot -= arriba;
        m.brazoIzq.xRot -= arriba;
    }

    private static void hoja(GolemModelo m, float x, float cuaja) { // la misma de principio a fin
        ModelPart hoja = m.pieza("hoja");
        hoja.x += HOJA_X * (1 - cuaja);
        hoja.y += HOJA_Y * (1 - cuaja);
        hoja.yRot += Mth.TWO_PI * VUELTAS * Mth.smoothstep(tramo(x, .35F, .85F));
    }

    private static void extender(ModelPart p, float ancho) {
        p.visible = ancho > 0;
        p.xScale = p.zScale = ancho;
    }

    private static void inflar(ModelPart p, float tamano) {
        extender(p, tamano);
        p.yScale = tamano;
    }

    private static float tramo(float x, float de, float a) { return Mth.clamp((x - de) / (a - de), 0, 1); }

    private static float rebote(float x) { // se pasa un poco y vuelve
        float y = x - 1;
        return 1 + y * y * (2.2F * y + 1.2F);
    }

    private Brotar() {}
}
