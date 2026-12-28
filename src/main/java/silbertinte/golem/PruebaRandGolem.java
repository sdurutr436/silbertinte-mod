package silbertinte.golem;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaRandGolem {
    private static BlockPos p(int x, int z) { return new BlockPos(x, 4, z); }

    private static Golem golem(GameTestHelper h, Tipo t, int x, int z, Siegel s, Rand... marcas) {
        Golem g = h.spawn(Golems.entidad(t), p(x, z));
        g.setNoAi(true);
        g.instalar(s, Element.ERDE, List.of(marcas));
        return g;
    }

    private static void limpiar(GameTestHelper h) { // los golems vecinos buscan a 16 bloques
        for (BlockPos q : BlockPos.betweenClosed(0, 3, 0, 23, 6, 23))
            h.setBlock(q, q.getY() == 3 ? Blocks.STONE : Blocks.AIR);
        var caja = new AABB(h.absoluteVec(Vec3.ZERO), h.absoluteVec(new Vec3(24, 9, 24)));
        h.getLevel().getEntitiesOfClass(Entity.class, caja, e -> !(e instanceof Player)).forEach(Entity::discard);
        h.succeed();
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void alcance(GameTestHelper h) {
        var diamante = h.spawnItem(Items.DIAMOND, p(22, 2));
        Golem corto = golem(h, Tipo.LEHMLING, 1, 2, Siegel.TRAEGER);
        Golem largo = golem(h, Tipo.LEHMLING, 1, 2, Siegel.TRAEGER, Rand.WEIT);
        var ve = Arbeiten.de(Siegel.TRAEGER).suchen(corto, h.getLevel()); // las pruebas de al lado tambien sueltan cosas
        h.assertTrue(ve == null || ve.ente() != diamante, "a 21 bloques no lo ve");
        h.assertTrue(Arbeiten.de(Siegel.TRAEGER).suchen(largo, h.getLevel()) != null, "weit: si");
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void esperaYFuerza(GameTestHelper h) {
        Golem normal = golem(h, Tipo.LEHMLING, 5, 5, Siegel.WACHT);
        h.assertTrue(Rendimiento.descanso(normal, 20) == 20, "normal");
        h.assertTrue(Rendimiento.descanso(golem(h, Tipo.LEHMLING, 6, 5, Siegel.WACHT, Rand.SCHNELL), 20) == 10, "schnell");
        Golem fuerte = golem(h, Tipo.LEHMLING, 10, 12, Siegel.WACHT, Rand.STARK);
        h.assertTrue(Rendimiento.descanso(fuerte, 20) == 30, "stark descansa mas");
        h.assertTrue(fuerte.getAttributeValue(Attributes.ATTACK_DAMAGE) == Tipo.LEHMLING.dano(Tamano.PEQUENO) * 1.75, "stark pega mas");
        var zombi = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(11, 12));
        var arbeit = Arbeiten.de(Siegel.WACHT);
        arbeit.handeln(fuerte, h.getLevel(), Arbeit.Ziel.ente(arbeit, fuerte, zombi));
        h.assertTrue(zombi.getMaxHealth() - zombi.getHealth() > 5, "golpe: " + zombi.getHealth()); // el normal no pasa de 4
        fuerte.apagar();
        h.assertTrue(fuerte.getAttributeValue(Attributes.ATTACK_DAMAGE) == Tipo.LEHMLING.dano(Tamano.PEQUENO), "al apagar vuelve a lo suyo");
        limpiar(h);
    }

    private static int picadas(GameTestHelper h, Golem g) {
        g.maquina.poner(Estado.ESPERANDO); // ya levantado
        BlockPos[] menas = {p(11, 12), p(9, 12), p(10, 14)};
        for (BlockPos q : menas) h.setBlock(q, Blocks.IRON_ORE);
        for (int i = 0; i < 60; i++) g.trabajo.tick();
        int n = 0;
        for (BlockPos q : menas) {
            if (h.getBlockState(q).isAir()) n++;
            h.setBlock(q, Blocks.AIR);
        }
        g.discard();
        return n;
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void doppelt(GameTestHelper h) {
        int normal = picadas(h, golem(h, Tipo.LEHMLING, 10, 12, Siegel.GRUBE));
        int doble = picadas(h, golem(h, Tipo.LEHMLING, 10, 12, Siegel.GRUBE, Rand.DOPPELT));
        h.assertTrue(normal == 1 && doble == 2, "dos seguidas y luego descansa: " + normal + " y " + doble);
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void minero(GameTestHelper h) {
        Golem g = golem(h, Tipo.MINERO, 10, 12, Siegel.GRUBE);
        h.assertTrue(Rendimiento.descanso(g, 30) == 20, "descansa menos en la mina");
        h.setBlock(p(11, 12), Blocks.IRON_ORE);
        h.setBlock(p(11, 13), Blocks.IRON_ORE);
        Arbeiten.de(Siegel.GRUBE).handeln(g, h.getLevel(), Arbeit.Ziel.bloque(Arbeiten.de(Siegel.GRUBE), g, h.absolutePos(p(11, 12))));
        h.assertTrue(h.getBlockState(p(11, 12)).isAir() && h.getBlockState(p(11, 13)).isAir(), "pica dos menas de un golpe, sin casco");
        g.discard();
        for (int z = 11; z <= 14; z++) h.setBlock(p(11, z), Blocks.IRON_ORE);
        Golem broca = golem(h, Tipo.BARRENERO, 9, 12, Siegel.GRUBE);
        Arbeiten.de(Siegel.GRUBE).handeln(broca, h.getLevel(), Arbeit.Ziel.bloque(Arbeiten.de(Siegel.GRUBE), broca, h.absolutePos(p(11, 12))));
        h.assertTrue(h.getBlockState(p(11, 11)).isAir() && h.getBlockState(p(11, 13)).isAir() && h.getBlockState(p(11, 14)).is(Blocks.IRON_ORE), "el barrenero, tres");
        broca.discard();
        h.setBlock(p(11, 14), Blocks.AIR);
        Golem otro = golem(h, Tipo.MINERO, 10, 12, Siegel.ERNTE);
        h.assertTrue(Rendimiento.descanso(otro, 30) == 30, "con otro sello, como los demas");
        otro.tickCount = 4;
        otro.aiStep();
        BlockPos ojos = BlockPos.containing(otro.getEyePosition());
        h.assertTrue(h.getLevel().getBlockState(ojos).is(Blocks.LIGHT), "alumbra");
        otro.apagar();
        otro.aiStep();
        h.assertTrue(h.getLevel().isEmptyBlock(ojos), "y al apagarlo se lleva la luz");
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void radio(GameTestHelper h) {
        for (int x = 11; x <= 13; x++)
            for (int z = 11; z <= 13; z++) {
                h.setBlock(p(x, z).below(), Blocks.FARMLAND.defaultBlockState().setValue(FarmlandBlock.MOISTURE, 7));
                h.setBlock(p(x, z), ((CropBlock) Blocks.WHEAT).getStateForAge(7));
            }
        Golem g = golem(h, Tipo.LEHMLING, 10, 12, Siegel.ERNTE, Rand.BREIT);
        var arbeit = Arbeiten.de(Siegel.ERNTE);
        arbeit.handeln(g, h.getLevel(), Arbeit.Ziel.bloque(arbeit, g, h.absolutePos(p(12, 12))));
        h.assertTrue(g.bolsa.cosas().countItem(Items.WHEAT) == 9, "breit cosecha 3x3: " + g.bolsa.cosas().countItem(Items.WHEAT));
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void mansoYCallado(GameTestHelper h) {
        h.setBlock(p(13, 12), Blocks.IRON_ORE);
        var zombi = h.spawnWithNoFreeWill(EntityTypes.ZOMBIE, p(14, 14));
        Golem manso = golem(h, Tipo.LEHMLING, 10, 12, Siegel.GRUBE, Rand.SANFT);
        h.assertTrue(Arbeiten.de(Siegel.GRUBE).suchen(manso, h.getLevel()) == null, "no pica");
        h.assertTrue(Arbeiten.de(Siegel.WACHT).suchen(manso, h.getLevel()) == null && !manso.canAttack(zombi), "no pelea");
        h.assertTrue(Arbeiten.de(Siegel.FAELLER).suchen(manso, h.getLevel()) == null, "no tala");
        h.assertTrue(Arbeiten.de(Siegel.GRUBE).suchen(golem(h, Tipo.LEHMLING, 10, 12, Siegel.GRUBE), h.getLevel()) != null, "sin marca si");
        h.assertTrue(!manso.isSilent() && golem(h, Tipo.LEHMLING, 10, 12, Siegel.GRUBE, Rand.STILL).isSilent(), "still calla");
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void compartir(GameTestHelper h) {
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        var lobo = h.spawnWithNoFreeWill(EntityTypes.WOLF, p(12, 12));
        lobo.tame(jugador);
        var cerdo = h.spawnWithNoFreeWill(EntityTypes.PIG, p(12, 10));
        Golem g = golem(h, Tipo.LEHMLING, 10, 12, Siegel.TRAEGER, Rand.LANG);
        g.setDueno(jugador);
        Mejora.compartir(g, h.getLevel());
        h.assertTrue(lobo.hasEffect(MobEffects.RESISTANCE), "el lobo del duenio recibe la mejora");
        h.assertTrue(!cerdo.hasEffect(MobEffects.RESISTANCE), "el cerdo no");
        limpiar(h);
    }

    @GameTest(structure = "silbertinte:golem_llano")
    public static void guardado(GameTestHelper h) {
        var marcas = List.of(Rand.WEIT, Rand.STARK, Rand.STILL);
        var jugador = h.makeMockPlayer(GameType.SURVIVAL);
        Golem g = golem(h, Tipo.SILBERLING, 12, 12, Siegel.TRAEGER);
        ItemStack papel = new ItemStack(Registro.objeto("siegelpapier"));
        papel.set(Registro.SIEGEL.get(), Siegel.GRUBE);
        papel.set(Registro.ELEMENTO.get(), Element.ERDE);
        papel.set(Registro.RAND.get(), marcas);
        jugador.setItemInHand(InteractionHand.MAIN_HAND, papel);
        jugador.interactOn(g, InteractionHand.MAIN_HAND, g.position());
        h.assertTrue(g.marcas().equals(marcas), "se instalan: " + g.marcas());
        var registros = h.getLevel().registryAccess();
        TagValueOutput salida = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registros);
        g.saveWithoutId(salida);
        Golem copia = Golems.entidad(Tipo.SILBERLING).create(h.getLevel(), EntitySpawnReason.LOAD);
        copia.load(TagValueInput.create(ProblemReporter.DISCARDING, registros, salida.buildResult()));
        h.assertTrue(copia.marcas().equals(marcas) && copia.isSilent(), "se guardan: " + copia.marcas());
        jugador.getInventory().clearContent();
        jugador.setShiftKeyDown(true);
        jugador.interactOn(copia, InteractionHand.MAIN_HAND, copia.position());
        ItemStack devuelto = jugador.getInventory().getItem(0);
        h.assertTrue(marcas.equals(devuelto.get(Registro.RAND.get())), "se devuelven en el papel: " + devuelto);
        h.assertTrue(copia.marcas().isEmpty() && !copia.isSilent(), "y el golem las olvida");
        limpiar(h);
    }
}
