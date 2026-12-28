package silbertinte.golem;

interface Fase { // lo que hace un estado, en el servidor
    Fase NINGUNA = new Fase() {};

    default void entrar(Golem g) {}

    default void tick(Golem g, int ticks) {}

    default void salir(Golem g) {}
}
