package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;

final class Gestos { // al azar y con pausas, mientras espera
    private static final int NINGUNO = -1, PAUSA = 60, DE_MAS = 100; // en ticks
    private static final byte CORTAR = 99, PRIMERO = 100; // avisos al cliente

    private final Golem golem;
    private int actual = NINGUNO, ultimo = NINGUNO, ticks, pausa;

    Gestos(Golem golem) {
        this.golem = golem;
        preparar(); // al cargar varios, que no empiecen a la vez
    }

    int actual() { return actual; }

    float hecho(float parcial) { return Math.min(1, (ticks + parcial) / golem.caracter().duraGesto(actual)); } // de 0 a 1

    void preparar() { pausa = PAUSA + golem.getRandom().nextInt(DE_MAS); }

    void tick() {
        if (actual != NINGUNO) {
            golem.caracter().notarGesto(golem, (ServerLevel) golem.level(), actual, ticks);
            avanzar();
            if (actual == NINGUNO) preparar();
        } else if (--pausa <= 0 && golem.caracter().gestos() > 0) {
            empezar(elegir(golem.caracter().gestos(), ultimo, golem.getRandom()));
            golem.level().broadcastEntityEvent(golem, (byte) (PRIMERO + actual));
        }
    }

    void avanzar() {
        if (actual != NINGUNO && ++ticks >= golem.caracter().duraGesto(actual)) actual = NINGUNO;
    }

    void cortar() {
        if (actual == NINGUNO) return;
        actual = NINGUNO;
        preparar();
        golem.level().broadcastEntityEvent(golem, CORTAR);
    }

    boolean recibir(byte aviso) { // en el cliente; devuelve si era para aqui
        if (aviso == CORTAR) actual = NINGUNO;
        else if (aviso >= PRIMERO && aviso < PRIMERO + golem.caracter().gestos()) empezar(aviso - PRIMERO);
        else return false;
        return true;
    }

    private void empezar(int gesto) {
        actual = ultimo = gesto;
        ticks = 0;
    }

    static int elegir(int cuantos, int ultimo, RandomSource azar) { // nunca el mismo dos veces seguidas
        if (ultimo == NINGUNO || cuantos == 1) return azar.nextInt(cuantos);
        int i = azar.nextInt(cuantos - 1);
        return i < ultimo ? i : i + 1;
    }
}
