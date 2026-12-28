package silbertinte.golem;

record Tiempos(int levanta, int pies, int brazos, int abre) { // en ticks: empiezan los pies, acaban, empiezan los brazos y salta la tapa
    private static final int VUELO = 13, ASIENTO = 6;

    static Tiempos de(Tamano t) {
        return switch (t) {
            case DIMINUTO, PEQUENO -> new Tiempos(12, 27, 12, 27);
            case ANCHO -> new Tiempos(12, 26, 23, 40);
            case GRANDE -> new Tiempos(12, 30, 27, 46);
            case COLOSO -> new Tiempos(14, 44, 40, 72);
        };
    }

    boolean porPartes() { return brazos > levanta; }

    int cierra() { return abre + VUELO; }

    int dura() { return cierra() + ASIENTO; }
}
