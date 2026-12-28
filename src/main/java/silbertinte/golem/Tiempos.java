package silbertinte.golem;

record Tiempos(int levanta, int pies, int brazos, int fuera, int abre) { // en ticks: de levanta a pies se alza, de brazos a fuera los saca, y salta la tapa
    private static final int BOTE = 6, VUELO = 13, ASIENTO = 6;

    static Tiempos de(Tamano t) {
        return switch (t) {
            case DIMINUTO, PEQUENO -> new Tiempos(12, 27, 12, 27, 27);
            case ANCHO -> new Tiempos(10, 13, 25, 28, 38);
            case GRANDE -> new Tiempos(12, 15, 28, 31, 42);
            case COLOSO -> new Tiempos(16, 20, 35, 39, 52);
        };
    }

    boolean porPartes() { return brazos > levanta; }

    int pisa() { return pies + BOTE; } // cae del salto

    int cierra() { return abre + VUELO; }

    int dura() { return cierra() + ASIENTO; }
}
