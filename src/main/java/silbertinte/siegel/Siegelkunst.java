package silbertinte.siegel;

import net.minecraft.world.item.component.ItemLore;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import java.util.List;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.registries.RegistryObject;
import silbertinte.Netz;
import silbertinte.Registro;

public final class Siegelkunst {
    static RegistryObject<SpurBlock> spur;
    static RegistryObject<BlockEntityType<SpurEntidad>> spurEntidad;

    public static void init() {
        Registro.objeto("feder", p -> new Feder(p.stacksTo(1)
            .component(DataComponents.LORE, new ItemLore(List.of(Component.translatable("item.silbertinte.feder.ayuda"))))));
        Registro.objeto("weissfeder", p -> new Feder(p.stacksTo(1).fireResistant().rarity(net.minecraft.world.item.Rarity.EPIC)));
        Registro.objeto("siegelpapier", p -> new SiegelPapier(p.durability(SiegelPapier.USOS)));
        Registro.objeto("klecks", p -> new Klecks(p.stacksTo(16)));
        Registro.objeto("siegelseite", p -> new SiegelSeite(p.stacksTo(16)));
        Registro.objeto("alltagsseite", p -> new AlltagsSeite(p.stacksTo(1)));
        Registro.objeto("omelett", p -> new net.minecraft.world.item.Item(p.food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(4).saturationModifier(.6F).build())));
        net.minecraftforge.event.LootTableLoadEvent.BUS.addListener(e -> { AlltagsSeite.botin(e); });
        Registro.objeto("carboncillo", p -> new Feder(p.durability(16)));
        Registro.objeto("plumin", p -> new Feder(p.stacksTo(1)));
        Registro.objeto("kristallast", p -> new Kristallstab(p.durability(Kristallstab.RAMA + 1), -1));
        Registro.objeto("kristallstab", p -> new Kristallstab(p.durability(Kristallstab.CARGA + 1), 1));
        Registro.objeto("silberstab", p -> new Kristallstab(p.durability(Kristallstab.VARA + 1).rarity(net.minecraft.world.item.Rarity.RARE), 3));
        spur = Registro.bloque("spur", SpurBlock::new, BlockBehaviour.Properties.of()
            .noCollision().instabreak().noOcclusion().sound(SoundType.WOOL).pushReaction(PushReaction.POPPED).noLootTable());
        spurEntidad = Registro.entidadBloque("spur", SpurEntidad::new, spur);

        Netz.CANAL.messageBuilder(Dibujo.Abrir.class, NetworkDirection.PLAY_TO_CLIENT)
            .encoder(Dibujo.Abrir::escribir).decoder(Dibujo.Abrir::leer)
            .consumerMainThread((m, ctx) -> SiegelClient.abrir(m)).add();
        Netz.CANAL.messageBuilder(Dibujo.Trazo.class, NetworkDirection.PLAY_TO_SERVER)
            .encoder(Dibujo.Trazo::escribir).decoder(Dibujo.Trazo::leer)
            .consumerMainThread((m, ctx) -> {
                if (ctx.getSender() != null) Dibujo.recibir(ctx.getSender(), m);
            }).add();
        Netz.CANAL.messageBuilder(Dibujo.Inscribir.class, NetworkDirection.PLAY_TO_CLIENT)
            .encoder(Dibujo.Inscribir::escribir).decoder(Dibujo.Inscribir::leer)
            .consumerMainThread((m, ctx) -> SiegelClient.abrir(m)).add();
        Netz.CANAL.messageBuilder(Dibujo.Grabar.class, NetworkDirection.PLAY_TO_SERVER)
            .encoder(Dibujo.Grabar::escribir).decoder(Dibujo.Grabar::leer)
            .consumerMainThread((m, ctx) -> {
                if (ctx.getSender() != null) Dibujo.grabar(ctx.getSender(), m);
            }).add();

        TickEvent.ServerTickEvent.Post.BUS.addListener(e -> Repeticion.tick());
        ServerStoppedEvent.BUS.addListener(e -> {
            Repeticion.olvidar();
            Zwilling.olvidar();
        });

        Registro.pruebas(PruebaSiegel.class);
        Registro.pruebas(PruebaInschrift.class);
        Registro.pruebas(PruebaRandSiegel.class);
        Registro.pruebas(PruebaAlltag.class);
    }

    private Siegelkunst() {}
}
