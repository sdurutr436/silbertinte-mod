package silbertinte.golem;

@FunctionalInterface
interface Montador { // lleva una figura de cerrada, 0, a abierta, 1
    void montar(GolemModelo m, Montaje como, float x);
}
