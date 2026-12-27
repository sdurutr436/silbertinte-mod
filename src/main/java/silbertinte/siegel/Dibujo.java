package silbertinte.siegel;

import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.Estudio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Inschrift;
import silbertinte.alchemie.Grabado;
import silbertinte.golem.Golem;
import silbertinte.golem.Trato;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

public final class Dibujo {
    public static final int MAXIMO = 64; // el recorrido mas largo tiene 57
    static final int USOS_CARBON = 2;

    record Abrir(boolean izquierda, int conocidos, int marcas) {
        void escribir(FriendlyByteBuf b) { b.writeBoolean(izquierda); b.writeVarInt(conocidos); b.writeVarInt(marcas); }
        static Abrir leer(FriendlyByteBuf b) { return new Abrir(b.readBoolean(), b.readVarInt(), b.readVarInt()); }
    }

    record Trazo(List<Integer> puntos, int ranura, boolean izquierda, int marcas) { // marcas: un bit por Rand
        void escribir(FriendlyByteBuf b) {
            byte[] datos = new byte[puntos.size()];
            for (int i = 0; i < datos.length; i++) datos[i] = puntos.get(i).byteValue();
            b.writeByteArray(datos);
            b.writeVarInt(ranura);
            b.writeBoolean(izquierda);
            b.writeVarInt(marcas);
        }

        static Trazo leer(FriendlyByteBuf b) {
            List<Integer> puntos = new ArrayList<>();
            for (byte n : b.readByteArray(MAXIMO)) puntos.add((int) n); // lanza si es mas largo
            return new Trazo(puntos, b.readVarInt(), b.readBoolean(), b.readVarInt());
        }
    }

    record Inscribir(BlockPos pos, boolean izquierda, int sabidas) { // sabidas: un bit por Inschrift
        void escribir(FriendlyByteBuf b) { b.writeBlockPos(pos); b.writeBoolean(izquierda); b.writeVarInt(sabidas); }
        static Inscribir leer(FriendlyByteBuf b) { return new Inscribir(b.readBlockPos(), b.readBoolean(), b.readVarInt()); }
    }

    record Grabar(BlockPos pos, Trazo trazo) {
        void escribir(FriendlyByteBuf b) { b.writeBlockPos(pos); trazo.escribir(b); }
        static Grabar leer(FriendlyByteBuf b) { return new Grabar(b.readBlockPos(), Trazo.leer(b)); }
    }

    static int conocidos(Player p) {
        int r = 0;
        for (Siegel s : Siegel.values()) if (Estudio.sabe(p, s.entrada())) r |= 1 << s.ordinal();
        return r;
    }

    static int dibujables(Player p, ItemStack pluma) { // en el pecho de un golem se borraria
        int r = conocidos(p);
        for (Siegel s : Siegel.values()) if (s.golem && esCarbon(pluma)) r &= ~(1 << s.ordinal());
        return r;
    }

    static int marcasConocidas(Player p) { // en creativo, todas
        int r = 0;
        for (Rand m : Rand.values()) if (Estudio.sabe(p, m.entrada())) r |= 1 << m.ordinal();
        return r;
    }

    static int mascara(Collection<Rand> marcas) {
        int r = 0;
        for (Rand m : marcas) r |= 1 << m.ordinal();
        return r;
    }

    static List<Rand> marcas(int mascara) {
        return Arrays.stream(Rand.values()).filter(m -> (mascara & 1 << m.ordinal()) != 0).toList();
    }

    public static int quedan(ItemStack pila) { return pila.getMaxDamage() - pila.getDamageValue(); }

    public static @Nullable Element tinta(ItemStack pila) { // null si no lo es
        if (pila.isEmpty()) return null;
        if (esCarbon(pila)) return Element.SILBER; // un trazo sin elemento
        for (Element e : Element.values())
            if (pila.is(Registro.objeto("tinta_" + e.getSerializedName()))) return e;
        return null;
    }

    static ItemStack resultado(@Nullable Siegel sello, Element elemento, boolean conocido, List<Rand> marcas) {
        if (sello == null || !conocido) {
            ItemStack borron = new ItemStack(Registro.objeto("klecks"));
            borron.set(Registro.ELEMENTO.get(), elemento);
            return borron;
        }
        ItemStack papel = new ItemStack(Registro.objeto("siegelpapier"));
        papel.set(Registro.SIEGEL.get(), sello);
        papel.set(Registro.ELEMENTO.get(), elemento);
        if (!marcas.isEmpty()) papel.set(Registro.RAND.get(), Rand.ordenar(marcas));
        return papel;
    }

    static void gastarTinta(Inventory inv, int ranura) {
        ItemStack pila = inv.getItem(ranura);
        if (!pila.isDamageableItem()) return;
        if (pila.getDamageValue() + 1 >= pila.getMaxDamage()) {
            inv.setItem(ranura, esCarbon(pila) ? ItemStack.EMPTY : new ItemStack(Registro.objeto("tintero")));
        } else pila.setDamageValue(pila.getDamageValue() + 1);
    }

    public static boolean esPluma(ItemStack s) { return s.is(Registro.objeto("feder")) || s.is(Registro.objeto("plumin")) || s.is(Registro.objeto("weissfeder")); }

    public static boolean esCarbon(ItemStack s) { return s.is(Registro.objeto("carboncillo")); } // el carboncillo hace de pluma y tinta, solo en papel

    public static int gasto(ItemStack pluma, int trazos) { // la pluma de cobre, la mitad; la blanca, nada
        return pluma.is(Registro.objeto("weissfeder")) ? 0 : pluma.is(Registro.objeto("plumin")) ? (trazos + 1) / 2 : trazos;
    }

