package silbertinte.struktur;

import java.util.stream.IntStream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

/** Lo comun del bloque central: bloque original, ranuras, animacion de despertar y desmontaje. */
public abstract class KernEntity extends BlockEntity implements WorldlyContainer {
    BlockState original = Blocks.AIR.defaultBlockState();
    boolean sinBotin;
    private int despertar = -1;
    final NonNullList<ItemStack> ranuras;

    KernEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, int n) {
        super(type, pos, state);
        ranuras = NonNullList.withSize(n, ItemStack.EMPTY);
    }

    void despertar(BlockState original) {
        this.original = original;
        despertar = 0;
        setChanged();
    }

    /** Capa a capa: particulas y sonido cada medio segundo, y un destello final. */
    void tick(ServerLevel level) {
        if (despertar < 0) return;
        double x = worldPosition.getX() + .5, y = worldPosition.getY() + .5, z = worldPosition.getZ() + .5;
        if (despertar % 10 == 0 && despertar < 30) {
            double h = y + despertar / 10 - 1;
            var polvo = new DustParticleOptions(0xD8E4F0, 1.4F);
            for (int i = 0; i < 48; i++) {
                double a = i * Math.PI / 24;
                level.sendParticles(polvo, x + Math.cos(a) * 1.9, h, z + Math.sin(a) * 1.9, 1, 0, .1, 0, 0);
                if (i % 3 == 0) level.sendParticles(ParticleTypes.END_ROD, x + Math.cos(a) * 1.6, h - .3, z + Math.sin(a) * 1.6, 1, 0, .2, 0, .03);
            }
            level.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 2, .6F + despertar * .02F);
        }
        if (despertar++ == 30) {
            level.sendParticles(ParticleTypes.ENCHANT, x, y + 1.5, z, 120, 1, .8, 1, .5);
            level.sendParticles(ParticleTypes.END_ROD, x, y, z, 40, .8, .8, .8, .12);
            level.playSound(null, worldPosition, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.5F, 1.3F);
            despertar = -1;
        }
    }

    InteractionResult usar(ItemStack stack, Player player, InteractionHand hand) { return InteractionResult.TRY_WITH_EMPTY_HAND; }

    InteractionResult usarVacio(Player player) { return InteractionResult.PASS; }

    void soltarContenido() {
        if (level != null) Containers.dropContents(level, worldPosition, this);
        ranuras.clear();
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        soltarContenido();
        Strukturen.deshacer(level, pos, pos);
        if (!sinBotin) Block.popResource(level, pos, new ItemStack(original.getBlock()));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.store("original", BlockState.CODEC, original);
        ContainerHelper.saveAllItems(out, ranuras, true);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        original = in.read("original", BlockState.CODEC).orElse(Blocks.AIR.defaultBlockState());
        ranuras.clear();
        ContainerHelper.loadAllItems(in, ranuras);
    }

    @Override public CompoundTag getUpdateTag(HolderLookup.Provider r) { return saveCustomOnly(r); }

    @Override public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }

    // --- contenedor (tolvas) ---
    @Override public int getContainerSize() { return ranuras.size(); }
    @Override public boolean isEmpty() { return ranuras.stream().allMatch(ItemStack::isEmpty); }
    @Override public ItemStack getItem(int i) { return ranuras.get(i); }
    @Override public ItemStack removeItem(int i, int n) {
        ItemStack s = ContainerHelper.removeItem(ranuras, i, n);
        if (!s.isEmpty()) setChanged();
        return s;
    }
    @Override public ItemStack removeItemNoUpdate(int i) { return ContainerHelper.takeItem(ranuras, i); }
    @Override public void setItem(int i, ItemStack s) {
        ranuras.set(i, s);
        setChanged();
    }
    @Override public boolean stillValid(Player p) { return false; }
    @Override public void clearContent() { ranuras.clear(); }
    @Override public int[] getSlotsForFace(Direction d) { return IntStream.range(0, ranuras.size()).toArray(); }
    @Override public boolean canPlaceItemThroughFace(int i, ItemStack s, @Nullable Direction d) { return canPlaceItem(i, s); }
    @Override public boolean canTakeItemThroughFace(int i, ItemStack s, Direction d) { return false; }
}
