package silbertinte;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import silbertinte.buch.Reisebuch;
import silbertinte.buch.Reisebuch.Eintrag;
import silbertinte.buch.Reisebuch.Kategorie;

public final class Estudio { // apuntes al mirar con la lupa y practica al hacer; con ambas se estudia
    private static final String PRACTICA = "silbertinte_practica", VISTO = "silbertinte_visto";
    private static final Codec<Map<String, Integer>> CODEC = Codec.unboundedMap(Codec.STRING, Codec.INT);
    static final int RECONOCER = 3;

    private static CompoundTag guardado(Player p) { return p.getPersistentData().getCompoundOrEmpty(ServerPlayer.PERSISTED_NBT_TAG); }

    private static <T> void guardar(Player p, String clave, Codec<T> codec, T valor) {
        CompoundTag t = guardado(p);
        t.store(clave, codec, valor);
        p.getPersistentData().put(ServerPlayer.PERSISTED_NBT_TAG, t);
    }

    // por nombre de Kategorie; los apuntes son MUNDO
    public static Map<String, Integer> practica(Player p) { return guardado(p).read(PRACTICA, CODEC).orElse(Map.of()); }

    // en creativo se sabe todo
    public static boolean sabe(Player p, String entrada) { return p.hasInfiniteMaterials() || Entdeckung.conoce(p, entrada); }

    public static boolean puede(Player p, String entrada) { // el cliente no lo sabe: decide el servidor
        if (!(p instanceof ServerPlayer) || sabe(p, entrada)) return true;
        p.sendOverlayMessage(Component.translatable("silbertinte.estudio.falta", Reisebuch.titulo(entrada)).withStyle(ChatFormatting.GRAY));
        return false;
    }

    public static void practicar(Player p, Kategorie k, int n) {
        if (!(p instanceof ServerPlayer)) return;
        Map<String, Integer> m = new HashMap<>(practica(p));
        List<String> sabidas = Entdeckung.de(p);
        long antes = alAlcance(sabidas, m);
        m.merge(k.id(), n, Integer::sum);
        guardar(p, PRACTICA, CODEC, m);
        if (alAlcance(sabidas, m) > antes) p.sendOverlayMessage(Component.translatable("silbertinte.estudio.nuevo").withStyle(ChatFormatting.AQUA));
    }

    private static long alAlcance(List<String> sabidas, Map<String, Integer> m) {
        return Reisebuch.EINTRAEGE.stream().filter(e -> e.abierta(sabidas) && e.alcanza(m)).count();
    }

    public static boolean mirar(Player p, String que, List<Element> esencias, int apuntes) { // false si ya estaba
        List<String> visto = new ArrayList<>(guardado(p).read(VISTO, Codec.STRING.listOf()).orElse(List.of()));
        if (visto.contains(que)) return false;
        visto.add(que);
        guardar(p, VISTO, Codec.STRING.listOf(), visto);
        practicar(p, Kategorie.MUNDO, apuntes);
        for (Element e : esencias) {
            String pagina = "element/" + e.getSerializedName();
            Map<String, Integer> m = new HashMap<>(practica(p));
            int n = m.merge(pagina, 1, Integer::sum);
            guardar(p, PRACTICA, CODEC, m);
            if (n == RECONOCER) Entdeckung.descubrir(p, pagina);
        }
        return true;
    }

    public static boolean estudiar(ServerPlayer p, String id) { // gasta primero la practica de su rama y luego los apuntes
        Eintrag e = Reisebuch.EINTRAEGE.stream().filter(x -> x.id().equals(id)).findFirst().orElse(null);
        Map<String, Integer> m = new HashMap<>(practica(p));
        if (e == null || !e.abierta(Entdeckung.de(p)) || !p.hasInfiniteMaterials() && !e.alcanza(m)) return false;
        if (!p.hasInfiniteMaterials()) {
            int propia = Math.min(e.coste(), m.getOrDefault(e.kategorie().id(), 0));
            m.merge(e.kategorie().id(), -propia, Integer::sum);
            if (propia < e.coste()) m.merge(Kategorie.MUNDO.id(), propia - e.coste(), Integer::sum);
            guardar(p, PRACTICA, CODEC, m);
        }
        Entdeckung.descubrir(p, id);
        p.level().playSound(null, p.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, .5F, 1.4F);
        return true;
    }

    private Estudio() {}
}
