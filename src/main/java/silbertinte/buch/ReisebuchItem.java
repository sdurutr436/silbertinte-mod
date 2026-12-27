package silbertinte.buch;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Al usarlo, el servidor manda los descubrimientos y el cliente abre la pantalla. */
public final class ReisebuchItem extends Item {
    public ReisebuchItem(Properties p) { super(p); }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer sp) Reisebuch.abrir(sp);
        return InteractionResult.SUCCESS;
    }
}
