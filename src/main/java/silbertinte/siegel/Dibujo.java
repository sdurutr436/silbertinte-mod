package silbertinte.siegel;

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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Inschrift;
import silbertinte.alchemie.Grabado;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

/** Mensajes de dibujo y toda la validacion del servidor. */
final class Dibujo {
    /** Maximo de puntos de un trazo (el recorrido mas largo posible tiene 57). */
    static final int MAXIMO = 64;

    /** Servidor a cliente: abre la pantalla con los sellos y las marcas aprendidos. */
    record Abrir(boolean izquierda, int conocidos, int marcas) {
        void escribir(FriendlyByteBuf b) { b.writeBoolean(izquierda); b.writeVarInt(conocidos); b.writeVarInt(marcas); }
        static Abrir leer(FriendlyByteBuf b) { return new Abrir(b.readBoolean(), b.readVarInt(), b.readVarInt()); }
    }

    /** Cliente a servidor: recorrido dibujado, ranura del tintero y marcas (un bit por {@link Rand}). */
    record Trazo(List<Integer> puntos, int ranura, boolean izquierda, int marcas) {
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

    /** Servidor a cliente: abre la pantalla para inscribir ese bloque. */
    record Inscribir(BlockPos pos, boolean izquierda) {
        void escribir(FriendlyByteBuf b) { b.writeBlockPos(pos); b.writeBoolean(izquierda); }
        static Inscribir leer(FriendlyByteBuf b) { return new Inscribir(b.readBlockPos(), b.readBoolean()); }
    }

    /** Cliente a servidor: el trazo va sobre ese bloque y no sobre un papel. */
    record Grabar(BlockPos pos, Trazo trazo) {
        void escribir(FriendlyByteBuf b) { b.writeBlockPos(pos); trazo.escribir(b); }
        static Grabar leer(FriendlyByteBuf b) { return new Grabar(b.readBlockPos(), Trazo.leer(b)); }
    }

    static int conocidos(Player p) {
        int r = 0;
        for (Siegel s : Siegel.values()) if (Entdeckung.conoce(p, s.entrada())) r |= 1 << s.ordinal();
        return r;
    }

