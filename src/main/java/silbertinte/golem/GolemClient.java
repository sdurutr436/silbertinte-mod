package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.function.Function;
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
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;
import silbertinte.Siegel;
import silbertinte.Silbertinte;

/** Animacion, luz y sello de los golems. El modelo sale de herramientas/golem_cuerpo.py. */
@Mod.EventBusSubscriber(modid = Silbertinte.ID, value = Dist.CLIENT)
public final class GolemClient {
    private static ModelLayerLocation capa(Tipo t) { return new ModelLayerLocation(Registro.id(t.id()), "main"); }

    private static final ModelLayerLocation ROPA = new ModelLayerLocation(Registro.id("golemtracht"), "main");

    @SubscribeEvent
    public static void capas(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(ROPA, GolemModelle::tracht);
        for (Tipo t : Tipo.values()) e.registerLayerDefinition(capa(t), () -> GolemModelle.crear(t));
    }

    @SubscribeEvent
    public static void renderizadores(EntityRenderersEvent.RegisterRenderers e) {
        for (Tipo t : Tipo.values()) e.registerEntityRenderer(Golems.entidad(t), ctx -> new Renderizador(ctx, t));
    }

    static final class Estado extends LivingEntityRenderState {
        @Nullable Siegel siegel;
        Element element = Element.SILBER;
        /** De 0 a 1 mientras dura un golpe de trabajo. */
        float accion;
        final EnumSet<Tracht> ropa = EnumSet.noneOf(Tracht.class);
    }

    static final class Renderizador extends MobRenderer<Golem, Estado, Modelo> {
        private final Identifier textura;

        Renderizador(EntityRendererProvider.Context ctx, Tipo t) {
            super(ctx, new Modelo(ctx.bakeLayer(capa(t)), t), t.coloso ? 1.4F : .4F);
            textura = Registro.id("textures/entity/golem/" + t.id() + ".png");
            addLayer(new Brillo(this, t));
            addLayer(new Ropa(this, ctx.bakeLayer(ROPA), t));
        }

        /** Las ramas, la cuerna y los guijarros salen algo de la caja de colision. */
        @Override protected AABB getBoundingBoxForCulling(Golem g, float parcial) {
            return super.getBoundingBoxForCulling(g, parcial).inflate(.7);
        }

        @Override public Identifier getTextureLocation(Estado s) { return textura; }

        @Override public Estado createRenderState() { return new Estado(); }

        @Override
        public void extractRenderState(Golem g, Estado s, float parcial) {
            super.extractRenderState(g, s, parcial);
            s.siegel = g.siegel();
            s.element = g.element();
            float queda = g.accion(parcial);
            s.accion = queda > 0 ? 1 - queda / Golem.DURA_ACCION : 0;
            s.ropa.clear();
            for (Tracht t : Tracht.values()) if (g.lleva(t)) s.ropa.add(t);
        }
    }

    static final class Modelo extends EntityModel<Estado> {
        private final Tipo tipo;
        /** Las piezas con nombre que genera herramientas/golem_cuerpo.py. */
        private final Function<String, ModelPart> pieza;
        private final ModelPart torso, sello, cabeza, brazoDer, brazoIzq, antebrazoDer, antebrazoIzq, piernaDer, piernaIzq, espinillaDer, espinillaIzq;

        Modelo(ModelPart raiz, Tipo tipo) {
            super(raiz);
            this.tipo = tipo;
            pieza = raiz.createPartLookup();
            torso = pieza.apply("torso");
            sello = pieza.apply("sello");
            cabeza = pieza.apply("cabeza");
            brazoDer = pieza.apply("brazo_der");
            brazoIzq = pieza.apply("brazo_izq");
            antebrazoDer = pieza.apply("antebrazo_der");
            antebrazoIzq = pieza.apply("antebrazo_izq");
            piernaDer = pieza.apply("pierna_der");
            piernaIzq = pieza.apply("pierna_izq");
            espinillaDer = pieza.apply("espinilla_der");
            espinillaIzq = pieza.apply("espinilla_izq");
        }

        /** Todo se suma a la postura de reposo del modelo, que ya trae sus propios giros. */
        @Override
        public void setupAnim(Estado s) {
            super.setupAnim(s);
            if (tipo == Tipo.SILBERLING) pieza.apply("capa").visible = !s.ropa.contains(Tracht.RUCKSACK);
            if (s.siegel == null) {
                GolemModelle.apagar(tipo, pieza);
                return;
            }
            float paso = Math.min(s.walkAnimationSpeed * 1.5F, 1), t = s.ageInTicks;
            float golpe = Mth.sin(s.accion * Mth.PI);
            boolean pelea = s.siegel == Siegel.WACHT;
            switch (tipo) {
                case LEHMLING -> lehmling(s, s.walkAnimationPos * .75F, paso, t, golpe, pelea);
                case SILBERLING -> silberling(s, s.walkAnimationPos * .62F, paso, t, golpe, pelea);
                case STEINRIESE -> steinriese(s, s.walkAnimationPos * .38F, paso, t, golpe);
                case EICHENRIESE -> eichenriese(s, s.walkAnimationPos * .42F, paso, t, golpe);
            }
        }

