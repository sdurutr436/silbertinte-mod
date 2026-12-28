package silbertinte.golem;

final class FaseReposo implements Fase {
    @Override public void entrar(Golem g) { g.getNavigation().stop(); }
}
