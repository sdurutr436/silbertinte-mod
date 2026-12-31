    static LayerDefinition steinriese_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(62, 0).addBox(-7F, -13F, -6F, 14F, 12F, 13F)
            .texOffs(116, 0).addBox(-10F, -11F, -6F, 20F, 8F, 13F)
            .texOffs(0, 0).addBox(-7F, -11F, -8F, 14F, 8F, 17F)
            .texOffs(204, 25).addBox(-5F, -4F, -4F, 10F, 5F, 10F)
            .texOffs(30, 56).addBox(-7F, -3F, -4F, 14F, 3F, 10F, new CubeDeformation(0.03F))
            .texOffs(182, 0).addBox(-5F, -3F, -6F, 10F, 3F, 14F, new CubeDeformation(0.03F))
            .texOffs(210, 114).addBox(-2.5F, -6.1F, -9.5F, 5F, 5F, 2F)
            , PartPose.offset(0F, 17.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(110, 56).addBox(-4F, 2F, 1F, 8F, 7F, 6F)
            .texOffs(92, 82).addBox(-5F, 3F, 1F, 10F, 5F, 6F, new CubeDeformation(0.03F))
            .texOffs(78, 56).addBox(-4F, 3F, 0F, 8F, 5F, 8F)
            .texOffs(0, 41).addBox(-5F, 0F, -4F, 10F, 7F, 8F)
            .texOffs(68, 70).addBox(-4F, 5F, -5.6F, 8F, 4F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -14F, -9F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(144, 25).addBox(-3.5F, -1.5F, -5F, 7F, 8F, 8F)
            .texOffs(156, 41).addBox(-4.5F, -0.5F, -5F, 9F, 6F, 8F)
            .texOffs(76, 25).addBox(-3.5F, -0.5F, -6F, 7F, 6F, 10F)
            .texOffs(48, 104).addBox(-2.5F, 5F, -3.5F, 5F, 5F, 5F)
            .texOffs(114, 114).addBox(-3.5F, 6F, -3.5F, 7F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 104).addBox(-2.5F, 6F, -4.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(-13F, -13F, 0F, 0F, 0F, 0.1F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(180, 82).addBox(-3F, -1F, -4F, 6F, 5F, 6F)
            .texOffs(100, 104).addBox(-4F, 0F, -4F, 8F, 3F, 6F)
            .texOffs(124, 82).addBox(-3F, 0F, -5F, 6F, 3F, 8F)
            .texOffs(224, 41).addBox(-4F, 3F, -5F, 8F, 7F, 7F, new CubeDeformation(0.03F))
            .texOffs(0, 70).addBox(-5F, 4F, -5F, 10F, 5F, 7F)
            .texOffs(0, 25).addBox(-4F, 4F, -7F, 8F, 5F, 11F)
            .texOffs(224, 114).addBox(-4.7F, 6F, -8.5F, 3F, 4F, 3F)
            .texOffs(236, 114).addBox(-1.5F, 6F, -8.5F, 3F, 4F, 3F)
            .texOffs(0, 122).addBox(1.7F, 6F, -8.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(220, 70).addBox(-3F, -1.5F, -3F, 6F, 6F, 6F)
            .texOffs(196, 94).addBox(-4F, -0.5F, -3F, 8F, 4F, 6F)
            .texOffs(164, 70).addBox(-3F, -0.5F, -4F, 6F, 4F, 8F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-6F, 17.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(100, 70).addBox(-4F, -0.5F, -4.3F, 8F, 4F, 8F)
            .texOffs(24, 82).addBox(-4F, 1.5F, -5.3F, 8F, 2F, 9F, new CubeDeformation(0.03F))
            .texOffs(104, 122).addBox(-3.5F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(112, 122).addBox(-1F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(120, 122).addBox(1.5F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(174, 25).addBox(-3.5F, -1.5F, -5F, 7F, 8F, 8F)
            .texOffs(190, 41).addBox(-4.5F, -0.5F, -5F, 9F, 6F, 8F)
            .texOffs(110, 25).addBox(-3.5F, -0.5F, -6F, 7F, 6F, 10F)
            .texOffs(68, 104).addBox(-2.5F, 5F, -3.5F, 5F, 5F, 5F)
            .texOffs(138, 114).addBox(-3.5F, 6F, -3.5F, 7F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(24, 104).addBox(-2.5F, 6F, -4.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(13F, -13F, 0F, 0F, 0F, -0.1F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(204, 82).addBox(-3F, -1F, -4F, 6F, 5F, 6F)
            .texOffs(128, 104).addBox(-4F, 0F, -4F, 8F, 3F, 6F)
            .texOffs(152, 82).addBox(-3F, 0F, -5F, 6F, 3F, 8F)
            .texOffs(0, 56).addBox(-4F, 3F, -5F, 8F, 7F, 7F, new CubeDeformation(0.03F))
            .texOffs(34, 70).addBox(-5F, 4F, -5F, 10F, 5F, 7F)
            .texOffs(38, 25).addBox(-4F, 4F, -7F, 8F, 5F, 11F)
            .texOffs(12, 122).addBox(-4.7F, 6F, -8.5F, 3F, 4F, 3F)
            .texOffs(24, 122).addBox(-1.5F, 6F, -8.5F, 3F, 4F, 3F)
            .texOffs(36, 122).addBox(1.7F, 6F, -8.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(0, 82).addBox(-3F, -1.5F, -3F, 6F, 6F, 6F)
            .texOffs(224, 94).addBox(-4F, -0.5F, -3F, 8F, 4F, 6F)
            .texOffs(192, 70).addBox(-3F, -0.5F, -4F, 6F, 4F, 8F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(6F, 17.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(132, 70).addBox(-4F, -0.5F, -4.3F, 8F, 4F, 8F)
            .texOffs(58, 82).addBox(-4F, 1.5F, -5.3F, 8F, 2F, 9F, new CubeDeformation(0.03F))
            .texOffs(128, 122).addBox(-3.5F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(136, 122).addBox(-1F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(144, 122).addBox(1.5F, 1.5F, -6.5F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0F, 0F, 0.04F));
        PartDefinition losa_der = torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(56, 94).addBox(-9F, -4.5F, -3.5F, 18F, 3F, 7F)
            .texOffs(42, 114).addBox(-6F, -5.5F, -2.5F, 12F, 2F, 6F)
            , PartPose.offsetAndRotation(0F, -11F, -6F, -0.12F, 0F, 0F));
        losa_der.addOrReplaceChild("losa_der_d0", CubeListBuilder.create()
            .texOffs(138, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(-8.5F, 0F, 0F, 0F, 0F, 0.22F));
        losa_der.addOrReplaceChild("losa_der_c0", CubeListBuilder.create()
            .texOffs(48, 122).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(188, 122).addBox(-0.5F, -4.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.5F, -4.5F, 0.5F, -0.25F, 0F, -0.4F));
        losa_der.addOrReplaceChild("losa_der_d1", CubeListBuilder.create()
            .texOffs(156, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(8.5F, 0F, 0F, 0F, 0F, -0.22F));
        losa_der.addOrReplaceChild("losa_der_c1", CubeListBuilder.create()
            .texOffs(56, 122).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(192, 122).addBox(-0.5F, -4.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.5F, -4.5F, 0.5F, -0.25F, 0F, 0.4F));
        PartDefinition losa_der_c2 = losa_der.addOrReplaceChild("losa_der_c2", CubeListBuilder.create()
            .texOffs(156, 104).addBox(-1.5F, -5F, -1.5F, 3F, 6F, 3F)
            .texOffs(152, 122).addBox(-1F, -6.2F, -1F, 2F, 2F, 2F)
            .texOffs(196, 122).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -4.5F, 1F, -0.35F, 0F, 0F));
        losa_der_c2.addOrReplaceChild("losa_der_c2_d0", CubeListBuilder.create()
            .texOffs(162, 114).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition losa_izq = torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(0, 94).addBox(-10.5F, -5.5F, -3.5F, 21F, 3F, 7F)
            .texOffs(0, 114).addBox(-7.5F, -6.5F, -2.5F, 15F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -11F, 0F, -0.04F, 0F, 0F));
        losa_izq.addOrReplaceChild("losa_izq_d0", CubeListBuilder.create()
            .texOffs(174, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(-10F, 0F, 0F, 0F, 0F, 0.22F));
        PartDefinition losa_izq_c0 = losa_izq.addOrReplaceChild("losa_izq_c0", CubeListBuilder.create()
            .texOffs(168, 104).addBox(-1.5F, -5F, -1.5F, 3F, 6F, 3F)
            .texOffs(160, 122).addBox(-1F, -6.2F, -1F, 2F, 2F, 2F)
            .texOffs(200, 122).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.5F, -4.5F, 0.5F, -0.35F, 0F, -0.4F));
        losa_izq_c0.addOrReplaceChild("losa_izq_c0_d0", CubeListBuilder.create()
            .texOffs(174, 114).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        losa_izq.addOrReplaceChild("losa_izq_d1", CubeListBuilder.create()
            .texOffs(192, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(10F, 0F, 0F, 0F, 0F, -0.22F));
        PartDefinition losa_izq_c2 = losa_izq.addOrReplaceChild("losa_izq_c2", CubeListBuilder.create()
            .texOffs(180, 104).addBox(-1.5F, -5F, -1.5F, 3F, 6F, 3F)
            .texOffs(168, 122).addBox(-1F, -6.2F, -1F, 2F, 2F, 2F)
            .texOffs(204, 122).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.5F, -4.5F, 0.5F, -0.35F, 0F, 0.4F));
        losa_izq_c2.addOrReplaceChild("losa_izq_c2_d0", CubeListBuilder.create()
            .texOffs(186, 114).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition losa_izq_c4 = losa_izq.addOrReplaceChild("losa_izq_c4", CubeListBuilder.create()
            .texOffs(88, 104).addBox(-1.5F, -6F, -1.5F, 3F, 7F, 3F)
            .texOffs(96, 122).addBox(-1F, -7.8F, -1F, 2F, 3F, 2F)
            .texOffs(184, 122).addBox(-0.5F, -9.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -4.5F, 1F, -0.45F, 0F, 0F));
        losa_izq_c4.addOrReplaceChild("losa_izq_c4_d0", CubeListBuilder.create()
            .texOffs(192, 104).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition losa_cola = torso.addOrReplaceChild("losa_cola", CubeListBuilder.create()
            .texOffs(106, 94).addBox(-9F, -4.5F, -3.5F, 18F, 3F, 7F)
            .texOffs(78, 114).addBox(-6F, -5.5F, -2.5F, 12F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -11F, 6F, 0.1F, 0F, 0F));
        losa_cola.addOrReplaceChild("losa_cola_d0", CubeListBuilder.create()
            .texOffs(210, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(-8.5F, 0F, 0F, 0F, 0F, 0.22F));
        losa_cola.addOrReplaceChild("losa_cola_c0", CubeListBuilder.create()
            .texOffs(64, 122).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(208, 122).addBox(-0.5F, -4.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.5F, -4.5F, 0.5F, -0.45F, 0F, -0.4F));
        losa_cola.addOrReplaceChild("losa_cola_d1", CubeListBuilder.create()
            .texOffs(228, 56).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 6F)
            , PartPose.offsetAndRotation(8.5F, 0F, 0F, 0F, 0F, -0.22F));
        losa_cola.addOrReplaceChild("losa_cola_c1", CubeListBuilder.create()
            .texOffs(72, 122).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(212, 122).addBox(-0.5F, -4.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.5F, -4.5F, 0.5F, -0.45F, 0F, 0.4F));
        PartDefinition losa_cola_c2 = losa_cola.addOrReplaceChild("losa_cola_c2", CubeListBuilder.create()
            .texOffs(204, 104).addBox(-1.5F, -5F, -1.5F, 3F, 6F, 3F)
            .texOffs(176, 122).addBox(-1F, -6.2F, -1F, 2F, 2F, 2F)
            .texOffs(216, 122).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -4.5F, 1F, -0.55F, 0F, 0F));
        losa_cola_c2.addOrReplaceChild("losa_cola_c2_d0", CubeListBuilder.create()
            .texOffs(198, 114).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -3.6F, -9.6F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(156, 94).addBox(-6F, -1F, -4F, 12F, 2F, 8F)
            , PartPose.offsetAndRotation(0F, 0.3F, -0.7F, 0.1F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_p0", CubeListBuilder.create()
            .texOffs(80, 122).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(220, 122).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4F, 6.5F, -4.5F, 0.25F, 0F, -0.1F));
        cabeza.addOrReplaceChild("cabeza_p1", CubeListBuilder.create()
            .texOffs(88, 122).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(224, 122).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4F, 6.5F, -4.5F, 0.25F, 0F, 0.1F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(80, 41).addBox(-4F, -1.5F, -5.5F, 8F, 3F, 11F)
            , PartPose.offsetAndRotation(-1.5F, -1F, -1F, 0F, 0F, -0.3F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(36, 41).addBox(-1.5F, -3.5F, -4F, 3F, 7F, 8F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-4F, 4.5F, -1F, 0F, 0F, 0.1F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(118, 41).addBox(-4F, -1.5F, -5.5F, 8F, 3F, 11F)
            , PartPose.offsetAndRotation(1.5F, -1F, -1F, 0F, 0F, 0.3F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(58, 41).addBox(-1.5F, -3.5F, -4F, 3F, 7F, 8F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(4F, 4.5F, -1F, 0F, 0F, -0.1F));
        return LayerDefinition.create(malla, 256, 256);
    }
