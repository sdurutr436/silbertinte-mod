package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;

abstract class CaracterLosas implements Caracter { // los que se cierran como un bloque con el bivalvo encima
    protected final Turnos turnos;
    private final int despertar, plegar, accion; // en ticks

    CaracterLosas(Turnos turnos, int despertar, int plegar, int accion) {
        this.turnos = turnos;
        this.despertar = despertar;
        this.plegar = plegar;
        this.accion = accion;
    }

    @Override public int dura(Estado e, Tamano t) {
        return switch (e) {
            case DESPERTANDO -> despertar;
            case LEVANTANDOSE, REPOSANDO, APAGANDOSE -> plegar;
            default -> 0;
        };
    }

    @Override public boolean reposa() { return true; }

    @Override public int accion() { return accion; }

    @Override public int impacto() { return Math.round(accion * LLEGA); }

    @Override public void notar(Golem g, ServerLevel l, Estado e, int tick) {
        Montaje como = Montaje.de(e);
        switch (e) {
            case DESPERTANDO -> {
                if (tick == 2) EfectosPiedra.rodar(g);
                EfectosMontar.montar(g, l, turnos, como, tick, despertar);
            }
            case LEVANTANDOSE -> EfectosMontar.montar(g, l, turnos, como, tick, plegar);
            case REPOSANDO, APAGANDOSE -> EfectosMontar.apilar(g, turnos, como, tick, plegar);
            default -> {}
        }
    }
}
