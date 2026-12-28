package silbertinte.golem;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaEstado {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);
    private static final int HOLGURA = 5;

    private static Golem golem(GameTestHelper h, Tipo t, Siegel s, Estado e) {
        Golem g = h.spawn(Golems.entidad(t), SITIO);
        g.instalar(s, Element.ERDE);
        g.maquina.poner(e);
        return g;
    }

    private static Husk enemigo(GameTestHelper h, int x) {
        Husk m = h.spawn(EntityTypes.HUSK, new BlockPos(x, 4, 12));
        m.setNoAi(true);
        return m;
    }

    private static int respuesta(Golem g) { return ArbeitGoal.BUSQUEDA + g.caracter().dura(Estado.LEVANTANDOSE, g.tamano()) + HOLGURA; } // lo de siempre y el despertar corto

    private static Golem recargar(GameTestHelper h, Golem g, boolean conEstado) {
        var registros = h.getLevel().registryAccess();
        TagValueOutput salida = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registros);
        g.saveWithoutId(salida);
        CompoundTag datos = salida.buildResult();
        if (!conEstado) datos.remove("Estado");
        Golem copia = Golems.entidad(g.tipo).create(h.getLevel(), EntitySpawnReason.LOAD);
        copia.load(TagValueInput.create(ProblemReporter.DISCARDING, registros, datos));
        return copia;
    }

    private static void salidas(GameTestHelper h, Estado de, Object... causaYDestino) {
        Set<Causa> vistas = EnumSet.noneOf(Causa.class);
        for (int i = 0; i < causaYDestino.length; i += 2) {
            Causa c = (Causa) causaYDestino[i];
            vistas.add(c);
            h.assertTrue(Transiciones.tras(de, c) == causaYDestino[i + 1], de + " con " + c);
        }
        for (Causa c : Causa.values()) h.assertTrue(vistas.contains(c) || Transiciones.tras(de, c) == null, de + " no cambia con " + c);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void tabla(GameTestHelper h) {
        salidas(h, Estado.APAGADO, Causa.ENCENDER, Estado.DESPERTANDO);
        salidas(h, Estado.DESPERTANDO, Causa.TERMINA, Estado.ESPERANDO, Causa.APAGAR, Estado.APAGANDOSE);
        salidas(h, Estado.LEVANTANDOSE, Causa.TERMINA, Estado.ESPERANDO, Causa.APAGAR, Estado.APAGANDOSE);
        salidas(h, Estado.ESPERANDO, Causa.PELIGRO, Estado.COMBATIENDO, Causa.TRABAJO, Estado.TRABAJANDO, Causa.ESPERA_AGOTADA, Estado.REPOSANDO, Causa.APAGAR, Estado.APAGANDOSE);
        salidas(h, Estado.TRABAJANDO, Causa.PELIGRO, Estado.COMBATIENDO, Causa.SIN_TAREA, Estado.ESPERANDO, Causa.APAGAR, Estado.APAGANDOSE);
        salidas(h, Estado.COMBATIENDO, Causa.SIN_TAREA, Estado.ESPERANDO, Causa.APAGAR, Estado.APAGANDOSE);
        salidas(h, Estado.REPOSANDO, Causa.PELIGRO, Estado.LEVANTANDOSE, Causa.TRABAJO, Estado.LEVANTANDOSE, Causa.GOLPE, Estado.LEVANTANDOSE,
            Causa.ENCENDER, Estado.LEVANTANDOSE, Causa.APAGAR, Estado.APAGADO);
        salidas(h, Estado.APAGANDOSE, Causa.TERMINA, Estado.APAGADO, Causa.ENCENDER, Estado.DESPERTANDO);
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void guardarYCargar(GameTestHelper h) {
        for (Tipo t : Tipo.values())
            for (Estado e : Estado.values()) {
                Golem g = golem(h, t, Siegel.WACHT, e);
                boolean apagado = e == Estado.APAGADO || e == Estado.APAGANDOSE;
                if (apagado) g.apagar();
                Estado toca = apagado ? Estado.APAGADO : e == Estado.REPOSANDO && g.caracter().reposa() ? Estado.REPOSANDO : Estado.ESPERANDO;
                h.assertTrue(recargar(h, g, true).estado() == toca, t + " guardado en " + e);
                h.assertTrue(recargar(h, g, false).estado() == (apagado ? Estado.APAGADO : Estado.ESPERANDO), t + " de un mundo anterior, en " + e);
                g.discard();
            }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 800)
    public static void esperaReposaYSeLevanta(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, Siegel.WACHT, Estado.ESPERANDO);
        h.runAfterDelay(FaseEspera.ANTES_DE_REPOSAR - HOLGURA, () -> h.assertTrue(g.estado() == Estado.ESPERANDO, "aun espera: " + g.estado()));
        h.runAfterDelay(FaseEspera.ANTES_DE_REPOSAR + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.REPOSANDO && g.siegel() == Siegel.WACHT, "reposa, con su sello: " + g.estado());
            Husk m = enemigo(h, 15);
            h.runAfterDelay(respuesta(g), () -> {
                h.assertTrue(g.estado() == Estado.COMBATIENDO, "sale a por el: " + g.estado());
                h.succeedWhen(() -> h.assertTrue(m.getHealth() < m.getMaxHealth(), "y le pega"));
            });
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void reposandoVuelveAlTrabajo(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, Siegel.TRAEGER, Estado.REPOSANDO);
        h.spawnItem(Items.WHEAT, new Vec3(21.5, 4, 12.5)); // lejos, para verlo en camino
        h.runAfterDelay(respuesta(g), () -> {
            h.assertTrue(g.estado() == Estado.TRABAJANDO, "ya trabaja: " + g.estado());
            h.succeedWhen(() -> h.assertTrue(g.bolsa.cosas().countItem(Items.WHEAT) == 1, "y lo recoge"));
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 100)
    public static void unGolpeLoLevanta(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, Siegel.ERNTE, Estado.REPOSANDO);
        g.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1);
        h.assertTrue(g.estado() == Estado.LEVANTANDOSE, "se levanta: " + g.estado());
        h.runAfterDelay(g.caracter().dura(Estado.LEVANTANDOSE, g.tamano()) + HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.ESPERANDO, "y espera: " + g.estado());
            h.succeed();
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 200)
    public static void elPeligroVaAntes(GameTestHelper h) {
        Golem g = golem(h, Tipo.LEHMLING, Siegel.WACHT, Estado.ESPERANDO);
        g.snapTo(g.getX() + 14, g.getY(), g.getZ());
        h.runAfterDelay(HOLGURA, () -> {
            h.assertTrue(g.estado() == Estado.TRABAJANDO, "vuelve a su sitio: " + g.estado());
            enemigo(h, 13);
            h.runAfterDelay(ArbeitGoal.BUSQUEDA + HOLGURA, () -> {
                h.assertTrue(g.estado() == Estado.COMBATIENDO, "lo deja por el enemigo: " + g.estado());
                h.assertTrue(!g.maquina.avisar(Causa.TRABAJO), "y el trabajo no lo saca del combate");
                h.succeed();
            });
        });
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 100)
    public static void apagarDesdeCualquiera(GameTestHelper h) {
        for (Estado e : Estado.values()) {
            if (e == Estado.APAGADO || e == Estado.APAGANDOSE) continue;
            Golem g = golem(h, Tipo.LEHMLING, Siegel.WACHT, e);
            g.apagar();
            h.assertTrue(g.estado().plegado && g.estado().inmovil && g.siegel() == null, "apagado desde " + e);
            h.runAfterDelay(g.caracter().dura(Estado.APAGANDOSE, g.tamano()) + HOLGURA, () -> h.assertTrue(g.estado() == Estado.APAGADO, "del todo, desde " + e));
        }
        h.runAfterDelay(60, h::succeed);
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 700)
    public static void losDemasComoSiempre(GameTestHelper h) {
        for (Tipo t : Tipo.values()) {
            Golem g = golem(h, t, Siegel.WACHT, Estado.APAGADO);
            if (g.caracter().reposa()) {
                g.discard();
                continue;
            }
            g.apagar();
            g.instalar(Siegel.WACHT, Element.ERDE);
            h.assertTrue(g.estado() == Estado.ESPERANDO && !g.isImmobile(), "se enciende al momento: " + t);
            h.runAfterDelay(FaseEspera.ANTES_DE_REPOSAR + HOLGURA, () -> {
                h.assertTrue(g.estado() != Estado.REPOSANDO && g.gestos.actual() < 0, "ni reposa ni gesticula: " + t);
                g.apagar();
                h.assertTrue(g.estado() == Estado.APAGADO, "se apaga al momento: " + t);
            });
        }
        h.runAfterDelay(FaseEspera.ANTES_DE_REPOSAR + 2 * HOLGURA, h::succeed);
    }

    @GameTest(structure = "silbertinte:golem_llano", maxTicks = 400)
    public static void gestosVariadosQueSeCortan(GameTestHelper h) {
        RandomSource azar = RandomSource.create(3);
        Set<Integer> vistos = new HashSet<>();
        for (int i = 0, ultimo = -1; i < 200; i++) {
            int g = Gestos.elegir(3, ultimo, azar);
            h.assertTrue(g != ultimo && g >= 0 && g < 3, "sin repetir: " + g);
            vistos.add(ultimo = g);
        }
        h.assertTrue(vistos.size() == GestoBarro.values().length, "salen todos");
        Golem g = golem(h, Tipo.LEHMLING, Siegel.WACHT, Estado.ESPERANDO);
        g.gestos.preparar();
        h.startSequence().thenWaitUntil(() -> h.assertTrue(g.gestos.actual() >= 0, "gesticula"))
            .thenExecute(() -> {
                g.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1);
                h.assertTrue(g.gestos.actual() < 0, "un golpe lo corta");
            })
            .thenWaitUntil(() -> h.assertTrue(g.gestos.actual() >= 0, "y vuelve a gesticular"))
            .thenExecute(() -> {
                g.maquina.avisar(Causa.TRABAJO);
                h.assertTrue(g.gestos.actual() < 0, "el trabajo tambien");
            }).thenSucceed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void elPliegueNoSePasa(GameTestHelper h) { // el brillo no admite menos de cero
        for (int dura = 1; dura <= 40; dura++) {
            Pliegue p = new Pliegue();
            p.tick(false, dura);
            for (int t = 0; t < 2 * dura + 2; t++) {
                boolean plegado = t <= dura;
                p.tick(plegado, dura);
                for (float parcial = 0; parcial <= 1; parcial += .01F) {
                    float x = p.en(parcial, plegado);
                    h.assertTrue(x >= 0 && x <= 1, "entre 0 y 1: " + x);
                }
            }
        }
        h.succeed();
    }
}
