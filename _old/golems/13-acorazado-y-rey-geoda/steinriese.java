// los modelos de entonces, sacados de GolemModelle.java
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

    static LayerDefinition steinriese_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(140, 0).addBox(-7.5F, -8F, -6.5F, 15F, 9F, 13F)
            .texOffs(76, 0).addBox(-10F, -20F, -5F, 20F, 13F, 12F)
            .texOffs(128, 27).addBox(-14F, -18F, -5F, 28F, 9F, 12F)
            .texOffs(0, 0).addBox(-10F, -18F, -8F, 20F, 9F, 18F)
            .texOffs(220, 156).addBox(-11F, -19F, -9.5F, 9F, 9F, 2F)
            .texOffs(110, 167).addBox(-13F, -18F, -9.5F, 13F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(168, 156).addBox(-11F, -18F, -10.5F, 9F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(56, 186).addBox(-7.5F, -10F, -8.7F, 7F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(96, 186).addBox(-6.6F, -7F, -8.7F, 6F, 3F, 3F)
            .texOffs(132, 186).addBox(-5.7F, -4F, -8.7F, 5F, 3F, 3F)
            .texOffs(0, 167).addBox(2F, -19F, -9.5F, 9F, 9F, 2F)
            .texOffs(140, 167).addBox(0F, -18F, -9.5F, 13F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(194, 156).addBox(2F, -18F, -10.5F, 9F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(76, 186).addBox(0.5F, -10F, -8.7F, 7F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(114, 186).addBox(0.6F, -7F, -8.7F, 6F, 3F, 3F)
            .texOffs(148, 186).addBox(0.7F, -4F, -8.7F, 5F, 3F, 3F)
            .texOffs(0, 178).addBox(-3F, -14F, -12F, 6F, 6F, 2F)
            .texOffs(0, 70).addBox(-7F, -3F, -6F, 14F, 5F, 12F)
            .texOffs(0, 87).addBox(-9F, -2F, -6F, 18F, 3F, 12F, new CubeDeformation(0.03F))
            .texOffs(40, 49).addBox(-7F, -2F, -8F, 14F, 3F, 16F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 11.005F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(182, 102).addBox(-5F, -2F, 5F, 10F, 7F, 7F)
            .texOffs(44, 144).addBox(-7F, -1F, 5F, 14F, 5F, 7F)
            .texOffs(108, 102).addBox(-5F, -1F, 4F, 10F, 5F, 9F)
            .texOffs(100, 70).addBox(-5.5F, -6F, -4.5F, 11F, 8F, 9F)
            .texOffs(0, 144).addBox(-6.5F, -6.8F, -5.1F, 13F, 3F, 9F)
            .texOffs(40, 193).addBox(-1F, -1.5F, -6.3F, 2F, 3F, 2F)
            .texOffs(146, 102).addBox(-4.5F, 0F, -6F, 9F, 5F, 9F)
            .texOffs(80, 193).addBox(-3.8F, 4.5F, -6.2F, 1F, 4F, 1F)
            .texOffs(48, 186).addBox(-1.6F, 4.5F, -6.2F, 1F, 6F, 1F)
            .texOffs(52, 186).addBox(0.6F, 4.5F, -6.2F, 1F, 6F, 1F)
            .texOffs(84, 193).addBox(2.8F, 4.5F, -6.2F, 1F, 4F, 1F)
            , PartPose.offset(0F, -20F, -8.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(48, 27).addBox(-5F, -4F, -5F, 10F, 12F, 10F)
            .texOffs(100, 49).addBox(-7F, -2F, -5F, 14F, 8F, 10F, new CubeDeformation(0.03F))
            .texOffs(196, 0).addBox(-5F, -2F, -7F, 10F, 8F, 14F)
            .texOffs(224, 117).addBox(-3.5F, 7F, -3.5F, 7F, 6F, 7F)
            .texOffs(72, 156).addBox(-4.5F, 8F, -3.5F, 9F, 4F, 7F)
            .texOffs(128, 117).addBox(-3.5F, 8F, -4.5F, 7F, 4F, 9F)
            , PartPose.offsetAndRotation(-18.5F, -19F, 0F, 0F, 0F, 0.1F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(0, 131).addBox(-3.5F, -1F, -3.5F, 7F, 6F, 7F)
            .texOffs(104, 156).addBox(-4.5F, 0F, -3.5F, 9F, 4F, 7F)
            .texOffs(160, 117).addBox(-3.5F, 0F, -4.5F, 7F, 4F, 9F)
            .texOffs(0, 49).addBox(-5F, 4F, -5F, 10F, 11F, 10F)
            .texOffs(52, 70).addBox(-7F, 6F, -5F, 14F, 7F, 10F)
            .texOffs(208, 27).addBox(-5F, 6F, -7F, 10F, 7F, 14F)
            .texOffs(170, 167).addBox(-4.5F, 6F, -7.5F, 9F, 7F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(36, 102).addBox(-3.5F, -1.5F, -3.5F, 7F, 8F, 7F)
            .texOffs(56, 117).addBox(-5.5F, -0.5F, -3.5F, 11F, 6F, 7F)
            .texOffs(140, 70).addBox(-3.5F, -0.5F, -5.5F, 7F, 6F, 11F)
            , PartPose.offsetAndRotation(-7.5F, 11.005F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(28, 131).addBox(-3.5F, -0.5F, -3.8F, 7F, 6F, 7F)
            .texOffs(190, 144).addBox(-5.5F, 0.5F, -3.8F, 11F, 4F, 7F)
            .texOffs(156, 87).addBox(-3.5F, 0.5F, -5.8F, 7F, 4F, 11F)
            .texOffs(60, 87).addBox(-6F, 3.5F, -6.8F, 12F, 3F, 12F, new CubeDeformation(0.03F))
            .texOffs(228, 186).addBox(-5F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            .texOffs(238, 186).addBox(-1.5F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            .texOffs(0, 193).addBox(2F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(88, 27).addBox(-5F, -4F, -5F, 10F, 12F, 10F)
            .texOffs(148, 49).addBox(-7F, -2F, -5F, 14F, 8F, 10F, new CubeDeformation(0.03F))
            .texOffs(0, 27).addBox(-5F, -2F, -7F, 10F, 8F, 14F)
            .texOffs(56, 131).addBox(-3.5F, 7F, -3.5F, 7F, 6F, 7F)
            .texOffs(136, 156).addBox(-4.5F, 8F, -3.5F, 9F, 4F, 7F)
            .texOffs(192, 117).addBox(-3.5F, 8F, -4.5F, 7F, 4F, 9F)
            , PartPose.offsetAndRotation(18.5F, -19F, 0F, 0F, 0F, -0.1F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 117).addBox(-3F, -1F, -3F, 6F, 8F, 6F)
            .texOffs(86, 144).addBox(-4F, 0F, -3F, 8F, 6F, 6F)
            .texOffs(216, 102).addBox(-3F, 0F, -4F, 6F, 6F, 8F)
            .texOffs(84, 131).addBox(-3.5F, 6F, -3.5F, 7F, 6F, 7F)
            .texOffs(0, 156).addBox(-5.5F, 7F, -3.5F, 11F, 4F, 7F)
            .texOffs(192, 87).addBox(-3.5F, 7F, -5.5F, 7F, 4F, 11F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(64, 102).addBox(-3.5F, -1.5F, -3.5F, 7F, 8F, 7F)
            .texOffs(92, 117).addBox(-5.5F, -0.5F, -3.5F, 11F, 6F, 7F)
            .texOffs(176, 70).addBox(-3.5F, -0.5F, -5.5F, 7F, 6F, 11F)
            , PartPose.offsetAndRotation(7.5F, 11.005F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(112, 131).addBox(-3.5F, -0.5F, -3.8F, 7F, 6F, 7F)
            .texOffs(36, 156).addBox(-5.5F, 0.5F, -3.8F, 11F, 4F, 7F)
            .texOffs(0, 102).addBox(-3.5F, 0.5F, -5.8F, 7F, 4F, 11F)
            .texOffs(108, 87).addBox(-6F, 3.5F, -6.8F, 12F, 3F, 12F, new CubeDeformation(0.03F))
            .texOffs(10, 193).addBox(-5F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            .texOffs(20, 193).addBox(-1.5F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            .texOffs(30, 193).addBox(2F, 3.5F, -8F, 3F, 3F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -11F, -12.1F));
        torso.addOrReplaceChild("torso_r0", CubeListBuilder.create()
            .texOffs(34, 167).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            , PartPose.offsetAndRotation(-8F, 1.5F, -5F, 0.1F, 0F, 0.25F));
        torso.addOrReplaceChild("torso_r1", CubeListBuilder.create()
            .texOffs(54, 167).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            , PartPose.offsetAndRotation(8F, 1.5F, -5F, 0.1F, 0F, -0.25F));
        PartDefinition torso_c0 = torso.addOrReplaceChild("torso_c0", CubeListBuilder.create()
            .texOffs(196, 49).addBox(-2.5F, -12F, -2.5F, 5F, 13F, 5F)
            .texOffs(16, 178).addBox(-1.5F, -15F, -1.5F, 3F, 5F, 3F)
            .texOffs(204, 178).addBox(-1F, -17.4F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -17F, 7F, -0.76F, 0F, 0F));
        torso_c0.addOrReplaceChild("torso_c0_d0", CubeListBuilder.create()
            .texOffs(212, 70).addBox(-2.5F, -6F, -2.5F, 5F, 12F, 5F)
            , PartPose.offsetAndRotation(0F, -6.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c2 = torso.addOrReplaceChild("torso_c2", CubeListBuilder.create()
            .texOffs(24, 117).addBox(-2F, -9F, -2F, 4F, 10F, 4F)
            .texOffs(108, 178).addBox(-1.5F, -11.4F, -1.5F, 3F, 4F, 3F)
            .texOffs(88, 193).addBox(-0.5F, -13.4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-7F, -18F, 7F, -0.69F, 0F, -0.385F));
        torso_c2.addOrReplaceChild("torso_c2_d0", CubeListBuilder.create()
            .texOffs(140, 131).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(0F, -4.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c4 = torso.addOrReplaceChild("torso_c4", CubeListBuilder.create()
            .texOffs(92, 102).addBox(-2F, -10F, -2F, 4F, 11F, 4F)
            .texOffs(120, 178).addBox(-1.5F, -12.4F, -1.5F, 3F, 4F, 3F)
            .texOffs(92, 193).addBox(-0.5F, -14.4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(7F, -18F, 7F, -0.69F, 0F, 0.385F));
        torso_c4.addOrReplaceChild("torso_c4_d0", CubeListBuilder.create()
            .texOffs(40, 117).addBox(-2F, -5F, -2F, 4F, 10F, 4F)
            , PartPose.offsetAndRotation(0F, -5.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c6 = torso.addOrReplaceChild("torso_c6", CubeListBuilder.create()
            .texOffs(156, 131).addBox(-2F, -8F, -2F, 4F, 9F, 4F)
            .texOffs(132, 178).addBox(-1.5F, -10.4F, -1.5F, 3F, 4F, 3F)
            .texOffs(96, 193).addBox(-0.5F, -12.4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-3.5F, -12F, 7F, -1.11F, 0F, -0.193F));
        torso_c6.addOrReplaceChild("torso_c6_d0", CubeListBuilder.create()
            .texOffs(114, 144).addBox(-2F, -4F, -2F, 4F, 8F, 4F)
            , PartPose.offsetAndRotation(0F, -4.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c8 = torso.addOrReplaceChild("torso_c8", CubeListBuilder.create()
            .texOffs(172, 131).addBox(-2F, -8F, -2F, 4F, 9F, 4F)
            .texOffs(144, 178).addBox(-1.5F, -10.4F, -1.5F, 3F, 4F, 3F)
            .texOffs(100, 193).addBox(-0.5F, -12.4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(4F, -12F, 7F, -1.11F, 0F, 0.22F));
        torso_c8.addOrReplaceChild("torso_c8_d0", CubeListBuilder.create()
            .texOffs(130, 144).addBox(-2F, -4F, -2F, 4F, 8F, 4F)
            , PartPose.offsetAndRotation(0F, -4.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c10 = torso.addOrReplaceChild("torso_c10", CubeListBuilder.create()
            .texOffs(74, 167).addBox(-1.5F, -6F, -1.5F, 3F, 7F, 3F)
            .texOffs(48, 193).addBox(-1F, -7.8F, -1F, 2F, 3F, 2F)
            .texOffs(136, 193).addBox(-0.5F, -9.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -7F, 7F, -1.46F, 0F, 0F));
        torso_c10.addOrReplaceChild("torso_c10_d0", CubeListBuilder.create()
            .texOffs(192, 167).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c12 = torso.addOrReplaceChild("torso_c12", CubeListBuilder.create()
            .texOffs(86, 167).addBox(-1.5F, -6F, -1.5F, 3F, 7F, 3F)
            .texOffs(56, 193).addBox(-1F, -7.8F, -1F, 2F, 3F, 2F)
            .texOffs(140, 193).addBox(-0.5F, -9.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-10F, -13F, 7F, -1.04F, 0F, -0.55F));
        torso_c12.addOrReplaceChild("torso_c12_d0", CubeListBuilder.create()
            .texOffs(204, 167).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition torso_c14 = torso.addOrReplaceChild("torso_c14", CubeListBuilder.create()
            .texOffs(98, 167).addBox(-1.5F, -6F, -1.5F, 3F, 7F, 3F)
            .texOffs(64, 193).addBox(-1F, -7.8F, -1F, 2F, 3F, 2F)
            .texOffs(144, 193).addBox(-0.5F, -9.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(10F, -13F, 7F, -1.04F, 0F, 0.55F));
        torso_c14.addOrReplaceChild("torso_c14_d0", CubeListBuilder.create()
            .texOffs(216, 167).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -6F, 0F));
        casco.addOrReplaceChild("casco_c0", CubeListBuilder.create()
            .texOffs(212, 178).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(160, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.5F, 1F, 1.25F, -0.12F, 0F, -0.315F));
        casco.addOrReplaceChild("casco_c1", CubeListBuilder.create()
            .texOffs(228, 167).addBox(-1F, -6F, -1F, 2F, 7F, 2F)
            .texOffs(164, 193).addBox(-0.5F, -7.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.3F, 1F, 0.15F, -0.12F, 0F, -0.161F));
        PartDefinition casco_c2 = casco.addOrReplaceChild("casco_c2", CubeListBuilder.create()
            .texOffs(178, 144).addBox(-1.5F, -8F, -1.5F, 3F, 9F, 3F)
            .texOffs(72, 193).addBox(-1F, -9.8F, -1F, 2F, 3F, 2F)
            .texOffs(148, 193).addBox(-0.5F, -11.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1F, -0.12F, 0F, 0F));
        casco_c2.addOrReplaceChild("casco_c2_d0", CubeListBuilder.create()
            .texOffs(22, 167).addBox(-1.5F, -4F, -1.5F, 3F, 8F, 3F)
            , PartPose.offsetAndRotation(0F, -4.4F, 0F, 0F, 0.785F, 0F));
        casco.addOrReplaceChild("casco_c4", CubeListBuilder.create()
            .texOffs(236, 167).addBox(-1F, -6F, -1F, 2F, 7F, 2F)
            .texOffs(168, 193).addBox(-0.5F, -7.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.3F, 1F, 0.15F, -0.12F, 0F, 0.161F));
        casco.addOrReplaceChild("casco_c5", CubeListBuilder.create()
            .texOffs(220, 178).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(172, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.5F, 1F, 1.25F, -0.12F, 0F, 0.315F));
        PartDefinition brazo_der_c0 = brazo_der.addOrReplaceChild("brazo_der_c0", CubeListBuilder.create()
            .texOffs(188, 131).addBox(-2F, -8F, -2F, 4F, 9F, 4F)
            .texOffs(164, 186).addBox(-1.5F, -9.8F, -1.5F, 3F, 3F, 3F)
            .texOffs(152, 193).addBox(-0.5F, -11.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-1F, -1F, 0F, -0.05F, 0F, -0.45F));
        brazo_der_c0.addOrReplaceChild("brazo_der_c0_d0", CubeListBuilder.create()
            .texOffs(146, 144).addBox(-2F, -4F, -2F, 4F, 8F, 4F)
            , PartPose.offsetAndRotation(0F, -4.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_der_c2 = brazo_der.addOrReplaceChild("brazo_der_c2", CubeListBuilder.create()
            .texOffs(76, 178).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(176, 193).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            .texOffs(180, 193).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.129F, -1F, 1.651F, 0.445F, 0F, -0.789F));
        brazo_der_c2.addOrReplaceChild("brazo_der_c2_d0", CubeListBuilder.create()
            .texOffs(228, 178).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_der_c4 = brazo_der.addOrReplaceChild("brazo_der_c4", CubeListBuilder.create()
            .texOffs(28, 178).addBox(-1.5F, -4F, -1.5F, 3F, 5F, 3F)
            .texOffs(104, 193).addBox(-1F, -5.2F, -1F, 2F, 2F, 2F)
            .texOffs(184, 193).addBox(-0.5F, -6.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.651F, -1F, -1.129F, -0.389F, 0F, -0.945F));
        brazo_der_c4.addOrReplaceChild("brazo_der_c4_d0", CubeListBuilder.create()
            .texOffs(156, 178).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_der_c6 = brazo_der.addOrReplaceChild("brazo_der_c6", CubeListBuilder.create()
            .texOffs(84, 178).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(188, 193).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            .texOffs(192, 193).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.129F, -1F, -1.651F, -0.545F, 0F, -0.111F));
        brazo_der_c6.addOrReplaceChild("brazo_der_c6_d0", CubeListBuilder.create()
            .texOffs(236, 178).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_der_c8 = brazo_der.addOrReplaceChild("brazo_der_c8", CubeListBuilder.create()
            .texOffs(40, 178).addBox(-1.5F, -4F, -1.5F, 3F, 5F, 3F)
            .texOffs(112, 193).addBox(-1F, -5.2F, -1F, 2F, 2F, 2F)
            .texOffs(196, 193).addBox(-0.5F, -6.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.651F, -1F, 1.129F, 0.289F, 0F, 0.045F));
        brazo_der_c8.addOrReplaceChild("brazo_der_c8_d0", CubeListBuilder.create()
            .texOffs(168, 178).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_izq_c0 = brazo_izq.addOrReplaceChild("brazo_izq_c0", CubeListBuilder.create()
            .texOffs(204, 131).addBox(-2F, -8F, -2F, 4F, 9F, 4F)
            .texOffs(176, 186).addBox(-1.5F, -9.8F, -1.5F, 3F, 3F, 3F)
            .texOffs(156, 193).addBox(-0.5F, -11.4F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1F, -1F, 0F, -0.05F, 0F, 0.45F));
        brazo_izq_c0.addOrReplaceChild("brazo_izq_c0_d0", CubeListBuilder.create()
            .texOffs(162, 144).addBox(-2F, -4F, -2F, 4F, 8F, 4F)
            , PartPose.offsetAndRotation(0F, -4.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_izq_c2 = brazo_izq.addOrReplaceChild("brazo_izq_c2", CubeListBuilder.create()
            .texOffs(92, 178).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(200, 193).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            .texOffs(204, 193).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.129F, -1F, 1.651F, 0.445F, 0F, 0.111F));
        brazo_izq_c2.addOrReplaceChild("brazo_izq_c2_d0", CubeListBuilder.create()
            .texOffs(244, 178).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_izq_c4 = brazo_izq.addOrReplaceChild("brazo_izq_c4", CubeListBuilder.create()
            .texOffs(52, 178).addBox(-1.5F, -4F, -1.5F, 3F, 5F, 3F)
            .texOffs(120, 193).addBox(-1F, -5.2F, -1F, 2F, 2F, 2F)
            .texOffs(208, 193).addBox(-0.5F, -6.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.651F, -1F, -1.129F, -0.389F, 0F, -0.045F));
        brazo_izq_c4.addOrReplaceChild("brazo_izq_c4_d0", CubeListBuilder.create()
            .texOffs(180, 178).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_izq_c6 = brazo_izq.addOrReplaceChild("brazo_izq_c6", CubeListBuilder.create()
            .texOffs(100, 178).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(212, 193).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            .texOffs(216, 193).addBox(-0.5F, -7.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.129F, -1F, -1.651F, -0.545F, 0F, 0.789F));
        brazo_izq_c6.addOrReplaceChild("brazo_izq_c6_d0", CubeListBuilder.create()
            .texOffs(0, 186).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -2.9F, 0F, 0F, 0.785F, 0F));
        PartDefinition brazo_izq_c8 = brazo_izq.addOrReplaceChild("brazo_izq_c8", CubeListBuilder.create()
            .texOffs(64, 178).addBox(-1.5F, -4F, -1.5F, 3F, 5F, 3F)
            .texOffs(128, 193).addBox(-1F, -5.2F, -1F, 2F, 2F, 2F)
            .texOffs(220, 193).addBox(-0.5F, -6.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.651F, -1F, 1.129F, 0.289F, 0F, 0.945F));
        brazo_izq_c8.addOrReplaceChild("brazo_izq_c8_d0", CubeListBuilder.create()
            .texOffs(192, 178).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0F, 0.785F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_c0", CubeListBuilder.create()
            .texOffs(8, 186).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(224, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 9.5F, -5.5F, 1.571F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_c1", CubeListBuilder.create()
            .texOffs(188, 186).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(248, 193).addBox(-0.5F, -3.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-3F, 8F, -5.5F, 1.391F, 0.3F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_c2", CubeListBuilder.create()
            .texOffs(196, 186).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(252, 193).addBox(-0.5F, -3.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(3F, 8F, -5.5F, 1.391F, -0.3F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_c3", CubeListBuilder.create()
            .texOffs(204, 186).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(0, 198).addBox(-0.5F, -3.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.7F, 11.5F, -5.5F, 1.811F, 0.17F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_c4", CubeListBuilder.create()
            .texOffs(212, 186).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(4, 198).addBox(-0.5F, -3.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(2F, 11.5F, -5.5F, 1.811F, -0.2F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_c0", CubeListBuilder.create()
            .texOffs(16, 186).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(228, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.05F, 10F, -3.5F, 2.892F, 0F, -0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_c1", CubeListBuilder.create()
            .texOffs(24, 186).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(232, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.35F, 10F, -3.5F, 2.892F, 0F, -0.04F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_c2", CubeListBuilder.create()
            .texOffs(32, 186).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(236, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(1.35F, 10F, -3.5F, 2.892F, 0F, 0.04F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_c3", CubeListBuilder.create()
            .texOffs(40, 186).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(240, 193).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.05F, 10F, -3.5F, 2.892F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_c4", CubeListBuilder.create()
            .texOffs(220, 186).addBox(-1F, -3F, -1F, 2F, 4F, 2F)
            .texOffs(244, 193).addBox(-0.5F, -4.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-5F, 9F, 1F, 3.142F, 0F, 0.4F));
        return LayerDefinition.create(malla, 256, 256);
    }
