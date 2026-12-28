package silbertinte.golem;

final class Maquina { // decide el servidor; el cliente recibe el estado y lleva la cuenta para dibujarlo
    private final Golem golem;
    private Estado estado = Estado.APAGADO;
    private int ticks;

    Maquina(Golem golem) { this.golem = golem; }

    Estado estado() { return estado; }

    int ticks() { return ticks; } // los que lleva en este estado

    boolean avisar(Causa c) { // devuelve si ha cambiado
        Estado nuevo = Transiciones.tras(estado, c);
        if (nuevo == null) return false;
        estado.fase.salir(golem);
        poner(nuevo);
        golem.publicar(nuevo);
        nuevo.fase.entrar(golem);
        return true;
    }

    void poner(Estado nuevo) { // sin causa: al cargar, o el que llega del servidor
        if (estado == nuevo) return;
        estado = nuevo;
        ticks = 0;
    }

    void contar() { ticks++; }

    void tick() {
        contar();
        estado.fase.tick(golem, ticks);
    }
}