    public static int ranuraPapel(Inventory inv) {
        for (int i = 0; i < inv.getContainerSize(); i++) if (inv.getItem(i).is(Items.PAPER)) return i;
        return -1;
    }

    private static @Nullable Golem delante(ServerPlayer p) { // con el pergamino abierto no se puede girar la vista
        return ProjectileUtil.getHitResultOnViewVector(p, e -> e instanceof Golem, p.entityInteractionRange()) instanceof EntityHitResult r ? (Golem) r.getEntity() : null;
    }

    static void recibir(ServerPlayer p, Trazo m) {
        Inventory inv = p.getInventory();
        InteractionHand mano = m.izquierda() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        ItemStack pluma = p.getItemInHand(mano);
        boolean carbon = esCarbon(pluma);
        if (p.isSpectator() || !esPluma(pluma) && !carbon) return;
        if (m.ranura() < 0 || m.ranura() >= inv.getContainerSize()) return;
        ItemStack frasco = inv.getItem(m.ranura());
        Element elemento = carbon ? frasco == pluma ? Element.SILBER : null : esCarbon(frasco) ? null : tinta(frasco);
        if (elemento == null) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_tinta"));
            return;
        }
        int papel = ranuraPapel(inv);
        if (papel < 0 && !p.hasInfiniteMaterials()) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_papel"));
            return;
        }
        List<Rand> marcas = marcas(m.marcas()); // no se fia del cliente
        if ((m.marcas() & ~marcasConocidas(p)) != 0 || !Rand.valido(marcas) || carbon && !marcas.isEmpty()) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.marcas_mal"));
            return;
        }
        int gasto = p.hasInfiniteMaterials() ? 0 : gasto(pluma, 1 + marcas.size());
        if (quedan(frasco) < gasto) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.poca_tinta"));
            return;
        }
        Siegel sello = Siegel.deTrazo(m.puntos());
        boolean conocido = sello != null && (dibujables(p, pluma) & 1 << sello.ordinal()) != 0;
        ItemStack sale = resultado(sello, elemento, conocido, marcas);
        if (carbon && conocido) sale.setDamageValue(SiegelPapier.USOS - USOS_CARBON);
        if (!p.hasInfiniteMaterials()) inv.getItem(papel).shrink(1);
        for (int i = 0; i < gasto; i++) gastarTinta(inv, m.ranura());
        if (!conocido) Entdeckung.descubrir(p, "klecks");
        if (pluma.is(Registro.objeto("plumin"))) Entdeckung.descubrir(p, "plumin");
        Estudio.practicar(p, Kategorie.SELLOS, (conocido ? 2 : 1) + marcas.size()); // de los borrones tambien se aprende
        Golem golem = conocido && sello.golem ? delante(p) : null;
        if (golem == null || !Trato.poner(golem, p, sale)) {
            // si el golem lo rechaza, ya ha dicho por que
            if (conocido && golem == null) p.sendOverlayMessage(Component.translatable("silbertinte.siegel.guardado", sale.getHoverName()));
            inv.placeItemBackInInventory(sale, Prediction.SERVER_ONLY);
        }
        ServerLevel nivel = p.level();
        nivel.playSound(null, p.blockPosition(), conocido ? SoundEvents.VILLAGER_WORK_CARTOGRAPHER : SoundEvents.SLIME_SQUISH_SMALL,
            SoundSource.PLAYERS, 1, 1);
    }

    static void grabar(ServerPlayer p, Grabar m) { // no se fia del cliente
        Inventory inv = p.getInventory();
        ServerLevel nivel = p.level();
        BlockPos pos = m.pos();
        int ranura = m.trazo().ranura();
        ItemStack pluma = p.getItemInHand(m.trazo().izquierda() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
        if (p.isSpectator() || !p.mayBuild() || !esPluma(pluma) || !p.isWithinBlockInteractionRange(pos, 1) || !nivel.mayInteract(p, pos)) return;
        BlockState estado = nivel.getBlockState(pos);
        if (ranura < 0 || ranura >= inv.getContainerSize() || Inschrift.para(estado).isEmpty()) return;
        Element tinta = esCarbon(inv.getItem(ranura)) ? null : tinta(inv.getItem(ranura));
        if (tinta == null) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_tinta"));
            return;
        }
        Inschrift i = Inschrift.deTrazo(estado, m.trazo().puntos());
        int gasto = p.hasInfiniteMaterials() ? 0 : gasto(pluma, i == null ? 1 : i.coste);
        if (i == null) { // borron: el bloque no cambia y la tinta se pierde
            for (int n = 0; n < gasto; n++) gastarTinta(inv, ranura);
            nivel.playSound(null, pos, SoundEvents.SLIME_SQUISH_SMALL, SoundSource.PLAYERS, 1, 1);
            p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.borron"));
        } else if (!Estudio.puede(p, i.entrada())) return;
        else if (tinta != i.tinta) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.otra_tinta", i.nombre(), i.tinta.nombre()));
        else if (quedan(inv.getItem(ranura)) < gasto) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.poca_tinta", gasto));
        else if (!Grabado.hacer(nivel, pos, i, p)) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.sin_hornillo"));
        else {
            for (int n = 0; n < gasto; n++) gastarTinta(inv, ranura);
            nivel.sendParticles(new DustParticleOptions(tinta.color, 1.2F), pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5, 40, .4, .4, .4, 0);
            nivel.playSound(null, pos, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1, 1.2F);
            Estudio.practicar(p, Kategorie.COBRE, i.coste / 2);
        }
    }

    private Dibujo() {}
}
