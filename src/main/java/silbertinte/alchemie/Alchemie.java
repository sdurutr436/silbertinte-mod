package silbertinte.alchemie;

import silbertinte.buch.Reisebuch.Kategorie;
import net.minecraftforge.event.brewing.PlayerBrewedPotionEvent;
import silbertinte.Entdeckung;
import silbertinte.Estudio;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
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

public final class Alchemie {
    static RegistryObject<Dekanter> DEKANTER;
    static RegistryObject<BlockEntityType<DekanterEntity>> DEKANTER_ENTIDAD;
    static RegistryObject<AlambiqueBlock> ALAMBIQUE;
    static RegistryObject<BlockEntityType<HornilloEntity>> HORNILLO_ENTIDAD;
    static RegistryObject<BlockEntityType<AlambiqueEntity>> ALAMBIQUE_ENTIDAD;
    static RegistryObject<BlockEntityType<EmbudoEntity>> EMBUDO_ENTIDAD;
    static RegistryObject<BlockEntityType<BombaEntity>> BOMBA_ENTIDAD;

    public static void init() {
        Registro.objeto("tintero", p -> new Tintero(p.stacksTo(16)));
        Registro.objeto("tintero_agua", p -> new Item(p.stacksTo(16)));
        Registro.objeto("tinta_comun", p -> new Item(p.stacksTo(16)));
        for (Element e : Element.values())
            Registro.objeto("tinta_" + e.getSerializedName(), p -> new Item(p.durability(32)));

        Registro.objeto("llave_magica", p -> new LlaveMagica(p.stacksTo(1)));
        piezas();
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
        PlayerBrewedPotionEvent.BUS.addListener(e -> {
            boolean plata = e.getStack().is(Registro.objeto("tinta_silber"));
            if (plata) Entdeckung.descubrir(e.getEntity(), "silbertinte");
            if (plata || e.getStack().is(Registro.objeto("tinta_comun"))) Estudio.practicar(e.getEntity(), Kategorie.TINTAS, plata ? 3 : 1);
        });
        Registro.pruebas(PruebaAlchemie.class);
        Registro.pruebas(PruebaCobre.class);
    }

    private static BlockBehaviour.Properties cobre() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(1.5F).sound(SoundType.COPPER).noOcclusion();
    }

    private static RegistryObject<HornilloBlock> hornillo(String id, int potencia, boolean eterno, int luz) {
        return Registro.bloqueConObjeto(id, p -> new HornilloBlock(p, potencia, eterno), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)
            .strength(2).sound(SoundType.STONE).noOcclusion().lightLevel(s -> s.getValue(HornilloBlock.LIT) ? luz : 0));
    }

    private static RegistryObject<BombaBlock> bomba(BombaBlock.Tipo t) {
        return Registro.bloqueConObjeto(t.name().toLowerCase(java.util.Locale.ROOT), p -> new BombaBlock(p, t), cobre());
    }

    private static void piezas() {
        HORNILLO_ENTIDAD = Registro.entidadBloque("hornillo", HornilloEntity::new,
            hornillo("hornillo", 1, false, 13), hornillo("hornillo_brasas", 2, false, 14), hornillo("hornillo_eterno", 2, true, 15));
        ALAMBIQUE = Registro.bloqueConObjeto("alambique", AlambiqueBlock::new, cobre());
        ALAMBIQUE_ENTIDAD = Registro.entidadBloque("alambique", AlambiqueEntity::new, ALAMBIQUE);
        EMBUDO_ENTIDAD = Registro.entidadBloque("embudo", EmbudoEntity::new,
            Registro.bloqueConObjeto("embudo", p -> new EmbudoBlock(p, false), cobre()), Registro.bloqueConObjeto("embudo_viento", p -> new EmbudoBlock(p, true), cobre()));
        Registro.bloqueConObjeto("grifo", GrifoBlock::new, cobre().strength(.5F).pushReaction(PushReaction.POPPED));
        BOMBA_ENTIDAD = Registro.entidadBloque("bomba", BombaEntity::new, bomba(BombaBlock.Tipo.EXTRACTOR), bomba(BombaBlock.Tipo.BOMBA), bomba(BombaBlock.Tipo.MANANTIAL));
        Registro.bloqueConObjeto("cristal_de_agua", CristalAguaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
            .strength(3).sound(SoundType.COPPER).lightLevel(s -> s.getValue(CristalAguaBlock.ACTIVO) ? 7 : 0));
    }

    static boolean meter(Container c, int i, ItemStack s, boolean infinito) {
        ItemStack dentro = c.getItem(i);
        if (!dentro.isEmpty() && !ItemStack.isSameItemSameComponents(dentro, s)) return false;
        int n = Math.min(s.getCount(), s.getMaxStackSize() - dentro.getCount());
        if (n <= 0) return false;
        c.setItem(i, s.copyWithCount(dentro.getCount() + n));
        if (!infinito) s.shrink(n);
        return true;
    }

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
