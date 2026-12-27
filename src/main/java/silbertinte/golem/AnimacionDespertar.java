package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionDespertar { // tiembla, se levanta, salta la tapa y asoma la tinta
    private static final float SALTO = 7, ASOMO = .9F;

    static void mover(GolemModelo m, GolemEstado s) {
        float t = s.despertar;
        if (t >= Despertar.DURA) return;
        float alzado = rebote(tramo(t, Despertar.LEVANTA, Despertar.ABRE)), fuera = rebote(tramo(t, Despertar.ABRE, Despertar.ABRE + 6));
        m.apagar(p -> 1 - (p.equals("dentro") || p.equals("tapa") ? fuera : alzado));
        temblar(m, t);
        destapar(m, t);
        m.torso.y += 1.2F * m.k * Mth.sin(Mth.PI * tramo(t, Despertar.CIERRA, Despertar.DURA)); // el golpe de la tapa al caer
    }

    private static void temblar(GolemModelo m, float t) {
        float fuerza = Mth.sin(Mth.PI * tramo(t, 0, Despertar.ABRE));
        m.torso.zRot += Mth.sin(t * 2.7F) * .035F * fuerza;
        m.cabeza.yRot += Mth.sin(t * 2.1F) * .05F * fuerza;
        m.pieza("tapa").zRot += Mth.sin(t * 3.3F) * .09F * fuerza;
    }

    private static void destapar(GolemModelo m, float t) {
        float vuelo = tramo(t, Despertar.ABRE, Despertar.CIERRA), alto = Mth.sin(Mth.PI * vuelo);
        m.pieza("tapa").y -= SALTO * m.k * alto;
        m.pieza("tapa").yRot += Mth.TWO_PI * suave(vuelo);
        m.pieza("dentro").y -= ASOMO * alto;
        m.brazos(-.7F * alto, -.7F * alto);
        m.brazoDer.zRot += .35F * alto;
        m.brazoIzq.zRot -= .35F * alto;
    }

    private static float tramo(float t, float de, float a) { return Mth.clamp((t - de) / (a - de), 0, 1); }

    private static float suave(float x) { return x * x * (3 - 2 * x); }

    private static float rebote(float x) { // se pasa un poco y vuelve
        float y = x - 1;
        return 1 + y * y * (2.2F * y + 1.2F);
    }

    private AnimacionDespertar() {}
}
