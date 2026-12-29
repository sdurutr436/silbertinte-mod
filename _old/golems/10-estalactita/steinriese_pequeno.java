    static LayerDefinition steinriese_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(106, 12).addBox(-2.5F, -5F, -2F, 5F, 5F, 4F)
            .texOffs(30, 0).addBox(-4F, -10F, -2.5F, 8F, 7F, 5F)
            .texOffs(80, 0).addBox(-5F, -9F, -2.5F, 10F, 5F, 5F)
            .texOffs(0, 0).addBox(-4F, -9F, -3.5F, 8F, 5F, 7F)
            .texOffs(34, 39).addBox(-4.9F, -9.5F, -4.3F, 5F, 5F, 2F)
            .texOffs(48, 39).addBox(-0.1F, -9.5F, -4.3F, 5F, 5F, 2F)
            .texOffs(40, 12).addBox(-3.5F, -2F, -3F, 7F, 3F, 6F)
            .texOffs(12, 52).addBox(-2F, -5.5F, -4.2F, 4F, 4F, 1F)
            , PartPose.offset(0F, 14.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(16, 46).addBox(-1.5F, -2F, 0F, 3F, 3F, 3F)
            .texOffs(56, 0).addBox(-3F, -7.5F, -3F, 6F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(0, 39).addBox(-2F, -2.5F, -3.3F, 4F, 2F, 5F)
            , PartPose.offset(0F, -10F, -1.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(62, 39).addBox(-1F, 0F, -1F, 2F, 5F, 2F)
            .texOffs(0, 22).addBox(-2.5F, -2.5F, -2F, 4F, 5F, 4F)
            .texOffs(80, 31).addBox(-3.5F, -1.5F, -2F, 6F, 3F, 4F)
            .texOffs(66, 12).addBox(-2.5F, -1.5F, -3F, 4F, 3F, 6F)
            , PartPose.offsetAndRotation(-6.25F, -9F, 0F, 0F, 0F, 0.1F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(64, 46).addBox(-1F, -0.5F, -1F, 2F, 4F, 2F)
            .texOffs(22, 52).addBox(-2F, 0.5F, -1F, 4F, 2F, 2F)
            .texOffs(28, 46).addBox(-1F, 0.5F, -2F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(16, 12).addBox(-1.5F, -1.5F, -1.5F, 3F, 7F, 3F)
            .texOffs(108, 22).addBox(-2.5F, -0.5F, -1.5F, 5F, 5F, 3F)
            .texOffs(110, 0).addBox(-1.5F, -0.5F, -2.5F, 3F, 5F, 5F)
            , PartPose.offsetAndRotation(-2.75F, 14.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(48, 31).addBox(-1.5F, -0.5F, -1.8F, 3F, 5F, 3F)
            .texOffs(100, 39).addBox(-2.5F, 0.5F, -1.8F, 5F, 3F, 3F)
            .texOffs(0, 31).addBox(-1.5F, 0.5F, -2.8F, 3F, 3F, 5F)
            .texOffs(40, 22).addBox(-3F, 3F, -3.8F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(54, 52).addBox(-2F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(60, 52).addBox(-0.5F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(66, 52).addBox(1F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(70, 39).addBox(-1F, 0F, -1F, 2F, 5F, 2F)
            .texOffs(16, 22).addBox(-1.5F, -2.5F, -2F, 4F, 5F, 4F)
            .texOffs(100, 31).addBox(-2.5F, -1.5F, -2F, 6F, 3F, 4F)
            .texOffs(86, 12).addBox(-1.5F, -1.5F, -3F, 4F, 3F, 6F)
            , PartPose.offsetAndRotation(6.25F, -9F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(72, 46).addBox(-1F, -0.5F, -1F, 2F, 4F, 2F)
            .texOffs(34, 52).addBox(-2F, 0.5F, -1F, 4F, 2F, 2F)
            .texOffs(40, 46).addBox(-1F, 0.5F, -2F, 2F, 2F, 4F)
            .texOffs(0, 52).addBox(-2F, 3F, -1.3F, 1F, 4F, 2F)
            .texOffs(94, 39).addBox(-0.5F, 3F, -1.3F, 1F, 5F, 2F)
            .texOffs(6, 52).addBox(1F, 3F, -1.3F, 1F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(28, 12).addBox(-1.5F, -1.5F, -1.5F, 3F, 7F, 3F)
            .texOffs(16, 31).addBox(-2.5F, -0.5F, -1.5F, 5F, 5F, 3F)
            .texOffs(0, 12).addBox(-1.5F, -0.5F, -2.5F, 3F, 5F, 5F)
            , PartPose.offsetAndRotation(2.75F, 14.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(60, 31).addBox(-1.5F, -0.5F, -1.8F, 3F, 5F, 3F)
            .texOffs(0, 46).addBox(-2.5F, 0.5F, -1.8F, 5F, 3F, 3F)
            .texOffs(32, 31).addBox(-1.5F, 0.5F, -2.8F, 3F, 3F, 5F)
            .texOffs(64, 22).addBox(-3F, 3F, -3.8F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(72, 52).addBox(-2F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(78, 52).addBox(-0.5F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(84, 52).addBox(1F, 3F, -5F, 1F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -3.5F, -4.3F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -7.5F, 0F));
        casco.addOrReplaceChild("casco_c0", CubeListBuilder.create()
            .texOffs(72, 31).addBox(-1F, -5F, -1F, 2F, 6F, 2F)
            .texOffs(118, 52).addBox(-0.5F, -6.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1F, -0.35F, 0F, 0F));
        casco.addOrReplaceChild("casco_c1", CubeListBuilder.create()
            .texOffs(32, 22).addBox(-1F, -6F, -1F, 2F, 7F, 2F)
            .texOffs(90, 52).addBox(-0.5F, -7.8F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 1.5F, -0.47F, 0F, 0F));
        casco.addOrReplaceChild("casco_c2", CubeListBuilder.create()
            .texOffs(78, 39).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(122, 52).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2F, 1F, 1F, -0.35F, 0F, -0.24F));
        casco.addOrReplaceChild("casco_c3", CubeListBuilder.create()
            .texOffs(86, 39).addBox(-1F, -4F, -1F, 2F, 5F, 2F)
            .texOffs(0, 58).addBox(-0.5F, -5.2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2F, 1F, 1F, -0.35F, 0F, 0.24F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(80, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(94, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 0F, 0F, -0.2F, 0F, -0.5F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(88, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(98, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 0F, 0F, -0.7F, 0F, -1.2F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(96, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(102, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 0F, 0F, 0.7F, 0F, -1.1F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(104, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(106, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.5F, 0F, 0F, -0.2F, 0F, 0.5F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(112, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(110, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.5F, 0F, 0F, -0.7F, 0F, 1.2F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(120, 46).addBox(-1F, -3.025F, -1F, 2F, 4F, 2F)
            .texOffs(114, 52).addBox(-0.5F, -5.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.5F, 0F, 0F, 0.7F, 0F, 1.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(88, 22).addBox(-2.5F, -1.5F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0F, 0.26F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(18, 39).addBox(-2F, -1.5F, -2F, 4F, 3F, 4F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0.585F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(52, 46).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(0F, 8.5F, 0F, 0F, 0.91F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(46, 52).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 10.5F, 0F, 0F, 1.235F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d4", CubeListBuilder.create()
            .texOffs(4, 58).addBox(-0.5F, -1F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 12F, 0F, 0F, 1.43F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }
