package silbertinte.siegel;

import silbertinte.Estudio;
import java.util.Arrays;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

final class SiegelSeite extends Item {
    SiegelSeite(Properties p) { super(p); }

    @Override
    public Component getName(ItemStack pila) {
        Siegel s = pila.get(Registro.SIEGEL.get());
        List<Rand> marcas = SiegelPapier.marcas(pila);
        if (s == null && !marcas.isEmpty()) return Component.translatable("item.silbertinte.siegelseite.de", marcas.getFirst().nombre());
        return s == null ? super.getName(pila) : Component.translatable("item.silbertinte.siegelseite.de", s.nombre());
    }

    @Override
    public InteractionResult use(Level level, Player p, InteractionHand hand) {
        if (!level.isClientSide()) {
            ItemStack pila = p.getItemInHand(hand);
            Siegel s = pila.get(Registro.SIEGEL.get());
            List<Rand> marcas = SiegelPapier.marcas(pila);
            if (s == null && !marcas.isEmpty()) {
                Rand r = marcas.stream().filter(x -> !Entdeckung.conoce(p, x.entrada())).findFirst().orElse(null);
                if (r != null && Entdeckung.descubrir(p, r.entrada())) pila.consume(1, p);
                else p.sendOverlayMessage(Component.translatable("silbertinte.siegel.marca_sabida"));
                return InteractionResult.SUCCESS;
            }
            if (s == null) {
                List<Siegel> faltan = Arrays.stream(Siegel.values()).filter(x -> !Entdeckung.conoce(p, x.entrada())).toList();
                if (!faltan.isEmpty()) s = faltan.get(level.getRandom().nextInt(faltan.size()));
            }
            if (s == null && !p.hasInfiniteMaterials()) { // ya los sabe todos: aun da apuntes
                Estudio.practicar(p, silbertinte.buch.Reisebuch.Kategorie.MUNDO, 8);
                pila.consume(1, p);
                p.sendOverlayMessage(Component.translatable("silbertinte.estudio.repasa", 8));
            } else if (s != null && Entdeckung.descubrir(p, s.entrada())) pila.consume(1, p);
            else p.sendOverlayMessage(Component.translatable("silbertinte.siegel.sello_sabido"));
        }
        return InteractionResult.SUCCESS;
    }
}
