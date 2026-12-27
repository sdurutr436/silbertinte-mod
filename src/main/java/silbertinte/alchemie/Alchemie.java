package silbertinte.alchemie;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.Element;
import silbertinte.Essenz;
import silbertinte.Registro;

/** Tinteros, Dekanter, cristales y esquirlas. */
public final class Alchemie {
    static RegistryObject<Dekanter> DEKANTER;
    static RegistryObject<BlockEntityType<DekanterEntity>> DEKANTER_ENTIDAD;

    public static void init() {
        Registro.objeto("tintero", p -> new Item(p.stacksTo(16)));
        for (Element e : Element.values())
            Registro.objeto("tinta_" + e.getSerializedName(), p -> new Item(p.durability(32)));

        DEKANTER = Registro.bloqueConObjeto("dekanter", Dekanter::new, BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_ORANGE).strength(1.5F).sound(SoundType.COPPER).noOcclusion()
            .lightLevel(s -> s.getValue(Dekanter.LIT) ? 13 : 0).pushReaction(PushReaction.IMMOVEABLE));
        DEKANTER_ENTIDAD = Registro.entidadBloque("dekanter", DekanterEntity::new, DEKANTER);

        List<Element> primarios = List.of(Element.values()).stream().filter(Element::primario).toList();
        for (Element e : primarios)
            Registro.<Block>bloqueConObjeto("kristall_" + e.getSerializedName(), Kristall::new, BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_LIGHT_BLUE).forceSolidOn().noOcclusion().sound(SoundType.AMETHYST_CLUSTER)
                .strength(1.5F).lightLevel(s -> 6).pushReaction(PushReaction.POPPED));
        for (Element e : primarios)
            Registro.objeto("splitter_" + e.getSerializedName(), Item::new);

        ItemTooltipEvent.BUS.addListener(Alchemie::ayuda);
        Registro.pruebas(PruebaAlchemie.class);
    }

    /** "Esencia: ..." en todo objeto que suelte alguna. */
    private static void ayuda(ItemTooltipEvent ev) {
        List<Element> esencias = Essenz.de(ev.getItemStack());
        if (esencias.isEmpty()) return;
        ev.getToolTip().add(Component.translatable("silbertinte.esencia", lista(esencias.stream().map(Element::nombre).toList()))
            .withStyle(ChatFormatting.GRAY));
    }

    static MutableComponent lista(List<MutableComponent> partes) {
        MutableComponent r = Component.empty();
        for (int i = 0; i < partes.size(); i++) {
            if (i > 0) r.append(", ");
            r.append(partes.get(i));
        }
        return r;
    }

    private Alchemie() {}
}
