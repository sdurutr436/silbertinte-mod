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
    private static final float ANCHO = 112, ALTO = 48, CELDA = 16;
    private final Identifier[] texturas;
    private final Tipo tipo;

    GolemBrillo(RenderLayerParent<GolemEstado, GolemModelo> padre, Tipo t) {
        super(padre);
        tipo = t;
        texturas = GolemRutas.texturas(t, "_brillo");
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, GolemEstado s, float yRot, float xRot) {
        if (s.siegel == null || !s.siegel.golem || s.isInvisible) return;
        int color = color(s);
        // en Forge, eyes() usa la luz que recibe
        nodos.order(1).submitModel(getParentModel(), s, pose, RenderTypes.eyes(texturas[s.tamano.ordinal()]), LightCoordsUtil.FULL_BRIGHT,
            OverlayTexture.NO_OVERLAY, color, null, s.outlineColor);
        sello(pose, nodos, s, color);
    }

    private static int color(GolemEstado s) { // late, y los oscuros se aclaran para que se lean
        int c = s.element.color, claro = Math.max(ARGB.red(c), Math.max(ARGB.green(c), ARGB.blue(c)));
        int vivo = ARGB.linearLerp(Math.max(0, (190 - claro) / 260F), ARGB.opaque(c), 0xFFFFFFFF);
        return ARGB.linearLerp((.85F + .15F * Mth.sin(s.ageInTicks * .1F)) * s.brasa(), 0xFF000000, vivo);
    }

    private void sello(PoseStack pose, SubmitNodeCollector nodos, GolemEstado s, int color) {
        pose.pushPose();
        getParentModel().torso.translateAndRotate(pose);
        getParentModel().sello.translateAndRotate(pose);
        float[] q = GolemModelle.sello(GolemRutas.clave(tipo, s.tamano));
        float r = q[0], celdas = q[1], v = q[2];
        float u = (s.siegel.ordinal() - Siegel.ERNTE.ordinal()) * CELDA;
        nodos.order(1).submitCustomGeometry(pose, RenderTypes.eyes(SELLOS), (p, b) -> {
            punto(p, b, r, -r, u + celdas, v, color);
            punto(p, b, -r, -r, u, v, color);
            punto(p, b, -r, r, u, v + celdas, color);
            punto(p, b, r, r, u + celdas, v + celdas, color);
        });
        pose.popPose();
    }

    private static void punto(PoseStack.Pose p, VertexConsumer b, float x, float y, float u, float v, int color) {
        b.addVertex(p, x, y, 0).setColor(color).setUv(u / ANCHO, v / ALTO).setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightCoordsUtil.FULL_BRIGHT).setNormal(p, 0, 0, -1);
    }
}
