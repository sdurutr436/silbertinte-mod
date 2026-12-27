package silbertinte.siegel;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import silbertinte.Inschrift;
import silbertinte.Netz;

/** La pluma: en el aire abre la pantalla de dibujo; sobre un bloque que se pueda inscribir, la de inscribir. */
final class Feder extends Item {
    Feder(Properties p) { super(p); }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (Inschrift.para(c.getLevel().getBlockState(c.getClickedPos())).isEmpty()) return InteractionResult.PASS;
        if (c.getPlayer() instanceof ServerPlayer sp)
            Netz.alJugador(sp, new Dibujo.Inscribir(c.getClickedPos(), c.getHand() == InteractionHand.OFF_HAND));
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer sp)
            Netz.alJugador(sp, new Dibujo.Abrir(hand == InteractionHand.OFF_HAND, Dibujo.conocidos(sp), Dibujo.marcasConocidas(sp)));
        return InteractionResult.SUCCESS;
    }
}
