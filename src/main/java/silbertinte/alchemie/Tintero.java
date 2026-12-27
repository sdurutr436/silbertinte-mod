package silbertinte.alchemie;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import silbertinte.Registro;

/** Tintero vacio: se llena de agua como una botella. */
final class Tintero extends Item {
    Tintero(Properties p) { super(p); }

    @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack s = player.getItemInHand(hand);
        var mira = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (mira.getType() != HitResult.Type.BLOCK || !level.mayInteract(player, mira.getBlockPos())
            || !level.getFluidState(mira.getBlockPos()).is(FluidTags.WATER)) return InteractionResult.PASS;
        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1, 1);
        return InteractionResult.SUCCESS.heldItemTransformedTo(ItemUtils.createFilledResult(s, player, new ItemStack(Registro.objeto("tintero_agua"))));
    }
}
