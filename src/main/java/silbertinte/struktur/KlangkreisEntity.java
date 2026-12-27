package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import silbertinte.Registro;

/** Circulo de resonancia: sostiene una varita en el aire; los Leitkristalle la recargan. */
public final class KlangkreisEntity extends KernEntity {
    KlangkreisEntity(BlockPos pos, BlockState state) { super(Strukturen.klangEntidad.get(), pos, state, 1); }

    /** Cualquier objeto con elemento y durabilidad. */
    /** La varita de la pestana de creativo no lleva elemento escrito, pero vale igual. */
    static boolean cargable(ItemStack s) { return s.isDamageableItem() && (s.has(Registro.ELEMENTO.get()) || s.is(Registro.objeto("kristallstab"))); }

    @Override public boolean canPlaceItem(int i, ItemStack s) { return cargable(s) && ranuras.get(0).isEmpty(); }

    @Override public int getMaxStackSize() { return 1; }

    /** Quita un punto de dano a lo que sostiene. */
    boolean recargar() {
        ItemStack s = ranuras.get(0);
        if (s.isEmpty() || !s.isDamaged()) return false;
        s.setDamageValue(s.getDamageValue() - 1);
        setChanged();
        if (!s.isDamaged())
            level.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 2, 1.4F);
        return true;
    }

    /** Guarda y avisa a los clientes para que dibujen el objeto. */
    @Override
    public void setChanged() {
        super.setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
    }

    @Override
    InteractionResult usar(ItemStack stack, Player player, InteractionHand hand) {
        if (!ranuras.get(0).isEmpty() || !cargable(stack)) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!level.isClientSide()) {
            setItem(0, stack.split(1));
            level.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 2, 1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    InteractionResult usarVacio(Player player) {
        if (ranuras.get(0).isEmpty()) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            ItemStack s = removeItemNoUpdate(0);
            player.getInventory().placeItemBackInInventory(s, net.minecraft.util.Prediction.SERVER_ONLY);
            setChanged();
        }
        return InteractionResult.SUCCESS;
    }
}
