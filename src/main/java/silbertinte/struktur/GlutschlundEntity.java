package silbertinte.struktur;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/** Horno de brasas: traga lo que se le lanza y lo funde por lotes, sin combustible. */
public final class GlutschlundEntity extends KernEntity {
    static final int LOTE = 16, TIEMPO = 80;
    /** Marca de lo recien fundido, para no volver a tragarlo (piedra lisa, etc.). */
    private static final String FUNDIDO = "silbertinte_fundido";
    private int progreso;

    GlutschlundEntity(BlockPos pos, BlockState state) { super(Strukturen.glutEntidad.get(), pos, state, 9); }

    private ItemStack resultado(ItemStack s) {
        if (s.isEmpty() || !(level instanceof ServerLevel servidor)) return ItemStack.EMPTY;
        SingleRecipeInput entrada = new SingleRecipeInput(s);
        return servidor.recipeAccess().getRecipeFor(RecipeType.SMELTING, entrada, servidor)
            .map(r -> r.value().assemble(entrada)).orElse(ItemStack.EMPTY);
    }

    @Override public boolean canPlaceItem(int i, ItemStack s) { return !resultado(s).isEmpty(); }

    private Direction frente() { return getBlockState().getValue(KernBlock.FRENTE); }

    @Override
    void tick(ServerLevel level) {
        super.tick(level);
        if (level.getGameTime() % 10 == 0) tragar(level);
        if (isEmpty()) {
            progreso = 0;
            return;
        }
        Direction f = frente();
        if (progreso % 5 == 0)
            level.sendParticles(ParticleTypes.FLAME, worldPosition.getX() + .5 + f.getStepX() * 1.55, worldPosition.getY() + .1,
                worldPosition.getZ() + .5 + f.getStepZ() * 1.55, 4, .25, .15, .25, .01);
        if (++progreso >= TIEMPO) {
            progreso = 0;
            fundir(level);
        }
    }

    /** Recoge los objetos sueltos en la estructura, encima de ella y delante de la boca. */
    private void tragar(ServerLevel level) {
        Direction f = frente();
        AABB zona = new AABB(worldPosition).inflate(1).expandTowards(f.getStepX(), 1, f.getStepZ());
        for (ItemEntity e : level.getEntitiesOfClass(ItemEntity.class, zona, e -> e.isAlive() && !e.entityTags().contains(FUNDIDO))) {
            ItemStack s = e.getItem().copy();
            if (resultado(s).isEmpty()) continue;
            for (int i = 0; i < ranuras.size() && !s.isEmpty(); i++) {
                ItemStack r = ranuras.get(i);
                if (r.isEmpty()) ranuras.set(i, s.split(s.getCount()));
                else if (ItemStack.isSameItemSameComponents(r, s)) r.grow(s.split(r.getMaxStackSize() - r.getCount()).getCount());
            }
            if (s.getCount() == e.getItem().getCount()) continue;
            level.playSound(null, worldPosition, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, .4F, 1.3F);
            if (s.isEmpty()) e.discard();
            else e.setItem(s);
            setChanged();
        }
    }

    private void fundir(ServerLevel level) {
        int queda = LOTE;
        for (ItemStack s : ranuras) {
            ItemStack r = resultado(s);
            if (r.isEmpty() || queda == 0) continue;
            int n = Math.min(queda, s.getCount());
            queda -= n;
            s.shrink(n);
            escupir(level, r, r.getCount() * n);
            var pepita = r.is(Items.IRON_INGOT) ? Items.IRON_NUGGET : r.is(Items.GOLD_INGOT) ? Items.GOLD_NUGGET
                : r.is(Items.COPPER_INGOT) ? Items.COPPER_NUGGET : null;
            if (pepita != null) {
                int extra = 0;
                for (int i = 0; i < n; i++) if (level.getRandom().nextInt(4) == 0) extra++;
                escupir(level, new ItemStack(pepita), extra);
            }
        }
        setChanged();
        level.playSound(null, worldPosition, SoundEvents.BLASTFURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 2, .8F);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, worldPosition.getX() + .5, worldPosition.getY() + 2.4, worldPosition.getZ() + .5, 15, .2, .3, .2, .02);
    }

    private void escupir(ServerLevel level, ItemStack tipo, int cantidad) {
        Direction f = frente();
        while (cantidad > 0) {
            ItemStack s = tipo.copyWithCount(Math.min(cantidad, tipo.getMaxStackSize()));
            cantidad -= s.getCount();
            ItemEntity e = new ItemEntity(level, worldPosition.getX() + .5 + f.getStepX() * 1.8, worldPosition.getY() - .2,
                worldPosition.getZ() + .5 + f.getStepZ() * 1.8, s, f.getStepX() * .15, .15, f.getStepZ() * .15);
            e.addTag(FUNDIDO);
            e.setDefaultPickUpDelay();
            level.addFreshEntity(e);
        }
    }
}
