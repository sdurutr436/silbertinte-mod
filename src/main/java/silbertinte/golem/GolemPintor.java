package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;

final class GolemPintor extends MobRenderer<Golem, GolemEstado, GolemModelo> {
    private final GolemModelo[] modelos; // uno por tamano
    private final Identifier[] texturas;

    GolemPintor(EntityRendererProvider.Context ctx, Tipo t) {
        super(ctx, modelo(ctx, t, t.habitual), .4F);
        modelos = Arrays.stream(Tamano.values()).map(g -> g == t.habitual ? model : modelo(ctx, t, g)).toArray(GolemModelo[]::new);
        texturas = GolemRutas.texturas(t, "");
        addLayer(new GolemBrillo(this, t));
        addLayer(new GolemRopa(this, ctx.bakeLayer(GolemRutas.ROPA), t));
    }

    private static GolemModelo modelo(EntityRendererProvider.Context ctx, Tipo t, Tamano g) {
        return new GolemModelo(ctx.bakeLayer(GolemRutas.capa(t, g)), t, g);
    }

    @Override protected AABB getBoundingBoxForCulling(Golem g, float parcial) { // las ramas salen de la caja de colision
        return super.getBoundingBoxForCulling(g, parcial).inflate(.7);
    }

    @Override
    public void submit(GolemEstado s, PoseStack pose, SubmitNodeCollector nodos, CameraRenderState camara) {
        model = modelos[s.tamano.ordinal()]; // antes de dibujar: las capas usan getParentModel()
        super.submit(s, pose, nodos, camara);
    }

    @Override protected float getShadowRadius(GolemEstado s) { return s.tamano.ancho * .5F; }

    @Override public Identifier getTextureLocation(GolemEstado s) { return texturas[s.tamano.ordinal()]; }

    @Override public GolemEstado createRenderState() { return new GolemEstado(); }

    @Override
    public void extractRenderState(Golem g, GolemEstado s, float parcial) {
        super.extractRenderState(g, s, parcial);
        s.leer(g, parcial);
    }
}
