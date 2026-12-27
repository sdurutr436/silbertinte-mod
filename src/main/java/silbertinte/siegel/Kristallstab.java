package silbertinte.siegel;

import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Registro;
import silbertinte.Siegel;

/** La varita: lanza los sellos de hechizo aprendidos gastando carga (la durabilidad). */
final class Kristallstab extends Item {
    static final int CARGA = 64;

    Kristallstab(Properties p) { super(p); }

    static Element elemento(ItemStack pila) { return pila.getOrDefault(Registro.ELEMENTO.get(), Element.FEUER); }

    static int carga(ItemStack pila) { return CARGA - pila.getDamageValue(); }

    static int coste(Siegel s) {
        return switch (s) {
            case BLUETE -> 3;
            case MANTEL, SPUR -> 2;
            default -> 1;
        };
    }

    /** El sello de hechizo aprendido que sigue a {@code actual}; null si no sabe ninguno. */
    static @Nullable Siegel siguiente(int conocidos, @Nullable Siegel actual) {
        Siegel[] todos = Siegel.values();
        int desde = actual == null ? todos.length - 1 : actual.ordinal();
        for (int i = 1; i <= todos.length; i++) {
            Siegel s = todos[(desde + i) % todos.length];
            if (!s.golem && (conocidos & 1 << s.ordinal()) != 0) return s;
        }
        return null;
    }

    /** El elegido si sigue valiendo; si no, el primero aprendido. */
    static @Nullable Siegel elegido(Player p, ItemStack pila) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        return s != null && !s.golem && Entdeckung.conoce(p, s.entrada()) ? s : siguiente(Dibujo.conocidos(p), null);
    }

    @Override
    public Component getName(ItemStack pila) {
        return Component.translatable("item.silbertinte.kristallstab.de", elemento(pila).nombre());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack pila, TooltipContext c, TooltipDisplay d, Consumer<Component> lineas, TooltipFlag f) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        if (s != null) lineas.accept(s.nombre());
        lineas.accept(Component.translatable("silbertinte.siegel.carga", carga(pila), CARGA));
    }

    private static boolean esRepetidor(Level level, net.minecraft.core.BlockPos pos) {
        var bloque = Registro.bloque("leitkristall");
        return !level.getBlockState(pos).isAir() && level.getBlockState(pos).is(bloque);
    }

    @Override
    public InteractionResult useOn(UseOnContext c) { return InteractionResult.PASS; }

    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        // Sobre un Leitkristall la varita no hace nada: la enlaza el modulo de estructuras.
        var mira = level.clip(new ClipContext(p.getEyePosition(), p.getEyePosition().add(p.getLookAngle().scale(p.blockInteractionRange())),
            ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, p));
        if (esRepetidor(level, mira.getBlockPos())) return InteractionResult.PASS;
        if (!(level instanceof ServerLevel sl)) return InteractionResult.SUCCESS;
        ItemStack pila = p.getItemInHand(hand);
        if (p.isShiftKeyDown()) {
            Siegel s = siguiente(Dibujo.conocidos(p), pila.get(Registro.SIEGEL.get()));
            if (s == null) p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_hechizos"));
            else {
                pila.set(Registro.SIEGEL.get(), s);
                p.sendOverlayMessage(s.nombre());
                sl.playSound(null, p.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1, 1.4F);
            }
            return InteractionResult.SUCCESS;
        }
        Siegel s = elegido(p, pila);
        if (s == null) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_hechizos"));
            return InteractionResult.FAIL;
        }
        pila.set(Registro.SIEGEL.get(), s);
        return lanzar(sl, p, pila, s) ? InteractionResult.SUCCESS : InteractionResult.FAIL;
    }

    /** Lanza el sello si queda carga. */
    static boolean lanzar(ServerLevel level, Player p, ItemStack pila, Siegel s) {
        if (!p.hasInfiniteMaterials() && carga(pila) < coste(s)) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_carga"));
            return false;
        }
        var marcas = SiegelPapier.marcas(pila);
        if (!Zauber.lanzar(level, p, s, elemento(pila), marcas)) return false;
        if (!p.hasInfiniteMaterials()) pila.setDamageValue(pila.getDamageValue() + coste(s));
        p.getCooldowns().addCooldown(pila, Math.round(15 * silbertinte.Rand.Kraft.de(marcas).espera()));
        Entdeckung.descubrir(p, "kristallstab");
        return true;
    }
}
