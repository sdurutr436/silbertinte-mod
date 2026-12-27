package silbertinte.siegel;

import io.netty.buffer.Unpooled;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;
import silbertinte.siegel.efecto.Hechizo;
import silbertinte.siegel.efecto.Impacto;
import silbertinte.siegel.efecto.Metall;
import silbertinte.siegel.efecto.Salto;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaSiegel {
    private static Player jugador(GameTestHelper h, double x, double y, double z) {
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        Vec3 v = h.absoluteVec(new Vec3(x, y, z));
        p.setPos(v.x, v.y, v.z);
        return p;
    }

    @GameTest
    public static void trazoValido(GameTestHelper h) {
        for (Siegel s : Siegel.values()) {
            var sueltas = new java.util.ArrayList<List<Integer>>();
            for (int i = s.trazo.size() - 1; i > 0; i--) sueltas.add(List.of(s.trazo.get(i), s.trazo.get(i - 1)));
            h.assertTrue(Siegel.deTrazo(Trazos.unir(sueltas)) == s, "no se reconoce a trozos: " + s);
        }
        ItemStack papel = Dibujo.resultado(Siegel.PFEIL, Element.FROST, true, List.of());
        h.assertTrue(papel.is(Registro.objeto("siegelpapier")), "sale un papel");
        h.assertTrue(papel.get(Registro.SIEGEL.get()) == Siegel.PFEIL && papel.get(Registro.ELEMENTO.get()) == Element.FROST, "con sello y elemento");
        h.succeed();
    }

    @GameTest
    public static void trazoMalo(GameTestHelper h) {
        h.assertTrue(Siegel.deTrazo(Trazos.unir(List.of(List.of(0, 1)))) == null, "una raya no es un sello");
        h.assertTrue(Trazos.unir(List.of(List.of(0, 1), List.of(7, 8))).isEmpty(), "trozos separados no se unen");
        h.assertTrue(Dibujo.resultado(null, Element.FEUER, false, List.of()).is(Registro.objeto("klecks")), "trazo malo: borron");
        h.assertTrue(Dibujo.resultado(Siegel.PFEIL, Element.FEUER, false, List.of()).is(Registro.objeto("klecks")), "sello no aprendido: borron");
        var todas = new java.util.ArrayList<List<Integer>>();
        for (int a = 0; a < 9; a++) for (int b = a + 1; b < 9; b++) todas.add(List.of(a, b));
        h.assertTrue(Trazos.unir(todas).size() <= Dibujo.MAXIMO, "recorrido demasiado largo");
        h.succeed();
    }

    @SuppressWarnings("removal")
    @GameTest
    public static void anteUnGolem(GameTestHelper h) {
        var p = h.makeMockServerPlayerInLevel();
        try {
            p.setGameMode(GameType.CREATIVE);
            for (int i = 0; i < 9; i++) p.getInventory().setItem(i, new ItemStack(Items.STONE));
            p.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("feder")));
            p.getInventory().setItem(1, new ItemStack(Registro.objeto("tinta_wind")));
            Vec3 v = h.absoluteVec(new Vec3(1.5, 1, .5));
            p.snapTo(v.x, v.y, v.z, 0, 0);
            var trazo = new Dibujo.Trazo(Siegel.TRAEGER.trazo, 1, false, 0);
            Dibujo.recibir(p, trazo);
            h.assertTrue(p.getInventory().getItem(9).get(Registro.SIEGEL.get()) == Siegel.TRAEGER, "sin golem, a la mochila");
            p.getInventory().setItem(9, ItemStack.EMPTY);
            var g = silbertinte.golem.Golems.entidad(silbertinte.golem.Tipo.LEHMLING).create(h.getLevel(), net.minecraft.world.entity.EntitySpawnReason.TRIGGERED);
            g.snapTo(v.x, v.y, v.z + 2, 180, 0);
            h.getLevel().addFreshEntity(g);
            Dibujo.recibir(p, trazo);
            h.assertTrue(g.siegel() == Siegel.TRAEGER && g.element() == Element.WIND, "ante el golem, se le pone");
            h.assertTrue(p.getInventory().getItem(9).isEmpty(), "y no sobra papel");
            Player otro = h.makeMockPlayer(GameType.SURVIVAL);
            otro.setUUID(java.util.UUID.randomUUID());
            g.apagar();
            g.setDueno(otro);
            Dibujo.recibir(p, trazo);
            h.assertTrue(g.siegel() == null && !p.getInventory().getItem(9).isEmpty(), "el de otra persona no lo acepta y el papel no se pierde");
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }

    @GameTest
    public static void mensajeLargo(GameTestHelper h) {
        var b = new FriendlyByteBuf(Unpooled.buffer());
        b.writeByteArray(new byte[Dibujo.MAXIMO + 1]);
        b.writeVarInt(0);
        b.writeBoolean(false);
        boolean rechazado = false;
        try {
            Dibujo.Trazo.leer(b);
        } catch (RuntimeException e) {
            rechazado = true;
        }
        h.assertTrue(rechazado, "un trazo demasiado largo se rechaza al leer");
        h.succeed();
    }

    @GameTest
    public static void tintaYServidor(GameTestHelper h) {
        Player p = jugador(h, 1.5, 1, 1.5);
        ItemStack gastada = new ItemStack(Items.SHEARS);
        p.getInventory().setItem(0, gastada);
        Dibujo.gastarTinta(p.getInventory(), 0);
        h.assertTrue(p.getInventory().getItem(0).getDamageValue() == 1, "gasta un trazo");
        gastada.setDamageValue(gastada.getMaxDamage() - 1);
        Dibujo.gastarTinta(p.getInventory(), 0);
        h.assertTrue(!p.getInventory().getItem(0).is(Items.SHEARS), "al agotarse se cambia por el tintero");
        h.assertTrue(Dibujo.tinta(ItemStack.EMPTY) == null && Dibujo.tinta(new ItemStack(Items.PAPER)) == null, "solo la tinta es tinta");

        var servidor = (net.minecraft.server.level.ServerPlayer) h.makeMockServerPlayer(GameType.SURVIVAL);
        servidor.getInventory().setItem(1, new ItemStack(Items.PAPER, 3));
        Dibujo.recibir(servidor, new Dibujo.Trazo(Siegel.PFEIL.trazo, 1, false, 0));
        h.assertTrue(servidor.getInventory().getItem(1).getCount() == 3, "sin pluma no se dibuja");
        h.succeed();
    }

    @GameTest
    public static void hechizos(GameTestHelper h) {
        h.setBlock(1, 0, 1, Blocks.STONE);
        for (Element e : Element.values()) {
            for (Siegel s : List.of(Siegel.PFEIL, Siegel.BLUETE, Siegel.MANTEL, Siegel.SPUR)) {
                Player p = jugador(h, 0.5, 1, 1.5);
                p.setYRot(-90);
                LivingEntity cerdo = h.spawn(EntityTypes.PIG, new BlockPos(2, 1, 1));
                p.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, cerdo.getBoundingBox().getCenter());
                float antes = cerdo.getHealth();
                Zwilling.olvidar();
                Zauber.lanzar(h.getLevel(), p, s, e, List.of());
                boolean daninio = !new Hechizo(h.getLevel(), e, List.of()).benefico();
                if (daninio && (s == Siegel.PFEIL || s == Siegel.BLUETE))
                    h.assertTrue(cerdo.getHealth() < antes || !cerdo.getActiveEffects().isEmpty(), e + " " + s + " no hace efecto");
                h.assertTrue(p.getHealth() == p.getMaxHealth(), e + " " + s + " dania al lanzador");
                cerdo.discard();
            }
            new Hechizo(h.getLevel(), e, List.of()).bloque(jugador(h, 0.5, 1, 1.5),
                new Impacto(h.absolutePos(new BlockPos(1, 0, 1)), Direction.UP));
        }
        h.succeed();
    }

    @GameTest
    public static void protecciones(GameTestHelper h) {
        var nivel = h.getLevel();
        h.setBlock(0, 0, 0, Blocks.BEDROCK);
        h.setBlock(1, 0, 0, Blocks.OAK_PLANKS);
        h.setBlock(2, 0, 0, Blocks.DIRT);
        h.assertTrue(!Metall.blando(nivel, h.absolutePos(new BlockPos(0, 0, 0))), "la roca madre no se pica");
        h.assertTrue(!Metall.blando(nivel, h.absolutePos(new BlockPos(1, 0, 0))), "la obra no se pica");
        h.assertTrue(Metall.blando(nivel, h.absolutePos(new BlockPos(2, 0, 0))), "la tierra si");
        for (int x = 0; x < 3; x++) for (int y = 0; y < 3; y++) h.setBlock(x, y, 2, Blocks.STONE);
        h.setBlock(1, 0, 1, Blocks.STONE);
        Player p = jugador(h, 1.5, 1, 1.5);
        h.assertTrue(!Salto.a(nivel, p, h.absoluteVec(new Vec3(1.5, 1, 2.5))), "no se teletransporta dentro de un muro");
        h.assertTrue(Salto.a(nivel, p, h.absoluteVec(new Vec3(1.5, 1, 1.2))), "a un hueco libre si");
        h.succeed();
    }

    @GameTest
    public static void varitaSinCarga(GameTestHelper h) {
        Player p = jugador(h, 1.5, 1, 1.5);
        ItemStack varita = new ItemStack(Registro.objeto("kristallstab"));
        h.assertTrue(Kristallstab.carga(varita) == Kristallstab.CARGA, "empieza llena");
        h.assertTrue(Kristallstab.lanzar(h.getLevel(), p, varita, Siegel.MANTEL), "con carga lanza");
        h.assertTrue(Kristallstab.carga(varita) == Kristallstab.CARGA - 2, "gasta carga");
        varita.setDamageValue(Kristallstab.CARGA);
        h.assertTrue(!Kristallstab.lanzar(h.getLevel(), p, varita, Siegel.PFEIL), "sin carga no lanza");
        h.assertTrue(!varita.isEmpty() && varita.getDamageValue() == Kristallstab.CARGA, "no se rompe");
        int conocidos = 1 << Siegel.PFEIL.ordinal() | 1 << Siegel.SPUR.ordinal() | 1 << Siegel.ERNTE.ordinal();
        h.assertTrue(Kristallstab.siguiente(conocidos, Siegel.PFEIL) == Siegel.SPUR
            && Kristallstab.siguiente(conocidos, Siegel.SPUR) == Siegel.PFEIL, "cambia solo entre hechizos aprendidos");
        h.assertTrue(Kristallstab.siguiente(0, null) == null, "sin sellos no hay hechizo");
        h.succeed();
    }

    @GameTest(maxTicks = 100)
    public static void huella(GameTestHelper h) {
        h.setBlock(1, 0, 1, Blocks.STONE);
        Player p = jugador(h, 0.5, 1, 0.5);
        BlockPos suelo = h.absolutePos(new BlockPos(1, 0, 1));
        h.assertTrue(Huella.poner(h.getLevel(), p, suelo, Direction.UP, Element.FEUER, List.of()), "se coloca");
        var be = (SpurEntidad) h.getLevel().getBlockEntity(suelo.above());
        h.assertTrue(be != null && p.getUUID().equals(be.duenio), "recuerda al duenio");
        h.assertTrue(!Huella.saltar(h.getLevel(), p.getUUID(), p, Element.FEUER, List.of()), "no salta con su duenio");
        LivingEntity cerdo = h.spawnWithNoFreeWill(EntityTypes.PIG, new BlockPos(1, 1, 1));
        h.succeedWhen(() -> {
            h.assertTrue(cerdo.getHealth() < cerdo.getMaxHealth(), "la huella no salta");
            h.assertBlockPresent(Blocks.AIR, new BlockPos(1, 1, 1));
        });
    }
}
