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
