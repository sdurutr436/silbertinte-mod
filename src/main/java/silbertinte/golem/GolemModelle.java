package silbertinte.golem;

import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.core.Direction;

/** GENERADO por herramientas/golem.py: no editar a mano. */
final class GolemModelle {
    static LayerDefinition crear(Tipo t) {
        return switch (t) {
            case LEHMLING -> lehmling();
            case SILBERLING -> silberling();
            case STEINRIESE -> steinriese();
            case EICHENRIESE -> eichenriese();
        };
    }

    /** Postura de apagado: lo que se suma a cada pieza. */
    static void apagar(Tipo t, Function<String, ModelPart> pieza) {
        switch (t) {
            case LEHMLING -> {
                suma(pieza.apply("torso"), 0F, 10.8F, 2F, 0.1F, 0F, 0.06F);
                suma(pieza.apply("dentro"), 0F, 2.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), -1F, 2.2F, -0.8F, 0.13F, 0F, -0.12F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.25F, 0F, 0.1F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.45F, 0F, -0.05F);
                suma(pieza.apply("antebrazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("pierna_der"), -0.5F, 8.6F, -4F, -1.42F, 0.22F, 0F);
                suma(pieza.apply("pierna_izq"), 0.5F, 8.6F, -4F, -1.5F, -0.16F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.1F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.05F, 0F, 0F);
            }
            case SILBERLING -> {
                suma(pieza.apply("torso"), 0F, 1.6F, 0.5F, 0.55F, 0F, 0F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.7F, 0.25F, 0.14F);
                suma(pieza.apply("capa"), 0F, 0F, 0F, -0.45F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.55F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.55F, 0F, 0F);
                suma(pieza.apply("faldon"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), 0F, 0F, 0F, 0.3F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), 0F, 0F, 0F, 0.3F, 0F, 0F);
                suma(pieza.apply("pierna_der"), 0F, 1.6F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 1.6F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("cana_der"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("cana_izq"), 0F, 0F, 0F, -0.16F, 0F, 0F);
            }
            case STEINRIESE -> {
                suma(pieza.apply("torso"), 0F, 5F, -2F, 0.3F, 0F, 0.05F);
                suma(pieza.apply("cabeza"), 0F, 1.5F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("losa_der"), 0F, 1F, 0F, 0F, 0F, -0.16F);
                suma(pieza.apply("losa_izq"), 0F, 1F, 0F, 0F, 0F, 0.2F);
                suma(pieza.apply("brazo_der"), 0F, 3F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 1F, 0F, -0.42F, 0F, 0F);
                suma(pieza.apply("pierna_der"), 0F, 1.8F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 1.8F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, -1F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, -1F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("guijarro_0"), -2.903F, 34.403F, -8.581F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_1"), -0.378F, 32.831F, -3.735F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_2"), 3.165F, 39.526F, -20.008F, 0F, 0F, 0F);
            }
            case EICHENRIESE -> {
                suma(pieza.apply("torso"), 0F, 5F, 0F, 0.36F, 0F, 0F);
                suma(pieza.apply("cabeza"), 0F, 2F, 1F, 0.35F, 0F, 0.12F);
                suma(pieza.apply("barba"), 0F, 0F, 0F, -0.7F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.4F, 0F, 0F);
                suma(pieza.apply("copa"), 0F, 2F, -1F, 0.1F, 0F, 0F);
                suma(pieza.apply("pierna_der"), 0F, 1.2F, 0F, -0.45F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 1.2F, 0F, -0.55F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, -2F, 0F, 0.6F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, -2F, 0F, 0.7F, 0F, 0F);
            }
        }
    }

    private static void suma(ModelPart p, float x, float y, float z, float rx, float ry, float rz) {
        p.x += x;
        p.y += y;
        p.z += z;
        p.xRot += rx;
        p.yRot += ry;
        p.zRot += rz;
    }

