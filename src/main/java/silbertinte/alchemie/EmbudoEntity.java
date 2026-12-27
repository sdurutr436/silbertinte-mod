package silbertinte.alchemie;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.ContainerSingleItem;
import silbertinte.Element;

/** Un monton de madera que baja pieza a pieza. */
public class EmbudoEntity extends BlockEntity implements ContainerSingleItem.BlockContainerSingleItem {
    private static final double ATRAE = 5;
    private ItemStack monton = ItemStack.EMPTY;

    public EmbudoEntity(BlockPos pos, BlockState state) { super(Alchemie.EMBUDO_ENTIDAD.get(), pos, state); }

    private boolean viento() { return ((EmbudoBlock) getBlockState().getBlock()).viento; }

    @Override public boolean canPlaceItem(int i, ItemStack s) { return viento() ? AlambiqueEntity.da(s) > 0 : s.is(DekanterEntity.BASE); }

    /** Se traga lo que ha caido dentro; el de viento, ademas, atrae lo de alrededor. */
    void tragar(Level level) {
        BlockPos pos = worldPosition;
        AABB boca = new AABB(pos).setMinY(pos.getY() + .6).setMaxY(pos.getY() + 1.6);
        for (ItemEntity suelto : level.getEntitiesOfClass(ItemEntity.class, viento() ? boca.inflate(ATRAE) : boca, i -> i.isAlive() && canPlaceItem(0, i.getItem()))) {
            if (suelto.getBoundingBox().intersects(boca)) {
                ItemStack s = suelto.getItem().copy();
                if (Alchemie.meter(this, 0, s, false)) suelto.setItem(s);
                if (s.isEmpty()) suelto.discard();
            } else {
                Vec3 hacia = new Vec3(pos.getX() + .5, pos.getY() + 1.6, pos.getZ() + .5).subtract(suelto.position());
                suelto.setDeltaMovement(hacia.normalize().scale(.3).add(0, hacia.y > 0 ? .1 : 0, 0));
                suelto.needsSync = true;
            }
        }
    }

    static void tick(Level level, BlockPos pos, BlockState state, EmbudoEntity e) {
        if (level.getGameTime() % 5 != 0) return;
        e.tragar(level);
        if (level.getGameTime() % 10 == 0 && level.getBlockEntity(pos.below()) instanceof AlambiqueEntity a && a.pide(e.monton) && a.meter(e.monton, false)) {
            e.setChanged();
            ((ServerLevel) level).sendParticles(new DustParticleOptions((e.viento() ? Element.WIND : Element.SILBER).color, .8F),
                pos.getX() + .5, pos.getY() + .7, pos.getZ() + .5, 5, .2, .1, .2, 0);
            Dekanter.sonar(level, pos, SoundEvents.AMETHYST_BLOCK_CHIME);
        }
    }

    @Override public BlockEntity getContainerBlockEntity() { return this; }
    @Override public ItemStack getTheItem() { return monton; }
    @Override public void setTheItem(ItemStack s) {
        monton = s;
        setChanged();
    }

    @Override protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        if (!monton.isEmpty()) out.store("monton", ItemStack.CODEC, monton);
    }

    @Override protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        monton = in.read("monton", ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }
}
