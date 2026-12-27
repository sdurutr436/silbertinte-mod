package silbertinte.golem;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import silbertinte.Entdeckung;
import silbertinte.Estudio;
import silbertinte.Registro;
import silbertinte.Siegel;

public final class Trato { // lo que hace un jugador con la mano sobre un golem
    static InteractionResult usar(Golem g, Player p, InteractionHand hand) {
        ItemStack mano = p.getItemInHand(hand);
        boolean instala = esSello(mano);
        // primero el sello y luego la ropa
        boolean vacia = hand == InteractionHand.MAIN_HAND && mano.isEmpty() && p.isShiftKeyDown(), retira = vacia && g.siegel() != null;
        Tracht prenda = vacia && !retira ? puesta(g) : Tracht.de(mano);
        if (!instala && !retira && (prenda == null || !vacia && g.lleva(prenda))) return InteractionResult.PASS;
        if (g.level().isClientSide()) return InteractionResult.SUCCESS;
        if (instala) return poner(g, p, mano) ? InteractionResult.SUCCESS_SERVER : InteractionResult.FAIL;
        if (ajeno(g, p)) return InteractionResult.FAIL;
        if (prenda != null) vestir(g, p, prenda, mano);
        else retirar(g, p);
        return InteractionResult.SUCCESS_SERVER;
    }

    private static boolean esSello(ItemStack s) {
        Siegel sello = s.get(Registro.SIEGEL.get());
        return sello != null && sello.golem && s.has(Registro.ELEMENTO.get());
    }

    private static @Nullable Tracht puesta(Golem g) {
        for (Tracht t : Tracht.values()) if (g.lleva(t)) return t;
        return null;
    }

    private static boolean ajeno(Golem g, Player p) {
        if (g.dueno() == null || g.dueno().equals(p.getUUID())) return false;
        p.sendOverlayMessage(Component.translatable("silbertinte.golem.ajeno").withStyle(ChatFormatting.RED));
        return true;
    }

    private static void vestir(Golem g, Player p, Tracht prenda, ItemStack mano) { // con la mano vacia, desviste
        ItemStack antes = g.getItemBySlot(prenda.hueco);
        g.setItemSlot(prenda.hueco, mano.copyWithCount(1));
        g.setGuaranteedDrop(prenda.hueco);
        if (!mano.isEmpty()) {
            mano.consume(1, p);
            Entdeckung.descubrir(p, "golemtracht");
        }
        devolver(p, antes);
        g.playSound(SoundEvents.ARMOR_EQUIP_LEATHER.value(), 1, g.coloso() ? .7F : 1.2F);
    }

    public static boolean poner(Golem g, Player p, ItemStack papel) { // devuelve si lo llevara
        if (ajeno(g, p) || !sabe(g, p)) return false;
        ItemStack viejo = g.papel();
        if (g.dueno() == null) g.setDueno(p);
        g.instalar(papel.get(Registro.SIEGEL.get()), papel.get(Registro.ELEMENTO.get()), papel.getOrDefault(Registro.RAND.get(), List.of()));
        papel.consume(1, p);
        g.playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1, g.coloso() ? .6F : 1.2F);
        devolver(p, viejo);
        return true;
    }

    private static boolean sabe(Golem g, Player p) { // uno crecido pide ademas la pagina de tamanos
        return Estudio.puede(p, "golem/" + g.tipo.id()) && (g.tamano().compareTo(g.tipo.habitual) <= 0 || Estudio.puede(p, "tamanos"));
    }

    private static void retirar(Golem g, Player p) {
        ItemStack viejo = g.papel();
        g.apagar();
        g.playSound(SoundEvents.BOOK_PAGE_TURN, 1, .8F);
        devolver(p, viejo);
    }

    private static void devolver(Player p, ItemStack s) {
        if (!s.isEmpty()) p.getInventory().placeItemBackInInventory(s, Prediction.SERVER_ONLY);
    }

    private Trato() {}
}
