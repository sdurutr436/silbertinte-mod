package silbertinte.golem;

final class FaseEspera implements Fase { // hace gestos, y al rato se cansa
    static final int ANTES_DE_REPOSAR = 600; // en ticks: medio minuto

    @Override public void entrar(Golem g) { g.gestos.preparar(); }

    @Override public void tick(Golem g, int ticks) {
        g.gestos.tick();
        if (ticks >= ANTES_DE_REPOSAR && g.caracter().reposa()) g.maquina.avisar(Causa.ESPERA_AGOTADA);
    }

    @Override public void salir(Golem g) { g.gestos.cortar(); }
}