    static LayerDefinition lehmling() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4F, -12.5F, -4F, 8F, 2F, 8F)
            .texOffs(0, 0).addBox(-6F, -11F, -6F, 12F, 9F, 12F)
            .texOffs(48, 0).addBox(-4.5F, -10.25F, -7F, 9F, 7F, 14F)
            .texOffs(0, 21).addBox(-7F, -9.5F, -4.5F, 14F, 6F, 9F)
            .texOffs(46, 21).addBox(-4.5F, -3F, -4.5F, 9F, 2F, 9F)
            .texOffs(0, 46).addBox(-3F, -1.5F, -3F, 6F, 2F, 6F)
            .texOffs(76, 36).addBox(-3F, -15F, -3F, 6F, 3F, 6F)
            .texOffs(24, 54).addBox(-7.5F, -15.5F, -1F, 1F, 5F, 2F)
            .texOffs(30, 54).addBox(6.5F, -15.5F, -1F, 1F, 5F, 2F)
            , PartPose.offset(0F, 12F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.75F, -7.1F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(68, 61).addBox(-4F, -2F, -4F, 8F, 2F, 1F)
            .texOffs(86, 61).addBox(-4F, -2F, 3F, 8F, 2F, 1F)
            .texOffs(80, 46).addBox(-4F, -2F, -3F, 1F, 2F, 6F)
            .texOffs(94, 46).addBox(3F, -2F, -3F, 1F, 2F, 6F)
            , PartPose.offset(0F, -15F, 0F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(32, 36).addBox(-3F, -2.5F, -3F, 6F, 4F, 6F, new CubeDeformation(-0.06F))
            , PartPose.offset(0F, -2F, 0F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(82, 21).addBox(-5.5F, -1F, -5.5F, 9F, 1F, 9F)
            .texOffs(0, 54).addBox(-4F, -2F, -4F, 6F, 1F, 6F)
            .texOffs(40, 61).addBox(-2F, -4F, -2F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1F, -4F, 1F, -0.1F, 0.25F, 0.17F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(104, 61).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-4.5F, -15.5F, 0F, 0F, 0F, -0.1F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(14, 66).addBox(-1.5F, -0.5F, -1F, 3F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-6.5F, -10.75F, 0F, 0F, 0F, 0.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(36, 54).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(70, 54).addBox(-1F, 1F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-7.5F, -9F, 0F, 0F, 0F, 0.16F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(56, 36).addBox(-3F, -0.5F, -2.5F, 5F, 5F, 5F)
            .texOffs(0, 61).addBox(-2.75F, 4F, -2F, 2F, 2F, 3F)
            .texOffs(60, 54).addBox(-0.25F, 4F, -2.25F, 2F, 3F, 3F)
            .texOffs(10, 61).addBox(1.5F, 0.5F, -4F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.14F, 0F, -0.12F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(100, 36).addBox(-1F, -1F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(-2.25F, 12F, 0F, 0F, 0F, 0.06F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(102, 54).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(78, 54).addBox(-1F, 0.5F, -1F, 2F, 4F, 2F)
            .texOffs(24, 46).addBox(-2.25F, 4.5F, -4F, 4F, 2F, 6F)
            .texOffs(16, 61).addBox(-1.75F, 3.5F, -2F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.06F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(0, 66).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(4.5F, -15.5F, 0F, 0F, 0F, 0.1F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(24, 66).addBox(-1.5F, -0.5F, -1F, 3F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(6.5F, -10.75F, 0F, 0F, 0F, -0.5F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(48, 54).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(86, 54).addBox(-1F, 1F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(7.5F, -9F, 0F, 0F, 0F, -0.16F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(64, 46).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(56, 61).addBox(-1.75F, 3F, -1.5F, 1F, 2F, 2F)
            .texOffs(48, 61).addBox(0F, 3F, -1.75F, 2F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 61).addBox(-2.5F, 0F, -3F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.14F, 0F, 0.12F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(108, 36).addBox(-1F, -1F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(2.25F, 12F, 0F, 0F, 0F, -0.06F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(114, 54).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(94, 54).addBox(-1F, 0.5F, -1F, 2F, 4F, 2F)
            .texOffs(44, 46).addBox(-1.75F, 4.5F, -4F, 4F, 2F, 6F)
            .texOffs(28, 61).addBox(-1.25F, 3.5F, -2F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.06F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(77, 11).addBox(-2F, -1.5F, -1.5F, 4F, 2F, 3F)
            .texOffs(45, 11).addBox(-1F, -4.5F, 0.5F, 2F, 4F, 2F)
            .texOffs(48, 0).addBox(-2.5F, -11F, 1.5F, 5F, 7F, 1F, new CubeDeformation(0.03F))
            .texOffs(53, 11).addBox(-1F, -15F, -0.25F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 10F, 0F, 0.05F, 0F, 0F));
        torso.addOrReplaceChild("costillar", CubeListBuilder.create()
            .texOffs(30, 0).addBox(-0.5F, -2F, 0F, 1F, 9F, 1F)
            .texOffs(20, 28).addBox(-3.5F, -1F, -0.5F, 3F, 1F, 1F)
            .texOffs(91, 11).addBox(-4F, -1F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(52, 28).addBox(-3.5F, -1F, -4.75F, 2F, 1F, 1F)
            .texOffs(28, 28).addBox(0.5F, -1F, -0.5F, 3F, 1F, 1F)
            .texOffs(101, 11).addBox(3F, -1F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(58, 28).addBox(1.5F, -1F, -4.75F, 2F, 1F, 1F)
            .texOffs(104, 23).addBox(-4.5F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(111, 11).addBox(-5F, 1F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(64, 28).addBox(-4.5F, 1F, -4.75F, 2F, 1F, 1F)
            .texOffs(114, 23).addBox(0.5F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 18).addBox(4F, 1F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(70, 28).addBox(2.5F, 1F, -4.75F, 2F, 1F, 1F)
            .texOffs(0, 28).addBox(-4.5F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(10, 18).addBox(-5F, 3F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(76, 28).addBox(-4.5F, 3F, -4.75F, 2F, 1F, 1F)
            .texOffs(10, 28).addBox(0.5F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(20, 18).addBox(4F, 3F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(82, 28).addBox(2.5F, 3F, -4.75F, 2F, 1F, 1F)
            .texOffs(36, 28).addBox(-3.5F, 5F, -0.5F, 3F, 1F, 1F)
            .texOffs(30, 18).addBox(-4F, 5F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(88, 28).addBox(-3.5F, 5F, -4.75F, 2F, 1F, 1F)
            .texOffs(44, 28).addBox(0.5F, 5F, -0.5F, 3F, 1F, 1F)
            .texOffs(40, 18).addBox(3F, 5F, -4F, 1F, 1F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -10F, 2F, 0.16F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.5F, -0.5F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(46, 23).addBox(-5F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -12.5F, 0.5F, 0F, 0F, 0.22F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(60, 23).addBox(0F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -12.5F, 0.5F, 0F, 0F, -0.22F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(34, 0).addBox(-1.5F, -6F, -1.5F, 3F, 5F, 4F)
            .texOffs(50, 18).addBox(-1F, -2F, -1F, 2F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -14F, 0.5F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(96, 0).addBox(-2.5F, -6F, -0.5F, 5F, 5F, 2F)
            .texOffs(74, 23).addBox(-1.5F, -7F, -0.25F, 3F, 1F, 2F)
            .texOffs(12, 23).addBox(-1.5F, -1F, -0.25F, 3F, 2F, 2F)
            .texOffs(94, 28).addBox(-0.5F, 1F, 0F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(84, 23).addBox(-4F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.5F, -4.5F, 0.5F, 0F, -0.3F, -0.28F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(94, 23).addBox(0F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(1.5F, -4.5F, 0.5F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(61, 11).addBox(-0.5F, -4F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.25F, -6F, 0.5F, -0.15F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(22, 23).addBox(-0.5F, -3F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -2.5F, 0F, 0.95F, 0F, -0.3F));
        PartDefinition cuerna_izq_b = cuerna_izq.addOrReplaceChild("cuerna_izq_b", CubeListBuilder.create()
            .texOffs(65, 11).addBox(-0.45F, -5F, -0.45F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, 0.1F, 0F, -0.4F));
        cuerna_izq_b.addOrReplaceChild("cuerna_izq_b_d0", CubeListBuilder.create()
            .texOffs(26, 23).addBox(-0.5F, -2.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.1F, -0.5F, 0.1F, 0F, 0F, 0.9F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(114, 18).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.25F, -6F, 0.5F, -0.1F, 0F, -0.65F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(118, 18).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-0.05F, -2.5F, -0.05F, 0.3F, 0F, 0.75F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(110, 0).addBox(-3F, -0.5F, 0.3F, 9F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -12F, 3F, 0.2F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(8, 11).addBox(-1F, 0F, 0.3F, 7F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 4F, 0.4F, 0.12F, 0F, 0F));
        capa.addOrReplaceChild("capa_d0", CubeListBuilder.create()
            .texOffs(76, 0).addBox(-2.5F, -1F, -2.5F, 5F, 2F, 5F)
            , PartPose.offsetAndRotation(4F, -1F, -2F, 0F, 0F, 0.3F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -1.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(108, 18).addBox(-3F, 0F, 0F, 6F, 5F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -2F, -0.42F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(15, 11).addBox(-3F, 0F, 0F, 6F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 2F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, 0F, -2.5F, 0F, 6F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-2.5F, 0F, 0F, 0F, 0F, 0.42F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(5, 0).addBox(0F, 0F, -2.5F, 0F, 6F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(2.5F, 0F, 0F, 0F, 0F, -0.42F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-5F, -12.5F, 0.5F, 0F, 0F, 0.16F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(21, 11).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(60, 18).addBox(-1F, 2F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.35F, 0F, -0.12F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(122, 18).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1F, 1F, 1F, -0.35F, 0F, -0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(30, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.75F, 4.5F, -0.5F, -0.15F, 0F, -0.22F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-0.5F, 0F, 0F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4.5F, -0.5F, -0.15F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(34, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.75F, 4.5F, -0.5F, -0.15F, 0F, 0.22F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1.25F, -0.5F, -1.75F, 2F, 7F, 3F)
            , PartPose.offsetAndRotation(-1.75F, 10F, 0F, -0.45F, 0F, 0.06F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(119, 0).addBox(-1.25F, -0.75F, -0.75F, 2F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, -0.5F, 1F, 0F, 0F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(69, 11).addBox(-0.75F, -0.5F, -0.5F, 1F, 5F, 1F)
            .texOffs(68, 18).addBox(-0.15F, 3.65F, -2F, 1F, 2F, 3F)
            .texOffs(76, 18).addBox(-1.35F, 3.65F, -2F, 1F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4F, 0.5F, -0.6F, 0F, -0.06F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(68, 0).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(5F, -12.5F, 0.5F, 0F, 0F, -0.16F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(33, 11).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(84, 18).addBox(-1F, 2F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.35F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(4, 23).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1F, 1F, 1F, -0.35F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(38, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.75F, 4.5F, -0.5F, -0.15F, 0F, 0.22F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(8, 23).addBox(-0.5F, 0F, 0F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4.5F, -0.5F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(42, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.75F, 4.5F, -0.5F, -0.15F, 0F, -0.22F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-0.75F, -0.5F, -1.75F, 2F, 7F, 3F)
            , PartPose.offsetAndRotation(1.75F, 10F, 0F, -0.45F, 0F, -0.06F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 11).addBox(-0.75F, -0.75F, -0.75F, 2F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, -0.5F, 1F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(73, 11).addBox(-0.25F, -0.5F, -0.5F, 1F, 5F, 1F)
            .texOffs(92, 18).addBox(-0.85F, 3.65F, -2F, 1F, 2F, 3F)
            .texOffs(100, 18).addBox(0.35F, 3.65F, -2F, 1F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4F, 0.5F, -0.6F, 0F, 0.06F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(94, 62).addBox(-9F, -3F, -6F, 18F, 5F, 12F)
            .texOffs(0, 43).addBox(-13F, -9F, -7F, 6F, 6F, 13F)
            .texOffs(38, 43).addBox(-12.5F, -16F, -6F, 6F, 7F, 12F)
            .texOffs(42, 23).addBox(7F, -10F, -6.5F, 6F, 7F, 13F)
            .texOffs(74, 43).addBox(6.5F, -16F, -6F, 6F, 6F, 12F)
            .texOffs(0, 23).addBox(-8F, -17F, 1F, 16F, 15F, 5F, new CubeDeformation(0.03F))
            .texOffs(28, 62).addBox(-11F, -21F, -5F, 22F, 6F, 11F, new CubeDeformation(0.06F))
            .texOffs(188, 23).addBox(-3.5F, -21F, -7.25F, 7F, 6F, 13F, new CubeDeformation(0.09F))
            .texOffs(0, 62).addBox(-6F, -19F, 5.5F, 12F, 16F, 2F)
            , PartPose.offset(0F, 5F, 0F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(110, 43).addBox(-3F, -3F, -6F, 6F, 6F, 12F)
            , PartPose.offsetAndRotation(-7F, -16.5F, -0.5F, 0F, 0F, -0.6F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(146, 43).addBox(-3F, -3F, -6F, 6F, 6F, 12F)
            , PartPose.offsetAndRotation(7F, -16.5F, -0.5F, 0F, 0F, 0.6F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -8.25F, -2F));
        torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-18F, -4F, -9F, 19F, 5F, 18F)
            .texOffs(132, 80).addBox(-10F, -6F, -6F, 9F, 2F, 13F)
            , PartPose.offsetAndRotation(-5F, -18F, 0F, 0.05F, 0.06F, 0.3F));
        torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(80, 23).addBox(0F, -4F, -7F, 15F, 5F, 14F)
            , PartPose.offsetAndRotation(5F, -17F, 0F, -0.04F, -0.08F, -0.38F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(176, 80).addBox(-4.5F, -5F, -7F, 9F, 6F, 9F)
            .texOffs(198, 97).addBox(-3.5F, 0.5F, -6.5F, 7F, 2F, 7F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, -17F, -5F, 0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(108, 97).addBox(-5.5F, -1.5F, -4F, 11F, 3F, 8F)
            , PartPose.offsetAndRotation(0F, -5.5F, -4.5F, 0.12F, 0F, 0.05F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-5.5F, -3F, -5.5F, 10F, 10F, 11F)
            .texOffs(162, 0).addBox(-4.5F, -2F, -6.5F, 8F, 8F, 13F)
            , PartPose.offsetAndRotation(-18F, -16F, 0F, 0F, 0F, 0.03F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(174, 97).addBox(-3F, -1.5F, -3F, 6F, 4F, 6F)
            .texOffs(204, 0).addBox(-5.5F, 1.5F, -6F, 11F, 8F, 12F)
            .texOffs(74, 0).addBox(-4.5F, 2F, -7F, 9F, 7F, 14F)
            .texOffs(138, 23).addBox(-6F, 9F, -7F, 12F, 6F, 13F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.5F, 7.5F, 0F, -0.12F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(226, 97).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(-4F, 16F, -5F, 0.12F, 0F, 0.05F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(0, 110).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(0F, 16F, -5F, 0.12F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(16, 110).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(4F, 16F, -5F, 0.12F, 0F, -0.05F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(212, 80).addBox(-3F, -3F, -3.5F, 6F, 7F, 7F)
            , PartPose.offsetAndRotation(16.5F, -14F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(72, 110).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(80, 97).addBox(-3.5F, 1.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(146, 97).addBox(-3F, 7.5F, -4F, 6F, 3F, 8F)
            .texOffs(108, 110).addBox(-3F, 10.5F, -4.5F, 2F, 2F, 3F)
            .texOffs(118, 110).addBox(0F, 10.5F, -4.25F, 2F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.16F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(182, 43).addBox(-4F, 0F, -4.5F, 8F, 9F, 9F)
            , PartPose.offsetAndRotation(-6.5F, 5F, 0F, 0F, 0F, 0.07F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(32, 110).addBox(-2.5F, -1F, -2.5F, 5F, 3F, 5F)
            .texOffs(52, 80).addBox(-5F, 1.5F, -5F, 10F, 6F, 10F)
            .texOffs(154, 62).addBox(-6.5F, 7F, -8F, 12F, 3F, 14F)
            .texOffs(0, 97).addBox(-4.5F, 5F, -7F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0.08F, -0.07F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(216, 43).addBox(-4F, 0F, -4.5F, 8F, 9F, 9F)
            , PartPose.offsetAndRotation(6.5F, 5F, 0F, 0F, 0F, -0.07F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(52, 110).addBox(-2.5F, -1F, -2.5F, 5F, 3F, 5F)
            .texOffs(92, 80).addBox(-5F, 1.5F, -5F, 10F, 6F, 10F)
            .texOffs(0, 80).addBox(-5.5F, 7F, -8F, 12F, 3F, 14F)
            .texOffs(40, 97).addBox(-4.5F, 5F, -7F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, 0F, -0.08F, 0.07F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(84, 110).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(21.5F, -25.5F, -1.5F, 0.4F, 0.5F, 0.2F));
        torso.addOrReplaceChild("guijarro_1", CubeListBuilder.create()
            .texOffs(128, 110).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(23F, -20F, 5F, 0.2F, 0.9F, 0.5F));
        torso.addOrReplaceChild("guijarro_2", CubeListBuilder.create()
            .texOffs(96, 110).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-18.5F, -30F, 4.5F, 0.2F, 0.3F, -0.3F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition eichenriese() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(212, 51).addBox(-6.5F, -15F, -7.5F, 13F, 13F, 2F)
            .texOffs(64, 94).addBox(-13F, -10F, -3F, 5F, 1F, 6F)
            .texOffs(44, 101).addBox(-11.5F, -9F, -2F, 3F, 1F, 4F)
            .texOffs(137, 94).addBox(-12F, -6F, -1F, 4F, 1F, 5F)
            .texOffs(83, 101).addBox(-11F, -5F, 0F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, 0.16F, 0F, 0F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(178, 31).addBox(-8F, -3.5F, -6F, 16F, 7F, 12F)
            , PartPose.offsetAndRotation(0F, -1.5F, 0.5F, 0F, 0.22F, 0F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(124, 31).addBox(-7.5F, -4F, -6F, 15F, 8F, 12F)
            , PartPose.offsetAndRotation(0F, -8F, 0.5F, 0F, -0.12F, 0F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(176, 0).addBox(-8.5F, -4F, -6.5F, 17F, 8F, 13F)
            , PartPose.offsetAndRotation(0F, -15F, 0.5F, 0F, 0.12F, 0F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(0, 31).addBox(-9.5F, -3F, -7F, 19F, 6F, 14F)
            , PartPose.offsetAndRotation(0F, -21F, 1F, 0.12F, -0.1F, 0F));
        torso.addOrReplaceChild("torso_d4", CubeListBuilder.create()
            .texOffs(196, 51).addBox(-1.5F, -5.5F, -2.5F, 3F, 11F, 5F)
            , PartPose.offsetAndRotation(-7.5F, -8.5F, -7.5F, 0F, 0F, 0.05F));
        torso.addOrReplaceChild("torso_d5", CubeListBuilder.create()
            .texOffs(81, 69).addBox(-1.5F, -5F, -2F, 3F, 10F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(7.5F, -8F, -7.5F, 0F, 0F, 0.08F));
        torso.addOrReplaceChild("torso_d6", CubeListBuilder.create()
            .texOffs(0, 94).addBox(-6F, -1.5F, -2F, 12F, 3F, 4F)
            , PartPose.offsetAndRotation(0F, -15.5F, -8F, 0F, 0F, -0.05F));
        torso.addOrReplaceChild("torso_d7", CubeListBuilder.create()
            .texOffs(32, 94).addBox(-6F, -1.5F, -2F, 12F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -1.5F, -7.5F, 0F, 0F, 0.06F));
        torso.addOrReplaceChild("torso_d8", CubeListBuilder.create()
            .texOffs(86, 94).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(-6.5F, -14.5F, -7.75F, 0F, 0F, 0.75F));
        torso.addOrReplaceChild("torso_d9", CubeListBuilder.create()
            .texOffs(98, 94).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(6.5F, -14F, -7.75F, 0F, 0F, -0.75F));
        torso.addOrReplaceChild("torso_d10", CubeListBuilder.create()
            .texOffs(110, 94).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(-6.5F, -3F, -7.75F, 0F, 0F, -0.75F));
        torso.addOrReplaceChild("torso_d11", CubeListBuilder.create()
            .texOffs(122, 94).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(6.5F, -3F, -7.75F, 0F, 0F, 0.75F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.5F, -8F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 69).addBox(-3.5F, -4F, -3F, 7F, 7F, 8F)
            .texOffs(114, 51).addBox(-4.5F, -6F, -10F, 9F, 8F, 8F)
            , PartPose.offsetAndRotation(0F, -18F, -5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(0, 84).addBox(-2.5F, -1.5F, -3.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(-3F, -6.5F, -7.5F, 0F, 0F, 0.16F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(24, 84).addBox(-2.5F, -1.5F, -3.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(3F, -6.5F, -7.5F, 0F, 0F, -0.16F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(173, 94).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, -2F, -11F, 0.35F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(195, 84).addBox(-1F, -3F, -1F, 2F, 6F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-6F, -8F, -5F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(36, 101).addBox(-1F, -2F, -1F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(6F, -8F, -5F, 0F, 0F, 0.5F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(119, 101).addBox(-4.5F, 0F, -0.5F, 9F, 3F, 0F, Set.of(Direction.NORTH))
            .texOffs(195, 69).addBox(-6.5F, -1F, -1F, 2F, 10F, 2F)
            .texOffs(168, 84).addBox(4.5F, -1F, -0.5F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -9F, 0.04F, 0F, 0F));
        PartDefinition copa = torso.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-12F, -11F, -11F, 24F, 11F, 20F)
            .texOffs(66, 31).addBox(-8F, -14F, -8F, 15F, 6F, 14F)
            , PartPose.offsetAndRotation(0F, -20F, 5F, -0.14F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-4F, -4.5F, -7F, 8F, 9F, 14F)
            , PartPose.offsetAndRotation(-14F, -3.5F, -3F, 0F, 0.15F, 0.1F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-4.5F, -4.5F, -6.5F, 9F, 9F, 13F)
            , PartPose.offsetAndRotation(13.5F, -4.5F, -2.5F, 0F, -0.2F, -0.1F));
        copa.addOrReplaceChild("copa_d2", CubeListBuilder.create()
            .texOffs(0, 51).addBox(-8.5F, -6F, -3F, 17F, 12F, 6F)
            , PartPose.offsetAndRotation(-0.5F, 1F, 9F, 0.15F, 0F, 0F));
        copa.addOrReplaceChild("copa_d3", CubeListBuilder.create()
            .texOffs(203, 84).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(4F, -15F, 2F, -0.25F, 0F, 0.4F));
        copa.addOrReplaceChild("liana_0", CubeListBuilder.create()
            .texOffs(203, 69).addBox(-1.5F, 0F, 0F, 3F, 12F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-14F, 0F, 1F, 0F, -0.6F, 0F));
        copa.addOrReplaceChild("liana_1", CubeListBuilder.create()
            .texOffs(30, 69).addBox(-1.5F, 0F, 0F, 3F, 15F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(13F, -1F, 2F, 0F, -0.2F, 0F));
        copa.addOrReplaceChild("liana_2", CubeListBuilder.create()
            .texOffs(192, 84).addBox(-1.5F, 0F, 0F, 3F, 9F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-5F, 6F, 10F, 0F, 0.2F, 0F));
        copa.addOrReplaceChild("liana_3", CubeListBuilder.create()
            .texOffs(134, 94).addBox(-1.5F, 0F, 0F, 3F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(6F, 6F, 9F, 0F, 0.6F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(148, 51).addBox(-3F, -3F, -3F, 6F, 10F, 6F)
            , PartPose.offsetAndRotation(-12F, -18F, -2F, -0.16F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(95, 69).addBox(-3.5F, -0.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(48, 84).addBox(-3F, 5.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.3F, 0F, -0.12F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(211, 84).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(2.5F, 8.5F, -1F, -0.15F, 0F, -0.22F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(176, 84).addBox(-1F, 0F, 0F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 8.5F, -1F, -0.15F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(219, 84).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 8.5F, -1F, -0.15F, 0F, 0.22F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(46, 51).addBox(-4F, -2F, -4.5F, 8F, 8F, 9F)
            , PartPose.offsetAndRotation(-6.5F, 7F, 0F, 0F, 0F, 0.08F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(33, 69).addBox(-3F, -1F, -3.5F, 6F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, -0.06F));
        PartDefinition raiz_der_0 = espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(151, 69).addBox(-1.5F, -1.5F, -8F, 3F, 4F, 8F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 0.35F, 0F));
        raiz_der_0.addOrReplaceChild("raiz_der_0_d0", CubeListBuilder.create()
            .texOffs(185, 94).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -8F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_1 = espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(96, 84).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -0.45F, 0F));
        raiz_der_1.addOrReplaceChild("raiz_der_1_d0", CubeListBuilder.create()
            .texOffs(197, 94).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_2 = espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(114, 84).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 2.2F, 0F));
        raiz_der_2.addOrReplaceChild("raiz_der_2_d0", CubeListBuilder.create()
            .texOffs(209, 94).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_3 = espinilla_der.addOrReplaceChild("raiz_der_3", CubeListBuilder.create()
            .texOffs(206, 69).addBox(-1.5F, -1.5F, -7F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 1.45F, 0F));
        raiz_der_3.addOrReplaceChild("raiz_der_3_d0", CubeListBuilder.create()
            .texOffs(221, 94).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -7F, -0.34F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(172, 51).addBox(-3F, -3F, -3F, 6F, 10F, 6F)
            , PartPose.offsetAndRotation(12F, -18F, -2F, -0.16F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(123, 69).addBox(-3.5F, -0.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(72, 84).addBox(-3F, 5.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.3F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(227, 84).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 8.5F, -1F, -0.15F, 0F, 0.22F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(184, 84).addBox(-1F, 0F, 0F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 8.5F, -1F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(235, 84).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(2.5F, 8.5F, -1F, -0.15F, 0F, -0.22F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(67, 101).addBox(0F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(2F, 2F, 1F, 0F, 0F, -0.35F));
        brazo_izq.addOrReplaceChild("bellota", CubeListBuilder.create()
            .texOffs(66, 101).addBox(0F, -0.5F, -0.5F, 0F, 4F, 1F, Set.of(Direction.WEST))
            .texOffs(95, 101).addBox(-1.5F, 3.5F, -1.5F, 3F, 1F, 3F)
            .texOffs(58, 101).addBox(-1F, 4.5F, -1F, 2F, 3F, 2F)
            , PartPose.offset(6.5F, 0.5F, 1F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(80, 51).addBox(-4F, -2F, -4.5F, 8F, 8F, 9F)
            .texOffs(155, 94).addBox(3F, 2F, -3F, 4F, 1F, 5F)
            .texOffs(107, 101).addBox(3F, 3F, -2F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(6.5F, 7F, 0F, 0F, 0F, -0.08F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(57, 69).addBox(-3F, -1F, -3.5F, 6F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, 0.06F));
        PartDefinition raiz_izq_0 = espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(173, 69).addBox(-1.5F, -1.5F, -8F, 3F, 4F, 8F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -0.35F, 0F));
        raiz_izq_0.addOrReplaceChild("raiz_izq_0_d0", CubeListBuilder.create()
            .texOffs(233, 94).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -8F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_1 = espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(132, 84).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 0.45F, 0F));
        raiz_izq_1.addOrReplaceChild("raiz_izq_1_d0", CubeListBuilder.create()
            .texOffs(0, 101).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_2 = espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(150, 84).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -2.2F, 0F));
        raiz_izq_2.addOrReplaceChild("raiz_izq_2_d0", CubeListBuilder.create()
            .texOffs(12, 101).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_3 = espinilla_izq.addOrReplaceChild("raiz_izq_3", CubeListBuilder.create()
            .texOffs(226, 69).addBox(-1.5F, -1.5F, -7F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -1.45F, 0F));
        raiz_izq_3.addOrReplaceChild("raiz_izq_3_d0", CubeListBuilder.create()
            .texOffs(24, 101).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -7F, -0.34F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition tracht() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        raiz.addOrReplaceChild("strohhut", CubeListBuilder.create()
            .texOffs(26, 0).addBox(-6F, -1F, -6F, 12F, 1F, 12F)
            .texOffs(64, 14).addBox(-3.5F, -4F, -3.5F, 7F, 3F, 7F)
            .texOffs(26, 25).addBox(-3.5F, -2F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.2F))
            , PartPose.offset(0F, 0F, 0F));
        raiz.addOrReplaceChild("grubenhelm", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-4.5F, -1F, -5F, 9F, 1F, 10F)
            .texOffs(0, 14).addBox(-4F, -4F, -4F, 8F, 3F, 8F)
            .texOffs(70, 25).addBox(-3F, -5F, -3F, 6F, 1F, 6F)
            .texOffs(0, 34).addBox(-1.5F, -4F, -6F, 3F, 3F, 2F)
            .texOffs(54, 25).addBox(-0.5F, -5.5F, -4F, 1F, 1F, 7F, new CubeDeformation(0.03F))
            , PartPose.offset(100F, 0F, 0F));
        raiz.addOrReplaceChild("rucksack", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4F, 0F, 0F, 8F, 9F, 5F)
            .texOffs(0, 25).addBox(-4F, -0.5F, 0F, 8F, 4F, 5F, new CubeDeformation(0.3F))
            .texOffs(10, 34).addBox(-3F, 5F, 5F, 6F, 3F, 1F)
            .texOffs(100, 25).addBox(-5F, -4F, 1F, 10F, 3F, 3F)
            .texOffs(24, 34).addBox(-0.5F, 3F, 5F, 1F, 2F, 1F)
            , PartPose.offset(200F, 0F, 0F));
        PartDefinition schal = raiz.addOrReplaceChild("schal", CubeListBuilder.create()
            .texOffs(32, 14).addBox(-4F, -1F, -4F, 8F, 2F, 8F)
            .texOffs(92, 14).addBox(-4F, 0F, -4F, 8F, 1F, 8F, new CubeDeformation(0.3F))
            , PartPose.offset(300F, 0F, 0F));
        schal.addOrReplaceChild("cola", CubeListBuilder.create()
            .texOffs(94, 25).addBox(-1F, 0F, -1F, 2F, 6F, 1F)
            .texOffs(28, 34).addBox(-1F, 6F, -0.5F, 2F, 1F, 0F, Set.of(Direction.NORTH))
            , PartPose.offset(3F, 0.5F, -4F));
        return LayerDefinition.create(malla, 128, 128);
    }
}
