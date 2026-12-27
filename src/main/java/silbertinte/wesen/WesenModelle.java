package silbertinte.wesen;

import java.util.Set;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.core.Direction;

/** GENERADO por herramientas/wesen.py: no editar a mano. */
final class WesenModelle {
    static LayerDefinition klecksling() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        raiz.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-5F, -1F, -5F, 10F, 1F, 10F)
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition gota = raiz.addOrReplaceChild("gota", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4F, -6.5F, -4F, 8F, 6F, 8F)
            .texOffs(40, 14).addBox(-3F, -7.5F, -3F, 6F, 1F, 6F)
            , PartPose.offset(0F, 23.5F, 0F));
        gota.addOrReplaceChild("cima", CubeListBuilder.create()
            .texOffs(4, 25).addBox(-1.5F, -2F, -1.5F, 3F, 2F, 3F)
            .texOffs(16, 25).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -7.5F, 0.5F, 0.12F, 0F, 0F));
        gota.addOrReplaceChild("papel", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-2F, -5F, 0F, 4F, 6F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(1.5F, -6.5F, 1.5F, -0.1F, 0.5F, 0.22F));
        return LayerDefinition.create(malla, 64, 32);
    }

    static LayerDefinition loescher() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition cuerpo = raiz.addOrReplaceChild("cuerpo", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9F, -9F, -7F, 18F, 8F, 14F)
            .texOffs(64, 0).addBox(-7.5F, -18F, -6F, 15F, 9F, 12F)
            .texOffs(0, 57).addBox(-8F, -10.5F, -6.5F, 16F, 2F, 13F)
            , PartPose.offset(0F, 24F, 0F));
        cuerpo.addOrReplaceChild("bajo_ac", CubeListBuilder.create()
            .texOffs(99, 86).addBox(-3F, 0F, 0F, 6F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-5F, -10F, -7.5F, -0.14F, 0F, 0.04F));
        cuerpo.addOrReplaceChild("bajo_ad", CubeListBuilder.create()
            .texOffs(92, 86).addBox(-3.5F, 0F, 0F, 7F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(4.5F, -10F, -7.75F, -0.2F, 0F, -0.05F));
        cuerpo.addOrReplaceChild("bajo_bc", CubeListBuilder.create()
            .texOffs(84, 86).addBox(-4F, 0F, 0F, 8F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-2F, -10F, 7.5F, 0.18F, 0F, 0.04F));
        cuerpo.addOrReplaceChild("bajo_bd", CubeListBuilder.create()
            .texOffs(105, 86).addBox(-2.5F, 0F, 0F, 5F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(5.5F, -10F, 7.25F, 0.12F, 0F, -0.05F));
        PartDefinition torso = cuerpo.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 22).addBox(-6.5F, -10F, -4.5F, 13F, 10F, 9F)
            .texOffs(44, 22).addBox(-8F, -18F, -5F, 16F, 8F, 10F)
            .texOffs(62, 72).addBox(-7F, -1.5F, -5F, 14F, 2F, 10F)
            , PartPose.offset(0F, -18F, 0F));
        torso.addOrReplaceChild("tapa_der", CubeListBuilder.create()
            .texOffs(72, 41).addBox(-11F, -13F, 0F, 11F, 15F, 1F)
            .texOffs(58, 57).addBox(-10.5F, -12.5F, -1F, 10F, 14F, 1F)
            , PartPose.offsetAndRotation(0F, -18F, 4.5F, -0.18F, -0.5F, -0.12F));
        torso.addOrReplaceChild("tapa_izq", CubeListBuilder.create()
            .texOffs(96, 41).addBox(0F, -13F, 0F, 11F, 15F, 1F)
            .texOffs(80, 57).addBox(0.5F, -12.5F, -1F, 10F, 14F, 1F)
            , PartPose.offsetAndRotation(0F, -18F, 4.5F, -0.18F, 0.5F, 0.12F));
        torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(44, 41).addBox(-3.5F, -11F, -4F, 7F, 9F, 7F)
            .texOffs(28, 98).addBox(-2.5F, -2F, -3.5F, 5F, 2F, 6F)
            .texOffs(50, 98).addBox(-3F, -12F, -3F, 6F, 1F, 6F)
            , PartPose.offset(0F, -18F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 86).addBox(-3.5F, -3F, -3F, 5F, 6F, 6F)
            .texOffs(38, 72).addBox(-2.5F, 3F, -1.5F, 3F, 11F, 3F)
            , PartPose.offsetAndRotation(-9F, -16F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(44, 86).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            .texOffs(108, 98).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F)
            .texOffs(20, 106).addBox(-1F, 9.5F, -1F, 2F, 3F, 2F)
            .texOffs(0, 41).addBox(-4F, 12F, -7F, 8F, 2F, 14F)
            .texOffs(0, 72).addBox(-3.5F, 14F, -6F, 7F, 2F, 12F)
            .texOffs(0, 98).addBox(-3.5F, 16F, -3.5F, 7F, 1F, 7F)
            , PartPose.offsetAndRotation(-1F, 14F, 0F, -0.3F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(22, 86).addBox(-1.5F, -3F, -3F, 5F, 6F, 6F)
            .texOffs(50, 72).addBox(-0.5F, 3F, -1.5F, 3F, 11F, 3F)
            , PartPose.offsetAndRotation(9F, -16F, 0F, 0F, 0F, -0.12F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(64, 86).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            .texOffs(0, 106).addBox(-1.5F, 7F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(1F, 14F, 0F, -0.3F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("dedo_0", CubeListBuilder.create()
            .texOffs(12, 106).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-1.25F, 10F, -1F, -0.15F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("dedo_1", CubeListBuilder.create()
            .texOffs(104, 98).addBox(-0.5F, 0F, -0.5F, 1F, 6F, 1F)
            , PartPose.offsetAndRotation(0F, 10F, -1F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("dedo_2", CubeListBuilder.create()
            .texOffs(16, 106).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.25F, 10F, -1F, -0.15F, 0F, -0.12F));
        raiz.addOrReplaceChild("hoja_0", CubeListBuilder.create()
            .texOffs(74, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(60F, -4F, 0F, 0F, 0F, 0.15F));
        raiz.addOrReplaceChild("hoja_1", CubeListBuilder.create()
            .texOffs(79, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(80F, -4F, 0F, 0F, 0F, 0.15F));
        raiz.addOrReplaceChild("hoja_2", CubeListBuilder.create()
            .texOffs(84, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(100F, -4F, 0F, 0F, 0F, 0.15F));
        raiz.addOrReplaceChild("hoja_3", CubeListBuilder.create()
            .texOffs(89, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(120F, -4F, 0F, 0F, 0F, 0.15F));
        raiz.addOrReplaceChild("hoja_4", CubeListBuilder.create()
            .texOffs(94, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(140F, -4F, 0F, 0F, 0F, 0.15F));
        raiz.addOrReplaceChild("hoja_5", CubeListBuilder.create()
            .texOffs(99, 98).addBox(-2.5F, -4F, 0F, 5F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(160F, -4F, 0F, 0F, 0F, 0.15F));
        return LayerDefinition.create(malla, 128, 128);
    }
}
