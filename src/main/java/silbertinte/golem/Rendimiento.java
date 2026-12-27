package silbertinte.golem;

import net.minecraft.world.effect.MobEffects;
import silbertinte.Siegel;

final class Rendimiento { // cuanto abarca y descansa un golem segun su tamano, sus marcas y su ropa
    static int radio(Golem g) { return Math.round(g.tamano().radio * Math.max(1, g.kraft().alcance())); }

    static boolean breit(Golem g) { return g.kraft().radio() > 1; }

    static int golpes(Golem g) { return Math.max(1, Math.round(g.kraft().fuerza())) * (breit(g) ? 3 : 1); }

    static int menasPorGolpe(Golem g) { return g.tipo == Tipo.BARRENERO ? 3 : g.tipo == Tipo.MINERO || g.lleva(Tracht.GRUBENHELM) ? 2 : 1; }

    static int descanso(Golem g, int pausa) {
        int d = Math.round(pausa * g.kraft().espera());
        if (g.tipo == Tipo.MINERO && g.siegel() == Siegel.GRUBE) d = d * 2 / 3;
        return g.hasEffect(MobEffects.HASTE) ? d * 2 / 3 : d;
    }

    private Rendimiento() {}
}