        /** Zancada con rodilla: la pierna que vuelve se dobla. */
        private void andar(float fase, float paso, float zancada, float rodilla) {
            float c = Mth.cos(fase) * paso * zancada, s = Mth.sin(fase) * paso * rodilla;
            piernaDer.xRot += c;
            piernaIzq.xRot -= c;
            espinillaDer.xRot += Math.max(0, -s);
            espinillaIzq.xRot += Math.max(0, s);
        }

        private void brazos(float der, float izq) {
            brazoDer.xRot += der;
            brazoIzq.xRot += izq;
        }

        private void mirar(Estado s, float tope) {
            cabeza.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -tope, tope);
            cabeza.xRot += Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -tope * .6F, tope * .6F);
        }

        /** La vasija se bambolea de un pie a otro y la tapa le baila con retraso. */
        private void lehmling(Estado s, float fase, float paso, float t, float golpe, boolean pelea) {
            float vaiven = Mth.sin(fase) * paso, aire = Mth.sin(t * .09F);
            ModelPart tapa = pieza.apply("tapa");
            andar(fase, paso, .75F, 1);
            torso.zRot += vaiven * .15F;
            torso.x += vaiven * .8F;
            torso.y -= Math.abs(Mth.cos(fase)) * paso * .7F + aire * .15F;
            brazos(-Mth.cos(fase) * paso * .5F, Mth.cos(fase) * paso * .5F);
            brazoDer.zRot += .1F * paso + aire * .03F;
            brazoIzq.zRot -= .1F * paso + aire * .03F;
            mirar(s, .6F);
            tapa.zRot -= Mth.sin(fase - .7F) * paso * .16F;
            tapa.y -= Math.max(0, aire) * .35F + Math.abs(Mth.cos(fase - .5F)) * paso * .7F;
            if (golpe <= 0) return;
            brazoDer.xRot -= 1.9F * golpe;
            tapa.y -= 1.4F * golpe; // del esfuerzo le salta la tapa
            tapa.xRot -= .25F * golpe;
            torso.yRot -= (pelea ? .5F : .2F) * golpe;
            torso.xRot += (pelea ? .1F : .4F) * golpe;
        }

        /** Zancada de ciervo; la cabeza ladea despacio, como quien escucha. */
        private void silberling(Estado s, float fase, float paso, float t, float golpe, boolean pelea) {
            float escucha = Mth.sin(t * .031F), onda = Mth.sin(t * .08F), vuelo = Mth.sin(fase) * paso;
            andar(fase, paso, .7F, .8F);
            pieza.apply("cana_der").xRot += Math.min(0, vuelo) * .7F;
            pieza.apply("cana_izq").xRot -= Math.max(0, vuelo) * .7F;
            torso.y -= Math.abs(vuelo) * 1.1F + onda * .12F;
            torso.xRot += .08F * paso;
            torso.yRot += vuelo * .08F;
            brazos(-Mth.cos(fase) * paso * .55F, Mth.cos(fase) * paso * .55F);
            brazoDer.zRot += onda * .03F;
            brazoIzq.zRot -= onda * .03F;
            mirar(s, 1.2F);
            cabeza.xRot -= .08F * paso;
            cabeza.zRot += escucha * escucha * escucha * .32F;
            pieza.apply("costillar").xRot += onda * .025F;
            pieza.apply("capa").xRot += .38F * paso + onda * .04F;
            pieza.apply("capa2").xRot += .22F * paso + Mth.sin(t * .08F - .9F) * .06F;
            pieza.apply("faldon").zRot -= vuelo * .12F;
            if (golpe <= 0) return;
            if (pelea) { // embiste con la cuerna
                torso.xRot += .55F * golpe;
                cabeza.xRot += .55F * golpe;
                brazos(.7F * golpe, .7F * golpe);
            } else { // recoge con las dos manos
                torso.xRot += .5F * golpe;
                cabeza.xRot -= .3F * golpe;
                brazos(-1.3F * golpe, -1.3F * golpe);
            }
        }

        /** Cada pisada le carga el peso en la cadera; las losas se asientan y los guijarros flotan. */
        private void steinriese(Estado s, float fase, float paso, float t, float golpe) {
            float carga = Mth.sin(fase) * paso, aire = Mth.sin(t * .045F), pisa = Mth.cos(fase) * Mth.cos(fase) * paso;
            ModelPart losaDer = pieza.apply("losa_der"), losaIzq = pieza.apply("losa_izq");
            andar(fase, paso, .5F, .7F);
            torso.x += carga * 1.6F;
            torso.zRot += carga * .07F;
            torso.yRot += Mth.cos(fase) * paso * .1F;
            torso.y += pisa * 1.6F - aire * .3F;
            brazos(-Mth.cos(fase) * paso * .3F, Mth.cos(fase) * paso * .5F);
            losaDer.zRot -= pisa * .06F - aire * .015F;
            losaIzq.zRot += pisa * .06F - aire * .015F;
            mirar(s, .45F);
            for (int i = 0; i < 3; i++) {
                ModelPart g = pieza.apply("guijarro_" + i);
                g.y += Mth.sin(t * .06F + i * 2.1F) * 1.3F;
                g.yRot += t * (.02F + .01F * i);
            }
            if (s.accion <= 0) return;
            // Alza despacio el brazo grande y lo deja caer de golpe.
            float alza = s.accion < .55F ? Mth.sin(s.accion / .55F * Mth.HALF_PI) : 1 - (s.accion - .55F) / .45F;
            brazoDer.xRot -= 2.2F * alza;
            antebrazoDer.xRot -= .3F * alza;
            losaDer.zRot += .22F * alza;
            torso.xRot += s.accion < .55F ? -.12F * alza : .3F * golpe;
            torso.yRot += .2F * alza;
        }

        /** Se mece entero, y copa, barba y lianas lo siguen tarde. */
        private void eichenriese(Estado s, float fase, float paso, float t, float golpe) {
            float vaiven = Mth.sin(fase) * paso, viento = Mth.sin(t * .04F), tarde = Mth.sin(t * .04F - .9F);
            ModelPart copa = pieza.apply("copa"), barba = pieza.apply("barba"), bellota = pieza.apply("bellota");
            andar(fase, paso, .52F, .7F);
            torso.zRot += vaiven * .09F + viento * .022F;
            torso.xRot += .06F * paso;
            torso.y += Math.abs(Mth.cos(fase)) * paso * 1.1F - viento * .3F;
            brazos(-Mth.cos(fase) * paso * .45F, Mth.cos(fase) * paso * .45F);
            brazoDer.zRot += .03F + viento * .03F;
            brazoIzq.zRot -= .03F + viento * .03F;
            mirar(s, .55F);
            copa.zRot -= Mth.sin(fase - .8F) * paso * .05F + tarde * .02F;
            barba.xRot += tarde * .07F + Mth.sin(fase * 2) * paso * .12F;
            barba.zRot -= vaiven * .1F + viento * .03F;
            bellota.zRot -= vaiven * .3F + tarde * .12F;
            bellota.xRot += Mth.cos(fase) * paso * .25F;
            for (int i = 0; i < 4; i++) {
                ModelPart l = pieza.apply("liana_" + i);
                l.xRot += Mth.sin(t * .05F + i * 1.7F) * .09F + .15F * paso;
                l.zRot -= Mth.sin(fase - .6F - i * .3F) * paso * .16F;
            }
            if (golpe <= 0) return;
            brazos(-1.9F * golpe, -1.9F * golpe);
            antebrazoDer.xRot -= .3F * golpe;
            antebrazoIzq.xRot -= .3F * golpe;
            torso.xRot += (s.accion > .5F ? .28F : -.12F) * golpe;
            copa.zRot += Mth.sin(s.accion * 28) * .05F * golpe; // le tiemblan las hojas
        }
    }

    /** Una sola ropa para los cuatro: cada cuerpo dice donde le cae y a que tamano. */
    static final class Ropa extends RenderLayer<Estado, Modelo> {
        private static final Identifier TELA = Registro.id("textures/entity/golem/tracht.png"), LAMPARA = Registro.id("textures/entity/golem/tracht_brillo.png");
        /** x, y, z desde el pivote de la pieza, y escala: sombrero (cabeza), mochila y bufanda (torso). */
        private static final float[][][] SITIO = {
            {{-1, -2, -1, 1}, {0, -10.5F, 6.5F, .9F}, {0, -13.4F, 0, 1.15F}},
            {{0, -6.4F, -1, .8F}, {0, -11, 3.4F, .8F}, {0, -13.6F, .75F, .6F}},
            {{0, -7.2F, -4.5F, 1.35F}, {0, -16, 7.4F, 1.8F}, {0, -15.5F, -5, 1.9F}},
            {{0, -8.4F, -7.3F, 1.15F}, {0, -9, 7, 1.7F}, {0, -17, -5, 1.7F}}};
        private final Tipo tipo;
        private final Map<Tracht, ModelPart> piezas = new EnumMap<>(Tracht.class);
        private final ModelPart cola;

        Ropa(RenderLayerParent<Estado, Modelo> padre, ModelPart raiz, Tipo t) {
            super(padre);
            tipo = t;
            for (Tracht r : Tracht.values()) {
                ModelPart p = raiz.getChild(r.id());
                p.setPos(0, 0, 0); // en la hoja van separadas
                piezas.put(r, p);
            }
            cola = piezas.get(Tracht.SCHAL).getChild("cola");
        }

        @Override
        public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, Estado s, float yRot, float xRot) {
            if (s.isInvisible) return;
            Modelo m = getParentModel();
            for (Tracht r : s.ropa) {
                boolean cabeza = r.hueco == EquipmentSlot.HEAD;
                float[] q = SITIO[tipo.ordinal()][cabeza ? 0 : r == Tracht.RUCKSACK ? 1 : 2];
                pose.pushPose();
                m.torso.translateAndRotate(pose);
                if (cabeza) m.cabeza.translateAndRotate(pose);
                if (cabeza && tipo == Tipo.LEHMLING) m.pieza.apply("tapa").translateAndRotate(pose);
                pose.translate(q[0] / 16, q[1] / 16, q[2] / 16);
                pose.scale(q[3], q[3], q[3]);
                if (r == Tracht.SCHAL) cola.xRot = -.45F - .5F * Math.min(s.walkAnimationSpeed, 1) + Mth.sin(s.ageInTicks * .09F) * .06F;
                int color = r == Tracht.SCHAL ? ARGB.opaque((s.siegel == null ? Element.SILBER : s.element).color) : -1;
                nodos.submitModelPart(piezas.get(r), pose, RenderTypes.entityCutout(TELA), luz, LivingEntityRenderer.getOverlayCoords(s, 0), null, color, s.outlineColor);
                if (r == Tracht.GRUBENHELM && s.siegel != null)
                    nodos.order(1).submitModelPart(piezas.get(r), pose, RenderTypes.eyes(LAMPARA), LightCoordsUtil.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, null, 0xFFFFE2A0);
                pose.popPose();
            }
        }
    }

    /** Ojos, juntas y trazo del pecho, del color del elemento y latiendo despacio. */
    static final class Brillo extends RenderLayer<Estado, Modelo> {
        /** Los siete trazos en fila; abajo, los grandes de los colosos. Medidas de hoja_sellos() en golem.py. */
        private static final Identifier SELLOS = Registro.id("textures/entity/golem/siegel.png");
        private static final float ANCHO = 112, ALTO = 32, CELDA = 16;
        private final Identifier textura;
        private final Tipo tipo;

        Brillo(RenderLayerParent<Estado, Modelo> padre, Tipo t) {
            super(padre);
            tipo = t;
            textura = Registro.id("textures/entity/golem/" + t.id() + "_brillo.png");
        }

        @Override
        public void submit(PoseStack pose, SubmitNodeCollector nodos, int luz, Estado s, float yRot, float xRot) {
            if (s.siegel == null || !s.siegel.golem || s.isInvisible) return;
            // Los elementos oscuros (vacio, descomposicion) se aclaran: si no, el sello no se lee sobre el hueco.
            int c = s.element.color, claro = Math.max(ARGB.red(c), Math.max(ARGB.green(c), ARGB.blue(c)));
            int vivo = ARGB.linearLerp(Math.max(0, (190 - claro) / 260F), ARGB.opaque(c), 0xFFFFFFFF);
            int color = ARGB.linearLerp(.85F + .15F * Mth.sin(s.ageInTicks * .1F), 0xFF000000, vivo);
            // En Forge, eyes() usa la luz que se le pase: hay que darle la maxima para que brille de noche.
            nodos.order(1).submitModel(getParentModel(), s, pose, RenderTypes.eyes(textura), LightCoordsUtil.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, color, null, s.outlineColor);
            pose.pushPose();
            getParentModel().torso.translateAndRotate(pose);
            getParentModel().sello.translateAndRotate(pose);
            int celdas = tipo.coloso ? 13 : 7;
            float r = switch (tipo) { case LEHMLING -> 7; case SILBERLING -> 5.6F; case STEINRIESE -> 11.5F; case EICHENRIESE -> 11; } / 32, v = tipo.coloso ? CELDA : 0;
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
}
