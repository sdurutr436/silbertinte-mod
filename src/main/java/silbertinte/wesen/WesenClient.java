package silbertinte.wesen;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Silbertinte;

/** Aspecto de las criaturas. Los modelos salen de herramientas/wesen.py. */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class WesenClient {
    private static final ModelLayerLocation KLECKSLING = new ModelLayerLocation(Registro.id("klecksling"), "main"),
        LOESCHER = new ModelLayerLocation(Registro.id("loescher"), "main");

    @SubscribeEvent
    public static void capas(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(KLECKSLING, WesenModelle::klecksling);
        e.registerLayerDefinition(LOESCHER, WesenModelle::loescher);
    }

    @SubscribeEvent
    public static void renderizadores(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(Wesen.KLECKSLING.get(), Borron::new);
        e.registerEntityRenderer(Wesen.LOESCHER.get(), Hoja::new);
    }

    static final class Tinta extends LivingEntityRenderState {
        Element element = Element.SILBER;
        boolean sabe;
    }

    static final class Borron extends MobRenderer<Klecksling, Tinta, Cuerpo> {
        private static final Identifier PIEL = Registro.id("textures/entity/klecksling.png"), CARA = Registro.id("textures/entity/klecksling_cara.png");

        Borron(EntityRendererProvider.Context ctx) {
            super(ctx, new Cuerpo(ctx.bakeLayer(KLECKSLING)), .3F);
            addLayer(new Cara(this));
        }

        @Override public Identifier getTextureLocation(Tinta s) { return PIEL; }

        @Override public Tinta createRenderState() { return new Tinta(); }

        @Override
        public void extractRenderState(Klecksling k, Tinta s, float parcial) {
            super.extractRenderState(k, s, parcial);
            s.element = k.element();
            s.sabe = k.siegel() != null;
        }

        @Override protected int getModelTint(Tinta s) { return ARGB.opaque(s.element.color); }

        @Override protected void scale(Tinta s, PoseStack pose) { if (s.isBaby) pose.scale(.55F, .55F, .55F); }
    }

    /** Los ojos y el papel que le asoma, sin tenir. */
    private static final class Cara extends RenderLayer<Tinta, Cuerpo> {
        Cara(RenderLayerParent<Tinta, Cuerpo> padre) { super(padre); }

        @Override
        public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, Tinta s, float yRot, float xRot) {
            if (!s.isInvisible)
                nodos.order(1).submitModel(getParentModel(), s, pose, RenderTypes.entityTranslucent(Borron.CARA), luz, LivingEntityRenderer.getOverlayCoords(s, 0), -1, null, s.outlineColor);
        }
    }

    /** Avanza a saltitos, y se aplasta y se estira con cada uno. */
    static final class Cuerpo extends EntityModel<Tinta> {
        private final ModelPart gota, cima, papel, charco;

        Cuerpo(ModelPart raiz) {
            super(raiz);
            var pieza = raiz.createPartLookup();
            gota = pieza.apply("gota");
            cima = pieza.apply("cima");
            papel = pieza.apply("papel");
            charco = pieza.apply("charco");
        }

        @Override
        public void setupAnim(Tinta s) {
            super.setupAnim(s);
            float paso = Math.min(s.walkAnimationSpeed * 2, 1), salto = Math.abs(Mth.sin(s.walkAnimationPos * .8F)) * paso, aire = Mth.sin(s.ageInTicks * .12F);
            float estira = 1 + salto * .28F - (1 - salto) * paso * .14F + aire * .035F;
            gota.y -= salto * 3.5F;
            gota.yScale = estira;
            gota.xScale = gota.zScale = 1 / Mth.sqrt(estira);
            charco.xScale = charco.zScale = 1 - salto * .35F + aire * .03F;
            cima.xRot -= Mth.cos(s.walkAnimationPos * .8F) * paso * .5F;
            cima.zRot += aire * .12F;
            gota.xRot += Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -.3F, .3F);
            gota.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -.6F, .6F);
            papel.visible = s.sabe;
        }
    }

    // ---------- Loescher ----------

    static final class Blanco extends LivingEntityRenderState {
        Loescher.Akt akt = Loescher.Akt.NADA;
        float avance;
        @Nullable Element mancha;
    }

    static final class Hoja extends MobRenderer<Loescher, Blanco, Figura> {
        private static final Identifier PIEL = Registro.id("textures/entity/loescher.png"), TINTA = Registro.id("textures/entity/loescher_tinta.png");

        Hoja(EntityRendererProvider.Context ctx) {
            super(ctx, new Figura(ctx.bakeLayer(LOESCHER)), .9F);
            addLayer(new Mancha(this));
        }

        @Override public Identifier getTextureLocation(Blanco s) { return PIEL; }

        @Override public Blanco createRenderState() { return new Blanco(); }

        @Override
        public void extractRenderState(Loescher k, Blanco s, float parcial) {
            super.extractRenderState(k, s, parcial);
            s.akt = k.akt();
            s.avance = k.avance(parcial);
            s.mancha = k.mancha();
        }

        @Override protected float getFlipDegrees() { return 0; } // no se cae: se pliega
    }

    /** La tinta que lleva encima, y la cara que solo se le ve manchado. */
    private static final class Mancha extends RenderLayer<Blanco, Figura> {
        Mancha(RenderLayerParent<Blanco, Figura> padre) { super(padre); }

        @Override
        public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, Blanco s, float yRot, float xRot) {
            if (s.mancha != null && !s.isInvisible)
                nodos.order(1).submitModel(getParentModel(), s, pose, RenderTypes.entityTranslucent(Hoja.TINTA), luz, LivingEntityRenderer.getOverlayCoords(s, 0),
                    ARGB.opaque(s.mancha.color), null, s.outlineColor);
        }
    }

    static final class Figura extends EntityModel<Blanco> {
        private static final int HOJAS = 6;
        private final ModelPart cuerpo, torso, cabeza, derecho, izquierdo;
        private final ModelPart[] hojas = new ModelPart[HOJAS];

        Figura(ModelPart raiz) {
            super(raiz);
            var pieza = raiz.createPartLookup();
            cuerpo = pieza.apply("cuerpo");
            torso = pieza.apply("torso");
            cabeza = pieza.apply("cabeza");
            derecho = pieza.apply("brazo_der");
            izquierdo = pieza.apply("brazo_izq");
            for (int i = 0; i < HOJAS; i++) hojas[i] = pieza.apply("hoja_" + i);
        }

        @Override
        public void setupAnim(Blanco s) {
            super.setupAnim(s);
            float t = s.avance, aire = Mth.sin(s.ageInTicks * .07F), paso = Mth.sin(s.walkAnimationPos * .5F) * Math.min(s.walkAnimationSpeed, 1);
            float radio = 15, giro = s.ageInTicks * .035F, alto = 0;
            cuerpo.y += aire * .6F;
            cuerpo.zRot += paso * .07F;
            torso.xRot += s.walkAnimationSpeed * .12F;
            cabeza.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -.9F, .9F);
            cabeza.xRot += s.xRot * Mth.DEG_TO_RAD;
            derecho.xRot += paso * .4F + aire * .05F;
            izquierdo.xRot -= paso * .4F + aire * .05F;
            switch (s.akt) {
                case NADA -> {}
                case SALIR -> { // sale del suelo girando, como una hoja que se desenrolla
                    float falta = 1 - Mth.sin(t * Mth.HALF_PI);
                    cuerpo.y += falta * 56;
                    cuerpo.yRot += falta * 6;
                    radio += falta * 14;
                    alto = falta * 20;
                    derecho.zRot += falta * 1.2F;
                    izquierdo.zRot -= falta * 1.2F;
                }
                case GOLPE -> { // arriba despacio, abajo de golpe
                    float f = t < .45F ? -2.7F * t / .45F : Mth.lerp(Math.min((t - .45F) / .15F, 1), -2.7F, -.5F) * (1 - Math.max(0, t - .7F) / .3F);
                    derecho.xRot += f;
                    torso.xRot += t < .45F ? -.25F * t / .45F : .45F * (1 - t) / .55F;
                }
                case TRAZO -> { // aparta el brazo y barre la linea
                    float f = t < .47F ? t / .47F : 1 - Math.min((t - .47F) / .15F, 1) * 2, suelta = 1 - Math.max(0, t - .75F) / .25F;
                    derecho.xRot -= 1.45F * Math.min(t * 5, 1) * suelta;
                    derecho.yRot += f * .9F * suelta;
                    torso.yRot += f * .5F * suelta;
                }
                case BORRAR -> { // se alza, y todas las hojas giran a su alrededor
                    float f = Math.min(t * 3, 1);
                    cuerpo.y -= f * 7;
                    derecho.xRot -= f * 2.6F;
                    izquierdo.xRot -= f * 2.6F;
                    derecho.zRot += f * .5F;
                    izquierdo.zRot -= f * .5F;
                    cabeza.xRot -= f * .4F;
                    radio += f * 12;
                    giro += t * t * 16;
                    alto = -f * 6;
                }
                case ATURDIDO -> { // se dobla, y las hojas se le caen
                    float f = Math.min(Math.min(t * 6, (1 - t) * 6), 1);
                    torso.xRot += f * .75F;
                    cabeza.xRot += f * .5F;
                    cabeza.zRot += f * Mth.sin(s.ageInTicks * .4F) * .15F;
                    derecho.xRot -= f * .6F;
                    izquierdo.xRot -= f * .6F;
                    alto = f * 26;
                }
            }
            for (int i = 0; i < HOJAS; i++) {
                float g = giro + i * Mth.TWO_PI / HOJAS;
                hojas[i].x = Mth.cos(g) * radio;
                hojas[i].z = Mth.sin(g) * radio;
                hojas[i].y += Math.min(alto + Mth.sin(s.ageInTicks * .09F + i * 2) * 2.5F, 28);
                hojas[i].yRot = Mth.HALF_PI - g;
                hojas[i].zRot += Mth.sin(s.ageInTicks * .06F + i) * .3F;
            }
            if (s.deathTime > 0) {
                float f = Math.min(s.deathTime / 20, 1);
                cuerpo.yScale = 1 - f * .97F;
                cuerpo.xScale = 1 + f * .4F;
                cuerpo.yRot += f * f * 5;
            }
        }
    }
}
