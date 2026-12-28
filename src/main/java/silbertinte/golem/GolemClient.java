package silbertinte.golem;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import silbertinte.Silbertinte;

@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class GolemClient {
    @SubscribeEvent
    public static void capas(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(GolemRutas.ROPA, GolemModelle::tracht);
        e.registerLayerDefinition(GolemRutas.TINTA, GolemModelle::tinta);
        for (Variante v : Variante.values()) e.registerLayerDefinition(GolemRutas.capa(v), () -> GolemModelle.crear(v.modelo));
        for (Tipo t : Tipo.values())
            for (Tamano g : Tamano.values()) e.registerLayerDefinition(GolemRutas.capa(t, g), () -> GolemModelle.crear(GolemRutas.clave(t, g)));
    }

    @SubscribeEvent
    public static void renderizadores(EntityRenderersEvent.RegisterRenderers e) {
        for (Tipo t : Tipo.values()) e.registerEntityRenderer(Golems.entidad(t), ctx -> new GolemPintor(ctx, t));
    }

    private GolemClient() {}
}
