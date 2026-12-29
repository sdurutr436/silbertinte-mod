package silbertinte.golem;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaVariante {
    private static final BlockPos SITIO = new BlockPos(12, 4, 12);

    private static GolemItem figura(String tipo) { return (GolemItem) Registro.objeto("golem_" + tipo); }

    private static Golem colocar(GameTestHelper h, ItemStack s) {
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        BlockPos suelo = h.absolutePos(SITIO.below());
        jugador.setItemInHand(InteractionHand.MAIN_HAND, s);
        s.useOn(new UseOnContext(jugador, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(suelo).add(0, .5, 0), Direction.UP, suelo, false)));
        return h.getLevel().getEntitiesOfClass(Golem.class, new AABB(suelo).inflate(6)).getFirst();
    }

    private static Golem recargar(GameTestHelper h, Golem g, boolean conVariante) {
        var registros = h.getLevel().registryAccess();
        TagValueOutput salida = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registros);
        g.saveWithoutId(salida);
        CompoundTag datos = salida.buildResult();
        if (!conVariante) datos.remove("Variante");
        Golem copia = Golems.entidad(g.tipo).create(h.getLevel(), EntitySpawnReason.LOAD);
        copia.load(TagValueInput.create(ProblemReporter.DISCARDING, registros, datos));
        return copia;
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void reparto(GameTestHelper h) {
        int tiradas = 20000;
        RandomSource azar = RandomSource.create(7);
        Map<Variante, Integer> salen = new EnumMap<>(Variante.class);
        for (int i = 0; i < tiradas; i++) salen.merge(Reparto.sortear(Tipo.LEHMLING, Tamano.ANCHO, azar), 1, Integer::sum);
        h.assertTrue(Math.abs(salen.get(Variante.CRATERA) / (double) tiradas - .9) < .01, "nueve de cada diez: " + salen);
        for (Variante v : new Variante[] {Variante.BARRIL, Variante.GOLETTINAJA})
            h.assertTrue(Math.abs(salen.get(v) / (double) tiradas - .05) < .007, "una de cada veinte: " + salen);
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void soloLosQueTienenVarias(GameTestHelper h) {
        for (Tipo t : Tipo.values())
            for (Tamano g : Tamano.values()) {
                GolemItem objeto = figura(t.id());
                Golem e = colocar(h, objeto.con(new ItemStack(objeto), g));
                h.assertTrue((e.sorteada() != null) == (t == Tipo.LEHMLING && g == Tamano.ANCHO || t == Tipo.STEINRIESE && g == Tamano.PEQUENO), "sortea: " + t + " " + g);
                e.discard();
            }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void seConserva(GameTestHelper h) {
        GolemItem objeto = figura("lehmling");
        for (Variante v : Variante.de(Tipo.LEHMLING, Tamano.ANCHO)) {
            Golem g = colocar(h, objeto.con(new ItemStack(objeto), Tamano.ANCHO, v));
            h.assertTrue(g.variante() == v, "la de la figura");
            g.instalar(Siegel.WACHT, Element.ERDE);
            g.apagar();
            g.setTamano(Tamano.GRANDE);
            g.setTamano(Tamano.ANCHO);
            Golem copia = recargar(h, g, true);
            h.assertTrue(copia.variante() == v, "al encender, apagar, crecer y recargar");
            h.assertTrue(copia.getPickResult().get(Registro.VARIANTE.get()) == v, "y la figura que suelta la lleva");
            h.assertTrue(recargar(h, g, false).variante() == Variante.CRATERA, "los de antes, el habitual");
            g.discard();
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void soloCambiaElAspecto(GameTestHelper h) {
        GolemItem objeto = figura("lehmling");
        for (Variante v : Variante.de(Tipo.LEHMLING, Tamano.ANCHO)) {
            Golem g = colocar(h, objeto.con(new ItemStack(objeto), Tamano.ANCHO, v));
            h.assertTrue(g.getMaxHealth() == Tipo.LEHMLING.vida(Tamano.ANCHO) && g.getBbWidth() == Tamano.ANCHO.ancho, "mismas medidas: " + v);
            g.discard();
        }
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void elMuroGuardaSusBrazos(GameTestHelper h) {
        GolemItem objeto = figura("steinriese");
        RandomSource azar = RandomSource.create(7);
        Set<Variante> salen = EnumSet.noneOf(Variante.class);
        for (int i = 0; i < 200; i++) salen.add(Reparto.sortear(Tipo.STEINRIESE, Tamano.PEQUENO, azar));
        h.assertTrue(salen.size() == 4, "salen los cuatro: " + salen);
        for (Variante v : salen) {
            Golem g = colocar(h, objeto.con(new ItemStack(objeto), Tamano.PEQUENO, v));
            h.assertTrue(g.variante() == v && recargar(h, g, true).variante() == v, "al colocar y recargar: " + v);
            h.assertTrue(g.getPickResult().get(Registro.VARIANTE.get()) == v, "y la figura que suelta lo lleva");
            g.discard();
        }
        h.succeed();
    }
}
