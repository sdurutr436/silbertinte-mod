package silbertinte.golem;

import net.minecraft.world.entity.player.Player;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.Estudio;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

final class ArbeitGoal extends Goal {
    static final int BUSQUEDA = 40;
    private static final int APARTADO = 600;

    private final Golem g;
    private final Map<Object, Long> apartados = new HashMap<>();
    private Arbeit.@Nullable Ziel ziel;
    private long proxima;
    private int descanso, viaje, parado;
    private boolean segundo;

    ArbeitGoal(Golem g) {
        this.g = g;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override public boolean canUse() { return g.siegel() != null; }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override public void stop() {
        ziel = null;
        proxima = 0;
        segundo = false;
        apartados.clear();
        g.getNavigation().stop();
    }

    boolean apartado(Object clave) { return apartados.getOrDefault(clave, 0L) > g.level().getGameTime(); }

    void apartar(Object clave) { apartados.put(clave, g.level().getGameTime() + APARTADO); }

    @Override
    public void tick() {
        if (descanso > 0) {
            descanso--;
            return;
        }
        ServerLevel l = (ServerLevel) g.level();
        if (ziel == null) {
            long ahora = l.getGameTime();
            if (ahora < proxima) return;
            proxima = ahora + Math.round(BUSQUEDA * Math.min(1, g.kraft().espera()));
            apartados.values().removeIf(t -> t <= ahora);
            ziel = elegir(l);
            viaje = parado = 0;
            if (ziel == null) {
                g.maquina.avisar(Causa.SIN_TAREA);
                return;
            }
        }
        atenderPeligro(l);
        if (ziel.ente() != null && (!ziel.ente().isAlive() || ziel.ente().distanceToSqr(Vec3.atCenterOf(g.base())) > 4 * Rendimiento.radio(g) * Rendimiento.radio(g))) {
            ziel = null;
            return;
        }
        anunciar(ziel.arbeit().causa());
        if (!g.estado().ocupado()) return; // aun se esta levantando
        BlockPos p = ziel.destino();
        double dx = p.getX() + .5 - g.getX(), dz = p.getZ() + .5 - g.getZ(), dy = p.getY() - g.getY();
        if (dx * dx + dz * dz <= ziel.alcance() * ziel.alcance() && dy > -4 && dy < 5) {
            g.getNavigation().stop();
            g.getLookControl().setLookAt(Vec3.atCenterOf(ziel.ente() != null ? p : ziel.pos()));
            viaje = parado = 0;
            Arbeit a = ziel.arbeit();
            int pausa = a.pausa();
            if (!ziel.arbeit().handeln(g, l, ziel)) ziel = null;
            // el dueno aprende, pero poco a poco
            if (a != Arbeiten.DEPOSITAR && g.dueno() != null && g.getRandom().nextInt(5) == 0 && l.getPlayerByUUID(g.dueno()) instanceof Player p2)
                Estudio.practicar(p2, Kategorie.GOLEMS, 1);
            boolean encadena = g.kraft().repite() && !segundo && a != Arbeiten.DEPOSITAR; // 11 ticks: lo justo para que un segundo golpe haga dano
            segundo = encadena;
            if (encadena) proxima = 0;
            descanso = encadena ? 11 : Rendimiento.descanso(g, pausa);
            return;
        }
        if (viaje++ % 10 == 0) {
            // en uno ancho, el nodo del camino es su esquina
            int cerca = ziel.alcance() < 2 ? 0 : g.tamano() == Tamano.COLOSO ? 3 : g.coloso() ? 2 : 1, medio = cerca == 0 ? (int) g.getBbWidth() / 2 : 0;
            BlockPos meta = p.offset(-medio, 0, -medio);
            g.getNavigation().moveTo(g.getNavigation().createPath(meta, cerca), 1);
        }
        if (g.getNavigation().isDone()) {
            parado++;
            if (Hojarasca.aparta(g)) g.getMoveControl().setWantedPosition(p.getX() + .5, p.getY(), p.getZ() + .5, 1);
        }
        if (parado > 60 || viaje > 600) {
            apartar(ziel.clave());
            g.getNavigation().stop();
            ziel = null;
        }
    }

    void mirarYa() { proxima = 0; }

    private void anunciar(Causa c) { // del combate se sale antes de volver al trabajo
        if (g.estado() == Estado.COMBATIENDO && c != Causa.PELIGRO) g.maquina.avisar(Causa.SIN_TAREA);
        g.maquina.avisar(c);
    }

    private void atenderPeligro(ServerLevel l) { // deja lo que este haciendo
        Arbeit suyo = Arbeiten.de(g.siegel());
        if (suyo.causa() != Causa.PELIGRO || ziel.arbeit().causa() == Causa.PELIGRO || g.tickCount % BUSQUEDA != 0) return;
        Arbeit.Ziel enemigo = suyo.suchen(g, l);
        if (enemigo == null) return;
        ziel = enemigo;
        viaje = parado = 0;
    }

    private Arbeit.@Nullable Ziel elegir(ServerLevel l) {
        Arbeit a = Arbeiten.de(g.siegel());
        Arbeit.Ziel z = g.bolsa.llena() ? null : a.suchen(g, l);
        if (z == null && g.bolsa.tieneCarga()) z = Arbeiten.DEPOSITAR.suchen(g, l);
        if (z == null) z = Arbeiten.VOLVER.suchen(g, l);
        return z;
    }
}
