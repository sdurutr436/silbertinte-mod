package silbertinte.golem;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class Savia { // lo que hace la savia al despertar, sea cual sea la planta. Los tiempos, de 0 a 1
    private static final float ALZADOS = 2.1F;

    static void charco(GolemModelo m, float azul, float cuaja) { // se vuelve azul desde el centro y lo absorbe
        extender(m.pieza("charco"), 1 - cuaja);
        extender(m.pieza("charco_vivo"), azul * (1 - cuaja));
    }

    static void subir(GolemModelo m, float sube, float cuaja) { inflar(m.pieza("yema"), cuaja < 1 ? rebote(sube) : 0); }

    static void cuajar(GolemModelo m, ModelPart bola, float cuaja, float abre, float calma) {
        inflar(bola, cuaja > 0 ? .4F + .6F * rebote(cuaja) : 0);
        m.torso.zRot += .06F * Mth.sin(cuaja * 30) * Mth.sin(Mth.PI * cuaja);
        m.pieza("esfuerzo").visible = abre <= 0;
        m.pieza("ojos").visible = abre > 0;
        m.pieza("ojos").yScale = abre + Mth.sin(Mth.PI * calma); // de par en par, y se calman
    }

    static void brazos(GolemModelo m, float salen, float bajan) {
        float arriba = ALZADOS * (1 - Mth.smoothstep(bajan));
        inflar(m.brazoDer, salen);
        inflar(m.brazoIzq, salen);
        m.brazoDer.xRot -= arriba;
        m.brazoIzq.xRot -= arriba;
    }

    static float derretir(GolemModelo m, float x) { // devuelve cuanto ha caido
        float cae = Mth.smoothstep(tramo(x, .04F, .4F));
        m.pieza("ojos").yScale = 1 - .8F * tramo(x, 0, .2F);
        return cae;
    }

    static float derretir(GolemModelo m, ModelPart bola, float x) { // devuelve cuanto ha caido
        float cae = Mth.smoothstep(tramo(x, .04F, .6F)), brazos = 1 - tramo(x, .1F, .4F);
        bola.yScale = Mth.lerp(cae, 1, .04F);
        bola.xScale = bola.zScale = 1 + .3F * Mth.sin(cae * 2.2F);
        bola.visible = cae < 1;
        m.pieza("ojos").yScale = 1 - .8F * tramo(x, 0, .25F);
        inflar(m.brazoDer, brazos);
        inflar(m.brazoIzq, brazos);
        extender(m.pieza("charco"), 1.15F * tramo(x, .25F, .6F));
        return cae;
    }

    static void desvanecer(GolemModelo m, float x) { inflar(m.torso, 1 - Mth.smoothstep(tramo(x, .8F, 1))); }

    static void inflar(ModelPart p, float tamano) {
        extender(p, tamano);
        p.yScale = tamano;
    }

    static float tramo(float x, float de, float a) { return Mth.clamp((x - de) / (a - de), 0, 1); }

    static float rebote(float x) { // se pasa un poco y vuelve
        float y = x - 1;
        return 1 + y * y * (2.2F * y + 1.2F);
    }

    private static void extender(ModelPart p, float ancho) {
        p.visible = ancho > 0;
        p.xScale = p.zScale = ancho;
    }

    private Savia() {}
}
