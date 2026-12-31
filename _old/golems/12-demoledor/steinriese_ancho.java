    static LayerDefinition steinriese_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(88, 17).addBox(-5F, -6F, -3.5F, 10F, 7F, 7F)
            .texOffs(44, 0).addBox(-6F, -14F, -3.5F, 12F, 9F, 8F)
            .texOffs(144, 0).addBox(-9F, -13F, -3.5F, 18F, 7F, 8F)
            .texOffs(0, 0).addBox(-6F, -13F, -4.5F, 12F, 7F, 10F)
            .texOffs(90, 45).addBox(-8.2F, -13.5F, -6.3F, 8F, 7F, 3F)
            .texOffs(112, 45).addBox(0.2F, -13.5F, -6.3F, 8F, 7F, 3F)
            .texOffs(40, 71).addBox(-5.2F, -5.7F, -4.9F, 5F, 3F, 2F)
            .texOffs(54, 71).addBox(0.2F, -5.7F, -4.9F, 5F, 3F, 2F)
            .texOffs(68, 71).addBox(-5.2F, -2.9F, -4.9F, 5F, 3F, 2F)
            .texOffs(82, 71).addBox(0.2F, -2.9F, -4.9F, 5F, 3F, 2F)
            .texOffs(212, 64).addBox(-2.5F, -10F, -7.1F, 5F, 5F, 1F)
            .texOffs(64, 32).addBox(-6F, -2F, -4.5F, 12F, 3F, 9F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(196, 45).addBox(-4F, -2.5F, 0.5F, 8F, 4F, 5F)
            .texOffs(164, 55).addBox(-5F, -1.5F, 0.5F, 10F, 2F, 5F)
            .texOffs(166, 45).addBox(-4F, -1.5F, -0.5F, 8F, 2F, 7F, new CubeDeformation(0.03F))
            .texOffs(186, 17).addBox(-4F, -6.5F, -3.5F, 8F, 7F, 7F, new CubeDeformation(0.06F))
            .texOffs(134, 45).addBox(-4.5F, -7.2F, -4F, 9F, 2F, 7F)
            .texOffs(64, 45).addBox(-3F, -1.5F, -4.5F, 6F, 3F, 7F)
            , PartPose.offset(0F, -14F, -3F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(32, 17).addBox(-3.5F, -3F, -3.5F, 7F, 8F, 7F, new CubeDeformation(0.03F))
            .texOffs(0, 32).addBox(-4.5F, -2F, -3.5F, 9F, 6F, 7F, new CubeDeformation(0.03F))
            .texOffs(196, 0).addBox(-3.5F, -2F, -4.5F, 7F, 6F, 9F, new CubeDeformation(0.03F))
            .texOffs(52, 64).addBox(-1.5F, 4F, -1.5F, 3F, 4F, 3F)
            .texOffs(8, 71).addBox(-2.5F, 5F, -1.5F, 5F, 2F, 3F)
            .texOffs(20, 64).addBox(-1.5F, 5F, -2.5F, 3F, 2F, 5F)
            , PartPose.offsetAndRotation(-12F, -13F, 0F, 0F, 0F, 0.1F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(148, 55).addBox(-2F, -1F, -2F, 4F, 4F, 4F)
            .texOffs(116, 0).addBox(-3.5F, 2F, -3.5F, 7F, 9F, 7F)
            .texOffs(122, 17).addBox(-4.5F, 3F, -3.5F, 9F, 7F, 7F)
            .texOffs(84, 0).addBox(-3.5F, 3F, -4.5F, 7F, 7F, 9F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(186, 32).addBox(-2.5F, -1.5F, -2.5F, 5F, 6F, 5F)
            .texOffs(222, 45).addBox(-3.5F, -0.5F, -2.5F, 7F, 4F, 5F)
            .texOffs(138, 32).addBox(-2.5F, -0.5F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(-5.25F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(72, 55).addBox(-2.5F, -0.5F, -2.8F, 5F, 4F, 5F)
            .texOffs(194, 55).addBox(-3.5F, 0.5F, -2.8F, 7F, 2F, 5F)
            .texOffs(0, 55).addBox(-2.5F, 0.5F, -3.8F, 5F, 2F, 7F)
            .texOffs(0, 45).addBox(-4F, 2F, -4.8F, 8F, 2F, 8F, new CubeDeformation(0.03F))
            .texOffs(180, 71).addBox(-2.667F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(186, 71).addBox(-0.5F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(192, 71).addBox(1.667F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(60, 17).addBox(-3.5F, -3F, -3.5F, 7F, 8F, 7F, new CubeDeformation(0.03F))
            .texOffs(32, 32).addBox(-4.5F, -2F, -3.5F, 9F, 6F, 7F, new CubeDeformation(0.03F))
            .texOffs(0, 17).addBox(-3.5F, -2F, -4.5F, 7F, 6F, 9F, new CubeDeformation(0.03F))
            .texOffs(64, 64).addBox(-1.5F, 4F, -1.5F, 3F, 4F, 3F)
            .texOffs(24, 71).addBox(-2.5F, 5F, -1.5F, 5F, 2F, 3F)
            .texOffs(36, 64).addBox(-1.5F, 5F, -2.5F, 3F, 2F, 5F)
            , PartPose.offsetAndRotation(12F, -13F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(132, 55).addBox(-2F, -1F, -2F, 4F, 5F, 4F)
            .texOffs(0, 64).addBox(-3F, 0F, -2F, 6F, 3F, 4F)
            .texOffs(92, 55).addBox(-2F, 0F, -3F, 4F, 3F, 6F)
            .texOffs(216, 17).addBox(-3.5F, 3F, -4F, 7F, 7F, 7F)
            .texOffs(106, 32).addBox(-4.5F, 4F, -4F, 9F, 5F, 7F)
            .texOffs(154, 17).addBox(-3.5F, 4F, -5F, 7F, 5F, 9F)
            .texOffs(224, 64).addBox(-4.45F, 5F, -6F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(232, 64).addBox(-2.15F, 5F, -6F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(240, 64).addBox(0.15F, 5F, -6F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(248, 64).addBox(2.45F, 5F, -6F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(206, 32).addBox(-2.5F, -1.5F, -2.5F, 5F, 6F, 5F)
            .texOffs(24, 55).addBox(-3.5F, -0.5F, -2.5F, 7F, 4F, 5F)
            .texOffs(162, 32).addBox(-2.5F, -0.5F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(5.25F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(112, 55).addBox(-2.5F, -0.5F, -2.8F, 5F, 4F, 5F)
            .texOffs(218, 55).addBox(-3.5F, 0.5F, -2.8F, 7F, 2F, 5F)
            .texOffs(48, 55).addBox(-2.5F, 0.5F, -3.8F, 5F, 2F, 7F)
            .texOffs(32, 45).addBox(-4F, 2F, -4.8F, 8F, 2F, 8F, new CubeDeformation(0.03F))
            .texOffs(198, 71).addBox(-2.667F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(204, 71).addBox(-0.5F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(210, 71).addBox(1.667F, 2F, -6F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.5F, -7.2F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -6.5F, 0F));
        casco.addOrReplaceChild("casco_p0", CubeListBuilder.create()
            .texOffs(96, 71).addBox(-1F, -2.475F, -1F, 2F, 3F, 2F)
            .texOffs(220, 71).addBox(-0.5F, -4.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -2F, -0.15F, 0F, 0F));
        casco.addOrReplaceChild("casco_p1", CubeListBuilder.create()
            .texOffs(0, 71).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(216, 71).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 0.5F, -0.45F, 0F, 0F));
        casco.addOrReplaceChild("casco_p2", CubeListBuilder.create()
            .texOffs(104, 71).addBox(-1F, -2.475F, -1F, 2F, 3F, 2F)
            .texOffs(224, 71).addBox(-0.5F, -4.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 3F, -0.75F, 0F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(76, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(112, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, 0F, 0F, -0.45F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(84, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(116, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, -0.9F, 0F, -0.7F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(92, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(120, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, 0.9F, 0F, -0.7F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(100, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(124, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, 0F, 0F, 0.45F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(108, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(128, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, -0.9F, 0F, 0.7F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(116, 64).addBox(-1F, -4.125F, -1F, 2F, 5F, 2F)
            .texOffs(132, 71).addBox(-0.5F, -7.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 0F, 0.9F, 0F, 0.7F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p0", CubeListBuilder.create()
            .texOffs(124, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(136, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 0F, 0F, 3.142F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p1", CubeListBuilder.create()
            .texOffs(132, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(140, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 1.571F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p2", CubeListBuilder.create()
            .texOffs(140, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(144, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -1.571F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p3", CubeListBuilder.create()
            .texOffs(148, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(148, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 0F, 0F, 1.571F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p4", CubeListBuilder.create()
            .texOffs(156, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(152, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 0F, 0F, -1.571F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p5", CubeListBuilder.create()
            .texOffs(164, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(156, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 2.356F, 0F, 0.5F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p6", CubeListBuilder.create()
            .texOffs(172, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(160, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 2.356F, 0F, -0.5F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p7", CubeListBuilder.create()
            .texOffs(180, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(164, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -2.356F, 0F, 0.5F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p8", CubeListBuilder.create()
            .texOffs(188, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(168, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -2.356F, 0F, -0.5F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p9", CubeListBuilder.create()
            .texOffs(196, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(172, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 1.1F, 0F, 0.7F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_p10", CubeListBuilder.create()
            .texOffs(204, 64).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(176, 71).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 1.1F, 0F, -0.7F));
        return LayerDefinition.create(malla, 256, 128);
    }
