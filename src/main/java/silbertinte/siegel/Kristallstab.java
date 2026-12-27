package silbertinte.siegel;

import silbertinte.buch.Reisebuch.Kategorie;
import silbertinte.Estudio;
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

public final class Kristallstab extends Item {
    static final int RAMA = 12, CARGA = 64, VARA = 160; // la rama no se recarga y se parte
    private final int marcas; // -1 en la rama

    Kristallstab(Properties p, int marcas) {
        super(p);
        this.marcas = marcas;
    }

    public static boolean recargable(ItemStack s) { return s.getItem() instanceof Kristallstab k && k.marcas >= 0; }

    private String id() { return marcas < 0 ? "kristallast" : marcas > 1 ? "silberstab" : "kristallstab"; }

    static int tope(ItemStack pila) { return pila.getMaxDamage() - 1; } // uno de mas: vacia no se rompe

    static Element elemento(ItemStack pila) { return pila.getOrDefault(Registro.ELEMENTO.get(), Element.FEUER); }

    static int carga(ItemStack pila) { return tope(pila) - pila.getDamageValue(); }

    static int coste(Siegel s) {
        return switch (s) {
            case BLUETE -> 3;
            case MANTEL, SPUR -> 2;
            default -> 1;
        };
    }

    static @Nullable Siegel siguiente(int conocidos, @Nullable Siegel actual) { // null si no sabe ninguno
        Siegel[] todos = Siegel.values();
        int desde = actual == null ? todos.length - 1 : actual.ordinal();
        for (int i = 1; i <= todos.length; i++) {
            Siegel s = todos[(desde + i) % todos.length];
            if (!s.golem && (conocidos & 1 << s.ordinal()) != 0) return s;
        }
        return null;
    }

    static @Nullable Siegel elegido(Player p, ItemStack pila) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        return s != null && !s.golem && Estudio.sabe(p, s.entrada()) ? s : siguiente(Dibujo.conocidos(p), null);
    }

    @Override
    public Component getName(ItemStack pila) {
        return Component.translatable("item.silbertinte." + id() + ".de", elemento(pila).nombre());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack pila, TooltipContext c, TooltipDisplay d, Consumer<Component> lineas, TooltipFlag f) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        if (s != null) lineas.accept(s.nombre());
        lineas.accept(Component.translatable("silbertinte.siegel.carga", carga(pila), tope(pila)));
        SiegelPapier.marcas(pila).forEach(r -> lineas.accept(r.nombre()));
    }

    private static boolean esRepetidor(Level level, net.minecraft.core.BlockPos pos) {
        var bloque = Registro.bloque("leitkristall");
        return !level.getBlockState(pos).isAir() && level.getBlockState(pos).is(bloque);
    }

    @Override
    public InteractionResult useOn(UseOnContext c) { return InteractionResult.PASS; }

    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        var mira = level.clip(new ClipContext(p.getEyePosition(), p.getEyePosition().add(p.getLookAngle().scale(p.blockInteractionRange())),
            ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, p));
        if (esRepetidor(level, mira.getBlockPos())) return InteractionResult.PASS;
        if (!(level instanceof ServerLevel sl)) return InteractionResult.SUCCESS;
        ItemStack pila = p.getItemInHand(hand);
        if (marcas >= 0 && !Estudio.puede(p, id())) return InteractionResult.FAIL;
        if (p.isShiftKeyDown() && marcar(p, pila, p.getItemInHand(hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND)))
            return InteractionResult.SUCCESS;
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

    static boolean lanzar(ServerLevel level, Player p, ItemStack pila, Siegel s) {
        if (!p.hasInfiniteMaterials() && carga(pila) < coste(s)) {
            p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sin_carga"));
            return false;
        }
        var marcas = SiegelPapier.marcas(pila);
        if (!Zauber.lanzar(level, p, s, elemento(pila), marcas)) return false;
        if (!p.hasInfiniteMaterials()) pila.setDamageValue(pila.getDamageValue() + coste(s));
        p.getCooldowns().addCooldown(pila, Math.round(15 * silbertinte.Rand.Kraft.de(marcas).espera()));
        Estudio.practicar(p, Kategorie.CRISTALES, 1);
        if (((Kristallstab) pila.getItem()).marcas < 0) {
            Entdeckung.descubrir(p, "kristallast");
            if (carga(pila) <= 0) { // la rama se parte
                pila.shrink(1);
                level.playSound(null, p.blockPosition(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.PLAYERS, 1, 1);
            }
        }
        return true;
    }

    private boolean marcar(Player p, ItemStack pila, ItemStack papel) {
        var nuevas = SiegelPapier.marcas(papel);
        if (nuevas.isEmpty() || !papel.is(Registro.objeto("siegelpapier"))) return false;
        if (nuevas.size() > marcas) p.sendOverlayMessage(Component.translatable("silbertinte.siegel.varita_marcas", Math.max(0, marcas)));
        else {
            pila.set(Registro.RAND.get(), nuevas);
            papel.consume(1, p);
            p.level().playSound(null, p.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.PLAYERS, 1, 1.5F);
        }
        return true;
    }
}
