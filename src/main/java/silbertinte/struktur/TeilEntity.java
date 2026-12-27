package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

/** Recuerda el centro de la estructura y el bloque que habia aqui. */
public final class TeilEntity extends BlockEntity {
    @Nullable BlockPos centro;
    BlockState original = Blocks.AIR.defaultBlockState();
    boolean sinBotin;

    TeilEntity(BlockPos pos, BlockState state) { super(Strukturen.teilEntidad.get(), pos, state); }

    void formar(BlockPos centro, BlockState original) {
        this.centro = centro.immutable();
        this.original = original;
        setChanged();
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
    }

    /** Romper una parte desmonta todo y suelta su bloque. */
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (centro == null) return;
        Strukturen.deshacer(level, centro, pos);
        if (!sinBotin) Block.popResource(level, pos, new ItemStack(original.getBlock()));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.storeNullable("centro", BlockPos.CODEC, centro);
        out.store("original", BlockState.CODEC, original);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        centro = in.read("centro", BlockPos.CODEC).orElse(null);
        original = in.read("original", BlockState.CODEC).orElse(Blocks.AIR.defaultBlockState());
    }

    @Override public CompoundTag getUpdateTag(HolderLookup.Provider r) { return saveCustomOnly(r); }

    @Override public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
