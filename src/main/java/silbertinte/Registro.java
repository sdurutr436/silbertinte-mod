package silbertinte;

import com.mojang.serialization.MapCodec;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraftforge.gametest.ForgeGameTestHooks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.golem.GolemItem;
import silbertinte.golem.Tamano;

/** Registros y ayudas compartidas. Cada modulo registra lo suyo con estos metodos. */
public final class Registro {
    public static final DeferredRegister<Block> BLOQUES = DeferredRegister.create(ForgeRegistries.BLOCKS, Silbertinte.ID);
    public static final DeferredRegister<Item> OBJETOS = DeferredRegister.create(ForgeRegistries.ITEMS, Silbertinte.ID);
    public static final DeferredRegister<EntityType<?>> ENTIDADES = DeferredRegister.create(Registries.ENTITY_TYPE, Silbertinte.ID);
    public static final DeferredRegister<BlockEntityType<?>> ENTIDADES_BLOQUE = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Silbertinte.ID);
    public static final DeferredRegister<MapCodec<? extends Feature>> RASGOS = DeferredRegister.create(Registries.FEATURE_TYPE, Silbertinte.ID);
    public static final DeferredRegister<StructureType<?>> TIPOS_ESTRUCTURA = DeferredRegister.create(Registries.STRUCTURE_TYPE, Silbertinte.ID);
    public static final DeferredRegister<StructurePieceType> PIEZAS = DeferredRegister.create(Registries.STRUCTURE_PIECE, Silbertinte.ID);
    public static final DeferredRegister<MapCodec<? extends StructurePlacement>> COLOCACIONES = DeferredRegister.create(Registries.STRUCTURE_PLACEMENT, Silbertinte.ID);
    public static final DeferredRegister<MapCodec<? extends PlacementModifier>> FILTROS = DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, Silbertinte.ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECETAS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Silbertinte.ID);
    private static final DeferredRegister<DataComponentType<?>> COMPONENTES = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Silbertinte.ID);
    private static final DeferredRegister<CreativeModeTab> PESTANAS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Silbertinte.ID);

    private static final DeferredRegister<Consumer<GameTestHelper>> PRUEBAS = DeferredRegister.create(Registries.TEST_FUNCTION, Silbertinte.ID);

    /** Elemento de un sello dibujado o de una varita. */
    public static final RegistryObject<DataComponentType<Element>> ELEMENTO = COMPONENTES.register("element",
        () -> DataComponentType.<Element>builder().persistent(Element.CODEC).build());
    /** Sello de un papel dibujado, de una pagina o el elegido en una varita. */
    public static final RegistryObject<DataComponentType<Siegel>> SIEGEL = COMPONENTES.register("siegel",
        () -> DataComponentType.<Siegel>builder().persistent(Siegel.CODEC).build());

    /** Randzeichen de un papel dibujado. Sin componente = sin marcas. */
    public static final RegistryObject<DataComponentType<List<Rand>>> RAND = COMPONENTES.register("rand",
        () -> DataComponentType.<List<Rand>>builder().persistent(Rand.CODEC).build());

    /** Hechizo cotidiano de una pagina suelta. */
    public static final RegistryObject<DataComponentType<Alltag>> ALLTAG = COMPONENTES.register("alltag",
        () -> DataComponentType.<Alltag>builder().persistent(Alltag.CODEC).build());

    /** Tamano de la figura de un golem. Sin componente = el habitual de su tipo. */
    public static final RegistryObject<DataComponentType<Tamano>> TAMANO = COMPONENTES.register("tamano",
        () -> DataComponentType.<Tamano>builder().persistent(Tamano.CODEC).build());

    static {
        PESTANAS.register("silbertinte", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.silbertinte"))
            .icon(() -> new ItemStack(objeto("reisebuch")))
            .displayItems((params, salida) -> {
                OBJETOS.getEntries().forEach(o -> {
                    if (o.get() instanceof GolemItem g) g.tamanos().forEach(salida::accept);
                    else salida.accept(o.get());
                });
                for (Alltag a : Alltag.values()) {
                    ItemStack pagina = new ItemStack(objeto("alltagsseite"));
                    pagina.set(ALLTAG.get(), a);
                    salida.accept(pagina);
                }
            })
            .build());
    }

    public static Identifier id(String ruta) { return Identifier.fromNamespaceAndPath(Silbertinte.ID, ruta); }

    /** Registra un objeto. La fabrica recibe unas Properties que ya llevan el id. */
    public static <T extends Item> RegistryObject<T> objeto(String nombre, Function<Item.Properties, T> fabrica) {
        return OBJETOS.register(nombre, () -> fabrica.apply(new Item.Properties().setId(OBJETOS.key(nombre))));
    }

    /** Registra un bloque sin objeto. */
    public static <T extends Block> RegistryObject<T> bloque(String nombre, Function<BlockBehaviour.Properties, T> fabrica, BlockBehaviour.Properties props) {
        return BLOQUES.register(nombre, () -> fabrica.apply(props.setId(BLOQUES.key(nombre))));
    }

    /** Registra un bloque y su objeto. */
    public static <T extends Block> RegistryObject<T> bloqueConObjeto(String nombre, Function<BlockBehaviour.Properties, T> fabrica, BlockBehaviour.Properties props) {
        RegistryObject<T> b = bloque(nombre, fabrica, props);
        objeto(nombre, p -> new BlockItem(b.get(), p.useBlockDescriptionPrefix()));
        return b;
    }

    public static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> entidadBloque(String nombre, BiFunction<BlockPos, BlockState, T> fabrica, RegistryObject<?>... bloques) {
        return ENTIDADES_BLOQUE.register(nombre, () -> new BlockEntityType<>(fabrica::apply,
            Arrays.stream(bloques).map(b -> (Block) b.get()).collect(Collectors.toSet())));
    }

    /** Busca un objeto del mod por id. Asi un modulo usa cosas de otro sin depender de sus clases. */
    public static Item objeto(String nombre) { return ForgeRegistries.ITEMS.getValue(id(nombre)); }

    public static Block bloque(String nombre) { return ForgeRegistries.BLOCKS.getValue(id(nombre)); }

    /** Registra los metodos @GameTest de una clase. El JSON de cada prueba lo escribe herramientas/unir.py. */
    public static void pruebas(Class<?> clase) {
        if (ForgeGameTestHooks.isGametestEnabled())
            ForgeGameTestHooks.gatherTests(clase, null).forEach((id, ref) -> PRUEBAS.register(id.getPath(), ref::consumer));
    }

    static void init(BusGroup bus) {
        PRUEBAS.register(bus);
        BLOQUES.register(bus);
        OBJETOS.register(bus);
        ENTIDADES.register(bus);
        ENTIDADES_BLOQUE.register(bus);
        RASGOS.register(bus);
        TIPOS_ESTRUCTURA.register(bus);
        PIEZAS.register(bus);
        COLOCACIONES.register(bus);
        FILTROS.register(bus);
        COMPONENTES.register(bus);
        RECETAS.register(bus);
        PESTANAS.register(bus);
    }

    private Registro() {}
}
