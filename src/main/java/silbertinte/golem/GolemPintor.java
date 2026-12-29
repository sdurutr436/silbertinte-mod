package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;

final class GolemPintor extends MobRenderer<Golem, GolemEstado, GolemModelo> {
    private final GolemModelo[] modelos; // uno por tamano
    private final Map<Variante, GolemModelo> variantes = new EnumMap<>(Variante.class);

    GolemPintor(EntityRendererProvider.Context ctx, Tipo t) {
        super(ctx, modelo(ctx, t, t.habitual), .4F);
        modelos = Arrays.stream(Tamano.values()).map(g -> g == t.habitual ? model : modelo(ctx, t, g)).toArray(GolemModelo[]::new);
        for (Variante v : Variante.values())
            if (v.tipo == t) variantes.put(v, new GolemModelo(ctx.bakeLayer(GolemRutas.capa(v)), t, v.cuerpo, v.modelo));
        if (t == Tipo.LEHMLING) addLayer(new GolemTinta(this, ctx.bakeLayer(GolemRutas.TINTA)));
        addLayer(new GolemBrillo(this));
        addLayer(new GolemRopa(this, ctx.bakeLayer(GolemRutas.ROPA)));
    }

    private static GolemModelo modelo(EntityRendererProvider.Context ctx, Tipo t, Tamano g) {
        return new GolemModelo(ctx.bakeLayer(GolemRutas.capa(t, g)), t, g, GolemRutas.clave(t, g));
    }

    private GolemModelo modelo(GolemEstado s) { return s.variante == null ? modelos[s.tamano.ordinal()] : variantes.get(s.variante); }

    @Override
    protected void scale(GolemEstado s, PoseStack pose) {
        if (s.variante != null) pose.scale(s.variante.escala, s.variante.escala, s.variante.escala);
    }

    @Override protected AABB getBoundingBoxForCulling(Golem g, float parcial) { // las ramas salen de la caja de colision
        return super.getBoundingBoxForCulling(g, parcial).inflate(.7);
    }

    @Override
    public void submit(GolemEstado s, PoseStack pose, SubmitNodeCollector nodos, CameraRenderState camara) {
        GolemRastro.pintar(s, pose, nodos);
        model = modelo(s); // antes de dibujar: las capas usan getParentModel()
        super.submit(s, pose, nodos, camara);
    }

    @Override protected float getShadowRadius(GolemEstado s) { return s.tamano.ancho * .5F; }

    @Override public Identifier getTextureLocation(GolemEstado s) { return modelo(s).piel; }

    @Override public GolemEstado createRenderState() { return new GolemEstado(); }

    @Override
    public void extractRenderState(Golem g, GolemEstado s, float parcial) {
        super.extractRenderState(g, s, parcial);
        s.leer(g, parcial);
    }
}
