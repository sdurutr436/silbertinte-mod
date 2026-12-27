package silbertinte.siegel;

import silbertinte.Entdeckung;
import silbertinte.Estudio;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import silbertinte.Inschrift;
import silbertinte.Netz;

final class Feder extends Item {
    Feder(Properties p) { super(p); }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        if (Dibujo.esCarbon(c.getItemInHand()) || Inschrift.para(c.getLevel().getBlockState(c.getClickedPos())).isEmpty()) return InteractionResult.PASS;
        if (c.getPlayer() instanceof ServerPlayer sp) {
            Entdeckung.descubrir(sp, "inscripcion");
            int sabidas = 0;
            for (Inschrift i : Inschrift.values()) if (Estudio.sabe(sp, i.entrada())) sabidas |= 1 << i.ordinal();
            Netz.alJugador(sp, new Dibujo.Inscribir(c.getClickedPos(), c.getHand() == InteractionHand.OFF_HAND, sabidas));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer sp)
            Netz.alJugador(sp, new Dibujo.Abrir(hand == InteractionHand.OFF_HAND, Dibujo.dibujables(sp, player.getItemInHand(hand)),
                Dibujo.esCarbon(player.getItemInHand(hand)) ? 0 : Dibujo.marcasConocidas(sp)));
        return InteractionResult.SUCCESS;
    }
}
