package silbertinte.golem;

enum Montaje { // como pasa el muro de cerrado a abierto
    EROSION, // al despertar y al apagarse
    BISAGRA; // al entrar y salir del reposo, como el bivalvo

    static Montaje de(Estado e) { return e == Estado.LEVANTANDOSE || e == Estado.REPOSANDO ? BISAGRA : EROSION; }
}
