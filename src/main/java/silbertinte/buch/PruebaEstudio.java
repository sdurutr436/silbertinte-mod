package silbertinte.buch;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Essenz;
import silbertinte.Estudio;
import silbertinte.Registro;
import silbertinte.Silbertinte;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.golem.Golem;
import silbertinte.golem.Golems;
import silbertinte.golem.Tamano;
import silbertinte.golem.Tipo;
import silbertinte.Siegel;

@GameTestNamespace(Silbertinte.ID)
public final class PruebaEstudio {
    @SuppressWarnings("removal")
    static void conJugador(GameTestHelper h, Consumer<ServerPlayer> que) {
        ServerPlayer p = h.makeMockServerPlayerInLevel();
        try {
            p.setGameMode(GameType.SURVIVAL);
            que.accept(p);
        } finally {
            h.getLevel().getServer().getPlayerList().remove(p);
        }
        h.succeed();
    }

    @GameTest
    public static void arbol(GameTestHelper h) {
        List<String> sabidas = new ArrayList<>(Reisebuch.EINTRAEGE.stream().filter(e -> e.grado() == 0).map(Eintrag::id).toList());
        for (Eintrag e : Reisebuch.EINTRAEGE) h.assertTrue(e.minimo() <= e.coste(), "precio de " + e.id());
        for (Eintrag e : Reisebuch.EINTRAEGE)
            for (String a : e.antes()) {
                Eintrag previa = Reisebuch.EINTRAEGE.stream().filter(x -> x.id().equals(a)).findFirst().orElse(null);
                h.assertTrue(previa != null && previa.grado() <= e.grado(), e.id() + " pide " + a);
            }
        while (Reisebuch.EINTRAEGE.stream().filter(e -> e.abierta(sabidas)).findFirst().map(e -> sabidas.add(e.id())).orElse(false)) {}
        h.assertTrue(sabidas.size() == Reisebuch.EINTRAEGE.size(), "se llega a todo: " + sabidas.size());
        for (Element e : Element.values()) {
            long cosas = BuiltInRegistries.ITEM.stream().filter(i -> Essenz.de(new ItemStack(i)).contains(e)).count();
            for (Eintrag x : Reisebuch.EINTRAEGE)
                h.assertTrue(cosas >= 5 || !x.antes().contains("element/" + e.getSerializedName()) || x.antes().contains("cobre/dekanter"), x.id() + " pide " + e + ", que solo sale de mezclas");
        }
        for (Kategorie k : List.of(Kategorie.TINTAS, Kategorie.COBRE, Kategorie.SELLOS, Kategorie.CRISTALES, Kategorie.GOLEMS))
            h.assertTrue(Reisebuch.EINTRAEGE.stream().anyMatch(e -> e.kategorie() == k && e.grado() <= 1)
                && Reisebuch.EINTRAEGE.stream().anyMatch(e -> e.kategorie() == k && e.grado() >= 3), "rama " + k);
        h.succeed();
    }

