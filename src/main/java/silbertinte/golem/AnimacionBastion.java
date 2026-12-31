package silbertinte.golem;

final class AnimacionBastion extends AnimacionLosas {
    private final AnimacionGestosBastion gestos = new AnimacionGestosBastion(montador);

    AnimacionBastion() { super(new AnimacionMontarBastion(), Porte.BASTION); }

    @Override public void mover(GolemModelo m, GolemEstado s, Compas c) {
        super.mover(m, s, c);
        PiernasBastion.deslizar(m);
    }

    @Override public void gesto(GolemModelo m, int gesto, float hecho) { gestos.mover(m, GestoBastion.values()[gesto], hecho); }
}
