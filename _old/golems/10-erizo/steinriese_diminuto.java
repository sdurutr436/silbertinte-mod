    static LayerDefinition steinriese_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(36, 0).addBox(-4F, -7F, -4F, 8F, 7F, 8F)
            .texOffs(68, 0).addBox(-5F, -6F, -4F, 10F, 5F, 8F)
            .texOffs(0, 0).addBox(-4F, -6F, -5F, 8F, 5F, 10F)
            .texOffs(30, 31).addBox(-1.5F, -3.5F, -5.7F, 3F, 3F, 1F)
            , PartPose.offset(0F, 21.001F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 15).addBox(-3F, -1F, -2F, 6F, 5F, 4F)
            , PartPose.offset(0F, -7F, -4F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-5.25F, -6F, 0F, 0F, 0F, 0.1F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(92, 15).addBox(-1F, -1F, -2F, 2F, 5F, 3F)
            .texOffs(92, 24).addBox(-2F, 0F, -2F, 4F, 3F, 3F)
            .texOffs(64, 15).addBox(-1F, 0F, -3F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(32, 15).addBox(-2F, -1.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(-2.75F, 21.001F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(60, 24).addBox(-2F, -0.5F, -2.3F, 4F, 2F, 4F)
            .texOffs(24, 24).addBox(-2F, 0.5F, -3.3F, 4F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(42, 31).addBox(-1.375F, 0.5F, -4.5F, 1F, 1F, 2F, new CubeDeformation(0.06F))
            .texOffs(48, 31).addBox(0.375F, 0.5F, -4.5F, 1F, 1F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 1.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(5.25F, -6F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(102, 15).addBox(-1F, -1F, -2F, 2F, 5F, 3F)
            .texOffs(106, 24).addBox(-2F, 0F, -2F, 4F, 3F, 3F)
            .texOffs(78, 15).addBox(-1F, 0F, -3F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(48, 15).addBox(-2F, -1.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(2.75F, 21.001F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(76, 24).addBox(-2F, -0.5F, -2.3F, 4F, 2F, 4F)
            .texOffs(42, 24).addBox(-2F, 0.5F, -3.3F, 4F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(54, 31).addBox(-1.375F, 0.5F, -4.5F, 1F, 1F, 2F, new CubeDeformation(0.06F))
            .texOffs(60, 31).addBox(0.375F, 0.5F, -4.5F, 1F, 1F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 1.5F, 0F, 0F, 0F, 0.04F));
        PartDefinition torso_c0 = torso.addOrReplaceChild("torso_c0", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -6F, -1.5F, 3F, 7F, 3F)
            .texOffs(22, 31).addBox(-1F, -7.8F, -1F, 2F, 3F, 2F)
            .texOffs(38, 31).addBox(-0.5F, -9.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -5.5F, 1F, -0.26F, 0F, 0F));
        torso_c0.addOrReplaceChild("torso_c0_d0", CubeListBuilder.create()
            .texOffs(20, 15).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0.785F, 0F));
        torso.addOrReplaceChild("torso_c2", CubeListBuilder.create()
            .texOffs(0, 24).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(66, 31).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-3F, -5.5F, -0.5F, -0.05F, 0F, -0.48F));
        torso.addOrReplaceChild("torso_c3", CubeListBuilder.create()
            .texOffs(112, 15).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(70, 31).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3F, -5.5F, -0.5F, -0.05F, 0F, 0.48F));
        torso.addOrReplaceChild("torso_c4", CubeListBuilder.create()
            .texOffs(120, 15).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(74, 31).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.5F, -5.5F, 3F, -0.54F, 0F, -0.4F));
        torso.addOrReplaceChild("torso_c5", CubeListBuilder.create()
            .texOffs(8, 24).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(78, 31).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.5F, -5.5F, 3.2F, -0.568F, 0F, 0.4F));
        torso.addOrReplaceChild("torso_c6", CubeListBuilder.create()
            .texOffs(16, 24).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(82, 31).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -5.5F, 4.5F, -0.75F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2F, -5.8F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(0, 31).addBox(-3.5F, -0.5F, -2F, 7F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, -1.3F, -0.6F, 0.15F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }
