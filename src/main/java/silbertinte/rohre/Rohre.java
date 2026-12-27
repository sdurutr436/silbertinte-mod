package silbertinte.rohre;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.jspecify.annotations.Nullable;
import java.util.function.IntUnaryOperator;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import silbertinte.Essenz;
import silbertinte.Element;
import silbertinte.Liquido;
import silbertinte.Registro;
import silbertinte.Silbertinte;

/** Tuberias de cobre, valvula, filtro y botes de tinta. */
public final class Rohre {
    private static final DeferredRegister<DataComponentType<?>> COMPONENTES = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Silbertinte.ID);
    /** Contenido y etiqueta de un bote guardado como objeto. */
    public static final RegistryObject<DataComponentType<Glas>> GLAS = COMPONENTES.register("glas",
        () -> DataComponentType.<Glas>builder().persistent(Glas.CODEC).build());

    static RegistryObject<RohrBlock> ROHR;
    static RegistryObject<RohrventilBlock> VENTIL;
    static RegistryObject<RohrfilterBlock> FILTRO;
    static RegistryObject<TintenglasBlock> GLASBLOCK;
    static RegistryObject<DepositoBlock> DEPOSITO;
    static RegistryObject<BlockEntityType<TintenglasEntity>> GLAS_ENTIDAD;

    public static void init(BusGroup bus) {
        COMPONENTES.register(bus);
        ROHR = Registro.bloqueConObjeto("kupferrohr", RohrBlock::new, cobre());
        VENTIL = Registro.bloqueConObjeto("rohrventil", RohrventilBlock::new, cobre());
        FILTRO = Registro.bloqueConObjeto("rohrfilter", RohrfilterBlock::new, cobre());
        GLASBLOCK = Registro.bloque("tintenglas", TintenglasBlock::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.NONE).strength(.6F).sound(SoundType.GLASS).noOcclusion()
            .isViewBlocking((s, l, p, caja) -> false).isSuffocating((s, l, p) -> false).isRedstoneConductor((s, l, p) -> false));
        Registro.objeto("tintenglas", p -> new TintenglasItem(GLASBLOCK.get(), p.useBlockDescriptionPrefix()));
        DEPOSITO = Registro.bloque("deposito", DepositoBlock::new, cobre().strength(1.5F));
        Registro.objeto("deposito", p -> new TintenglasItem(DEPOSITO.get(), p.useBlockDescriptionPrefix()));
        GLAS_ENTIDAD = Registro.entidadBloque("tintenglas", TintenglasEntity::new, GLASBLOCK, DEPOSITO);
        Registro.pruebas(PruebaRohre.class);
    }

    private static BlockBehaviour.Properties cobre() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(1F).sound(SoundType.COPPER).noOcclusion();
    }

    /** El elemento de un tintero lleno, o null si no lo es. */
    public static @Nullable Element tinta(ItemStack s) { return de(s, "tinta_"); }

    static @Nullable Element de(ItemStack s, String prefijo) {
        if (s.isEmpty()) return null;
        for (Element e : Element.values()) {
            Item i = Registro.objeto(prefijo + e.getSerializedName());
            if (s.is(i)) return e;
        }
        return null;
    }

    /** El liquido que representa un objeto al etiquetar un bote o ajustar un filtro: una tinta, una esquirla o algo con agua. */
    static @Nullable Liquido liquido(ItemStack s) {
        if (agua(s) > 0) return Liquido.AGUA;
        Element tinta = tinta(s), e = tinta != null ? tinta : de(s, "splitter_");
        return e == null ? null : Liquido.de(e);
    }

    /** Un cubo de agua llena ocho tinteros. */
    public static final int CUBO = 64;

    /** El agua que trae un objeto, 0 si ninguna. */
    public static int agua(ItemStack s) {
        return s.is(Items.WATER_BUCKET) ? CUBO : s.is(Registro.objeto("tintero_agua")) ? Essenz.COSTE : 0;
    }

    /** Vacia el agua de la mano en un recipiente; recibir devuelve lo que le ha cabido. */
    public static boolean verterAgua(Level level, BlockPos pos, Player p, InteractionHand mano, IntUnaryOperator recibir) {
        ItemStack s = p.getItemInHand(mano);
        int n = agua(s);
        if (recibir.applyAsInt(n) <= 0) return false;
        if (!p.hasInfiniteMaterials()) {
            ItemStack vacio = new ItemStack(n == CUBO ? Items.BUCKET : Registro.objeto("tintero"));
            p.setItemInHand(mano, ItemUtils.createFilledResult(s, p, vacio));
        }
        level.playSound(null, pos, n == CUBO ? SoundEvents.BUCKET_EMPTY : SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, .8F, 1);
        return true;
    }

    /** Une de nuevo las tuberias de alrededor de una estructura, que cambia sin avisar a sus vecinos. */
    public static void refrescar(Level level, BlockPos centro) {
        for (BlockPos p : BlockPos.betweenClosed(centro.offset(-2, -2, -2), centro.offset(2, 2, 2))) {
            BlockState s = level.getBlockState(p);
            if (!(s.getBlock() instanceof RohrBlock r)) continue;
            BlockState nuevo = r.unir(s, level, p);
            if (nuevo != s) level.setBlock(p, nuevo, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
    }

    private Rohre() {}
}
