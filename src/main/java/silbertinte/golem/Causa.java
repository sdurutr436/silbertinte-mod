package silbertinte.golem;

enum Causa { // por que cambia de estado un golem
    ENCENDER, APAGAR, // a mano, con el sello
    PELIGRO, TRABAJO, SIN_TAREA, // lo que encuentra al buscar
    GOLPE, // le han hecho dano
    ESPERA_AGOTADA, TERMINA // se acaba el tiempo de esperar, o el de un estado de paso
}
