package silbertinte.golem;

enum Montaje { // como se levanta el muro; cada golem tiene el suyo
    EROSION, ESTALLIDO;

    static Montaje de(Golem g) { return values()[(int) (g.getUUID().getLeastSignificantBits() & 1)]; } // igual en el servidor y en el cliente
}
