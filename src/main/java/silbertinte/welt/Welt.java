package silbertinte.welt;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SpreadingSnowyBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.Entdeckung;
import silbertinte.Registro;

/** Bioma, arboles, tierra, cristales en el mundo y ateliers. */
public final class Welt {
    public static final ResourceKey<Biome> SILBERHAIN = ResourceKey.create(Registries.BIOME, Registro.id("silberhain"));

    public static final RegistryObject<RotatedPillarBlock> SILBERSTAMM = Registro.bloqueConObjeto("silberstamm",
        RotatedPillarBlock::new, madera(MapColor.QUARTZ));
    public static final RegistryObject<Block> SILBERBRETTER = Registro.bloqueConObjeto("silberbretter", Block::new, madera(MapColor.QUARTZ));

    public static final RegistryObject<LeavesBlock> HIMMELSLAUB = hojas("himmelslaub", MapColor.COLOR_LIGHT_BLUE, 7);
    public static final RegistryObject<LeavesBlock> CYANLAUB = hojas("cyanlaub", MapColor.COLOR_CYAN, 0);
    public static final RegistryObject<LeavesBlock> ELEKTROLAUB = hojas("elektrolaub", MapColor.COLOR_BLUE, 0);

    public static final RegistryObject<SaplingBlock> SILBERSETZLING = planton("silbersetzling", "silberbaum");
    public static final RegistryObject<SaplingBlock> RIESENEICHENSETZLING = planton("rieseneichensetzling", "rieseneiche");

    public static final RegistryObject<Block> BLAUERDE = Registro.bloqueConObjeto("blauerde", Block::new,
        BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.5F).sound(SoundType.GRAVEL));
    /** Como la hierba vanilla, pero se extiende sobre la tierra azul. */
    public static final RegistryObject<Block> BLAUGRAS = Registro.bloqueConObjeto("blaugras",
        p -> new SpreadingSnowyBlock(p, ResourceKey.create(Registries.BLOCK, Registro.id("blauerde"))) {},
        BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).randomTicks().strength(0.6F).sound(SoundType.GRASS));

    public static final RegistryObject<StructureType<Riesenbaum.Estructura>> TIPO_ARBOL =
        Registro.TIPOS_ESTRUCTURA.register("riesenbaum", () -> () -> Riesenbaum.Estructura.CODEC);
    public static final RegistryObject<StructurePieceType> PIEZA_ARBOL = Registro.PIEZAS.register("riesenbaum", () -> Riesenbaum.Pieza::new);

    static {
        Registro.COLOCACIONES.register("haine", () -> Riesenbaum.Colocacion.CODEC);
        Registro.COLOCACIONES.register("fuera_de_haine", () -> Haine.Fuera.CODEC);
        Registro.FILTROS.register("claro", () -> Riesenbaum.Claro.CODEC);
        Registro.RASGOS.register("blauer_boden", () -> BlauerBoden.CODEC);
        Registro.RASGOS.register("kristalle", () -> Kristalle.CODEC);
    }

    public static void init() {
        BlockEvent.BreakEvent.BUS.addListener(e -> {
            if (e.getState().is(SILBERSTAMM.get())) Entdeckung.descubrir(e.getPlayer(), "silberbaum");
        });
        Registro.pruebas(PruebaWelt.class);
        Registro.pruebas(PruebaHaine.class);
        Registro.pruebas(PruebaRiesenbaum.class);
    }

    private static BlockBehaviour.Properties madera(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava();
    }

    private static RegistryObject<LeavesBlock> hojas(String nombre, MapColor color, int luz) {
        return Registro.bloqueConObjeto(nombre, p -> new LeavesBlock(AmbientLeavesBlockSoundPlayer.noAmbientSound(), p),
            BlockBehaviour.Properties.of().mapColor(color).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion()
                .lightLevel(s -> luz).isValidSpawn((s, l, pos, t) -> false).isSuffocating((s, l, pos) -> false)
                .isViewBlocking((s, l, pos, caja) -> false).isRedstoneConductor((s, l, pos) -> false)
                .ignitedByLava().pushReaction(PushReaction.POPPED));
    }

    private static RegistryObject<SaplingBlock> planton(String nombre, String arbol) {
        ResourceKey<Feature> rasgo = ResourceKey.create(Registries.FEATURE, Registro.id(arbol));
        TreeGrower crecedor = new TreeGrower("silbertinte_" + arbol, WeightedList.of(rasgo), WeightedList.of(), WeightedList.of(), rasgo);
        return Registro.bloqueConObjeto(nombre, p -> new SaplingBlock(crecedor, p), BlockBehaviour.Properties.of()
            .mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.POPPED));
    }

    private Welt() {}
}
