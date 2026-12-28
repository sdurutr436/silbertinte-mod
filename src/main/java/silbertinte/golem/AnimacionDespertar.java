package silbertinte.golem;

import net.minecraft.util.Mth;

final class AnimacionDespertar { // tiembla, saca los pies, separa los brazos, salta la tapa y asoma la tinta
    private static final float SALTO = 10, ASOMO = .9F;

    static void mover(GolemModelo m, GolemEstado s) {
        Tiempos cuando = Tiempos.de(s.tamano);
        float t = s.despertar;
        if (t >= cuando.dura()) return;
        float pies = rebote(tramo(t, cuando.levanta(), cuando.pies())), brazos = rebote(tramo(t, cuando.brazos(), cuando.abre()));
        float fuera = rebote(tramo(t, cuando.abre(), cuando.abre() + 6));
        m.apagar(p -> 1 - switch (p) {
            case "dentro", "tapa" -> fuera;
            case "brazo_der", "brazo_izq", "antebrazo_der", "antebrazo_izq" -> brazos;
            default -> pies;
        });
        temblar(m, t, cuando);
        destapar(m, t, cuando);
        m.torso.y += 1.2F * m.k * Mth.sin(Mth.PI * tramo(t, cuando.cierra(), cuando.dura())); // el golpe de la tapa al caer
    }

    private static void temblar(GolemModelo m, float t, Tiempos cuando) {
        float fuerza = Mth.sin(Mth.PI * tramo(t, 0, cuando.abre()));
        m.torso.zRot += Mth.sin(t * 2.7F) * .035F * fuerza;
        m.cabeza.yRot += Mth.sin(t * 2.1F) * .05F * fuerza;
        m.pieza("tapa").zRot += Mth.sin(t * 3.3F) * .09F * fuerza;
    }

    private static void destapar(GolemModelo m, float t, Tiempos cuando) {
        float vuelo = tramo(t, cuando.abre(), cuando.cierra()), alto = Mth.sin(Mth.PI * vuelo);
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
