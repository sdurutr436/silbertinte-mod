package silbertinte.golem;

final class FaseDePaso implements Fase { // dura lo que diga el material y se acaba sola
    @Override public void entrar(Golem g) { tick(g, 0); }

    @Override public void tick(Golem g, int ticks) {
        if (ticks >= g.caracter().dura(g.estado(), g.tamano())) g.maquina.avisar(Causa.TERMINA);
    }
}
