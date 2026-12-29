package silbertinte.golem;

enum Montaje { // como pasa el muro de cerrado a abierto
    EROSION, ESTALLIDO, // al despertar: cada golem tiene el suyo
    BISAGRA; // al entrar y salir del reposo, como el bivalvo

    static Montaje de(Golem g) {
        return switch (g.estado()) {
            case LEVANTANDOSE, REPOSANDO -> BISAGRA;
            default -> (g.getUUID().getLeastSignificantBits() & 1) == 0 ? EROSION : ESTALLIDO; // igual en el servidor y en el cliente
        };
    }
}
