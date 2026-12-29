package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;

final class GolemModelo extends EntityModel<GolemEstado> {
    private static final float[] RITMO = {1.35F, 1, .95F, .75F, .55F};
    private static final ModelPart NADA = new ModelPart(List.of(), Map.of());

    final Tamano tamano;
    final String cuerpo;
    final Identifier piel, brillo;
    final List<Hilo> hilos;
    final float k; // respecto al cuerpo habitual de su tipo
    final ModelPart torso, sello, cabeza, brazoDer, brazoIzq, antebrazoDer, antebrazoIzq, piernaDer, piernaIzq, espinillaDer, espinillaIzq;
    final boolean sinCuello; // la bufanda va aplastada
    private final boolean brote; // todo cabeza
    private final float ritmo;
    private final Animacion animacion;
    private final Function<String, ModelPart> piezas;

    GolemModelo(ModelPart raiz, Tipo tipo, Tamano tamano, String cuerpo) {
        super(raiz);
        this.tamano = tamano;
        this.cuerpo = cuerpo;
        piel = GolemRutas.textura(cuerpo);
        brillo = GolemRutas.textura(cuerpo + "_brillo");
        hilos = GolemModelle.hilos(cuerpo);
        k = tipo.alto(tamano) / tipo.habitual.alto;
        brote = Tipo.arrastra(tipo, tamano);
        sinCuello = brote || Tipo.bivalvo(tipo, tamano) || tamano == Tamano.DIMINUTO;
        ritmo = RITMO[tamano.ordinal()] / RITMO[tipo.habitual.ordinal()];
        animacion = Animacion.de(tipo, tamano);
        piezas = raiz.createPartLookup();
        torso = pieza("torso");
        sello = pieza("sello");
        cabeza = pieza("cabeza");
        brazoDer = pieza("brazo_der");
        brazoIzq = pieza("brazo_izq");
        antebrazoDer = pieza("antebrazo_der");
        antebrazoIzq = pieza("antebrazo_izq");
        piernaDer = pieza("pierna_der");
        piernaIzq = pieza("pierna_izq");
        espinillaDer = pieza("espinilla_der");
        espinillaIzq = pieza("espinilla_izq");
    }

    ModelPart pieza(String nombre) { return Objects.requireNonNullElse(piezas.apply(nombre), NADA); } // vacia si ese tamano no la tiene

    @Override
    public void setupAnim(GolemEstado s) {
        super.setupAnim(s);
        destapar(s);
        if (s.muerte > 0) {
            animacion.morir(this, s.muerte);
            return;
        }
        if (s.pliegue >= 1) {
            animacion.plegar(this, 1);
            if (s.estado == Estado.REPOSANDO) animacion.reposar(this, s);
            return;
        }
        float fase = s.walkAnimationPos * ritmo * animacion.cadencia(), paso = Math.min(s.walkAnimationSpeed * 1.5F, 1);
        animacion.mover(this, s, new Compas(fase, paso, s.ageInTicks, Mth.sin(s.accion * Mth.PI)));
        if (s.estado == Estado.DESPERTANDO) animacion.despertar(this, s);
        if (s.levantado > 0) animacion.levantar(this, s.levantado);
        if (s.herido > 0) animacion.herir(this, s.herido);
        if (s.gesto >= 0) animacion.gesto(this, s.gesto, s.hecho);
        animacion.plegar(this, s.pliegue);
    }

    float brasa(GolemEstado s) { return animacion.brasa(s) * Math.max(0, 1 - 2 * s.muerte); }

    void irAlSello(PoseStack pose) {
        root().translateAndRotate(pose);
        torso.translateAndRotate(pose);
        if (cabeza.hasChild("hoja")) cabeza.translateAndRotate(pose);
        if (piezas.apply("hoja") != null) pieza("hoja").translateAndRotate(pose);
        if (pieza("tapa").hasChild("sello")) { // va encima de la losa
            cabeza.translateAndRotate(pose);
            pieza("tapa").translateAndRotate(pose);
        }
        sello.translateAndRotate(pose);
    }

    void irA(PoseStack pose, Tracht r) {
        boolean enLaCabeza = r.hueco == EquipmentSlot.HEAD;
        root().translateAndRotate(pose);
        torso.translateAndRotate(pose);
        if (enLaCabeza || brote) cabeza.translateAndRotate(pose);
        if (cabeza.hasChild("bola")) pieza("bola").translateAndRotate(pose);
        if (enLaCabeza && piezas.apply("tapa") != null) pieza("tapa").translateAndRotate(pose);
    }

    void apagar(ToDoubleFunction<String> peso) { GolemModelle.apagar(cuerpo, this::pieza, peso); }

    private void destapar(GolemEstado s) { // la ropa sustituye a lo que cubre
        pieza("capa").visible = pieza("cesta").visible = !s.ropa.contains(Tracht.RUCKSACK);
        boolean pelado = !s.ropa.contains(Tracht.STROHHUT) && !s.ropa.contains(Tracht.GRUBENHELM);
        pieza("casco").visible = pelado;
        pieza("copa").visible = pelado || tamano == Tamano.DIMINUTO; // la seta es su propio sombrero
    }

    void andar(float fase, float paso, float zancada, float rodilla) {
        float c = Mth.cos(fase) * paso * zancada, s = Mth.sin(fase) * paso * rodilla;
        piernaDer.xRot += c;
        piernaIzq.xRot -= c;
        espinillaDer.xRot += Math.max(0, -s);
        espinillaIzq.xRot += Math.max(0, s);
    }

    void brazos(float der, float izq) {
        brazoDer.xRot += der;
        brazoIzq.xRot += izq;
    }

    void mirar(GolemEstado s, float tope) {
        cabeza.yRot += Mth.clamp(s.yRot * Mth.DEG_TO_RAD, -tope, tope);
        cabeza.xRot += Mth.clamp(s.xRot * Mth.DEG_TO_RAD, -tope * .6F, tope * .6F);
    }
}
