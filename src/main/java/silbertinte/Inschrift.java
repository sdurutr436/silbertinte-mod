package silbertinte;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public enum Inschrift {
    LLAVE_MAGICA("cobre", Element.SILBER, 4, 1, 0, 4, 2, 4, 7),
    GRIFO("cobre", Element.SILBER, 4, 2, 3, 5, 8),
    ALAMBIQUE("cobre", Element.SILBER, 8, 0, 1, 3, 6, 8, 5, 1),
    EMBUDO("cobre", Element.SILBER, 8, 0, 7, 4, 0, 2, 4),
    EXTRACTOR("cobre", Element.SILBER, 8, 0, 6, 8, 7, 1, 2),
    CRISTAL_DE_AGUA("cobre", Element.WASSER, 12, 0, 1, 3, 7, 5, 1),
    HORNILLO_BRASAS("hornillo", Element.FEUER, 12, 0, 7, 3, 1, 5, 7, 4),
    EMBUDO_VIENTO("embudo", Element.WIND, 12, 0, 3, 0, 2, 5, 4),
    DEPOSITO("tintenglas", Element.ERDE, 12, 0, 0, 6, 8, 2, 5, 3),
    DEKANTER("alambique", Element.ORDNUNG, 16, 0, 0, 2, 8, 6, 0),
    HORNILLO_ETERNO("hornillo_brasas", Element.BLITZ, 24, 0, 1, 3, 5, 7),
    BOMBA("extractor", Element.METALL, 24, 0, 0, 2, 8, 6, 0, 8),
    MANANTIAL("cristal_de_agua", Element.LEBEN, 24, 0, 3, 7, 5, 1, 3, 5);

    public final String base; // "cobre" = bloque de cobre en cualquier estado
    public final Element tinta;
    public final int coste; // en trazos
    public final int cantidad; // 0 = el bloque se transforma en su sitio
    public final List<Integer> trazo;

    Inschrift(String base, Element tinta, int coste, int cantidad, Integer... trazo) {
        this.base = base;
        this.tinta = tinta;
        this.coste = coste;
        this.cantidad = cantidad;
        this.trazo = List.of(trazo);
    }

    public String id() { return name().toLowerCase(Locale.ROOT); }

    public String entrada() { return "cobre/" + id(); }

    public ItemStack objeto() { return new ItemStack(Registro.objeto(id())); }

    public MutableComponent nombre() { return Component.empty().append(objeto().getHoverName()); }

    public static List<Inschrift> para(BlockState s) {
        String id = Blocks.COPPER_BLOCK.asList().contains(s.getBlock()) ? "cobre"
            : s.getBlock().builtInRegistryHolder().key().identifier().toString().replace(Silbertinte.ID + ":", "");
        return Arrays.stream(values()).filter(i -> i.base.equals(id)).toList();
    }

    public static @Nullable Inschrift deTrazo(BlockState s, List<Integer> t) { // null si no hay ninguna
        if (!Siegel.valido(t)) return null;
        return para(s).stream().filter(i -> Siegel.lineas(i.trazo).equals(Siegel.lineas(t))).findFirst().orElse(null);
    }
}
