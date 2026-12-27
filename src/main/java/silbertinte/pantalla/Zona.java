package silbertinte.pantalla;

public record Zona(int x, int y, int ancho, int alto) {
    public int medio() { return x + ancho / 2; }

    public int derecha() { return x + ancho; }

    public int abajo() { return y + alto; }

    public boolean contiene(double px, double py) { return px >= x && px < derecha() && py >= y && py < abajo(); }
}
