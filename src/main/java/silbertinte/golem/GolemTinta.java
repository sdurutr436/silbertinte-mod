package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class GolemTinta extends RenderLayer<GolemEstado, GolemModelo> { // la tinta sujeta las piezas sueltas de quien la lleve
    private static final Identifier TINTA = GolemRutas.textura("tinta");
    private static final float LADO = 4, PUNTA = .28F; // pixeles del cubo, y lo que ocupa cada extremo grueso
    private static final Vector3f ARRIBA = new Vector3f(0, 1, 0);
    private final ModelPart cubo;

    GolemTinta(RenderLayerParent<GolemEstado, GolemModelo> padre, ModelPart raiz) {
        super(padre);
        cubo = raiz.getChild("tinta");
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, float yRot, float xRot) {
        if (s.siegel == null || s.isInvisible) return;
        GolemModelo m = getParentModel();
        for (Hilo h : m.hilos) tender(pose, nodos, luz, s, h, h.de().en(m), h.hasta().en(m));
    }

    private void tender(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, Hilo h, Vector3f a, Vector3f b) {
        Vector3f hacia = b.sub(a, new Vector3f());
        float largo = hacia.length() * 16, grosor = h.grosor();
        if (largo < .01F) return;
        pose.pushPose();
        pose.translate(a.x, a.y, a.z);
        pose.mulPose(new Matrix4f().rotation(new Quaternionf().rotationTo(ARRIBA, hacia)));
        tramo(pose, nodos, luz, s, 0, PUNTA * largo, grosor);
        tramo(pose, nodos, luz, s, PUNTA * largo, (1 - PUNTA) * largo, grosor * h.cintura(largo));
        tramo(pose, nodos, luz, s, (1 - PUNTA) * largo, largo, grosor);
        pose.popPose();
    }

    private void tramo(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, float de, float hasta, float grosor) {
        pose.pushPose();
        pose.translate(0, de / 16, 0);
        pose.scale(grosor / LADO, (hasta - de) / LADO, grosor / LADO);
        nodos.submitModelPart(cubo, pose, RenderTypes.entityCutout(TINTA), luz, LivingEntityRenderer.getOverlayCoords(s, 0), null, -1, s.outlineColor);
        pose.popPose();
    }
}
