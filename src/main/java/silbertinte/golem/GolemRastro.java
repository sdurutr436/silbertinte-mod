package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;

final class GolemRastro { // manchas planas en el suelo, en los ejes del mundo
    private static final Identifier MANCHA = GolemRutas.textura("rastro");
    private static final float ANCHO = .62F, CUARTO = Mth.HALF_PI;

    static void pintar(GolemEstado s, PoseStack pose, SubmitNodeCollector nodos) {
        if (s.rastro.isEmpty() || s.isInvisible) return;
        float r = s.tamano.ancho * ANCHO;
        nodos.submitCustomGeometry(pose, RenderTypes.entityTranslucent(MANCHA), (p, b) -> {
            for (Rastro.Mancha m : s.rastro) for (int i = 0; i < 4; i++) esquina(p, b, m, r, i, ARGB.color(Math.round(220 * m.alfa()), s.element.color), s.lightCoords);
        });
    }

    private static void esquina(PoseStack.Pose p, VertexConsumer b, Rastro.Mancha m, float r, int i, int color, int luz) {
        float a = m.giro() + i * CUARTO, u = i == 0 || i == 3 ? 0 : 1, v = i < 2 ? 0 : 1;
        b.addVertex(p, m.x() + r * Mth.sin(a), m.y(), m.z() + r * Mth.cos(a)).setColor(color).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(luz).setNormal(p, 0, 1, 0);
    }

    private GolemRastro() {}
}
