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
        for (Tipo t : Tipo.values())
            for (Tamano g : Tamano.values()) e.registerLayerDefinition(GolemRutas.capa(t, g), () -> GolemModelle.crear(GolemRutas.clave(t, g)));
        for (Muestra m : Muestra.values()) e.registerLayerDefinition(m.capa(), () -> GolemModelle.crear(m.clave()));
    }

    @SubscribeEvent
    public static void renderizadores(EntityRenderersEvent.RegisterRenderers e) {
        for (Tipo t : Tipo.values()) e.registerEntityRenderer(Golems.entidad(t), ctx -> new GolemPintor(ctx, t));
    }

    private GolemClient() {}
}
