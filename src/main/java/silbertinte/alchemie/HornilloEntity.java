package silbertinte.alchemie;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.ContainerSingleItem;
import net.minecraftforge.event.ForgeEventFactory;
import org.jspecify.annotations.Nullable;
import silbertinte.welt.mixin.BrewingStandMixin;

/** Una ranura de combustible y el fuego. Solo arde cuando alguien le pide calor. */
public class HornilloEntity extends BlockEntity implements ContainerSingleItem.BlockContainerSingleItem, WorldlyContainer {
    private ItemStack pieza = ItemStack.EMPTY;
    /** Ticks que le quedan al fuego. */
    private int fuego;

    public HornilloEntity(BlockPos pos, BlockState state) { super(Alchemie.HORNILLO_ENTIDAD.get(), pos, state); }

    /** Lo mismo que arde en un horno, menos la madera de plata: es demasiado escasa para quemarla sin querer. */
    static boolean combustible(ItemStack s) {
        return !s.isEmpty() && !s.is(DekanterEntity.BASE)
            && (s.has(DataComponents.COOKING_FUEL) || ForgeEventFactory.getItemBurnTime(s, 0, RecipeType.SMELTING) > 0);
    }

    /** Como AbstractFurnaceBlockEntity: gasta una pieza de esa ranura, deja el resto de fabricacion y dice cuanto dura. */
    static <T extends BlockEntity & Container> int quemar(ServerLevel level, T horno, int ranura) {
        ItemStack s = horno.getItem(ranura);
        if (s.isEmpty()) return 0;
        BlockPos pos = horno.getBlockPos();
        LootContext contexto = new LootContext.Builder(new LootParams.Builder(level)
            .withParameter(LootContextParams.BLOCK_STATE, horno.getBlockState())
            .withParameter(LootContextParams.BLOCK_ENTITY, horno)
            .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
            .withParameter(LootContextParams.CONTAINER, horno)
            .create(LootContextParamSets.CONTAINER_PROCESS)).create(Optional.empty());
        int vanilla = ResolvableInt.getFromItem(s, DataComponents.COOKING_FUEL, CookingFuel::burnTime, contexto, 0);
        int dura = ForgeEventFactory.getItemBurnTime(s, vanilla, RecipeType.SMELTING);
        if (dura <= 0) return 0;
        ItemStackTemplate resto = s.getCraftingRemainder();
        s.shrink(1);
        if (resto != null) {
            if (s.isEmpty()) horno.setItem(ranura, resto.create());
            else Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), resto.create());
        }
        horno.setChanged();
        return dura;
    }

    private HornilloBlock bloque() { return (HornilloBlock) getBlockState().getBlock(); }

    /** Lo que calienta el hornillo de esa posicion, encendiendolo si hace falta: 0 si no hay o no arde. */
    static int calor(ServerLevel level, BlockPos pos) {
        if (!(level.getBlockEntity(pos) instanceof HornilloEntity h)) return 0;
        if (h.fuego == 0 && !h.bloque().eterno) h.fuego = quemar(level, h, 0);
        return h.fuego > 0 || h.bloque().eterno ? h.bloque().potencia : 0;
    }

    static void tick(Level level, BlockPos pos, BlockState state, HornilloEntity h) {
        if (h.fuego > 0) {
            h.fuego--;
            h.setChanged();
        }
        long t = level.getGameTime();
        if (t % 10 == 0 && level.getBlockEntity(pos.above()) instanceof BrewingStandBlockEntity a) destilar((ServerLevel) level, pos, a);
        // se apaga con un respiro, para no parpadear entre una pieza y otra
        boolean arde = h.fuego > 0 || h.bloque().eterno;
        if (state.getValue(HornilloBlock.LIT) != arde && (arde || t % 20 == 15)) level.setBlockAndUpdate(pos, state.setValue(HornilloBlock.LIT, arde));
    }

    /** El fuego hace de polvo de blaze para el alambique de Minecraft. */
    private static void destilar(ServerLevel level, BlockPos pos, BrewingStandBlockEntity a) {
        BrewingStandMixin alambique = (BrewingStandMixin) a;
        if (alambique.getFuel() > 0 || alambique.getBrewTime() > 0 || !a.getItem(4).isEmpty() || !BrewingStandMixin.destilable(level, a)) return;
        int calor = calor(level, pos);
        if (calor == 0) return;
        alambique.setFuel(1);
        alambique.setSpeedMultiplier(calor);
        a.setChanged();
    }

    @Override public BlockEntity getContainerBlockEntity() { return this; }
    @Override public ItemStack getTheItem() { return pieza; }
    @Override public void setTheItem(ItemStack s) {
        pieza = s;
        setChanged();
    }
    @Override public boolean canPlaceItem(int i, ItemStack s) { return !bloque().eterno && combustible(s); }
    /** Solo sale lo que ya no arde, como el cubo vacio. */
    @Override public boolean canTakeItem(Container destino, int i, ItemStack s) { return !combustible(s); }
    @Override public int[] getSlotsForFace(Direction cara) { return new int[] {0}; }
    @Override public boolean canPlaceItemThroughFace(int i, ItemStack s, @Nullable Direction cara) { return canPlaceItem(i, s); }
    @Override public boolean canTakeItemThroughFace(int i, ItemStack s, Direction cara) { return !combustible(s); }

    @Override protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        if (!pieza.isEmpty()) out.store("pieza", ItemStack.CODEC, pieza);
        out.putInt("fuego", fuego);
    }

    @Override protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        pieza = in.read("pieza", ItemStack.CODEC).orElse(ItemStack.EMPTY);
        fuego = in.getIntOr("fuego", 0);
    }
}
