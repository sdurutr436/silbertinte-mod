package silbertinte.golem;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/** Agranda un golem en la mesa: con 2, 4, 6 u 8 de su material pasa al tamano siguiente y conserva todo lo demas. */
public final class Crecer extends CustomRecipe {
    private static final MapCodec<Crecer> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Ingredient.CODEC.fieldOf("golem").forGetter(r -> r.golem),
        Ingredient.CODEC.fieldOf("material").forGetter(r -> r.material)).apply(i, Crecer::new));
    private static final StreamCodec<RegistryFriendlyByteBuf, Crecer> RED = StreamCodec.composite(
        Ingredient.CONTENTS_STREAM_CODEC, r -> r.golem, Ingredient.CONTENTS_STREAM_CODEC, r -> r.material, Crecer::new);
    public static final RecipeSerializer<Crecer> SERIALIZADOR = new RecipeSerializer<>(CODEC, RED);

    private final Ingredient golem, material;

    private Crecer(Ingredient golem, Ingredient material) {
        this.golem = golem;
        this.material = material;
    }

    @Override public boolean matches(CraftingInput mesa, Level level) { return !assemble(mesa).isEmpty(); }

    @Override
    public ItemStack assemble(CraftingInput mesa) {
        ItemStack figura = ItemStack.EMPTY;
        int n = 0;
        for (ItemStack s : mesa.items()) {
            if (s.isEmpty()) continue;
            if (material.test(s)) n++;
            else if (figura.isEmpty() && golem.test(s)) figura = s;
            else return ItemStack.EMPTY;
        }
        if (!(figura.getItem() instanceof GolemItem g)) return ItemStack.EMPTY;
        int sigue = g.tamano(figura).ordinal() + 1;
        return sigue < Tamano.values().length && n == sigue * 2 ? g.con(figura.copyWithCount(1), Tamano.values()[sigue]) : ItemStack.EMPTY;
    }

    @Override public RecipeSerializer<Crecer> getSerializer() { return SERIALIZADOR; }
}
