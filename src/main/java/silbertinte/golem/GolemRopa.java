package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import silbertinte.Element;

final class GolemRopa extends RenderLayer<GolemEstado, GolemModelo> {
    private static final Identifier TELA = GolemRutas.textura("tracht"), LAMPARA = GolemRutas.textura("tracht_brillo");
    private final Tipo tipo;
    private final Map<Tracht, ModelPart> piezas = new EnumMap<>(Tracht.class);
    private final ModelPart cola;

    GolemRopa(RenderLayerParent<GolemEstado, GolemModelo> padre, ModelPart raiz, Tipo t) {
        super(padre);
        tipo = t;
        for (Tracht r : Tracht.values()) {
            ModelPart p = raiz.getChild(r.id());
            p.setPos(0, 0, 0);
            piezas.put(r, p);
        }
        cola = piezas.get(Tracht.SCHAL).getChild("cola");
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, float yRot, float xRot) {
        if (s.isInvisible) return;
        for (Tracht r : s.ropa) {
            pose.pushPose();
            colocar(pose, r, s);
            if (r == Tracht.SCHAL) cola.xRot = -.45F - .5F * Math.min(s.walkAnimationSpeed, 1) + Mth.sin(s.ageInTicks * .09F) * .06F;
            int color = r == Tracht.SCHAL ? ARGB.opaque((s.siegel == null ? Element.SILBER : s.element).color) : -1;
            nodos.submitModelPart(piezas.get(r), pose, RenderTypes.entityCutout(TELA), luz, LivingEntityRenderer.getOverlayCoords(s, 0), null, color, s.outlineColor);
            if (r == Tracht.GRUBENHELM && s.siegel != null)
                nodos.order(1).submitModelPart(piezas.get(r), pose, RenderTypes.eyes(LAMPARA), LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, null, 0xFFFFE2A0);
            pose.popPose();
        }
    }

    private void colocar(PoseStack pose, Tracht r, GolemEstado s) {
        GolemModelo m = getParentModel();
        boolean cabeza = r.hueco == EquipmentSlot.HEAD;
        float[] q = GolemModelle.ropa(m.cuerpo)[cabeza ? 0 : r == Tracht.RUCKSACK ? 1 : 2];
        m.root().translateAndRotate(pose);
        m.torso.translateAndRotate(pose);
        if (cabeza) m.cabeza.translateAndRotate(pose);
        if (cabeza && tipo == Tipo.LEHMLING) m.pieza("tapa").translateAndRotate(pose);
        pose.translate(q[0] / 16, q[1] / 16, q[2] / 16);
        pose.scale(q[3], r == Tracht.SCHAL && s.tamano == Tamano.DIMINUTO ? q[3] * .6F : q[3], q[3]);
    }
}
