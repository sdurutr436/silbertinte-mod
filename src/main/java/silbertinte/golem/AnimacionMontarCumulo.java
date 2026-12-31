package silbertinte.golem;

final class AnimacionMontarCumulo implements Montador {
    private final Cumulo cumulo;

    AnimacionMontarCumulo(Cumulo cumulo) { this.cumulo = cumulo; }

    @Override public void montar(GolemModelo m, Montaje como, float x) {
        m.apagar(p -> 1 - cumulo.turnos.de(p, como).puesta(x));
        cumulo.recorridos.forEach((p, r) -> rodear(m, p, r, cumulo.turnos.viaje(p, como, x)));
        if (como == Montaje.EROSION) Erosion.rozar(m, cumulo.turnos, cumulo.turnos.pesadas(), x);
    }

    private static void rodear(GolemModelo m, String pieza, Recorrido r, float viaje) { // para no atravesar a las demas
        m.pieza(pieza).x += r.x() * viaje;
        m.pieza(pieza).y += r.y() * viaje;
        m.pieza(pieza).z += r.z() * viaje;
    }
}
