package silbertinte.golem;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

// gENERADO por herramientas/golem.py: no editar a mano
final class GolemModelle {
    static LayerDefinition crear(Tipo t) {
        return switch (t) {
            case LEHMLING -> lehmling();
            case SILBERLING -> silberling();
            case STEINRIESE -> steinriese();
            case EICHENRIESE -> eichenriese();
        };
    }

    private static LayerDefinition lehmling() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(30, 26).addBox(-3F, -2F, -2F, 6F, 3F, 4F)
            .texOffs(0, 0).addBox(-5F, -10F, -3F, 10F, 8F, 6F)
            .texOffs(12, 26).addBox(-4F, -10F, -4F, 8F, 8F, 1F)
            , PartPose.offset(0F, 9F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-3F, -6F, -3F, 6F, 6F, 6F)
            .texOffs(0, 49).addBox(-3.5F, -5F, -3.6F, 7F, 1F, 1F)
            .texOffs(16, 43).addBox(-2F, -7F, -2F, 4F, 1F, 4F)
            , PartPose.offset(0F, -10F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(24, 14).addBox(-1.5F, -1F, -1.5F, 3F, 9F, 3F)
            .texOffs(36, 36).addBox(-2F, 8F, -2F, 4F, 2F, 4F)
            .texOffs(32, 43).addBox(-2F, 10F, -1.5F, 1F, 2F, 1F)
            .texOffs(36, 43).addBox(-0.5F, 10F, -1.5F, 1F, 2F, 1F)
            .texOffs(40, 43).addBox(1F, 10F, -1.5F, 1F, 2F, 1F)
            , PartPose.offset(-6.5F, -9F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offset(-3F, 9F, 0F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(48, 14).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(0, 36).addBox(-2F, 6F, -3F, 4F, 2F, 5F)
            , PartPose.offset(0F, 7F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(36, 14).addBox(-1.5F, -1F, -1.5F, 3F, 9F, 3F)
            .texOffs(0, 43).addBox(-2F, 8F, -2F, 4F, 2F, 4F)
            .texOffs(44, 43).addBox(1F, 10F, -1.5F, 1F, 2F, 1F)
            .texOffs(48, 43).addBox(-0.5F, 10F, -1.5F, 1F, 2F, 1F)
            .texOffs(52, 43).addBox(-2F, 10F, -1.5F, 1F, 2F, 1F)
            , PartPose.offset(6.5F, -9F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(48, 0).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offset(3F, 9F, 0F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(18, 36).addBox(-2F, 6F, -3F, 4F, 2F, 5F)
            , PartPose.offset(0F, 7F, 0F));
        return LayerDefinition.create(malla, 64, 64);
    }

    private static LayerDefinition silberling() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(30, 26).addBox(-3F, -2F, -2F, 6F, 3F, 4F)
            .texOffs(0, 0).addBox(-5F, -10F, -3F, 10F, 8F, 6F)
            .texOffs(12, 26).addBox(-4F, -10F, -4F, 8F, 8F, 1F)
            , PartPose.offset(0F, 9F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-3F, -6F, -3F, 6F, 6F, 6F)
            .texOffs(0, 50).addBox(-2F, -9F, 0F, 1F, 3F, 1F)
            .texOffs(4, 50).addBox(1F, -8F, -1F, 1F, 2F, 1F)
            .texOffs(50, 43).addBox(-0.5F, -10F, -0.5F, 1F, 4F, 1F)
            .texOffs(54, 43).addBox(-0.5F, -12F, -1.5F, 1F, 2F, 3F)
            , PartPose.offset(0F, -10F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(24, 14).addBox(-1.5F, -1F, -1.5F, 3F, 9F, 3F)
            .texOffs(18, 43).addBox(-2F, 8F, -2F, 4F, 2F, 4F)
            .texOffs(0, 36).addBox(-2.5F, -2F, -2F, 4F, 3F, 4F)
            .texOffs(8, 50).addBox(-1F, 10F, -1F, 1F, 2F, 1F)
            , PartPose.offset(-6.5F, -9F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offset(-3F, 9F, 0F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(48, 14).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(16, 36).addBox(-2F, 6F, -3F, 4F, 2F, 5F)
            , PartPose.offset(0F, 7F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(36, 14).addBox(-1.5F, -1F, -1.5F, 3F, 9F, 3F)
            .texOffs(34, 43).addBox(-2F, 8F, -2F, 4F, 2F, 4F)
            .texOffs(34, 36).addBox(-1.5F, -2F, -2F, 4F, 3F, 4F)
            .texOffs(12, 50).addBox(0F, 10F, -1F, 1F, 2F, 1F)
            , PartPose.offset(6.5F, -9F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(48, 0).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offset(3F, 9F, 0F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(0, 43).addBox(-2F, 6F, -3F, 4F, 2F, 5F)
            , PartPose.offset(0F, 7F, 0F));
        return LayerDefinition.create(malla, 64, 64);
    }

    private static LayerDefinition steinriese() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(100, 30).addBox(-8F, -4F, -5.5F, 16F, 5F, 11F)
            .texOffs(0, 0).addBox(-14F, -18F, -8F, 28F, 14F, 16F)
            .texOffs(0, 49).addBox(-7F, -18F, -9F, 14F, 14F, 1F)
            .texOffs(178, 49).addBox(-12F, -20F, 1F, 7F, 4F, 7F)
            .texOffs(62, 64).addBox(5F, -19F, 2F, 5F, 3F, 5F)
            , PartPose.offset(0F, 2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 30).addBox(-5F, -8F, -6F, 10F, 9F, 10F)
            .texOffs(26, 64).addBox(-6F, -1F, -7F, 12F, 4F, 6F)
            .texOffs(82, 64).addBox(-5.5F, -7F, -7F, 11F, 2F, 2F)
            , PartPose.offset(0F, -18F, -2F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(156, 0).addBox(-6F, -4F, -5.5F, 10F, 9F, 11F)
            .texOffs(30, 49).addBox(-4.5F, 5F, -4F, 7F, 7F, 8F)
            .texOffs(154, 30).addBox(-5.5F, 11F, -5F, 9F, 6F, 10F)
            .texOffs(206, 49).addBox(-5F, -8F, -3F, 6F, 4F, 7F)
            , PartPose.offset(-17F, -15F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-4F, -1F, -4.5F, 8F, 12F, 9F)
            , PartPose.offset(-8F, 2F, 0F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(40, 30).addBox(-3.5F, 0F, -4F, 7F, 9F, 8F)
            .texOffs(60, 49).addBox(-5F, 8F, -7F, 10F, 3F, 12F)
            , PartPose.offset(0F, 11F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-4F, -4F, -5.5F, 10F, 9F, 11F)
            .texOffs(104, 49).addBox(-2.5F, 5F, -4F, 7F, 7F, 8F)
            .texOffs(192, 30).addBox(-3.5F, 11F, -5F, 9F, 6F, 10F)
            .texOffs(0, 64).addBox(-1F, -8F, -3F, 6F, 4F, 7F)
            , PartPose.offset(17F, -15F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(122, 0).addBox(-4F, -1F, -4.5F, 8F, 12F, 9F)
            , PartPose.offset(8F, 2F, 0F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(70, 30).addBox(-3.5F, 0F, -4F, 7F, 9F, 8F)
            .texOffs(134, 49).addBox(-5F, 8F, -7F, 10F, 3F, 12F)
            , PartPose.offset(0F, 11F, 0F));
        return LayerDefinition.create(malla, 256, 256);
    }

    private static LayerDefinition eichenriese() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(100, 30).addBox(-8F, -4F, -5.5F, 16F, 5F, 11F)
            .texOffs(0, 0).addBox(-14F, -18F, -8F, 28F, 14F, 16F)
            .texOffs(0, 49).addBox(-7F, -18F, -9F, 14F, 14F, 1F)
            .texOffs(178, 49).addBox(-13F, -21F, 1F, 8F, 3F, 7F)
            .texOffs(24, 64).addBox(8F, -20F, -1F, 5F, 2F, 5F)
            , PartPose.offset(0F, 2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 30).addBox(-5F, -8F, -6F, 10F, 9F, 10F)
            .texOffs(60, 64).addBox(-4F, -11F, -2F, 2F, 4F, 2F)
            .texOffs(84, 64).addBox(2F, -10F, -1F, 2F, 3F, 2F)
            .texOffs(0, 64).addBox(-6F, -14F, -4F, 6F, 3F, 6F)
            .texOffs(44, 64).addBox(1F, -12F, -2F, 4F, 3F, 4F)
            , PartPose.offset(0F, -18F, -2F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(156, 0).addBox(-6F, -4F, -5.5F, 10F, 9F, 11F)
            .texOffs(30, 49).addBox(-4.5F, 5F, -4F, 7F, 7F, 8F)
            .texOffs(154, 30).addBox(-5.5F, 11F, -5F, 9F, 6F, 10F)
            .texOffs(68, 64).addBox(-4F, -8F, -2F, 2F, 4F, 2F)
            .texOffs(208, 49).addBox(-6F, -11F, -4F, 6F, 4F, 6F)
            , PartPose.offset(-17F, -15F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-4F, -1F, -4.5F, 8F, 12F, 9F)
            , PartPose.offset(-8F, 2F, 0F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(40, 30).addBox(-3.5F, 0F, -4F, 7F, 9F, 8F)
            .texOffs(60, 49).addBox(-5F, 8F, -7F, 10F, 3F, 12F)
            , PartPose.offset(0F, 11F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-4F, -4F, -5.5F, 10F, 9F, 11F)
            .texOffs(104, 49).addBox(-2.5F, 5F, -4F, 7F, 7F, 8F)
            .texOffs(192, 30).addBox(-3.5F, 11F, -5F, 9F, 6F, 10F)
            .texOffs(76, 64).addBox(2F, -8F, -2F, 2F, 4F, 2F)
            .texOffs(232, 49).addBox(0F, -11F, -4F, 6F, 4F, 6F)
            , PartPose.offset(17F, -15F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(122, 0).addBox(-4F, -1F, -4.5F, 8F, 12F, 9F)
            , PartPose.offset(8F, 2F, 0F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(70, 30).addBox(-3.5F, 0F, -4F, 7F, 9F, 8F)
            .texOffs(134, 49).addBox(-5F, 8F, -7F, 10F, 3F, 12F)
            , PartPose.offset(0F, 11F, 0F));
        return LayerDefinition.create(malla, 256, 256);
    }
}
