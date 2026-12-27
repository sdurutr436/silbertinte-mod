package silbertinte.wesen;

import net.minecraft.server.level.ServerLevel;

interface Acto { // lo que hace el Borrador en cada tick de un Akt
    void tick(Loescher b, ServerLevel l, int pasado);

    static Acto de(Loescher.Akt a) {
        return switch (a) {
            case NADA -> new Acecho();
            case SALIR -> new Salida();
            case GOLPE -> new Golpe();
            case TRAZO -> new Barrido();
            case BORRAR -> new Borrado();
            case ATURDIDO -> (b, l, pasado) -> { if (pasado % 4 == 0) b.hojas(l, 2); };
        };
    }
}