    @GameTest
    public static void lupa(GameTestHelper h) {
        conJugador(h, p -> {
            BlockPos pos = new BlockPos(1, 1, 1);
            h.setBlock(pos, Blocks.CHEST);
            p.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Registro.objeto("lupa")));
            BlockPos abs = h.absolutePos(pos);
            var golpe = new BlockHitResult(Vec3.atCenterOf(abs), Direction.UP, abs, false);
            for (int i = 0; i < 2; i++) p.gameMode.useItemOn(p, h.getLevel(), p.getMainHandItem(), InteractionHand.MAIN_HAND, golpe);
            h.assertTrue(apuntes(p) == Lupa.COSA, "la segunda vez no cuenta: " + apuntes(p));
            h.assertTrue(p.containerMenu == p.inventoryMenu, "mirar un cofre no lo abre");
            int n = apuntes(p);
            for (var i : List.of(Items.COAL, Items.TORCH, Items.BLAZE_ROD)) {
                h.assertTrue(!Entdeckung.conoce(p, "element/feuer"), "aun no");
                p.setItemInHand(InteractionHand.OFF_HAND, new ItemStack(i));
                p.getMainHandItem().use(h.getLevel(), p, InteractionHand.MAIN_HAND);
            }
            h.assertTrue(Entdeckung.conoce(p, "element/feuer") && apuntes(p) == n + 3 * Lupa.COSA, "tres cosas que arden: Feuer");
        });
    }

    @GameTest
    public static void puertas(GameTestHelper h) {
        conJugador(h, p -> {
            p.setPos(Vec3.atBottomCenterOf(h.absolutePos(new BlockPos(1, 1, 1))));
            Golem g = Golems.entidad(Tipo.LEHMLING).create(h.getLevel(), EntitySpawnReason.TRIGGERED);
            ItemStack papel = papel(Siegel.ERNTE, Element.ERDE);
            p.setItemInHand(InteractionHand.MAIN_HAND, papel);
            p.interactOn(g, InteractionHand.MAIN_HAND, g.position());
            h.assertTrue(g.siegel() == null && papel.getCount() == 1, "sin estudiar el golem no despierta");
            Entdeckung.descubrir(p, "golem/lehmling");
            p.interactOn(g, InteractionHand.MAIN_HAND, g.position());
            h.assertTrue(g.siegel() == Siegel.ERNTE, "estudiado, si");
            Golem grande = Golems.entidad(Tipo.LEHMLING).create(h.getLevel(), EntitySpawnReason.TRIGGERED);
            grande.setTamano(Tamano.COLOSO);
            p.setItemInHand(InteractionHand.MAIN_HAND, papel = papel(Siegel.ERNTE, Element.ERDE));
            p.interactOn(grande, InteractionHand.MAIN_HAND, grande.position());
            h.assertTrue(grande.siegel() == null, "crecido pide ademas la pagina de tamanos");
            Entdeckung.descubrir(p, "tamanos");
            p.interactOn(grande, InteractionHand.MAIN_HAND, grande.position());
            h.assertTrue(grande.siegel() == Siegel.ERNTE, "y con ella despierta");

            Entdeckung.descubrir(p, "siegel/pfeil");
            ItemStack oro = new ItemStack(Registro.objeto("kristallstab")), rama = new ItemStack(Registro.objeto("kristallast"));
            usar(h, p, oro);
            h.assertTrue(oro.getDamageValue() == 0, "la varita de oro se estudia");
            for (int i = 0; i < 12 && !rama.isEmpty(); i++) usar(h, p, rama);
            h.assertTrue(rama.isEmpty(), "doce de carga y se parte: " + rama.getDamageValue());
            h.assertTrue(Estudio.practica(p).get("cristales") == 12, "lanzar da practica: " + Estudio.practica(p));
            Entdeckung.descubrir(p, "kristallstab");
            usar(h, p, oro);
            h.assertTrue(oro.getDamageValue() == 1, "estudiada, lanza");
        });
    }

    private static ItemStack papel(Siegel s, Element e) {
        ItemStack r = new ItemStack(Registro.objeto("siegelpapier"));
        r.set(Registro.SIEGEL.get(), s);
        r.set(Registro.ELEMENTO.get(), e);
        return r;
    }

    private static void usar(GameTestHelper h, ServerPlayer p, ItemStack vara) {
        p.setItemInHand(InteractionHand.MAIN_HAND, vara);
        p.getCooldowns().removeCooldown(p.getCooldowns().getCooldownGroup(vara));
        vara.use(h.getLevel(), p, InteractionHand.MAIN_HAND);
    }

    private static int apuntes(ServerPlayer p) { return Estudio.practica(p).getOrDefault(Kategorie.MUNDO.id(), 0); }

    @GameTest
    public static void estudiar(GameTestHelper h) {
        conJugador(h, p -> {
            h.assertTrue(!Estudio.estudiar(p, "cobre/llave_magica"), "sin practica no");
            Estudio.practicar(p, Kategorie.MUNDO, 10);
            Estudio.practicar(p, Kategorie.COBRE, 5);
            Estudio.practicar(p, Kategorie.SELLOS, 100);
            h.assertTrue(!Estudio.estudiar(p, "cobre/grifo"), "antes, la llave");
            h.assertTrue(!Estudio.estudiar(p, "no/existe") && !Estudio.estudiar(p, "klecks"), "ni lo que no se estudia");
            h.assertTrue(Estudio.estudiar(p, "cobre/llave_magica"), "ahora si");
            h.assertTrue(Estudio.practica(p).get("cobre") == 0 && apuntes(p) == 7, "8 = 5 de cobre + 3 apuntes: " + Estudio.practica(p));
            h.assertTrue(!Estudio.estudiar(p, "cobre/llave_magica"), "no se paga dos veces");
            h.assertTrue(!Estudio.estudiar(p, "cobre/grifo"), "la practica de sellos no vale para cobre");
            Estudio.practicar(p, Kategorie.GOLEMS, 13);
            Estudio.practicar(p, Kategorie.MUNDO, 500);
            h.assertTrue(Estudio.estudiar(p, "golem/lehmling") && !Estudio.estudiar(p, "golem/silberling"), "del grado II en adelante no basta con mirar");
            Estudio.practicar(p, Kategorie.GOLEMS, 5);
            h.assertTrue(Estudio.estudiar(p, "golem/silberling") && Estudio.practica(p).get("golems") == 0, "la mitad de la rama y el resto en apuntes");
            h.assertTrue(Estudio.estudiar(p, "siegel/pfeil") && Estudio.estudiar(p, "siegel/mantel") && Estudio.practica(p).get("sellos") == 72, "sellos");
        });
    }
}
