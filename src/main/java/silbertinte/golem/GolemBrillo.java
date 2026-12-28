package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import silbertinte.Siegel;

final class GolemBrillo extends RenderLayer<GolemEstado, GolemModelo> { // ojos, juntas y sello
    private static final Identifier SELLOS = GolemRutas.textura("siegel"); // medidas de hoja_sellos() en golem.py
    private static final Identifier HALO = GolemRutas.textura("halo");
    private static final float ANCHO = 112, ALTO = 48, CELDA = 16, EXTENDIDO = 2.6F, DELANTE = .01F;

    GolemBrillo(RenderLayerParent<GolemEstado, GolemModelo> padre) { super(padre); }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, float yRot, float xRot) {
        if (s.siegel == null || !s.siegel.golem || s.isInvisible) return;
        int color = color(s, getParentModel().brasa(s));
        // en Forge, eyes() usa la luz que recibe
        nodos.order(1).submitModel(getParentModel(), s, pose, RenderTypes.eyes(getParentModel().brillo), LightCoordsUtil.FULL_BRIGHT,
            OverlayTexture.NO_OVERLAY, color, null, s.outlineColor);
        sello(pose, nodos, s, color(s, s.pecho() * Math.max(0, 1 - 2 * s.muerte)));
    }

    private static int color(GolemEstado s, float fuerza) { // late, y los oscuros se aclaran para que se lean
        int c = s.element.color, claro = Math.max(ARGB.red(c), Math.max(ARGB.green(c), ARGB.blue(c)));
        int vivo = ARGB.linearLerp(Math.max(0, (190 - claro) / 260F), ARGB.opaque(c), 0xFFFFFFFF);
        return ARGB.color(Math.round(255 * fuerza), ARGB.linearLerp(.85F + .15F * Mth.sin(s.ageInTicks * .1F), 0xFF000000, vivo)); // se apaga con el alfa: en negro mancharia
    }

    private void sello(PoseStack pose, SubmitNodeCollector nodos, GolemEstado s, int color) {
        pose.pushPose();
        getParentModel().irAlSello(pose);
        float[] q = GolemModelle.sello(getParentModel().cuerpo);
        float r = q[0], celdas = q[1], v = q[2];
        float u = (s.siegel.ordinal() - Siegel.ERNTE.ordinal()) * CELDA;
        if (s.pliegue > 0) cuadro(pose, nodos, 1, HALO, r * EXTENDIDO, 0, 0, 1, 1, ARGB.color(Math.round(ARGB.alpha(color) * s.pliegue), color)); // en reposo ilumina el pecho entero
        pose.translate(0, 0, -DELANTE); // si no, la luz lo tapa
        cuadro(pose, nodos, 2, SELLOS, r, u / ANCHO, v / ALTO, (u + celdas) / ANCHO, (v + celdas) / ALTO, ARGB.color(ARGB.alpha(color), ARGB.linearLerp(s.pliegue * .8F, color, 0xFFFFFFFF)));
        pose.popPose();
    }

    private static void cuadro(PoseStack pose, SubmitNodeCollector nodos, int orden, Identifier textura, float r, float u0, float v0, float u1, float v1, int color) {
        nodos.order(orden).submitCustomGeometry(pose, RenderTypes.eyes(textura), (p, b) -> {
            punto(p, b, r, -r, u1, v0, color);
            punto(p, b, -r, -r, u0, v0, color);
            punto(p, b, -r, r, u0, v1, color);
            punto(p, b, r, r, u1, v1, color);
        });
    }

    private static void punto(PoseStack.Pose p, VertexConsumer b, float x, float y, float u, float v, int color) {
        b.addVertex(p, x, y, 0).setColor(color).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightCoordsUtil.FULL_BRIGHT).setNormal(p, 0, 0, -1);
    }
}
