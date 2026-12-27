package silbertinte.struktur;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jspecify.annotations.Nullable;
import silbertinte.Silbertinte;

/** Dibuja el objeto que flota en el centro del Klangkreis. */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class StrukturClient {
    @SubscribeEvent
    public static void renderizadores(EntityRenderersEvent.RegisterRenderers e) {
        e.registerBlockEntityRenderer(Strukturen.klangEntidad.get(), Flotante::new);
    }

    static final class Estado extends BlockEntityRenderState {
        final ItemStackRenderState objeto = new ItemStackRenderState();
        float tiempo;
    }

    static final class Flotante implements BlockEntityRenderer<KlangkreisEntity, Estado> {
        private final ItemModelResolver modelos;

        Flotante(BlockEntityRendererProvider.Context c) { modelos = c.itemModelResolver(); }

        @Override public Estado createRenderState() { return new Estado(); }

        @Override
        public void extractRenderState(KlangkreisEntity be, Estado estado, float parcial, Vec3 camara,
                ModelFeatureRenderer.@Nullable CrumblingOverlay rotura) {
            BlockEntityRenderer.super.extractRenderState(be, estado, parcial, camara, rotura);
            modelos.updateForTopItem(estado.objeto, be.getItem(0), ItemDisplayContext.GROUND, be.getLevel(), null, 0);
            estado.tiempo = be.getLevel() == null ? 0 : be.getLevel().getGameTime() % 24000 + parcial;
        }

        @Override
        public void submit(Estado estado, PoseStack pila, SubmitNodeCollector nodos, CameraRenderState camara) {
            if (estado.objeto.isEmpty()) return;
            pila.pushPose();
            pila.translate(.5F, 1 + .1F * Mth.sin(estado.tiempo / 10), .5F);
            pila.rotateDegrees(Axis.YP, estado.tiempo * 3);
            pila.scale(1.8F, 1.8F, 1.8F);
            estado.objeto.submit(pila, nodos, estado.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            pila.popPose();
        }
    }
}