    /** En creativo se conocen todas. */
    static int marcasConocidas(Player p) {
        int r = 0;
        for (Rand m : Rand.values()) if (p.hasInfiniteMaterials() || Entdeckung.conoce(p, m.entrada())) r |= 1 << m.ordinal();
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

    /** Trazos que le quedan a un tintero. */
    static int quedan(ItemStack pila) { return pila.getMaxDamage() - pila.getDamageValue(); }

    /** El elemento de un tintero con tinta, o null si no lo es. */
    static @Nullable Element tinta(ItemStack pila) {
        if (pila.isEmpty()) return null;
        for (Element e : Element.values())
            if (pila.is(Registro.objeto("tinta_" + e.getSerializedName()))) return e;
        return null;
    }

    /** Lo que sale de un trazo: el papel con el sello si se conoce, o un borron. */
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

    /** Gasta un trazo del tintero de esa ranura; al agotarse queda el tintero vacio. */
    static void gastarTinta(Inventory inv, int ranura) {
        ItemStack pila = inv.getItem(ranura);
        if (!pila.isDamageableItem()) return;
        if (pila.getDamageValue() + 1 >= pila.getMaxDamage()) {
            Item vacio = Registro.objeto("tintero");
            inv.setItem(ranura, new ItemStack(vacio));
        } else pila.setDamageValue(pila.getDamageValue() + 1);
    }

    /** La pluma, o la blanca del Loescher, que no gasta tinta. */
    public static boolean esPluma(ItemStack s) { return s.is(Registro.objeto("feder")) || s.is(Registro.objeto("weissfeder")); }

    static int ranuraPapel(Inventory inv) {
        for (int i = 0; i < inv.getContainerSize(); i++) if (inv.getItem(i).is(Items.PAPER)) return i;
        return -1;
    }

    static void recibir(ServerPlayer p, Trazo m) {
        Inventory inv = p.getInventory();
        InteractionHand mano = m.izquierda() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (p.isSpectator() || !esPluma(p.getItemInHand(mano))) return;
        if (m.ranura() < 0 || m.ranura() >= inv.getContainerSize()) return;
        Element elemento = tinta(inv.getItem(m.ranura()));
        if (elemento == null) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_tinta"));
            return;
        }
        int papel = ranuraPapel(inv);
        if (papel < 0 && !p.hasInfiniteMaterials()) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_papel"));
            return;
        }
        // No se fia del cliente: marcas compatibles, aprendidas y con tinta para todas.
        List<Rand> marcas = marcas(m.marcas());
        if ((m.marcas() & ~marcasConocidas(p)) != 0 || !Rand.valido(marcas)) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.marcas_mal"));
            return;
        }
        boolean sinFin = p.hasInfiniteMaterials() || p.getItemInHand(mano).is(Registro.objeto("weissfeder"));
        if (!sinFin && quedan(inv.getItem(m.ranura())) < 1 + marcas.size()) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.poca_tinta"));
            return;
        }
        Siegel sello = Siegel.deTrazo(m.puntos());
        boolean conocido = sello != null && Entdeckung.conoce(p, sello.entrada());
        ItemStack sale = resultado(sello, elemento, conocido, marcas);
        if (!p.hasInfiniteMaterials()) {
            inv.getItem(papel).shrink(1);
            for (int i = 0; !sinFin && i <= marcas.size(); i++) gastarTinta(inv, m.ranura());
        }
        if (!conocido) Entdeckung.descubrir(p, "klecks");
        inv.placeItemBackInInventory(sale, Prediction.SERVER_ONLY);
        ServerLevel nivel = p.level();
        nivel.playSound(null, p.blockPosition(), conocido ? SoundEvents.VILLAGER_WORK_CARTOGRAPHER : SoundEvents.SLIME_SQUISH_SMALL,
            SoundSource.PLAYERS, 1, 1);
    }

    /** Inscribe el bloque. No se fia del cliente: mira pluma, alcance, permiso, trazo y tinta. */
    static void grabar(ServerPlayer p, Grabar m) {
        Inventory inv = p.getInventory();
        ServerLevel nivel = p.level();
        BlockPos pos = m.pos();
        int ranura = m.trazo().ranura();
        ItemStack pluma = p.getItemInHand(m.trazo().izquierda() ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
        if (p.isSpectator() || !p.mayBuild() || !esPluma(pluma) || !p.isWithinBlockInteractionRange(pos, 1) || !nivel.mayInteract(p, pos)) return;
        BlockState estado = nivel.getBlockState(pos);
        if (ranura < 0 || ranura >= inv.getContainerSize() || Inschrift.para(estado).isEmpty()) return;
        Element tinta = tinta(inv.getItem(ranura));
        if (tinta == null) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_tinta"));
            return;
        }
        boolean sinFin = p.hasInfiniteMaterials() || pluma.is(Registro.objeto("weissfeder"));
        Inschrift i = Inschrift.deTrazo(estado, m.trazo().puntos());
        if (i == null) { // borron: el bloque no cambia y la tinta se pierde
            if (!sinFin) gastarTinta(inv, ranura);
            nivel.playSound(null, pos, SoundEvents.SLIME_SQUISH_SMALL, SoundSource.PLAYERS, 1, 1);
            p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.borron"));
        } else if (tinta != i.tinta) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.otra_tinta", i.nombre(), i.tinta.nombre()));
        else if (!sinFin && quedan(inv.getItem(ranura)) < i.coste) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.poca_tinta", i.coste));
        else if (!Grabado.hacer(nivel, pos, i, p)) p.sendOverlayMessage(Component.translatable("silbertinte.inscripcion.sin_hornillo"));
        else {
            for (int n = 0; !sinFin && n < i.coste; n++) gastarTinta(inv, ranura);
            nivel.sendParticles(new DustParticleOptions(tinta.color, 1.2F), pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5, 40, .4, .4, .4, 0);
            nivel.playSound(null, pos, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1, 1.2F);
            Entdeckung.descubrir(p, "inscripcion");
            Entdeckung.descubrir(p, i.entrada());
        }
    }

    private Dibujo() {}
}
