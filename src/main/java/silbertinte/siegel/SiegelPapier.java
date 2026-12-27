package silbertinte.siegel;

import java.util.List;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

/** Papel con un sello dibujado. Los de hechizo duran 8 usos; la huella se gasta al colocarla. */
final class SiegelPapier extends Item {
    static final int USOS = 8;

    SiegelPapier(Properties p) { super(p); }

    @Override
    public Component getName(ItemStack pila) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        Element e = pila.get(Registro.ELEMENTO.get());
        if (s == null || e == null) return super.getName(pila);
        return Component.translatable("item.silbertinte.siegelpapier.dibujado", s.nombre(), e.nombre());
    }

    static List<Rand> marcas(ItemStack pila) { return pila.getOrDefault(Registro.RAND.get(), List.of()); }

    @Override
    @SuppressWarnings("deprecation")
    public void appendHoverText(ItemStack pila, TooltipContext c, TooltipDisplay d, Consumer<Component> lineas, TooltipFlag f) {
        marcas(pila).forEach(r -> lineas.accept(r.nombre()));
    }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        ItemStack pila = c.getItemInHand();
        Player p = c.getPlayer();
        Element e = pila.get(Registro.ELEMENTO.get());
        if (p == null || e == null || pila.get(Registro.SIEGEL.get()) != Siegel.SPUR) return InteractionResult.PASS;
        if (c.getLevel() instanceof ServerLevel level) {
            if (!Zauber.ponerHuella(level, p, c.getClickedPos(), c.getClickedFace(), e, marcas(pila))) return InteractionResult.FAIL;
            pila.consume(1, p);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack pila = player.getItemInHand(hand);
        Siegel s = pila.get(Registro.SIEGEL.get());
        Element e = pila.get(Registro.ELEMENTO.get());
        // Los sellos de golem se ponen en el golem; la huella, en el suelo (con weit, tambien a distancia).
        Rand.Kraft k = Rand.Kraft.de(marcas(pila));
        if (s == null || e == null || s.golem || s == Siegel.SPUR && k.alcance() <= 1) return InteractionResult.PASS;
        if (level instanceof ServerLevel sl) {
            if (!Zauber.lanzar(sl, player, s, e, marcas(pila))) return InteractionResult.FAIL;
            player.getCooldowns().addCooldown(pila, Math.round(20 * k.espera()));
            if (s == Siegel.SPUR) pila.consume(1, player);
            else pila.hurtAndBreak(1, player, hand);
        }
        return InteractionResult.SUCCESS;
    }
}
