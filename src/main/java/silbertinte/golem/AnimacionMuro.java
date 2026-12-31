package silbertinte.golem;

final class AnimacionMuro extends AnimacionLosas {
    private final AnimacionGestosMuro gestos = new AnimacionGestosMuro(montador);

    AnimacionMuro() { super(new AnimacionMontarMuro(), Porte.MURO); }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { gestos.mover(m, GestoMuro.values()[gesto], hecho); }
}
