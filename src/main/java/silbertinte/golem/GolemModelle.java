package silbertinte.golem;

import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.core.Direction;

// generado por herramientas/golem.py
final class GolemModelle {
    static LayerDefinition crear(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> lehmling_diminuto();
            case "lehmling_pequeno" -> lehmling_pequeno();
            case "clay_ancho_a_cratera" -> clay_ancho_a_cratera();
            case "lehmling_grande" -> lehmling_grande();
            case "lehmling_coloso" -> lehmling_coloso();
            case "silberling_diminuto" -> silberling_diminuto();
            case "silberling_pequeno" -> silberling_pequeno();
            case "silberling_ancho" -> silberling_ancho();
            case "silberling_grande" -> silberling_grande();
            case "silberling_coloso" -> silberling_coloso();
            case "steinriese_diminuto" -> steinriese_diminuto();
            case "steinriese_pequeno" -> steinriese_pequeno();
            case "steinriese_ancho" -> steinriese_ancho();
            case "steinriese_grande" -> steinriese_grande();
            case "steinriese_coloso" -> steinriese_coloso();
            case "eichenriese_diminuto" -> eichenriese_diminuto();
            case "eichenriese_pequeno" -> eichenriese_pequeno();
            case "eichenriese_ancho" -> eichenriese_ancho();
            case "eichenriese_grande" -> eichenriese_grande();
            case "eichenriese_coloso" -> eichenriese_coloso();
            case "minero_diminuto" -> minero_diminuto();
            case "minero_pequeno" -> minero_pequeno();
            case "minero_ancho" -> minero_ancho();
            case "minero_grande" -> minero_grande();
            case "minero_coloso" -> minero_coloso();
            case "barrenero_diminuto" -> barrenero_diminuto();
            case "barrenero_pequeno" -> barrenero_pequeno();
            case "barrenero_ancho" -> barrenero_ancho();
            case "barrenero_grande" -> barrenero_grande();
            case "barrenero_coloso" -> barrenero_coloso();
            case "clay_ancho_b_barril" -> clay_ancho_b_barril();
            case "steinriese_pequeno_diestro" -> steinriese_pequeno_diestro();
            case "steinriese_pequeno_zurdo" -> steinriese_pequeno_zurdo();
            case "steinriese_pequeno_manco" -> steinriese_pequeno_manco();
            case "tracht" -> tracht();
            case "tinta" -> tinta();
            default -> throw new IllegalArgumentException(cuerpo);
        };
    }

    static void apagar(String cuerpo, Function<String, ModelPart> pieza, ToDoubleFunction<String> peso) {
        switch (cuerpo) {
            case "lehmling_diminuto" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 1.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 1.7F, 0F, 0.06F, 0F, -0.1F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.233F, 0F, 0.22F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "lehmling_pequeno" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 10.8F, 2F, 0.1F, 0F, 0.06F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 2.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), -1F, 2.2F, -0.8F, 0.13F, 0F, -0.12F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.25F, 0F, 0.1F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.45F, 0F, -0.05F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), -0.5F, 8.6F, -4F, -1.42F, 0.22F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0.5F, 8.6F, -4F, -1.5F, -0.16F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.1F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.05F, 0F, 0F);
            }
            case "clay_ancho_a_cratera" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 8F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 4.6F, 0F, 0.08F, -0.2F, -0.1F);
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 1F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 3F, 0F, 0F, 0F, 0F, -0.1F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, -8.3F, 0F, 0.16F, 0F, 0.08F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), -1F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), -3F, 0F, 0F, 0F, 0F, 0.1F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, -8.3F, 0F, 0.16F, 0F, -0.08F);
            }
            case "lehmling_grande" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 8F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 5.2F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 5.2F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 4.5F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 5F, 0F, 0F, 0F, 0F, -0.1F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, -7F, 0F, 0.16F, 0F, 0.08F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), -4.5F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), -5F, 0F, 0F, 0F, 0F, 0.1F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, -7F, 0F, 0.16F, 0F, -0.08F);
            }
            case "lehmling_coloso" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 21F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 6.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 6.4F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 1.5F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 6F, 3F, 0F, 0F, 0F, -0.1F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, -15F, 0F, 0.16F, 0F, 0.08F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), -1.5F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), -6F, 3F, 0F, 0F, 0F, 0.1F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, -15F, 0F, 0.16F, 0F, -0.08F);
            }
            case "steinriese_diminuto" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0F, 0F, 0.25F, 0F, 0F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.13F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 0F, 0F, 0.2F, 0F, 0F);
                suma(pieza.apply("rodante"), (float) peso.applyAsDouble("rodante"), -4.6F, 0F, -2.9F, 0F, 0F, 0F);
            }
            case "steinriese_pequeno" -> {
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.13F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 0F, 0F, 0.24F, 0F, 0.1F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 1.3F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("tronco"), (float) peso.applyAsDouble("tronco"), 0F, 0F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("cadera"), (float) peso.applyAsDouble("cadera"), 0F, 2F, 1F, 0F, -0F, 0F);
                suma(pieza.apply("rodilla_der"), (float) peso.applyAsDouble("rodilla_der"), 0.605F, 5.286F, 0.2F, 0F, -0F, -0.5F);
                suma(pieza.apply("muslo_der"), (float) peso.applyAsDouble("muslo_der"), 1.327F, 0.955F, 0F, 0F, -0F, -0.5F);
                suma(pieza.apply("pie_der"), (float) peso.applyAsDouble("pie_der"), 4.12F, -0.262F, 0F, 0F, 1.571F, -0.3F);
                suma(pieza.apply("rodilla_izq"), (float) peso.applyAsDouble("rodilla_izq"), -0.605F, 5.286F, 0.2F, 0F, -0F, 0.5F);
                suma(pieza.apply("muslo_izq"), (float) peso.applyAsDouble("muslo_izq"), -2.204F, 0.475F, 0F, 0F, -1.571F, 0.5F);
                suma(pieza.apply("pie_izq"), (float) peso.applyAsDouble("pie_izq"), -3.164F, 0.034F, 0F, 0F, -0F, 0.3F);
                suma(pieza.apply("hombro_der"), (float) peso.applyAsDouble("hombro_der"), 6.649F, 1.127F, 0F, 0F, -3.142F, 0.3F);
                suma(pieza.apply("canto1_der"), (float) peso.applyAsDouble("canto1_der"), 16.477F, -4.117F, -2.516F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto2_der"), (float) peso.applyAsDouble("canto2_der"), 1.677F, 2.397F, 2.386F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto3_der"), (float) peso.applyAsDouble("canto3_der"), 2.677F, 3.466F, 2.676F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("hombro_izq"), (float) peso.applyAsDouble("hombro_izq"), -5.172F, 5.904F, 0F, 0F, 3.142F, -0.3F);
                suma(pieza.apply("canto1_izq"), (float) peso.applyAsDouble("canto1_izq"), -16.477F, 0.819F, -1.72F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto2_izq"), (float) peso.applyAsDouble("canto2_izq"), -1.677F, 2.397F, 2.386F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto3_izq"), (float) peso.applyAsDouble("canto3_izq"), -2.677F, 3.466F, 2.676F, 0.16F, 0F, -0.628F);
            }
            case "steinriese_ancho" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.468F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.468F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.468F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "steinriese_grande" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.406F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.406F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.1F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.1F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.406F, 0F, 0.1F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "steinriese_coloso" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.763F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.763F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.763F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "eichenriese_diminuto" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.234F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.234F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("copa"), (float) peso.applyAsDouble("copa"), 0F, 0F, 0F, 0.12F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.234F, 0F, 0.15F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.45F, 0F, 0.05F);
            }
            case "eichenriese_pequeno" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.598F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.598F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("copa"), (float) peso.applyAsDouble("copa"), 0F, 0F, 0F, 0.12F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.598F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.45F, 0F, 0.05F);
            }
            case "eichenriese_ancho" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.47F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.47F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("copa"), (float) peso.applyAsDouble("copa"), 0F, 0F, 0F, 0.12F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.47F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.45F, 0F, 0.05F);
            }
            case "eichenriese_grande" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("copa"), (float) peso.applyAsDouble("copa"), 0F, 0F, 0F, 0.12F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.465F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.45F, 0F, 0.05F);
            }
            case "eichenriese_coloso" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.885F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.885F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("copa"), (float) peso.applyAsDouble("copa"), 0F, 0F, 0F, 0.12F, 0F, 0F);
                suma(pieza.apply("barba"), (float) peso.applyAsDouble("barba"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.885F, 0F, 0.3F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.45F, 0F, 0.05F);
            }
            case "minero_diminuto" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.293F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.293F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.7F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.7F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.4F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.293F, 0F, 0.1F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.35F, 0F, 0.05F);
            }
            case "minero_pequeno" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.66F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.66F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, 0.1F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, 0.1F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.4F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.66F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.35F, 0F, 0.05F);
            }
            case "minero_ancho" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.6F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.6F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.4F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.465F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.35F, 0F, 0.05F);
            }
            case "minero_grande" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.463F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.463F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -1.5F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -1.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.4F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.463F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.35F, 0F, 0.05F);
            }
            case "minero_coloso" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.955F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.955F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.4F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.955F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.35F, 0F, 0.05F);
            }
            case "barrenero_diminuto" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.234F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.234F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -1.1F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -1.1F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.45F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.234F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.3F, 0F, 0.05F);
            }
            case "barrenero_pequeno" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.536F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.536F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.7F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.7F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.45F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.536F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.3F, 0F, 0.05F);
            }
            case "barrenero_ancho" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.468F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.468F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.8F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.8F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.45F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.468F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.3F, 0F, 0.05F);
            }
            case "barrenero_grande" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.9F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.9F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.45F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.465F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.3F, 0F, 0.05F);
            }
            case "barrenero_coloso" -> {
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 0F, 0.893F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), 0F, 0.893F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 0F, 0F, 0F, -0.9F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), 0F, 0F, 0F, -0.9F, 0F, 0F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, 0F, 0F, 0.45F, 0F, 0F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, 0F, 0F, 0.35F, 0F, 0F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 0.893F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.3F, 0F, 0.05F);
            }
            case "clay_ancho_b_barril" -> {
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 9F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("dentro"), (float) peso.applyAsDouble("dentro"), 0F, 5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 4.6F, 0F, 0.08F, -0.2F, -0.1F);
                suma(pieza.apply("pierna_der"), (float) peso.applyAsDouble("pierna_der"), 2F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("espinilla_der"), (float) peso.applyAsDouble("espinilla_der"), 0F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("brazo_der"), (float) peso.applyAsDouble("brazo_der"), 2F, 0F, 0F, 0F, 0F, -0.06F);
                suma(pieza.apply("antebrazo_der"), (float) peso.applyAsDouble("antebrazo_der"), 0F, -5.3F, 0F, 0.16F, 0F, 0.048F);
                suma(pieza.apply("pierna_izq"), (float) peso.applyAsDouble("pierna_izq"), -2F, 0F, 0F, 0F, 0F, 0.04F);
                suma(pieza.apply("espinilla_izq"), (float) peso.applyAsDouble("espinilla_izq"), 0F, 0F, 0F, 0F, 0F, -0.04F);
                suma(pieza.apply("brazo_izq"), (float) peso.applyAsDouble("brazo_izq"), -2F, 0F, 0F, 0F, 0F, 0.06F);
                suma(pieza.apply("antebrazo_izq"), (float) peso.applyAsDouble("antebrazo_izq"), 0F, -5.3F, 0F, 0.16F, 0F, -0.048F);
            }
            case "steinriese_pequeno_diestro" -> {
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.13F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 0F, 0F, 0.24F, 0F, 0.1F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 1.3F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("tronco"), (float) peso.applyAsDouble("tronco"), 0F, 0F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("cadera"), (float) peso.applyAsDouble("cadera"), 0F, 2F, 1F, 0F, -0F, 0F);
                suma(pieza.apply("rodilla_der"), (float) peso.applyAsDouble("rodilla_der"), 0.605F, 5.286F, 0.2F, 0F, -0F, -0.5F);
                suma(pieza.apply("muslo_der"), (float) peso.applyAsDouble("muslo_der"), 1.327F, 0.955F, 0F, 0F, 1.571F, -0.5F);
                suma(pieza.apply("pie_der"), (float) peso.applyAsDouble("pie_der"), 4.12F, -0.262F, 0F, 0F, -0F, -0.3F);
                suma(pieza.apply("rodilla_izq"), (float) peso.applyAsDouble("rodilla_izq"), -0.605F, 5.286F, 0.2F, 0F, -0F, 0.5F);
                suma(pieza.apply("muslo_izq"), (float) peso.applyAsDouble("muslo_izq"), -2.204F, 0.475F, 0F, 0F, -0.7F, 0.5F);
                suma(pieza.apply("pie_izq"), (float) peso.applyAsDouble("pie_izq"), -3.164F, 0.034F, 0F, 0F, -1.571F, 0.3F);
                suma(pieza.apply("hombro_der"), (float) peso.applyAsDouble("hombro_der"), 6.649F, 1.127F, 0F, 0F, -3.142F, 0.3F);
                suma(pieza.apply("canto1_der"), (float) peso.applyAsDouble("canto1_der"), 16.477F, -4.117F, -2.516F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto1_izq"), (float) peso.applyAsDouble("canto1_izq"), 4.677F, -1.341F, -1.72F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto2_der"), (float) peso.applyAsDouble("canto2_der"), 3.077F, 0.237F, 2.386F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto3_der"), (float) peso.applyAsDouble("canto3_der"), 1.277F, 1.306F, 2.676F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("hombro_izq"), (float) peso.applyAsDouble("hombro_izq"), -5.172F, 5.904F, 0F, 0F, 3.142F, -0.3F);
                suma(pieza.apply("canto2_izq"), (float) peso.applyAsDouble("canto2_izq"), -3.077F, 4.557F, 2.386F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto3_izq"), (float) peso.applyAsDouble("canto3_izq"), -1.277F, 5.626F, 2.676F, 0.16F, 0F, -0.628F);
            }
            case "steinriese_pequeno_zurdo" -> {
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.13F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 0F, 0F, 0.24F, 0F, 0.1F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 1.3F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("tronco"), (float) peso.applyAsDouble("tronco"), 0F, 0F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("cadera"), (float) peso.applyAsDouble("cadera"), 0F, 2F, 1F, 0F, -0F, 0F);
                suma(pieza.apply("rodilla_der"), (float) peso.applyAsDouble("rodilla_der"), 0.605F, 5.286F, 0.2F, 0F, -0F, -0.5F);
                suma(pieza.apply("muslo_der"), (float) peso.applyAsDouble("muslo_der"), 1.327F, 0.955F, 0F, 0F, 0.7F, -0.5F);
                suma(pieza.apply("pie_der"), (float) peso.applyAsDouble("pie_der"), 4.12F, -0.262F, 0F, 0F, -0F, -0.3F);
                suma(pieza.apply("rodilla_izq"), (float) peso.applyAsDouble("rodilla_izq"), -0.605F, 5.286F, 0.2F, 0F, -0F, 0.5F);
                suma(pieza.apply("muslo_izq"), (float) peso.applyAsDouble("muslo_izq"), -2.204F, 0.475F, 0F, 0F, -0F, 0.5F);
                suma(pieza.apply("pie_izq"), (float) peso.applyAsDouble("pie_izq"), -3.164F, 0.034F, 0F, 0F, -1.571F, 0.3F);
                suma(pieza.apply("hombro_der"), (float) peso.applyAsDouble("hombro_der"), 6.649F, 1.127F, 0F, 0F, -3.142F, 0.3F);
                suma(pieza.apply("canto2_der"), (float) peso.applyAsDouble("canto2_der"), 3.077F, 4.557F, 2.386F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto3_der"), (float) peso.applyAsDouble("canto3_der"), 1.277F, 5.626F, 2.676F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("hombro_izq"), (float) peso.applyAsDouble("hombro_izq"), -5.172F, 5.904F, 0F, 0F, 3.142F, -0.3F);
                suma(pieza.apply("canto1_der"), (float) peso.applyAsDouble("canto1_der"), -6.077F, -4.117F, -2.516F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto1_izq"), (float) peso.applyAsDouble("canto1_izq"), -15.077F, -1.341F, -1.72F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto2_izq"), (float) peso.applyAsDouble("canto2_izq"), -3.077F, 0.237F, 2.386F, 0.16F, 0F, -0.628F);
                suma(pieza.apply("canto3_izq"), (float) peso.applyAsDouble("canto3_izq"), -1.277F, 1.306F, 2.676F, 0.16F, 0F, -0.628F);
            }
            case "steinriese_pequeno_manco" -> {
                suma(pieza.apply("cabeza"), (float) peso.applyAsDouble("cabeza"), 0F, 0F, 0F, 0.13F, 0F, 0F);
                suma(pieza.apply("tapa"), (float) peso.applyAsDouble("tapa"), 0F, 0F, 0F, 0.24F, 0F, 0.1F);
                suma(pieza.apply("torso"), (float) peso.applyAsDouble("torso"), 0F, 1.3F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("tronco"), (float) peso.applyAsDouble("tronco"), 0F, 0F, 0F, 0F, -0F, 0F);
                suma(pieza.apply("cadera"), (float) peso.applyAsDouble("cadera"), 0F, 2F, 1F, 0F, -0F, 0F);
                suma(pieza.apply("rodilla_der"), (float) peso.applyAsDouble("rodilla_der"), 0.605F, 5.286F, 0.2F, 0F, -0F, -0.5F);
                suma(pieza.apply("muslo_der"), (float) peso.applyAsDouble("muslo_der"), 1.327F, 0.955F, 0F, 0F, -0F, -0.5F);
                suma(pieza.apply("pie_der"), (float) peso.applyAsDouble("pie_der"), 4.12F, -0.262F, 0F, 0F, 0.7F, -0.3F);
                suma(pieza.apply("rodilla_izq"), (float) peso.applyAsDouble("rodilla_izq"), -0.605F, 5.286F, 0.2F, 0F, -0F, 0.5F);
                suma(pieza.apply("muslo_izq"), (float) peso.applyAsDouble("muslo_izq"), -2.204F, 0.475F, 0F, 0F, -1.571F, 0.5F);
                suma(pieza.apply("pie_izq"), (float) peso.applyAsDouble("pie_izq"), -3.164F, 0.034F, 0F, 0F, -1.571F, 0.3F);
                suma(pieza.apply("hombro_der"), (float) peso.applyAsDouble("hombro_der"), 6.649F, 1.127F, 0F, 0F, -3.142F, 0.3F);
                suma(pieza.apply("canto1_der"), (float) peso.applyAsDouble("canto1_der"), 16.477F, -4.117F, -2.516F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto1_izq"), (float) peso.applyAsDouble("canto1_izq"), 4.677F, -1.341F, -1.72F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto2_der"), (float) peso.applyAsDouble("canto2_der"), 3.077F, 0.237F, 2.386F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto2_izq"), (float) peso.applyAsDouble("canto2_izq"), 18.077F, -2.643F, 2.386F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("canto3_der"), (float) peso.applyAsDouble("canto3_der"), 2.677F, -1.574F, 2.676F, 0.16F, -0F, 0.628F);
                suma(pieza.apply("hombro_izq"), (float) peso.applyAsDouble("hombro_izq"), -5.172F, 5.904F, 0F, 0F, 3.142F, -0.3F);
                suma(pieza.apply("canto3_izq"), (float) peso.applyAsDouble("canto3_izq"), -2.677F, 8.506F, 2.676F, 0.16F, 0F, -0.628F);
            }
            default -> throw new IllegalArgumentException(cuerpo);
        }
    }

    private static void suma(ModelPart p, float peso, float x, float y, float z, float rx, float ry, float rz) {
        p.x += x * peso;
        p.y += y * peso;
        p.z += z * peso;
        p.xRot += rx * peso;
        p.yRot += ry * peso;
        p.zRot += rz * peso;
    }

    // medio lado, pixeles del trazo y fila de siegel.png
    static float[] sello(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> new float[] {0.094F, 5, 0};
            case "lehmling_pequeno" -> new float[] {0.094F, 5, 0};
            case "clay_ancho_a_cratera" -> new float[] {0.125F, 5, 0};
            case "lehmling_grande" -> new float[] {0.156F, 5, 0};
            case "lehmling_coloso" -> new float[] {0.188F, 5, 0};
            case "silberling_diminuto" -> new float[] {0F, 5, 0};
            case "silberling_pequeno" -> new float[] {0.125F, 5, 0};
            case "silberling_ancho" -> new float[] {0.125F, 5, 0};
            case "silberling_grande" -> new float[] {0.125F, 5, 0};
            case "silberling_coloso" -> new float[] {0.125F, 5, 0};
            case "steinriese_diminuto" -> new float[] {0.125F, 5, 0};
            case "steinriese_pequeno" -> new float[] {0.125F, 5, 0};
            case "steinriese_ancho" -> new float[] {0.125F, 5, 0};
            case "steinriese_grande" -> new float[] {0.125F, 5, 0};
            case "steinriese_coloso" -> new float[] {0.125F, 5, 0};
            case "eichenriese_diminuto" -> new float[] {0.094F, 5, 0};
            case "eichenriese_pequeno" -> new float[] {0.094F, 5, 0};
            case "eichenriese_ancho" -> new float[] {0.125F, 5, 0};
            case "eichenriese_grande" -> new float[] {0.125F, 5, 0};
            case "eichenriese_coloso" -> new float[] {0.125F, 5, 0};
            case "minero_diminuto" -> new float[] {0.094F, 5, 0};
            case "minero_pequeno" -> new float[] {0.094F, 5, 0};
            case "minero_ancho" -> new float[] {0.125F, 5, 0};
            case "minero_grande" -> new float[] {0.125F, 5, 0};
            case "minero_coloso" -> new float[] {0.125F, 5, 0};
            case "barrenero_diminuto" -> new float[] {0.094F, 5, 0};
            case "barrenero_pequeno" -> new float[] {0.094F, 5, 0};
            case "barrenero_ancho" -> new float[] {0.125F, 5, 0};
            case "barrenero_grande" -> new float[] {0.125F, 5, 0};
            case "barrenero_coloso" -> new float[] {0.125F, 5, 0};
            case "clay_ancho_b_barril" -> new float[] {0.125F, 5, 0};
            case "steinriese_pequeno_diestro" -> new float[] {0.125F, 5, 0};
            case "steinriese_pequeno_zurdo" -> new float[] {0.125F, 5, 0};
            case "steinriese_pequeno_manco" -> new float[] {0.125F, 5, 0};
            default -> throw new IllegalArgumentException(cuerpo);
        };
    }

    // x, y, z desde el pivote, y escala
    static float[][] ropa(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> new float[][] {{-1F, -2F, -1F, 1F}, {0F, -5.5F, 5F, 0.62F}, {0F, -6.7F, 0F, 1.069F}};
            case "lehmling_pequeno" -> new float[][] {{-1F, -2F, -1F, 1F}, {0F, -10.5F, 6.5F, 0.9F}, {0F, -13.4F, 0F, 1.15F}};
            case "clay_ancho_a_cratera" -> new float[][] {{-1F, -2F, -1F, 1.36F}, {0F, -14F, 7.7F, 1.15F}, {0F, -16.6F, 0F, 1.75F}};
            case "lehmling_grande" -> new float[][] {{-1F, -3F, -1F, 1.4F}, {0F, -17F, 11.5F, 1.45F}, {0F, -20.6F, -1F, 1.85F}};
            case "lehmling_coloso" -> new float[][] {{-1F, -2F, -1F, 1.6F}, {0F, -23F, 11F, 1.8F}, {0F, -27F, -1F, 2F}};
            case "silberling_diminuto" -> new float[][] {{0F, -8.4F, 0F, 1.05F}, {0F, -6F, 5.4F, 0.55F}, {0F, -2.6F, 0F, 1.55F}};
            case "silberling_pequeno" -> new float[][] {{0F, -10.5F, 0F, 1.25F}, {0F, -8.5F, 6.6F, 0.75F}, {0F, -6F, 0F, 1.85F}};
            case "silberling_ancho" -> new float[][] {{0F, -18F, 0F, 2.2F}, {0F, -12F, 12.8F, 1.2F}, {0F, -3.6F, 0F, 3.3F}};
            case "silberling_grande" -> new float[][] {{0F, -10.4F, 0F, 1.5F}, {0F, -15F, 9.4F, 1.1F}, {0F, -15F, 0F, 2.2F}};
            case "silberling_coloso" -> new float[][] {{0F, -17F, 0F, 2.7F}, {0F, -20F, 10F, 1.7F}, {0F, -24F, 0F, 3.1F}};
            case "steinriese_diminuto" -> new float[][] {{0F, -3F, -5F, 0.8F}, {0F, -4.5F, 0.2F, 0.6F}, {0F, -2F, -6.5F, 1.78F}};
            case "steinriese_pequeno" -> new float[][] {{0F, -3F, -5F, 0.8F}, {0F, -10.5F, 4F, 0.8F}, {0F, -10.9F, 0F, 1.6F}};
            case "steinriese_ancho" -> new float[][] {{0F, -7F, 0F, 1.2F}, {0F, -12.5F, 5.5F, 1.35F}, {0F, -13.5F, -1.8F, 1.3F}};
            case "steinriese_grande" -> new float[][] {{0F, -0.4F, 0F, 1.45F}, {0F, -13F, 10.9F, 1.5F}, {0F, -7F, -9F, 1.5F}};
            case "steinriese_coloso" -> new float[][] {{0F, -6.3F, 0F, 1.65F}, {0F, -14F, 11F, 1.9F}, {0F, -16.5F, -5.1F, 1.9F}};
            case "eichenriese_diminuto" -> new float[][] {{0F, -9.2F, 0F, 0.892F}, {0F, -2.5F, 3.4F, 0.62F}, {0F, -3.8F, -0.25F, 0.675F}};
            case "eichenriese_pequeno" -> new float[][] {{0F, -8.7F, 0F, 0.9F}, {0F, -8.5F, 3.6F, 0.95F}, {0F, -12.3F, -0.5F, 0.7F}};
            case "eichenriese_ancho" -> new float[][] {{0F, -8.2F, 0F, 1.2F}, {0F, -12.5F, 6.5F, 1.35F}, {0F, -14.5F, -2F, 1.2F}};
            case "eichenriese_grande" -> new float[][] {{0F, -7.3F, 0F, 1.45F}, {0F, -12F, 10F, 1.5F}, {0F, -14.5F, -5.5F, 1.6F}};
            case "eichenriese_coloso" -> new float[][] {{0F, -7.2F, 0F, 1.7F}, {0F, -18F, 11.6F, 2F}, {0F, -16.5F, -5.6F, 1.75F}};
            case "minero_diminuto" -> new float[][] {{0F, -8.8F, 0F, 1.02F}, {0F, -3.5F, 4F, 0.62F}, {0F, -4.8F, -0.3F, 0.945F}};
            case "minero_pequeno" -> new float[][] {{0F, -7F, -0.5F, 0.85F}, {0F, -9.5F, 4.5F, 0.95F}, {0F, -12.3F, -0.5F, 0.9F}};
            case "minero_ancho" -> new float[][] {{0F, -10.5F, -1.5F, 1.6F}, {0F, -12F, 7F, 1.4F}, {0F, -7.5F, -1.5F, 1.75F}};
            case "minero_grande" -> new float[][] {{0F, -11.3F, -2F, 1.75F}, {0F, -12F, 9F, 1.5F}, {0F, -11.5F, 1.5F, 1.95F}};
            case "minero_coloso" -> new float[][] {{0F, -10.3F, -1F, 1.7F}, {0F, -16F, 10F, 1.9F}, {0F, -18.5F, -3F, 2F}};
            case "barrenero_diminuto" -> new float[][] {{0F, -4.5F, -1.75F, 0.723F}, {0F, -3.5F, 5.7F, 0.62F}, {0F, -3.5F, -1F, 0.81F}};
            case "barrenero_pequeno" -> new float[][] {{0F, -5.4F, -1.9F, 1.02F}, {0F, -11F, 5.7F, 0.85F}, {0F, -10.7F, -1F, 1F}};
            case "barrenero_ancho" -> new float[][] {{0F, -8.1F, -2.35F, 1.53F}, {0F, -13F, 8.5F, 1.53F}, {0F, -11.8F, -3F, 1.8F}};
            case "barrenero_grande" -> new float[][] {{0F, -9F, -2.5F, 1.7F}, {0F, -15F, 9.9F, 1.615F}, {0F, -13.5F, -4F, 1.9F}};
            case "barrenero_coloso" -> new float[][] {{0F, -9.9F, -2.65F, 1.87F}, {0F, -18F, 9.2F, 1.615F}, {0F, -16.2F, -3.5F, 1.9F}};
            case "clay_ancho_b_barril" -> new float[][] {{-1F, -2F, -1F, 1.25F}, {0F, -11F, 8.6F, 1.1F}, {0F, -15.1F, 0F, 1.65F}};
            case "steinriese_pequeno_diestro" -> new float[][] {{0F, -3F, -5F, 0.8F}, {0F, -10.5F, 4F, 0.8F}, {0F, -10.9F, 0F, 1.6F}};
            case "steinriese_pequeno_zurdo" -> new float[][] {{0F, -3F, -5F, 0.8F}, {0F, -10.5F, 4F, 0.8F}, {0F, -10.9F, 0F, 1.6F}};
            case "steinriese_pequeno_manco" -> new float[][] {{0F, -3F, -5F, 0.8F}, {0F, -10.5F, 4F, 0.8F}, {0F, -10.9F, 0F, 1.6F}};
            default -> throw new IllegalArgumentException(cuerpo);
        };
    }

    static List<Hilo> hilos(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -6.5F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -0.5F, 0F), 4.2F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -0.5F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, -3F, -1F), 1.4F, 4F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -3F, -5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 1F, 0F), 1.4F, 2.75F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 1F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 2.6F, 0F), 1.4F, 3.6F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -2.5F, -1.25F, 0F), new Hilo.Nudo(List.of("pierna_der"), 0F, 0.5F, 0F), 1.4F, 1.75F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 0.5F, 0F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, 1F, 0F), 1.4F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 3F, -5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 1F, 0F), 1.4F, 2.75F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 1F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 2.7F, 0F), 1.4F, 3.7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 2.5F, -1.25F, 0F), new Hilo.Nudo(List.of("pierna_izq"), 0F, 0.5F, 0F), 1.4F, 1.75F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 0.5F, 0F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, 1F, 0F), 1.4F, 2.5F));
            case "lehmling_pequeno" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -13.5F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -0.5F, 0F), 4.2F, 4F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -0.5F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, -3F, -1F), 1.4F, 4.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5F, -8.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 0.5F, 0F), 2.1F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 3F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 1.5F, 0F), 1.4F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -2.125F, -0.5F, 0F), new Hilo.Nudo(List.of("pierna_der"), 0.125F, 1F, 0F), 1.4F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 4F, 0F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, 0F, 0F), 1.4F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5F, -8.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 0.5F, 0F), 2.1F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 3F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 1.5F, 0F), 1.4F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 2.125F, -0.5F, 0F), new Hilo.Nudo(List.of("pierna_izq"), -0.125F, 1F, 0F), 1.4F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 4F, 0F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, 0F, 0F), 1.4F, 1.5F));
            case "clay_ancho_a_cratera" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -14F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, 0F, 0F), 6.3F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -3F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, -1F, -1F), 6.3F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -10F, -13F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), -1.5F, 0F, 0F), 2.8F, 4.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), -3.5F, 6.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 1.5F, 0F), 3.5F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -4.5F, -0.5F, 0F), new Hilo.Nudo(List.of("pierna_der"), 0F, 1F, 0F), 3.5F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 2F, 0F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, 1F, 0F), 3.5F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 10F, -13F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), 1.5F, 0F, 0F), 2.8F, 4.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 3.5F, 6.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 1.5F, 0F), 3.5F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 4.5F, -0.5F, 0F), new Hilo.Nudo(List.of("pierna_izq"), 0F, 1F, 0F), 3.5F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 2F, 0F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, 1F, 0F), 3.5F, 3F));
            case "lehmling_grande" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -19F, -1F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, 0F, 0F), 6.3F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -3F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, 0F, -1F), 6.3F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -10F, -13.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), 5F, 5.5F, 0F), 4.2F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 8F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 0.5F, 0F), 4.2F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_der"), 1F, 0F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 0F, 0F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, -2F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 10F, -13.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), -5F, 5.5F, 0F), 4.2F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 8F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 0.5F, 0F), 4.2F, 1.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_izq"), -1F, 0F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 0F, 0F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, -2F, 0F), 4.9F, 2F));
            case "lehmling_coloso" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -24F, -1F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, 0F, 0F), 6.3F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -4F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, -1F, -1F), 6.3F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -12F, -19F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), 5F, 6F, 0F), 4.9F, 4.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), 0F, 14F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 1F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -7.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_der"), 0F, 0F, 0F), 5.6F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 5F, 0F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, -3.5F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 12F, -19F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), -5F, 6F, 0F), 4.9F, 4.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 0F, 14F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 1F, 0F), 4.9F, 2F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 7.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_izq"), 0F, 0F, 0F), 5.6F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 5F, 0F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, -3.5F, 0F), 4.9F, 2F));
            case "steinriese_pequeno" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -12.5F, -0.6F), new Hilo.Nudo(List.of("torso", "cadera"), 0F, -1F, -0F), 3.5F, 11.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -1.75F, 0.5F, 0.05F), new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 1.25F, -0.5F, -0.55F), 2.4F, 1.9F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der", "pie_der"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 1F, 1F, 0.05F), new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), -2F, -0.5F, -0.55F), 2.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq", "pie_izq"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), -4.25F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0.25F, 0F, 0F), 1.4F, 3.08F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), -0.95F, 0F, 0F), 1.4F, 2.52F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto3_der"), 0.95F, -0.5F, 0F), 2.1F, 2.74F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), 4.25F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_izq"), -0.25F, 0F, 0F), 1.4F, 3.08F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_izq"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), 0.95F, 0F, 0F), 1.4F, 2.52F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), 0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto3_izq"), -0.95F, -0.5F, 0F), 2.1F, 2.74F));
            case "clay_ancho_b_barril" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -13F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, 0F, 0F), 5.6F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cabeza", "dentro"), 0F, -3F, 0F), new Hilo.Nudo(List.of("torso", "cabeza", "tapa"), -1F, -1F, -1F), 5.6F, 2.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -14.5F, -7.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der"), -2F, 0.5F, 0F), 2.8F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der"), -3F, 4F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der"), 0F, 0F, 0F), 2.8F, 1F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_der"), 0F, 0F, 0F), 4.2F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der"), 0F, 1F, -0.25F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der"), 0F, 0F, -0.25F), 3.5F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 14.5F, -7.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq"), 2F, 0.5F, 0F), 2.8F, 3F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq"), 3F, 4F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq"), 0F, 0F, 0F), 2.8F, 1F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.5F, -2F, 0F), new Hilo.Nudo(List.of("pierna_izq"), 0F, 0F, 0F), 4.2F, 2F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq"), 0F, 1F, -0.25F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq"), 0F, 0F, -0.25F), 3.5F, 3.5F));
            case "steinriese_pequeno_diestro" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -12.5F, -0.6F), new Hilo.Nudo(List.of("torso", "cadera"), 0F, -1F, -0F), 3.5F, 11.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -1.75F, 0.5F, 0.05F), new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 1.25F, -0.5F, -0.55F), 2.4F, 1.9F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der", "pie_der"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 1F, 1F, 0.05F), new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), -2F, -0.5F, -0.55F), 2.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq", "pie_izq"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), -4.25F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0.25F, 0F, 0F), 1.4F, 3.08F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0F, 1.08F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_izq"), 0F, -1.08F, 0F), 1.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_izq"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.95F, 0F, 0F), 1.4F, 2.52F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto3_der"), -0.95F, -0.5F, 0F), 2.1F, 2.74F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), 4F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), -0.5F, 0F, 0F), 2.1F, 3.44F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto3_izq"), 0.95F, -0.5F, 0F), 2.1F, 2.74F));
            case "steinriese_pequeno_zurdo" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -12.5F, -0.6F), new Hilo.Nudo(List.of("torso", "cadera"), 0F, -1F, -0F), 3.5F, 11.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -1.75F, 0.5F, 0.05F), new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 1.25F, -0.5F, -0.55F), 2.4F, 1.9F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der", "pie_der"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 1F, 1F, 0.05F), new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), -2F, -0.5F, -0.55F), 2.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq", "pie_izq"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), -4F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.5F, 0F, 0F), 2.1F, 3.44F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto3_der"), -0.95F, -0.5F, 0F), 2.1F, 2.74F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), 4.25F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_der"), -0.25F, 0F, 0F), 1.4F, 3.08F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_der"), 0F, 1.08F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_izq"), 0F, -1.08F, 0F), 1.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto1_izq"), 0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), -0.95F, 0F, 0F), 1.4F, 2.52F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto2_izq"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto3_izq"), 0.95F, -0.5F, 0F), 2.1F, 2.74F));
            case "steinriese_pequeno_manco" -> List.of(
                new Hilo(new Hilo.Nudo(List.of("torso"), 0F, -12.5F, -0.6F), new Hilo.Nudo(List.of("torso", "cadera"), 0F, -1F, -0F), 3.5F, 11.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -1.75F, 0.5F, 0.05F), new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 1.25F, -0.5F, -0.55F), 2.4F, 1.9F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "muslo_der"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_der", "rodilla_der"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_der", "espinilla_der", "pie_der"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 1F, 1F, 0.05F), new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), -2F, -0.5F, -0.55F), 2.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "muslo_izq"), 0F, 0.5F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), 1.4F, 2.4F),
                new Hilo(new Hilo.Nudo(List.of("pierna_izq", "rodilla_izq"), 0F, 0F, -3.2F), new Hilo.Nudo(List.of("pierna_izq", "espinilla_izq", "pie_izq"), 0F, -0.5F, -3.2F), 1.4F, 2.6F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), -3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), -5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), 3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "hombro_der"), -4.25F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0.25F, 0F, 0F), 1.4F, 3.08F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_der"), 0F, 1.08F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_izq"), 0F, -1.08F, 0F), 1.4F, 1.4F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto1_izq"), -0.45F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.95F, 0F, 0F), 1.4F, 2.52F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_der"), 0.7F, 0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_izq"), -0.7F, -0F, 0F), 2.1F, 2.88F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto2_izq"), -0.45F, -0F, 0F), new Hilo.Nudo(List.of("torso", "brazo_der", "antebrazo_der", "canto3_der"), 0.95F, -0.5F, 0F), 2.1F, 2.74F),
                new Hilo(new Hilo.Nudo(List.of("torso", "cadera"), 3F, -1F, 0.05F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -5.5F, 0.5F, -0.55F), 2F, 7F),
                new Hilo(new Hilo.Nudo(List.of("torso"), 5.25F, -12.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), -3.25F, -0.5F, 0F), 4.2F, 3.5F),
                new Hilo(new Hilo.Nudo(List.of("torso", "brazo_izq", "hombro_izq"), 3.75F, 0.5F, 0F), new Hilo.Nudo(List.of("torso", "brazo_izq", "antebrazo_izq", "canto3_izq"), -0.75F, -0.5F, 0F), 2.8F, 3.3F));
            default -> List.of();
        };
    }

    static LayerDefinition lehmling_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-3F, -7.5F, -3.5F, 6F, 2F, 7F)
            .texOffs(0, 0).addBox(-5F, -6F, -5F, 10F, 4F, 10F)
            .texOffs(76, 0).addBox(-3.5F, -2.25F, -3.5F, 7F, 2F, 7F)
            .texOffs(60, 23).addBox(-2F, -5.5F, -5.75F, 4F, 4F, 1F)
            .texOffs(40, 30).addBox(-5.75F, -8.5F, -1F, 2F, 1F, 2F)
            .texOffs(48, 23).addBox(-5.75F, -8.25F, -1F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(48, 30).addBox(3.75F, -8.5F, -1F, 2F, 1F, 2F)
            .texOffs(54, 23).addBox(4.75F, -8.25F, -1F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 20.002F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(4, 30).addBox(-4F, -2F, -4F, 8F, 2F, 1F)
            .texOffs(66, 14).addBox(-4F, -2F, -3F, 1F, 2F, 6F)
            .texOffs(22, 30).addBox(-4F, -2F, 3F, 8F, 2F, 1F)
            .texOffs(80, 14).addBox(3F, -2F, -3F, 1F, 2F, 6F)
            , PartPose.offset(0F, -7F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(86, 23).addBox(-1F, 0F, -1F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-5.75F, -6F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(122, 23).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(50, 14).addBox(-2F, 0.6F, -2.5F, 4F, 4F, 4F)
            .texOffs(110, 23).addBox(-1.34F, 4.1F, -2F, 1F, 2F, 2F)
            .texOffs(116, 23).addBox(0.34F, 4.1F, -2F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(70, 23).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 20.002F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(56, 30).addBox(-1F, 0F, -1F, 2F, 1F, 2F)
            .texOffs(0, 23).addBox(-2F, 0F, -3.5F, 4F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(94, 23).addBox(-1F, 0F, -1F, 2F, 2F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(5.75F, -6F, 0F, 0F, 0F, -0.12F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 30).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(36, 23).addBox(-1.5F, 1.2F, -2F, 3F, 3F, 3F)
            .texOffs(72, 30).addBox(-1.13F, 3.7F, -2F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(78, 30).addBox(0.13F, 3.7F, -2F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(78, 23).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(2.5F, 20.002F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(64, 30).addBox(-1F, 0F, -1F, 2F, 1F, 2F)
            .texOffs(18, 23).addBox(-2F, 0F, -3.5F, 4F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -3.5F, -5.85F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(26, 14).addBox(-3F, -2F, -3F, 6F, 3F, 6F)
            , PartPose.offset(0F, -2F, 0F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(40, 0).addBox(-5.5F, -1F, -5.5F, 9F, 1F, 9F)
            .texOffs(94, 14).addBox(-4F, -2F, -4F, 6F, 1F, 6F)
            .texOffs(102, 23).addBox(-2F, -4F, -2F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1F, -3.5F, 1F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition lehmling_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(36, 35).addBox(-4F, -12.5F, -4F, 8F, 2F, 8F)
            .texOffs(0, 0).addBox(-6F, -11F, -6F, 12F, 9F, 12F)
            .texOffs(0, 21).addBox(-4.5F, -10.25F, 0F, 9F, 7F, 7F)
            .texOffs(32, 21).addBox(-5F, -9.5F, -7F, 10F, 6F, 7F)
            .texOffs(94, 0).addBox(-4F, -10.5F, -6.75F, 8F, 8F, 7F)
            .texOffs(32, 62).addBox(-3.75F, -8.5F, -7.75F, 4F, 4F, 1F)
            .texOffs(66, 68).addBox(1F, -9.25F, -7.5F, 3F, 1F, 1F)
            .texOffs(74, 68).addBox(1.5F, -7.25F, -7.5F, 3F, 1F, 1F)
            .texOffs(82, 68).addBox(1F, -5.25F, -7.5F, 3F, 1F, 1F)
            .texOffs(48, 0).addBox(-7F, -9.5F, -4.5F, 14F, 6F, 9F)
            .texOffs(66, 21).addBox(-4.5F, -3F, -4.5F, 9F, 2F, 9F)
            .texOffs(40, 45).addBox(-3F, -1.5F, -3F, 6F, 2F, 6F)
            .texOffs(0, 45).addBox(-3F, -15F, -3F, 6F, 3F, 6F)
            .texOffs(52, 54).addBox(-7.5F, -15.5F, -1F, 1F, 5F, 2F)
            .texOffs(58, 54).addBox(6.5F, -15.5F, -1F, 1F, 5F, 2F)
            , PartPose.offset(0F, 12F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-1.75F, -6.5F, -7.85F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(110, 62).addBox(-4F, -2F, -4F, 8F, 2F, 1F)
            .texOffs(0, 68).addBox(-4F, -2F, 3F, 8F, 2F, 1F)
            .texOffs(0, 54).addBox(-4F, -2F, -3F, 1F, 2F, 6F)
            .texOffs(14, 54).addBox(3F, -2F, -3F, 1F, 2F, 6F)
            , PartPose.offset(0F, -15F, 0F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(68, 35).addBox(-3F, -2.5F, -3F, 6F, 4F, 6F, new CubeDeformation(-0.06F))
            , PartPose.offset(0F, -2F, 0F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(0, 35).addBox(-5.5F, -1F, -5.5F, 9F, 1F, 9F)
            .texOffs(28, 54).addBox(-4F, -2F, -4F, 6F, 1F, 6F)
            .texOffs(82, 62).addBox(-2F, -4F, -2F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1F, -4F, 1F, -0.1F, 0.25F, 0.17F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(18, 68).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-4.5F, -15.5F, 0F, 0F, 0F, -0.1F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(46, 68).addBox(-1.5F, -0.5F, -1F, 3F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-6.5F, -10.75F, 0F, 0F, 0F, 0.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(64, 54).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(98, 54).addBox(-1F, 1F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-7.5F, -9F, 0F, 0F, 0F, 0.16F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(92, 35).addBox(-3F, -0.5F, -2.5F, 5F, 5F, 5F)
            .texOffs(42, 62).addBox(-2.75F, 4F, -2F, 2F, 2F, 3F)
            .texOffs(88, 54).addBox(-0.25F, 4F, -2.25F, 2F, 3F, 3F)
            .texOffs(52, 62).addBox(1.5F, 0.5F, -4F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.14F, 0F, -0.12F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(24, 45).addBox(-1F, -1F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(-2.25F, 12F, 0F, 0F, 0F, 0.06F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(8, 62).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(106, 54).addBox(-1F, 0.5F, -1F, 2F, 4F, 2F)
            .texOffs(64, 45).addBox(-2.25F, 4.5F, -4F, 4F, 2F, 6F)
            .texOffs(58, 62).addBox(-1.75F, 3.5F, -2F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.06F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(32, 68).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(4.5F, -15.5F, 0F, 0F, 0F, 0.1F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(56, 68).addBox(-1.5F, -0.5F, -1F, 3F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(6.5F, -10.75F, 0F, 0F, 0F, -0.5F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(76, 54).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(114, 54).addBox(-1F, 1F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(7.5F, -9F, 0F, 0F, 0F, -0.16F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(104, 45).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(98, 62).addBox(-1.75F, 3F, -1.5F, 1F, 2F, 2F)
            .texOffs(90, 62).addBox(0F, 3F, -1.75F, 2F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(104, 62).addBox(-2.5F, 0F, -3F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.14F, 0F, 0.12F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(32, 45).addBox(-1F, -1F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(2.25F, 12F, 0F, 0F, 0F, -0.06F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(20, 62).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(0, 62).addBox(-1F, 0.5F, -1F, 2F, 4F, 2F)
            .texOffs(84, 45).addBox(-1.75F, 4.5F, -4F, 4F, 2F, 6F)
            .texOffs(70, 62).addBox(-1.25F, 3.5F, -2F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.06F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition clay_ancho_a_cratera() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(70, 0).addBox(-10F, -16F, -5.5F, 20F, 8F, 11F)
            .texOffs(166, 19).addBox(-12F, -14F, -5.5F, 24F, 4F, 11F)
            .texOffs(0, 0).addBox(-10F, -14F, -7.5F, 20F, 4F, 15F)
            .texOffs(190, 0).addBox(-8F, -9F, -5.5F, 16F, 6F, 11F, new CubeDeformation(0.03F))
            .texOffs(0, 36).addBox(-9F, -8F, -5.5F, 18F, 4F, 11F)
            .texOffs(132, 0).addBox(-8F, -8F, -6.5F, 16F, 4F, 13F)
            .texOffs(166, 36).addBox(-6.5F, -4F, -5F, 13F, 3F, 10F)
            .texOffs(112, 36).addBox(-7.5F, -1.5F, -6F, 15F, 2F, 12F)
            .texOffs(104, 86).addBox(-2.5F, -13.5F, -8.5F, 5F, 5F, 1F)
            .texOffs(128, 86).addBox(-6.5F, -18F, -6F, 13F, 2F, 2F)
            .texOffs(80, 75).addBox(-6.5F, -18F, -4F, 2F, 2F, 8F)
            .texOffs(158, 86).addBox(-6.5F, -18F, 4F, 13F, 2F, 2F)
            .texOffs(100, 75).addBox(4.5F, -18F, -4F, 2F, 2F, 8F)
            .texOffs(120, 75).addBox(-4.5F, -16.4F, -4F, 9F, 1F, 8F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -16F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 86).addBox(-7.5F, -6F, -2.5F, 8F, 2F, 5F)
            .texOffs(26, 86).addBox(-7.5F, 1F, -2.5F, 8F, 2F, 5F)
            .texOffs(206, 51).addBox(-7.5F, -5F, -2.5F, 2F, 7F, 5F, new CubeDeformation(0.03F))
            .texOffs(154, 51).addBox(-5.5F, -4F, -3.5F, 6F, 5F, 7F)
            .texOffs(172, 64).addBox(-6F, 3F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(-13F, -13F, 0F, 0F, 0F, 0.1F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-4F, -1F, -4F, 8F, 3F, 8F)
            .texOffs(38, 19).addBox(-3.5F, 1.5F, -4F, 7F, 9F, 8F, new CubeDeformation(0.03F))
            .texOffs(212, 36).addBox(-5.5F, 3.5F, -4F, 11F, 5F, 8F)
            .texOffs(0, 19).addBox(-3.5F, 3.5F, -6F, 7F, 5F, 12F)
            .texOffs(192, 64).addBox(-4.8F, 9.5F, -5F, 3F, 4F, 7F)
            .texOffs(212, 64).addBox(-1.5F, 9.5F, -5F, 3F, 4F, 7F)
            .texOffs(232, 64).addBox(1.8F, 9.5F, -5F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(-3.5F, 7F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(128, 64).addBox(-2.5F, -1F, -3F, 5F, 5F, 6F)
            , PartPose.offsetAndRotation(-4.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(64, 51).addBox(-3F, -1F, -4.5F, 6F, 5F, 8F)
            .texOffs(32, 64).addBox(-4F, 0F, -4.5F, 8F, 3F, 8F)
            .texOffs(0, 51).addBox(-3F, 0F, -5.5F, 6F, 3F, 10F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(52, 86).addBox(-0.5F, -6F, -2.5F, 8F, 2F, 5F)
            .texOffs(78, 86).addBox(-0.5F, 1F, -2.5F, 8F, 2F, 5F)
            .texOffs(220, 51).addBox(5.5F, -5F, -2.5F, 2F, 7F, 5F, new CubeDeformation(0.03F))
            .texOffs(180, 51).addBox(-0.5F, -4F, -3.5F, 6F, 5F, 7F)
            .texOffs(0, 75).addBox(1F, 3F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(13F, -13F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-4F, -1F, -4F, 8F, 3F, 8F)
            .texOffs(140, 19).addBox(-3F, 1.5F, -3.5F, 6F, 9F, 7F)
            .texOffs(120, 51).addBox(-5F, 3.5F, -3.5F, 10F, 5F, 7F)
            .texOffs(106, 19).addBox(-3F, 3.5F, -5.5F, 6F, 5F, 11F)
            .texOffs(20, 75).addBox(-4.8F, 9.5F, -5F, 3F, 4F, 7F)
            .texOffs(40, 75).addBox(-1.5F, 9.5F, -5F, 3F, 4F, 7F)
            .texOffs(60, 75).addBox(1.8F, 9.5F, -5F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(3.5F, 7F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(150, 64).addBox(-2.5F, -1F, -3F, 5F, 5F, 6F)
            , PartPose.offsetAndRotation(4.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(92, 51).addBox(-3F, -1F, -4.5F, 6F, 5F, 8F)
            .texOffs(96, 64).addBox(-4F, 0F, -4.5F, 8F, 3F, 8F)
            .texOffs(32, 51).addBox(-3F, 0F, -5.5F, 6F, 3F, 10F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -11F, -8.6F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(68, 19).addBox(-5F, -5F, -4.5F, 10F, 7F, 9F)
            , PartPose.offset(0F, -1.5F, 1F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(58, 36).addBox(-8F, -2F, -7.5F, 14F, 2F, 13F)
            .texOffs(184, 75).addBox(-4.5F, -5F, -4F, 7F, 3F, 6F)
            .texOffs(210, 75).addBox(-5.5F, -4F, -4F, 9F, 1F, 6F)
            .texOffs(154, 75).addBox(-4.5F, -4F, -5F, 7F, 1F, 8F)
            .texOffs(116, 86).addBox(-2.5F, -6F, -2.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(1F, -6F, 2F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition lehmling_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 72).addBox(-8F, -20F, -7F, 16F, 2F, 14F)
            .texOffs(78, 0).addBox(-9F, -19F, -7.5F, 18F, 16F, 15F)
            .texOffs(144, 0).addBox(-12F, -16F, -7.5F, 24F, 10F, 15F)
            .texOffs(0, 0).addBox(-9F, -16F, -10.5F, 18F, 10F, 21F)
            .texOffs(0, 54).addBox(-8F, -4F, -7F, 16F, 4F, 14F)
            .texOffs(156, 114).addBox(-6.5F, -21.5F, -7.5F, 13F, 2F, 2F)
            .texOffs(192, 101).addBox(-6.5F, -21.5F, -5.5F, 2F, 2F, 9F)
            .texOffs(186, 114).addBox(-6.5F, -21.5F, 3.5F, 13F, 2F, 2F)
            .texOffs(214, 101).addBox(4.5F, -21.5F, -5.5F, 2F, 2F, 9F)
            .texOffs(0, 114).addBox(-4.5F, -20.4F, -5.5F, 9F, 1F, 9F)
            .texOffs(128, 114).addBox(-3F, -14F, -11.5F, 6F, 6F, 2F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -20F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(152, 88).addBox(-1F, 2F, -3.5F, 8F, 6F, 7F)
            .texOffs(144, 101).addBox(-3F, 5F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(-17.5F, -19F, 0F, 0F, 0F, 0.1F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(152, 72).addBox(-5F, -1F, -5F, 10F, 3F, 10F)
            .texOffs(50, 31).addBox(-5F, 1F, -5.5F, 10F, 12F, 11F, new CubeDeformation(0.03F))
            .texOffs(176, 31).addBox(-7F, 3F, -5.5F, 14F, 8F, 11F)
            .texOffs(0, 31).addBox(-5F, 3F, -7.5F, 10F, 8F, 15F)
            .texOffs(212, 88).addBox(-5.4F, 11F, -5.5F, 3F, 5F, 8F, new CubeDeformation(0.06F))
            .texOffs(234, 88).addBox(-1.5F, 11F, -5.5F, 3F, 5F, 8F, new CubeDeformation(0.06F))
            .texOffs(0, 101).addBox(2.4F, 11F, -5.5F, 3F, 5F, 8F, new CubeDeformation(0.06F))
            .texOffs(100, 114).addBox(3.5F, 8F, -7F, 3F, 5F, 4F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(88, 101).addBox(-3.5F, -2F, -3.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(-6.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(186, 54).addBox(-3.5F, -4F, -5.5F, 7F, 8F, 9F, new CubeDeformation(0.03F))
            .texOffs(192, 72).addBox(-5.5F, -2F, -5.5F, 11F, 4F, 9F)
            .texOffs(106, 54).addBox(-3.5F, -2F, -7.5F, 7F, 4F, 13F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(182, 88).addBox(-7F, 2F, -3.5F, 8F, 6F, 7F)
            .texOffs(168, 101).addBox(-3F, 5F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(17.5F, -19F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 88).addBox(-5F, -1F, -5F, 10F, 3F, 10F)
            .texOffs(138, 31).addBox(-4.5F, 1F, -5F, 9F, 11F, 10F, new CubeDeformation(0.03F))
            .texOffs(60, 54).addBox(-6.5F, 3F, -5F, 13F, 7F, 10F)
            .texOffs(92, 31).addBox(-4.5F, 3F, -7F, 9F, 7F, 14F)
            .texOffs(22, 101).addBox(-5.4F, 10F, -5.5F, 3F, 5F, 8F)
            .texOffs(44, 101).addBox(-1.5F, 10F, -5.5F, 3F, 5F, 8F)
            .texOffs(66, 101).addBox(2.4F, 10F, -5.5F, 3F, 5F, 8F)
            .texOffs(114, 114).addBox(-6.5F, 8F, -7F, 3F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 9F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(116, 101).addBox(-3.5F, -2F, -3.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(6.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(218, 54).addBox(-3.5F, -4F, -5.5F, 7F, 8F, 9F, new CubeDeformation(0.03F))
            .texOffs(40, 88).addBox(-5.5F, -2F, -5.5F, 11F, 4F, 9F)
            .texOffs(146, 54).addBox(-3.5F, -2F, -7.5F, 7F, 4F, 13F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("torso_a0", CubeListBuilder.create()
            .texOffs(216, 114).addBox(-1.5F, 0F, -2.5F, 3F, 1F, 3F)
            .texOffs(12, 124).addBox(-1.5F, 1F, -2.5F, 3F, 2F, 1F)
            .texOffs(228, 114).addBox(-1.5F, 3F, -2.5F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(-8F, -21.5F, 1F, 0F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_a1", CubeListBuilder.create()
            .texOffs(240, 114).addBox(-1.5F, 0F, -2.5F, 3F, 1F, 3F)
            .texOffs(20, 124).addBox(-1.5F, 1F, -2.5F, 3F, 2F, 1F)
            .texOffs(0, 124).addBox(-1.5F, 3F, -2.5F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(8F, -21.5F, 1F, 0F, -1.571F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -11F, -11.6F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(116, 72).addBox(-4.5F, -5F, -4.5F, 9F, 7F, 9F)
            , PartPose.offset(0F, -1F, 0F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(60, 72).addBox(-8F, -1F, -8F, 14F, 2F, 14F)
            .texOffs(120, 88).addBox(-5F, -5F, -5F, 8F, 5F, 8F)
            .texOffs(36, 114).addBox(-7F, -3F, -5F, 12F, 1F, 8F)
            .texOffs(80, 88).addBox(-5F, -3F, -7F, 8F, 1F, 12F)
            .texOffs(76, 114).addBox(-2.5F, -7F, -3F, 6F, 3F, 6F, new CubeDeformation(0.03F))
            .texOffs(144, 114).addBox(0F, -9F, -1F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(1F, -5.5F, 1F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition lehmling_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 111).addBox(-9F, -26F, -7F, 18F, 4F, 14F)
            .texOffs(84, 0).addBox(-11F, -24F, -7F, 22F, 13F, 14F, new CubeDeformation(0.03F))
            .texOffs(86, 50).addBox(-14F, -21F, -7F, 28F, 7F, 14F)
            .texOffs(0, 0).addBox(-11F, -21F, -10F, 22F, 7F, 20F)
            .texOffs(0, 92).addBox(-11.5F, -12F, -8.5F, 23F, 2F, 17F)
            .texOffs(0, 50).addBox(-12.5F, -10.5F, -9F, 25F, 3F, 18F)
            .texOffs(176, 92).addBox(-11F, -8F, -7.5F, 22F, 3F, 15F)
            .texOffs(156, 0).addBox(-13.5F, -6F, -10F, 27F, 6F, 20F)
            .texOffs(130, 189).addBox(-6.5F, -27.5F, -7.5F, 13F, 2F, 2F)
            .texOffs(136, 177).addBox(-6.5F, -27.5F, -5.5F, 2F, 2F, 9F)
            .texOffs(160, 189).addBox(-6.5F, -27.5F, 3.5F, 13F, 2F, 2F)
            .texOffs(158, 177).addBox(4.5F, -27.5F, -5.5F, 2F, 2F, 9F)
            .texOffs(212, 177).addBox(-4.5F, -26.4F, -5.5F, 9F, 1F, 9F)
            .texOffs(36, 189).addBox(-9F, -21F, -11F, 7F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(190, 189).addBox(2.5F, -20.5F, -10.7F, 6F, 1F, 1F)
            .texOffs(204, 189).addBox(5F, -18F, -10.7F, 6F, 1F, 1F)
            .texOffs(218, 189).addBox(6F, -15F, -10.7F, 6F, 1F, 1F)
            , PartPose.offset(0F, 3.008F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -26F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(96, 27).addBox(-5F, -3F, -5F, 10F, 13F, 10F)
            .texOffs(80, 92).addBox(-7F, -1F, -5F, 14F, 9F, 10F)
            .texOffs(0, 27).addBox(-5F, -1F, -7F, 10F, 9F, 14F)
            .texOffs(72, 177).addBox(-7F, -6F, -4F, 8F, 4F, 8F)
            .texOffs(70, 189).addBox(-7F, -9F, -2F, 4F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(102, 189).addBox(-2.5F, 1F, -7.8F, 5F, 5F, 2F)
            .texOffs(120, 162).addBox(-3.5F, 9F, -3.5F, 7F, 7F, 7F)
            , PartPose.offsetAndRotation(-21.5F, -25F, 0F, 0F, 0F, 0.1F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(64, 129).addBox(-6F, -1F, -6F, 12F, 4F, 12F)
            .texOffs(152, 71).addBox(-5F, 2F, -5F, 10F, 11F, 10F)
            .texOffs(94, 111).addBox(-7F, 4F, -5F, 14F, 7F, 10F)
            .texOffs(56, 71).addBox(-5F, 4F, -7F, 10F, 7F, 14F)
            .texOffs(180, 146).addBox(-6.6F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(204, 146).addBox(-3.2F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(228, 146).addBox(0.2F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(0, 162).addBox(3.6F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(180, 177).addBox(4F, 9F, -8F, 3F, 6F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 15F, 0F, -0.16F, 0F, -0.08F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 129).addBox(-4F, -2F, -4F, 8F, 9F, 8F)
            , PartPose.offsetAndRotation(-7.5F, 3.008F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(72, 146).addBox(-3.5F, -5.5F, -3.5F, 7F, 9F, 7F)
            .texOffs(0, 177).addBox(-5.5F, -3.5F, -3.5F, 11F, 5F, 7F)
            .texOffs(0, 146).addBox(-3.5F, -3.5F, -5.5F, 7F, 5F, 11F)
            .texOffs(112, 129).addBox(-6F, 2.5F, -6F, 12F, 4F, 12F)
            .texOffs(170, 50).addBox(-6F, 5.5F, -9.5F, 12F, 5F, 16F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 10.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(136, 27).addBox(-5F, -3F, -5F, 10F, 13F, 10F)
            .texOffs(128, 92).addBox(-7F, -1F, -5F, 14F, 9F, 10F)
            .texOffs(48, 27).addBox(-5F, -1F, -7F, 10F, 9F, 14F)
            .texOffs(104, 177).addBox(-1F, -6F, -4F, 8F, 4F, 8F)
            .texOffs(86, 189).addBox(3F, -9F, -2F, 4F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(116, 189).addBox(-2.5F, 1F, -7.8F, 5F, 5F, 2F)
            .texOffs(148, 162).addBox(-3.5F, 9F, -3.5F, 7F, 7F, 7F)
            , PartPose.offsetAndRotation(21.5F, -25F, 0F, 0F, 0F, -0.1F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(160, 129).addBox(-6F, -1F, -6F, 12F, 4F, 12F)
            .texOffs(192, 71).addBox(-5F, 2F, -5F, 10F, 11F, 10F)
            .texOffs(142, 111).addBox(-7F, 4F, -5F, 14F, 7F, 10F)
            .texOffs(104, 71).addBox(-5F, 4F, -7F, 10F, 7F, 14F)
            .texOffs(24, 162).addBox(-6.6F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(48, 162).addBox(-3.2F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(72, 162).addBox(0.2F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(96, 162).addBox(3.6F, 11F, -6F, 3F, 6F, 9F)
            .texOffs(196, 177).addBox(-7F, 9F, -8F, 3F, 6F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 15F, 0F, -0.16F, 0F, 0.08F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(32, 129).addBox(-4F, -2F, -4F, 8F, 9F, 8F)
            , PartPose.offsetAndRotation(7.5F, 3.008F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(100, 146).addBox(-3.5F, -5.5F, -3.5F, 7F, 9F, 7F)
            .texOffs(36, 177).addBox(-5.5F, -3.5F, -3.5F, 11F, 5F, 7F)
            .texOffs(36, 146).addBox(-3.5F, -3.5F, -5.5F, 7F, 5F, 11F)
            .texOffs(208, 129).addBox(-6F, 2.5F, -6F, 12F, 4F, 12F)
            .texOffs(0, 71).addBox(-6F, 5.5F, -9.5F, 12F, 5F, 16F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 10.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-5.5F, -17.5F, -11.1F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(190, 111).addBox(-4.5F, -6F, -4.5F, 9F, 8F, 9F)
            , PartPose.offset(0F, -1F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(128, 146).addBox(-7.5F, -2F, -7.5F, 13F, 2F, 13F)
            , PartPose.offsetAndRotation(1F, -6.5F, 1F, -0.05F, 0.08F, 0.06F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(212, 162).addBox(-3.5F, -5F, -3.5F, 7F, 6F, 7F)
            .texOffs(0, 189).addBox(-5.5F, -3F, -3.5F, 11F, 2F, 7F)
            .texOffs(176, 162).addBox(-3.5F, -3F, -5.5F, 7F, 2F, 11F)
            .texOffs(64, 111).addBox(-1.5F, -7F, -6F, 3F, 6F, 12F, new CubeDeformation(0.03F))
            .texOffs(54, 189).addBox(-1.5F, -10F, -0.5F, 3F, 4F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(-1F, -2F, -1F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition silberling_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(88, 79).addBox(-3F, -9F, -1.5F, 6F, 1F, 3F)
            .texOffs(92, 72).addBox(-2.5F, -9F, -2.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(90, 65).addBox(-2F, -9F, -3F, 4F, 1F, 6F, new CubeDeformation(0.06F))
            .texOffs(36, 72).addBox(-4.5F, -8F, -2.5F, 9F, 1F, 5F)
            .texOffs(0, 57).addBox(-3.5F, -8F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(0, 48).addBox(-2.5F, -8F, -4F, 5F, 1F, 8F, new CubeDeformation(0.03F))
            .texOffs(68, 57).addBox(-5.5F, -7F, -3F, 11F, 1F, 6F)
            .texOffs(32, 27).addBox(-4.5F, -7F, -4.5F, 9F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(0, 27).addBox(-3F, -7F, -5F, 6F, 1F, 10F, new CubeDeformation(0.06F))
            .texOffs(34, 15).addBox(-6F, -6F, -3.5F, 12F, 4F, 7F)
            .texOffs(36, 0).addBox(-5F, -6F, -4.5F, 10F, 4F, 9F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-3.5F, -6F, -5.5F, 7F, 4F, 11F)
            .texOffs(0, 65).addBox(-5.5F, -2F, -3F, 11F, 1F, 6F)
            .texOffs(68, 27).addBox(-4.5F, -2F, -4.5F, 9F, 1F, 9F)
            .texOffs(72, 15).addBox(-3.5F, -2F, -5F, 7F, 1F, 10F)
            .texOffs(64, 72).addBox(-4.5F, -1F, -2.5F, 9F, 1F, 5F)
            .texOffs(86, 48).addBox(-4F, -1F, -3.5F, 8F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(72, 38).addBox(-3F, -1F, -4.5F, 6F, 1F, 9F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(28, 57).addBox(-2.5F, -1F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(3.4F, -9F, 0.6F, 0F, 0F, 0.5F));
        cabeza.addOrReplaceChild("ojos", CubeListBuilder.create()
            .texOffs(36, 85).addBox(-3.4F, -1F, -0.5F, 2F, 2F, 1F)
            .texOffs(42, 85).addBox(1.4F, -1F, -0.5F, 2F, 2F, 1F)
            , PartPose.offset(0F, -5F, -5.6F));
        PartDefinition esfuerzo = cabeza.addOrReplaceChild("esfuerzo", CubeListBuilder.create()
            , PartPose.offset(0F, -4.5F, -5.8F));
        esfuerzo.addOrReplaceChild("esfuerzo_d0", CubeListBuilder.create()
            .texOffs(112, 85).addBox(-1F, -0.5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.2F, 0F, 0F, 0F, 0F, 0.45F));
        esfuerzo.addOrReplaceChild("esfuerzo_d1", CubeListBuilder.create()
            .texOffs(118, 85).addBox(-1F, -0.5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.2F, 0F, 0F, 0F, 0F, -0.45F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offset(-5.3F, -6F, -0.6F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(20, 72).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-0.05F, 1.2F, -1.4F, -0.862F, 0F, 0.042F));
        brazo_der.addOrReplaceChild("brazo_der_d1", CubeListBuilder.create()
            .texOffs(20, 79).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(1.1F, 2.9F, -3.9F, -0.702F, 0F, -1.176F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offset(5.3F, -6F, -0.6F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(28, 72).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0.05F, 1.2F, -1.4F, -0.862F, 0F, -0.042F));
        brazo_izq.addOrReplaceChild("brazo_izq_d1", CubeListBuilder.create()
            .texOffs(28, 79).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-1.1F, 2.9F, -3.9F, -0.702F, 0F, 1.176F));
        PartDefinition hoja = torso.addOrReplaceChild("hoja", CubeListBuilder.create()
            .texOffs(12, 85).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(48, 85).addBox(-0.5F, -1.4F, -1.2F, 1F, 2F, 1F)
            , PartPose.offset(0F, -11F, 0F));
        hoja.addOrReplaceChild("cotiledon_der", CubeListBuilder.create()
            .texOffs(0, 89).addBox(-1F, -1F, -0.5F, 2F, 1F, 1F)
            .texOffs(56, 85).addBox(-2F, -2F, -0.5F, 4F, 1F, 1F)
            .texOffs(66, 85).addBox(-2F, -3F, -0.5F, 4F, 1F, 1F)
            .texOffs(96, 85).addBox(-1.5F, -4F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-0.3F, 0F, 0F, 0F, 0F, -0.85F));
        hoja.addOrReplaceChild("cotiledon_izq", CubeListBuilder.create()
            .texOffs(6, 89).addBox(-1F, -1F, -0.5F, 2F, 1F, 1F, new CubeDeformation(0.03F))
            .texOffs(76, 85).addBox(-2F, -2F, -0.5F, 4F, 1F, 1F)
            .texOffs(86, 85).addBox(-2F, -3F, -0.5F, 4F, 1F, 1F)
            .texOffs(104, 85).addBox(-1.5F, -4F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0.3F, 0F, 0F, 0F, 0F, 0.85F));
        hoja.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, -0.6F));
        PartDefinition planta = torso.addOrReplaceChild("planta", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        planta.addOrReplaceChild("semilla", CubeListBuilder.create()
            .texOffs(106, 79).addBox(-1.5F, -3F, -1.5F, 3F, 1F, 3F)
            .texOffs(48, 57).addBox(-2.5F, -2F, -2.5F, 5F, 3F, 5F)
            .texOffs(56, 79).addBox(-1.5F, 1F, -1.5F, 3F, 2F, 3F)
            .texOffs(12, 89).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            .texOffs(52, 85).addBox(-0.5F, -1.6F, -2.9F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -3.4F, 0F, 0F, 0F, 1.2F));
        planta.addOrReplaceChild("planta_d0", CubeListBuilder.create()
            .texOffs(80, 79).addBox(-0.5F, -2F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0.3F, -5.7F, 0F, 0F, 0F, -2.915F));
        planta.addOrReplaceChild("planta_d1", CubeListBuilder.create()
            .texOffs(16, 85).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.3F, -8.2F, 0F, 0F, 0F, 2.897F));
        planta.addOrReplaceChild("planta_d2", CubeListBuilder.create()
            .texOffs(84, 79).addBox(-0.5F, -2F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-3.4F, -2.3F, -0.5F, -0.389F, 0F, 0.96F));
        planta.addOrReplaceChild("planta_d3", CubeListBuilder.create()
            .texOffs(20, 85).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-4.8F, -1.2F, -1.7F, -0.891F, 0F, 0.785F));
        torso.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(34, 65).addBox(-5.5F, -1F, -3F, 11F, 1F, 6F)
            .texOffs(0, 38).addBox(-4.5F, -1F, -4.5F, 9F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(0, 15).addBox(-3F, -1F, -5.5F, 6F, 1F, 11F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        torso.addOrReplaceChild("charco_vivo", CubeListBuilder.create()
            .texOffs(50, 48).addBox(-5.5F, -1.1F, -3.5F, 11F, 1F, 7F)
            .texOffs(36, 38).addBox(-4.5F, -1.1F, -4.5F, 9F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(74, 0).addBox(-3.5F, -1.1F, -5.5F, 7F, 1F, 11F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        torso.addOrReplaceChild("yema", CubeListBuilder.create()
            .texOffs(24, 85).addBox(-2F, -5F, -1F, 4F, 1F, 2F)
            .texOffs(0, 85).addBox(-1.5F, -5F, -1.5F, 3F, 1F, 3F)
            .texOffs(68, 79).addBox(-1F, -5F, -2F, 2F, 1F, 4F)
            .texOffs(68, 65).addBox(-3.5F, -4F, -2F, 7F, 3F, 4F)
            .texOffs(26, 48).addBox(-3F, -4F, -3F, 6F, 3F, 6F)
            .texOffs(102, 38).addBox(-2F, -4F, -3.5F, 4F, 3F, 7F)
            .texOffs(36, 79).addBox(-3F, -1F, -2F, 6F, 1F, 4F)
            .texOffs(0, 79).addBox(-2.5F, -1F, -2.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 72).addBox(-2F, -1F, -3F, 4F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(46, 63).addBox(-3.5F, -12F, -2F, 7F, 1F, 4F)
            .texOffs(184, 55).addBox(-3F, -12F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(224, 45).addBox(-2F, -12F, -3.5F, 4F, 1F, 7F, new CubeDeformation(0.06F))
            .texOffs(116, 55).addBox(-5.5F, -11F, -3F, 11F, 1F, 6F)
            .texOffs(164, 45).addBox(-4.5F, -11F, -4F, 9F, 1F, 8F, new CubeDeformation(0.03F))
            .texOffs(104, 33).addBox(-3F, -11F, -5F, 6F, 1F, 10F, new CubeDeformation(0.06F))
            .texOffs(84, 45).addBox(-6.5F, -10F, -3.5F, 13F, 2F, 7F)
            .texOffs(176, 19).addBox(-5.5F, -10F, -5F, 11F, 2F, 10F, new CubeDeformation(0.03F))
            .texOffs(52, 19).addBox(-4F, -10F, -6F, 8F, 2F, 12F, new CubeDeformation(0.06F))
            .texOffs(132, 19).addBox(-7F, -8F, -4F, 14F, 5F, 8F)
            .texOffs(142, 0).addBox(-6F, -8F, -5.5F, 12F, 5F, 11F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-4.5F, -8F, -7F, 9F, 5F, 14F, new CubeDeformation(0.06F))
            .texOffs(124, 45).addBox(-6.5F, -3F, -3.5F, 13F, 2F, 7F)
            .texOffs(0, 33).addBox(-5.5F, -3F, -5F, 11F, 2F, 10F)
            .texOffs(92, 19).addBox(-4F, -3F, -6F, 8F, 2F, 12F)
            .texOffs(150, 55).addBox(-5.5F, -1F, -3F, 11F, 1F, 6F)
            .texOffs(48, 45).addBox(-4.5F, -1F, -4.5F, 9F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(42, 33).addBox(-3.5F, -1F, -5.5F, 7F, 1F, 11F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        cabeza.addOrReplaceChild("ojos", CubeListBuilder.create()
            .texOffs(40, 70).addBox(-3.8F, -1F, -0.5F, 2F, 2F, 1F)
            .texOffs(46, 70).addBox(1.8F, -1F, -0.5F, 2F, 2F, 1F)
            , PartPose.offset(0F, -8F, -6.7F));
        PartDefinition esfuerzo = cabeza.addOrReplaceChild("esfuerzo", CubeListBuilder.create()
            , PartPose.offset(0F, -7.5F, -6.9F));
        esfuerzo.addOrReplaceChild("esfuerzo_d0", CubeListBuilder.create()
            .texOffs(82, 70).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.6F, 0F, 0F, 0F, 0F, 0.45F));
        esfuerzo.addOrReplaceChild("esfuerzo_d1", CubeListBuilder.create()
            .texOffs(90, 70).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(2.6F, 0F, 0F, 0F, 0F, -0.45F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offset(-6.2F, -8.4F, -0.5F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(44, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-0.05F, 1.5F, -1.45F, -0.768F, 0F, 0.033F));
        brazo_der.addOrReplaceChild("brazo_der_d1", CubeListBuilder.create()
            .texOffs(56, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0.75F, 3.9F, -4.5F, -0.912F, 0F, -0.757F));
        brazo_der.addOrReplaceChild("brazo_der_d2", CubeListBuilder.create()
            .texOffs(128, 63).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(2.5F, 4.6F, -6.25F, -0.161F, 0F, -1.789F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offset(6.2F, -8.4F, -0.5F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(68, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0.05F, 1.5F, -1.45F, -0.768F, 0F, -0.033F));
        brazo_izq.addOrReplaceChild("brazo_izq_d1", CubeListBuilder.create()
            .texOffs(80, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-0.75F, 3.9F, -4.5F, -0.912F, 0F, 0.757F));
        brazo_izq.addOrReplaceChild("brazo_izq_d2", CubeListBuilder.create()
            .texOffs(136, 63).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 4.6F, -6.25F, -0.161F, 0F, 1.789F));
        PartDefinition hoja = torso.addOrReplaceChild("hoja", CubeListBuilder.create()
            .texOffs(150, 63).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F)
            .texOffs(0, 70).addBox(-1.5F, -4.5F, -0.5F, 3F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(224, 63).addBox(-3F, -6.5F, -0.5F, 6F, 2F, 1F)
            .texOffs(170, 63).addBox(-4F, -8.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(188, 63).addBox(-4F, -10.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(206, 63).addBox(-4F, -12.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(238, 63).addBox(-2.5F, -14.5F, -0.5F, 5F, 2F, 1F)
            .texOffs(52, 70).addBox(-1F, -16.5F, -0.5F, 2F, 2F, 1F)
            .texOffs(40, 63).addBox(-0.5F, -6.5F, -1F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(144, 63).addBox(-0.5F, -15.5F, -1F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(-1F, -11.6F, 0F, 0F, 0F, 0.38F));
        hoja.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -9.5F, -0.6F));
        PartDefinition planta = torso.addOrReplaceChild("planta", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        planta.addOrReplaceChild("planta_d0", CubeListBuilder.create()
            .texOffs(0, 63).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-0.4F, -2.7F, 0F, 0F, 0F, 2.953F));
        planta.addOrReplaceChild("planta_d1", CubeListBuilder.create()
            .texOffs(8, 63).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-0.7F, -6.9F, 0F, 0F, 0F, -3.094F));
        planta.addOrReplaceChild("planta_d2", CubeListBuilder.create()
            .texOffs(16, 63).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -10.8F, 0F, 0F, 0F, -2.82F));
        planta.addOrReplaceChild("hojita_der", CubeListBuilder.create()
            .texOffs(58, 70).addBox(-1F, -2F, -0.5F, 2F, 2F, 1F)
            .texOffs(8, 70).addBox(-1.5F, -4F, -0.5F, 3F, 2F, 1F)
            .texOffs(16, 70).addBox(-1.5F, -6F, -0.5F, 3F, 2F, 1F)
            .texOffs(64, 70).addBox(-1F, -8F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.6F, -6.6F, 0F, 0F, 0F, -1.35F));
        planta.addOrReplaceChild("hojita_izq", CubeListBuilder.create()
            .texOffs(70, 70).addBox(-1F, -2F, -0.5F, 2F, 2F, 1F)
            .texOffs(24, 70).addBox(-1.5F, -4F, -0.5F, 3F, 2F, 1F)
            .texOffs(32, 70).addBox(-1.5F, -6F, -0.5F, 3F, 2F, 1F)
            .texOffs(76, 70).addBox(-1F, -8F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0.6F, -6.6F, 0F, 0F, 0F, 1.35F));
        torso.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(164, 33).addBox(-7.5F, -1F, -4.5F, 15F, 1F, 9F)
            .texOffs(188, 0).addBox(-6.5F, -1F, -6.5F, 13F, 1F, 13F, new CubeDeformation(0.03F))
            .texOffs(46, 0).addBox(-4.5F, -1F, -7.5F, 9F, 1F, 15F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        torso.addOrReplaceChild("charco_vivo", CubeListBuilder.create()
            .texOffs(0, 45).addBox(-7.5F, -1.1F, -4.5F, 15F, 1F, 9F)
            .texOffs(0, 19).addBox(-6.5F, -1.1F, -6.5F, 13F, 1F, 13F, new CubeDeformation(0.03F))
            .texOffs(94, 0).addBox(-4.5F, -1.1F, -7.5F, 9F, 1F, 15F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        PartDefinition savia_tallo = torso.addOrReplaceChild("savia_tallo", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        savia_tallo.addOrReplaceChild("savia_tallo_d0", CubeListBuilder.create()
            .texOffs(92, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-0.4F, -2.7F, 0F, 0F, 0F, 2.953F));
        savia_tallo.addOrReplaceChild("savia_tallo_d1", CubeListBuilder.create()
            .texOffs(104, 55).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-0.7F, -6.9F, 0F, 0F, 0F, -3.094F));
        torso.addOrReplaceChild("yema", CubeListBuilder.create()
            .texOffs(154, 63).addBox(-2.5F, -7F, -1.5F, 5F, 1F, 3F)
            .texOffs(112, 63).addBox(-2F, -7F, -2F, 4F, 1F, 4F)
            .texOffs(24, 63).addBox(-1.5F, -7F, -2.5F, 3F, 1F, 5F)
            .texOffs(68, 63).addBox(-3.5F, -6F, -2F, 7F, 1F, 4F)
            .texOffs(208, 55).addBox(-3F, -6F, -3F, 6F, 1F, 6F)
            .texOffs(0, 55).addBox(-2F, -6F, -3.5F, 4F, 1F, 7F)
            .texOffs(198, 45).addBox(-4F, -5F, -2.5F, 8F, 4F, 5F)
            .texOffs(136, 33).addBox(-3.5F, -5F, -3.5F, 7F, 4F, 7F)
            .texOffs(78, 33).addBox(-2.5F, -5F, -4F, 5F, 4F, 8F)
            .texOffs(90, 63).addBox(-3.5F, -1F, -2F, 7F, 1F, 4F)
            .texOffs(232, 55).addBox(-3F, -1F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(22, 55).addBox(-2F, -1F, -3.5F, 4F, 1F, 7F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition silberling_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        PartDefinition bola = cabeza.addOrReplaceChild("bola", CubeListBuilder.create()
            .texOffs(88, 129).addBox(-7F, -16F, -4F, 14F, 1F, 8F)
            .texOffs(340, 115).addBox(-5.5F, -16F, -5.5F, 11F, 1F, 11F)
            .texOffs(442, 98).addBox(-4F, -16F, -6.5F, 8F, 1F, 13F)
            .texOffs(108, 115).addBox(-10F, -15F, -5.5F, 20F, 2F, 11F)
            .texOffs(250, 80).addBox(-8.5F, -15F, -8F, 17F, 2F, 16F)
            .texOffs(204, 58).addBox(-6F, -15F, -9.5F, 12F, 2F, 19F, new CubeDeformation(0.03F))
            .texOffs(52, 98).addBox(-12F, -13F, -7F, 24F, 2F, 14F)
            .texOffs(58, 58).addBox(-10.5F, -13F, -9.5F, 21F, 2F, 19F, new CubeDeformation(0.03F))
            .texOffs(192, 33).addBox(-7.5F, -13F, -11.5F, 15F, 2F, 23F, new CubeDeformation(0.06F))
            .texOffs(410, 33).addBox(-13.5F, -11F, -7.5F, 27F, 7F, 15F)
            .texOffs(264, 0).addBox(-11.5F, -11F, -10.5F, 23F, 7F, 21F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-8F, -11F, -13F, 16F, 7F, 26F, new CubeDeformation(0.06F))
            .texOffs(420, 80).addBox(-12.5F, -4F, -7F, 25F, 3F, 14F)
            .texOffs(328, 33).addBox(-10.5F, -4F, -10F, 21F, 3F, 20F)
            .texOffs(410, 0).addBox(-7.5F, -4F, -12F, 15F, 3F, 24F)
            .texOffs(42, 115).addBox(-10.5F, -1F, -6F, 21F, 1F, 12F)
            .texOffs(180, 80).addBox(-9F, -1F, -8.5F, 18F, 1F, 17F, new CubeDeformation(0.03F))
            .texOffs(138, 58).addBox(-6.5F, -1F, -10F, 13F, 1F, 20F, new CubeDeformation(0.06F))
            .texOffs(132, 129).addBox(-6.5F, -21F, -4F, 13F, 1F, 8F)
            .texOffs(384, 115).addBox(-5.5F, -21F, -5.5F, 11F, 1F, 11F)
            .texOffs(0, 115).addBox(-4F, -21F, -6.5F, 8F, 1F, 13F)
            .texOffs(234, 98).addBox(-8F, -20F, -5F, 16F, 5F, 10F)
            .texOffs(316, 80).addBox(-6.5F, -20F, -6.5F, 13F, 5F, 13F)
            .texOffs(324, 58).addBox(-5F, -20F, -8F, 10F, 5F, 16F)
            , PartPose.offset(0F, 0F, 0F));
        bola.addOrReplaceChild("ojos", CubeListBuilder.create()
            .texOffs(440, 129).addBox(-6.1F, -1.5F, -0.5F, 3F, 3F, 1F)
            .texOffs(448, 129).addBox(3.1F, -1.5F, -0.5F, 3F, 3F, 1F)
            , PartPose.offset(0F, -8.5F, -12.6F));
        PartDefinition esfuerzo = bola.addOrReplaceChild("esfuerzo", CubeListBuilder.create()
            , PartPose.offset(0F, -8.5F, -12.8F));
        esfuerzo.addOrReplaceChild("esfuerzo_d0", CubeListBuilder.create()
            .texOffs(44, 140).addBox(-2.5F, -0.5F, -0.5F, 5F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.4F, 0F, 0F, 0F, 0F, 0.45F));
        esfuerzo.addOrReplaceChild("esfuerzo_d1", CubeListBuilder.create()
            .texOffs(56, 140).addBox(-2.5F, -0.5F, -0.5F, 5F, 1F, 1F)
            , PartPose.offsetAndRotation(4.4F, 0F, 0F, 0F, 0F, -0.45F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offset(-12.4F, -9F, -1F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(208, 115).addBox(-2.5F, -4F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(-0.3F, 1.7F, -3F, -1.049F, 0F, 0.175F));
        brazo_der.addOrReplaceChild("brazo_der_d1", CubeListBuilder.create()
            .texOffs(228, 115).addBox(-2.5F, -4F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(1.9F, 4.5F, -8.5F, -0.741F, 0F, -1.156F));
        brazo_der.addOrReplaceChild("brazo_der_d2", CubeListBuilder.create()
            .texOffs(174, 129).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F)
            , PartPose.offsetAndRotation(5.2F, 5.6F, -11.3F, -0.359F, 0F, -1.571F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offset(12.4F, -9F, -1F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(248, 115).addBox(-2.5F, -4F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(0.3F, 1.7F, -3F, -1.049F, 0F, -0.175F));
        brazo_izq.addOrReplaceChild("brazo_izq_d1", CubeListBuilder.create()
            .texOffs(268, 115).addBox(-2.5F, -4F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(-1.9F, 4.5F, -8.5F, -0.741F, 0F, 1.156F));
        brazo_izq.addOrReplaceChild("brazo_izq_d2", CubeListBuilder.create()
            .texOffs(198, 129).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F)
            , PartPose.offsetAndRotation(-5.2F, 5.6F, -11.3F, -0.359F, 0F, 1.571F));
        PartDefinition tocon = cabeza.addOrReplaceChild("tocon", CubeListBuilder.create()
            .texOffs(266, 58).addBox(-9F, -5F, -5.5F, 18F, 10F, 11F)
            .texOffs(268, 33).addBox(-7.5F, -5F, -7.5F, 15F, 10F, 15F, new CubeDeformation(0.03F))
            .texOffs(352, 0).addBox(-5.5F, -5F, -9F, 11F, 10F, 18F, new CubeDeformation(0.06F))
            .texOffs(40, 129).addBox(-7.5F, -5.5F, -4.5F, 15F, 1F, 9F)
            .texOffs(338, 98).addBox(-6.5F, -5.5F, -6.5F, 13F, 1F, 13F)
            .texOffs(128, 98).addBox(-4.5F, -5.5F, -7.5F, 9F, 1F, 15F)
            .texOffs(420, 129).addBox(-3F, -5.8F, -2F, 6F, 1F, 4F)
            .texOffs(352, 129).addBox(-2.5F, -5.8F, -2.5F, 5F, 1F, 5F)
            .texOffs(332, 129).addBox(-2F, -5.8F, -3F, 4F, 1F, 6F)
            , PartPose.offsetAndRotation(0F, -19F, 0F, 0.05F, 0F, 3.142F));
        tocon.addOrReplaceChild("tocon_d0", CubeListBuilder.create()
            .texOffs(222, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(7.846F, 0.95F, 2.549F, 0.24F, 0F, -0.854F));
        tocon.addOrReplaceChild("tocon_d1", CubeListBuilder.create()
            .texOffs(372, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(10.652F, 3.3F, 3.461F, 0.25F, 0F, -0.903F));
        tocon.addOrReplaceChild("tocon_d2", CubeListBuilder.create()
            .texOffs(234, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(1.715F, 0.95F, 8.07F, 0.853F, 0F, -0.246F));
        tocon.addOrReplaceChild("tocon_d3", CubeListBuilder.create()
            .texOffs(380, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(2.329F, 3.3F, 10.955F, 0.899F, 0F, -0.27F));
        tocon.addOrReplaceChild("tocon_d4", CubeListBuilder.create()
            .texOffs(246, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-6.131F, 0.95F, 5.52F, 0.541F, 0F, 0.731F));
        tocon.addOrReplaceChild("tocon_d5", CubeListBuilder.create()
            .texOffs(388, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-8.323F, 3.3F, 7.494F, 0.565F, 0F, 0.781F));
        tocon.addOrReplaceChild("tocon_d6", CubeListBuilder.create()
            .texOffs(258, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-7.846F, 0.95F, -2.549F, -0.24F, 0F, 0.854F));
        tocon.addOrReplaceChild("tocon_d7", CubeListBuilder.create()
            .texOffs(396, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-10.652F, 3.3F, -3.461F, -0.25F, 0F, 0.903F));
        tocon.addOrReplaceChild("tocon_d8", CubeListBuilder.create()
            .texOffs(270, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-1.715F, 0.95F, -8.07F, -0.853F, 0F, 0.246F));
        tocon.addOrReplaceChild("tocon_d9", CubeListBuilder.create()
            .texOffs(404, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-2.329F, 3.3F, -10.955F, -0.899F, 0F, 0.27F));
        tocon.addOrReplaceChild("tocon_d10", CubeListBuilder.create()
            .texOffs(282, 129).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(6.131F, 0.95F, -5.52F, -0.541F, 0F, -0.731F));
        tocon.addOrReplaceChild("tocon_d11", CubeListBuilder.create()
            .texOffs(412, 129).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(8.323F, 3.3F, -7.494F, -0.565F, 0F, -0.781F));
        PartDefinition hoja = cabeza.addOrReplaceChild("hoja", CubeListBuilder.create()
            .texOffs(462, 129).addBox(-0.5F, -2F, -0.5F, 1F, 3F, 1F)
            .texOffs(18, 140).addBox(-2F, -3.5F, -0.5F, 4F, 2F, 1F)
            .texOffs(466, 129).addBox(-4F, -5.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(484, 129).addBox(-4F, -7.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(0, 140).addBox(-4F, -9.5F, -0.5F, 8F, 2F, 1F)
            .texOffs(28, 140).addBox(-2F, -11.5F, -0.5F, 4F, 2F, 1F)
            .texOffs(456, 129).addBox(-0.5F, -3.5F, -1F, 1F, 2F, 2F)
            .texOffs(38, 140).addBox(-0.5F, -10.5F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -22F, 0F, 0F, 0F, 0.22F));
        hoja.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.5F, -0.6F));
        torso.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(0, 80).addBox(-14F, -1F, -8.5F, 28F, 1F, 17F)
            .texOffs(0, 33).addBox(-12F, -1F, -12F, 24F, 1F, 24F, new CubeDeformation(0.03F))
            .texOffs(84, 0).addBox(-8.5F, -1F, -14F, 17F, 1F, 28F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        torso.addOrReplaceChild("charco_vivo", CubeListBuilder.create()
            .texOffs(90, 80).addBox(-14F, -1.1F, -8.5F, 28F, 1F, 17F)
            .texOffs(96, 33).addBox(-12F, -1.1F, -12F, 24F, 1F, 24F, new CubeDeformation(0.03F))
            .texOffs(174, 0).addBox(-8.5F, -1.1F, -14F, 17F, 1F, 28F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        torso.addOrReplaceChild("yema", CubeListBuilder.create()
            .texOffs(294, 129).addBox(-6F, -8F, -3.5F, 12F, 1F, 7F)
            .texOffs(0, 129).addBox(-5F, -8F, -5F, 10F, 1F, 10F)
            .texOffs(170, 115).addBox(-3.5F, -8F, -6F, 7F, 1F, 12F)
            .texOffs(288, 115).addBox(-8F, -7F, -5F, 16F, 2F, 10F)
            .texOffs(286, 98).addBox(-6.5F, -7F, -6.5F, 13F, 2F, 13F)
            .texOffs(368, 80).addBox(-5F, -7F, -8F, 10F, 2F, 16F)
            .texOffs(176, 98).addBox(-9F, -5F, -5.5F, 18F, 4F, 11F)
            .texOffs(376, 58).addBox(-7.5F, -5F, -7.5F, 15F, 4F, 15F)
            .texOffs(0, 58).addBox(-5.5F, -5F, -9F, 11F, 4F, 18F)
            .texOffs(428, 115).addBox(-8F, -1F, -5F, 16F, 1F, 10F)
            .texOffs(390, 98).addBox(-6.5F, -1F, -6.5F, 13F, 1F, 13F, new CubeDeformation(0.03F))
            .texOffs(0, 98).addBox(-5F, -1F, -8F, 10F, 1F, 16F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(malla, 512, 256);
    }

    static LayerDefinition silberling_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition suelo = raiz.addOrReplaceChild("suelo", CubeListBuilder.create()
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition planta = suelo.addOrReplaceChild("planta", CubeListBuilder.create()
            .texOffs(140, 184).addBox(-12.6F, -30F, -2.5F, 6F, 2F, 3F)
            .texOffs(232, 167).addBox(-11.1F, -31.5F, -2.5F, 3F, 5F, 3F)
            .texOffs(164, 167).addBox(-11.1F, -30F, -4F, 3F, 2F, 6F)
            .texOffs(124, 176).addBox(-12.1F, -31F, -2.5F, 5F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(84, 176).addBox(-12.1F, -30F, -3.5F, 5F, 2F, 5F, new CubeDeformation(0.03F))
            .texOffs(178, 158).addBox(-11.1F, -31F, -3.5F, 3F, 4F, 5F, new CubeDeformation(0.03F))
            .texOffs(158, 184).addBox(6.6F, -34F, -2.5F, 6F, 2F, 3F)
            .texOffs(244, 167).addBox(8.1F, -35.5F, -2.5F, 3F, 5F, 3F)
            .texOffs(182, 167).addBox(8.1F, -34F, -4F, 3F, 2F, 6F)
            .texOffs(140, 176).addBox(7.1F, -35F, -2.5F, 5F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(104, 176).addBox(7.1F, -34F, -3.5F, 5F, 2F, 5F, new CubeDeformation(0.03F))
            .texOffs(194, 158).addBox(8.1F, -35F, -3.5F, 3F, 4F, 5F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, 0F));
        planta.addOrReplaceChild("planta_d0", CubeListBuilder.create()
            .texOffs(0, 65).addBox(-2.5F, -6F, -2.5F, 5F, 12F, 5F)
            , PartPose.offsetAndRotation(-0.7F, -5.7F, 0F, 0F, 0F, 3.01F));
        planta.addOrReplaceChild("planta_d1", CubeListBuilder.create()
            .texOffs(172, 82).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(-0.4F, -16F, 0F, 0F, 0F, -2.944F));
        planta.addOrReplaceChild("planta_d2", CubeListBuilder.create()
            .texOffs(188, 82).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(0.3F, -26F, 0F, 0F, 0F, 3.082F));
        planta.addOrReplaceChild("planta_d3", CubeListBuilder.create()
            .texOffs(210, 158).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(3.236F, -4.25F, 2.351F, 0.458F, 0F, -0.746F));
        planta.addOrReplaceChild("planta_d4", CubeListBuilder.create()
            .texOffs(156, 176).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(6.472F, -2.25F, 4.702F, 0.623F, 0F, -1.418F));
        planta.addOrReplaceChild("planta_d5", CubeListBuilder.create()
            .texOffs(222, 158).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-1.236F, -4.25F, 3.804F, 0.798F, 0F, 0.339F));
        planta.addOrReplaceChild("planta_d6", CubeListBuilder.create()
            .texOffs(164, 176).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-2.472F, -2.25F, 7.608F, 1.234F, 0F, 1.186F));
        planta.addOrReplaceChild("planta_d7", CubeListBuilder.create()
            .texOffs(234, 158).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-4F, -4.25F, 0F, 0F, 0F, 0.852F));
        planta.addOrReplaceChild("planta_d8", CubeListBuilder.create()
            .texOffs(172, 176).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-8F, -2.25F, 0F, 0F, 0F, 1.446F));
        planta.addOrReplaceChild("planta_d9", CubeListBuilder.create()
            .texOffs(0, 167).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-1.236F, -4.25F, -3.804F, -0.798F, 0F, 0.339F));
        planta.addOrReplaceChild("planta_d10", CubeListBuilder.create()
            .texOffs(180, 176).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-2.472F, -2.25F, -7.608F, -1.234F, 0F, 1.186F));
        planta.addOrReplaceChild("planta_d11", CubeListBuilder.create()
            .texOffs(12, 167).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(3.236F, -4.25F, -2.351F, -0.458F, 0F, -0.746F));
        planta.addOrReplaceChild("planta_d12", CubeListBuilder.create()
            .texOffs(188, 176).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(6.472F, -2.25F, -4.702F, -0.623F, 0F, -1.418F));
        suelo.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(0, 82).addBox(-12F, -1F, -7F, 24F, 1F, 14F)
            .texOffs(58, 25).addBox(-10F, -1F, -10F, 20F, 1F, 20F, new CubeDeformation(0.03F))
            .texOffs(78, 0).addBox(-7F, -1F, -12F, 14F, 1F, 24F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        suelo.addOrReplaceChild("charco_vivo", CubeListBuilder.create()
            .texOffs(20, 65).addBox(-12F, -1.1F, -7.5F, 24F, 1F, 15F)
            .texOffs(138, 25).addBox(-10F, -1.1F, -10F, 20F, 1F, 20F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-7.5F, -1.1F, -12F, 15F, 1F, 24F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        PartDefinition savia_tallo = suelo.addOrReplaceChild("savia_tallo", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        savia_tallo.addOrReplaceChild("savia_tallo_d0", CubeListBuilder.create()
            .texOffs(226, 47).addBox(-3F, -6F, -3F, 6F, 12F, 6F)
            , PartPose.offsetAndRotation(-0.7F, -5.7F, 0F, 0F, 0F, 3.01F));
        savia_tallo.addOrReplaceChild("savia_tallo_d1", CubeListBuilder.create()
            .texOffs(232, 65).addBox(-2.5F, -5.5F, -2.5F, 5F, 11F, 5F)
            , PartPose.offsetAndRotation(-0.4F, -16F, 0F, 0F, 0F, -2.944F));
        planta.addOrReplaceChild("planta_d13", CubeListBuilder.create()
            .texOffs(212, 124).addBox(-1.5F, -4.5F, -1.5F, 3F, 9F, 3F)
            , PartPose.offsetAndRotation(-3F, -20.5F, -0.5F, -0.127F, 0F, 2.266F));
        planta.addOrReplaceChild("planta_d14", CubeListBuilder.create()
            .texOffs(48, 167).addBox(-1F, -3.5F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(-7.5F, -25.5F, -1F, 0F, 0F, 2.601F));
        planta.addOrReplaceChild("planta_d15", CubeListBuilder.create()
            .texOffs(224, 124).addBox(-1.5F, -4.5F, -1.5F, 3F, 9F, 3F)
            , PartPose.offsetAndRotation(3F, -24.5F, -0.5F, -0.127F, 0F, -2.266F));
        planta.addOrReplaceChild("planta_d16", CubeListBuilder.create()
            .texOffs(56, 167).addBox(-1F, -3.5F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(7.5F, -29.5F, -1F, 0F, 0F, -2.601F));
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            , PartPose.offset(0F, 13F, 0F));
        PartDefinition bola = torso.addOrReplaceChild("bola", CubeListBuilder.create()
            .texOffs(32, 176).addBox(-4.5F, -18F, -2.5F, 9F, 2F, 5F)
            .texOffs(0, 158).addBox(-4F, -18F, -3.5F, 8F, 2F, 7F, new CubeDeformation(0.03F))
            .texOffs(100, 147).addBox(-2.5F, -18F, -4F, 5F, 2F, 8F, new CubeDeformation(0.06F))
            .texOffs(202, 147).addBox(-6.5F, -16F, -4F, 13F, 1F, 8F)
            .texOffs(0, 124).addBox(-5.5F, -16F, -5.5F, 11F, 1F, 11F, new CubeDeformation(0.03F))
            .texOffs(204, 82).addBox(-4F, -16F, -6.5F, 8F, 1F, 13F, new CubeDeformation(0.06F))
            .texOffs(192, 111).addBox(-8F, -15F, -4.5F, 16F, 3F, 9F)
            .texOffs(98, 65).addBox(-7F, -15F, -6.5F, 14F, 3F, 13F, new CubeDeformation(0.03F))
            .texOffs(108, 47).addBox(-5F, -15F, -7.5F, 10F, 3F, 15F, new CubeDeformation(0.06F))
            .texOffs(0, 47).addBox(-9F, -12F, -5F, 18F, 8F, 10F)
            .texOffs(0, 25).addBox(-7.5F, -12F, -7F, 15F, 8F, 14F)
            .texOffs(154, 0).addBox(-5.5F, -12F, -8.5F, 11F, 8F, 17F, new CubeDeformation(0.03F))
            .texOffs(0, 136).addBox(-8.5F, -4F, -4.5F, 17F, 2F, 9F)
            .texOffs(76, 82).addBox(-7F, -4F, -6.5F, 14F, 2F, 13F)
            .texOffs(56, 47).addBox(-5F, -4F, -8F, 10F, 2F, 16F, new CubeDeformation(0.03F))
            .texOffs(28, 147).addBox(-7F, -2F, -4F, 14F, 2F, 8F)
            .texOffs(88, 97).addBox(-6F, -2F, -5.5F, 12F, 2F, 11F, new CubeDeformation(0.03F))
            .texOffs(130, 82).addBox(-4F, -2F, -6.5F, 8F, 2F, 13F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 2F, 0F));
        bola.addOrReplaceChild("ojos", CubeListBuilder.create()
            .texOffs(20, 190).addBox(-5.1F, -1.5F, -0.5F, 3F, 3F, 1F)
            .texOffs(28, 190).addBox(2.1F, -1.5F, -0.5F, 3F, 3F, 1F)
            , PartPose.offset(0F, -11.9F, -8.4F));
        PartDefinition esfuerzo = bola.addOrReplaceChild("esfuerzo", CubeListBuilder.create()
            , PartPose.offset(0F, -11.9F, -8.6F));
        esfuerzo.addOrReplaceChild("esfuerzo_d0", CubeListBuilder.create()
            .texOffs(126, 190).addBox(-2F, -0.5F, -0.5F, 4F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.4F, 0F, 0F, 0F, 0F, 0.45F));
        esfuerzo.addOrReplaceChild("esfuerzo_d1", CubeListBuilder.create()
            .texOffs(136, 190).addBox(-2F, -0.5F, -0.5F, 4F, 1F, 1F)
            , PartPose.offsetAndRotation(3.4F, 0F, 0F, 0F, 0F, -0.45F));
        PartDefinition madera = torso.addOrReplaceChild("madera", CubeListBuilder.create()
            , PartPose.offset(0F, 2F, 0F));
        madera.addOrReplaceChild("madera_d0", CubeListBuilder.create()
            .texOffs(206, 97).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(5.889F, -3.5F, 3.4F, 0.382F, 0F, -2.371F));
        madera.addOrReplaceChild("madera_d1", CubeListBuilder.create()
            .texOffs(222, 97).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(8.227F, -10F, 4.75F, -0.012F, 0F, 3.12F));
        madera.addOrReplaceChild("madera_d2", CubeListBuilder.create()
            .texOffs(238, 97).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(5.369F, -16.7F, 3.1F, -0.392F, 0F, 2.343F));
        madera.addOrReplaceChild("madera_d3", CubeListBuilder.create()
            .texOffs(0, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(0F, -3.5F, 6.8F, 0.842F, 0F, -3.142F));
        madera.addOrReplaceChild("madera_d4", CubeListBuilder.create()
            .texOffs(16, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -10F, 9.5F, -0.025F, 0F, 3.142F));
        madera.addOrReplaceChild("madera_d5", CubeListBuilder.create()
            .texOffs(32, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, -16.7F, 6.2F, -0.87F, 0F, 3.142F));
        madera.addOrReplaceChild("madera_d6", CubeListBuilder.create()
            .texOffs(48, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-5.889F, -3.5F, 3.4F, 0.382F, 0F, 2.371F));
        madera.addOrReplaceChild("madera_d7", CubeListBuilder.create()
            .texOffs(64, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-8.227F, -10F, 4.75F, -0.012F, 0F, -3.12F));
        madera.addOrReplaceChild("madera_d8", CubeListBuilder.create()
            .texOffs(80, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-5.369F, -16.7F, 3.1F, -0.392F, 0F, -2.343F));
        madera.addOrReplaceChild("madera_d9", CubeListBuilder.create()
            .texOffs(96, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-5.889F, -3.5F, -3.4F, -0.382F, 0F, 2.371F));
        madera.addOrReplaceChild("madera_d10", CubeListBuilder.create()
            .texOffs(112, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-8.227F, -10F, -4.75F, 0.012F, 0F, -3.12F));
        madera.addOrReplaceChild("madera_d11", CubeListBuilder.create()
            .texOffs(128, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-5.369F, -16.7F, -3.1F, 0.392F, 0F, -2.343F));
        madera.addOrReplaceChild("madera_d12", CubeListBuilder.create()
            .texOffs(16, 147).addBox(-1.5F, -4F, -1.5F, 3F, 8F, 3F)
            , PartPose.offsetAndRotation(-0F, -2.5F, -6.9F, -0.991F, 0F, 3.142F));
        madera.addOrReplaceChild("madera_d13", CubeListBuilder.create()
            .texOffs(144, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(5.889F, -3.5F, -3.4F, -0.382F, 0F, -2.371F));
        madera.addOrReplaceChild("madera_d14", CubeListBuilder.create()
            .texOffs(160, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(8.227F, -10F, -4.75F, 0.012F, 0F, 3.12F));
        madera.addOrReplaceChild("madera_d15", CubeListBuilder.create()
            .texOffs(176, 111).addBox(-2F, -4.5F, -2F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(5.369F, -16.7F, -3.1F, 0.392F, 0F, 2.343F));
        madera.addOrReplaceChild("madera_d16", CubeListBuilder.create()
            .texOffs(0, 97).addBox(-4F, -3F, -4F, 8F, 6F, 8F)
            , PartPose.offsetAndRotation(0F, -17.5F, 1F, 0F, 0F, 3.142F));
        madera.addOrReplaceChild("madera_d17", CubeListBuilder.create()
            .texOffs(84, 124).addBox(-3F, -3F, -3F, 6F, 6F, 6F)
            , PartPose.offsetAndRotation(0F, -22.5F, 0.5F, -0.197F, 0F, 3.142F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(196, 176).addBox(-2.2F, -2.5F, -1.5F, 6F, 3F, 3F)
            .texOffs(24, 167).addBox(-0.7F, -4F, -1.5F, 3F, 6F, 3F)
            .texOffs(106, 158).addBox(-0.7F, -2.5F, -3F, 3F, 3F, 6F)
            .texOffs(200, 167).addBox(-1.7F, -3.5F, -1.5F, 5F, 5F, 3F, new CubeDeformation(0.03F))
            .texOffs(124, 167).addBox(-1.7F, -2.5F, -2.5F, 5F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(170, 147).addBox(-0.7F, -3.5F, -2.5F, 3F, 5F, 5F, new CubeDeformation(0.03F))
            , PartPose.offset(-10.4F, -14F, -1F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(148, 136).addBox(-2F, -3.5F, -2F, 4F, 7F, 4F)
            , PartPose.offsetAndRotation(-1F, 3F, -0.5F, -0.157F, 0F, 0.322F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(80, 167).addBox(-3.1F, 4.2F, -5F, 7F, 4F, 4F)
            .texOffs(164, 136).addBox(-1.6F, 2.7F, -5F, 4F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(104, 136).addBox(-1.6F, 4.2F, -6.5F, 4F, 4F, 7F, new CubeDeformation(0.06F))
            .texOffs(124, 158).addBox(-2.6F, 3.2F, -4.5F, 6F, 6F, 3F)
            .texOffs(58, 158).addBox(-2.6F, 4.7F, -6F, 6F, 3F, 6F)
            .texOffs(176, 124).addBox(-1.1F, 3.2F, -6F, 3F, 6F, 6F)
            .texOffs(0, 190).addBox(1.3F, 4.4F, -6.6F, 3F, 2F, 2F)
            .texOffs(240, 184).addBox(1.8F, 3.9F, -6.6F, 2F, 3F, 2F)
            .texOffs(200, 184).addBox(1.8F, 4.4F, -7.1F, 2F, 2F, 3F)
            .texOffs(210, 184).addBox(1.3F, 3.9F, -6.6F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(176, 184).addBox(1.3F, 4.4F, -7.1F, 3F, 2F, 3F, new CubeDeformation(0.06F))
            .texOffs(232, 176).addBox(1.8F, 3.9F, -7.1F, 2F, 3F, 3F, new CubeDeformation(0.15F))
            , PartPose.offset(-2F, 6F, -1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(180, 136).addBox(-2F, -3.5F, -2F, 4F, 7F, 4F)
            , PartPose.offsetAndRotation(0.2F, 2.5F, -1.5F, -0.539F, 0F, -0.08F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(214, 176).addBox(-3.8F, -2.5F, -1.5F, 6F, 3F, 3F)
            .texOffs(36, 167).addBox(-2.3F, -4F, -1.5F, 3F, 6F, 3F)
            .texOffs(142, 158).addBox(-2.3F, -2.5F, -3F, 3F, 3F, 6F)
            .texOffs(216, 167).addBox(-3.3F, -3.5F, -1.5F, 5F, 5F, 3F, new CubeDeformation(0.03F))
            .texOffs(144, 167).addBox(-3.3F, -2.5F, -2.5F, 5F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(186, 147).addBox(-2.3F, -3.5F, -2.5F, 3F, 5F, 5F, new CubeDeformation(0.03F))
            , PartPose.offset(10.4F, -14F, -1F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(196, 136).addBox(-2F, -3.5F, -2F, 4F, 7F, 4F)
            , PartPose.offsetAndRotation(1F, 3F, -0.5F, -0.157F, 0F, -0.322F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(102, 167).addBox(-3.9F, 4.2F, -5F, 7F, 4F, 4F)
            .texOffs(212, 136).addBox(-2.4F, 2.7F, -5F, 4F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(126, 136).addBox(-2.4F, 4.2F, -6.5F, 4F, 4F, 7F, new CubeDeformation(0.06F))
            .texOffs(160, 158).addBox(-3.4F, 3.2F, -4.5F, 6F, 6F, 3F)
            .texOffs(82, 158).addBox(-3.4F, 4.7F, -6F, 6F, 3F, 6F)
            .texOffs(194, 124).addBox(-1.9F, 3.2F, -6F, 3F, 6F, 6F)
            .texOffs(10, 190).addBox(-4.3F, 4.4F, -6.6F, 3F, 2F, 2F)
            .texOffs(248, 184).addBox(-3.8F, 3.9F, -6.6F, 2F, 3F, 2F)
            .texOffs(220, 184).addBox(-3.8F, 4.4F, -7.1F, 2F, 2F, 3F)
            .texOffs(230, 184).addBox(-4.3F, 3.9F, -6.6F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(188, 184).addBox(-4.3F, 4.4F, -7.1F, 3F, 2F, 3F, new CubeDeformation(0.06F))
            .texOffs(242, 176).addBox(-3.8F, 3.9F, -7.1F, 2F, 3F, 3F, new CubeDeformation(0.15F))
            , PartPose.offset(2F, 6F, -1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(228, 136).addBox(-2F, -3.5F, -2F, 4F, 7F, 4F)
            , PartPose.offsetAndRotation(-0.2F, 2.5F, -1.5F, -0.539F, 0F, 0.08F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -19F, 0F));
        PartDefinition fronda = cabeza.addOrReplaceChild("fronda", CubeListBuilder.create()
            .texOffs(44, 124).addBox(-6.5F, -6.5F, -3.5F, 13F, 5F, 7F)
            .texOffs(198, 47).addBox(-3.5F, -9.5F, -3.5F, 7F, 11F, 7F)
            .texOffs(158, 47).addBox(-3.5F, -6.5F, -6.5F, 7F, 5F, 13F)
            .texOffs(196, 65).addBox(-5.5F, -8.5F, -3.5F, 11F, 9F, 7F)
            .texOffs(152, 65).addBox(-5.5F, -6.5F, -5.5F, 11F, 5F, 11F)
            .texOffs(218, 25).addBox(-3.5F, -8.5F, -5.5F, 7F, 9F, 11F)
            .texOffs(60, 176).addBox(-8.6F, -2.9F, -3F, 8F, 3F, 4F)
            .texOffs(0, 147).addBox(-6.6F, -4.9F, -3F, 4F, 7F, 4F)
            .texOffs(80, 136).addBox(-6.6F, -2.9F, -5F, 4F, 3F, 8F)
            .texOffs(126, 147).addBox(-8.1F, -4.4F, -3F, 7F, 6F, 4F, new CubeDeformation(0.03F))
            .texOffs(72, 147).addBox(-8.1F, -2.9F, -4.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(162, 97).addBox(-6.6F, -4.4F, -4.5F, 4F, 6F, 7F, new CubeDeformation(0.09F))
            .texOffs(30, 158).addBox(0.3F, -4F, -1.9F, 9F, 4F, 5F)
            .texOffs(156, 124).addBox(2.3F, -5.5F, -1.9F, 5F, 7F, 5F, new CubeDeformation(0.03F))
            .texOffs(134, 97).addBox(2.3F, -4F, -3.9F, 5F, 4F, 9F, new CubeDeformation(0.03F))
            .texOffs(148, 147).addBox(1.3F, -5F, -1.4F, 7F, 6F, 4F)
            .texOffs(52, 136).addBox(1.3F, -4F, -2.9F, 7F, 4F, 7F, new CubeDeformation(0.06F))
            .texOffs(184, 97).addBox(2.8F, -5F, -2.9F, 4F, 6F, 7F)
            , PartPose.offset(0F, -2F, 0F));
        fronda.addOrReplaceChild("fronda_d0", CubeListBuilder.create()
            .texOffs(0, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(7.037F, -0.6F, 1.942F, 0.254F, 0F, -1.22F));
        fronda.addOrReplaceChild("fronda_d1", CubeListBuilder.create()
            .texOffs(10, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(9.158F, 2F, 2.527F, 0.065F, 0F, -0.236F));
        fronda.addOrReplaceChild("fronda_d2", CubeListBuilder.create()
            .texOffs(20, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(2.869F, -0.6F, 6.713F, 1.049F, 0F, -0.839F));
        fronda.addOrReplaceChild("fronda_d3", CubeListBuilder.create()
            .texOffs(30, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(3.734F, 2F, 8.736F, 0.225F, 0F, -0.098F));
        fronda.addOrReplaceChild("fronda_d4", CubeListBuilder.create()
            .texOffs(40, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-3.459F, -0.6F, 6.428F, 0.98F, 0F, 0.931F));
        fronda.addOrReplaceChild("fronda_d5", CubeListBuilder.create()
            .texOffs(50, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-4.502F, 2F, 8.366F, 0.215F, 0F, 0.118F));
        fronda.addOrReplaceChild("fronda_d6", CubeListBuilder.create()
            .texOffs(60, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-7.183F, -0.6F, 1.303F, 0.169F, 0F, 1.226F));
        fronda.addOrReplaceChild("fronda_d7", CubeListBuilder.create()
            .texOffs(70, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-9.347F, 2F, 1.696F, 0.043F, 0F, 0.241F));
        fronda.addOrReplaceChild("fronda_d8", CubeListBuilder.create()
            .texOffs(80, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-5.497F, -0.6F, -4.803F, -0.669F, 0F, 1.133F));
        fronda.addOrReplaceChild("fronda_d9", CubeListBuilder.create()
            .texOffs(90, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(-7.154F, 2F, -6.25F, -0.16F, 0F, 0.186F));
        fronda.addOrReplaceChild("fronda_d10", CubeListBuilder.create()
            .texOffs(100, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(0.328F, -0.6F, -7.293F, -1.229F, 0F, -0.126F));
        fronda.addOrReplaceChild("fronda_d11", CubeListBuilder.create()
            .texOffs(110, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(0.426F, 2F, -9.49F, -0.245F, 0F, -0.011F));
        fronda.addOrReplaceChild("fronda_d12", CubeListBuilder.create()
            .texOffs(120, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(5.906F, -0.6F, -4.291F, -0.587F, 0F, -1.159F));
        fronda.addOrReplaceChild("fronda_d13", CubeListBuilder.create()
            .texOffs(130, 184).addBox(-2F, -2.5F, -0.5F, 4F, 5F, 1F)
            , PartPose.offsetAndRotation(7.686F, 2F, -5.584F, -0.143F, 0F, -0.2F));
        PartDefinition hoja = cabeza.addOrReplaceChild("hoja", CubeListBuilder.create()
            .texOffs(122, 190).addBox(-0.5F, -0.5F, -0.5F, 1F, 2F, 1F)
            .texOffs(96, 190).addBox(-2F, -2F, -0.5F, 4F, 2F, 1F)
            .texOffs(42, 190).addBox(-4F, -4F, -0.5F, 8F, 2F, 1F)
            .texOffs(60, 190).addBox(-4F, -6F, -0.5F, 8F, 2F, 1F)
            .texOffs(78, 190).addBox(-4F, -8F, -0.5F, 8F, 2F, 1F)
            .texOffs(106, 190).addBox(-2F, -10F, -0.5F, 4F, 2F, 1F)
            .texOffs(36, 190).addBox(-0.5F, -2F, -1F, 1F, 2F, 2F)
            .texOffs(116, 190).addBox(-0.5F, -9F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -6F, -5.4F, 0F, 0F, 0.2F));
        hoja.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -5F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offset(-5F, 12F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_d0", CubeListBuilder.create()
            .texOffs(32, 97).addBox(-3.5F, -3.5F, -3.5F, 7F, 7F, 7F)
            , PartPose.offsetAndRotation(-1F, 2.7F, -0.5F, -0.172F, 0F, 0.355F));
        pierna_der.addOrReplaceChild("pierna_der_d1", CubeListBuilder.create()
            .texOffs(108, 124).addBox(-3F, -3F, -3F, 6F, 6F, 6F)
            , PartPose.offset(-2F, 7.9F, -1F));
        pierna_der.addOrReplaceChild("pierna_der_d2", CubeListBuilder.create()
            .texOffs(0, 176).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-3.5F, 9.5F, -2.95F, -0.809F, 0F, 0.938F));
        pierna_der.addOrReplaceChild("pierna_der_d3", CubeListBuilder.create()
            .texOffs(64, 167).addBox(-1F, -3.5F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(-2F, 9.5F, -3.55F, -1.164F, 0F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_d4", CubeListBuilder.create()
            .texOffs(8, 176).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-0.5F, 9.5F, -2.95F, -0.809F, 0F, -0.938F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offset(5F, 12F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_d0", CubeListBuilder.create()
            .texOffs(60, 97).addBox(-3.5F, -3.5F, -3.5F, 7F, 7F, 7F)
            , PartPose.offsetAndRotation(1F, 2.7F, -0.5F, -0.172F, 0F, -0.355F));
        pierna_izq.addOrReplaceChild("pierna_izq_d1", CubeListBuilder.create()
            .texOffs(132, 124).addBox(-3F, -3F, -3F, 6F, 6F, 6F)
            , PartPose.offset(2F, 7.9F, -1F));
        pierna_izq.addOrReplaceChild("pierna_izq_d2", CubeListBuilder.create()
            .texOffs(16, 176).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(0.5F, 9.5F, -2.95F, -0.809F, 0F, 0.938F));
        pierna_izq.addOrReplaceChild("pierna_izq_d3", CubeListBuilder.create()
            .texOffs(72, 167).addBox(-1F, -3.5F, -1F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(2F, 9.5F, -3.55F, -1.164F, 0F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_d4", CubeListBuilder.create()
            .texOffs(24, 176).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(3.5F, 9.5F, -2.95F, -0.809F, 0F, -0.938F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition silberling_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition suelo = raiz.addOrReplaceChild("suelo", CubeListBuilder.create()
            , PartPose.offset(0F, 24F, 0F));
        PartDefinition planta = suelo.addOrReplaceChild("planta", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        planta.addOrReplaceChild("planta_d0", CubeListBuilder.create()
            .texOffs(464, 79).addBox(-6F, -7F, -6F, 12F, 14F, 12F)
            , PartPose.offsetAndRotation(-0.5F, -7.5F, 0F, 0F, 0F, 3.065F));
        planta.addOrReplaceChild("planta_d1", CubeListBuilder.create()
            .texOffs(0, 107).addBox(-5.5F, -7.5F, -5.5F, 11F, 15F, 11F)
            , PartPose.offsetAndRotation(0F, -21F, 0F, 0F, 0F, -3F));
        planta.addOrReplaceChild("planta_d2", CubeListBuilder.create()
            .texOffs(112, 107).addBox(-5F, -7.5F, -5F, 10F, 15F, 10F)
            , PartPose.offsetAndRotation(0.5F, -35F, 0F, 0F, 0F, 3.07F));
        planta.addOrReplaceChild("planta_d3", CubeListBuilder.create()
            .texOffs(136, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(7.208F, -6.5F, 3.471F, 0.34F, 0F, -0.824F));
        planta.addOrReplaceChild("planta_d4", CubeListBuilder.create()
            .texOffs(370, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(12.614F, -3.75F, 6.074F, 0.447F, 0F, -1.479F));
        planta.addOrReplaceChild("planta_d5", CubeListBuilder.create()
            .texOffs(160, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(1.78F, -6.5F, 7.799F, 0.846F, 0F, -0.261F));
        planta.addOrReplaceChild("planta_d6", CubeListBuilder.create()
            .texOffs(390, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(3.115F, -3.75F, 13.649F, 1.332F, 0F, -1.212F));
        planta.addOrReplaceChild("planta_d7", CubeListBuilder.create()
            .texOffs(184, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(-4.988F, -6.5F, 6.255F, 0.644F, 0F, 0.642F));
        planta.addOrReplaceChild("planta_d8", CubeListBuilder.create()
            .texOffs(410, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(-8.729F, -3.75F, 10.946F, 0.893F, 0F, 1.438F));
        planta.addOrReplaceChild("planta_d9", CubeListBuilder.create()
            .texOffs(208, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(-8F, -6.5F, 0F, 0F, 0F, 0.876F));
        planta.addOrReplaceChild("planta_d10", CubeListBuilder.create()
            .texOffs(430, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(-14F, -3.75F, 0F, 0F, 0F, 1.488F));
        planta.addOrReplaceChild("planta_d11", CubeListBuilder.create()
            .texOffs(232, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(-4.988F, -6.5F, -6.255F, -0.644F, 0F, 0.642F));
        planta.addOrReplaceChild("planta_d12", CubeListBuilder.create()
            .texOffs(450, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(-8.729F, -3.75F, -10.946F, -0.893F, 0F, 1.438F));
        planta.addOrReplaceChild("planta_d13", CubeListBuilder.create()
            .texOffs(256, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(1.78F, -6.5F, -7.799F, -0.846F, 0F, -0.261F));
        planta.addOrReplaceChild("planta_d14", CubeListBuilder.create()
            .texOffs(470, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(3.115F, -3.75F, -13.649F, -1.332F, 0F, -1.212F));
        planta.addOrReplaceChild("planta_d15", CubeListBuilder.create()
            .texOffs(280, 192).addBox(-3F, -4.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(7.208F, -6.5F, -3.471F, -0.34F, 0F, -0.824F));
        planta.addOrReplaceChild("planta_d16", CubeListBuilder.create()
            .texOffs(490, 207).addBox(-2.5F, -3.5F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(12.614F, -3.75F, -6.074F, -0.447F, 0F, -1.479F));
        suelo.addOrReplaceChild("charco", CubeListBuilder.create()
            .texOffs(144, 79).addBox(-21F, -1F, -12.5F, 42F, 1F, 25F)
            .texOffs(268, 0).addBox(-17.5F, -1F, -17.5F, 35F, 1F, 35F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-12.5F, -1F, -21F, 25F, 1F, 42F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        suelo.addOrReplaceChild("charco_vivo", CubeListBuilder.create()
            .texOffs(278, 79).addBox(-21F, -1.1F, -12.5F, 42F, 1F, 25F)
            .texOffs(0, 43).addBox(-17.5F, -1.1F, -17.5F, 35F, 1F, 35F, new CubeDeformation(0.03F))
            .texOffs(134, 0).addBox(-12.5F, -1.1F, -21F, 25F, 1F, 42F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, 0F));
        PartDefinition savia_tallo = suelo.addOrReplaceChild("savia_tallo", CubeListBuilder.create()
            , PartPose.offset(0F, 0F, 0F));
        savia_tallo.addOrReplaceChild("savia_tallo_d0", CubeListBuilder.create()
            .texOffs(44, 79).addBox(-6.5F, -7F, -6.5F, 13F, 14F, 13F)
            , PartPose.offsetAndRotation(-0.5F, -7.5F, 0F, 0F, 0F, 3.065F));
        savia_tallo.addOrReplaceChild("savia_tallo_d1", CubeListBuilder.create()
            .texOffs(96, 79).addBox(-6F, -7.5F, -6F, 12F, 15F, 12F)
            , PartPose.offsetAndRotation(0F, -21F, 0F, 0F, 0F, -3F));
        planta.addOrReplaceChild("planta_d17", CubeListBuilder.create()
            .texOffs(204, 133).addBox(-3F, -7.5F, -3F, 6F, 15F, 6F)
            , PartPose.offsetAndRotation(-5.5F, -25F, -1F, -0.146F, 0F, 2.2F));
        planta.addOrReplaceChild("planta_d18", CubeListBuilder.create()
            .texOffs(470, 174).addBox(-2.5F, -5.5F, -2.5F, 5F, 11F, 5F)
            , PartPose.offsetAndRotation(-13F, -33.5F, -2.5F, -0.101F, 0F, 2.723F));
        planta.addOrReplaceChild("planta_d19", CubeListBuilder.create()
            .texOffs(228, 133).addBox(-3F, -7.5F, -3F, 6F, 15F, 6F)
            , PartPose.offsetAndRotation(5.5F, -30F, -1F, -0.146F, 0F, -2.2F));
        planta.addOrReplaceChild("planta_d20", CubeListBuilder.create()
            .texOffs(490, 174).addBox(-2.5F, -5.5F, -2.5F, 5F, 11F, 5F)
            , PartPose.offsetAndRotation(13F, -38.5F, -2.5F, -0.101F, 0F, -2.723F));
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            , PartPose.offset(0F, 10F, 0F));
        PartDefinition madera = torso.addOrReplaceChild("madera", CubeListBuilder.create()
            .texOffs(412, 79).addBox(-8F, -20F, -8.4F, 16F, 16F, 10F)
            .texOffs(378, 43).addBox(-6.5F, -20F, -9.9F, 13F, 16F, 13F)
            .texOffs(140, 43).addBox(-5F, -20F, -11.4F, 10F, 16F, 16F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, 0F));
        madera.addOrReplaceChild("madera_d0", CubeListBuilder.create()
            .texOffs(246, 43).addBox(-8.5F, -6.5F, -8.5F, 17F, 13F, 17F)
            , PartPose.offsetAndRotation(-0.5F, -5F, 0F, 0F, 0F, 3.058F));
        madera.addOrReplaceChild("madera_d1", CubeListBuilder.create()
            .texOffs(430, 43).addBox(-8.5F, -5.5F, -8.5F, 17F, 11F, 17F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.2F, -16F, 0F, 0F, 0F, -2.983F));
        madera.addOrReplaceChild("madera_d2", CubeListBuilder.create()
            .texOffs(0, 133).addBox(-6F, -5F, -6F, 12F, 10F, 12F)
            , PartPose.offsetAndRotation(0.3F, -25.5F, 0F, 0F, 0F, 3.075F));
        madera.addOrReplaceChild("madera_d3", CubeListBuilder.create()
            .texOffs(208, 174).addBox(-2.5F, -6.5F, -2.5F, 5F, 13F, 5F)
            , PartPose.offsetAndRotation(-6.9F, -3F, 8F, 0.1F, 0F, 3.092F));
        madera.addOrReplaceChild("madera_d4", CubeListBuilder.create()
            .texOffs(252, 133).addBox(-2F, -8.5F, -2F, 4F, 17F, 4F)
            , PartPose.offsetAndRotation(-6F, -17F, 7.5F, -0.135F, 0F, -2.993F));
        madera.addOrReplaceChild("madera_d5", CubeListBuilder.create()
            .texOffs(304, 192).addBox(-2.5F, -5F, -2.5F, 5F, 10F, 5F)
            , PartPose.offsetAndRotation(-1.84F, -4.5F, 8F, 0.133F, 0F, 3.124F));
        madera.addOrReplaceChild("madera_d6", CubeListBuilder.create()
            .texOffs(468, 133).addBox(-2F, -8F, -2F, 4F, 16F, 4F)
            , PartPose.offsetAndRotation(-1.6F, -16.5F, 7.5F, -0.145F, 0F, -3.099F));
        madera.addOrReplaceChild("madera_d7", CubeListBuilder.create()
            .texOffs(228, 174).addBox(-2.5F, -6.5F, -2.5F, 5F, 13F, 5F)
            , PartPose.offsetAndRotation(3.45F, -3F, 8F, 0.1F, 0F, -3.117F));
        madera.addOrReplaceChild("madera_d8", CubeListBuilder.create()
            .texOffs(404, 155).addBox(-2F, -7.5F, -2F, 4F, 15F, 4F)
            , PartPose.offsetAndRotation(3F, -16F, 7.5F, -0.155F, 0F, 3.056F));
        madera.addOrReplaceChild("madera_d9", CubeListBuilder.create()
            .texOffs(324, 192).addBox(-2.5F, -5F, -2.5F, 5F, 10F, 5F)
            , PartPose.offsetAndRotation(8.05F, -4.5F, 8F, 0.132F, 0F, -3.064F));
        madera.addOrReplaceChild("madera_d10", CubeListBuilder.create()
            .texOffs(268, 133).addBox(-2F, -8.5F, -2F, 4F, 17F, 4F)
            , PartPose.offsetAndRotation(7F, -17F, 7.5F, -0.135F, 0F, 2.968F));
        madera.addOrReplaceChild("madera_d11", CubeListBuilder.create()
            .texOffs(412, 133).addBox(-3.5F, -6.5F, -3.5F, 7F, 13F, 7F)
            , PartPose.offsetAndRotation(-7.7F, -7F, 1.5F, 0.083F, 0F, 3.025F));
        madera.addOrReplaceChild("madera_d12", CubeListBuilder.create()
            .texOffs(356, 155).addBox(-3F, -6.5F, -3F, 6F, 13F, 6F)
            , PartPose.offsetAndRotation(-6.2F, -18.5F, 1.5F, -0.084F, 0F, -2.761F));
        madera.addOrReplaceChild("madera_d13", CubeListBuilder.create()
            .texOffs(292, 155).addBox(-4F, -5.5F, -4F, 8F, 11F, 8F)
            , PartPose.offsetAndRotation(-10.5F, -21.5F, -0.5F, -0.105F, 0F, 1.893F));
        madera.addOrReplaceChild("madera_d14", CubeListBuilder.create()
            .texOffs(440, 133).addBox(-3.5F, -6.5F, -3.5F, 7F, 13F, 7F)
            , PartPose.offsetAndRotation(7.7F, -7F, 1.5F, 0.083F, 0F, -3.025F));
        madera.addOrReplaceChild("madera_d15", CubeListBuilder.create()
            .texOffs(380, 155).addBox(-3F, -6.5F, -3F, 6F, 13F, 6F)
            , PartPose.offsetAndRotation(6.2F, -18.5F, 1.5F, -0.084F, 0F, 2.761F));
        madera.addOrReplaceChild("madera_d16", CubeListBuilder.create()
            .texOffs(324, 155).addBox(-4F, -5.5F, -4F, 8F, 11F, 8F)
            , PartPose.offsetAndRotation(10.5F, -21.5F, -0.5F, -0.105F, 0F, -1.893F));
        madera.addOrReplaceChild("madera_d17", CubeListBuilder.create()
            .texOffs(434, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-9.072F, -15.5F, -12F, 0F, 0F, 0.263F));
        madera.addOrReplaceChild("madera_d18", CubeListBuilder.create()
            .texOffs(446, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(9.072F, -13.5F, -12F, 0F, 0F, -0.263F));
        PartDefinition bola = torso.addOrReplaceChild("bola", CubeListBuilder.create()
            .texOffs(160, 241).addBox(-3.5F, -13F, -2F, 7F, 1F, 4F)
            .texOffs(132, 241).addBox(-3F, -13F, -2.5F, 6F, 1F, 5F)
            .texOffs(352, 232).addBox(-2F, -13F, -3F, 4F, 1F, 6F)
            .texOffs(288, 232).addBox(-5F, -12F, -3F, 10F, 1F, 6F, new CubeDeformation(0.06F))
            .texOffs(402, 221).addBox(-4F, -12F, -4F, 8F, 1F, 8F)
            .texOffs(206, 221).addBox(-3F, -12F, -4.5F, 6F, 1F, 9F)
            .texOffs(292, 221).addBox(-6F, -11F, -3.5F, 12F, 2F, 7F)
            .texOffs(0, 221).addBox(-5F, -11F, -4.5F, 10F, 2F, 9F, new CubeDeformation(0.06F))
            .texOffs(258, 207).addBox(-3.5F, -11F, -5.5F, 7F, 2F, 11F)
            .texOffs(218, 207).addBox(-6.5F, -9F, -3.5F, 13F, 6F, 7F, new CubeDeformation(0.03F))
            .texOffs(404, 174).addBox(-5.5F, -9F, -5F, 11F, 6F, 10F)
            .texOffs(0, 174).addBox(-4F, -9F, -6F, 8F, 6F, 12F, new CubeDeformation(0.03F))
            .texOffs(330, 221).addBox(-6F, -3F, -3.5F, 12F, 2F, 7F)
            .texOffs(330, 207).addBox(-5F, -3F, -5F, 10F, 2F, 10F, new CubeDeformation(0.06F))
            .texOffs(294, 207).addBox(-3.5F, -3F, -5.5F, 7F, 2F, 11F, new CubeDeformation(0.09F))
            .texOffs(320, 232).addBox(-5F, -1F, -3F, 10F, 1F, 6F, new CubeDeformation(0.06F))
            .texOffs(368, 221).addBox(-4.5F, -1F, -4F, 9F, 1F, 8F, new CubeDeformation(0.09F))
            .texOffs(74, 221).addBox(-3F, -1F, -5F, 6F, 1F, 10F, new CubeDeformation(0.12F))
            , PartPose.offset(0F, -4F, -7F));
        bola.addOrReplaceChild("ojos", CubeListBuilder.create()
            .texOffs(188, 241).addBox(-4.3F, -1.5F, -0.5F, 3F, 3F, 1F)
            .texOffs(196, 241).addBox(1.3F, -1.5F, -0.5F, 3F, 3F, 1F)
            , PartPose.offset(0F, -6.3F, -6.6F));
        PartDefinition esfuerzo = bola.addOrReplaceChild("esfuerzo", CubeListBuilder.create()
            , PartPose.offset(0F, -6.3F, -6.8F));
        esfuerzo.addOrReplaceChild("esfuerzo_d0", CubeListBuilder.create()
            .texOffs(302, 241).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.6F, 0F, 0F, 0F, 0F, 0.45F));
        esfuerzo.addOrReplaceChild("esfuerzo_d1", CubeListBuilder.create()
            .texOffs(310, 241).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(2.6F, 0F, 0F, 0F, 0F, -0.45F));
        PartDefinition bracito_der = bola.addOrReplaceChild("bracito_der", CubeListBuilder.create()
            , PartPose.offset(-5.4F, -6F, -4F));
        bracito_der.addOrReplaceChild("bracito_der_d0", CubeListBuilder.create()
            .texOffs(458, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-0.8F, 2F, -1.5F, -0.608F, 0F, 0.381F));
        bracito_der.addOrReplaceChild("bracito_der_d1", CubeListBuilder.create()
            .texOffs(470, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0.4F, 5F, -3.7F, -0.303F, 0F, -1.107F));
        PartDefinition bracito_izq = bola.addOrReplaceChild("bracito_izq", CubeListBuilder.create()
            , PartPose.offset(5.4F, -6F, -4F));
        bracito_izq.addOrReplaceChild("bracito_izq_d0", CubeListBuilder.create()
            .texOffs(482, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(0.8F, 2F, -1.5F, -0.608F, 0F, -0.381F));
        bracito_izq.addOrReplaceChild("bracito_izq_d1", CubeListBuilder.create()
            .texOffs(494, 221).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-0.4F, 5F, -3.7F, -0.303F, 0F, 1.107F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offset(-15F, -23F, -1F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(152, 174).addBox(-3.5F, -5.5F, -3.5F, 7F, 11F, 7F)
            , PartPose.offsetAndRotation(-2F, 4.5F, -1F, -0.2F, 0F, 0.418F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(236, 221).addBox(-3.9F, 8.5F, -6.5F, 9F, 5F, 5F)
            .texOffs(178, 207).addBox(-1.9F, 6.5F, -6.5F, 5F, 9F, 5F)
            .texOffs(78, 207).addBox(-1.9F, 8.5F, -8.5F, 5F, 5F, 9F)
            .texOffs(162, 221).addBox(-2.9F, 7.5F, -6F, 7F, 7F, 4F)
            .texOffs(106, 221).addBox(-2.9F, 9F, -7.5F, 7F, 4F, 7F)
            .texOffs(134, 207).addBox(-1.4F, 7.5F, -7.5F, 4F, 7F, 7F)
            , PartPose.offset(-4F, 9F, -2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(356, 174).addBox(-3F, -5.5F, -3F, 6F, 11F, 6F)
            , PartPose.offsetAndRotation(0.3F, 4.5F, -2F, -0.417F, 0F, -0.067F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(0, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(2.933F, 8.2F, -1.667F, 0.507F, 0F, -0.589F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(96, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(3.923F, 12F, -0.677F, -0.105F, 0F, 0.106F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(108, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(2.58F, 15.3F, -2.02F, -0.581F, 0F, 0.716F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d4", CubeListBuilder.create()
            .texOffs(12, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-1.733F, 8.2F, -1.667F, 0.507F, 0F, 0.589F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d5", CubeListBuilder.create()
            .texOffs(120, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-2.723F, 12F, -0.677F, -0.105F, 0F, -0.106F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d6", CubeListBuilder.create()
            .texOffs(132, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-1.38F, 15.3F, -2.02F, -0.581F, 0F, -0.716F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d7", CubeListBuilder.create()
            .texOffs(24, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-1.733F, 8.2F, -6.333F, -0.507F, 0F, 0.589F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d8", CubeListBuilder.create()
            .texOffs(144, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-2.723F, 12F, -7.323F, 0.105F, 0F, -0.106F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d9", CubeListBuilder.create()
            .texOffs(156, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-1.38F, 15.3F, -5.98F, 0.581F, 0F, -0.716F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d10", CubeListBuilder.create()
            .texOffs(36, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(2.933F, 8.2F, -6.333F, -0.507F, 0F, -0.589F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d11", CubeListBuilder.create()
            .texOffs(168, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(3.923F, 12F, -7.323F, 0.105F, 0F, 0.106F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d12", CubeListBuilder.create()
            .texOffs(180, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(2.58F, 15.3F, -5.98F, 0.581F, 0F, 0.716F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offset(15F, -23F, -1F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(180, 174).addBox(-3.5F, -5.5F, -3.5F, 7F, 11F, 7F)
            , PartPose.offsetAndRotation(2F, 4.5F, -1F, -0.2F, 0F, -0.418F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(264, 221).addBox(-5.1F, 8.5F, -6.5F, 9F, 5F, 5F)
            .texOffs(198, 207).addBox(-3.1F, 6.5F, -6.5F, 5F, 9F, 5F)
            .texOffs(106, 207).addBox(-3.1F, 8.5F, -8.5F, 5F, 5F, 9F)
            .texOffs(184, 221).addBox(-4.1F, 7.5F, -6F, 7F, 7F, 4F)
            .texOffs(134, 221).addBox(-4.1F, 9F, -7.5F, 7F, 4F, 7F)
            .texOffs(156, 207).addBox(-2.6F, 7.5F, -7.5F, 4F, 7F, 7F)
            , PartPose.offset(4F, 9F, -2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(380, 174).addBox(-3F, -5.5F, -3F, 6F, 11F, 6F)
            , PartPose.offsetAndRotation(-0.3F, 4.5F, -2F, -0.417F, 0F, 0.067F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(48, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(1.733F, 8.2F, -1.667F, 0.507F, 0F, -0.589F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(192, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(2.723F, 12F, -0.677F, -0.105F, 0F, 0.106F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(204, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(1.38F, 15.3F, -2.02F, -0.581F, 0F, 0.716F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d4", CubeListBuilder.create()
            .texOffs(60, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-2.933F, 8.2F, -1.667F, 0.507F, 0F, 0.589F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d5", CubeListBuilder.create()
            .texOffs(216, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-3.923F, 12F, -0.677F, -0.105F, 0F, -0.106F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d6", CubeListBuilder.create()
            .texOffs(228, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-2.58F, 15.3F, -2.02F, -0.581F, 0F, -0.716F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d7", CubeListBuilder.create()
            .texOffs(72, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-2.933F, 8.2F, -6.333F, -0.507F, 0F, 0.589F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d8", CubeListBuilder.create()
            .texOffs(240, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-3.923F, 12F, -7.323F, 0.105F, 0F, -0.106F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d9", CubeListBuilder.create()
            .texOffs(252, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-2.58F, 15.3F, -5.98F, 0.581F, 0F, -0.716F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d10", CubeListBuilder.create()
            .texOffs(84, 232).addBox(-1.5F, -3F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(1.733F, 8.2F, -6.333F, -0.507F, 0F, -0.589F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d11", CubeListBuilder.create()
            .texOffs(264, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(2.723F, 12F, -7.323F, 0.105F, 0F, 0.106F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d12", CubeListBuilder.create()
            .texOffs(276, 232).addBox(-1.5F, -2.5F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(1.38F, 15.3F, -5.98F, 0.581F, 0F, 0.716F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -28F, 0F));
        PartDefinition fronda = cabeza.addOrReplaceChild("fronda", CubeListBuilder.create()
            .texOffs(284, 133).addBox(-10.5F, -12.5F, -5.5F, 21F, 9F, 11F)
            .texOffs(0, 79).addBox(-5.5F, -16.5F, -5.5F, 11F, 17F, 11F)
            .texOffs(314, 43).addBox(-5.5F, -12.5F, -10.5F, 11F, 9F, 21F)
            .texOffs(152, 107).addBox(-8.5F, -15F, -5F, 17F, 14F, 10F)
            .texOffs(44, 107).addBox(-8.5F, -12F, -8.5F, 17F, 8F, 17F)
            .texOffs(192, 43).addBox(-5F, -15F, -8.5F, 10F, 14F, 17F)
            .texOffs(440, 192).addBox(-16.9F, -6F, -7F, 15F, 6F, 8F)
            .texOffs(348, 133).addBox(-13.4F, -9F, -7F, 8F, 12F, 8F)
            .texOffs(48, 133).addBox(-13.4F, -6F, -10.5F, 8F, 6F, 15F)
            .texOffs(420, 155).addBox(-15.9F, -8F, -7F, 13F, 10F, 8F)
            .texOffs(0, 155).addBox(-15.9F, -6F, -9.5F, 13F, 6F, 13F)
            .texOffs(386, 107).addBox(-13.4F, -8F, -9.5F, 8F, 10F, 13F, new CubeDeformation(0.03F))
            .texOffs(0, 192).addBox(1.4F, -7.5F, -6F, 16F, 7F, 8F)
            .texOffs(140, 133).addBox(5.4F, -10.5F, -6F, 8F, 13F, 8F, new CubeDeformation(0.03F))
            .texOffs(290, 107).addBox(5.4F, -7.5F, -10F, 8F, 7F, 16F)
            .texOffs(208, 155).addBox(2.9F, -9.5F, -6F, 13F, 11F, 8F, new CubeDeformation(0.03F))
            .texOffs(52, 155).addBox(2.9F, -7F, -8.5F, 13F, 6F, 13F)
            .texOffs(206, 107).addBox(5.4F, -9.5F, -8.5F, 8F, 11F, 13F, new CubeDeformation(0.03F))
            .texOffs(48, 192).addBox(-12.8F, -6.5F, 4.4F, 16F, 7F, 8F)
            .texOffs(172, 133).addBox(-8.8F, -9.5F, 4.4F, 8F, 13F, 8F)
            .texOffs(338, 107).addBox(-8.8F, -6.5F, 0.4F, 8F, 7F, 16F, new CubeDeformation(0.03F))
            .texOffs(250, 155).addBox(-11.3F, -8.5F, 4.4F, 13F, 11F, 8F, new CubeDeformation(0.03F))
            .texOffs(104, 155).addBox(-11.3F, -6F, 1.9F, 13F, 6F, 13F, new CubeDeformation(0.03F))
            .texOffs(248, 107).addBox(-8.8F, -8.5F, 1.9F, 8F, 11F, 13F, new CubeDeformation(0.06F))
            .texOffs(0, 207).addBox(-1.9F, -5F, 4.4F, 15F, 6F, 8F, new CubeDeformation(0.03F))
            .texOffs(380, 133).addBox(1.6F, -8F, 4.4F, 8F, 12F, 8F)
            .texOffs(94, 133).addBox(1.6F, -5F, 0.9F, 8F, 6F, 15F)
            .texOffs(462, 155).addBox(-0.9F, -7F, 4.4F, 13F, 10F, 8F, new CubeDeformation(0.06F))
            .texOffs(156, 155).addBox(-0.9F, -5F, 1.9F, 13F, 6F, 13F, new CubeDeformation(0.06F))
            .texOffs(428, 107).addBox(1.6F, -7F, 1.9F, 8F, 10F, 13F, new CubeDeformation(0.09F))
            .texOffs(38, 221).addBox(-6F, -3.5F, -11.6F, 12F, 5F, 6F, new CubeDeformation(0.06F))
            .texOffs(446, 174).addBox(-3F, -6F, -11.6F, 6F, 10F, 6F)
            .texOffs(248, 174).addBox(-3F, -3.5F, -14.6F, 6F, 5F, 12F)
            .texOffs(46, 207).addBox(-5F, -5F, -11.6F, 10F, 8F, 6F)
            .texOffs(96, 192).addBox(-5F, -3.5F, -13.6F, 10F, 5F, 10F, new CubeDeformation(0.03F))
            .texOffs(120, 174).addBox(-3F, -5F, -13.6F, 6F, 8F, 10F)
            , PartPose.offset(0F, -4F, 0F));
        fronda.addOrReplaceChild("fronda_d0", CubeListBuilder.create()
            .texOffs(372, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(14.288F, 0.25F, 2.473F, 0.164F, 0F, -1.275F));
        fronda.addOrReplaceChild("fronda_d1", CubeListBuilder.create()
            .texOffs(384, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(17.244F, 3.5F, 2.984F, 0.033F, 0F, -0.195F));
        fronda.addOrReplaceChild("fronda_d2", CubeListBuilder.create()
            .texOffs(396, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(10.683F, 0.25F, 9.805F, 0.705F, 0F, -1.184F));
        fronda.addOrReplaceChild("fronda_d3", CubeListBuilder.create()
            .texOffs(408, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(12.893F, 3.5F, 11.833F, 0.133F, 0F, -0.146F));
        fronda.addOrReplaceChild("fronda_d4", CubeListBuilder.create()
            .texOffs(420, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(3.686F, 0.25F, 14.024F, 1.185F, 0F, -0.703F));
        fronda.addOrReplaceChild("fronda_d5", CubeListBuilder.create()
            .texOffs(432, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(4.449F, 3.5F, 16.925F, 0.191F, 0F, -0.051F));
        fronda.addOrReplaceChild("fronda_d6", CubeListBuilder.create()
            .texOffs(444, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-4.481F, 0.25F, 13.79F, 1.146F, 0F, 0.8F));
        fronda.addOrReplaceChild("fronda_d7", CubeListBuilder.create()
            .texOffs(456, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-5.408F, 3.5F, 16.643F, 0.188F, 0F, 0.062F));
        fronda.addOrReplaceChild("fronda_d8", CubeListBuilder.create()
            .texOffs(468, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-11.225F, 0.25F, 9.179F, 0.651F, 0F, 1.201F));
        fronda.addOrReplaceChild("fronda_d9", CubeListBuilder.create()
            .texOffs(480, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-13.547F, 3.5F, 11.078F, 0.124F, 0F, 0.154F));
        fronda.addOrReplaceChild("fronda_d10", CubeListBuilder.create()
            .texOffs(492, 232).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-14.405F, 0.25F, 1.653F, 0.109F, 0F, 1.278F));
        fronda.addOrReplaceChild("fronda_d11", CubeListBuilder.create()
            .texOffs(0, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-17.386F, 3.5F, 1.995F, 0.022F, 0F, 0.196F));
        fronda.addOrReplaceChild("fronda_d12", CubeListBuilder.create()
            .texOffs(12, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-13.012F, 0.25F, -6.398F, -0.436F, 0F, 1.248F));
        fronda.addOrReplaceChild("fronda_d13", CubeListBuilder.create()
            .texOffs(24, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-15.704F, 3.5F, -7.721F, -0.087F, 0F, 0.178F));
        fronda.addOrReplaceChild("fronda_d14", CubeListBuilder.create()
            .texOffs(36, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-7.488F, 0.25F, -12.417F, -0.962F, 0F, 1.045F));
        fronda.addOrReplaceChild("fronda_d15", CubeListBuilder.create()
            .texOffs(48, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(-9.037F, 3.5F, -14.986F, -0.169F, 0F, 0.103F));
        fronda.addOrReplaceChild("fronda_d16", CubeListBuilder.create()
            .texOffs(60, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(0.414F, 0.25F, -14.494F, -1.278F, 0F, -0.095F));
        fronda.addOrReplaceChild("fronda_d17", CubeListBuilder.create()
            .texOffs(72, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(0.5F, 3.5F, -17.493F, -0.197F, 0F, -0.006F));
        fronda.addOrReplaceChild("fronda_d18", CubeListBuilder.create()
            .texOffs(84, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(8.184F, 0.25F, -11.969F, -0.912F, 0F, -1.082F));
        fronda.addOrReplaceChild("fronda_d19", CubeListBuilder.create()
            .texOffs(96, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(9.878F, 3.5F, -14.446F, -0.163F, 0F, -0.112F));
        fronda.addOrReplaceChild("fronda_d20", CubeListBuilder.create()
            .texOffs(108, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(13.356F, 0.25F, -5.644F, -0.382F, 0F, -1.256F));
        fronda.addOrReplaceChild("fronda_d21", CubeListBuilder.create()
            .texOffs(120, 241).addBox(-2.5F, -3F, -0.5F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(16.12F, 3.5F, -6.812F, -0.076F, 0F, -0.182F));
        PartDefinition hoja = cabeza.addOrReplaceChild("hoja", CubeListBuilder.create()
            .texOffs(298, 241).addBox(-0.5F, -0.5F, -0.5F, 1F, 2F, 1F)
            .texOffs(284, 241).addBox(-1.5F, -2F, -0.5F, 3F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(258, 241).addBox(-3F, -4F, -0.5F, 6F, 2F, 1F)
            .texOffs(204, 241).addBox(-4F, -6F, -0.5F, 8F, 2F, 1F)
            .texOffs(222, 241).addBox(-4F, -8F, -0.5F, 8F, 2F, 1F)
            .texOffs(240, 241).addBox(-4F, -10F, -0.5F, 8F, 2F, 1F)
            .texOffs(272, 241).addBox(-2.5F, -12F, -0.5F, 5F, 2F, 1F)
            .texOffs(292, 241).addBox(-1F, -14F, -0.5F, 2F, 2F, 1F)
            .texOffs(154, 241).addBox(-0.5F, -4F, -1F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(182, 241).addBox(-0.5F, -13F, -1F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, -6F, -15F, 0F, 0F, 0.2F));
        hoja.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offset(-6F, 8F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_d0", CubeListBuilder.create()
            .texOffs(40, 174).addBox(-5F, -4F, -5F, 10F, 8F, 10F)
            , PartPose.offsetAndRotation(-1.7F, 3F, -0.5F, -0.144F, 0F, 0.516F));
        pierna_der.addOrReplaceChild("pierna_der_d1", CubeListBuilder.create()
            .texOffs(284, 174).addBox(-4.5F, -4F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(-3.7F, 9.3F, -1F, 0F, 0F, 0.091F));
        pierna_der.addOrReplaceChild("pierna_der_d2", CubeListBuilder.create()
            .texOffs(344, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(-6.5F, 11.1F, -4.25F, -0.743F, 0F, 0.785F));
        pierna_der.addOrReplaceChild("pierna_der_d3", CubeListBuilder.create()
            .texOffs(360, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(-4F, 11.1F, -5.25F, -1.039F, 0F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_d4", CubeListBuilder.create()
            .texOffs(376, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(-1.5F, 11.1F, -4.25F, -0.743F, 0F, -0.785F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offset(6F, 8F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_d0", CubeListBuilder.create()
            .texOffs(80, 174).addBox(-5F, -4F, -5F, 10F, 8F, 10F)
            , PartPose.offsetAndRotation(1.7F, 3F, -0.5F, -0.144F, 0F, -0.516F));
        pierna_izq.addOrReplaceChild("pierna_izq_d1", CubeListBuilder.create()
            .texOffs(320, 174).addBox(-4.5F, -4F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(3.7F, 9.3F, -1F, 0F, 0F, -0.091F));
        pierna_izq.addOrReplaceChild("pierna_izq_d2", CubeListBuilder.create()
            .texOffs(392, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(1.5F, 11.1F, -4.25F, -0.743F, 0F, 0.785F));
        pierna_izq.addOrReplaceChild("pierna_izq_d3", CubeListBuilder.create()
            .texOffs(408, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(4F, 11.1F, -5.25F, -1.039F, 0F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_d4", CubeListBuilder.create()
            .texOffs(424, 192).addBox(-2F, -5.5F, -2F, 4F, 11F, 4F)
            , PartPose.offsetAndRotation(6.5F, 11.1F, -4.25F, -0.743F, 0F, -0.785F));
        return LayerDefinition.create(malla, 512, 256);
    }

    static LayerDefinition steinriese_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(50, 0).addBox(-7F, -4F, -12F, 14F, 4F, 11F)
            .texOffs(0, 0).addBox(-6F, -4F, -13F, 12F, 4F, 13F, new CubeDeformation(0.03F))
            .texOffs(102, 31).addBox(-7.1F, -2.8F, -13.4F, 5F, 2F, 2F)
            .texOffs(0, 31).addBox(3.4F, -2.6F, -6.5F, 4F, 2F, 6F)
            .texOffs(38, 31).addBox(-7.6F, -3.4F, -5.6F, 4F, 2F, 5F)
            .texOffs(46, 39).addBox(-0.8F, -1.5F, -13.3F, 6F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, 24F, 6.5F, -0.25F, 0F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 17).addBox(-5F, -2.6F, -4.7F, 10F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -4F, -6.5F, -0.13F, 0F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(80, 17).addBox(-6F, -3F, -10F, 12F, 3F, 9F)
            .texOffs(0, 17).addBox(-5F, -3F, -11F, 10F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(14, 39).addBox(2.4F, -2.5F, -11.3F, 4F, 2F, 2F)
            .texOffs(20, 31).addBox(-6.5F, -2.3F, -7.5F, 3F, 2F, 6F)
            .texOffs(0, 39).addBox(-5.1F, -2.4F, -1.5F, 5F, 2F, 2F)
            .texOffs(62, 39).addBox(1F, -4F, -1F, 5F, 1F, 1F)
            .texOffs(56, 31).addBox(5F, -4F, -5F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 0F, 5.5F, -0.2F, 0F, 0F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(26, 39).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(86, 31).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(66, 31).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(3.5F, -3.5F, -2.5F));
        tapa.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, -3.1F, -5.5F, -1.571F, 0F, 0F));
        raiz.addOrReplaceChild("rodante", CubeListBuilder.create()
            .texOffs(36, 39).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(94, 31).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(76, 31).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 22.5F, -5.4F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-7F, -14.5F, -5F, 14F, 4F, 10F)
            .texOffs(0, 0).addBox(-6F, -14.5F, -6F, 12F, 4F, 12F, new CubeDeformation(0.03F))
            .texOffs(24, 93).addBox(-7.1F, -13.3F, -6.4F, 5F, 2F, 2F)
            .texOffs(0, 78).addBox(3.4F, -13.1F, -0.4F, 4F, 2F, 6F)
            .texOffs(74, 78).addBox(-7.6F, -13.9F, 0.5F, 4F, 2F, 5F)
            , PartPose.offset(0F, 13.2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 16).addBox(-5F, -2.6F, -4.7F, 10F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -14.5F, 0F, -0.13F, 0F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(18, 43).addBox(-6F, -3F, -10F, 12F, 3F, 9F)
            .texOffs(0, 16).addBox(-5F, -3F, -11F, 10F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(52, 93).addBox(2.4F, -2.5F, -11.3F, 4F, 2F, 2F)
            .texOffs(20, 78).addBox(-6.5F, -2.3F, -7.5F, 3F, 2F, 6F)
            .texOffs(38, 93).addBox(-5.1F, -2.4F, -1.5F, 5F, 2F, 2F)
            .texOffs(114, 93).addBox(1F, -4F, -1F, 5F, 1F, 1F)
            .texOffs(52, 86).addBox(5F, -4F, -5F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 0F, 5.5F, -0.24F, 0F, -0.1F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(64, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(112, 86).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(3.5F, -3.5F, -2.5F));
        tapa.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, -3.1F, -5.5F, -1.571F, 0F, 0F));
        torso.addOrReplaceChild("tronco", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-3F, 0F, -1.5F, 6F, 10F, 3F)
            .texOffs(48, 0).addBox(-2F, 0F, -2.5F, 4F, 10F, 5F)
            , PartPose.offset(0F, -10.5F, 0F));
        torso.addOrReplaceChild("cadera", CubeListBuilder.create()
            .texOffs(20, 67).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 67).addBox(-2.5F, -3F, -2.5F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            .texOffs(52, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 13.2F, 0F, 0F, 0F, 0.5F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 5.8F, 0F, 0F, 0F, -0.2F));
        pierna_der.addOrReplaceChild("rodilla_der", CubeListBuilder.create()
            .texOffs(74, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(120, 86).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(-1.5F, 5.8F, 0F));
        pierna_der.addOrReplaceChild("muslo_der", CubeListBuilder.create()
            .texOffs(74, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(84, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-1.5F, 2.9F, 0F));
        espinilla_der.addOrReplaceChild("pie_der", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(32, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.1F, 0F, 0F, -1.571F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 13.2F, 0F, 0F, 0F, -0.5F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 5.8F, 0F, 0F, 0F, 0.2F));
        pierna_izq.addOrReplaceChild("rodilla_izq", CubeListBuilder.create()
            .texOffs(84, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(0, 93).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(82, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(1.5F, 5.8F, 0F));
        pierna_izq.addOrReplaceChild("muslo_izq", CubeListBuilder.create()
            .texOffs(26, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(58, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(1.5F, 2.9F, 0F, 0F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("pie_izq", CubeListBuilder.create()
            .texOffs(96, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(106, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 3.1F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-3.5F, -10.5F, 0F, 0F, 0F, -0.3F));
        brazo_der.addOrReplaceChild("hombro_der", CubeListBuilder.create()
            .texOffs(60, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(80, 16).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-5F, 2F, 0F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-8.8F, 4.5F, 0F, -0.16F, 0F, 0.3F));
        antebrazo_der.addOrReplaceChild("canto1_der", CubeListBuilder.create()
            .texOffs(94, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(8, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 1.08F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto2_der", CubeListBuilder.create()
            .texOffs(24, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(0, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(92, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 3.6F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto3_der", CubeListBuilder.create()
            .texOffs(38, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(78, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(42, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.7F, 6.84F, 0F, 0F, 0F, -0.628F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(3.5F, -10.5F, 0F, 0F, 0F, 0.3F));
        brazo_izq.addOrReplaceChild("hombro_izq", CubeListBuilder.create()
            .texOffs(92, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(0, 30).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(5F, 2F, 0F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(8.8F, 4.5F, 0F, -0.16F, 0F, -0.3F));
        antebrazo_izq.addOrReplaceChild("canto1_izq", CubeListBuilder.create()
            .texOffs(104, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(16, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(102, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 1.08F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto2_izq", CubeListBuilder.create()
            .texOffs(38, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(12, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(106, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 3.6F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto3_izq", CubeListBuilder.create()
            .texOffs(56, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(94, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(60, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0.7F, 6.84F, 0F, 0F, 0F, 0.628F));
        return LayerDefinition.create(malla, 128, 128);
    }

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

    static LayerDefinition eichenriese_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 29).addBox(-3.5F, -4F, -3F, 7F, 4F, 6F)
            .texOffs(12, 47).addBox(-2F, -3.7F, -3.9F, 4F, 4F, 1F)
            , PartPose.offset(0F, 20.002F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(28, 17).addBox(-3F, -5F, -3F, 6F, 5F, 6F)
            , PartPose.offset(0F, -4F, -0.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(22, 47).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-5.5F, -3F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(66, 29).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(106, 29).addBox(-1.5F, -1F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(108, 39).addBox(-1.5F, -1F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 20.002F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(38, 47).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(72, 39).addBox(-2F, 1F, -2.95F, 4F, 1F, 5F)
            .texOffs(94, 47).addBox(-1.333F, 1F, -3.95F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(100, 47).addBox(0.333F, 1F, -3.95F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(30, 47).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(5.5F, -3F, 0F, 0F, 0F, -0.12F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(86, 29).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(0, 39).addBox(-1.5F, -1F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(0, 47).addBox(-1.5F, -1F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(2.5F, 20.002F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(46, 47).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(90, 39).addBox(-2F, 1F, -2.95F, 4F, 1F, 5F)
            .texOffs(106, 47).addBox(-1.333F, 1F, -3.95F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(112, 47).addBox(0.333F, 1F, -3.95F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_h0", CubeListBuilder.create()
            .texOffs(118, 47).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(110, 53).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -1.35F, -0.2F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h1", CubeListBuilder.create()
            .texOffs(0, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(118, 53).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.35F, -1.5F, -0F, -0.2F, 1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h2", CubeListBuilder.create()
            .texOffs(10, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(1.35F, -1.5F, -0F, -0.2F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h3", CubeListBuilder.create()
            .texOffs(20, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(8, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 1.35F, -0.2F, 3.142F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h0", CubeListBuilder.create()
            .texOffs(30, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(16, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -1.35F, -0.2F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h1", CubeListBuilder.create()
            .texOffs(40, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(24, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.35F, -1.5F, -0F, -0.2F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h2", CubeListBuilder.create()
            .texOffs(50, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(32, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(1.35F, -1.5F, -0F, -0.2F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h3", CubeListBuilder.create()
            .texOffs(60, 53).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(40, 55).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 1.35F, -0.2F, 3.142F, 0F));
        torso.addOrReplaceChild("torso_h0", CubeListBuilder.create()
            .texOffs(80, 55).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(70, 53).addBox(-2F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(48, 55).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(104, 55).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.507F, -3.5F, -1.989F, -0.5F, 0.9F, 0F));
        torso.addOrReplaceChild("torso_h1", CubeListBuilder.create()
            .texOffs(86, 55).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(80, 53).addBox(-2F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(56, 55).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(108, 55).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(2.507F, -3.5F, -1.989F, -0.5F, -0.9F, 0F));
        torso.addOrReplaceChild("torso_h2", CubeListBuilder.create()
            .texOffs(92, 55).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(90, 53).addBox(-2F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(64, 55).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(112, 55).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.587F, -3.5F, 1.883F, -0.5F, 2.2F, 0F));
        torso.addOrReplaceChild("torso_h3", CubeListBuilder.create()
            .texOffs(98, 55).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(100, 53).addBox(-2F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(72, 55).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(116, 55).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(2.587F, -3.5F, 1.883F, -0.5F, -2.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -1.7F, -4F));
        cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(26, 29).addBox(-7F, -2.5F, -3F, 14F, 3F, 6F)
            .texOffs(40, 0).addBox(-5.5F, -2.5F, -5.5F, 11F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-3F, -2.5F, -7F, 6F, 3F, 14F, new CubeDeformation(0.06F))
            .texOffs(44, 39).addBox(-5F, -4.5F, -2F, 10F, 2F, 4F)
            .texOffs(88, 17).addBox(-4F, -4.5F, -4F, 8F, 2F, 8F, new CubeDeformation(0.03F))
            .texOffs(0, 17).addBox(-2F, -4.5F, -5F, 4F, 2F, 10F, new CubeDeformation(0.06F))
            .texOffs(12, 39).addBox(-5.5F, 0.5F, -2.5F, 11F, 1F, 5F)
            .texOffs(52, 17).addBox(-4.5F, 0.5F, -4.5F, 9F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(84, 0).addBox(-2.5F, 0.5F, -5.5F, 5F, 1F, 11F, new CubeDeformation(0.06F))
            .texOffs(54, 47).addBox(-5F, -3F, -5F, 2F, 1F, 2F)
            .texOffs(62, 47).addBox(2.5F, -3.2F, -4F, 2F, 1F, 2F, new CubeDeformation(0.06F))
            .texOffs(70, 47).addBox(-1F, -5.1F, 0F, 2F, 1F, 2F)
            .texOffs(78, 47).addBox(3F, -3.2F, 3F, 2F, 1F, 2F)
            .texOffs(86, 47).addBox(-5.5F, -3F, 2F, 2F, 1F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, -5F, 0F, -0.1F, 0F, 0.06F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(56, 12).addBox(-2.5F, -4F, -2F, 5F, 4F, 4F)
            .texOffs(86, 0).addBox(-3.5F, -7F, -2.5F, 7F, 4F, 5F)
            .texOffs(24, 0).addBox(-4.5F, -10F, -3F, 9F, 4F, 6F)
            .texOffs(40, 29).addBox(-2F, -7.5F, -4.7F, 4F, 4F, 1F)
            , PartPose.offset(0F, 14.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(94, 21).addBox(-1F, -3.5F, 0F, 2F, 4F, 2F)
            .texOffs(0, 0).addBox(-3F, -9F, -3F, 6F, 6F, 6F)
            .texOffs(36, 21).addBox(-2F, -4F, -3.5F, 4F, 2F, 5F)
            , PartPose.offset(0F, -10F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(110, 0).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-6.25F, -9F, 0F, 0F, 0F, 0.12F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(102, 21).addBox(-1F, -0.5F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(54, 0).addBox(-2F, -1F, -2F, 4F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-2.75F, 14.004F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(106, 12).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            .texOffs(12, 12).addBox(-2.5F, 3F, -3.6F, 5F, 2F, 6F)
            .texOffs(58, 29).addBox(-2.25F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(66, 29).addBox(-0.5F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(74, 29).addBox(1.25F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(0, 12).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(6.25F, -9F, 0F, 0F, 0F, -0.12F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(70, 0).addBox(-2F, -1F, -2F, 4F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(2.75F, 14.004F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 21).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            .texOffs(34, 12).addBox(-2.5F, 3F, -3.6F, 5F, 2F, 6F)
            .texOffs(82, 29).addBox(-2.25F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(90, 29).addBox(-0.5F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(98, 29).addBox(1.25F, 4F, -5.1F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_h0", CubeListBuilder.create()
            .texOffs(90, 50).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(96, 34).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(80, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(24, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -1.8F, -0.2F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h1", CubeListBuilder.create()
            .texOffs(98, 50).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(108, 34).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(88, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(30, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -1.5F, -0F, -0.2F, 1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h2", CubeListBuilder.create()
            .texOffs(106, 50).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(0, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(96, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(36, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(1.8F, -1.5F, -0F, -0.2F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h3", CubeListBuilder.create()
            .texOffs(114, 50).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(12, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(104, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(42, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 1.8F, -0.2F, 3.142F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h0", CubeListBuilder.create()
            .texOffs(0, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(24, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(112, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(48, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -1.8F, -0.2F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h1", CubeListBuilder.create()
            .texOffs(8, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(36, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(120, 44).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(54, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-1.8F, -1.5F, -0F, -0.2F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h2", CubeListBuilder.create()
            .texOffs(16, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(48, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(0, 47).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(60, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(1.8F, -1.5F, -0F, -0.2F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h3", CubeListBuilder.create()
            .texOffs(24, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(60, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(8, 47).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 1F)
            .texOffs(66, 54).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 1.8F, -0.2F, 3.142F, 0F));
        torso.addOrReplaceChild("torso_h0", CubeListBuilder.create()
            .texOffs(16, 47).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(72, 38).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(48, 41).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(32, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-3.4F, -9.7F, -3.4F, -0.05F, 0F, -0.32F));
        torso.addOrReplaceChild("torso_h1", CubeListBuilder.create()
            .texOffs(24, 47).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(84, 38).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(58, 41).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(38, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, -9.7F, -3.4F, -0.05F, 0F, 0.32F));
        torso.addOrReplaceChild("torso_h2", CubeListBuilder.create()
            .texOffs(32, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(96, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(102, 47).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(72, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -2F, -2.2F, -0.42F, 0F, 0F));
        torso.addOrReplaceChild("torso_h3", CubeListBuilder.create()
            .texOffs(40, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(108, 38).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(112, 47).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F, new CubeDeformation(0.06F))
            .texOffs(78, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.2F, -2F, -0F, -0.42F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_h4", CubeListBuilder.create()
            .texOffs(48, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(0, 41).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(0, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F, new CubeDeformation(0.06F))
            .texOffs(84, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.2F, -2F, -0F, -0.42F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h5", CubeListBuilder.create()
            .texOffs(56, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(12, 41).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(10, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(90, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-0F, -2F, 2.2F, -0.42F, 3.142F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -5.5F, -4.8F));
        torso.addOrReplaceChild("torso_h6", CubeListBuilder.create()
            .texOffs(64, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(24, 41).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(20, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(96, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.5F, -9.5F, -0F, -1.15F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_h7", CubeListBuilder.create()
            .texOffs(72, 52).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(36, 41).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(30, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(102, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3.5F, -9.5F, -0F, -1.15F, -1.571F, 0F));
        cabeza.addOrReplaceChild("cabeza_h0", CubeListBuilder.create()
            .texOffs(40, 50).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(12, 34).addBox(-3F, 1F, -0.5F, 6F, 2F, 1F)
            .texOffs(50, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(108, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.439F, -2F, -0.548F, -1F, 1.35F, 0F));
        cabeza.addOrReplaceChild("cabeza_h1", CubeListBuilder.create()
            .texOffs(60, 50).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(26, 34).addBox(-3F, 1F, -0.5F, 6F, 2F, 1F)
            .texOffs(70, 50).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(114, 54).addBox(-1F, 4F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.439F, -2F, -0.548F, -1F, -1.35F, 0F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            , PartPose.offset(0F, -5F, 1F));
        copa.addOrReplaceChild("copa_h0", CubeListBuilder.create()
            .texOffs(68, 41).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(110, 21).addBox(-3F, 2F, -0.5F, 6F, 4F, 1F)
            .texOffs(78, 41).addBox(-2F, 6F, -0.5F, 4F, 2F, 1F)
            .texOffs(44, 47).addBox(-1F, 8F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-0F, 0.5F, 3.4F, -2.75F, 3.142F, 0F));
        copa.addOrReplaceChild("copa_h1", CubeListBuilder.create()
            .texOffs(88, 41).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 29).addBox(-3F, 2F, -0.5F, 6F, 4F, 1F)
            .texOffs(98, 41).addBox(-2F, 6F, -0.5F, 4F, 2F, 1F)
            .texOffs(50, 47).addBox(-1F, 8F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.935F, 0.5F, 1.716F, -2.75F, 2.1F, 0F));
        copa.addOrReplaceChild("copa_h2", CubeListBuilder.create()
            .texOffs(108, 41).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(14, 29).addBox(-3F, 2F, -0.5F, 6F, 4F, 1F)
            .texOffs(118, 41).addBox(-2F, 6F, -0.5F, 4F, 2F, 1F)
            .texOffs(56, 47).addBox(-1F, 8F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.935F, 0.5F, 1.716F, -2.75F, -2.1F, 0F));
        copa.addOrReplaceChild("copa_h3", CubeListBuilder.create()
            .texOffs(0, 44).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(40, 34).addBox(-3F, 2F, -0.5F, 6F, 2F, 1F)
            .texOffs(10, 44).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(62, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.114F, 0.5F, 3.713F, -2.5F, 2.6F, 0F));
        copa.addOrReplaceChild("copa_h4", CubeListBuilder.create()
            .texOffs(20, 44).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(54, 34).addBox(-3F, 2F, -0.5F, 6F, 2F, 1F)
            .texOffs(30, 44).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(68, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.114F, 0.5F, 3.713F, -2.5F, -2.6F, 0F));
        copa.addOrReplaceChild("copa_h5", CubeListBuilder.create()
            .texOffs(40, 44).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(68, 34).addBox(-3F, 2F, -0.5F, 6F, 2F, 1F)
            .texOffs(50, 44).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(74, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.098F, 0.5F, 0.32F, -2.5F, 1.6F, 0F));
        copa.addOrReplaceChild("copa_h6", CubeListBuilder.create()
            .texOffs(60, 44).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(82, 34).addBox(-3F, 2F, -0.5F, 6F, 2F, 1F)
            .texOffs(70, 44).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(80, 47).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(4.098F, 0.5F, 0.32F, -2.5F, -1.6F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(50, 29).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.2F, -4F, -0.5F, 0.25F, 0F, -0.3F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(54, 29).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.2F, -4F, -0.5F, 0.25F, 0F, 0.3F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h0", CubeListBuilder.create()
            .texOffs(120, 54).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(80, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(78, 56).addBox(-0.5F, 2F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -1.2F, -0.6F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h1", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(88, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(82, 56).addBox(-0.5F, 2F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.2F, 0F, -0F, -0.6F, 1.571F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h2", CubeListBuilder.create()
            .texOffs(6, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(96, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(86, 56).addBox(-0.5F, 2F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(1.2F, 0F, -0F, -0.6F, -1.571F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h3", CubeListBuilder.create()
            .texOffs(12, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(104, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(90, 56).addBox(-0.5F, 2F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 1.2F, -0.6F, 3.142F, 0F));
        PartDefinition cepo = antebrazo_der.addOrReplaceChild("cepo", CubeListBuilder.create()
            .texOffs(28, 29).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 3F, 0F, -1.1F, 0F, 0F));
        PartDefinition cepo_a = cepo.addOrReplaceChild("cepo_a", CubeListBuilder.create()
            .texOffs(74, 12).addBox(-3.5F, 0F, -1F, 7F, 7F, 1F)
            .texOffs(54, 21).addBox(-2.5F, 0.5F, -0.4F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -0.5F, -0.5F, 0F, 0F));
        cepo_a.addOrReplaceChild("cepo_a_d0", CubeListBuilder.create()
            .texOffs(106, 29).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-2.7F, 8F, -0.3F, 0.5F, 0F, 0F));
        cepo_a.addOrReplaceChild("cepo_a_d1", CubeListBuilder.create()
            .texOffs(110, 29).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.9F, 8F, -0.3F, 0.5F, 0F, 0F));
        cepo_a.addOrReplaceChild("cepo_a_d2", CubeListBuilder.create()
            .texOffs(114, 29).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.9F, 8F, -0.3F, 0.5F, 0F, 0F));
        cepo_a.addOrReplaceChild("cepo_a_d3", CubeListBuilder.create()
            .texOffs(118, 29).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(2.7F, 8F, -0.3F, 0.5F, 0F, 0F));
        PartDefinition cepo_b = cepo.addOrReplaceChild("cepo_b", CubeListBuilder.create()
            .texOffs(90, 12).addBox(-3.5F, 0F, 0F, 7F, 7F, 1F)
            .texOffs(66, 21).addBox(-2.5F, 0.5F, -0.6F, 5F, 6F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 0.5F, 0.5F, 0F, 0F));
        cepo_b.addOrReplaceChild("cepo_b_d0", CubeListBuilder.create()
            .texOffs(122, 29).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-2.7F, 8F, 0.3F, -0.5F, 0F, 0F));
        cepo_b.addOrReplaceChild("cepo_b_d1", CubeListBuilder.create()
            .texOffs(0, 34).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.9F, 8F, 0.3F, -0.5F, 0F, 0F));
        cepo_b.addOrReplaceChild("cepo_b_d2", CubeListBuilder.create()
            .texOffs(4, 34).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.9F, 8F, 0.3F, -0.5F, 0F, 0F));
        cepo_b.addOrReplaceChild("cepo_b_d3", CubeListBuilder.create()
            .texOffs(8, 34).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(2.7F, 8F, 0.3F, -0.5F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h0", CubeListBuilder.create()
            .texOffs(18, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(112, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(24, 56).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            .texOffs(94, 56).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.4F, -0.35F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h1", CubeListBuilder.create()
            .texOffs(30, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(120, 52).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(36, 56).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            .texOffs(98, 56).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.4F, 1F, -0F, -0.35F, 1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h2", CubeListBuilder.create()
            .texOffs(42, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(0, 54).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(48, 56).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            .texOffs(102, 56).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(1.4F, 1F, -0F, -0.35F, -1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h3", CubeListBuilder.create()
            .texOffs(54, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(8, 54).addBox(-1.5F, 1F, -0.5F, 3F, 1F, 1F)
            .texOffs(60, 56).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            .texOffs(106, 56).addBox(-0.5F, 3F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 1.4F, -0.35F, 3.142F, 0F));
        PartDefinition latigo_0 = antebrazo_izq.addOrReplaceChild("latigo_0", CubeListBuilder.create()
            .texOffs(12, 21).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, -0.5F, 0F, 0.1F, 0F, -0.15F));
        PartDefinition latigo_1 = latigo_0.addOrReplaceChild("latigo_1", CubeListBuilder.create()
            .texOffs(24, 21).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, -0.5F, 0F, -0.2F));
        latigo_1.addOrReplaceChild("latigo_1_h0", CubeListBuilder.create()
            .texOffs(16, 54).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(90, 47).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(66, 56).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, -1.5F, -0.9F, 0F, 0F));
        PartDefinition latigo_2 = latigo_1.addOrReplaceChild("latigo_2", CubeListBuilder.create()
            .texOffs(78, 21).addBox(-1F, -0.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, -0.9F, 0F, 0.1F));
        PartDefinition latigo_3 = latigo_2.addOrReplaceChild("latigo_3", CubeListBuilder.create()
            .texOffs(86, 21).addBox(-1F, -0.5F, -1F, 2F, 5F, 2F)
            .texOffs(86, 47).addBox(-0.5F, 3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, -0.9F, 0F, 0.3F));
        latigo_3.addOrReplaceChild("latigo_3_h0", CubeListBuilder.create()
            .texOffs(72, 56).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(80, 50).addBox(-2F, 1F, -0.5F, 4F, 1F, 1F)
            .texOffs(110, 56).addBox(-0.5F, 2F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, -1F, -0.9F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(62, 16).addBox(-5F, -5F, -3.5F, 10F, 6F, 7F)
            .texOffs(0, 16).addBox(-7F, -10F, -4F, 14F, 6F, 8F)
            .texOffs(0, 0).addBox(-9F, -14F, -4.5F, 18F, 7F, 9F)
            .texOffs(20, 54).addBox(-2.5F, -10.2F, -7.1F, 5F, 5F, 1F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(96, 16).addBox(-4F, -7F, -3.5F, 8F, 6F, 7F)
            .texOffs(78, 43).addBox(-2.5F, -2.5F, -4.5F, 5F, 3F, 7F)
            , PartPose.offset(0F, -14F, -2.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(38, 30).addBox(-2.5F, -1F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(-12F, -13F, 0F, 0F, 0F, 0.12F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(20, 30).addBox(-3F, -0.5F, -1.5F, 6F, 10F, 3F)
            .texOffs(72, 0).addBox(-2.5F, -0.5F, -2.5F, 5F, 10F, 5F, new CubeDeformation(0.03F))
            .texOffs(54, 0).addBox(-1.5F, -0.5F, -3F, 3F, 10F, 6F, new CubeDeformation(0.06F))
            .texOffs(32, 54).addBox(-1.5F, 9.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(78, 30).addBox(-3F, -1F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(-5.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(102, 43).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(18, 43).addBox(-3.5F, 2F, -4.9F, 7F, 2F, 8F)
            .texOffs(0, 81).addBox(-3.25F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(8, 81).addBox(-0.5F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(16, 81).addBox(2.25F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(58, 30).addBox(-2.5F, -1F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(12F, -13F, 0F, 0F, 0F, -0.12F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-3F, -0.5F, -1.5F, 6F, 8F, 3F)
            .texOffs(0, 30).addBox(-2.5F, -0.5F, -2.5F, 5F, 8F, 5F, new CubeDeformation(0.03F))
            .texOffs(44, 16).addBox(-1.5F, -0.5F, -3F, 3F, 8F, 6F, new CubeDeformation(0.06F))
            .texOffs(44, 54).addBox(-1.5F, 7.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(102, 30).addBox(-3F, -1F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(5.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 54).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(48, 43).addBox(-3.5F, 2F, -4.9F, 7F, 2F, 8F)
            .texOffs(24, 81).addBox(-3.25F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(32, 81).addBox(-0.5F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(40, 81).addBox(2.25F, 3F, -6.4F, 1F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_h0", CubeListBuilder.create()
            .texOffs(60, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(6, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(16, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(68, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -2.7F, -0.24F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h1", CubeListBuilder.create()
            .texOffs(70, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(22, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(28, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(74, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.7F, -1.5F, -0F, -0.24F, 1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h2", CubeListBuilder.create()
            .texOffs(80, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(38, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(40, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(80, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.7F, -1.5F, -0F, -0.24F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h3", CubeListBuilder.create()
            .texOffs(90, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(54, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(52, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(86, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 2.7F, -0.24F, 3.142F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h0", CubeListBuilder.create()
            .texOffs(20, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(64, 116).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(92, 122).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -3F, -0.192F, 0F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h1", CubeListBuilder.create()
            .texOffs(28, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(76, 116).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(98, 122).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3F, 0.5F, -0F, -0.192F, 1.571F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h2", CubeListBuilder.create()
            .texOffs(36, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(88, 116).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(104, 122).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3F, 0.5F, -0F, -0.192F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h0", CubeListBuilder.create()
            .texOffs(100, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(70, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(100, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(110, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -2.7F, -0.24F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h1", CubeListBuilder.create()
            .texOffs(110, 118).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(86, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(112, 116).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(116, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.7F, -1.5F, -0F, -0.24F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h2", CubeListBuilder.create()
            .texOffs(0, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(102, 113).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(0, 118).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(122, 122).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.7F, -1.5F, -0F, -0.24F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h3", CubeListBuilder.create()
            .texOffs(10, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 116).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(12, 118).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(0, 124).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 2.7F, -0.24F, 3.142F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h0", CubeListBuilder.create()
            .texOffs(44, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(24, 118).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(6, 124).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -3F, -0.192F, 0F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h1", CubeListBuilder.create()
            .texOffs(52, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(36, 118).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(12, 124).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3F, 0.5F, -0F, -0.192F, 1.571F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h2", CubeListBuilder.create()
            .texOffs(60, 122).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(48, 118).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(18, 124).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3F, 0.5F, -0F, -0.192F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h0", CubeListBuilder.create()
            .texOffs(56, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(16, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-7.2F, -4F, -3.836F, -0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h1", CubeListBuilder.create()
            .texOffs(66, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(48, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-7.2F, -4F, 4.7F, 0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h2", CubeListBuilder.create()
            .texOffs(76, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(22, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-3.6F, -4F, -4.268F, -0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h3", CubeListBuilder.create()
            .texOffs(86, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(54, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-3.6F, -4F, 4.7F, 0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h4", CubeListBuilder.create()
            .texOffs(96, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(28, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -4F, -4.7F, -0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h5", CubeListBuilder.create()
            .texOffs(106, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(60, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -4F, 4.7F, 0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h6", CubeListBuilder.create()
            .texOffs(116, 54).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(34, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(3.6F, -4F, -4.268F, -0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h7", CubeListBuilder.create()
            .texOffs(0, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(66, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(3.6F, -4F, 4.7F, 0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h8", CubeListBuilder.create()
            .texOffs(10, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(40, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(7.2F, -4F, -3.836F, -0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h9", CubeListBuilder.create()
            .texOffs(20, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(72, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(7.2F, -4F, 4.7F, 0.4F, 0F, 0F));
        torso.addOrReplaceChild("torso_h10", CubeListBuilder.create()
            .texOffs(30, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(46, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-9F, -8F, -3.62F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h11", CubeListBuilder.create()
            .texOffs(40, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(78, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-9F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h12", CubeListBuilder.create()
            .texOffs(50, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(52, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-5.4F, -8F, -4.052F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h13", CubeListBuilder.create()
            .texOffs(60, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(84, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-5.4F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h14", CubeListBuilder.create()
            .texOffs(70, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(58, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -8F, -4.484F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h15", CubeListBuilder.create()
            .texOffs(80, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(90, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h16", CubeListBuilder.create()
            .texOffs(90, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(64, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.8F, -8F, -4.484F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h17", CubeListBuilder.create()
            .texOffs(100, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(96, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(1.8F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h18", CubeListBuilder.create()
            .texOffs(110, 63).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(70, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(5.4F, -8F, -4.052F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h19", CubeListBuilder.create()
            .texOffs(0, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(102, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(5.4F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h20", CubeListBuilder.create()
            .texOffs(10, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(76, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(9F, -8F, -3.62F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h21", CubeListBuilder.create()
            .texOffs(20, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(108, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(9F, -8F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h22", CubeListBuilder.create()
            .texOffs(30, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(82, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-7.2F, -12F, -3.836F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h23", CubeListBuilder.create()
            .texOffs(40, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(114, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-7.2F, -12F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h24", CubeListBuilder.create()
            .texOffs(50, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(88, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-3.6F, -12F, -4.268F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h25", CubeListBuilder.create()
            .texOffs(60, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(120, 81).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-3.6F, -12F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h26", CubeListBuilder.create()
            .texOffs(70, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(94, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(3.6F, -12F, -4.268F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h27", CubeListBuilder.create()
            .texOffs(80, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(0, 85).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(3.6F, -12F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h28", CubeListBuilder.create()
            .texOffs(90, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(100, 104).addBox(-1F, 4F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(7.2F, -12F, -3.836F, -0.3F, 0F, 0F));
        torso.addOrReplaceChild("torso_h29", CubeListBuilder.create()
            .texOffs(100, 68).addBox(-2F, 0F, -0.5F, 4F, 4F, 1F)
            .texOffs(6, 85).addBox(-1F, 4F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(7.2F, -12F, 4.7F, 0.3F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.7F, -7.2F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            , PartPose.offset(0F, -7F, 1F));
        copa.addOrReplaceChild("copa_h0", CubeListBuilder.create()
            .texOffs(20, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(80, 73).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(12, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(24, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.1F, 1F, -4.137F, -2.7F, 0.524F, 0F));
        copa.addOrReplaceChild("copa_h1", CubeListBuilder.create()
            .texOffs(30, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(94, 73).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(22, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(30, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.2F, 1F, -0.5F, -2.7F, 1.571F, 0F));
        copa.addOrReplaceChild("copa_h2", CubeListBuilder.create()
            .texOffs(40, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(108, 73).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(32, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(36, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.1F, 1F, 3.137F, -2.7F, 2.618F, 0F));
        copa.addOrReplaceChild("copa_h3", CubeListBuilder.create()
            .texOffs(50, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(42, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(42, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.1F, 1F, 3.137F, -2.7F, 3.665F, 0F));
        copa.addOrReplaceChild("copa_h4", CubeListBuilder.create()
            .texOffs(60, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(14, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(52, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(48, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(4.2F, 1F, -0.5F, -2.7F, 4.712F, 0F));
        copa.addOrReplaceChild("copa_h5", CubeListBuilder.create()
            .texOffs(70, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(28, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(62, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(54, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.1F, 1F, -4.137F, -2.7F, 5.76F, 0F));
        copa.addOrReplaceChild("copa_h6", CubeListBuilder.create()
            .texOffs(110, 101).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(12, 85).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(72, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(106, 104).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.242F, 1F, -2.316F, -2.95F, 0.6F, 0F));
        copa.addOrReplaceChild("copa_h7", CubeListBuilder.create()
            .texOffs(118, 101).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(24, 85).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(82, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(112, 104).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.816F, 1F, 0.742F, -2.95F, 2.171F, 0F));
        copa.addOrReplaceChild("copa_h8", CubeListBuilder.create()
            .texOffs(0, 104).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(36, 85).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(92, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(118, 104).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.242F, 1F, 1.316F, -2.95F, 3.742F, 0F));
        copa.addOrReplaceChild("copa_h9", CubeListBuilder.create()
            .texOffs(8, 104).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(48, 85).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(102, 89).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 107).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.816F, 1F, -1.742F, -2.95F, 5.312F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h0", CubeListBuilder.create()
            .texOffs(112, 89).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(110, 68).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(60, 85).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(6, 107).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1F, 0F, -0F, -1.2F, 1.571F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h1", CubeListBuilder.create()
            .texOffs(0, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 73).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(72, 85).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(12, 107).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.54F, 0F, -0.841F, -1.2F, 0.571F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h2", CubeListBuilder.create()
            .texOffs(10, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(16, 73).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(84, 85).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(18, 107).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.54F, 0F, 0.841F, -1.2F, 2.571F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h3", CubeListBuilder.create()
            .texOffs(80, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(42, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(20, 92).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(60, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-1F, -1.5F, -0F, -1.75F, 1.571F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h4", CubeListBuilder.create()
            .texOffs(90, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(56, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(30, 92).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(66, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-0.54F, -1.5F, -0.841F, -1.75F, 0.571F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_h5", CubeListBuilder.create()
            .texOffs(100, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(70, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(40, 92).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(72, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-0.54F, -1.5F, 0.841F, -1.75F, 2.571F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h0", CubeListBuilder.create()
            .texOffs(50, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(24, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -2.6F, -0.5F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h1", CubeListBuilder.create()
            .texOffs(60, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(30, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.252F, -1F, -1.3F, -0.5F, 1.047F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h2", CubeListBuilder.create()
            .texOffs(70, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(36, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.252F, -1F, 1.3F, -0.5F, 2.094F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h3", CubeListBuilder.create()
            .texOffs(80, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(42, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, 2.6F, -0.5F, 3.142F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h4", CubeListBuilder.create()
            .texOffs(90, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(48, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.252F, -1F, 1.3F, -0.5F, 4.189F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h5", CubeListBuilder.create()
            .texOffs(100, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(54, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.252F, -1F, -1.3F, -0.5F, 5.236F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h6", CubeListBuilder.create()
            .texOffs(110, 92).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(60, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.292F, 2F, -2.256F, -0.5F, 0.52F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h7", CubeListBuilder.create()
            .texOffs(0, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(66, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.6F, 2F, -0.009F, -0.5F, 1.567F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h8", CubeListBuilder.create()
            .texOffs(10, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(72, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.308F, 2F, 2.247F, -0.5F, 2.614F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h9", CubeListBuilder.create()
            .texOffs(20, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(78, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.292F, 2F, 2.256F, -0.5F, 3.662F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h10", CubeListBuilder.create()
            .texOffs(30, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(84, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.6F, 2F, 0.009F, -0.5F, 4.709F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h11", CubeListBuilder.create()
            .texOffs(40, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(90, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.308F, 2F, -2.247F, -0.5F, 5.756F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h12", CubeListBuilder.create()
            .texOffs(50, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(96, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 5F, -2.3F, -0.5F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h13", CubeListBuilder.create()
            .texOffs(60, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(102, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.992F, 5F, -1.15F, -0.5F, 1.047F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h14", CubeListBuilder.create()
            .texOffs(70, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(108, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.992F, 5F, 1.15F, -0.5F, 2.094F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h15", CubeListBuilder.create()
            .texOffs(80, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(114, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 5F, 2.3F, -0.5F, 3.142F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h16", CubeListBuilder.create()
            .texOffs(90, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(120, 107).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.992F, 5F, 1.15F, -0.5F, 4.189F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h17", CubeListBuilder.create()
            .texOffs(100, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.992F, 5F, -1.15F, -0.5F, 5.236F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h0", CubeListBuilder.create()
            .texOffs(110, 95).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(32, 73).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(96, 85).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(6, 110).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1F, 0F, -0F, -1.2F, -1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h1", CubeListBuilder.create()
            .texOffs(0, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(48, 73).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(108, 85).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(12, 110).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0.54F, 0F, -0.841F, -1.2F, -0.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h2", CubeListBuilder.create()
            .texOffs(10, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(64, 73).addBox(-3.5F, 2F, -0.5F, 7F, 3F, 1F)
            .texOffs(0, 89).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(18, 110).addBox(-1F, 7F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0.54F, 0F, 0.841F, -1.2F, -2.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h3", CubeListBuilder.create()
            .texOffs(110, 120).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(84, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(20, 98).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(78, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(1F, -1.5F, -0F, -1.75F, -1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h4", CubeListBuilder.create()
            .texOffs(0, 122).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(98, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(30, 98).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(84, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0.54F, -1.5F, -0.841F, -1.75F, -0.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h5", CubeListBuilder.create()
            .texOffs(10, 122).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(112, 77).addBox(-3F, 1F, -0.5F, 6F, 3F, 1F)
            .texOffs(40, 98).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(90, 124).addBox(-1F, 6F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0.54F, -1.5F, 0.841F, -1.75F, -2.571F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h0", CubeListBuilder.create()
            .texOffs(50, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(24, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -2.6F, -0.5F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h1", CubeListBuilder.create()
            .texOffs(60, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(30, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.252F, -1F, -1.3F, -0.5F, 1.047F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h2", CubeListBuilder.create()
            .texOffs(70, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(36, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.252F, -1F, 1.3F, -0.5F, 2.094F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h3", CubeListBuilder.create()
            .texOffs(80, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(42, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, 2.6F, -0.5F, 3.142F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h4", CubeListBuilder.create()
            .texOffs(90, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(48, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.252F, -1F, 1.3F, -0.5F, 4.189F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h5", CubeListBuilder.create()
            .texOffs(100, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(54, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.252F, -1F, -1.3F, -0.5F, 5.236F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h6", CubeListBuilder.create()
            .texOffs(110, 98).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(60, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.292F, 1.4F, -2.256F, -0.5F, 0.52F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h7", CubeListBuilder.create()
            .texOffs(0, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(66, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.6F, 1.4F, -0.009F, -0.5F, 1.567F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h8", CubeListBuilder.create()
            .texOffs(10, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(72, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.308F, 1.4F, 2.247F, -0.5F, 2.614F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h9", CubeListBuilder.create()
            .texOffs(20, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(78, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.292F, 1.4F, 2.256F, -0.5F, 3.662F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h10", CubeListBuilder.create()
            .texOffs(30, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(84, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(2.6F, 1.4F, 0.009F, -0.5F, 4.709F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h11", CubeListBuilder.create()
            .texOffs(40, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(90, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.308F, 1.4F, -2.247F, -0.5F, 5.756F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h12", CubeListBuilder.create()
            .texOffs(50, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(96, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 3.8F, -2.3F, -0.5F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h13", CubeListBuilder.create()
            .texOffs(60, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(102, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.992F, 3.8F, -1.15F, -0.5F, 1.047F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h14", CubeListBuilder.create()
            .texOffs(70, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(108, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.992F, 3.8F, 1.15F, -0.5F, 2.094F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h15", CubeListBuilder.create()
            .texOffs(80, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(114, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 3.8F, 2.3F, -0.5F, 3.142F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h16", CubeListBuilder.create()
            .texOffs(90, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(120, 110).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.992F, 3.8F, 1.15F, -0.5F, 4.189F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h17", CubeListBuilder.create()
            .texOffs(100, 101).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 113).addBox(-1F, 2F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(1.992F, 3.8F, -1.15F, -0.5F, 5.236F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 58).addBox(-10F, -15F, -4.5F, 20F, 11F, 9F)
            .texOffs(150, 0).addBox(-8F, -15F, -8F, 16F, 11F, 16F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-4.5F, -15F, -10F, 9F, 11F, 20F, new CubeDeformation(0.06F))
            .texOffs(104, 94).addBox(-7F, -5F, -3F, 14F, 6F, 6F)
            .texOffs(192, 58).addBox(-5.5F, -5F, -5.5F, 11F, 6F, 11F, new CubeDeformation(0.03F))
            .texOffs(58, 58).addBox(-3F, -5F, -7F, 6F, 6F, 14F, new CubeDeformation(0.06F))
            .texOffs(10, 119).addBox(-8F, -15.6F, -3.5F, 16F, 1F, 7F)
            .texOffs(68, 78).addBox(-6.5F, -15.6F, -6.5F, 13F, 1F, 13F, new CubeDeformation(0.03F))
            .texOffs(146, 58).addBox(-3.5F, -15.6F, -8F, 7F, 1F, 16F, new CubeDeformation(0.06F))
            .texOffs(188, 119).addBox(-2.5F, -9.25F, -12F, 5F, 5F, 2F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(212, 94).addBox(-5.5F, -7F, -2.5F, 11F, 7F, 5F)
            .texOffs(0, 78).addBox(-4.5F, -7F, -4.5F, 9F, 7F, 9F, new CubeDeformation(0.03F))
            .texOffs(98, 58).addBox(-2.5F, -7F, -5.5F, 5F, 7F, 11F, new CubeDeformation(0.03F))
            .texOffs(36, 78).addBox(-4F, -6F, -5.2F, 8F, 7F, 8F)
            .texOffs(72, 128).addBox(-4.5F, -7.5F, -2F, 9F, 1F, 4F)
            .texOffs(56, 119).addBox(-3.5F, -7.5F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(144, 107).addBox(-2F, -7.5F, -4.5F, 4F, 1F, 9F, new CubeDeformation(0.06F))
            .texOffs(170, 107).addBox(-3F, 0F, -5F, 6F, 3F, 7F)
            , PartPose.offset(0F, -15F, -5.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 94).addBox(-3F, 2F, -3F, 6F, 7F, 6F)
            , PartPose.offsetAndRotation(-13F, -14F, 0F, 0F, 0F, 0.12F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(192, 78).addBox(-3.5F, 0F, -3.5F, 7F, 7F, 7F)
            .texOffs(120, 78).addBox(-4.5F, 5F, -5F, 9F, 5F, 9F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 107).addBox(-3.5F, -1F, -3.5F, 7F, 5F, 7F)
            , PartPose.offsetAndRotation(-6.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(196, 107).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            .texOffs(144, 94).addBox(-4F, 1F, -5.55F, 8F, 3F, 9F)
            .texOffs(230, 119).addBox(-4.25F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(242, 119).addBox(-1F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 128).addBox(2.25F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(24, 94).addBox(-3F, 2F, -3F, 6F, 7F, 6F)
            , PartPose.offsetAndRotation(13F, -14F, 0F, 0F, 0F, -0.12F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(220, 78).addBox(-3.5F, 0F, -3.5F, 7F, 7F, 7F)
            .texOffs(156, 78).addBox(-4.5F, 5F, -5F, 9F, 5F, 9F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(28, 107).addBox(-3.5F, -1F, -3.5F, 7F, 5F, 7F)
            , PartPose.offsetAndRotation(6.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(220, 107).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            .texOffs(178, 94).addBox(-4F, 1F, -5.55F, 8F, 3F, 9F)
            .texOffs(12, 128).addBox(-4.25F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(24, 128).addBox(-1F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(36, 128).addBox(2.25F, 2F, -7.55F, 2F, 2F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_h0", CubeListBuilder.create()
            .texOffs(154, 145).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(0, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(166, 145).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(170, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -3.15F, -0.24F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h1", CubeListBuilder.create()
            .texOffs(178, 145).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(18, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(190, 145).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(178, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.15F, -1.5F, -0F, -0.24F, 1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h2", CubeListBuilder.create()
            .texOffs(202, 145).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(36, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(214, 145).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(186, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(3.15F, -1.5F, -0F, -0.24F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h3", CubeListBuilder.create()
            .texOffs(226, 145).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(54, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(238, 145).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(194, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 3.15F, -0.24F, 3.142F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h0", CubeListBuilder.create()
            .texOffs(202, 149).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(240, 141).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(32, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -3.5F, -0.192F, 0F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h1", CubeListBuilder.create()
            .texOffs(210, 149).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(0, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(38, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.5F, 0.5F, -0F, -0.192F, 1.571F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h2", CubeListBuilder.create()
            .texOffs(218, 149).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(14, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(44, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3.5F, 0.5F, -0F, -0.192F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h0", CubeListBuilder.create()
            .texOffs(0, 147).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(72, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(12, 147).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(226, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -3.15F, -0.24F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h1", CubeListBuilder.create()
            .texOffs(24, 147).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(90, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(36, 147).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(234, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.15F, -1.5F, -0F, -0.24F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h2", CubeListBuilder.create()
            .texOffs(48, 147).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(108, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(60, 147).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(242, 149).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(3.15F, -1.5F, -0F, -0.24F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h3", CubeListBuilder.create()
            .texOffs(72, 147).addBox(-2.5F, 0F, -0.5F, 5F, 1F, 1F)
            .texOffs(126, 141).addBox(-4F, 1F, -0.5F, 8F, 1F, 1F)
            .texOffs(84, 147).addBox(-2.5F, 2F, -0.5F, 5F, 1F, 1F)
            .texOffs(0, 151).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 3.15F, -0.24F, 3.142F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h0", CubeListBuilder.create()
            .texOffs(8, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(28, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(50, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -3.5F, -0.192F, 0F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h1", CubeListBuilder.create()
            .texOffs(16, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(42, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(56, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3.5F, 0.5F, -0F, -0.192F, 1.571F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h2", CubeListBuilder.create()
            .texOffs(24, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(56, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(62, 153).addBox(-1F, 2F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3.5F, 0.5F, -0F, -0.192F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h0", CubeListBuilder.create()
            .texOffs(112, 138).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(90, 134).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(96, 147).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(108, 134).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(16, 138).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(202, 138).addBox(-1.5F, 9F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-4F, -13F, -10.2F, -0.04F, 0F, -0.3F));
        torso.addOrReplaceChild("torso_h1", CubeListBuilder.create()
            .texOffs(122, 138).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(126, 134).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(108, 147).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(144, 134).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(28, 138).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(210, 138).addBox(-1.5F, 9F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(4F, -13F, -10.2F, -0.04F, 0F, 0.3F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(130, 58).addBox(-1F, -8F, -1F, 2F, 16F, 2F)
            , PartPose.offsetAndRotation(0F, -7.5F, -9.6F, 0F, 0F, 0.8F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(138, 58).addBox(-1F, -8F, -1F, 2F, 16F, 2F)
            , PartPose.offsetAndRotation(0F, -7.5F, -9.6F, 0F, 0F, -0.8F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.75F, -12.1F));
        torso.addOrReplaceChild("torso_h2", CubeListBuilder.create()
            .texOffs(120, 147).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(144, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(130, 147).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(162, 134).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(140, 147).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(32, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -3F, -6.6F, -0.45F, 0F, 0F));
        torso.addOrReplaceChild("torso_h3", CubeListBuilder.create()
            .texOffs(150, 147).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(160, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(160, 147).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(178, 134).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(170, 147).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(40, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-5.716F, -3F, -3.3F, -0.45F, 1.047F, 0F));
        torso.addOrReplaceChild("torso_h4", CubeListBuilder.create()
            .texOffs(180, 147).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(176, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(190, 147).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(194, 134).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(200, 147).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(48, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-5.716F, -3F, 3.3F, -0.45F, 2.094F, 0F));
        torso.addOrReplaceChild("torso_h5", CubeListBuilder.create()
            .texOffs(210, 147).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(192, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(220, 147).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(210, 134).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(230, 147).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(56, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-0F, -3F, 6.6F, -0.45F, 3.142F, 0F));
        torso.addOrReplaceChild("torso_h6", CubeListBuilder.create()
            .texOffs(240, 147).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(208, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(0, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(226, 134).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(10, 149).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(64, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(5.716F, -3F, 3.3F, -0.45F, 4.189F, 0F));
        torso.addOrReplaceChild("torso_h7", CubeListBuilder.create()
            .texOffs(20, 149).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(224, 141).addBox(-3.5F, 1F, -0.5F, 7F, 1F, 1F)
            .texOffs(30, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 138).addBox(-3.5F, 3F, -0.5F, 7F, 2F, 1F)
            .texOffs(40, 149).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(72, 151).addBox(-1.5F, 6F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(5.716F, -3F, -3.3F, -0.45F, 5.236F, 0F));
        torso.addOrReplaceChild("torso_h8", CubeListBuilder.create()
            .texOffs(132, 138).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(10, 134).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(40, 138).addBox(-2.5F, 4F, -0.5F, 5F, 2F, 1F)
            .texOffs(30, 134).addBox(-4.5F, 6F, -0.5F, 9F, 2F, 1F)
            .texOffs(52, 138).addBox(-2.5F, 8F, -0.5F, 5F, 2F, 1F)
            .texOffs(142, 138).addBox(-2F, 10F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.5F, -14F, 8.6F, 0.14F, 0F, 0.09F));
        torso.addOrReplaceChild("torso_h9", CubeListBuilder.create()
            .texOffs(152, 138).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(50, 134).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(64, 138).addBox(-2.5F, 4F, -0.5F, 5F, 2F, 1F)
            .texOffs(70, 134).addBox(-4.5F, 6F, -0.5F, 9F, 2F, 1F)
            .texOffs(76, 138).addBox(-2.5F, 8F, -0.5F, 5F, 2F, 1F)
            .texOffs(162, 138).addBox(-2F, 10F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(4.5F, -14F, 8.6F, 0.14F, 0F, -0.09F));
        torso.addOrReplaceChild("torso_h10", CubeListBuilder.create()
            .texOffs(172, 138).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(186, 128).addBox(-4.5F, 2F, -0.5F, 9F, 3F, 1F, new CubeDeformation(0.09F))
            .texOffs(88, 138).addBox(-2.5F, 5F, -0.5F, 5F, 2F, 1F)
            .texOffs(206, 128).addBox(-4.5F, 7F, -0.5F, 9F, 3F, 1F)
            .texOffs(100, 138).addBox(-2.5F, 10F, -0.5F, 5F, 2F, 1F)
            .texOffs(0, 134).addBox(-2F, 12F, -0.5F, 4F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -15F, 9.4F, 0.14F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(226, 128).addBox(-2.5F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(-2.6F, -5.5F, -6F, 0F, 0F, -0.28F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(240, 128).addBox(-2.5F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(2.6F, -5.5F, -6F, 0F, 0F, 0.28F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(182, 128).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offset(1F, -7F, 1F));
        copa.addOrReplaceChild("copa_h0", CubeListBuilder.create()
            .texOffs(68, 153).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(182, 138).addBox(-2F, 1F, -0.5F, 4F, 2F, 1F)
            .texOffs(80, 151).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            .texOffs(152, 153).addBox(-0.5F, 4F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, -2.1F, 1.2F, 0F));
        copa.addOrReplaceChild("copa_h1", CubeListBuilder.create()
            .texOffs(74, 153).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(192, 138).addBox(-2F, 1F, -0.5F, 4F, 2F, 1F)
            .texOffs(88, 151).addBox(-1.5F, 3F, -0.5F, 3F, 1F, 1F)
            .texOffs(156, 153).addBox(-0.5F, 4F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, -2.1F, -1.6F, 0F));
        PartDefinition canon_der = torso.addOrReplaceChild("canon_der", CubeListBuilder.create()
            .texOffs(108, 31).addBox(-5F, -3F, -14F, 10F, 4F, 19F)
            .texOffs(0, 31).addBox(-4F, -5F, -14F, 8F, 8F, 19F, new CubeDeformation(0.03F))
            .texOffs(58, 0).addBox(-2F, -6F, -14F, 4F, 10F, 19F, new CubeDeformation(0.06F))
            .texOffs(98, 128).addBox(-4F, -3F, -14.6F, 8F, 4F, 1F)
            .texOffs(202, 119).addBox(-3F, -4F, -14.6F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            .texOffs(244, 107).addBox(-2F, -5F, -14.6F, 4F, 8F, 1F, new CubeDeformation(0.06F))
            .texOffs(48, 128).addBox(-2.5F, -3.5F, -15.5F, 5F, 5F, 1F)
            .texOffs(84, 119).addBox(-5.5F, -3.5F, -10F, 11F, 5F, 2F)
            .texOffs(56, 107).addBox(-4.5F, -5.5F, -10F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(48, 94).addBox(-2.5F, -6.5F, -10F, 5F, 11F, 2F, new CubeDeformation(0.03F))
            .texOffs(110, 119).addBox(-5.5F, -3.5F, 0F, 11F, 5F, 2F)
            .texOffs(78, 107).addBox(-4.5F, -5.5F, 0F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 94).addBox(-2.5F, -6.5F, 0F, 5F, 11F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-10.5F, -17F, 3F, 0.06F, 0.04F, 0F));
        canon_der.addOrReplaceChild("canon_der_h0", CubeListBuilder.create()
            .texOffs(96, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(70, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(50, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(84, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(104, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(80, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-0.932F, -5F, 0.638F, -1.9F, 1.2F, 0F));
        canon_der.addOrReplaceChild("canon_der_h1", CubeListBuilder.create()
            .texOffs(112, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(98, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(60, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F, new CubeDeformation(0.09F))
            .texOffs(112, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(120, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(86, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -5F, 2F, -1.9F, 3.142F, 0F));
        PartDefinition canon_izq = torso.addOrReplaceChild("canon_izq", CubeListBuilder.create()
            .texOffs(166, 31).addBox(-5F, -3F, -14F, 10F, 4F, 19F)
            .texOffs(54, 31).addBox(-4F, -5F, -14F, 8F, 8F, 19F, new CubeDeformation(0.03F))
            .texOffs(104, 0).addBox(-2F, -6F, -14F, 4F, 10F, 19F, new CubeDeformation(0.06F))
            .texOffs(116, 128).addBox(-4F, -3F, -14.6F, 8F, 4F, 1F)
            .texOffs(216, 119).addBox(-3F, -4F, -14.6F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            .texOffs(0, 119).addBox(-2F, -5F, -14.6F, 4F, 8F, 1F, new CubeDeformation(0.06F))
            .texOffs(60, 128).addBox(-2.5F, -3.5F, -15.5F, 5F, 5F, 1F)
            .texOffs(136, 119).addBox(-5.5F, -3.5F, -10F, 11F, 5F, 2F)
            .texOffs(100, 107).addBox(-4.5F, -5.5F, -10F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(76, 94).addBox(-2.5F, -6.5F, -10F, 5F, 11F, 2F, new CubeDeformation(0.03F))
            .texOffs(162, 119).addBox(-5.5F, -3.5F, 0F, 11F, 5F, 2F)
            .texOffs(122, 107).addBox(-4.5F, -5.5F, 0F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(90, 94).addBox(-2.5F, -6.5F, 0F, 5F, 11F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(10.5F, -17F, 3F, 0.06F, -0.04F, 0F));
        canon_izq.addOrReplaceChild("canon_izq_h0", CubeListBuilder.create()
            .texOffs(128, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(126, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(70, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(140, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(136, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(92, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0.932F, -5F, 0.638F, -1.9F, -1.2F, 0F));
        canon_izq.addOrReplaceChild("canon_izq_h1", CubeListBuilder.create()
            .texOffs(144, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(154, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(80, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F, new CubeDeformation(0.09F))
            .texOffs(168, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(152, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(98, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -5F, 2F, -1.9F, 3.142F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h0", CubeListBuilder.create()
            .texOffs(160, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(182, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(90, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(196, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(168, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(104, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -3F, -0.4F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h1", CubeListBuilder.create()
            .texOffs(176, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(210, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(100, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(224, 143).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(184, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(110, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3F, -1F, -0F, -0.4F, 1.571F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h2", CubeListBuilder.create()
            .texOffs(192, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(238, 143).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(110, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(200, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(116, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3F, -1F, -0F, -0.4F, -1.571F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h3", CubeListBuilder.create()
            .texOffs(208, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(14, 145).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(120, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(28, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(216, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(122, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, 3F, -0.4F, 3.142F, 0F));
        PartDefinition antebrazo_der_g0 = antebrazo_der.addOrReplaceChild("antebrazo_der_g0", CubeListBuilder.create()
            .texOffs(134, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-3F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_der_g0.addOrReplaceChild("antebrazo_der_g0_d0", CubeListBuilder.create()
            .texOffs(218, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        PartDefinition antebrazo_der_g1 = antebrazo_der.addOrReplaceChild("antebrazo_der_g1", CubeListBuilder.create()
            .texOffs(142, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_der_g1.addOrReplaceChild("antebrazo_der_g1_d0", CubeListBuilder.create()
            .texOffs(222, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        PartDefinition antebrazo_der_g2 = antebrazo_der.addOrReplaceChild("antebrazo_der_g2", CubeListBuilder.create()
            .texOffs(150, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(3F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_der_g2.addOrReplaceChild("antebrazo_der_g2_d0", CubeListBuilder.create()
            .texOffs(226, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h0", CubeListBuilder.create()
            .texOffs(224, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(42, 145).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(130, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(56, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(232, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(128, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -3F, -0.4F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h1", CubeListBuilder.create()
            .texOffs(240, 151).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(70, 145).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(140, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(84, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(248, 151).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(134, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-3F, -1F, -0F, -0.4F, 1.571F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h2", CubeListBuilder.create()
            .texOffs(0, 153).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(98, 145).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(150, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(112, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(8, 153).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(140, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(3F, -1F, -0F, -0.4F, -1.571F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h3", CubeListBuilder.create()
            .texOffs(16, 153).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(126, 145).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(160, 149).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(140, 145).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(24, 153).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(146, 153).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, 3F, -0.4F, 3.142F, 0F));
        PartDefinition antebrazo_izq_g0 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_g0", CubeListBuilder.create()
            .texOffs(158, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-3F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_izq_g0.addOrReplaceChild("antebrazo_izq_g0_d0", CubeListBuilder.create()
            .texOffs(230, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        PartDefinition antebrazo_izq_g1 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_g1", CubeListBuilder.create()
            .texOffs(166, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_izq_g1.addOrReplaceChild("antebrazo_izq_g1_d0", CubeListBuilder.create()
            .texOffs(234, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        PartDefinition antebrazo_izq_g2 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_g2", CubeListBuilder.create()
            .texOffs(174, 128).addBox(-1F, -0.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(3F, 9F, -4F, -0.2F, 0F, 0F));
        antebrazo_izq_g2.addOrReplaceChild("antebrazo_izq_g2_d0", CubeListBuilder.create()
            .texOffs(238, 138).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.07F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition eichenriese_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(56, 28).addBox(-7F, -7F, -6F, 14F, 8F, 12F)
            .texOffs(90, 0).addBox(-10F, -13F, -7.5F, 20F, 8F, 15F)
            .texOffs(0, 0).addBox(-14F, -20F, -7.5F, 28F, 11F, 17F, new CubeDeformation(0.03F))
            .texOffs(56, 83).addBox(-3F, -8.6F, -9.5F, 6F, 6F, 2F)
            , PartPose.offset(0F, 9.006F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(156, 28).addBox(-5.5F, -6F, -5F, 11F, 10F, 10F)
            .texOffs(40, 94).addBox(-1F, -1F, -7.2F, 2F, 4F, 2F)
            , PartPose.offset(0F, -20F, -8F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(52, 50).addBox(-4F, 1F, -4F, 8F, 10F, 8F)
            , PartPose.offsetAndRotation(-18.5F, -19F, 0F, 0F, 0F, 0.12F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(0, 83).addBox(-3F, -1F, -3F, 6F, 5F, 6F)
            .texOffs(198, 28).addBox(-4.5F, 3F, -4.5F, 9F, 11F, 9F)
            .texOffs(108, 28).addBox(-6F, 4.5F, -6F, 12F, 8F, 12F)
            .texOffs(0, 50).addBox(-6.5F, 6F, -6.5F, 13F, 5F, 13F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(116, 50).addBox(-4.5F, -1F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(-8F, 9.006F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(188, 50).addBox(-4F, -0.5F, -4F, 8F, 8F, 8F)
            .texOffs(50, 68).addBox(-5F, 3.5F, -6.85F, 10F, 4F, 11F, new CubeDeformation(0.03F))
            .texOffs(72, 83).addBox(-5.75F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(88, 83).addBox(-1.5F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(104, 83).addBox(2.75F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(84, 50).addBox(-4F, 1F, -4F, 8F, 10F, 8F)
            , PartPose.offsetAndRotation(18.5F, -19F, 0F, 0F, 0F, -0.12F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(158, 68).addBox(-3.5F, -1F, -3.5F, 7F, 7F, 7F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(152, 50).addBox(-4.5F, -1F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(8F, 9.006F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(220, 50).addBox(-4F, -0.5F, -4F, 8F, 8F, 8F)
            .texOffs(92, 68).addBox(-5F, 3.5F, -6.85F, 10F, 4F, 11F, new CubeDeformation(0.03F))
            .texOffs(120, 83).addBox(-5.75F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(136, 83).addBox(-1.5F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(152, 83).addBox(2.75F, 4.5F, -9.35F, 3F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_h0", CubeListBuilder.create()
            .texOffs(64, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(172, 105).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(36, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(160, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -4.05F, -0.26F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h1", CubeListBuilder.create()
            .texOffs(78, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(194, 105).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(52, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(168, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.05F, -1.5F, -0F, -0.26F, 1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h2", CubeListBuilder.create()
            .texOffs(92, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(216, 105).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(68, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(176, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(4.05F, -1.5F, -0F, -0.26F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_h3", CubeListBuilder.create()
            .texOffs(106, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(0, 109).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(84, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(184, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, 4.05F, -0.26F, 3.142F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h0", CubeListBuilder.create()
            .texOffs(12, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(100, 118).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(176, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(110, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -4.5F, -0.208F, 0F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h1", CubeListBuilder.create()
            .texOffs(22, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(116, 118).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(188, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(118, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.5F, 0.5F, -0F, -0.208F, 1.571F, 0F));
        pierna_der.addOrReplaceChild("pierna_der_h2", CubeListBuilder.create()
            .texOffs(32, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(132, 118).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(200, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(126, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(4.5F, 0.5F, -0F, -0.208F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h0", CubeListBuilder.create()
            .texOffs(120, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(22, 109).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(148, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(192, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -4.05F, -0.26F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h1", CubeListBuilder.create()
            .texOffs(134, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(44, 109).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(164, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(200, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.05F, -1.5F, -0F, -0.26F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h2", CubeListBuilder.create()
            .texOffs(148, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(66, 109).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(180, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(208, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(4.05F, -1.5F, -0F, -0.26F, -1.571F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_h3", CubeListBuilder.create()
            .texOffs(162, 124).addBox(-3F, 0F, -0.5F, 6F, 2F, 1F)
            .texOffs(88, 109).addBox(-5F, 2F, -0.5F, 10F, 2F, 1F)
            .texOffs(196, 118).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(216, 130).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-0F, -1.5F, 4.05F, -0.26F, 3.142F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h0", CubeListBuilder.create()
            .texOffs(42, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(212, 118).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(212, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(134, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0.5F, -4.5F, -0.208F, 0F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h1", CubeListBuilder.create()
            .texOffs(52, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(228, 118).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(224, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(142, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.5F, 0.5F, -0F, -0.208F, 1.571F, 0F));
        pierna_izq.addOrReplaceChild("pierna_izq_h2", CubeListBuilder.create()
            .texOffs(62, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(236, 124).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(150, 144).addBox(-1.5F, 5F, -0.5F, 3F, 1F, 1F)
            , PartPose.offsetAndRotation(4.5F, 0.5F, -0F, -0.208F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h0", CubeListBuilder.create()
            .texOffs(36, 105).addBox(-3F, 0F, -1F, 6F, 2F, 2F)
            .texOffs(26, 100).addBox(-5F, 2F, -1F, 10F, 3F, 2F)
            .texOffs(180, 112).addBox(-3.5F, 5F, -1F, 7F, 1F, 2F)
            .texOffs(132, 94).addBox(-5.5F, 6F, -1F, 11F, 3F, 2F)
            .texOffs(16, 121).addBox(-3F, 9F, -1F, 6F, 1F, 2F)
            .texOffs(184, 100).addBox(-2F, 10F, -1F, 4F, 3F, 2F)
            , PartPose.offsetAndRotation(-9.5F, -18F, -9F, -0.05F, 0F, -0.12F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(74, 100).addBox(-3F, -1F, -1.5F, 6F, 2F, 3F)
            , PartPose.offsetAndRotation(-4F, -7F, -6.5F, 0F, 0F, -0.35F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(110, 100).addBox(-2.5F, -1F, -1.5F, 5F, 2F, 3F)
            , PartPose.offsetAndRotation(-4.5F, -4.4F, -6.5F, 0F, 0F, -0.35F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(142, 100).addBox(-2F, -1F, -1.5F, 4F, 2F, 3F)
            , PartPose.offsetAndRotation(-5F, -1.8F, -6.5F, 0F, 0F, -0.35F));
        torso.addOrReplaceChild("torso_h1", CubeListBuilder.create()
            .texOffs(52, 105).addBox(-3F, 0F, -1F, 6F, 2F, 2F)
            .texOffs(50, 100).addBox(-5F, 2F, -1F, 10F, 3F, 2F)
            .texOffs(198, 112).addBox(-3.5F, 5F, -1F, 7F, 1F, 2F)
            .texOffs(158, 94).addBox(-5.5F, 6F, -1F, 11F, 3F, 2F)
            .texOffs(32, 121).addBox(-3F, 9F, -1F, 6F, 1F, 2F)
            .texOffs(196, 100).addBox(-2F, 10F, -1F, 4F, 3F, 2F)
            , PartPose.offsetAndRotation(9.5F, -18F, -9F, -0.05F, 0F, 0.12F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(92, 100).addBox(-3F, -1F, -1.5F, 6F, 2F, 3F)
            , PartPose.offsetAndRotation(4F, -7F, -6.5F, 0F, 0F, 0.35F));
        torso.addOrReplaceChild("torso_d4", CubeListBuilder.create()
            .texOffs(126, 100).addBox(-2.5F, -1F, -1.5F, 5F, 2F, 3F)
            , PartPose.offsetAndRotation(4.5F, -4.4F, -6.5F, 0F, 0F, 0.35F));
        torso.addOrReplaceChild("torso_d5", CubeListBuilder.create()
            .texOffs(156, 100).addBox(-2F, -1F, -1.5F, 4F, 2F, 3F)
            , PartPose.offsetAndRotation(5F, -1.8F, -6.5F, 0F, 0F, 0.35F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -5.6F, -9.6F));
        torso.addOrReplaceChild("torso_h2", CubeListBuilder.create()
            .texOffs(156, 127).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(110, 109).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(188, 136).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(130, 109).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(0, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(166, 127).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -3F, -6.5F, -0.42F, 0F, 0F));
        torso.addOrReplaceChild("torso_h3", CubeListBuilder.create()
            .texOffs(176, 127).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(150, 109).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(200, 136).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(170, 109).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(12, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(186, 127).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.596F, -3F, -4.596F, -0.42F, 0.785F, 0F));
        torso.addOrReplaceChild("torso_h4", CubeListBuilder.create()
            .texOffs(196, 127).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(190, 109).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(212, 136).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(210, 109).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(24, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(206, 127).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-6.5F, -3F, -0F, -0.42F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_h5", CubeListBuilder.create()
            .texOffs(216, 127).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(230, 109).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(224, 136).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(0, 112).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(36, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(226, 127).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.596F, -3F, 4.596F, -0.42F, 2.356F, 0F));
        torso.addOrReplaceChild("torso_h6", CubeListBuilder.create()
            .texOffs(236, 127).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(20, 112).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(236, 136).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(40, 112).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(48, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(246, 127).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-0F, -3F, 6.5F, -0.42F, 3.142F, 0F));
        torso.addOrReplaceChild("torso_h7", CubeListBuilder.create()
            .texOffs(0, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(60, 112).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(0, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(80, 112).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(60, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(10, 130).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(4.596F, -3F, 4.596F, -0.42F, 3.927F, 0F));
        torso.addOrReplaceChild("torso_h8", CubeListBuilder.create()
            .texOffs(20, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(100, 112).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(12, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(120, 112).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(72, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(30, 130).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(6.5F, -3F, 0F, -0.42F, 4.712F, 0F));
        torso.addOrReplaceChild("torso_h9", CubeListBuilder.create()
            .texOffs(40, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(140, 112).addBox(-4.5F, 2F, -0.5F, 9F, 2F, 1F)
            .texOffs(24, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(160, 112).addBox(-4.5F, 5F, -0.5F, 9F, 2F, 1F)
            .texOffs(84, 127).addBox(-2.5F, 7F, -0.5F, 5F, 2F, 1F)
            .texOffs(50, 130).addBox(-2F, 9F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(4.596F, -3F, -4.596F, -0.42F, 5.498F, 0F));
        torso.addOrReplaceChild("torso_d6", CubeListBuilder.create()
            .texOffs(160, 0).addBox(-6.5F, -3.5F, -7.5F, 13F, 7F, 15F)
            , PartPose.offsetAndRotation(-14.56F, -20.5F, 1F, 0F, 0F, -0.22F));
        torso.addOrReplaceChild("torso_h10", CubeListBuilder.create()
            .texOffs(60, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(216, 112).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(36, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(234, 112).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(72, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(224, 130).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-19.56F, -20F, 1F, -1.45F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_h11", CubeListBuilder.create()
            .texOffs(70, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(0, 115).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(48, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(18, 115).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(82, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(232, 130).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-17.781F, -20F, -2.824F, -1.45F, 0.7F, 0F));
        torso.addOrReplaceChild("torso_h12", CubeListBuilder.create()
            .texOffs(80, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(36, 115).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(60, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(54, 115).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(92, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(240, 130).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-17.937F, -20F, 4.687F, -1.45F, 2.4F, 0F));
        torso.addOrReplaceChild("torso_h13", CubeListBuilder.create()
            .texOffs(102, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(48, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(112, 140).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(64, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(122, 140).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(248, 130).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-17.56F, -22.5F, 1F, -2F, 1.571F, 0F));
        torso.addOrReplaceChild("torso_h14", CubeListBuilder.create()
            .texOffs(132, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(80, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(142, 140).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(96, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(152, 140).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 133).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-15.998F, -22.5F, -1.633F, -2F, 0.5F, 0F));
        torso.addOrReplaceChild("torso_h15", CubeListBuilder.create()
            .texOffs(162, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(112, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(172, 140).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(128, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(182, 140).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(8, 133).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-16.107F, -22.5F, 3.571F, -2F, 2.6F, 0F));
        torso.addOrReplaceChild("torso_d7", CubeListBuilder.create()
            .texOffs(0, 28).addBox(-6.5F, -3.5F, -7.5F, 13F, 7F, 15F)
            , PartPose.offsetAndRotation(14.56F, -20.5F, 1F, 0F, 0F, 0.22F));
        torso.addOrReplaceChild("torso_h16", CubeListBuilder.create()
            .texOffs(90, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(72, 115).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(72, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(90, 115).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(192, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(16, 133).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(19.56F, -20F, 1F, -1.45F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h17", CubeListBuilder.create()
            .texOffs(100, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(108, 115).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(84, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(126, 115).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(202, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(24, 133).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(17.781F, -20F, -2.824F, -1.45F, -0.7F, 0F));
        torso.addOrReplaceChild("torso_h18", CubeListBuilder.create()
            .texOffs(110, 130).addBox(-2F, 0F, -0.5F, 4F, 2F, 1F)
            .texOffs(144, 115).addBox(-4F, 2F, -0.5F, 8F, 2F, 1F)
            .texOffs(96, 138).addBox(-2.5F, 4F, -0.5F, 5F, 1F, 1F)
            .texOffs(162, 115).addBox(-4F, 5F, -0.5F, 8F, 2F, 1F)
            .texOffs(212, 140).addBox(-2F, 7F, -0.5F, 4F, 1F, 1F)
            .texOffs(32, 133).addBox(-1.5F, 8F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(17.937F, -20F, 4.687F, -1.45F, -2.4F, 0F));
        torso.addOrReplaceChild("torso_h19", CubeListBuilder.create()
            .texOffs(222, 140).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(144, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(232, 140).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(160, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(242, 140).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(40, 133).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(17.56F, -22.5F, 1F, -2F, -1.571F, 0F));
        torso.addOrReplaceChild("torso_h20", CubeListBuilder.create()
            .texOffs(0, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(176, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(10, 142).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(192, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(20, 142).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(48, 133).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(15.998F, -22.5F, -1.633F, -2F, -0.5F, 0F));
        torso.addOrReplaceChild("torso_h21", CubeListBuilder.create()
            .texOffs(30, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(208, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(40, 142).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(224, 121).addBox(-3.5F, 4F, -0.5F, 7F, 2F, 1F)
            .texOffs(50, 142).addBox(-2F, 6F, -0.5F, 4F, 1F, 1F)
            .texOffs(56, 133).addBox(-1.5F, 7F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(16.107F, -22.5F, 3.571F, -2F, -2.6F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(116, 105).addBox(-2.5F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(-2.9F, -2.8F, -6F, 0F, 0F, -0.3F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(130, 105).addBox(-2.5F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(2.9F, -2.8F, -6F, 0F, 0F, 0.3F));
        PartDefinition barba = cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            , PartPose.offset(0F, 1F, -4.5F));
        barba.addOrReplaceChild("barba_h0", CubeListBuilder.create()
            .texOffs(158, 144).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(108, 138).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(60, 142).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(72, 146).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-4F, 0F, -0.9F, -0.18F, 0F, -0.2F));
        barba.addOrReplaceChild("barba_h1", CubeListBuilder.create()
            .texOffs(166, 144).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(120, 138).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(70, 142).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(78, 146).addBox(-1F, 3F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(4F, -0.3F, -0.9F, -0.18F, 0F, 0.2F));
        barba.addOrReplaceChild("barba_h2", CubeListBuilder.create()
            .texOffs(174, 144).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(96, 127).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(120, 130).addBox(-2F, 3F, -0.5F, 4F, 2F, 1F)
            .texOffs(84, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2F, -0.6F, -1.4F, -0.18F, 0F, -0.1F));
        barba.addOrReplaceChild("barba_h3", CubeListBuilder.create()
            .texOffs(182, 144).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(108, 127).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(130, 130).addBox(-2F, 3F, -0.5F, 4F, 2F, 1F)
            .texOffs(90, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2F, -0.9F, -1.4F, -0.18F, 0F, 0.1F));
        barba.addOrReplaceChild("barba_h4", CubeListBuilder.create()
            .texOffs(64, 133).addBox(-1.5F, 0F, -0.5F, 3F, 2F, 1F)
            .texOffs(120, 127).addBox(-2.5F, 2F, -0.5F, 5F, 2F, 1F)
            .texOffs(140, 130).addBox(-2F, 4F, -0.5F, 4F, 2F, 1F)
            .texOffs(144, 133).addBox(-1F, 6F, -0.5F, 2F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1.2F, -1.9F, -0.18F, 0F, 0F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 68).addBox(-6.5F, -1.5F, -6F, 13F, 3F, 12F)
            , PartPose.offset(0F, -6F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(204, 83).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-2.392F, -1F, -4.502F, 0.198F, 0F, -0.096F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(24, 83).addBox(-1F, -9F, -1F, 2F, 9F, 2F)
            , PartPose.offsetAndRotation(-5.364F, -1F, -1.107F, 0.049F, 0F, -0.215F));
        copa.addOrReplaceChild("copa_d2", CubeListBuilder.create()
            .texOffs(212, 83).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-4.296F, -1F, 3.122F, -0.137F, 0F, -0.172F));
        copa.addOrReplaceChild("copa_d3", CubeListBuilder.create()
            .texOffs(32, 83).addBox(-1F, -9F, -1F, 2F, 9F, 2F)
            , PartPose.offsetAndRotation(0.007F, -1F, 5F, -0.22F, 0F, 0F));
        copa.addOrReplaceChild("copa_d4", CubeListBuilder.create()
            .texOffs(220, 83).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(4.304F, -1F, 3.113F, -0.137F, 0F, 0.172F));
        copa.addOrReplaceChild("copa_d5", CubeListBuilder.create()
            .texOffs(40, 83).addBox(-1F, -9F, -1F, 2F, 9F, 2F)
            , PartPose.offsetAndRotation(5.361F, -1F, -1.118F, 0.049F, 0F, 0.214F));
        copa.addOrReplaceChild("copa_d6", CubeListBuilder.create()
            .texOffs(228, 83).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(2.38F, -1F, -4.507F, 0.198F, 0F, 0.095F));
        copa.addOrReplaceChild("copa_h0", CubeListBuilder.create()
            .texOffs(96, 146).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(132, 138).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(190, 144).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(144, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(198, 144).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(102, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.7F, 0F, -3.73F, -2.2F, 0.9F, 0F));
        copa.addOrReplaceChild("copa_h1", CubeListBuilder.create()
            .texOffs(108, 146).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(156, 138).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(206, 144).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(168, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(214, 144).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(114, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(4.7F, 0F, -3.73F, -2.2F, -0.9F, 0F));
        copa.addOrReplaceChild("copa_h2", CubeListBuilder.create()
            .texOffs(120, 146).addBox(-1F, 0F, -0.5F, 2F, 1F, 1F)
            .texOffs(180, 138).addBox(-2.5F, 1F, -0.5F, 5F, 1F, 1F)
            .texOffs(222, 144).addBox(-1.5F, 2F, -0.5F, 3F, 1F, 1F)
            .texOffs(192, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(230, 144).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(126, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-4.053F, 0F, 4.424F, -2.2F, 2.4F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h0", CubeListBuilder.create()
            .texOffs(80, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(180, 115).addBox(-4F, 1F, -0.5F, 8F, 2F, 1F)
            .texOffs(204, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(150, 133).addBox(-4F, 4F, -0.5F, 8F, 1F, 1F)
            .texOffs(90, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(72, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.034F, 0F, -3.344F, -0.55F, 0.3F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h1", CubeListBuilder.create()
            .texOffs(100, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(198, 115).addBox(-4F, 1F, -0.5F, 8F, 2F, 1F)
            .texOffs(216, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(168, 133).addBox(-4F, 4F, -0.5F, 8F, 1F, 1F)
            .texOffs(110, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(80, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-3.5F, 0F, -0.05F, -0.55F, 1.557F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h2", CubeListBuilder.create()
            .texOffs(120, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(216, 115).addBox(-4F, 1F, -0.5F, 8F, 2F, 1F)
            .texOffs(228, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(186, 133).addBox(-4F, 4F, -0.5F, 8F, 1F, 1F)
            .texOffs(130, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(88, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.129F, 0F, 3.313F, -0.55F, 2.813F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h3", CubeListBuilder.create()
            .texOffs(140, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(234, 115).addBox(-4F, 1F, -0.5F, 8F, 2F, 1F)
            .texOffs(240, 138).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(204, 133).addBox(-4F, 4F, -0.5F, 8F, 1F, 1F)
            .texOffs(150, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(96, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(2.802F, 0F, 2.097F, -0.55F, 4.07F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_h4", CubeListBuilder.create()
            .texOffs(160, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 118).addBox(-4F, 1F, -0.5F, 8F, 2F, 1F)
            .texOffs(0, 140).addBox(-2.5F, 3F, -0.5F, 5F, 1F, 1F)
            .texOffs(222, 133).addBox(-4F, 4F, -0.5F, 8F, 1F, 1F)
            .texOffs(170, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(104, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(2.86F, 0F, -2.017F, -0.55F, 5.327F, 0F));
        PartDefinition antebrazo_der_g0 = antebrazo_der.addOrReplaceChild("antebrazo_der_g0", CubeListBuilder.create()
            .texOffs(168, 83).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(-4F, 12.5F, -4.5F, -0.25F, 0F, 0F));
        antebrazo_der_g0.addOrReplaceChild("antebrazo_der_g0_d0", CubeListBuilder.create()
            .texOffs(48, 94).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0.15F, 0F, 0F));
        PartDefinition antebrazo_der_g1 = antebrazo_der.addOrReplaceChild("antebrazo_der_g1", CubeListBuilder.create()
            .texOffs(180, 83).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 12.5F, -4.5F, -0.25F, 0F, 0F));
        antebrazo_der_g1.addOrReplaceChild("antebrazo_der_g1_d0", CubeListBuilder.create()
            .texOffs(56, 94).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0.15F, 0F, 0F));
        PartDefinition antebrazo_der_g2 = antebrazo_der.addOrReplaceChild("antebrazo_der_g2", CubeListBuilder.create()
            .texOffs(192, 83).addBox(-1.5F, -0.5F, -1.5F, 3F, 5F, 3F)
            , PartPose.offsetAndRotation(4F, 12.5F, -4.5F, -0.25F, 0F, 0F));
        antebrazo_der_g2.addOrReplaceChild("antebrazo_der_g2_d0", CubeListBuilder.create()
            .texOffs(64, 94).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0.15F, 0F, 0F));
        PartDefinition pulgar = antebrazo_der.addOrReplaceChild("pulgar", CubeListBuilder.create()
            , PartPose.offset(5F, 9F, 2F));
        PartDefinition pulgar_g0 = pulgar.addOrReplaceChild("pulgar_g0", CubeListBuilder.create()
            .texOffs(236, 83).addBox(-1.5F, -0.5F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 3F, 1F, 0.2F, 0F, 0F));
        pulgar_g0.addOrReplaceChild("pulgar_g0_d0", CubeListBuilder.create()
            .texOffs(232, 100).addBox(-1F, 0F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 3F, 0F, -0.57F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h0", CubeListBuilder.create()
            .texOffs(180, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(240, 121).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(190, 142).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(240, 133).addBox(-3.5F, 4F, -0.5F, 7F, 1F, 1F)
            .texOffs(200, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(112, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, -3.8F, -0.35F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h1", CubeListBuilder.create()
            .texOffs(210, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 124).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(220, 142).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(0, 136).addBox(-3.5F, 4F, -0.5F, 7F, 1F, 1F)
            .texOffs(230, 142).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(120, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(-3.8F, 4F, -0F, -0.35F, 1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h2", CubeListBuilder.create()
            .texOffs(240, 142).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(16, 124).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(0, 144).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(16, 136).addBox(-3.5F, 4F, -0.5F, 7F, 1F, 1F)
            .texOffs(10, 144).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(128, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(3.8F, 4F, -0F, -0.35F, -1.571F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_h3", CubeListBuilder.create()
            .texOffs(20, 144).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(32, 124).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(30, 144).addBox(-2F, 3F, -0.5F, 4F, 1F, 1F)
            .texOffs(32, 136).addBox(-3.5F, 4F, -0.5F, 7F, 1F, 1F)
            .texOffs(40, 144).addBox(-2F, 5F, -0.5F, 4F, 1F, 1F)
            .texOffs(136, 133).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, 3.8F, -0.35F, 3.142F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h0", CubeListBuilder.create()
            .texOffs(238, 144).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(48, 136).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(50, 144).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(62, 136).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(246, 144).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(132, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, -0.7F, 0F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h1", CubeListBuilder.create()
            .texOffs(0, 146).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(76, 136).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(60, 144).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(90, 136).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(8, 146).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(138, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-2.853F, 1F, -0.927F, -0.7F, 1.257F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h2", CubeListBuilder.create()
            .texOffs(16, 146).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(104, 136).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(70, 144).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(118, 136).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(24, 146).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(144, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(-1.763F, 1F, 2.427F, -0.7F, 2.513F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h3", CubeListBuilder.create()
            .texOffs(32, 146).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(132, 136).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(80, 144).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(146, 136).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(40, 146).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(150, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(1.763F, 1F, 2.427F, -0.7F, 3.77F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_h4", CubeListBuilder.create()
            .texOffs(48, 146).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(160, 136).addBox(-3F, 1F, -0.5F, 6F, 1F, 1F)
            .texOffs(90, 144).addBox(-2F, 2F, -0.5F, 4F, 1F, 1F)
            .texOffs(174, 136).addBox(-3F, 3F, -0.5F, 6F, 1F, 1F)
            .texOffs(56, 146).addBox(-1.5F, 4F, -0.5F, 3F, 1F, 1F)
            .texOffs(156, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(2.853F, 1F, -0.927F, -0.7F, 5.027F, 0F));
        PartDefinition latigo_0 = antebrazo_izq.addOrReplaceChild("latigo_0", CubeListBuilder.create()
            .texOffs(134, 68).addBox(-3F, -0.5F, -3F, 6F, 9F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.35F, 0F, -0.2F));
        PartDefinition latigo_1 = latigo_0.addOrReplaceChild("latigo_1", CubeListBuilder.create()
            .texOffs(186, 68).addBox(-2.5F, -0.5F, -2.5F, 5F, 9F, 5F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.6F, 0F, -0.35F));
        latigo_1.addOrReplaceChild("latigo_1_h0", CubeListBuilder.create()
            .texOffs(100, 144).addBox(-2F, 0F, -0.5F, 4F, 1F, 1F)
            .texOffs(48, 124).addBox(-3.5F, 1F, -0.5F, 7F, 2F, 1F)
            .texOffs(132, 127).addBox(-2.5F, 3F, -0.5F, 5F, 2F, 1F)
            .texOffs(162, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, -2.5F, -0.9F, 0F, 0F));
        PartDefinition latigo_2 = latigo_1.addOrReplaceChild("latigo_2", CubeListBuilder.create()
            .texOffs(206, 68).addBox(-2F, -0.5F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.75F, 0F, 0.1F));
        PartDefinition latigo_3 = latigo_2.addOrReplaceChild("latigo_3", CubeListBuilder.create()
            .texOffs(222, 68).addBox(-1.5F, -0.5F, -1.5F, 3F, 9F, 3F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.8F, 0F, 0.5F));
        latigo_3.addOrReplaceChild("latigo_3_h0", CubeListBuilder.create()
            .texOffs(64, 146).addBox(-1.5F, 0F, -0.5F, 3F, 1F, 1F)
            .texOffs(144, 127).addBox(-2.5F, 1F, -0.5F, 5F, 2F, 1F)
            .texOffs(150, 130).addBox(-2F, 3F, -0.5F, 4F, 2F, 1F)
            .texOffs(168, 146).addBox(-1F, 5F, -0.5F, 2F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, -1.5F, -0.9F, 0F, 0F));
        latigo_3.addOrReplaceChild("latigo_4", CubeListBuilder.create()
            .texOffs(48, 83).addBox(-1F, -0.5F, -1F, 2F, 9F, 2F)
            .texOffs(72, 94).addBox(-0.5F, 7.5F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.7F, 0F, 0.5F));
        PartDefinition liana_0 = torso.addOrReplaceChild("liana_0", CubeListBuilder.create()
            , PartPose.offset(-8F, -19F, 10F));
        liana_0.addOrReplaceChild("liana_0_h0", CubeListBuilder.create()
            .texOffs(144, 105).addBox(-3F, 0F, -0.5F, 6F, 3F, 1F)
            .texOffs(184, 94).addBox(-6F, 3F, -0.5F, 12F, 4F, 1F)
            .texOffs(18, 118).addBox(-4F, 7F, -0.5F, 8F, 2F, 1F)
            .texOffs(76, 94).addBox(-6.5F, 9F, -0.5F, 13F, 4F, 1F)
            .texOffs(68, 105).addBox(-3.5F, 13F, -0.5F, 7F, 3F, 1F)
            .texOffs(208, 100).addBox(-2.5F, 16F, -0.5F, 5F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0.16F, 0F, 0.096F));
        PartDefinition liana_1 = torso.addOrReplaceChild("liana_1", CubeListBuilder.create()
            , PartPose.offset(8F, -19F, 10F));
        liana_1.addOrReplaceChild("liana_1_h0", CubeListBuilder.create()
            .texOffs(158, 105).addBox(-3F, 0F, -0.5F, 6F, 3F, 1F)
            .texOffs(210, 94).addBox(-6F, 3F, -0.5F, 12F, 4F, 1F)
            .texOffs(0, 105).addBox(-4F, 7F, -0.5F, 8F, 3F, 1F)
            .texOffs(104, 94).addBox(-6.5F, 10F, -0.5F, 13F, 4F, 1F)
            .texOffs(84, 105).addBox(-3.5F, 14F, -0.5F, 7F, 3F, 1F)
            .texOffs(220, 100).addBox(-2.5F, 17F, -0.5F, 5F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0.16F, 0F, -0.096F));
        PartDefinition liana_2 = torso.addOrReplaceChild("liana_2", CubeListBuilder.create()
            , PartPose.offset(-1F, -19F, 10.8F));
        liana_2.addOrReplaceChild("liana_2_h0", CubeListBuilder.create()
            .texOffs(170, 100).addBox(-3F, 0F, -0.5F, 6F, 4F, 1F)
            .texOffs(0, 100).addBox(-6F, 4F, -0.5F, 12F, 4F, 1F)
            .texOffs(18, 105).addBox(-4F, 8F, -0.5F, 8F, 3F, 1F)
            .texOffs(0, 94).addBox(-6.5F, 11F, -0.5F, 13F, 5F, 1F)
            .texOffs(100, 105).addBox(-3.5F, 16F, -0.5F, 7F, 3F, 1F)
            .texOffs(28, 94).addBox(-2.5F, 19F, -0.5F, 5F, 5F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0.16F, 0F, 0.012F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition minero_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(70, 17).addBox(-3.5F, -5.5F, -2.5F, 7F, 6F, 5F)
            .texOffs(54, 39).addBox(-4.5F, -4.5F, -2.5F, 9F, 4F, 5F)
            .texOffs(42, 17).addBox(-3.5F, -4.5F, -3.5F, 7F, 4F, 7F)
            .texOffs(38, 84).addBox(-2F, -4F, -4.3F, 4F, 4F, 1F)
            , PartPose.offset(0F, 18.752F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(36, 0).addBox(-4F, -9F, -4F, 8F, 9F, 8F)
            .texOffs(68, 0).addBox(-6F, -8F, -4F, 12F, 7F, 8F)
            .texOffs(0, 0).addBox(-4F, -8F, -5F, 8F, 7F, 10F)
            .texOffs(0, 17).addBox(-5.5F, -1.7F, -5F, 11F, 2F, 10F, new CubeDeformation(0.03F))
            .texOffs(14, 39).addBox(-6.5F, -5.5F, -2.5F, 13F, 2F, 7F)
            .texOffs(44, 58).addBox(-5.5F, -6.7F, -7.7F, 6F, 3F, 4F)
            .texOffs(82, 39).addBox(-5F, -7.7F, -7.7F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 39).addBox(-4F, -8.2F, -7.7F, 3F, 6F, 4F, new CubeDeformation(0.06F))
            .texOffs(48, 84).addBox(-4.5F, -7.2F, -8.5F, 4F, 4F, 1F)
            .texOffs(0, 84).addBox(0.7F, -7.2F, -6.7F, 4F, 2F, 3F)
            .texOffs(56, 65).addBox(1.2F, -7.7F, -6.7F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(92, 58).addBox(1.7F, -8.2F, -6.7F, 2F, 4F, 3F, new CubeDeformation(0.06F))
            .texOffs(12, 98).addBox(1.7F, -7.2F, -7.5F, 2F, 2F, 1F)
            .texOffs(68, 65).addBox(1.9F, -4.4F, -6.7F, 3F, 3F, 3F)
            .texOffs(60, 98).addBox(2.9F, -3.4F, -7.5F, 1F, 1F, 1F)
            .texOffs(88, 94).addBox(-0.4F, -3.2F, -6.2F, 2F, 2F, 2F)
            .texOffs(64, 98).addBox(0.1F, -2.2F, -7F, 1F, 1F, 1F)
            .texOffs(96, 94).addBox(-0.6F, -9F, -6.2F, 2F, 2F, 2F)
            .texOffs(68, 98).addBox(-0.1F, -8F, -7F, 1F, 1F, 1F)
            , PartPose.offset(0F, -5F, -0.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(76, 29).addBox(-2.5F, -1.4F, -2.5F, 5F, 5F, 5F)
            .texOffs(28, 49).addBox(-3.5F, -0.4F, -2.5F, 7F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(28, 29).addBox(-2.5F, -0.4F, -3.5F, 5F, 3F, 7F)
            .texOffs(98, 84).addBox(-1F, 0F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-6.5F, -4F, 0F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(80, 65).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(58, 84).addBox(-1.5F, -1.5F, -1F, 3F, 3F, 2F)
            .texOffs(94, 89).addBox(-2F, -1F, -2F, 4F, 2F, 2F)
            .texOffs(68, 84).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(12, 78).addBox(-1F, -2F, -2F, 2F, 4F, 2F)
            .texOffs(24, 89).addBox(-2.5F, -1F, -3F, 5F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 65).addBox(-2F, -2F, -3F, 4F, 4F, 2F)
            .texOffs(102, 58).addBox(-1F, -2.5F, -3F, 2F, 5F, 2F)
            .texOffs(38, 89).addBox(-3F, -1.5F, -3.5F, 6F, 3F, 1F)
            .texOffs(104, 65).addBox(-2.5F, -2.5F, -3.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            .texOffs(110, 58).addBox(-1.5F, -3F, -3.5F, 3F, 6F, 1F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(20, 78).addBox(-1F, -1F, -1F, 2F, 4F, 2F)
            .texOffs(106, 89).addBox(-2F, 0F, -1F, 4F, 2F, 2F)
            .texOffs(116, 65).addBox(-1F, 0F, -2F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(-2.75F, 18.752F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(14, 84).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(0, 94).addBox(-1.5F, 0.75F, -1.5F, 3F, 1F, 3F)
            .texOffs(86, 78).addBox(-2F, 1.25F, -2F, 4F, 1F, 4F)
            .texOffs(16, 65).addBox(-2.5F, 1.75F, -2.5F, 5F, 1F, 5F)
            .texOffs(0, 58).addBox(-2.5F, 1.5F, -3.6F, 5F, 1F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(96, 29).addBox(-2.5F, -1.4F, -2.5F, 5F, 5F, 5F)
            .texOffs(52, 49).addBox(-3.5F, -0.4F, -2.5F, 7F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(52, 29).addBox(-2.5F, -0.4F, -3.5F, 5F, 3F, 7F)
            .texOffs(106, 84).addBox(-1F, 0F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(6.5F, -4F, 0F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 72).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(78, 84).addBox(-1.5F, -1.5F, -1F, 3F, 3F, 2F)
            .texOffs(12, 94).addBox(-2F, -1F, -2F, 4F, 2F, 2F)
            .texOffs(88, 84).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(28, 78).addBox(-1F, -2F, -2F, 2F, 4F, 2F)
            .texOffs(52, 89).addBox(-2.5F, -1F, -3F, 5F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(12, 72).addBox(-2F, -2F, -3F, 4F, 4F, 2F)
            .texOffs(118, 58).addBox(-1F, -2.5F, -3F, 2F, 5F, 2F)
            .texOffs(66, 89).addBox(-3F, -1.5F, -3.5F, 6F, 3F, 1F)
            .texOffs(24, 72).addBox(-2.5F, -2.5F, -3.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            .texOffs(0, 65).addBox(-1.5F, -3F, -3.5F, 3F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(80, 89).addBox(-2.5F, -1F, -4.5F, 5F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(36, 72).addBox(-2F, -2F, -4.5F, 4F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(8, 65).addBox(-1F, -2.5F, -4.5F, 2F, 5F, 2F, new CubeDeformation(0.09F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(36, 78).addBox(-1F, -1F, -1F, 2F, 4F, 2F)
            .texOffs(24, 94).addBox(-2F, 0F, -1F, 4F, 2F, 2F)
            .texOffs(48, 72).addBox(-1F, 0F, -2F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(2.75F, 18.752F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(26, 84).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            .texOffs(36, 94).addBox(-1.5F, 0.75F, -1.5F, 3F, 1F, 3F)
            .texOffs(102, 78).addBox(-2F, 1.25F, -2F, 4F, 1F, 4F)
            .texOffs(36, 65).addBox(-2.5F, 1.75F, -2.5F, 5F, 1F, 5F)
            .texOffs(22, 58).addBox(-2.5F, 1.5F, -3.6F, 5F, 1F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(114, 84).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(36, 98).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(48, 94).addBox(-1F, -0.5F, -1.5F, 2F, 1F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.25F, 2F, -4.05F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(58, 94).addBox(-1F, -0.5F, -1.5F, 2F, 1F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.25F, 2F, -4.05F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(0, 89).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(40, 98).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(68, 94).addBox(-1F, -0.5F, -1.5F, 2F, 1F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.25F, 2F, -4.05F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(78, 94).addBox(-1F, -0.5F, -1.5F, 2F, 1F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.25F, 2F, -4.05F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2F, -4.4F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -9F, 0.5F));
        casco.addOrReplaceChild("casco_p0", CubeListBuilder.create()
            .texOffs(44, 78).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(44, 98).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -2F, 0.24F, 0F, 0F));
        casco.addOrReplaceChild("casco_p1", CubeListBuilder.create()
            .texOffs(8, 89).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(48, 98).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-3F, 1F, 0F, 0F, 0F, -0.39F));
        casco.addOrReplaceChild("casco_p2", CubeListBuilder.create()
            .texOffs(52, 78).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(52, 98).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.2F, 1F, 0.5F, -0.06F, 0F, 0.416F));
        casco.addOrReplaceChild("casco_p3", CubeListBuilder.create()
            .texOffs(60, 78).addBox(-1F, -3.3F, -1F, 2F, 4F, 2F)
            .texOffs(8, 98).addBox(-0.5F, -6F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, 2.5F, -0.3F, 0F, 0F));
        casco.addOrReplaceChild("casco_p4", CubeListBuilder.create()
            .texOffs(16, 89).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(56, 98).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.5F, 1F, 3.5F, -0.42F, 0F, -0.325F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(94, 17).addBox(-3F, -1F, -4F, 6F, 2F, 8F)
            , PartPose.offsetAndRotation(-0.6F, -1.4F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(68, 78).addBox(-3.5F, -1.5F, -1F, 7F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(76, 49).addBox(-3F, -3F, -1F, 6F, 6F, 2F, new CubeDeformation(0.09F))
            .texOffs(18, 49).addBox(-1.5F, -3.5F, -1F, 3F, 7F, 2F, new CubeDeformation(0.12F))
            , PartPose.offset(0F, 0F, -3.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(100, 39).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -1.667F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(0, 49).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -1.667F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.333F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(92, 49).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(108, 49).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(64, 58).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -4.333F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(78, 58).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -4.333F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(60, 72).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(72, 72).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(84, 72).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -7F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(104, 94).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -9.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(0, 29).addBox(-3F, -1F, -4F, 6F, 2F, 8F)
            , PartPose.offsetAndRotation(0.6F, -1.4F, 0F, 0F, 0F, 0.22F));
        PartDefinition antebrazo_izq_k0 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k0", CubeListBuilder.create()
            .texOffs(96, 72).addBox(-1F, -1F, -4F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, -1.1F, -4.5F, 0.35F, -0F, 0F));
        antebrazo_izq_k0.addOrReplaceChild("antebrazo_izq_k0_k0", CubeListBuilder.create()
            .texOffs(112, 94).addBox(-0.5F, -0.5F, -3.1F, 1F, 1F, 3F)
            .texOffs(18, 98).addBox(-0.5F, 0F, -4.6F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -3F, -0.8F, 0F, 0F));
        PartDefinition antebrazo_izq_k2 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k2", CubeListBuilder.create()
            .texOffs(108, 72).addBox(-1F, -1F, -4F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(-0.953F, 0.55F, -4.5F, -0.175F, 0.303F, 0F));
        antebrazo_izq_k2.addOrReplaceChild("antebrazo_izq_k2_k0", CubeListBuilder.create()
            .texOffs(120, 94).addBox(-0.5F, -0.5F, -3.1F, 1F, 1F, 3F)
            .texOffs(24, 98).addBox(-0.5F, 0F, -4.6F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -3F, 0.4F, -0.693F, 0F));
        PartDefinition antebrazo_izq_k4 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k4", CubeListBuilder.create()
            .texOffs(0, 78).addBox(-1F, -1F, -4F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0.953F, 0.55F, -4.5F, -0.175F, -0.303F, 0F));
        antebrazo_izq_k4.addOrReplaceChild("antebrazo_izq_k4_k0", CubeListBuilder.create()
            .texOffs(0, 98).addBox(-0.5F, -0.5F, -3.1F, 1F, 1F, 3F)
            .texOffs(30, 98).addBox(-0.5F, 0F, -4.6F, 1F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -3F, 0.4F, 0.693F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition minero_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(104, 25).addBox(-3F, -5.5F, -2F, 6F, 6F, 4F)
            .texOffs(82, 25).addBox(-3.5F, -11F, -2F, 7F, 6F, 4F, new CubeDeformation(0.03F))
            .texOffs(28, 45).addBox(-5.5F, -10F, -2F, 11F, 4F, 4F)
            .texOffs(56, 25).addBox(-3.5F, -10F, -3F, 7F, 4F, 6F)
            .texOffs(90, 62).addBox(-5.14F, -10.45F, -4F, 5F, 5F, 2F)
            .texOffs(104, 62).addBox(0.14F, -10.45F, -4F, 5F, 5F, 2F)
            .texOffs(12, 104).addBox(-3.15F, -5.28F, -3.16F, 3F, 2F, 2F)
            .texOffs(22, 104).addBox(0.15F, -5.28F, -3.16F, 3F, 2F, 2F)
            .texOffs(32, 104).addBox(-2.985F, -3.74F, -3.16F, 3F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(42, 104).addBox(-0.015F, -3.74F, -3.16F, 3F, 2F, 2F, new CubeDeformation(0.06F))
            .texOffs(52, 104).addBox(-2.82F, -2.2F, -3.16F, 3F, 2F, 2F)
            .texOffs(62, 104).addBox(-0.18F, -2.2F, -3.16F, 3F, 2F, 2F)
            .texOffs(58, 45).addBox(-3.5F, -1.5F, -2.5F, 7F, 3F, 5F)
            .texOffs(92, 89).addBox(-2F, -9.8F, -5.2F, 4F, 4F, 1F)
            .texOffs(12, 45).addBox(-3.5F, -13F, 3F, 2F, 7F, 2F)
            .texOffs(32, 89).addBox(-4F, -13.5F, 2.5F, 3F, 2F, 3F)
            .texOffs(92, 99).addBox(-4F, -11.5F, 2.5F, 3F, 1F, 3F)
            .texOffs(6, 108).addBox(-3.5F, -13.8F, 3F, 2F, 1F, 2F)
            .texOffs(20, 45).addBox(1.5F, -13F, 3F, 2F, 7F, 2F)
            .texOffs(44, 89).addBox(1F, -13.5F, 2.5F, 3F, 2F, 3F)
            .texOffs(104, 99).addBox(1F, -11.5F, 2.5F, 3F, 1F, 3F)
            .texOffs(14, 108).addBox(1.5F, -13.8F, 3F, 2F, 1F, 2F)
            , PartPose.offset(0F, 12.654F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(92, 77).addBox(-1.5F, -2F, -1F, 3F, 3F, 3F)
            .texOffs(84, 13).addBox(-2.5F, -7F, -3F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            .texOffs(104, 77).addBox(-1.5F, -2.5F, -3.2F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -11F, -0.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-3F, -2.1F, -3F, 6F, 6F, 6F)
            .texOffs(0, 25).addBox(-4F, -1.1F, -3F, 8F, 4F, 6F)
            .texOffs(18, 0).addBox(-3F, -1.1F, -4F, 6F, 4F, 8F)
            .texOffs(56, 70).addBox(-1.5F, 0F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(-8F, -9F, 0F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(116, 77).addBox(-2F, -2F, -1F, 4F, 4F, 2F)
            .texOffs(64, 77).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(0, 77).addBox(-2F, -1F, -2F, 4F, 2F, 4F, new CubeDeformation(0.06F))
            .texOffs(116, 99).addBox(-2F, -1F, -1.667F, 4F, 2F, 2F, new CubeDeformation(0.09F))
            .texOffs(102, 89).addBox(-1.5F, -1.5F, -1.667F, 3F, 3F, 2F)
            .texOffs(36, 83).addBox(-1F, -2F, -1.667F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(64, 99).addBox(-2.5F, -1F, -3.333F, 5F, 2F, 2F)
            .texOffs(0, 83).addBox(-2F, -2F, -3.333F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(100, 70).addBox(-1F, -2.5F, -3.333F, 2F, 5F, 2F)
            .texOffs(0, 89).addBox(-3F, -1.5F, -5F, 6F, 3F, 2F)
            .texOffs(0, 70).addBox(-2.5F, -2.5F, -5F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(112, 54).addBox(-1.5F, -3F, -5F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(32, 99).addBox(-3.5F, -1.5F, -5.5F, 7F, 3F, 1F, new CubeDeformation(0.03F))
            .texOffs(14, 70).addBox(-3F, -3F, -5.5F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(10, 62).addBox(-1.5F, -3.5F, -5.5F, 3F, 7F, 1F, new CubeDeformation(0.03F))
            .texOffs(98, 35).addBox(-2F, -2.5F, -7.5F, 4F, 5F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(42, 35).addBox(-1F, -1F, -1F, 2F, 8F, 2F)
            .texOffs(88, 54).addBox(-2F, 0F, -1F, 4F, 6F, 2F)
            .texOffs(18, 35).addBox(-1F, 0F, -2F, 2F, 6F, 4F)
            , PartPose.offsetAndRotation(-2.9F, 12.654F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(114, 35).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            .texOffs(56, 89).addBox(-1.5F, 1.65F, -1.5F, 3F, 2F, 3F, new CubeDeformation(0.03F))
            .texOffs(16, 77).addBox(-2F, 2.75F, -2F, 4F, 2F, 4F)
            .texOffs(50, 62).addBox(-2.5F, 3.85F, -2.5F, 5F, 2F, 5F)
            .texOffs(24, 54).addBox(-2.5F, 3.5F, -3.6F, 5F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(98, 0).addBox(-3F, -2.1F, -3F, 6F, 6F, 6F)
            .texOffs(28, 25).addBox(-4F, -1.1F, -3F, 8F, 4F, 6F)
            .texOffs(46, 0).addBox(-3F, -1.1F, -4F, 6F, 4F, 8F)
            .texOffs(68, 70).addBox(-1.5F, 0F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(8F, -9F, 0F, 0F, 0F, -0.06F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(12, 83).addBox(-2F, -2F, -1F, 4F, 4F, 2F)
            .texOffs(78, 77).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(32, 77).addBox(-2F, -1F, -2F, 4F, 2F, 4F, new CubeDeformation(0.06F))
            .texOffs(0, 104).addBox(-2F, -1F, -1.667F, 4F, 2F, 2F, new CubeDeformation(0.09F))
            .texOffs(112, 89).addBox(-1.5F, -1.5F, -1.667F, 3F, 3F, 2F)
            .texOffs(44, 83).addBox(-1F, -2F, -1.667F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(78, 99).addBox(-2.5F, -1F, -3.333F, 5F, 2F, 2F)
            .texOffs(24, 83).addBox(-2F, -2F, -3.333F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(108, 70).addBox(-1F, -2.5F, -3.333F, 2F, 5F, 2F)
            .texOffs(16, 89).addBox(-3F, -1.5F, -5F, 6F, 3F, 2F)
            .texOffs(28, 70).addBox(-2.5F, -2.5F, -5F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(0, 62).addBox(-1.5F, -3F, -5F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(48, 99).addBox(-3.5F, -1.5F, -5.5F, 7F, 3F, 1F)
            .texOffs(42, 70).addBox(-3F, -3F, -5.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            .texOffs(18, 62).addBox(-1.5F, -3.5F, -5.5F, 3F, 7F, 1F)
            .texOffs(0, 35).addBox(-3F, -4F, -8.8F, 6F, 7F, 3F)
            .texOffs(0, 13).addBox(-2.5F, -4F, -9.8F, 5F, 7F, 5F, new CubeDeformation(0.06F))
            .texOffs(0, 0).addBox(-1.5F, -4F, -10.3F, 3F, 7F, 6F, new CubeDeformation(0.09F))
            .texOffs(76, 83).addBox(-3.5F, -4F, -8.8F, 7F, 2F, 3F, new CubeDeformation(0.12F))
            .texOffs(82, 45).addBox(-3F, -4F, -10.3F, 6F, 2F, 6F, new CubeDeformation(0.15F))
            .texOffs(58, 35).addBox(-1.5F, -4F, -10.8F, 3F, 2F, 7F, new CubeDeformation(0.18F))
            .texOffs(96, 83).addBox(-3.5F, 1F, -8.8F, 7F, 2F, 3F, new CubeDeformation(0.12F))
            .texOffs(0, 54).addBox(-3F, 1F, -10.3F, 6F, 2F, 6F, new CubeDeformation(0.15F))
            .texOffs(78, 35).addBox(-1.5F, 1F, -10.8F, 3F, 2F, 7F, new CubeDeformation(0.18F))
            .texOffs(12, 99).addBox(-3.5F, -1.5F, -8.8F, 7F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(26, 62).addBox(-3F, -1.5F, -10.3F, 6F, 1F, 6F, new CubeDeformation(0.06F))
            .texOffs(68, 54).addBox(-1.5F, -1.5F, -10.8F, 3F, 1F, 7F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(50, 35).addBox(-1F, -1F, -1F, 2F, 8F, 2F)
            .texOffs(100, 54).addBox(-2F, 0F, -1F, 4F, 6F, 2F)
            .texOffs(30, 35).addBox(-1F, 0F, -2F, 2F, 6F, 4F)
            , PartPose.offsetAndRotation(2.9F, 12.654F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 45).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            .texOffs(68, 89).addBox(-1.5F, 1.65F, -1.5F, 3F, 2F, 3F, new CubeDeformation(0.03F))
            .texOffs(48, 77).addBox(-2F, 2.75F, -2F, 4F, 2F, 4F)
            .texOffs(70, 62).addBox(-2.5F, 3.85F, -2.5F, 5F, 2F, 5F)
            .texOffs(46, 54).addBox(-2.5F, 3.5F, -3.6F, 5F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(40, 94).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(90, 108).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(48, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.667F, 4.5F, -4.05F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(56, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 4.5F, -4.05F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(64, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.667F, 4.5F, -4.05F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(72, 94).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(94, 108).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(80, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.667F, 4.5F, -4.05F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(88, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 4.5F, -4.05F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(96, 94).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.667F, 4.5F, -4.05F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.8F, -5.3F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(116, 70).addBox(-0.5F, -1.5F, -4.3F, 1F, 5F, 2F)
            , PartPose.offset(0F, -6F, 0.5F));
        casco.addOrReplaceChild("casco_h0", CubeListBuilder.create()
            .texOffs(54, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(0, 94).addBox(-2F, 2F, -0.5F, 4F, 4F, 1F)
            .texOffs(102, 104).addBox(-1.5F, 6F, -0.5F, 3F, 3F, 1F)
            .texOffs(98, 108).addBox(-0.5F, 9F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.772F, 2F, -2.402F, -2.75F, 0.75F, 0F));
        casco.addOrReplaceChild("casco_h1", CubeListBuilder.create()
            .texOffs(60, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(10, 94).addBox(-2F, 2F, -0.5F, 4F, 4F, 1F)
            .texOffs(110, 104).addBox(-1.5F, 6F, -0.5F, 3F, 3F, 1F)
            .texOffs(102, 108).addBox(-0.5F, 9F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(1.772F, 2F, -2.402F, -2.75F, -0.75F, 0F));
        casco.addOrReplaceChild("casco_h2", CubeListBuilder.create()
            .texOffs(66, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(72, 104).addBox(-2F, 2F, -0.5F, 4F, 3F, 1F)
            .texOffs(22, 108).addBox(-1.5F, 5F, -0.5F, 3F, 2F, 1F)
            .texOffs(106, 108).addBox(-0.5F, 7F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.578F, 2.5F, 0.335F, -2.4F, 1.7F, 0F));
        casco.addOrReplaceChild("casco_h3", CubeListBuilder.create()
            .texOffs(72, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(82, 104).addBox(-2F, 2F, -0.5F, 4F, 3F, 1F)
            .texOffs(30, 108).addBox(-1.5F, 5F, -0.5F, 3F, 2F, 1F)
            .texOffs(110, 108).addBox(-0.5F, 7F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.578F, 2.5F, 0.335F, -2.4F, -1.7F, 0F));
        casco.addOrReplaceChild("casco_h4", CubeListBuilder.create()
            .texOffs(118, 104).addBox(-1.5F, 0F, -0.5F, 3F, 3F, 1F)
            .texOffs(80, 89).addBox(-2.5F, 3F, -0.5F, 5F, 4F, 1F)
            .texOffs(92, 104).addBox(-2F, 7F, -0.5F, 4F, 3F, 1F)
            .texOffs(0, 108).addBox(-1F, 10F, -0.5F, 2F, 3F, 1F)
            , PartPose.offsetAndRotation(-0F, 2F, 2.7F, -2.8F, 3.142F, 0F));
        casco.addOrReplaceChild("casco_h5", CubeListBuilder.create()
            .texOffs(78, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(20, 94).addBox(-2F, 2F, -0.5F, 4F, 4F, 1F)
            .texOffs(38, 108).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            .texOffs(114, 108).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.621F, 2F, 2.27F, -2.6F, 2.4F, 0F));
        casco.addOrReplaceChild("casco_h6", CubeListBuilder.create()
            .texOffs(84, 108).addBox(-1F, 0F, -0.5F, 2F, 2F, 1F)
            .texOffs(30, 94).addBox(-2F, 2F, -0.5F, 4F, 4F, 1F)
            .texOffs(46, 108).addBox(-1.5F, 6F, -0.5F, 3F, 2F, 1F)
            .texOffs(118, 108).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(1.621F, 2F, 2.27F, -2.6F, -2.4F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(20, 13).addBox(-3.5F, -1F, -4.5F, 7F, 2F, 9F)
            , PartPose.offsetAndRotation(-0.6F, -2.1F, 0F, 0F, 0F, -0.22F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(52, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(116, 94).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-0.9F, -0.9F, 0F, 1.1F, 0F, -0.475F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(56, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(120, 94).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.9F, -0.9F, 0F, -0F, 0F, -0.75F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(60, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(124, 94).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-0.9F, -0.9F, 0F, -1.1F, 0F, -0.475F));
        PartDefinition antebrazo_der_k0 = antebrazo_der.addOrReplaceChild("antebrazo_der_k0", CubeListBuilder.create()
            .texOffs(80, 70).addBox(-1F, -4F, -1.5F, 2F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, -1.5F, -5.5F, -0.25F, 0F, 0F));
        antebrazo_der_k0.addOrReplaceChild("antebrazo_der_k0_k0", CubeListBuilder.create()
            .texOffs(104, 94).addBox(-0.5F, -3F, -1F, 1F, 3F, 2F)
            .texOffs(122, 108).addBox(-0.5F, -4.5F, -0.2F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, -0.35F, 0F, 0F));
        PartDefinition antebrazo_der_k2 = antebrazo_der.addOrReplaceChild("antebrazo_der_k2", CubeListBuilder.create()
            .texOffs(90, 70).addBox(-1F, 0F, -1.5F, 2F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 1.5F, -5.5F, 0.25F, 0F, 0F));
        antebrazo_der_k2.addOrReplaceChild("antebrazo_der_k2_k0", CubeListBuilder.create()
            .texOffs(110, 94).addBox(-0.5F, 0F, -1F, 1F, 3F, 2F)
            .texOffs(0, 112).addBox(-0.5F, 2.5F, -0.2F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.5F, 0F, 0.35F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(52, 13).addBox(-3.5F, -1F, -4.5F, 7F, 2F, 9F)
            , PartPose.offsetAndRotation(0.6F, -2.1F, 0F, 0F, 0F, 0.22F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(64, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(0, 99).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0.9F, -0.9F, 0F, 1.1F, 0F, 0.475F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(68, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(4, 99).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0.9F, -0.9F, 0F, -0F, 0F, 0.75F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(72, 83).addBox(-0.5F, -3.85F, -0.5F, 1F, 5F, 1F)
            .texOffs(8, 99).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0.9F, -0.9F, 0F, -1.1F, 0F, 0.475F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition minero_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(12, 40).addBox(-5F, -7F, -3.5F, 10F, 8F, 7F)
            .texOffs(74, 22).addBox(-6.5F, -14F, -4F, 13F, 8F, 8F)
            .texOffs(84, 40).addBox(-9.5F, -13F, -4F, 19F, 6F, 8F)
            .texOffs(28, 22).addBox(-6.5F, -13F, -5F, 13F, 6F, 10F)
            .texOffs(148, 99).addBox(-9.06F, -13.3F, -6F, 9F, 6F, 2F)
            .texOffs(170, 99).addBox(0.06F, -13.3F, -6F, 9F, 6F, 2F)
            .texOffs(64, 129).addBox(-5.35F, -6.72F, -4.6F, 5F, 3F, 2F)
            .texOffs(78, 129).addBox(0.35F, -6.72F, -4.6F, 5F, 3F, 2F)
            .texOffs(92, 129).addBox(-5.065F, -3.78F, -4.6F, 5F, 3F, 2F)
            .texOffs(106, 129).addBox(0.065F, -3.78F, -4.6F, 5F, 3F, 2F)
            .texOffs(196, 56).addBox(-6F, -1.5F, -4F, 12F, 3F, 8F)
            .texOffs(84, 123).addBox(-2.5F, -5.7F, -6.8F, 5F, 5F, 1F)
            .texOffs(210, 40).addBox(-8F, -21F, 5F, 4F, 12F, 2F)
            .texOffs(72, 40).addBox(-7.5F, -21F, 4.5F, 3F, 12F, 3F, new CubeDeformation(0.03F))
            .texOffs(0, 40).addBox(-7F, -21F, 4F, 2F, 12F, 4F, new CubeDeformation(0.06F))
            .texOffs(192, 116).addBox(-9F, -21.5F, 4.5F, 6F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(192, 99).addBox(-8.5F, -21.5F, 3.5F, 5F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(0, 99).addBox(-7.5F, -21.5F, 3F, 3F, 3F, 6F, new CubeDeformation(0.09F))
            .texOffs(88, 134).addBox(-8.5F, -18.5F, 5F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(216, 123).addBox(-8F, -18.5F, 4F, 4F, 1F, 4F, new CubeDeformation(0.06F))
            .texOffs(228, 116).addBox(-7F, -18.5F, 3.5F, 2F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(232, 123).addBox(-8F, -21.8F, 4F, 4F, 1F, 4F)
            .texOffs(184, 56).addBox(4F, -19F, 5F, 4F, 10F, 2F)
            .texOffs(116, 56).addBox(4.5F, -19F, 4.5F, 3F, 10F, 3F, new CubeDeformation(0.03F))
            .texOffs(222, 40).addBox(5F, -19F, 4F, 2F, 10F, 4F, new CubeDeformation(0.06F))
            .texOffs(210, 116).addBox(3F, -19.5F, 4.5F, 6F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(212, 99).addBox(3.5F, -19.5F, 3.5F, 5F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(18, 99).addBox(4.5F, -19.5F, 3F, 3F, 3F, 6F, new CubeDeformation(0.09F))
            .texOffs(102, 134).addBox(3.5F, -16.5F, 5F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(0, 129).addBox(4F, -16.5F, 4F, 4F, 1F, 4F, new CubeDeformation(0.06F))
            .texOffs(242, 116).addBox(5F, -16.5F, 3.5F, 2F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(16, 129).addBox(4F, -19.8F, 4F, 4F, 1F, 4F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(146, 0).addBox(-2.5F, -9F, -5F, 5F, 13F, 7F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -11F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(188, 22).addBox(-4F, -3.5F, -4F, 8F, 8F, 8F)
            .texOffs(138, 40).addBox(-5F, -2.5F, -4F, 10F, 6F, 8F, new CubeDeformation(0.03F))
            .texOffs(116, 22).addBox(-4F, -2.5F, -5F, 8F, 6F, 10F)
            .texOffs(132, 69).addBox(-2.5F, 0F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(-13.5F, -11F, 0F, 0F, 0F, 0.06F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(36, 99).addBox(-3F, -3F, -1.5F, 6F, 6F, 3F)
            .texOffs(80, 80).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(160, 90).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F, new CubeDeformation(0.06F))
            .texOffs(32, 129).addBox(-3F, -1.5F, -2F, 6F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(24, 116).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(144, 108).addBox(-1.5F, -3F, -2F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(180, 123).addBox(-3.5F, -1.5F, -4F, 7F, 3F, 2F)
            .texOffs(232, 99).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(72, 99).addBox(-1.5F, -3.5F, -4F, 3F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(132, 116).addBox(-4F, -2F, -6F, 8F, 4F, 2F)
            .texOffs(0, 108).addBox(-3F, -3F, -6F, 6F, 6F, 2F)
            .texOffs(184, 80).addBox(-2F, -4F, -6F, 4F, 8F, 2F)
            .texOffs(140, 123).addBox(-4.5F, -2F, -6.5F, 9F, 4F, 1F, new CubeDeformation(0.03F))
            .texOffs(16, 108).addBox(-3.5F, -3.5F, -6.5F, 7F, 7F, 1F)
            .texOffs(220, 80).addBox(-2F, -4.5F, -6.5F, 4F, 9F, 1F, new CubeDeformation(0.03F))
            .texOffs(46, 40).addBox(-4.5F, -6F, -11.5F, 9F, 11F, 4F)
            .texOffs(0, 22).addBox(-3.5F, -6F, -13F, 7F, 11F, 7F, new CubeDeformation(0.03F))
            .texOffs(120, 0).addBox(-2F, -6F, -14F, 4F, 11F, 9F, new CubeDeformation(0.06F))
            .texOffs(76, 116).addBox(-5F, -6F, -11.5F, 10F, 2F, 4F, new CubeDeformation(0.09F))
            .texOffs(212, 69).addBox(-4F, -6F, -13.5F, 8F, 2F, 8F, new CubeDeformation(0.12F))
            .texOffs(128, 56).addBox(-2F, -6F, -14.5F, 4F, 2F, 10F, new CubeDeformation(0.15F))
            .texOffs(104, 116).addBox(-5F, 3F, -11.5F, 10F, 2F, 4F, new CubeDeformation(0.09F))
            .texOffs(0, 80).addBox(-4F, 3F, -13.5F, 8F, 2F, 8F, new CubeDeformation(0.12F))
            .texOffs(156, 56).addBox(-2F, 3F, -14.5F, 4F, 2F, 10F, new CubeDeformation(0.15F))
            .texOffs(112, 123).addBox(-5F, -1.5F, -11.5F, 10F, 1F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 90).addBox(-4F, -1.5F, -13.5F, 8F, 1F, 8F, new CubeDeformation(0.06F))
            .texOffs(0, 69).addBox(-2F, -1.5F, -14.5F, 4F, 1F, 10F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(152, 69).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            .texOffs(184, 90).addBox(-3.5F, 0F, -2.5F, 7F, 4F, 5F)
            .texOffs(84, 69).addBox(-2.5F, 0F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(-5.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(32, 80).addBox(-3F, -1F, -3F, 6F, 4F, 6F)
            .texOffs(212, 108).addBox(-3F, 1.2F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(92, 99).addBox(-3.5F, 2F, -3.5F, 7F, 1F, 7F)
            .texOffs(32, 90).addBox(-4F, 2.8F, -4F, 8F, 1F, 8F)
            .texOffs(64, 90).addBox(-4F, 3F, -4.6F, 8F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(220, 22).addBox(-4F, -3.5F, -4F, 8F, 8F, 8F)
            .texOffs(174, 40).addBox(-5F, -2.5F, -4F, 10F, 6F, 8F, new CubeDeformation(0.03F))
            .texOffs(152, 22).addBox(-4F, -2.5F, -5F, 8F, 6F, 10F)
            .texOffs(172, 69).addBox(-2.5F, 0F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(13.5F, -11F, 0F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(54, 99).addBox(-3F, -3F, -1.5F, 6F, 6F, 3F)
            .texOffs(102, 80).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(208, 90).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F, new CubeDeformation(0.06F))
            .texOffs(48, 129).addBox(-3F, -1.5F, -2F, 6F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(38, 116).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(154, 108).addBox(-1.5F, -3F, -2F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(198, 123).addBox(-3.5F, -1.5F, -4F, 7F, 3F, 2F)
            .texOffs(32, 108).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(82, 99).addBox(-1.5F, -3.5F, -4F, 3F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(152, 116).addBox(-4F, -2F, -6F, 8F, 4F, 2F)
            .texOffs(48, 108).addBox(-3F, -3F, -6F, 6F, 6F, 2F)
            .texOffs(196, 80).addBox(-2F, -4F, -6F, 4F, 8F, 2F)
            .texOffs(160, 123).addBox(-4.5F, -2F, -6.5F, 9F, 4F, 1F, new CubeDeformation(0.03F))
            .texOffs(64, 108).addBox(-3.5F, -3.5F, -6.5F, 7F, 7F, 1F)
            .texOffs(230, 80).addBox(-2F, -4.5F, -6.5F, 4F, 9F, 1F, new CubeDeformation(0.03F))
            .texOffs(172, 116).addBox(-4F, -2F, -7.5F, 8F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(80, 108).addBox(-3F, -3F, -7.5F, 6F, 6F, 2F, new CubeDeformation(0.09F))
            .texOffs(208, 80).addBox(-2F, -4F, -7.5F, 4F, 8F, 2F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(192, 69).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            .texOffs(232, 90).addBox(-3.5F, 0F, -2.5F, 7F, 4F, 5F)
            .texOffs(108, 69).addBox(-2.5F, 0F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(5.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(56, 80).addBox(-3F, -1F, -3F, 6F, 4F, 6F)
            .texOffs(0, 116).addBox(-3F, 1.2F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(120, 99).addBox(-3.5F, 2F, -3.5F, 7F, 1F, 7F)
            .texOffs(96, 90).addBox(-4F, 2.8F, -4F, 8F, 1F, 8F)
            .texOffs(128, 90).addBox(-4F, 3F, -4.6F, 8F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(52, 116).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(120, 129).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(0, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 3.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(14, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -6.6F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(28, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 3.5F, -6.6F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(64, 116).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(128, 129).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(42, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 3.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(56, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -6.6F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(70, 123).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 3.5F, -6.6F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -3.2F, -6.9F));
        PartDefinition fauce_der = cabeza.addOrReplaceChild("fauce_der", CubeListBuilder.create()
            .texOffs(68, 0).addBox(-2.6F, -7F, -8.5F, 6F, 15F, 7F, new CubeDeformation(0.03F))
            .texOffs(170, 0).addBox(-3.6F, -5F, -8.5F, 8F, 11F, 7F)
            .texOffs(0, 0).addBox(-2.6F, -5F, -10.5F, 6F, 11F, 11F)
            .texOffs(28, 69).addBox(-2.5F, -8F, -9.5F, 5F, 2F, 9F)
            .texOffs(80, 56).addBox(-3.2F, -4.5F, -11.5F, 6F, 10F, 3F)
            , PartPose.offsetAndRotation(-5F, -3F, 3F, 0F, 0.12F, 0F));
        fauce_der.addOrReplaceChild("fauce_der_d0", CubeListBuilder.create()
            .texOffs(116, 134).addBox(-2F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(0.1F, -1.6F, -12.1F, 0F, 0F, -0.4F));
        fauce_der.addOrReplaceChild("fauce_der_d1", CubeListBuilder.create()
            .texOffs(32, 134).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, -3.3F, -12.3F, 0F, 0F, -0.4F));
        fauce_der.addOrReplaceChild("fauce_der_p0", CubeListBuilder.create()
            .texOffs(136, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(136, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, -5F, -10F, 0.25F, 0F, 1.571F));
        fauce_der.addOrReplaceChild("fauce_der_p1", CubeListBuilder.create()
            .texOffs(144, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(140, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, -2.2F, -10F, 0.25F, 0F, 1.571F));
        fauce_der.addOrReplaceChild("fauce_der_p2", CubeListBuilder.create()
            .texOffs(152, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(144, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, 0.6F, -10F, 0.25F, 0F, 1.571F));
        fauce_der.addOrReplaceChild("fauce_der_p3", CubeListBuilder.create()
            .texOffs(160, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(148, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, 3.4F, -10F, 0.25F, 0F, 1.571F));
        fauce_der.addOrReplaceChild("fauce_der_p4", CubeListBuilder.create()
            .texOffs(168, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(152, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.4F, 6.2F, -10F, 0.25F, 0F, 1.571F));
        fauce_der.addOrReplaceChild("fauce_der_p5", CubeListBuilder.create()
            .texOffs(96, 123).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(156, 134).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, -5.5F, -7F, -0F, 0F, -0.35F));
        fauce_der.addOrReplaceChild("fauce_der_p6", CubeListBuilder.create()
            .texOffs(176, 129).addBox(-1F, -2.475F, -1F, 2F, 3F, 2F)
            .texOffs(160, 134).addBox(-0.5F, -4.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, -4.5F, -4.4F, -0.2F, 0F, -0.35F));
        fauce_der.addOrReplaceChild("fauce_der_p7", CubeListBuilder.create()
            .texOffs(184, 129).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(164, 134).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, -3.5F, -1.8F, -0.4F, 0F, -0.35F));
        fauce_der.addOrReplaceChild("fauce_der_p8", CubeListBuilder.create()
            .texOffs(192, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(168, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, -2.5F, 0.8F, -0.6F, 0F, -0.35F));
        PartDefinition fauce_izq = cabeza.addOrReplaceChild("fauce_izq", CubeListBuilder.create()
            .texOffs(94, 0).addBox(-3.4F, -7F, -8.5F, 6F, 15F, 7F, new CubeDeformation(0.03F))
            .texOffs(200, 0).addBox(-4.4F, -5F, -8.5F, 8F, 11F, 7F)
            .texOffs(34, 0).addBox(-3.4F, -5F, -10.5F, 6F, 11F, 11F)
            .texOffs(56, 69).addBox(-2.5F, -8F, -9.5F, 5F, 2F, 9F)
            .texOffs(98, 56).addBox(-2.8F, -4.5F, -11.5F, 6F, 10F, 3F)
            , PartPose.offsetAndRotation(5F, -3F, 3F, 0F, -0.12F, 0F));
        fauce_izq.addOrReplaceChild("fauce_izq_d0", CubeListBuilder.create()
            .texOffs(126, 134).addBox(-2F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.1F, -1.6F, -12.1F, 0F, 0F, 0.4F));
        fauce_izq.addOrReplaceChild("fauce_izq_d1", CubeListBuilder.create()
            .texOffs(48, 134).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, -3.3F, -12.3F, 0F, 0F, 0.4F));
        fauce_izq.addOrReplaceChild("fauce_izq_p0", CubeListBuilder.create()
            .texOffs(200, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(172, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-3.4F, -5F, -10F, 0.25F, 0F, -1.571F));
        fauce_izq.addOrReplaceChild("fauce_izq_p1", CubeListBuilder.create()
            .texOffs(208, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(176, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-3.4F, -2.2F, -10F, 0.25F, 0F, -1.571F));
        fauce_izq.addOrReplaceChild("fauce_izq_p2", CubeListBuilder.create()
            .texOffs(216, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(180, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-3.4F, 0.6F, -10F, 0.25F, 0F, -1.571F));
        fauce_izq.addOrReplaceChild("fauce_izq_p3", CubeListBuilder.create()
            .texOffs(224, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(184, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-3.4F, 3.4F, -10F, 0.25F, 0F, -1.571F));
        fauce_izq.addOrReplaceChild("fauce_izq_p4", CubeListBuilder.create()
            .texOffs(232, 129).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(188, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-3.4F, 6.2F, -10F, 0.25F, 0F, -1.571F));
        fauce_izq.addOrReplaceChild("fauce_izq_p5", CubeListBuilder.create()
            .texOffs(104, 123).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(192, 134).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, -5.5F, -7F, -0F, 0F, 0.35F));
        fauce_izq.addOrReplaceChild("fauce_izq_p6", CubeListBuilder.create()
            .texOffs(240, 129).addBox(-1F, -2.475F, -1F, 2F, 3F, 2F)
            .texOffs(196, 134).addBox(-0.5F, -4.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, -4.5F, -4.4F, -0.2F, 0F, 0.35F));
        fauce_izq.addOrReplaceChild("fauce_izq_p7", CubeListBuilder.create()
            .texOffs(248, 129).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(200, 134).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, -3.5F, -1.8F, -0.4F, 0F, 0.35F));
        fauce_izq.addOrReplaceChild("fauce_izq_p8", CubeListBuilder.create()
            .texOffs(0, 134).addBox(-1F, -1.925F, -1F, 2F, 3F, 2F)
            .texOffs(204, 134).addBox(-0.5F, -3.5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, -2.5F, 0.8F, -0.6F, 0F, 0.35F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-4.5F, -1F, -5.5F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(-0.6F, -3.5F, 0F, 0F, 0F, -0.22F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(164, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(8, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.5F, -1.5F, 0F, 1.1F, 0F, -0.475F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(172, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(12, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.5F, -1.5F, 0F, -0F, 0F, -0.75F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(180, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(16, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.5F, -1.5F, 0F, -1.1F, 0F, -0.475F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(40, 56).addBox(-4.5F, -1F, -5.5F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0.6F, -3.5F, 0F, 0F, 0F, 0.22F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(188, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(20, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.5F, -1.5F, 0F, 1.1F, 0F, 0.475F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(196, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(24, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.5F, -1.5F, 0F, -0F, 0F, 0.75F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(204, 108).addBox(-1F, -4.95F, -1F, 2F, 6F, 2F)
            .texOffs(28, 134).addBox(-0.5F, -9F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.5F, -1.5F, 0F, -1.1F, 0F, 0.475F));
        PartDefinition antebrazo_izq_k0 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k0", CubeListBuilder.create()
            .texOffs(124, 80).addBox(-1.5F, -1.375F, -7F, 3F, 3F, 7F)
            , PartPose.offsetAndRotation(0F, -2.75F, -7.5F, 0.35F, -0F, 0F));
        antebrazo_izq_k0.addOrReplaceChild("antebrazo_izq_k0_k0", CubeListBuilder.create()
            .texOffs(96, 108).addBox(-1F, -0.875F, -5.8F, 2F, 2F, 6F)
            .texOffs(64, 134).addBox(-0.5F, -0.375F, -7.8F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -6F, -0.8F, 0F, 0F));
        PartDefinition antebrazo_izq_k2 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k2", CubeListBuilder.create()
            .texOffs(144, 80).addBox(-1.5F, -1.375F, -7F, 3F, 3F, 7F)
            , PartPose.offsetAndRotation(-2.382F, 1.375F, -7.5F, -0.175F, 0.303F, 0F));
        antebrazo_izq_k2.addOrReplaceChild("antebrazo_izq_k2_k0", CubeListBuilder.create()
            .texOffs(112, 108).addBox(-1F, -0.875F, -5.8F, 2F, 2F, 6F)
            .texOffs(72, 134).addBox(-0.5F, -0.375F, -7.8F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -6F, 0.4F, -0.693F, 0F));
        PartDefinition antebrazo_izq_k4 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k4", CubeListBuilder.create()
            .texOffs(164, 80).addBox(-1.5F, -1.375F, -7F, 3F, 3F, 7F)
            , PartPose.offsetAndRotation(2.382F, 1.375F, -7.5F, -0.175F, -0.303F, 0F));
        antebrazo_izq_k4.addOrReplaceChild("antebrazo_izq_k4_k0", CubeListBuilder.create()
            .texOffs(128, 108).addBox(-1F, -0.875F, -5.8F, 2F, 2F, 6F)
            .texOffs(80, 134).addBox(-0.5F, -0.375F, -7.8F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -6F, 0.4F, 0.693F, 0F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition minero_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(170, 0).addBox(-5.5F, -7.5F, -5F, 11F, 8F, 10F)
            .texOffs(72, 0).addBox(-7.5F, -15F, -5F, 15F, 8F, 10F, new CubeDeformation(0.03F))
            .texOffs(146, 20).addBox(-10.5F, -14F, -5F, 21F, 6F, 10F)
            .texOffs(0, 0).addBox(-7.5F, -14F, -7F, 15F, 6F, 14F)
            .texOffs(192, 125).addBox(-9.04F, -14.25F, -8F, 8F, 6F, 2F)
            .texOffs(0, 149).addBox(-10.04F, -13.25F, -8F, 10F, 4F, 2F)
            .texOffs(120, 125).addBox(-9.04F, -13.25F, -9F, 8F, 4F, 4F)
            .texOffs(212, 125).addBox(1.04F, -14.25F, -8F, 8F, 6F, 2F)
            .texOffs(24, 149).addBox(0.04F, -13.25F, -8F, 10F, 4F, 2F)
            .texOffs(144, 125).addBox(1.04F, -13.25F, -9F, 8F, 4F, 4F)
            .texOffs(0, 142).addBox(-6.15F, -7.2F, -7.04F, 6F, 3F, 4F)
            .texOffs(20, 142).addBox(0.15F, -7.2F, -7.04F, 6F, 3F, 4F)
            .texOffs(40, 142).addBox(-5.835F, -4.05F, -7.04F, 6F, 3F, 4F)
            .texOffs(60, 142).addBox(-0.165F, -4.05F, -7.04F, 6F, 3F, 4F)
            .texOffs(70, 38).addBox(-6.5F, -1.5F, -6F, 13F, 3F, 12F)
            .texOffs(208, 20).addBox(-6.5F, -18F, -0.5F, 13F, 9F, 7F)
            .texOffs(0, 54).addBox(-8.5F, -17F, -0.5F, 17F, 7F, 7F)
            .texOffs(122, 0).addBox(-6.5F, -17F, -2.5F, 13F, 7F, 11F)
            .texOffs(194, 142).addBox(-2.5F, -5.5F, -9.6F, 5F, 5F, 2F)
            .texOffs(66, 68).addBox(-7F, -26F, 6F, 4F, 11F, 2F)
            .texOffs(0, 68).addBox(-6.5F, -26F, 5.5F, 3F, 11F, 3F, new CubeDeformation(0.03F))
            .texOffs(222, 38).addBox(-6F, -26F, 5F, 2F, 11F, 4F)
            .texOffs(20, 155).addBox(-8F, -26.5F, 5.5F, 6F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(232, 125).addBox(-7.5F, -26.5F, 4.5F, 5F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(164, 115).addBox(-6.5F, -26.5F, 4F, 3F, 3F, 6F, new CubeDeformation(0.09F))
            .texOffs(180, 161).addBox(-7.5F, -23.5F, 6F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(178, 155).addBox(-7F, -23.5F, 5F, 4F, 1F, 4F, new CubeDeformation(0.06F))
            .texOffs(74, 155).addBox(-6F, -23.5F, 4.5F, 2F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(194, 155).addBox(-7F, -26.8F, 5F, 4F, 1F, 4F)
            .texOffs(56, 38).addBox(-2.5F, -29F, 6F, 5F, 14F, 2F)
            .texOffs(88, 20).addBox(-2F, -29F, 5F, 4F, 14F, 4F)
            .texOffs(58, 0).addBox(-1F, -29F, 4.5F, 2F, 14F, 5F, new CubeDeformation(0.03F))
            .texOffs(168, 125).addBox(-4F, -29.5F, 5F, 8F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(184, 105).addBox(-3F, -29.5F, 4F, 6F, 4F, 6F, new CubeDeformation(0.06F))
            .texOffs(26, 82).addBox(-2F, -29.5F, 3F, 4F, 4F, 8F, new CubeDeformation(0.09F))
            .texOffs(138, 161).addBox(-3F, -25.5F, 5.5F, 6F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(206, 149).addBox(-2.5F, -25.5F, 4.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(80, 142).addBox(-1.5F, -25.5F, 4F, 3F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(210, 155).addBox(-2F, -29.8F, 5F, 4F, 1F, 4F)
            .texOffs(146, 82).addBox(3F, -25F, 6F, 4F, 10F, 2F)
            .texOffs(78, 68).addBox(3.5F, -25F, 5.5F, 3F, 10F, 3F, new CubeDeformation(0.03F))
            .texOffs(12, 68).addBox(4F, -25F, 5F, 2F, 10F, 4F)
            .texOffs(38, 155).addBox(2F, -25.5F, 5.5F, 6F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(0, 134).addBox(2.5F, -25.5F, 4.5F, 5F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(182, 115).addBox(3.5F, -25.5F, 4F, 3F, 3F, 6F, new CubeDeformation(0.09F))
            .texOffs(194, 161).addBox(2.5F, -22.5F, 6F, 5F, 1F, 2F, new CubeDeformation(0.03F))
            .texOffs(226, 155).addBox(3F, -22.5F, 5F, 4F, 1F, 4F, new CubeDeformation(0.06F))
            .texOffs(88, 155).addBox(4F, -22.5F, 4.5F, 2F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 161).addBox(3F, -25.8F, 5F, 4F, 1F, 4F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(160, 38).addBox(-5F, -11F, -5.5F, 10F, 8F, 7F)
            .texOffs(24, 68).addBox(-7F, -10F, -5.5F, 14F, 6F, 7F)
            .texOffs(104, 20).addBox(-5F, -10F, -7.5F, 10F, 6F, 11F)
            .texOffs(120, 38).addBox(-6F, -5F, -5F, 12F, 7F, 8F, new CubeDeformation(0.03F))
            .texOffs(36, 20).addBox(-7.5F, -6F, -7F, 3F, 8F, 10F, new CubeDeformation(0.06F))
            .texOffs(62, 20).addBox(4.5F, -6F, -7F, 3F, 8F, 10F, new CubeDeformation(0.06F))
            .texOffs(56, 155).addBox(-3F, -9.5F, -9F, 6F, 3F, 3F)
            .texOffs(20, 134).addBox(-2.5F, -10.5F, -9F, 5F, 5F, 3F, new CubeDeformation(0.03F))
            .texOffs(32, 125).addBox(-1.5F, -11F, -9F, 3F, 6F, 3F, new CubeDeformation(0.06F))
            .texOffs(16, 161).addBox(-2F, -10F, -9.9F, 4F, 4F, 1F)
            , PartPose.offset(0F, -13F, -4F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 38).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(136, 54).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(212, 0).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(50, 82).addBox(-3F, 0F, -3F, 6F, 6F, 6F)
            , PartPose.offsetAndRotation(-14.5F, -11F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(208, 105).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F, new CubeDeformation(0.03F))
            .texOffs(218, 68).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.06F))
            .texOffs(72, 105).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.09F))
            .texOffs(142, 155).addBox(-3.5F, -1.5F, -2F, 7F, 3F, 2F, new CubeDeformation(0.12F))
            .texOffs(36, 134).addBox(-3F, -3F, -2F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(44, 125).addBox(-1.5F, -3.5F, -2F, 3F, 7F, 2F, new CubeDeformation(0.06F))
            .texOffs(226, 149).addBox(-4F, -2F, -4F, 8F, 4F, 2F)
            .texOffs(52, 134).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.09F))
            .texOffs(76, 115).addBox(-2F, -4F, -4F, 4F, 8F, 2F)
            .texOffs(96, 149).addBox(-4.5F, -2F, -6F, 9F, 4F, 2F)
            .texOffs(200, 115).addBox(-3.5F, -3.5F, -6F, 7F, 7F, 2F)
            .texOffs(160, 94).addBox(-2F, -4.5F, -6F, 4F, 9F, 2F)
            .texOffs(48, 149).addBox(-5F, -2F, -6.5F, 10F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(228, 105).addBox(-4F, -4F, -6.5F, 8F, 8F, 2F, new CubeDeformation(0.03F))
            .texOffs(158, 82).addBox(-2F, -5F, -6.5F, 4F, 10F, 2F)
            .texOffs(194, 38).addBox(-3.5F, -4F, -10F, 7F, 8F, 7F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(74, 82).addBox(-3F, -1F, -3F, 6F, 6F, 6F)
            .texOffs(100, 105).addBox(-4F, 0F, -3F, 8F, 4F, 6F)
            .texOffs(162, 68).addBox(-3F, 0F, -4F, 6F, 4F, 8F)
            , PartPose.offsetAndRotation(-6.5F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(38, 94).addBox(-3.5F, -1F, -3.5F, 7F, 4F, 7F)
            .texOffs(64, 125).addBox(-3.5F, 1.2F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(100, 115).addBox(-4F, 2F, -4F, 8F, 1F, 8F)
            .texOffs(0, 105).addBox(-4.5F, 2.8F, -4.5F, 9F, 1F, 9F)
            .texOffs(182, 82).addBox(-4.5F, 3F, -5.6F, 9F, 1F, 10F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(28, 38).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(172, 54).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(0, 20).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(98, 82).addBox(-3F, 0F, -3F, 6F, 6F, 6F)
            , PartPose.offsetAndRotation(14.5F, -11F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 115).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F, new CubeDeformation(0.03F))
            .texOffs(0, 82).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.06F))
            .texOffs(128, 105).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.09F))
            .texOffs(160, 155).addBox(-3.5F, -1.5F, -2F, 7F, 3F, 2F, new CubeDeformation(0.12F))
            .texOffs(68, 134).addBox(-3F, -3F, -2F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(54, 125).addBox(-1.5F, -3.5F, -2F, 3F, 7F, 2F, new CubeDeformation(0.06F))
            .texOffs(0, 155).addBox(-4F, -2F, -4F, 8F, 4F, 2F)
            .texOffs(84, 134).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.09F))
            .texOffs(88, 115).addBox(-2F, -4F, -4F, 4F, 8F, 2F)
            .texOffs(118, 149).addBox(-4.5F, -2F, -6F, 9F, 4F, 2F)
            .texOffs(218, 115).addBox(-3.5F, -3.5F, -6F, 7F, 7F, 2F)
            .texOffs(172, 94).addBox(-2F, -4.5F, -6F, 4F, 9F, 2F)
            .texOffs(72, 149).addBox(-5F, -2F, -6.5F, 10F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(20, 115).addBox(-4F, -4F, -6.5F, 8F, 8F, 2F)
            .texOffs(170, 82).addBox(-2F, -5F, -6.5F, 4F, 10F, 2F, new CubeDeformation(0.03F))
            .texOffs(140, 149).addBox(-4.5F, -2F, -7.5F, 9F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(236, 115).addBox(-3.5F, -3.5F, -7.5F, 7F, 7F, 2F, new CubeDeformation(0.09F))
            .texOffs(184, 94).addBox(-2F, -4.5F, -7.5F, 4F, 9F, 2F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, 5F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(122, 82).addBox(-3F, -1F, -3F, 6F, 6F, 6F)
            .texOffs(156, 105).addBox(-4F, 0F, -3F, 8F, 4F, 6F)
            .texOffs(190, 68).addBox(-3F, 0F, -4F, 6F, 4F, 8F)
            , PartPose.offsetAndRotation(6.5F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(66, 94).addBox(-3.5F, -1F, -3.5F, 7F, 4F, 7F)
            .texOffs(92, 125).addBox(-3.5F, 1.2F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(132, 115).addBox(-4F, 2F, -4F, 8F, 1F, 8F)
            .texOffs(36, 105).addBox(-4.5F, 2.8F, -4.5F, 9F, 1F, 9F)
            .texOffs(0, 94).addBox(-4.5F, 3F, -5.6F, 9F, 1F, 10F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(0, 125).addBox(-2F, -3.63F, -2F, 4F, 5F, 4F)
            .texOffs(26, 161).addBox(-1F, -6.6F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3.5F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(98, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-3F, 3.5F, -7.45F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(114, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -7.45F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(130, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(3F, 3.5F, -7.45F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(16, 125).addBox(-2F, -3.63F, -2F, 4F, 5F, 4F)
            .texOffs(34, 161).addBox(-1F, -6.6F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3.5F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(146, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-3F, 3.5F, -7.45F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(162, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -7.45F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(178, 142).addBox(-1F, -0.5F, -3F, 2F, 1F, 6F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(3F, 3.5F, -7.45F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -3F, -9.7F));
        cabeza.addOrReplaceChild("cabeza_p0", CubeListBuilder.create()
            .texOffs(42, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(208, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-4.6F, -4F, -6.8F, 3.142F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_p1", CubeListBuilder.create()
            .texOffs(50, 161).addBox(-1F, -1.65F, -1F, 2F, 3F, 2F)
            .texOffs(212, 161).addBox(-0.5F, -3F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.3F, -4F, -6.8F, 3.142F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_p2", CubeListBuilder.create()
            .texOffs(58, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(216, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -4F, -6.8F, 3.142F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_p3", CubeListBuilder.create()
            .texOffs(66, 161).addBox(-1F, -1.65F, -1F, 2F, 3F, 2F)
            .texOffs(220, 161).addBox(-0.5F, -3F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(2.3F, -4F, -6.8F, 3.142F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_p4", CubeListBuilder.create()
            .texOffs(74, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(224, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(4.6F, -4F, -6.8F, 3.142F, 0F, 0F));
        PartDefinition quijada = cabeza.addOrReplaceChild("quijada", CubeListBuilder.create()
            .texOffs(128, 68).addBox(-4.5F, 0F, -8F, 9F, 4F, 8F)
            .texOffs(196, 94).addBox(-6.5F, 1F, -8F, 13F, 2F, 8F)
            .texOffs(90, 68).addBox(-4.5F, 1F, -9F, 9F, 2F, 10F)
            , PartPose.offsetAndRotation(0F, 1F, 2F, 0.3F, 0F, 0F));
        quijada.addOrReplaceChild("quijada_p0", CubeListBuilder.create()
            .texOffs(82, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(228, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offset(-4.2F, 1F, -8.3F));
        quijada.addOrReplaceChild("quijada_p1", CubeListBuilder.create()
            .texOffs(90, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(232, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offset(-1.4F, 1F, -8.3F));
        quijada.addOrReplaceChild("quijada_p2", CubeListBuilder.create()
            .texOffs(98, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(236, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offset(1.4F, 1F, -8.3F));
        quijada.addOrReplaceChild("quijada_p3", CubeListBuilder.create()
            .texOffs(106, 161).addBox(-1F, -2.2F, -1F, 2F, 3F, 2F)
            .texOffs(240, 161).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offset(4.2F, 1F, -8.3F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(162, 149).addBox(-3.5F, -1F, -2F, 7F, 2F, 4F, new CubeDeformation(0.09F))
            , PartPose.offsetAndRotation(-3.2F, -10.6F, -8F, 0F, 0F, -0.3F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(184, 149).addBox(-3.5F, -1F, -2F, 7F, 2F, 4F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(3.2F, -10.6F, -8F, 0F, 0F, 0.3F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -11F, 0F));
        casco.addOrReplaceChild("casco_p0", CubeListBuilder.create()
            .texOffs(208, 142).addBox(-1.5F, -3.3F, -1.5F, 3F, 4F, 3F)
            .texOffs(114, 161).addBox(-1F, -6F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1.5F, -2F, -0.25F, 0F, 0F));
        casco.addOrReplaceChild("casco_p1", CubeListBuilder.create()
            .texOffs(176, 134).addBox(-1.5F, -3.85F, -1.5F, 3F, 5F, 3F)
            .texOffs(102, 155).addBox(-1F, -7F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-3.5F, 1.5F, 0F, -0.25F, 0F, -0.28F));
        casco.addOrReplaceChild("casco_p2", CubeListBuilder.create()
            .texOffs(188, 134).addBox(-1.5F, -3.85F, -1.5F, 3F, 5F, 3F)
            .texOffs(110, 155).addBox(-1F, -7F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(3.5F, 1.5F, 0F, -0.25F, 0F, 0.28F));
        casco.addOrReplaceChild("casco_p3", CubeListBuilder.create()
            .texOffs(220, 142).addBox(-1.5F, -3.3F, -1.5F, 3F, 4F, 3F)
            .texOffs(122, 161).addBox(-1F, -6F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-5.5F, 1.5F, 3F, -0.25F, 0F, -0.44F));
        casco.addOrReplaceChild("casco_p4", CubeListBuilder.create()
            .texOffs(232, 142).addBox(-1.5F, -3.3F, -1.5F, 3F, 4F, 3F)
            .texOffs(130, 161).addBox(-1F, -6F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(5.5F, 1.5F, 3F, -0.25F, 0F, 0.44F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(48, 54).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(-0.6F, -4.2F, 0F, 0F, 0F, -0.22F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(200, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(118, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -1.8F, 0F, 1.1F, 0F, -0.475F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(208, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(122, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -1.8F, 0F, -0F, 0F, -0.75F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(216, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(126, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-1.8F, -1.8F, 0F, -1.1F, 0F, -0.475F));
        PartDefinition antebrazo_der_k0 = antebrazo_der.addOrReplaceChild("antebrazo_der_k0", CubeListBuilder.create()
            .texOffs(208, 54).addBox(-2.5F, -8F, -3F, 5F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, -3F, -6.5F, -0.25F, 0F, 0F));
        antebrazo_der_k0.addOrReplaceChild("antebrazo_der_k0_k0", CubeListBuilder.create()
            .texOffs(40, 115).addBox(-2F, -5F, -2.5F, 4F, 5F, 5F)
            .texOffs(148, 134).addBox(-1.5F, -8.5F, -1.7F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, -7.5F, 0F, -0.35F, 0F, 0F));
        PartDefinition antebrazo_der_k2 = antebrazo_der.addOrReplaceChild("antebrazo_der_k2", CubeListBuilder.create()
            .texOffs(230, 54).addBox(-2.5F, 0F, -3F, 5F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, 3F, -6.5F, 0.25F, 0F, 0F));
        antebrazo_der_k2.addOrReplaceChild("antebrazo_der_k2_k0", CubeListBuilder.create()
            .texOffs(58, 115).addBox(-2F, 0F, -2.5F, 4F, 5F, 5F)
            .texOffs(162, 134).addBox(-1.5F, 4.5F, -1.7F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, 0.35F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(92, 54).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(0.6F, -4.2F, 0F, 0F, 0F, 0.22F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(224, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(130, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.8F, -1.8F, 0F, 1.1F, 0F, 0.475F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(232, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(134, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.8F, -1.8F, 0F, -0F, 0F, 0.75F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(240, 134).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(138, 155).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.8F, -1.8F, 0F, -1.1F, 0F, 0.475F));
        PartDefinition antebrazo_izq_k0 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k0", CubeListBuilder.create()
            .texOffs(94, 94).addBox(-1.5F, -1.65F, -8F, 3F, 3F, 8F)
            , PartPose.offsetAndRotation(0F, -3.3F, -7.5F, 0.35F, -0F, 0F));
        antebrazo_izq_k0.addOrReplaceChild("antebrazo_izq_k0_k0", CubeListBuilder.create()
            .texOffs(100, 134).addBox(-1F, -1.15F, -6.2F, 2F, 2F, 6F)
            .texOffs(156, 161).addBox(-0.5F, -0.65F, -8.7F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -7F, -0.8F, 0F, 0F));
        PartDefinition antebrazo_izq_k2 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k2", CubeListBuilder.create()
            .texOffs(116, 94).addBox(-1.5F, -1.65F, -8F, 3F, 3F, 8F)
            , PartPose.offsetAndRotation(-2.858F, 1.65F, -7.5F, -0.175F, 0.303F, 0F));
        antebrazo_izq_k2.addOrReplaceChild("antebrazo_izq_k2_k0", CubeListBuilder.create()
            .texOffs(116, 134).addBox(-1F, -1.15F, -6.2F, 2F, 2F, 6F)
            .texOffs(164, 161).addBox(-0.5F, -0.65F, -8.7F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -7F, 0.4F, -0.693F, 0F));
        PartDefinition antebrazo_izq_k4 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k4", CubeListBuilder.create()
            .texOffs(138, 94).addBox(-1.5F, -1.65F, -8F, 3F, 3F, 8F)
            , PartPose.offsetAndRotation(2.858F, 1.65F, -7.5F, -0.175F, -0.303F, 0F));
        antebrazo_izq_k4.addOrReplaceChild("antebrazo_izq_k4_k0", CubeListBuilder.create()
            .texOffs(132, 134).addBox(-1F, -1.15F, -6.2F, 2F, 2F, 6F)
            .texOffs(172, 161).addBox(-0.5F, -0.65F, -8.7F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -7F, 0.4F, 0.693F, 0F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition minero_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-5.5F, -9.5F, -4F, 11F, 10F, 8F)
            .texOffs(196, 0).addBox(-7.5F, -19F, -4F, 15F, 11F, 8F, new CubeDeformation(0.03F))
            .texOffs(0, 43).addBox(-10.5F, -18F, -4F, 21F, 9F, 8F, new CubeDeformation(0.03F))
            .texOffs(126, 0).addBox(-7.5F, -18F, -6F, 15F, 9F, 12F)
            .texOffs(106, 128).addBox(-10.04F, -18.05F, -7.5F, 10F, 8F, 3F)
            .texOffs(132, 128).addBox(0.04F, -18.05F, -7.5F, 10F, 8F, 3F)
            .texOffs(148, 202).addBox(-6.15F, -9.12F, -5.82F, 6F, 3F, 3F)
            .texOffs(166, 202).addBox(0.15F, -9.12F, -5.82F, 6F, 3F, 3F)
            .texOffs(184, 202).addBox(-5.835F, -6.46F, -5.82F, 6F, 3F, 3F)
            .texOffs(202, 202).addBox(-0.165F, -6.46F, -5.82F, 6F, 3F, 3F)
            .texOffs(220, 202).addBox(-5.52F, -3.8F, -5.82F, 6F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(238, 202).addBox(-0.48F, -3.8F, -5.82F, 6F, 3F, 3F, new CubeDeformation(0.06F))
            .texOffs(24, 89).addBox(-6.5F, -1.5F, -5F, 13F, 3F, 10F)
            .texOffs(0, 170).addBox(-4.5F, -8.55F, -8.1F, 9F, 6F, 3F)
            .texOffs(196, 179).addBox(-3F, -16.5F, -11F, 6F, 6F, 2F)
            .texOffs(98, 0).addBox(-7.5F, -33F, 9F, 5F, 20F, 2F)
            .texOffs(46, 0).addBox(-7F, -33F, 8F, 4F, 20F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-6F, -33F, 7.5F, 2F, 20F, 5F, new CubeDeformation(0.06F))
            .texOffs(52, 150).addBox(-9F, -33.5F, 8F, 8F, 6F, 4F, new CubeDeformation(0.03F))
            .texOffs(26, 116).addBox(-8F, -33.5F, 7F, 6F, 6F, 6F, new CubeDeformation(0.06F))
            .texOffs(194, 75).addBox(-7F, -33.5F, 6F, 4F, 6F, 8F, new CubeDeformation(0.09F))
            .texOffs(222, 208).addBox(-8F, -27.5F, 8.5F, 6F, 1F, 3F)
            .texOffs(48, 202).addBox(-7.5F, -27.5F, 7.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(104, 195).addBox(-6.5F, -27.5F, 7F, 3F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(166, 208).addBox(-7F, -33.8F, 8F, 4F, 1F, 4F)
            .texOffs(242, 0).addBox(2.5F, -30F, 9F, 5F, 17F, 2F)
            .texOffs(180, 0).addBox(3F, -30F, 8F, 4F, 17F, 4F, new CubeDeformation(0.03F))
            .texOffs(112, 0).addBox(4F, -30F, 7.5F, 2F, 17F, 5F, new CubeDeformation(0.06F))
            .texOffs(24, 170).addBox(1F, -30.5F, 8F, 8F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(158, 128).addBox(2F, -30.5F, 7F, 6F, 5F, 6F, new CubeDeformation(0.06F))
            .texOffs(142, 89).addBox(3F, -30.5F, 6F, 4F, 5F, 8F, new CubeDeformation(0.09F))
            .texOffs(0, 214).addBox(2F, -25.5F, 8.5F, 6F, 1F, 3F)
            .texOffs(68, 202).addBox(2.5F, -25.5F, 7.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(122, 195).addBox(3.5F, -25.5F, 7F, 3F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(182, 208).addBox(3F, -30.8F, 8F, 4F, 1F, 4F)
            , PartPose.offset(0F, 8.006F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(108, 89).addBox(-4.5F, -3F, -3F, 9F, 5F, 8F, new CubeDeformation(0.03F))
            .texOffs(0, 128).addBox(-6.5F, -2F, -3F, 13F, 3F, 8F)
            .texOffs(70, 89).addBox(-4.5F, -2F, -4F, 9F, 3F, 10F)
            .texOffs(176, 25).addBox(-3.5F, -10F, -5F, 7F, 10F, 8F)
            .texOffs(106, 43).addBox(-5.5F, -9F, -5F, 11F, 8F, 8F)
            .texOffs(110, 25).addBox(-3.5F, -9F, -6F, 7F, 8F, 10F)
            .texOffs(176, 60).addBox(-3.5F, -11F, -6F, 7F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(62, 214).addBox(-4.5F, -6.5F, -6.8F, 9F, 2F, 1F)
            .texOffs(214, 208).addBox(-0.5F, -5F, -6.8F, 1F, 4F, 1F, new CubeDeformation(0.03F))
            .texOffs(212, 195).addBox(-4F, -0.5F, -7F, 8F, 2F, 4F)
            .texOffs(88, 202).addBox(-3F, 1.1F, -7.4F, 6F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 208).addBox(-1.5F, 2.7F, -7.8F, 3F, 2F, 4F)
            , PartPose.offset(0F, -18F, -3F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(144, 43).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(212, 60).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(38, 25).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(58, 43).addBox(-3F, 0F, -3F, 6F, 11F, 6F)
            .texOffs(120, 170).addBox(-5F, -8F, -2F, 10F, 4F, 4F)
            .texOffs(164, 103).addBox(-4F, -8F, -4F, 8F, 4F, 8F)
            .texOffs(138, 75).addBox(-2F, -8F, -5F, 4F, 4F, 10F)
            .texOffs(52, 179).addBox(-4F, -11F, -2F, 8F, 4F, 4F)
            .texOffs(76, 150).addBox(-3F, -11F, -3F, 6F, 4F, 6F)
            .texOffs(50, 116).addBox(-2F, -11F, -4F, 4F, 4F, 8F)
            .texOffs(114, 208).addBox(-4.5F, -12F, -2F, 9F, 1F, 4F)
            .texOffs(148, 170).addBox(-3.5F, -12F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(0, 150).addBox(-2F, -12F, -4.5F, 4F, 1F, 9F, new CubeDeformation(0.06F))
            .texOffs(108, 202).addBox(-2.5F, -12.3F, -2.5F, 5F, 1F, 5F)
            , PartPose.offsetAndRotation(-15.5F, -14F, 0F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(124, 150).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(228, 103).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(200, 139).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(60, 195).addBox(-3.5F, -1.5F, -3F, 7F, 3F, 4F, new CubeDeformation(0.09F))
            .texOffs(144, 150).addBox(-3F, -3F, -3F, 6F, 6F, 4F, new CubeDeformation(0.06F))
            .texOffs(88, 139).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(76, 179).addBox(-4F, -2F, -6F, 8F, 4F, 4F)
            .texOffs(164, 150).addBox(-3F, -3F, -6F, 6F, 6F, 4F, new CubeDeformation(0.09F))
            .texOffs(146, 116).addBox(-2F, -4F, -6F, 4F, 8F, 4F)
            .texOffs(0, 179).addBox(-4.5F, -2F, -9F, 9F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(182, 128).addBox(-3.5F, -3.5F, -9F, 7F, 7F, 4F)
            .texOffs(236, 89).addBox(-2F, -4.5F, -9F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 202).addBox(-5F, -2F, -9.5F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(184, 150).addBox(-4F, -4F, -9.5F, 8F, 8F, 2F)
            .texOffs(206, 116).addBox(-2F, -5F, -9.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 10F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(48, 60).addBox(-2.5F, -1F, -2.5F, 5F, 10F, 5F)
            .texOffs(166, 89).addBox(-3.5F, 0F, -2.5F, 7F, 8F, 5F)
            .texOffs(0, 60).addBox(-2.5F, 0F, -3.5F, 5F, 8F, 7F)
            , PartPose.offsetAndRotation(-6.5F, 8.006F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(218, 75).addBox(-3F, -1F, -3F, 6F, 8F, 6F)
            .texOffs(100, 179).addBox(-3F, 2.4F, -3F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(190, 160).addBox(-3.5F, 4F, -3.5F, 7F, 2F, 7F)
            .texOffs(136, 139).addBox(-4F, 5.6F, -4F, 8F, 2F, 8F)
            .texOffs(42, 128).addBox(-4F, 5F, -4.6F, 8F, 3F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(172, 43).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(0, 75).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(74, 25).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(82, 43).addBox(-3F, 0F, -3F, 6F, 11F, 6F)
            .texOffs(176, 170).addBox(-5F, -8F, -2F, 10F, 4F, 4F)
            .texOffs(196, 103).addBox(-4F, -8F, -4F, 8F, 4F, 8F)
            .texOffs(166, 75).addBox(-2F, -8F, -5F, 4F, 4F, 10F)
            .texOffs(124, 179).addBox(-4F, -11F, -2F, 8F, 4F, 4F)
            .texOffs(100, 150).addBox(-3F, -11F, -3F, 6F, 4F, 6F)
            .texOffs(74, 116).addBox(-2F, -11F, -4F, 4F, 4F, 8F)
            .texOffs(140, 208).addBox(-4.5F, -12F, -2F, 9F, 1F, 4F)
            .texOffs(204, 170).addBox(-3.5F, -12F, -3.5F, 7F, 1F, 7F, new CubeDeformation(0.03F))
            .texOffs(26, 150).addBox(-2F, -12F, -4.5F, 4F, 1F, 9F, new CubeDeformation(0.06F))
            .texOffs(128, 202).addBox(-2.5F, -12.3F, -2.5F, 5F, 1F, 5F)
            , PartPose.offsetAndRotation(15.5F, -14F, 0F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(204, 150).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(0, 116).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(228, 139).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(82, 195).addBox(-3.5F, -1.5F, -3F, 7F, 3F, 4F, new CubeDeformation(0.09F))
            .texOffs(224, 150).addBox(-3F, -3F, -3F, 6F, 6F, 4F, new CubeDeformation(0.06F))
            .texOffs(102, 139).addBox(-1.5F, -3.5F, -3F, 3F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(148, 179).addBox(-4F, -2F, -6F, 8F, 4F, 4F)
            .texOffs(0, 160).addBox(-3F, -3F, -6F, 6F, 6F, 4F, new CubeDeformation(0.09F))
            .texOffs(162, 116).addBox(-2F, -4F, -6F, 4F, 8F, 4F)
            .texOffs(26, 179).addBox(-4.5F, -2F, -9F, 9F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(204, 128).addBox(-3.5F, -3.5F, -9F, 7F, 7F, 4F)
            .texOffs(0, 103).addBox(-2F, -4.5F, -9F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            .texOffs(24, 202).addBox(-5F, -2F, -9.5F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(20, 160).addBox(-4F, -4F, -9.5F, 8F, 8F, 2F)
            .texOffs(218, 116).addBox(-2F, -5F, -9.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            .texOffs(144, 25).addBox(-5.5F, -6F, -15.6F, 11F, 13F, 5F)
            .texOffs(62, 0).addBox(-4.5F, -6F, -17.6F, 9F, 13F, 9F, new CubeDeformation(0.03F))
            .texOffs(14, 0).addBox(-2.5F, -6F, -18.6F, 5F, 13F, 11F, new CubeDeformation(0.06F))
            .texOffs(170, 187).addBox(-6F, -6F, -15.6F, 12F, 2F, 5F, new CubeDeformation(0.09F))
            .texOffs(44, 103).addBox(-5F, -6F, -18.1F, 10F, 2F, 10F, new CubeDeformation(0.12F))
            .texOffs(36, 75).addBox(-2.5F, -6F, -19.1F, 5F, 2F, 12F, new CubeDeformation(0.15F))
            .texOffs(204, 187).addBox(-6F, 5F, -15.6F, 12F, 2F, 5F, new CubeDeformation(0.09F))
            .texOffs(84, 103).addBox(-5F, 5F, -18.1F, 10F, 2F, 10F, new CubeDeformation(0.12F))
            .texOffs(70, 75).addBox(-2.5F, 5F, -19.1F, 5F, 2F, 12F, new CubeDeformation(0.15F))
            .texOffs(0, 195).addBox(-6F, -0.5F, -15.6F, 12F, 2F, 5F, new CubeDeformation(0.03F))
            .texOffs(124, 103).addBox(-5F, -0.5F, -18.1F, 10F, 2F, 10F, new CubeDeformation(0.09F))
            .texOffs(104, 75).addBox(-2.5F, -0.5F, -19.1F, 5F, 2F, 12F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 10F, 0F, 0.5F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(68, 60).addBox(-2.5F, -1F, -2.5F, 5F, 10F, 5F)
            .texOffs(190, 89).addBox(-3.5F, 0F, -2.5F, 7F, 8F, 5F)
            .texOffs(24, 60).addBox(-2.5F, 0F, -3.5F, 5F, 8F, 7F)
            , PartPose.offsetAndRotation(6.5F, 8.006F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 89).addBox(-3F, -1F, -3F, 6F, 8F, 6F)
            .texOffs(172, 179).addBox(-3F, 2.4F, -3F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(218, 160).addBox(-3.5F, 4F, -3.5F, 7F, 2F, 7F)
            .texOffs(168, 139).addBox(-4F, 5.6F, -4F, 8F, 2F, 8F)
            .texOffs(74, 128).addBox(-4F, 5F, -4.6F, 8F, 3F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(168, 195).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(198, 208).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(0, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 6.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(14, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 6.5F, -6.6F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(28, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 6.5F, -6.6F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(180, 195).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(206, 208).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(42, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 6.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(56, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 6.5F, -6.6F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(70, 187).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 6.5F, -6.6F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -13.5F, -11.1F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(158, 160).addBox(-3F, -4F, -1F, 6F, 8F, 2F)
            , PartPose.offsetAndRotation(-6F, 4F, -5F, -0.12F, 0F, 0.14F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(174, 160).addBox(-3F, -4F, -1F, 6F, 8F, 2F)
            , PartPose.offsetAndRotation(6F, 4F, -5F, -0.12F, 0F, -0.14F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(16, 103).addBox(-2.5F, -5.5F, -1F, 5F, 11F, 2F)
            , PartPose.offsetAndRotation(0F, 5.5F, -6.5F, -0.08F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(18, 214).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(-3.2F, -7.4F, -6.5F, 0F, 0F, -0.28F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(98, 187).addBox(-2F, -3F, -1F, 4F, 6F, 2F)
            , PartPose.offsetAndRotation(-3F, -1F, -5.8F, 0F, 0F, -0.2F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(34, 214).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(3.2F, -7.4F, -6.5F, 0F, 0F, 0.28F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(110, 187).addBox(-2F, -3F, -1F, 4F, 6F, 2F)
            , PartPose.offsetAndRotation(3F, -1F, -5.8F, 0F, 0F, 0.2F));
        PartDefinition casco = cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            , PartPose.offset(0F, -9F, 0F));
        PartDefinition casco_k0 = casco.addOrReplaceChild("casco_k0", CubeListBuilder.create()
            .texOffs(178, 116).addBox(-1.5F, -7F, -2F, 3F, 8F, 4F)
            , PartPose.offsetAndRotation(-5F, 2F, 1F, 0.15F, 0F, -0.75F));
        casco_k0.addOrReplaceChild("casco_k0_k0", CubeListBuilder.create()
            .texOffs(116, 139).addBox(-1F, -7.5F, -1.5F, 2F, 8F, 3F)
            .texOffs(200, 195).addBox(-0.5F, -11.5F, -0.5F, 1F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -6.5F, 0F, 0.25F, 0F, 0.75F));
        PartDefinition casco_k2 = casco.addOrReplaceChild("casco_k2", CubeListBuilder.create()
            .texOffs(192, 116).addBox(-1.5F, -7F, -2F, 3F, 8F, 4F)
            , PartPose.offsetAndRotation(5F, 2F, 1F, 0.15F, 0F, 0.75F));
        casco_k2.addOrReplaceChild("casco_k2_k0", CubeListBuilder.create()
            .texOffs(126, 139).addBox(-1F, -7.5F, -1.5F, 2F, 8F, 3F)
            .texOffs(206, 195).addBox(-0.5F, -11.5F, -0.5F, 1F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -6.5F, 0F, 0.25F, 0F, -0.75F));
        casco.addOrReplaceChild("casco_p0", CubeListBuilder.create()
            .texOffs(192, 195).addBox(-1F, -3.85F, -1F, 2F, 5F, 2F)
            .texOffs(218, 208).addBox(-0.5F, -7F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -4F, -0.3F, 0F, 0F));
        casco.addOrReplaceChild("casco_p1", CubeListBuilder.create()
            .texOffs(74, 208).addBox(-1F, -3.3F, -1F, 2F, 4F, 2F)
            .texOffs(58, 214).addBox(-0.5F, -6F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, -0.5F, -0.6F, 0F, 0F));
        casco.addOrReplaceChild("casco_p2", CubeListBuilder.create()
            .texOffs(82, 208).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(82, 214).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -1F, 3F, -0.9F, 0F, 0F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(88, 60).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(-0.6F, -4.2F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(34, 195).addBox(-5.5F, -2.5F, -1F, 11F, 5F, 2F)
            .texOffs(226, 128).addBox(-4.5F, -4.5F, -1F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(30, 103).addBox(-2.5F, -5.5F, -1F, 5F, 11F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -9.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(98, 116).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -2.2F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(122, 116).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2.2F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.6F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(0, 139).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(22, 139).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(44, 139).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F)
            , PartPose.offset(0F, 0F, -5.4F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(66, 139).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5.4F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.8F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(40, 160).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(60, 160).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(48, 170).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -8.6F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(66, 170).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8.6F, 0F, 0F, 0.785F));
        PartDefinition broca_f6 = broca.addOrReplaceChild("broca_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -9F, 0.24F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d0", CubeListBuilder.create()
            .texOffs(212, 179).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d1", CubeListBuilder.create()
            .texOffs(228, 179).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d6", CubeListBuilder.create()
            .texOffs(140, 195).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -11.8F));
        broca.addOrReplaceChild("broca_d7", CubeListBuilder.create()
            .texOffs(154, 195).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -11.8F, 0F, 0F, 0.785F));
        PartDefinition broca_f9 = broca.addOrReplaceChild("broca_f9", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -12.2F, 0.24F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d0", CubeListBuilder.create()
            .texOffs(14, 208).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d1", CubeListBuilder.create()
            .texOffs(26, 208).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d8", CubeListBuilder.create()
            .texOffs(38, 208).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -15F));
        broca.addOrReplaceChild("broca_d9", CubeListBuilder.create()
            .texOffs(50, 214).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -17.5F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_p0", CubeListBuilder.create()
            .texOffs(122, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(90, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-3F, -3F, 0F, -0.9F, 0F, -1.2F));
        brazo_der.addOrReplaceChild("brazo_der_p1", CubeListBuilder.create()
            .texOffs(130, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(94, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-3F, -3F, 0F, 0F, 0F, -1.2F));
        brazo_der.addOrReplaceChild("brazo_der_p2", CubeListBuilder.create()
            .texOffs(138, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(98, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-3F, -3F, 0F, 0.9F, 0F, -1.2F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(132, 60).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(0.6F, -4.2F, 0F, 0F, 0F, 0.22F));
        PartDefinition antebrazo_izq_k0 = antebrazo_izq.addOrReplaceChild("antebrazo_izq_k0", CubeListBuilder.create()
            .texOffs(214, 89).addBox(-2.5F, -7F, -3F, 5F, 7F, 6F)
            , PartPose.offsetAndRotation(0F, -6F, -13.1F, -0.25F, 0F, 0F));
        antebrazo_izq_k0.addOrReplaceChild("antebrazo_izq_k0_k0", CubeListBuilder.create()
            .texOffs(140, 160).addBox(-2F, -5F, -2.5F, 4F, 5F, 5F)
            .texOffs(84, 187).addBox(-1.5F, -8.5F, -1.7F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, -6.5F, 0F, -0.35F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_p0", CubeListBuilder.create()
            .texOffs(146, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(102, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(3F, -3F, 0F, -0.9F, 0F, 1.2F));
        brazo_izq.addOrReplaceChild("brazo_izq_p1", CubeListBuilder.create()
            .texOffs(154, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(106, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(3F, -3F, 0F, 0F, 0F, 1.2F));
        brazo_izq.addOrReplaceChild("brazo_izq_p2", CubeListBuilder.create()
            .texOffs(162, 187).addBox(-1F, -5.5F, -1F, 2F, 6F, 2F)
            .texOffs(110, 208).addBox(-0.5F, -10F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(3F, -3F, 0F, 0.9F, 0F, 1.2F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(200, 43).addBox(-7.5F, 0F, 0F, 15F, 9F, 6F)
            .texOffs(84, 170).addBox(-6.5F, -1.4F, 0.5F, 13F, 3F, 5F)
            , PartPose.offset(0F, -10F, 9F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(80, 160).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(3.018F, -1.289F, 3.005F, 0.295F, 1.305F, 0.202F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(50, 208).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-2.306F, -1.586F, 3.673F, 0.665F, 0.212F, 0.256F));
        cesta.addOrReplaceChild("cesta_d2", CubeListBuilder.create()
            .texOffs(62, 208).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-3.17F, -1.489F, 2.804F, 0.331F, 0.06F, 0.456F));
        cesta.addOrReplaceChild("cesta_d3", CubeListBuilder.create()
            .texOffs(100, 160).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(-1.781F, -1.173F, 2.963F, 0.058F, 1.124F, 0.47F));
        cesta.addOrReplaceChild("cesta_d4", CubeListBuilder.create()
            .texOffs(120, 160).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(-1.456F, -1.272F, 3.045F, 0.685F, 1.279F, 0.217F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition barrenero_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(22, 20).addBox(-2.5F, -2.5F, -2F, 5F, 4F, 4F)
            .texOffs(20, 10).addBox(-4.5F, -5F, -3F, 9F, 3F, 6F)
            .texOffs(14, 64).addBox(-4.16F, -4.75F, -4F, 4F, 2F, 2F)
            .texOffs(26, 64).addBox(0.16F, -4.75F, -4F, 4F, 2F, 2F)
            .texOffs(0, 20).addBox(-3F, -1.5F, -2.5F, 6F, 3F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 59).addBox(-2F, -3.5F, -4.2F, 4F, 4F, 1F)
            .texOffs(50, 10).addBox(-3.5F, -5.6F, -0.7F, 7F, 3F, 5F)
            .texOffs(76, 59).addBox(-2.5F, -5F, 4.2F, 5F, 2F, 2F)
            .texOffs(18, 42).addBox(-2F, -6F, 4.2F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(94, 35).addBox(-1F, -6.5F, 4.2F, 2F, 5F, 2F, new CubeDeformation(0.06F))
            .texOffs(62, 64).addBox(-1.5F, -5.5F, 5.3F, 3F, 3F, 1F)
            , PartPose.offset(0F, 19.602F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(58, 20).addBox(-2F, -4.25F, -3.25F, 4F, 5F, 3F)
            .texOffs(0, 42).addBox(-3F, -3.25F, -3.25F, 6F, 3F, 3F)
            .texOffs(40, 20).addBox(-2F, -3.25F, -4.25F, 4F, 3F, 5F)
            .texOffs(112, 54).addBox(-2F, -2.25F, -5.65F, 4F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(40, 68).addBox(-2F, 0.4F, -4.35F, 4F, 1F, 2F)
            .texOffs(76, 68).addBox(-1.5F, 1.05F, -4.95F, 3F, 1F, 2F)
            , PartPose.offset(0F, -3.5F, -2F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-2.5F, -1.4F, -2.5F, 5F, 5F, 5F)
            .texOffs(74, 10).addBox(-3.5F, -0.4F, -2.5F, 7F, 3F, 5F)
            .texOffs(56, 0).addBox(-2.5F, -0.4F, -3.5F, 5F, 3F, 7F)
            .texOffs(30, 59).addBox(-1F, 0F, -1F, 2F, 3F, 2F)
            .texOffs(26, 72).addBox(-4F, -0.6F, -3.1F, 1F, 1F, 1F)
            .texOffs(30, 72).addBox(-4F, -0.6F, -0.5F, 1F, 1F, 1F)
            .texOffs(34, 72).addBox(-4F, -0.6F, 2.1F, 1F, 1F, 1F)
            .texOffs(38, 72).addBox(-4F, 1.8F, -3.1F, 1F, 1F, 1F)
            .texOffs(42, 72).addBox(-4F, 1.8F, -0.5F, 1F, 1F, 1F)
            .texOffs(46, 72).addBox(-4F, 1.8F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-6F, -2.4F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(30, 42).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(70, 64).addBox(-1.5F, -1.5F, -0.667F, 3F, 3F, 1F)
            .texOffs(86, 68).addBox(-2F, -1F, -1.333F, 4F, 2F, 1F)
            .texOffs(78, 64).addBox(-1.5F, -1.5F, -1.333F, 3F, 3F, 1F, new CubeDeformation(0.03F))
            .texOffs(46, 59).addBox(-1F, -2F, -1.333F, 2F, 4F, 1F)
            .texOffs(52, 68).addBox(-2.5F, -1F, -2F, 5F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(10, 59).addBox(-2F, -2F, -2F, 4F, 4F, 1F)
            .texOffs(108, 48).addBox(-1F, -2.5F, -2F, 2F, 5F, 1F)
            .texOffs(90, 59).addBox(-3F, -1.5F, -2.5F, 6F, 3F, 1F)
            .texOffs(42, 42).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            .texOffs(102, 35).addBox(-1.5F, -3F, -2.5F, 3F, 6F, 1F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(70, 35).addBox(-1.5F, -1F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-2.75F, 19.602F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(86, 64).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            .texOffs(106, 68).addBox(-1F, 0.6F, -1F, 2F, 1F, 2F)
            .texOffs(38, 64).addBox(-1.5F, 1F, -1.5F, 3F, 1F, 3F)
            .texOffs(0, 54).addBox(-2F, 1.4F, -2F, 4F, 1F, 4F)
            .texOffs(16, 54).addBox(-2F, 1F, -2.6F, 4F, 1F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-2.5F, -1.4F, -2.5F, 5F, 5F, 5F)
            .texOffs(98, 10).addBox(-3.5F, -0.4F, -2.5F, 7F, 3F, 5F)
            .texOffs(80, 0).addBox(-2.5F, -0.4F, -3.5F, 5F, 3F, 7F)
            .texOffs(38, 59).addBox(-1F, 0F, -1F, 2F, 3F, 2F)
            .texOffs(50, 72).addBox(3F, -0.6F, -3.1F, 1F, 1F, 1F)
            .texOffs(54, 72).addBox(3F, -0.6F, -0.5F, 1F, 1F, 1F)
            .texOffs(58, 72).addBox(3F, -0.6F, 2.1F, 1F, 1F, 1F)
            .texOffs(62, 72).addBox(3F, 1.8F, -3.1F, 1F, 1F, 1F)
            .texOffs(66, 72).addBox(3F, 1.8F, -0.5F, 1F, 1F, 1F)
            .texOffs(70, 72).addBox(3F, 1.8F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(6F, -2.4F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(54, 42).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(94, 64).addBox(-1.5F, -1.5F, -0.667F, 3F, 3F, 1F)
            .texOffs(96, 68).addBox(-2F, -1F, -1.333F, 4F, 2F, 1F)
            .texOffs(102, 64).addBox(-1.5F, -1.5F, -1.333F, 3F, 3F, 1F, new CubeDeformation(0.03F))
            .texOffs(52, 59).addBox(-1F, -2F, -1.333F, 2F, 4F, 1F)
            .texOffs(64, 68).addBox(-2.5F, -1F, -2F, 5F, 2F, 1F, new CubeDeformation(0.03F))
            .texOffs(20, 59).addBox(-2F, -2F, -2F, 4F, 4F, 1F)
            .texOffs(114, 48).addBox(-1F, -2.5F, -2F, 2F, 5F, 1F)
            .texOffs(104, 59).addBox(-3F, -1.5F, -2.5F, 6F, 3F, 1F)
            .texOffs(66, 42).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            .texOffs(110, 35).addBox(-1.5F, -3F, -2.5F, 3F, 6F, 1F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(82, 35).addBox(-1.5F, -1F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(2.75F, 19.602F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(110, 64).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            .texOffs(114, 68).addBox(-1F, 0.6F, -1F, 2F, 1F, 2F)
            .texOffs(50, 64).addBox(-1.5F, 1F, -1.5F, 3F, 1F, 3F)
            .texOffs(32, 54).addBox(-2F, 1.4F, -2F, 4F, 1F, 4F)
            .texOffs(48, 54).addBox(-2F, 1F, -2.6F, 4F, 1F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(18, 72).addBox(-0.5F, -1.43F, -0.5F, 1F, 2F, 1F)
            .texOffs(74, 72).addBox(-0.5F, -2.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(122, 68).addBox(-0.5F, -0.5F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(-1F, 1.5F, -3.2F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(0, 72).addBox(-0.5F, -0.5F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(1F, 1.5F, -3.2F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(22, 72).addBox(-0.5F, -1.43F, -0.5F, 1F, 2F, 1F)
            .texOffs(78, 72).addBox(-0.5F, -2.6F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(6, 72).addBox(-0.5F, -0.5F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(-1F, 1.5F, -3.2F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(12, 72).addBox(-0.5F, -0.5F, -1F, 1F, 1F, 2F)
            , PartPose.offsetAndRotation(1F, 1.5F, -3.2F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -1.5F, -4.3F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(58, 59).addBox(-3F, -0.5F, -1.5F, 6F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -2.5F, -5.05F, 0.15F, 0F, 0F));
        PartDefinition craneo = cabeza.addOrReplaceChild("craneo", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-2.5F, -1F, -1.75F, 5F, 2F, 2F)
            .texOffs(78, 42).addBox(-2F, -2F, -1.75F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(118, 35).addBox(-1F, -2.5F, -1.75F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -3.5F, -1.75F, -0.85F, 0F, 0F));
        PartDefinition broca_cabeza = craneo.addOrReplaceChild("broca_cabeza", CubeListBuilder.create()
            .texOffs(64, 54).addBox(-3F, -1.5F, -1F, 6F, 3F, 2F)
            .texOffs(102, 20).addBox(-2.5F, -2.5F, -1F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 20).addBox(-1.5F, -3F, -1F, 3F, 6F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -1.75F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d0", CubeListBuilder.create()
            .texOffs(0, 28).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offset(0F, 0F, -1.367F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d1", CubeListBuilder.create()
            .texOffs(14, 28).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -1.367F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f0 = broca_cabeza.addOrReplaceChild("broca_cabeza_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -1.933F, 0.24F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d0", CubeListBuilder.create()
            .texOffs(28, 28).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d1", CubeListBuilder.create()
            .texOffs(42, 28).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d2", CubeListBuilder.create()
            .texOffs(90, 42).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offset(0F, 0F, -3.233F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d3", CubeListBuilder.create()
            .texOffs(102, 42).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -3.233F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f3 = broca_cabeza.addOrReplaceChild("broca_cabeza_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -3.8F, 0.24F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d0", CubeListBuilder.create()
            .texOffs(114, 42).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d1", CubeListBuilder.create()
            .texOffs(0, 48).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d4", CubeListBuilder.create()
            .texOffs(118, 64).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offset(0F, 0F, -5.1F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d5", CubeListBuilder.create()
            .texOffs(0, 68).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -7.1F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3F, -1F, -4F, 6F, 2F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.6F, -1.4F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(80, 54).addBox(-3F, -1.5F, -1F, 6F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(56, 28).addBox(-2.5F, -2.5F, -1F, 5F, 5F, 2F, new CubeDeformation(0.09F))
            .texOffs(82, 20).addBox(-1.5F, -3F, -1F, 3F, 6F, 2F, new CubeDeformation(0.12F))
            , PartPose.offset(0F, 0F, -2.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(70, 28).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offset(0F, 0F, -1.833F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(84, 28).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -1.833F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.167F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(98, 28).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(112, 28).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(12, 48).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offset(0F, 0F, -4.167F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(24, 48).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -4.167F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -4.5F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(36, 48).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(48, 48).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(8, 68).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offset(0F, 0F, -6.5F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(16, 68).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(28, 0).addBox(-3F, -1F, -4F, 6F, 2F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0.6F, -1.4F, 0F, 0F, 0F, 0.22F));
        PartDefinition broca_izq = antebrazo_izq.addOrReplaceChild("broca_izq", CubeListBuilder.create()
            .texOffs(96, 54).addBox(-3F, -1.5F, -1F, 6F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(0, 35).addBox(-2.5F, -2.5F, -1F, 5F, 5F, 2F, new CubeDeformation(0.09F))
            .texOffs(92, 20).addBox(-1.5F, -3F, -1F, 3F, 6F, 2F, new CubeDeformation(0.12F))
            , PartPose.offset(0F, 0F, -2.5F));
        broca_izq.addOrReplaceChild("broca_izq_d0", CubeListBuilder.create()
            .texOffs(14, 35).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offset(0F, 0F, -1.833F));
        broca_izq.addOrReplaceChild("broca_izq_d1", CubeListBuilder.create()
            .texOffs(28, 35).addBox(-2F, -2F, -1.5F, 4F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -1.833F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f0 = broca_izq.addOrReplaceChild("broca_izq_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.167F, 0.24F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d0", CubeListBuilder.create()
            .texOffs(42, 35).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d1", CubeListBuilder.create()
            .texOffs(56, 35).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d2", CubeListBuilder.create()
            .texOffs(60, 48).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offset(0F, 0F, -4.167F));
        broca_izq.addOrReplaceChild("broca_izq_d3", CubeListBuilder.create()
            .texOffs(72, 48).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -4.167F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f3 = broca_izq.addOrReplaceChild("broca_izq_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -4.5F, 0.24F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d0", CubeListBuilder.create()
            .texOffs(84, 48).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d1", CubeListBuilder.create()
            .texOffs(96, 48).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d4", CubeListBuilder.create()
            .texOffs(24, 68).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offset(0F, 0F, -6.5F));
        broca_izq.addOrReplaceChild("broca_izq_d5", CubeListBuilder.create()
            .texOffs(32, 68).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0F, 0F, 0.785F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition barrenero_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(220, 0).addBox(-2.5F, -6F, -2F, 5F, 7F, 4F)
            .texOffs(196, 0).addBox(-4F, -12F, -2F, 8F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(160, 12).addBox(-5F, -11F, -2F, 10F, 5F, 4F)
            .texOffs(168, 0).addBox(-4F, -11F, -3F, 8F, 5F, 6F)
            .texOffs(182, 31).addBox(-4.9F, -11.4F, -4F, 5F, 5F, 2F)
            .texOffs(196, 31).addBox(-0.1F, -11.4F, -4F, 5F, 5F, 2F)
            .texOffs(174, 57).addBox(-3F, -5.76F, -3.16F, 3F, 2F, 2F)
            .texOffs(184, 57).addBox(0F, -5.76F, -3.16F, 3F, 2F, 2F)
            .texOffs(194, 57).addBox(-2.85F, -4.08F, -3.16F, 3F, 2F, 2F)
            .texOffs(204, 57).addBox(-0.15F, -4.08F, -3.16F, 3F, 2F, 2F)
            .texOffs(214, 57).addBox(-2.7F, -2.4F, -3.16F, 3F, 2F, 2F)
            .texOffs(224, 57).addBox(-0.3F, -2.4F, -3.16F, 3F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(48, 22).addBox(-3F, -1.5F, -2.5F, 6F, 3F, 5F)
            .texOffs(118, 52).addBox(-2F, -7.76F, -5F, 4F, 4F, 1F)
            .texOffs(100, 12).addBox(-3F, -13.44F, 0.3F, 6F, 7F, 3F)
            .texOffs(70, 22).addBox(-4F, -12.44F, 0.3F, 8F, 5F, 3F, new CubeDeformation(0.06F))
            .texOffs(56, 12).addBox(-3F, -12.44F, -0.7F, 6F, 5F, 5F)
            .texOffs(48, 57).addBox(-2.5F, -10.6F, 4.2F, 5F, 2F, 2F)
            .texOffs(232, 39).addBox(-2F, -11.6F, 4.2F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(108, 39).addBox(-1F, -12.1F, 4.2F, 2F, 5F, 2F, new CubeDeformation(0.06F))
            .texOffs(234, 57).addBox(-1.5F, -11.1F, 5.3F, 3F, 3F, 1F)
            .texOffs(134, 31).addBox(-3.8F, -16.8F, 2.6F, 2F, 6F, 2F)
            .texOffs(94, 52).addBox(-4.3F, -17.3F, 2.1F, 3F, 2F, 3F)
            .texOffs(90, 57).addBox(-4.3F, -15.3F, 2.1F, 3F, 1F, 3F)
            .texOffs(16, 61).addBox(-3.8F, -17.6F, 2.6F, 2F, 1F, 2F)
            .texOffs(142, 31).addBox(1.8F, -16.8F, 2.6F, 2F, 6F, 2F)
            .texOffs(106, 52).addBox(1.3F, -17.3F, 2.1F, 3F, 2F, 3F)
            .texOffs(102, 57).addBox(1.3F, -15.3F, 2.1F, 3F, 1F, 3F)
            .texOffs(24, 61).addBox(1.8F, -17.6F, 2.6F, 2F, 1F, 2F)
            , PartPose.offset(0F, 15.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(118, 12).addBox(-2.5F, -5.1F, -3.9F, 5F, 6F, 4F)
            .texOffs(92, 22).addBox(-3.5F, -4.1F, -3.9F, 7F, 4F, 4F)
            .texOffs(78, 12).addBox(-2.5F, -4.1F, -4.9F, 5F, 4F, 6F)
            .texOffs(80, 52).addBox(-2.5F, -2.7F, -6.3F, 5F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(0, 57).addBox(-2.5F, 0.48F, -5.32F, 5F, 1F, 3F)
            .texOffs(114, 57).addBox(-1.5F, 1.26F, -5.92F, 3F, 1F, 3F)
            , PartPose.offset(0F, -10.2F, -2F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(56, 0).addBox(-3F, -2.1F, -3F, 6F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(0, 12).addBox(-4F, -1.1F, -3F, 8F, 4F, 6F, new CubeDeformation(0.03F))
            .texOffs(0, 0).addBox(-3F, -1.1F, -4F, 6F, 4F, 8F)
            .texOffs(136, 12).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(40, 61).addBox(-4.5F, -0.9F, -3.1F, 1F, 1F, 1F)
            .texOffs(44, 61).addBox(-4.5F, -0.9F, -0.5F, 1F, 1F, 1F)
            .texOffs(48, 61).addBox(-4.5F, -0.9F, 2.1F, 1F, 1F, 1F)
            .texOffs(52, 61).addBox(-4.5F, 1.5F, -3.1F, 1F, 1F, 1F)
            .texOffs(56, 61).addBox(-4.5F, 1.5F, -0.5F, 1F, 1F, 1F)
            .texOffs(60, 61).addBox(-4.5F, 1.5F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-7.5F, -9.1F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(244, 39).addBox(-2F, -2F, -1F, 4F, 4F, 2F)
            .texOffs(204, 39).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(172, 39).addBox(-2F, -1F, -2F, 4F, 2F, 4F, new CubeDeformation(0.06F))
            .texOffs(126, 57).addBox(-2F, -1F, -1.333F, 4F, 2F, 2F, new CubeDeformation(0.09F))
            .texOffs(128, 52).addBox(-1.5F, -1.5F, -1.333F, 3F, 3F, 2F)
            .texOffs(180, 46).addBox(-1F, -2F, -1.333F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 57).addBox(-2.5F, -1F, -2.667F, 5F, 2F, 2F)
            .texOffs(0, 46).addBox(-2F, -2F, -2.667F, 4F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(116, 39).addBox(-1F, -2.5F, -2.667F, 2F, 5F, 2F)
            .texOffs(0, 52).addBox(-3F, -1.5F, -4F, 6F, 3F, 2F)
            .texOffs(210, 31).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(104, 31).addBox(-1.5F, -3F, -4F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(16, 57).addBox(-3.5F, -1.5F, -4.5F, 7F, 3F, 1F, new CubeDeformation(0.03F))
            .texOffs(224, 31).addBox(-3F, -3F, -4.5F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(150, 31).addBox(-1.5F, -3.5F, -4.5F, 3F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(158, 31).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            .texOffs(12, 46).addBox(-2F, 0F, -1F, 4F, 4F, 2F)
            .texOffs(80, 31).addBox(-1F, 0F, -2F, 2F, 4F, 4F)
            , PartPose.offsetAndRotation(-3F, 15.004F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(84, 39).addBox(-1.5F, -1F, -1.5F, 3F, 4F, 3F)
            .texOffs(138, 57).addBox(-1.5F, 1.35F, -1.5F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(16, 52).addBox(-2F, 2.25F, -2F, 4F, 1F, 4F)
            .texOffs(132, 39).addBox(-2.5F, 3.15F, -2.5F, 5F, 1F, 5F)
            .texOffs(114, 22).addBox(-2.5F, 2.5F, -3.6F, 5F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(80, 0).addBox(-3F, -2.1F, -3F, 6F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(28, 12).addBox(-4F, -1.1F, -3F, 8F, 4F, 6F, new CubeDeformation(0.03F))
            .texOffs(28, 0).addBox(-3F, -1.1F, -4F, 6F, 4F, 8F)
            .texOffs(148, 12).addBox(-1.5F, 0F, -1.5F, 3F, 7F, 3F)
            .texOffs(64, 61).addBox(3.5F, -0.9F, -3.1F, 1F, 1F, 1F)
            .texOffs(68, 61).addBox(3.5F, -0.9F, -0.5F, 1F, 1F, 1F)
            .texOffs(72, 61).addBox(3.5F, -0.9F, 2.1F, 1F, 1F, 1F)
            .texOffs(76, 61).addBox(3.5F, 1.5F, -3.1F, 1F, 1F, 1F)
            .texOffs(80, 61).addBox(3.5F, 1.5F, -0.5F, 1F, 1F, 1F)
            .texOffs(84, 61).addBox(3.5F, 1.5F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(7.5F, -9.1F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(24, 46).addBox(-2F, -2F, -1F, 4F, 4F, 2F)
            .texOffs(218, 39).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F, new CubeDeformation(0.03F))
            .texOffs(188, 39).addBox(-2F, -1F, -2F, 4F, 2F, 4F, new CubeDeformation(0.06F))
            .texOffs(150, 57).addBox(-2F, -1F, -1.333F, 4F, 2F, 2F, new CubeDeformation(0.09F))
            .texOffs(138, 52).addBox(-1.5F, -1.5F, -1.333F, 3F, 3F, 2F)
            .texOffs(188, 46).addBox(-1F, -2F, -1.333F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(76, 57).addBox(-2.5F, -1F, -2.667F, 5F, 2F, 2F)
            .texOffs(36, 46).addBox(-2F, -2F, -2.667F, 4F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(124, 39).addBox(-1F, -2.5F, -2.667F, 2F, 5F, 2F)
            .texOffs(32, 52).addBox(-3F, -1.5F, -4F, 6F, 3F, 2F)
            .texOffs(238, 31).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(114, 31).addBox(-1.5F, -3F, -4F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(32, 57).addBox(-3.5F, -1.5F, -4.5F, 7F, 3F, 1F, new CubeDeformation(0.03F))
            .texOffs(0, 39).addBox(-3F, -3F, -4.5F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(166, 31).addBox(-1.5F, -3.5F, -4.5F, 3F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(174, 31).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            .texOffs(48, 46).addBox(-2F, 0F, -1F, 4F, 4F, 2F)
            .texOffs(92, 31).addBox(-1F, 0F, -2F, 2F, 4F, 4F)
            , PartPose.offsetAndRotation(3F, 15.004F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(96, 39).addBox(-1.5F, -1F, -1.5F, 3F, 4F, 3F)
            .texOffs(162, 57).addBox(-1.5F, 1.35F, -1.5F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(48, 52).addBox(-2F, 2.25F, -2F, 4F, 1F, 4F)
            .texOffs(152, 39).addBox(-2.5F, 3.15F, -2.5F, 5F, 1F, 5F)
            .texOffs(136, 22).addBox(-2.5F, 2.5F, -3.6F, 5F, 2F, 6F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(158, 52).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(32, 61).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(166, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.667F, 3.5F, -4.05F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(174, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -4.05F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(182, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.667F, 3.5F, -4.05F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(190, 52).addBox(-1F, -1.87F, -1F, 2F, 3F, 2F)
            .texOffs(36, 61).addBox(-0.5F, -3.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -1.5F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(198, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-1.667F, 3.5F, -4.05F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(206, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -4.05F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(214, 52).addBox(-0.5F, -1F, -1.5F, 1F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(1.667F, 3.5F, -4.05F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -5.76F, -5.1F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(222, 52).addBox(-3.5F, -0.5F, -1.5F, 7F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -3.1F, -5.7F, 0.15F, 0F, 0F));
        PartDefinition craneo = cabeza.addOrReplaceChild("craneo", CubeListBuilder.create()
            .texOffs(64, 52).addBox(-3F, -1.5F, -2.1F, 6F, 3F, 2F)
            .texOffs(14, 39).addBox(-2.5F, -2.5F, -2.1F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(124, 31).addBox(-1.5F, -3F, -2.1F, 3F, 6F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, -4.2F, -1.9F, -0.85F, 0F, 0F));
        PartDefinition broca_cabeza = craneo.addOrReplaceChild("broca_cabeza", CubeListBuilder.create()
            .texOffs(196, 46).addBox(-3.5F, -1.5F, -1F, 7F, 3F, 2F)
            .texOffs(158, 22).addBox(-3F, -3F, -1F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(18, 22).addBox(-1.5F, -3.5F, -1F, 3F, 7F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -2.1F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d0", CubeListBuilder.create()
            .texOffs(174, 22).addBox(-2.5F, -2.5F, -1.5F, 5F, 5F, 3F)
            , PartPose.offset(0F, 0F, -1.9F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d1", CubeListBuilder.create()
            .texOffs(190, 22).addBox(-2.5F, -2.5F, -1.5F, 5F, 5F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -1.9F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f0 = broca_cabeza.addOrReplaceChild("broca_cabeza_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.2F, 0.24F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d0", CubeListBuilder.create()
            .texOffs(206, 22).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d1", CubeListBuilder.create()
            .texOffs(222, 22).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d2", CubeListBuilder.create()
            .texOffs(60, 46).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offset(0F, 0F, -4.3F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d3", CubeListBuilder.create()
            .texOffs(72, 46).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -4.3F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f3 = broca_cabeza.addOrReplaceChild("broca_cabeza_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -4.6F, 0.24F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d0", CubeListBuilder.create()
            .texOffs(84, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d1", CubeListBuilder.create()
            .texOffs(96, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d4", CubeListBuilder.create()
            .texOffs(148, 52).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F)
            , PartPose.offset(0F, 0F, -6.7F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d5", CubeListBuilder.create()
            .texOffs(242, 57).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -8.7F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-3.5F, -1F, -4.5F, 7F, 2F, 9F)
            , PartPose.offsetAndRotation(-0.6F, -2.1F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(214, 46).addBox(-3.5F, -1.5F, -1F, 7F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(238, 22).addBox(-3F, -3F, -1F, 6F, 6F, 2F, new CubeDeformation(0.12F))
            .texOffs(28, 22).addBox(-1.5F, -3.5F, -1F, 3F, 7F, 2F, new CubeDeformation(0.15F))
            , PartPose.offset(0F, 0F, -4.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(188, 12).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(206, 12).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(0, 31).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(16, 31).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(28, 39).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(42, 39).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(108, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(120, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(132, 46).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(0, 61).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -10.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(136, 0).addBox(-3.5F, -1F, -4.5F, 7F, 2F, 9F)
            , PartPose.offsetAndRotation(0.6F, -2.1F, 0F, 0F, 0F, 0.22F));
        PartDefinition broca_izq = antebrazo_izq.addOrReplaceChild("broca_izq", CubeListBuilder.create()
            .texOffs(232, 46).addBox(-3.5F, -1.5F, -1F, 7F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(32, 31).addBox(-3F, -3F, -1F, 6F, 6F, 2F, new CubeDeformation(0.12F))
            .texOffs(38, 22).addBox(-1.5F, -3.5F, -1F, 3F, 7F, 2F, new CubeDeformation(0.15F))
            , PartPose.offset(0F, 0F, -4.5F));
        broca_izq.addOrReplaceChild("broca_izq_d0", CubeListBuilder.create()
            .texOffs(224, 12).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca_izq.addOrReplaceChild("broca_izq_d1", CubeListBuilder.create()
            .texOffs(0, 22).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f0 = broca_izq.addOrReplaceChild("broca_izq_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d0", CubeListBuilder.create()
            .texOffs(48, 31).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d1", CubeListBuilder.create()
            .texOffs(64, 31).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d2", CubeListBuilder.create()
            .texOffs(56, 39).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca_izq.addOrReplaceChild("broca_izq_d3", CubeListBuilder.create()
            .texOffs(70, 39).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f3 = broca_izq.addOrReplaceChild("broca_izq_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d0", CubeListBuilder.create()
            .texOffs(144, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d1", CubeListBuilder.create()
            .texOffs(156, 46).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d4", CubeListBuilder.create()
            .texOffs(168, 46).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca_izq.addOrReplaceChild("broca_izq_d5", CubeListBuilder.create()
            .texOffs(8, 61).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -10.5F, 0F, 0F, 0.785F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition barrenero_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(30, 16).addBox(-4.5F, -7F, -3.5F, 9F, 8F, 7F)
            .texOffs(44, 0).addBox(-6F, -14F, -4F, 12F, 8F, 8F)
            .texOffs(62, 16).addBox(-9F, -13F, -4F, 18F, 6F, 8F)
            .texOffs(0, 0).addBox(-6F, -13F, -5F, 12F, 6F, 10F)
            .texOffs(54, 88).addBox(-8.32F, -13.3F, -6F, 8F, 6F, 2F)
            .texOffs(74, 88).addBox(0.32F, -13.3F, -6F, 8F, 6F, 2F)
            .texOffs(0, 117).addBox(-5.2F, -6.72F, -4.6F, 5F, 3F, 2F)
            .texOffs(14, 117).addBox(0.2F, -6.72F, -4.6F, 5F, 3F, 2F)
            .texOffs(28, 117).addBox(-4.93F, -3.78F, -4.6F, 5F, 3F, 2F)
            .texOffs(42, 117).addBox(-0.07F, -3.78F, -4.6F, 5F, 3F, 2F)
            .texOffs(148, 46).addBox(-5.5F, -1.5F, -4F, 11F, 3F, 8F)
            .texOffs(32, 111).addBox(-2.5F, -9.22F, -7.5F, 5F, 5F, 1F)
            .texOffs(0, 32).addBox(-5F, -15.68F, 0F, 10F, 8F, 6F)
            .texOffs(128, 32).addBox(-7F, -14.68F, 0F, 14F, 6F, 6F)
            .texOffs(114, 16).addBox(-5F, -14.68F, -1F, 10F, 6F, 8F)
            .texOffs(156, 104).addBox(-4F, -13.2F, 7F, 8F, 4F, 2F)
            .texOffs(134, 88).addBox(-3F, -14.2F, 7F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 69).addBox(-2F, -15.2F, 7F, 4F, 8F, 2F, new CubeDeformation(0.06F))
            .texOffs(184, 96).addBox(-3F, -14.2F, 8.1F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(104, 69).addBox(-6.54F, -19.6F, 4.5F, 3F, 7F, 3F)
            .texOffs(178, 117).addBox(-7.54F, -20.1F, 5F, 5F, 2F, 2F)
            .texOffs(0, 111).addBox(-7.04F, -20.1F, 4F, 4F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(198, 96).addBox(-6.04F, -20.1F, 3.5F, 2F, 2F, 5F, new CubeDeformation(0.06F))
            .texOffs(24, 122).addBox(-7.04F, -18.1F, 5F, 4F, 1F, 2F)
            .texOffs(206, 117).addBox(-6.54F, -18.1F, 4.5F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(56, 117).addBox(-6.04F, -18.1F, 4F, 2F, 1F, 4F)
            .texOffs(218, 117).addBox(-6.54F, -20.4F, 4.5F, 3F, 1F, 3F)
            .texOffs(116, 69).addBox(3.54F, -19.6F, 4.5F, 3F, 7F, 3F)
            .texOffs(192, 117).addBox(2.54F, -20.1F, 5F, 5F, 2F, 2F)
            .texOffs(16, 111).addBox(3.04F, -20.1F, 4F, 4F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(212, 96).addBox(4.04F, -20.1F, 3.5F, 2F, 2F, 5F, new CubeDeformation(0.06F))
            .texOffs(36, 122).addBox(3.04F, -18.1F, 5F, 4F, 1F, 2F)
            .texOffs(230, 117).addBox(3.54F, -18.1F, 4.5F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(68, 117).addBox(4.04F, -18.1F, 4F, 2F, 1F, 4F)
            .texOffs(242, 117).addBox(3.54F, -20.4F, 4.5F, 3F, 1F, 3F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-4F, -7.65F, -5.85F, 8F, 9F, 7F)
            .texOffs(222, 16).addBox(-5F, -6.65F, -5.85F, 10F, 7F, 7F)
            .texOffs(156, 0).addBox(-4F, -6.65F, -6.85F, 8F, 7F, 9F)
            .texOffs(164, 96).addBox(-4F, -4.05F, -8.25F, 8F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(108, 111).addBox(-3.5F, 0.72F, -7.23F, 7F, 1F, 4F)
            .texOffs(170, 111).addBox(-2.5F, 1.89F, -7.83F, 5F, 1F, 4F)
            , PartPose.offset(0F, -11.3F, -4F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(190, 0).addBox(-4F, -3.5F, -4F, 8F, 8F, 8F)
            .texOffs(150, 16).addBox(-5F, -2.5F, -4F, 10F, 6F, 8F)
            .texOffs(84, 0).addBox(-4F, -2.5F, -5F, 8F, 6F, 10F)
            .texOffs(72, 46).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            .texOffs(56, 122).addBox(-5.5F, -1.5F, -3.1F, 1F, 1F, 1F)
            .texOffs(60, 122).addBox(-5.5F, -1.5F, -0.5F, 1F, 1F, 1F)
            .texOffs(64, 122).addBox(-5.5F, -1.5F, 2.1F, 1F, 1F, 1F)
            .texOffs(68, 122).addBox(-5.5F, 0.9F, -3.1F, 1F, 1F, 1F)
            .texOffs(72, 122).addBox(-5.5F, 0.9F, -0.5F, 1F, 1F, 1F)
            .texOffs(76, 122).addBox(-5.5F, 0.9F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(-13F, -10.5F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(64, 79).addBox(-3F, -3F, -1.5F, 6F, 6F, 3F)
            .texOffs(88, 58).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(232, 69).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F, new CubeDeformation(0.06F))
            .texOffs(224, 111).addBox(-3F, -1.5F, -1.667F, 6F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(226, 96).addBox(-2.5F, -2.5F, -1.667F, 5F, 5F, 2F)
            .texOffs(96, 96).addBox(-1.5F, -3F, -1.667F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(188, 111).addBox(-3.5F, -1.5F, -3.333F, 7F, 3F, 2F)
            .texOffs(150, 88).addBox(-3F, -3F, -3.333F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(208, 79).addBox(-1.5F, -3.5F, -3.333F, 3F, 7F, 2F)
            .texOffs(176, 104).addBox(-4F, -2F, -5F, 8F, 4F, 2F)
            .texOffs(166, 88).addBox(-3F, -3F, -5F, 6F, 6F, 2F)
            .texOffs(128, 69).addBox(-2F, -4F, -5F, 4F, 8F, 2F)
            .texOffs(130, 111).addBox(-4.5F, -2F, -5.5F, 9F, 4F, 1F, new CubeDeformation(0.03F))
            .texOffs(182, 88).addBox(-3.5F, -3.5F, -5.5F, 7F, 7F, 1F)
            .texOffs(152, 69).addBox(-2F, -4.5F, -5.5F, 4F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(60, 69).addBox(-2F, -1F, -2F, 4F, 6F, 4F)
            .texOffs(94, 88).addBox(-3F, 0F, -2F, 6F, 4F, 4F)
            .texOffs(132, 58).addBox(-2F, 0F, -3F, 4F, 4F, 6F)
            , PartPose.offsetAndRotation(-5F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(24, 79).addBox(-2.5F, -1F, -2.5F, 5F, 4F, 5F)
            .texOffs(196, 104).addBox(-2.5F, 1.2F, -2.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(116, 96).addBox(-3F, 2F, -3F, 6F, 1F, 6F)
            .texOffs(228, 79).addBox(-3.5F, 2.8F, -3.5F, 7F, 1F, 7F)
            .texOffs(172, 69).addBox(-3.5F, 3F, -4.6F, 7F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(222, 0).addBox(-4F, -3.5F, -4F, 8F, 8F, 8F)
            .texOffs(186, 16).addBox(-5F, -2.5F, -4F, 10F, 6F, 8F)
            .texOffs(120, 0).addBox(-4F, -2.5F, -5F, 8F, 6F, 10F)
            .texOffs(92, 46).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            .texOffs(80, 122).addBox(4.5F, -1.5F, -3.1F, 1F, 1F, 1F)
            .texOffs(84, 122).addBox(4.5F, -1.5F, -0.5F, 1F, 1F, 1F)
            .texOffs(88, 122).addBox(4.5F, -1.5F, 2.1F, 1F, 1F, 1F)
            .texOffs(92, 122).addBox(4.5F, 0.9F, -3.1F, 1F, 1F, 1F)
            .texOffs(96, 122).addBox(4.5F, 0.9F, -0.5F, 1F, 1F, 1F)
            .texOffs(100, 122).addBox(4.5F, 0.9F, 2.1F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(13F, -10.5F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(82, 79).addBox(-3F, -3F, -1.5F, 6F, 6F, 3F)
            .texOffs(110, 58).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 79).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F, new CubeDeformation(0.06F))
            .texOffs(240, 111).addBox(-3F, -1.5F, -1.667F, 6F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(240, 96).addBox(-2.5F, -2.5F, -1.667F, 5F, 5F, 2F)
            .texOffs(106, 96).addBox(-1.5F, -3F, -1.667F, 3F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(206, 111).addBox(-3.5F, -1.5F, -3.333F, 7F, 3F, 2F)
            .texOffs(198, 88).addBox(-3F, -3F, -3.333F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(218, 79).addBox(-1.5F, -3.5F, -3.333F, 3F, 7F, 2F)
            .texOffs(216, 104).addBox(-4F, -2F, -5F, 8F, 4F, 2F)
            .texOffs(214, 88).addBox(-3F, -3F, -5F, 6F, 6F, 2F)
            .texOffs(140, 69).addBox(-2F, -4F, -5F, 4F, 8F, 2F)
            .texOffs(150, 111).addBox(-4.5F, -2F, -5.5F, 9F, 4F, 1F, new CubeDeformation(0.03F))
            .texOffs(230, 88).addBox(-3.5F, -3.5F, -5.5F, 7F, 7F, 1F)
            .texOffs(162, 69).addBox(-2F, -4.5F, -5.5F, 4F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(76, 69).addBox(-2F, -1F, -2F, 4F, 6F, 4F)
            .texOffs(114, 88).addBox(-3F, 0F, -2F, 6F, 4F, 4F)
            .texOffs(152, 58).addBox(-2F, 0F, -3F, 4F, 4F, 6F)
            , PartPose.offsetAndRotation(5F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(44, 79).addBox(-2.5F, -1F, -2.5F, 5F, 4F, 5F)
            .texOffs(236, 104).addBox(-2.5F, 1.2F, -2.5F, 5F, 1F, 5F, new CubeDeformation(0.03F))
            .texOffs(140, 96).addBox(-3F, 2F, -3F, 6F, 1F, 6F)
            .texOffs(0, 88).addBox(-3.5F, 2.8F, -3.5F, 7F, 1F, 7F)
            .texOffs(202, 69).addBox(-3.5F, 3F, -4.6F, 7F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(92, 111).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(48, 122).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -2.5F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(80, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.333F, 3.5F, -5.75F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(92, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -5.75F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(104, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.333F, 3.5F, -5.75F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(100, 111).addBox(-1F, -2.75F, -1F, 2F, 4F, 2F)
            .texOffs(52, 122).addBox(-0.5F, -5F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 1F, -2.5F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(116, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.333F, 3.5F, -5.75F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(128, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -5.75F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(140, 117).addBox(-1F, -0.5F, -2F, 2F, 1F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.333F, 3.5F, -5.75F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.72F, -7.6F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(152, 117).addBox(-5F, -0.5F, -1.5F, 10F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -4.9F, -7.65F, 0.15F, 0F, 0F));
        PartDefinition craneo = cabeza.addOrReplaceChild("craneo", CubeListBuilder.create()
            .texOffs(28, 88).addBox(-4.5F, -2F, -3.15F, 9F, 4F, 4F)
            .texOffs(186, 46).addBox(-3.5F, -3.5F, -3.15F, 7F, 7F, 4F)
            .texOffs(112, 32).addBox(-2F, -4.5F, -3.15F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(0F, -6.3F, -2.35F, -0.85F, 0F, 0F));
        PartDefinition broca_cabeza = craneo.addOrReplaceChild("broca_cabeza", CubeListBuilder.create()
            .texOffs(84, 104).addBox(-5F, -2F, -1F, 10F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(172, 58).addBox(-4F, -4F, -1F, 8F, 8F, 2F, new CubeDeformation(0.03F))
            .texOffs(112, 46).addBox(-2F, -5F, -1F, 4F, 10F, 2F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, -3.15F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d0", CubeListBuilder.create()
            .texOffs(168, 32).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -2.467F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d1", CubeListBuilder.create()
            .texOffs(192, 32).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.09F))
            , PartPose.offsetAndRotation(0F, 0F, -2.467F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f0 = broca_cabeza.addOrReplaceChild("broca_cabeza_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.733F, 0.24F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d0", CubeListBuilder.create()
            .texOffs(208, 46).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d1", CubeListBuilder.create()
            .texOffs(230, 46).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d2", CubeListBuilder.create()
            .texOffs(100, 79).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -5.933F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d3", CubeListBuilder.create()
            .texOffs(118, 79).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5.933F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f3 = broca_cabeza.addOrReplaceChild("broca_cabeza_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -6.2F, 0.24F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d0", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d1", CubeListBuilder.create()
            .texOffs(16, 96).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d4", CubeListBuilder.create()
            .texOffs(0, 104).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -9.4F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d5", CubeListBuilder.create()
            .texOffs(14, 104).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -9.4F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f6 = broca_cabeza.addOrReplaceChild("broca_cabeza_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -9.667F, 0.24F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d0", CubeListBuilder.create()
            .texOffs(44, 111).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d1", CubeListBuilder.create()
            .texOffs(56, 111).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d6", CubeListBuilder.create()
            .texOffs(0, 122).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -11.9F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(32, 32).addBox(-4.5F, -1F, -5.5F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(-0.6F, -3.5F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(108, 104).addBox(-5F, -2F, -1F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(192, 58).addBox(-4F, -4F, -1F, 8F, 8F, 2F, new CubeDeformation(0.06F))
            .texOffs(124, 46).addBox(-2F, -5F, -1F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -5.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(216, 32).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.09F))
            , PartPose.offset(0F, 0F, -2.25F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(0, 46).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, 0F, -2.25F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.625F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(0, 58).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(22, 58).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(212, 58).addBox(-3F, -3F, -2F, 6F, 6F, 4F)
            , PartPose.offset(0F, 0F, -5.5F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(232, 58).addBox(-3F, -3F, -2F, 6F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.875F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(136, 79).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(154, 79).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(32, 96).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offset(0F, 0F, -8.75F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(48, 96).addBox(-2F, -2F, -2F, 4F, 4F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8.75F, 0F, 0F, 0.785F));
        PartDefinition broca_f6 = broca.addOrReplaceChild("broca_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -9.125F, 0.24F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d0", CubeListBuilder.create()
            .texOffs(28, 104).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d1", CubeListBuilder.create()
            .texOffs(42, 104).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d6", CubeListBuilder.create()
            .texOffs(68, 111).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -12F));
        broca.addOrReplaceChild("broca_d7", CubeListBuilder.create()
            .texOffs(8, 122).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -14.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(72, 32).addBox(-4.5F, -1F, -5.5F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0.6F, -3.5F, 0F, 0F, 0F, 0.22F));
        PartDefinition broca_izq = antebrazo_izq.addOrReplaceChild("broca_izq", CubeListBuilder.create()
            .texOffs(132, 104).addBox(-5F, -2F, -1F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(0, 69).addBox(-4F, -4F, -1F, 8F, 8F, 2F, new CubeDeformation(0.06F))
            .texOffs(136, 46).addBox(-2F, -5F, -1F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -5.5F));
        broca_izq.addOrReplaceChild("broca_izq_d0", CubeListBuilder.create()
            .texOffs(24, 46).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.09F))
            , PartPose.offset(0F, 0F, -2.25F));
        broca_izq.addOrReplaceChild("broca_izq_d1", CubeListBuilder.create()
            .texOffs(48, 46).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, 0F, -2.25F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f0 = broca_izq.addOrReplaceChild("broca_izq_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.625F, 0.24F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d0", CubeListBuilder.create()
            .texOffs(44, 58).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d1", CubeListBuilder.create()
            .texOffs(66, 58).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d2", CubeListBuilder.create()
            .texOffs(20, 69).addBox(-3F, -3F, -2F, 6F, 6F, 4F)
            , PartPose.offset(0F, 0F, -5.5F));
        broca_izq.addOrReplaceChild("broca_izq_d3", CubeListBuilder.create()
            .texOffs(40, 69).addBox(-3F, -3F, -2F, 6F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f3 = broca_izq.addOrReplaceChild("broca_izq_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.875F, 0.24F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d0", CubeListBuilder.create()
            .texOffs(172, 79).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d1", CubeListBuilder.create()
            .texOffs(190, 79).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d4", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offset(0F, 0F, -8.75F));
        broca_izq.addOrReplaceChild("broca_izq_d5", CubeListBuilder.create()
            .texOffs(80, 96).addBox(-2F, -2F, -2F, 4F, 4F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8.75F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f6 = broca_izq.addOrReplaceChild("broca_izq_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -9.125F, 0.24F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d0", CubeListBuilder.create()
            .texOffs(56, 104).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d1", CubeListBuilder.create()
            .texOffs(70, 104).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d6", CubeListBuilder.create()
            .texOffs(80, 111).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -12F));
        broca_izq.addOrReplaceChild("broca_izq_d7", CubeListBuilder.create()
            .texOffs(16, 122).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -14.5F, 0F, 0F, 0.785F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition barrenero_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(72, 19).addBox(-5F, -8F, -4F, 10F, 9F, 8F)
            .texOffs(30, 19).addBox(-6.5F, -16F, -4F, 13F, 9F, 8F, new CubeDeformation(0.03F))
            .texOffs(0, 37).addBox(-9.5F, -15F, -4F, 19F, 7F, 8F)
            .texOffs(0, 0).addBox(-6.5F, -15F, -6F, 13F, 7F, 12F)
            .texOffs(144, 89).addBox(-9.06F, -15.2F, -7.5F, 9F, 7F, 3F)
            .texOffs(168, 89).addBox(0.06F, -15.2F, -7.5F, 9F, 7F, 3F)
            .texOffs(46, 136).addBox(-5.35F, -7.68F, -5.82F, 5F, 4F, 3F)
            .texOffs(62, 136).addBox(0.35F, -7.68F, -5.82F, 5F, 4F, 3F)
            .texOffs(78, 136).addBox(-5.065F, -4.32F, -5.82F, 5F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(94, 136).addBox(0.065F, -4.32F, -5.82F, 5F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(52, 52).addBox(-6F, -1.5F, -5F, 12F, 3F, 10F)
            .texOffs(110, 136).addBox(-2.5F, -10.18F, -9F, 5F, 5F, 2F)
            .texOffs(92, 0).addBox(-5.5F, -17.92F, -0.4F, 11F, 10F, 8F)
            .texOffs(108, 19).addBox(-7.5F, -16.92F, -0.4F, 15F, 8F, 8F)
            .texOffs(50, 0).addBox(-5.5F, -16.92F, -1.4F, 11F, 8F, 10F)
            .texOffs(116, 143).addBox(-4F, -14.8F, 8.4F, 8F, 4F, 2F)
            .texOffs(198, 119).addBox(-3F, -15.8F, 8.4F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(200, 100).addBox(-2F, -16.8F, 8.4F, 4F, 8F, 2F, new CubeDeformation(0.06F))
            .texOffs(124, 136).addBox(-3F, -15.8F, 9.5F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(40, 89).addBox(-6.82F, -22.4F, 5.7F, 3F, 8F, 3F)
            .texOffs(230, 150).addBox(-7.82F, -22.9F, 6.2F, 5F, 2F, 2F)
            .texOffs(176, 143).addBox(-7.32F, -22.9F, 5.2F, 4F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(138, 136).addBox(-6.32F, -22.9F, 4.7F, 2F, 2F, 5F, new CubeDeformation(0.06F))
            .texOffs(158, 156).addBox(-7.32F, -20.9F, 6.2F, 4F, 1F, 2F)
            .texOffs(14, 156).addBox(-6.82F, -20.9F, 5.7F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(190, 150).addBox(-6.32F, -20.9F, 5.2F, 2F, 1F, 4F)
            .texOffs(26, 156).addBox(-6.82F, -23.2F, 5.7F, 3F, 1F, 3F)
            .texOffs(52, 89).addBox(3.82F, -22.4F, 5.7F, 3F, 8F, 3F)
            .texOffs(0, 156).addBox(2.82F, -22.9F, 6.2F, 5F, 2F, 2F)
            .texOffs(192, 143).addBox(3.32F, -22.9F, 5.2F, 4F, 2F, 4F, new CubeDeformation(0.03F))
            .texOffs(152, 136).addBox(4.32F, -22.9F, 4.7F, 2F, 2F, 5F, new CubeDeformation(0.06F))
            .texOffs(170, 156).addBox(3.32F, -20.9F, 6.2F, 4F, 1F, 2F)
            .texOffs(38, 156).addBox(3.82F, -20.9F, 5.7F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(202, 150).addBox(4.32F, -20.9F, 5.2F, 2F, 1F, 4F)
            .texOffs(50, 156).addBox(3.82F, -23.2F, 5.7F, 3F, 1F, 3F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 19).addBox(-3.5F, -8.5F, -6.5F, 7F, 10F, 8F)
            .texOffs(154, 19).addBox(-5.5F, -7.5F, -6.5F, 11F, 8F, 8F)
            .texOffs(202, 0).addBox(-3.5F, -7.5F, -7.5F, 7F, 8F, 10F)
            .texOffs(176, 119).addBox(-4.5F, -4.5F, -8.9F, 9F, 6F, 2F)
            .texOffs(128, 128).addBox(-4F, 0.8F, -8.2F, 8F, 2F, 5F)
            .texOffs(24, 136).addBox(-3F, 2.1F, -8.8F, 6F, 2F, 5F)
            , PartPose.offset(0F, -13F, -5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(192, 19).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(190, 37).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(130, 0).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(54, 37).addBox(-3F, 0F, -3F, 6F, 9F, 6F)
            .texOffs(86, 156).addBox(-6F, -1.8F, -4.6F, 1F, 2F, 2F)
            .texOffs(92, 156).addBox(-6F, -1.8F, -1F, 1F, 2F, 2F)
            .texOffs(98, 156).addBox(-6F, -1.8F, 2.6F, 1F, 2F, 2F)
            .texOffs(104, 156).addBox(-6F, 1.6F, -4.6F, 1F, 2F, 2F)
            .texOffs(110, 156).addBox(-6F, 1.6F, -1F, 1F, 2F, 2F)
            .texOffs(116, 156).addBox(-6F, 1.6F, 2.6F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(-14F, -12.2F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(0, 100).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(138, 52).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(88, 89).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(154, 150).addBox(-3.5F, -1.5F, -2F, 7F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(214, 119).addBox(-3F, -3F, -2F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(72, 119).addBox(-1.5F, -3.5F, -2F, 3F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(136, 143).addBox(-4F, -2F, -4F, 8F, 4F, 2F)
            .texOffs(230, 119).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(212, 100).addBox(-2F, -4F, -4F, 4F, 8F, 2F)
            .texOffs(72, 143).addBox(-4.5F, -2F, -6F, 9F, 4F, 2F)
            .texOffs(176, 110).addBox(-3.5F, -3.5F, -6F, 7F, 7F, 2F)
            .texOffs(64, 89).addBox(-2F, -4.5F, -6F, 4F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(24, 143).addBox(-5F, -2F, -6.5F, 10F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(20, 100).addBox(-4F, -4F, -6.5F, 8F, 8F, 2F)
            .texOffs(120, 66).addBox(-2F, -5F, -6.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 89).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            .texOffs(128, 110).addBox(-3.5F, 0F, -2.5F, 7F, 4F, 5F)
            .texOffs(144, 66).addBox(-2.5F, 0F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(-6F, 16.003F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(192, 89).addBox(-3F, -1F, -3F, 6F, 4F, 6F)
            .texOffs(232, 128).addBox(-3F, 1.2F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(92, 119).addBox(-3.5F, 2F, -3.5F, 7F, 1F, 7F)
            .texOffs(0, 110).addBox(-4F, 2.8F, -4F, 8F, 1F, 8F)
            .texOffs(32, 110).addBox(-4F, 3F, -4.6F, 8F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(220, 19).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(0, 52).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(166, 0).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(78, 37).addBox(-3F, 0F, -3F, 6F, 9F, 6F)
            .texOffs(122, 156).addBox(5F, -1.8F, -4.6F, 1F, 2F, 2F)
            .texOffs(128, 156).addBox(5F, -1.8F, -1F, 1F, 2F, 2F)
            .texOffs(134, 156).addBox(5F, -1.8F, 2.6F, 1F, 2F, 2F)
            .texOffs(140, 156).addBox(5F, 1.6F, -4.6F, 1F, 2F, 2F)
            .texOffs(146, 156).addBox(5F, 1.6F, -1F, 1F, 2F, 2F)
            .texOffs(152, 156).addBox(5F, 1.6F, 2.6F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(14F, -12.2F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(40, 100).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(164, 52).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(116, 89).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(172, 150).addBox(-3.5F, -1.5F, -2F, 7F, 3F, 2F, new CubeDeformation(0.09F))
            .texOffs(0, 128).addBox(-3F, -3F, -2F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(82, 119).addBox(-1.5F, -3.5F, -2F, 3F, 7F, 2F, new CubeDeformation(0.03F))
            .texOffs(156, 143).addBox(-4F, -2F, -4F, 8F, 4F, 2F)
            .texOffs(16, 128).addBox(-3F, -3F, -4F, 6F, 6F, 2F, new CubeDeformation(0.06F))
            .texOffs(224, 100).addBox(-2F, -4F, -4F, 4F, 8F, 2F)
            .texOffs(94, 143).addBox(-4.5F, -2F, -6F, 9F, 4F, 2F)
            .texOffs(194, 110).addBox(-3.5F, -3.5F, -6F, 7F, 7F, 2F)
            .texOffs(76, 89).addBox(-2F, -4.5F, -6F, 4F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(48, 143).addBox(-5F, -2F, -6.5F, 10F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(60, 100).addBox(-4F, -4F, -6.5F, 8F, 8F, 2F)
            .texOffs(132, 66).addBox(-2F, -5F, -6.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(20, 89).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            .texOffs(152, 110).addBox(-3.5F, 0F, -2.5F, 7F, 4F, 5F)
            .texOffs(168, 66).addBox(-2.5F, 0F, -3.5F, 5F, 4F, 7F)
            , PartPose.offsetAndRotation(6F, 16.003F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(216, 89).addBox(-3F, -1F, -3F, 6F, 4F, 6F)
            .texOffs(0, 136).addBox(-3F, 1.2F, -3F, 6F, 1F, 6F, new CubeDeformation(0.03F))
            .texOffs(120, 119).addBox(-3.5F, 2F, -3.5F, 7F, 1F, 7F)
            .texOffs(64, 110).addBox(-4F, 2.8F, -4F, 8F, 1F, 8F)
            .texOffs(96, 110).addBox(-4F, 3F, -4.6F, 8F, 1F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(0, 143).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(214, 150).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(208, 143).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 3.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(222, 143).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -6.6F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(236, 143).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 3.5F, -6.6F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(12, 143).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(222, 150).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(0, 150).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 3.5F, -6.6F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(14, 150).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 3.5F, -6.6F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(28, 150).addBox(-1F, -0.5F, -2.5F, 2F, 1F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 3.5F, -6.6F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -7.68F, -9.1F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(126, 150).addBox(-5.5F, -1F, -1.5F, 11F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, -5F, -8.3F, 0.15F, 0F, 0F));
        PartDefinition craneo = cabeza.addOrReplaceChild("craneo", CubeListBuilder.create()
            .texOffs(148, 119).addBox(-5F, -2F, -3.5F, 10F, 4F, 4F)
            .texOffs(190, 52).addBox(-4F, -4F, -3.5F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            .texOffs(36, 52).addBox(-2F, -5F, -3.5F, 4F, 10F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, -7F, -2.5F, -0.85F, 0F, 0F));
        PartDefinition broca_cabeza = craneo.addOrReplaceChild("broca_cabeza", CubeListBuilder.create()
            .texOffs(154, 128).addBox(-5.5F, -2.5F, -1F, 11F, 5F, 2F)
            .texOffs(192, 66).addBox(-4.5F, -4.5F, -1F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(96, 52).addBox(-2.5F, -5.5F, -1F, 5F, 11F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -3.5F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d0", CubeListBuilder.create()
            .texOffs(214, 52).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d1", CubeListBuilder.create()
            .texOffs(0, 66).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f0 = broca_cabeza.addOrReplaceChild("broca_cabeza_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d0", CubeListBuilder.create()
            .texOffs(214, 66).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d1", CubeListBuilder.create()
            .texOffs(0, 78).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d2", CubeListBuilder.create()
            .texOffs(80, 100).addBox(-3F, -3F, -2F, 6F, 6F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d3", CubeListBuilder.create()
            .texOffs(100, 100).addBox(-3F, -3F, -2F, 6F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f3 = broca_cabeza.addOrReplaceChild("broca_cabeza_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d0", CubeListBuilder.create()
            .texOffs(212, 110).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d1", CubeListBuilder.create()
            .texOffs(230, 110).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d4", CubeListBuilder.create()
            .texOffs(32, 128).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d5", CubeListBuilder.create()
            .texOffs(48, 128).addBox(-2F, -2F, -2F, 4F, 4F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f6 = broca_cabeza.addOrReplaceChild("broca_cabeza_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0.24F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d0", CubeListBuilder.create()
            .texOffs(166, 136).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d1", CubeListBuilder.create()
            .texOffs(180, 136).addBox(-3F, -3F, -0.5F, 6F, 6F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d6", CubeListBuilder.create()
            .texOffs(42, 150).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -11F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d7", CubeListBuilder.create()
            .texOffs(62, 156).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -13.5F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(102, 37).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(-0.6F, -4.2F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(180, 128).addBox(-5.5F, -2.5F, -1F, 11F, 5F, 2F)
            .texOffs(22, 78).addBox(-4.5F, -4.5F, -1F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(110, 52).addBox(-2.5F, -5.5F, -1F, 5F, 11F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -6.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(24, 66).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(48, 66).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(44, 78).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(66, 78).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(88, 78).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(110, 78).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(120, 100).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(140, 100).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(0, 119).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(18, 119).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0.785F));
        PartDefinition broca_f6 = broca.addOrReplaceChild("broca_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0.24F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d0", CubeListBuilder.create()
            .texOffs(64, 128).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d1", CubeListBuilder.create()
            .texOffs(80, 128).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d6", CubeListBuilder.create()
            .texOffs(194, 136).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -11F));
        broca.addOrReplaceChild("broca_d7", CubeListBuilder.create()
            .texOffs(208, 136).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -11F, 0F, 0F, 0.785F));
        PartDefinition broca_f9 = broca.addOrReplaceChild("broca_f9", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -11.5F, 0.24F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d0", CubeListBuilder.create()
            .texOffs(54, 150).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d1", CubeListBuilder.create()
            .texOffs(66, 150).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d8", CubeListBuilder.create()
            .texOffs(78, 150).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -14F));
        broca.addOrReplaceChild("broca_d9", CubeListBuilder.create()
            .texOffs(70, 156).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -16.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(146, 37).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(0.6F, -4.2F, 0F, 0F, 0F, 0.22F));
        PartDefinition broca_izq = antebrazo_izq.addOrReplaceChild("broca_izq", CubeListBuilder.create()
            .texOffs(206, 128).addBox(-5.5F, -2.5F, -1F, 11F, 5F, 2F)
            .texOffs(132, 78).addBox(-4.5F, -4.5F, -1F, 9F, 9F, 2F, new CubeDeformation(0.03F))
            .texOffs(124, 52).addBox(-2.5F, -5.5F, -1F, 5F, 11F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -6.5F));
        broca_izq.addOrReplaceChild("broca_izq_d0", CubeListBuilder.create()
            .texOffs(72, 66).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca_izq.addOrReplaceChild("broca_izq_d1", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f0 = broca_izq.addOrReplaceChild("broca_izq_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d0", CubeListBuilder.create()
            .texOffs(154, 78).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d1", CubeListBuilder.create()
            .texOffs(176, 78).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d2", CubeListBuilder.create()
            .texOffs(198, 78).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca_izq.addOrReplaceChild("broca_izq_d3", CubeListBuilder.create()
            .texOffs(220, 78).addBox(-3.5F, -3.5F, -2F, 7F, 7F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f3 = broca_izq.addOrReplaceChild("broca_izq_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d0", CubeListBuilder.create()
            .texOffs(160, 100).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d1", CubeListBuilder.create()
            .texOffs(180, 100).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d4", CubeListBuilder.create()
            .texOffs(36, 119).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca_izq.addOrReplaceChild("broca_izq_d5", CubeListBuilder.create()
            .texOffs(54, 119).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f6 = broca_izq.addOrReplaceChild("broca_izq_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0.24F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d0", CubeListBuilder.create()
            .texOffs(96, 128).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d1", CubeListBuilder.create()
            .texOffs(112, 128).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d6", CubeListBuilder.create()
            .texOffs(222, 136).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -11F));
        broca_izq.addOrReplaceChild("broca_izq_d7", CubeListBuilder.create()
            .texOffs(236, 136).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -11F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f9 = broca_izq.addOrReplaceChild("broca_izq_f9", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -11.5F, 0.24F, 0F, 0F));
        broca_izq_f9.addOrReplaceChild("broca_izq_f9_d0", CubeListBuilder.create()
            .texOffs(90, 150).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f9.addOrReplaceChild("broca_izq_f9_d1", CubeListBuilder.create()
            .texOffs(102, 150).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d8", CubeListBuilder.create()
            .texOffs(114, 150).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -14F));
        broca_izq.addOrReplaceChild("broca_izq_d9", CubeListBuilder.create()
            .texOffs(78, 156).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -16.5F, 0F, 0F, 0.785F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition barrenero_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(174, 0).addBox(-5F, -9.5F, -4F, 10F, 10F, 8F)
            .texOffs(96, 0).addBox(-6.5F, -19F, -3.5F, 13F, 11F, 7F)
            .texOffs(102, 21).addBox(-9.5F, -18F, -3.5F, 19F, 9F, 7F)
            .texOffs(48, 0).addBox(-6.5F, -18F, -5.5F, 13F, 9F, 11F)
            .texOffs(88, 105).addBox(-9.06F, -18.05F, -7F, 9F, 8F, 3F)
            .texOffs(112, 105).addBox(0.06F, -18.05F, -7F, 9F, 8F, 3F)
            .texOffs(68, 170).addBox(-5.35F, -9.12F, -5.46F, 5F, 3F, 3F)
            .texOffs(84, 170).addBox(0.35F, -9.12F, -5.46F, 5F, 3F, 3F)
            .texOffs(100, 170).addBox(-5.065F, -6.46F, -5.46F, 5F, 3F, 3F)
            .texOffs(116, 170).addBox(0.065F, -6.46F, -5.46F, 5F, 3F, 3F)
            .texOffs(132, 170).addBox(-4.78F, -3.8F, -5.46F, 5F, 3F, 3F)
            .texOffs(148, 170).addBox(-0.22F, -3.8F, -5.46F, 5F, 3F, 3F)
            .texOffs(0, 81).addBox(-6F, -1.5F, -4.5F, 12F, 3F, 9F)
            .texOffs(132, 163).addBox(-2.5F, -11.62F, -8.25F, 5F, 5F, 2F)
            .texOffs(210, 0).addBox(-5.5F, -21.28F, -0.2F, 11F, 11F, 7F)
            .texOffs(106, 39).addBox(-7.5F, -19.28F, -0.2F, 15F, 7F, 7F)
            .texOffs(154, 21).addBox(-5.5F, -19.28F, -1.2F, 11F, 7F, 9F)
            .texOffs(48, 170).addBox(-4F, -17.2F, 7.7F, 8F, 4F, 2F)
            .texOffs(226, 147).addBox(-3F, -18.2F, 7.7F, 6F, 6F, 2F, new CubeDeformation(0.03F))
            .texOffs(240, 128).addBox(-2F, -19.2F, 7.7F, 4F, 8F, 2F, new CubeDeformation(0.06F))
            .texOffs(146, 163).addBox(-3F, -18.2F, 8.8F, 6F, 6F, 1F, new CubeDeformation(0.06F))
            .texOffs(210, 68).addBox(-6.82F, -26.6F, 5.1F, 3F, 10F, 3F)
            .texOffs(30, 176).addBox(-7.82F, -27.1F, 5.6F, 5F, 3F, 2F)
            .texOffs(100, 163).addBox(-7.32F, -27.1F, 4.6F, 4F, 3F, 4F, new CubeDeformation(0.03F))
            .texOffs(96, 155).addBox(-6.32F, -27.1F, 4.1F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(242, 176).addBox(-7.32F, -24.1F, 5.6F, 4F, 1F, 2F)
            .texOffs(98, 176).addBox(-6.82F, -24.1F, 5.1F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(58, 176).addBox(-6.32F, -24.1F, 4.6F, 2F, 1F, 4F)
            .texOffs(110, 176).addBox(-6.82F, -27.4F, 5.1F, 3F, 1F, 3F)
            .texOffs(222, 68).addBox(3.82F, -26.6F, 5.1F, 3F, 10F, 3F)
            .texOffs(44, 176).addBox(2.82F, -27.1F, 5.6F, 5F, 3F, 2F)
            .texOffs(116, 163).addBox(3.32F, -27.1F, 4.6F, 4F, 3F, 4F, new CubeDeformation(0.03F))
            .texOffs(110, 155).addBox(4.32F, -27.1F, 4.1F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            .texOffs(0, 181).addBox(3.32F, -24.1F, 5.6F, 4F, 1F, 2F)
            .texOffs(122, 176).addBox(3.82F, -24.1F, 5.1F, 3F, 1F, 3F, new CubeDeformation(0.03F))
            .texOffs(70, 176).addBox(4.32F, -24.1F, 4.6F, 2F, 1F, 4F)
            .texOffs(134, 176).addBox(3.82F, -27.4F, 5.1F, 3F, 1F, 3F)
            , PartPose.offset(0F, 9.006F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(72, 21).addBox(-4F, -9.35F, -6.15F, 8F, 11F, 7F)
            .texOffs(0, 54).addBox(-6F, -7.35F, -6.15F, 12F, 7F, 7F)
            .texOffs(136, 0).addBox(-4F, -7.35F, -8.15F, 8F, 7F, 11F)
            .texOffs(82, 147).addBox(-5F, -4.95F, -9.55F, 10F, 6F, 2F)
            .texOffs(0, 147).addBox(-4.5F, 0.88F, -9.17F, 9F, 2F, 6F)
            .texOffs(106, 147).addBox(-3F, 2.31F, -9.77F, 6F, 2F, 6F)
            , PartPose.offset(0F, -15.7F, -4.5F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(194, 21).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(38, 54).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(0, 21).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(0, 0).addBox(-3F, 0F, -3F, 6F, 15F, 6F)
            .texOffs(170, 176).addBox(-6F, -1.8F, -4.6F, 1F, 2F, 2F)
            .texOffs(176, 176).addBox(-6F, -1.8F, -1F, 1F, 2F, 2F)
            .texOffs(182, 176).addBox(-6F, -1.8F, 2.6F, 1F, 2F, 2F)
            .texOffs(188, 176).addBox(-6F, 1.6F, -4.6F, 1F, 2F, 2F)
            .texOffs(194, 176).addBox(-6F, 1.6F, -1F, 1F, 2F, 2F)
            .texOffs(200, 176).addBox(-6F, 1.6F, 2.6F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(-14F, -15.2F, -1F, 0F, 0F, 0.06F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(170, 117).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(42, 81).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(114, 117).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(56, 163).addBox(-3.5F, -1.5F, -3.333F, 7F, 3F, 4F, new CubeDeformation(0.09F))
            .texOffs(190, 117).addBox(-3F, -3F, -3.333F, 6F, 6F, 4F, new CubeDeformation(0.06F))
            .texOffs(22, 117).addBox(-1.5F, -3.5F, -3.333F, 3F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(130, 147).addBox(-4F, -2F, -6.667F, 8F, 4F, 4F)
            .texOffs(210, 117).addBox(-3F, -3F, -6.667F, 6F, 6F, 4F, new CubeDeformation(0.09F))
            .texOffs(216, 93).addBox(-2F, -4F, -6.667F, 4F, 8F, 4F)
            .texOffs(30, 147).addBox(-4.5F, -2F, -10F, 9F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(136, 105).addBox(-3.5F, -3.5F, -10F, 7F, 7F, 4F)
            .texOffs(178, 68).addBox(-2F, -4.5F, -10F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            .texOffs(0, 170).addBox(-5F, -2F, -10.5F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(230, 117).addBox(-4F, -4F, -10.5F, 8F, 8F, 2F)
            .texOffs(0, 105).addBox(-2F, -5F, -10.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 14F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(48, 39).addBox(-2.5F, -1F, -2.5F, 5F, 10F, 5F)
            .texOffs(130, 68).addBox(-3.5F, 0F, -2.5F, 7F, 8F, 5F)
            .texOffs(0, 39).addBox(-2.5F, 0F, -3.5F, 5F, 8F, 7F)
            , PartPose.offsetAndRotation(-6F, 9.006F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(166, 54).addBox(-3F, -1F, -3F, 6F, 8F, 6F)
            .texOffs(154, 147).addBox(-3F, 2.25F, -3F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(30, 138).addBox(-3.5F, 3.75F, -3.5F, 7F, 2F, 7F)
            .texOffs(50, 117).addBox(-4F, 5.25F, -4F, 8F, 2F, 8F)
            .texOffs(24, 105).addBox(-4F, 4.5F, -4.6F, 8F, 3F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(222, 21).addBox(-3.5F, -4.2F, -3.5F, 7F, 9F, 7F)
            .texOffs(74, 54).addBox(-5.5F, -3.2F, -3.5F, 11F, 7F, 7F)
            .texOffs(36, 21).addBox(-3.5F, -3.2F, -5.5F, 7F, 7F, 11F)
            .texOffs(24, 0).addBox(-3F, 0F, -3F, 6F, 15F, 6F)
            .texOffs(206, 176).addBox(5F, -1.8F, -4.6F, 1F, 2F, 2F)
            .texOffs(212, 176).addBox(5F, -1.8F, -1F, 1F, 2F, 2F)
            .texOffs(218, 176).addBox(5F, -1.8F, 2.6F, 1F, 2F, 2F)
            .texOffs(224, 176).addBox(5F, 1.6F, -4.6F, 1F, 2F, 2F)
            .texOffs(230, 176).addBox(5F, 1.6F, -1F, 1F, 2F, 2F)
            .texOffs(236, 176).addBox(5F, 1.6F, 2.6F, 1F, 2F, 2F)
            , PartPose.offsetAndRotation(14F, -15.2F, -1F, 0F, 0F, -0.06F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 128).addBox(-3.5F, -3.5F, -1.5F, 7F, 7F, 3F)
            .texOffs(68, 81).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F, new CubeDeformation(0.03F))
            .texOffs(142, 117).addBox(-3.5F, -1.5F, -3.5F, 7F, 3F, 7F, new CubeDeformation(0.06F))
            .texOffs(78, 163).addBox(-3.5F, -1.5F, -3.333F, 7F, 3F, 4F, new CubeDeformation(0.09F))
            .texOffs(20, 128).addBox(-3F, -3F, -3.333F, 6F, 6F, 4F, new CubeDeformation(0.06F))
            .texOffs(36, 117).addBox(-1.5F, -3.5F, -3.333F, 3F, 7F, 4F, new CubeDeformation(0.03F))
            .texOffs(178, 147).addBox(-4F, -2F, -6.667F, 8F, 4F, 4F)
            .texOffs(40, 128).addBox(-3F, -3F, -6.667F, 6F, 6F, 4F, new CubeDeformation(0.09F))
            .texOffs(232, 93).addBox(-2F, -4F, -6.667F, 4F, 8F, 4F)
            .texOffs(56, 147).addBox(-4.5F, -2F, -10F, 9F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(158, 105).addBox(-3.5F, -3.5F, -10F, 7F, 7F, 4F)
            .texOffs(194, 68).addBox(-2F, -4.5F, -10F, 4F, 9F, 4F, new CubeDeformation(0.03F))
            .texOffs(24, 170).addBox(-5F, -2F, -10.5F, 10F, 4F, 2F, new CubeDeformation(0.06F))
            .texOffs(60, 128).addBox(-4F, -4F, -10.5F, 8F, 8F, 2F)
            .texOffs(12, 105).addBox(-2F, -5F, -10.5F, 4F, 10F, 2F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, 14F, 0F, 0.75F, 0F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(68, 39).addBox(-2.5F, -1F, -2.5F, 5F, 10F, 5F)
            .texOffs(154, 68).addBox(-3.5F, 0F, -2.5F, 7F, 8F, 5F)
            .texOffs(24, 39).addBox(-2.5F, 0F, -3.5F, 5F, 8F, 7F)
            , PartPose.offsetAndRotation(6F, 9.006F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(190, 54).addBox(-3F, -1F, -3F, 6F, 8F, 6F)
            .texOffs(202, 147).addBox(-3F, 2.25F, -3F, 6F, 2F, 6F, new CubeDeformation(0.03F))
            .texOffs(58, 138).addBox(-3.5F, 3.75F, -3.5F, 7F, 2F, 7F)
            .texOffs(82, 117).addBox(-4F, 5.25F, -4F, 8F, 2F, 8F)
            .texOffs(56, 105).addBox(-4F, 4.5F, -4.6F, 8F, 3F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, 0F, 0F, 0.04F));
        espinilla_der.addOrReplaceChild("espinilla_der_p0", CubeListBuilder.create()
            .texOffs(230, 163).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(82, 176).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d0", CubeListBuilder.create()
            .texOffs(124, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 6F, -6.6F, 0F, 0.2F, 0F));
        espinilla_der.addOrReplaceChild("espinilla_der_d1", CubeListBuilder.create()
            .texOffs(138, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 6F, -6.6F));
        espinilla_der.addOrReplaceChild("espinilla_der_d2", CubeListBuilder.create()
            .texOffs(152, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 6F, -6.6F, 0F, -0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_p0", CubeListBuilder.create()
            .texOffs(242, 163).addBox(-1.5F, -3.19F, -1.5F, 3F, 4F, 3F)
            .texOffs(90, 176).addBox(-1F, -5.8F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -3F, 0.9F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d0", CubeListBuilder.create()
            .texOffs(166, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-2.667F, 6F, -6.6F, 0F, 0.2F, 0F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d1", CubeListBuilder.create()
            .texOffs(180, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 6F, -6.6F));
        espinilla_izq.addOrReplaceChild("espinilla_izq_d2", CubeListBuilder.create()
            .texOffs(194, 155).addBox(-1F, -1.5F, -2.5F, 2F, 3F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(2.667F, 6F, -6.6F, 0F, -0.2F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -9.12F, -8.35F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(0, 176).addBox(-6F, -1F, -1.5F, 12F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, -5.6F, -8.95F, 0.15F, 0F, 0F));
        PartDefinition craneo = cabeza.addOrReplaceChild("craneo", CubeListBuilder.create()
            .texOffs(0, 138).addBox(-5.5F, -2.5F, -3.85F, 11F, 5F, 4F)
            .texOffs(0, 68).addBox(-4.5F, -4.5F, -3.85F, 9F, 9F, 4F, new CubeDeformation(0.03F))
            .texOffs(88, 39).addBox(-2.5F, -5.5F, -3.85F, 5F, 11F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0F, -7.7F, -2.65F, -0.85F, 0F, 0F));
        PartDefinition broca_cabeza = craneo.addOrReplaceChild("broca_cabeza", CubeListBuilder.create()
            .texOffs(208, 155).addBox(-6F, -2.5F, -1F, 12F, 5F, 2F, new CubeDeformation(0.03F))
            .texOffs(94, 81).addBox(-5F, -5F, -1F, 10F, 10F, 2F, new CubeDeformation(0.06F))
            .texOffs(214, 54).addBox(-2.5F, -6F, -1F, 5F, 12F, 2F, new CubeDeformation(0.09F))
            , PartPose.offset(0F, 0F, -3.85F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d0", CubeListBuilder.create()
            .texOffs(110, 54).addBox(-4.5F, -4.5F, -2.5F, 9F, 9F, 5F)
            , PartPose.offset(0F, 0F, -2.1F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d1", CubeListBuilder.create()
            .texOffs(138, 54).addBox(-4.5F, -4.5F, -2.5F, 9F, 9F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2.1F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f0 = broca_cabeza.addOrReplaceChild("broca_cabeza_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.8F, 0.24F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d0", CubeListBuilder.create()
            .texOffs(118, 81).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f0.addOrReplaceChild("broca_cabeza_f0_d1", CubeListBuilder.create()
            .texOffs(142, 81).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d2", CubeListBuilder.create()
            .texOffs(166, 81).addBox(-3.5F, -3.5F, -2.5F, 7F, 7F, 5F)
            , PartPose.offset(0F, 0F, -5.7F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d3", CubeListBuilder.create()
            .texOffs(190, 81).addBox(-3.5F, -3.5F, -2.5F, 7F, 7F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5.7F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f3 = broca_cabeza.addOrReplaceChild("broca_cabeza_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -6.4F, 0.24F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d0", CubeListBuilder.create()
            .texOffs(80, 128).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f3.addOrReplaceChild("broca_cabeza_f3_d1", CubeListBuilder.create()
            .texOffs(100, 128).addBox(-4.5F, -4.5F, -0.5F, 9F, 9F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d4", CubeListBuilder.create()
            .texOffs(120, 128).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offset(0F, 0F, -9.3F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d5", CubeListBuilder.create()
            .texOffs(140, 128).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -9.3F, 0F, 0F, 0.785F));
        PartDefinition broca_cabeza_f6 = broca_cabeza.addOrReplaceChild("broca_cabeza_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -10F, 0.24F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d0", CubeListBuilder.create()
            .texOffs(0, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_cabeza_f6.addOrReplaceChild("broca_cabeza_f6_d1", CubeListBuilder.create()
            .texOffs(16, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d6", CubeListBuilder.create()
            .texOffs(160, 163).addBox(-1F, -1F, -2.5F, 2F, 2F, 5F)
            , PartPose.offset(0F, 0F, -12.9F));
        broca_cabeza.addOrReplaceChild("broca_cabeza_d7", CubeListBuilder.create()
            .texOffs(146, 176).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -15.9F, 0F, 0F, 0.785F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(150, 39).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(-0.6F, -4.2F, 0F, 0F, 0F, -0.22F));
        PartDefinition broca = antebrazo_der.addOrReplaceChild("broca", CubeListBuilder.create()
            .texOffs(0, 163).addBox(-6F, -2.5F, -1F, 12F, 5F, 2F)
            .texOffs(214, 81).addBox(-5F, -5F, -1F, 10F, 10F, 2F, new CubeDeformation(0.03F))
            .texOffs(228, 54).addBox(-2.5F, -6F, -1F, 5F, 12F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -10.5F));
        broca.addOrReplaceChild("broca_d0", CubeListBuilder.create()
            .texOffs(26, 68).addBox(-4.5F, -4.5F, -2F, 9F, 9F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca.addOrReplaceChild("broca_d1", CubeListBuilder.create()
            .texOffs(52, 68).addBox(-4.5F, -4.5F, -2F, 9F, 9F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_f0 = broca.addOrReplaceChild("broca_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d0", CubeListBuilder.create()
            .texOffs(0, 93).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f0.addOrReplaceChild("broca_f0_d1", CubeListBuilder.create()
            .texOffs(24, 93).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d2", CubeListBuilder.create()
            .texOffs(48, 93).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca.addOrReplaceChild("broca_d3", CubeListBuilder.create()
            .texOffs(72, 93).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_f3 = broca.addOrReplaceChild("broca_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d0", CubeListBuilder.create()
            .texOffs(180, 105).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f3.addOrReplaceChild("broca_f3_d1", CubeListBuilder.create()
            .texOffs(202, 105).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d4", CubeListBuilder.create()
            .texOffs(160, 128).addBox(-3F, -3F, -2F, 6F, 6F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca.addOrReplaceChild("broca_d5", CubeListBuilder.create()
            .texOffs(180, 128).addBox(-3F, -3F, -2F, 6F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0.785F));
        PartDefinition broca_f6 = broca.addOrReplaceChild("broca_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0.24F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d0", CubeListBuilder.create()
            .texOffs(86, 138).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f6.addOrReplaceChild("broca_f6_d1", CubeListBuilder.create()
            .texOffs(104, 138).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d6", CubeListBuilder.create()
            .texOffs(122, 138).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -11F));
        broca.addOrReplaceChild("broca_d7", CubeListBuilder.create()
            .texOffs(140, 138).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -11F, 0F, 0F, 0.785F));
        PartDefinition broca_f9 = broca.addOrReplaceChild("broca_f9", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -11.5F, 0.24F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d0", CubeListBuilder.create()
            .texOffs(32, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f9.addOrReplaceChild("broca_f9_d1", CubeListBuilder.create()
            .texOffs(48, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d8", CubeListBuilder.create()
            .texOffs(174, 163).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -14F));
        broca.addOrReplaceChild("broca_d9", CubeListBuilder.create()
            .texOffs(188, 163).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -14F, 0F, 0F, 0.785F));
        PartDefinition broca_f12 = broca.addOrReplaceChild("broca_f12", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -14.5F, 0.24F, 0F, 0F));
        broca_f12.addOrReplaceChild("broca_f12_d0", CubeListBuilder.create()
            .texOffs(164, 170).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_f12.addOrReplaceChild("broca_f12_d1", CubeListBuilder.create()
            .texOffs(176, 170).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca.addOrReplaceChild("broca_d10", CubeListBuilder.create()
            .texOffs(188, 170).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -17F));
        broca.addOrReplaceChild("broca_d11", CubeListBuilder.create()
            .texOffs(154, 176).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -19.5F, 0F, 0F, 0.785F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(194, 39).addBox(-5F, -1F, -6F, 10F, 2F, 12F)
            , PartPose.offsetAndRotation(0.6F, -4.2F, 0F, 0F, 0F, 0.22F));
        PartDefinition broca_izq = antebrazo_izq.addOrReplaceChild("broca_izq", CubeListBuilder.create()
            .texOffs(28, 163).addBox(-6F, -2.5F, -1F, 12F, 5F, 2F)
            .texOffs(96, 93).addBox(-5F, -5F, -1F, 10F, 10F, 2F, new CubeDeformation(0.03F))
            .texOffs(242, 54).addBox(-2.5F, -6F, -1F, 5F, 12F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 0F, -10.5F));
        broca_izq.addOrReplaceChild("broca_izq_d0", CubeListBuilder.create()
            .texOffs(78, 68).addBox(-4.5F, -4.5F, -2F, 9F, 9F, 4F)
            , PartPose.offset(0F, 0F, -2F));
        broca_izq.addOrReplaceChild("broca_izq_d1", CubeListBuilder.create()
            .texOffs(104, 68).addBox(-4.5F, -4.5F, -2F, 9F, 9F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f0 = broca_izq.addOrReplaceChild("broca_izq_f0", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, 0.24F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d0", CubeListBuilder.create()
            .texOffs(120, 93).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f0.addOrReplaceChild("broca_izq_f0_d1", CubeListBuilder.create()
            .texOffs(144, 93).addBox(-5.5F, -5.5F, -0.5F, 11F, 11F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d2", CubeListBuilder.create()
            .texOffs(168, 93).addBox(-4F, -4F, -2F, 8F, 8F, 4F)
            , PartPose.offset(0F, 0F, -5F));
        broca_izq.addOrReplaceChild("broca_izq_d3", CubeListBuilder.create()
            .texOffs(192, 93).addBox(-4F, -4F, -2F, 8F, 8F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f3 = broca_izq.addOrReplaceChild("broca_izq_f3", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -5.5F, 0.24F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d0", CubeListBuilder.create()
            .texOffs(224, 105).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f3.addOrReplaceChild("broca_izq_f3_d1", CubeListBuilder.create()
            .texOffs(0, 117).addBox(-5F, -5F, -0.5F, 10F, 10F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d4", CubeListBuilder.create()
            .texOffs(200, 128).addBox(-3F, -3F, -2F, 6F, 6F, 4F)
            , PartPose.offset(0F, 0F, -8F));
        broca_izq.addOrReplaceChild("broca_izq_d5", CubeListBuilder.create()
            .texOffs(220, 128).addBox(-3F, -3F, -2F, 6F, 6F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f6 = broca_izq.addOrReplaceChild("broca_izq_f6", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -8.5F, 0.24F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d0", CubeListBuilder.create()
            .texOffs(158, 138).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f6.addOrReplaceChild("broca_izq_f6_d1", CubeListBuilder.create()
            .texOffs(176, 138).addBox(-4F, -4F, -0.5F, 8F, 8F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d6", CubeListBuilder.create()
            .texOffs(194, 138).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F)
            , PartPose.offset(0F, 0F, -11F));
        broca_izq.addOrReplaceChild("broca_izq_d7", CubeListBuilder.create()
            .texOffs(212, 138).addBox(-2.5F, -2.5F, -2F, 5F, 5F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -11F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f9 = broca_izq.addOrReplaceChild("broca_izq_f9", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -11.5F, 0.24F, 0F, 0F));
        broca_izq_f9.addOrReplaceChild("broca_izq_f9_d0", CubeListBuilder.create()
            .texOffs(64, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f9.addOrReplaceChild("broca_izq_f9_d1", CubeListBuilder.create()
            .texOffs(80, 155).addBox(-3.5F, -3.5F, -0.5F, 7F, 7F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d8", CubeListBuilder.create()
            .texOffs(202, 163).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F)
            , PartPose.offset(0F, 0F, -14F));
        broca_izq.addOrReplaceChild("broca_izq_d9", CubeListBuilder.create()
            .texOffs(216, 163).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, -14F, 0F, 0F, 0.785F));
        PartDefinition broca_izq_f12 = broca_izq.addOrReplaceChild("broca_izq_f12", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, 0F, -14.5F, 0.24F, 0F, 0F));
        broca_izq_f12.addOrReplaceChild("broca_izq_f12_d0", CubeListBuilder.create()
            .texOffs(200, 170).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F)
            , PartPose.offset(0F, 0F, 0F));
        broca_izq_f12.addOrReplaceChild("broca_izq_f12_d1", CubeListBuilder.create()
            .texOffs(212, 170).addBox(-2.5F, -2.5F, -0.5F, 5F, 5F, 1F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.785F));
        broca_izq.addOrReplaceChild("broca_izq_d10", CubeListBuilder.create()
            .texOffs(224, 170).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offset(0F, 0F, -17F));
        broca_izq.addOrReplaceChild("broca_izq_d11", CubeListBuilder.create()
            .texOffs(162, 176).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 0F, -19.5F, 0F, 0F, 0.785F));
        return LayerDefinition.create(malla, 256, 256);
    }

    static LayerDefinition clay_ancho_b_barril() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(50, 70).addBox(-6.5F, -14.5F, -5.5F, 13F, 3F, 11F)
            .texOffs(178, 0).addBox(-3.5F, -13F, -6F, 7F, 14F, 12F)
            .texOffs(152, 30).addBox(-5.5F, -11F, -6F, 11F, 10F, 12F)
            .texOffs(132, 0).addBox(-3.5F, -11F, -8F, 7F, 10F, 16F)
            .texOffs(80, 30).addBox(-13F, -12F, -5F, 26F, 12F, 10F)
            .texOffs(0, 52).addBox(-15F, -10F, -5F, 30F, 8F, 10F)
            .texOffs(0, 30).addBox(-13F, -10F, -7F, 26F, 8F, 14F)
            .texOffs(34, 0).addBox(-4.8F, -13.5F, -7.5F, 0F, 15F, 15F, Set.of(Direction.WEST))
            .texOffs(64, 0).addBox(-5.8F, -12.5F, -7.5F, 2F, 13F, 15F)
            .texOffs(0, 0).addBox(-4.8F, -12.5F, -8.5F, 0F, 13F, 17F, Set.of(Direction.WEST))
            .texOffs(140, 84).addBox(-16F, -9F, -3F, 3F, 6F, 6F)
            .texOffs(49, 0).addBox(4.8F, -13.5F, -7.5F, 0F, 15F, 15F, Set.of(Direction.WEST))
            .texOffs(98, 0).addBox(3.8F, -12.5F, -7.5F, 2F, 13F, 15F)
            .texOffs(17, 0).addBox(4.8F, -12.5F, -8.5F, 0F, 13F, 17F, Set.of(Direction.WEST))
            .texOffs(158, 84).addBox(13F, -9F, -3F, 3F, 6F, 6F)
            .texOffs(196, 106).addBox(-2.5F, -9F, -9F, 5F, 5F, 1F)
            .texOffs(220, 106).addBox(-6F, -16F, -5.5F, 12F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(20, 106).addBox(-6F, -16F, -3.5F, 2F, 2F, 7F)
            .texOffs(0, 116).addBox(-6F, -16F, 3.5F, 12F, 2F, 2F, new CubeDeformation(0.03F))
            .texOffs(38, 106).addBox(4F, -16F, -3.5F, 2F, 2F, 7F)
            .texOffs(92, 106).addBox(-4F, -14.4F, -3.5F, 8F, 1F, 7F)
            , PartPose.offset(0F, 14.504F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            , PartPose.offset(0F, -14F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(100, 84).addBox(-5F, -3F, -3F, 4F, 6F, 6F)
            .texOffs(92, 96).addBox(-6F, -2F, -3F, 6F, 4F, 6F, new CubeDeformation(0.03F))
            .texOffs(52, 84).addBox(-5F, -2F, -4F, 4F, 4F, 8F)
            .texOffs(56, 106).addBox(-5F, 2F, -2.5F, 4F, 4F, 5F)
            , PartPose.offsetAndRotation(-15.5F, -8F, 0F, 0F, 0F, 0.06F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(32, 96).addBox(-3.5F, -1F, -4F, 7F, 2F, 8F)
            .texOffs(118, 52).addBox(-3.5F, 1F, -4F, 7F, 9F, 8F)
            .texOffs(210, 70).addBox(-5.5F, 3F, -4F, 11F, 5F, 8F)
            .texOffs(80, 52).addBox(-3.5F, 3F, -6F, 7F, 5F, 12F)
            .texOffs(140, 96).addBox(-4.8F, 9F, -5F, 3F, 3F, 7F)
            .texOffs(160, 96).addBox(-1.5F, 9F, -5F, 3F, 3F, 7F)
            .texOffs(180, 96).addBox(1.8F, 9F, -5F, 3F, 3F, 7F)
            , PartPose.offsetAndRotation(-3F, 3F, 0F, -0.16F, 0F, -0.048F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 84).addBox(-3F, -2F, -3.5F, 6F, 5F, 7F)
            , PartPose.offsetAndRotation(-5.5F, 14.504F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(162, 70).addBox(-2.5F, -2F, -4F, 5F, 7F, 7F)
            .texOffs(210, 84).addBox(-4.5F, 0F, -4F, 9F, 3F, 7F)
            .texOffs(98, 70).addBox(-2.5F, 0F, -6F, 5F, 3F, 11F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(120, 84).addBox(1F, -3F, -3F, 4F, 6F, 6F)
            .texOffs(116, 96).addBox(0F, -2F, -3F, 6F, 4F, 6F, new CubeDeformation(0.03F))
            .texOffs(76, 84).addBox(1F, -2F, -4F, 4F, 4F, 8F)
            .texOffs(74, 106).addBox(1F, 2F, -2.5F, 4F, 4F, 5F)
            , PartPose.offsetAndRotation(15.5F, -8F, 0F, 0F, 0F, -0.06F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(62, 96).addBox(-3.5F, -1F, -4F, 7F, 2F, 8F)
            .texOffs(216, 52).addBox(-3F, 1F, -3.5F, 6F, 8F, 7F)
            .texOffs(176, 84).addBox(-5F, 3F, -3.5F, 10F, 4F, 7F)
            .texOffs(148, 52).addBox(-3F, 3F, -5.5F, 6F, 4F, 11F)
            .texOffs(200, 96).addBox(-4.8F, 8F, -5F, 3F, 3F, 7F)
            .texOffs(220, 96).addBox(-1.5F, 8F, -5F, 3F, 3F, 7F)
            .texOffs(0, 106).addBox(1.8F, 8F, -5F, 3F, 3F, 7F)
            , PartPose.offsetAndRotation(3F, 3F, 0F, -0.16F, 0F, 0.048F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(26, 84).addBox(-3F, -2F, -3.5F, 6F, 5F, 7F)
            , PartPose.offsetAndRotation(5.5F, 14.504F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(186, 70).addBox(-2.5F, -2F, -4F, 5F, 7F, 7F)
            .texOffs(0, 96).addBox(-4.5F, 0F, -4F, 9F, 3F, 7F)
            .texOffs(130, 70).addBox(-2.5F, 0F, -6F, 5F, 3F, 11F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.5F, -9.1F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(182, 52).addBox(-4.5F, -5F, -4F, 9F, 7F, 8F)
            , PartPose.offset(0F, -1.5F, 1F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(0, 70).addBox(-7.5F, -2F, -7F, 13F, 2F, 12F)
            .texOffs(148, 106).addBox(-4F, -5F, -3.5F, 6F, 3F, 5F)
            .texOffs(170, 106).addBox(-5F, -4F, -3.5F, 8F, 1F, 5F)
            .texOffs(122, 106).addBox(-4F, -4F, -4.5F, 6F, 1F, 7F)
            .texOffs(208, 106).addBox(-2.5F, -6F, -2.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(1F, -6F, 2F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition steinriese_pequeno_diestro() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-7F, -14.5F, -5F, 14F, 4F, 10F)
            .texOffs(0, 0).addBox(-6F, -14.5F, -6F, 12F, 4F, 12F, new CubeDeformation(0.03F))
            .texOffs(24, 93).addBox(-7.1F, -13.3F, -6.4F, 5F, 2F, 2F)
            .texOffs(0, 78).addBox(3.4F, -13.1F, -0.4F, 4F, 2F, 6F)
            .texOffs(74, 78).addBox(-7.6F, -13.9F, 0.5F, 4F, 2F, 5F)
            , PartPose.offset(0F, 13.2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 16).addBox(-5F, -2.6F, -4.7F, 10F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -14.5F, 0F, -0.13F, 0F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(18, 43).addBox(-6F, -3F, -10F, 12F, 3F, 9F)
            .texOffs(0, 16).addBox(-5F, -3F, -11F, 10F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(52, 93).addBox(2.4F, -2.5F, -11.3F, 4F, 2F, 2F)
            .texOffs(20, 78).addBox(-6.5F, -2.3F, -7.5F, 3F, 2F, 6F)
            .texOffs(38, 93).addBox(-5.1F, -2.4F, -1.5F, 5F, 2F, 2F)
            .texOffs(114, 93).addBox(1F, -4F, -1F, 5F, 1F, 1F)
            .texOffs(52, 86).addBox(5F, -4F, -5F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 0F, 5.5F, -0.24F, 0F, -0.1F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(64, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(112, 86).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(3.5F, -3.5F, -2.5F));
        tapa.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, -3.1F, -5.5F, -1.571F, 0F, 0F));
        torso.addOrReplaceChild("tronco", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-3F, 0F, -1.5F, 6F, 10F, 3F)
            .texOffs(48, 0).addBox(-2F, 0F, -2.5F, 4F, 10F, 5F)
            , PartPose.offset(0F, -10.5F, 0F));
        torso.addOrReplaceChild("cadera", CubeListBuilder.create()
            .texOffs(20, 67).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 67).addBox(-2.5F, -3F, -2.5F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            .texOffs(52, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 13.2F, 0F, 0F, 0F, 0.5F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 5.8F, 0F, 0F, 0F, -0.2F));
        pierna_der.addOrReplaceChild("rodilla_der", CubeListBuilder.create()
            .texOffs(74, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(120, 86).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(-1.5F, 5.8F, 0F));
        pierna_der.addOrReplaceChild("muslo_der", CubeListBuilder.create()
            .texOffs(74, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(84, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-1.5F, 2.9F, 0F, 0F, -1.571F, 0F));
        espinilla_der.addOrReplaceChild("pie_der", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(32, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 3.1F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 13.2F, 0F, 0F, 0F, -0.5F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 5.8F, 0F, 0F, 0F, 0.2F));
        pierna_izq.addOrReplaceChild("rodilla_izq", CubeListBuilder.create()
            .texOffs(84, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(0, 93).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(82, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(1.5F, 5.8F, 0F));
        pierna_izq.addOrReplaceChild("muslo_izq", CubeListBuilder.create()
            .texOffs(26, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(58, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(1.5F, 2.9F, 0F, 0F, 0.7F, 0F));
        espinilla_izq.addOrReplaceChild("pie_izq", CubeListBuilder.create()
            .texOffs(96, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(106, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.1F, 0F, 0F, 1.571F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-3.5F, -10.5F, 0F, 0F, 0F, -0.3F));
        brazo_der.addOrReplaceChild("hombro_der", CubeListBuilder.create()
            .texOffs(60, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(80, 16).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-5F, 2F, 0F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-8.8F, 4.5F, 0F, -0.16F, 0F, 0.3F));
        antebrazo_der.addOrReplaceChild("canto1_der", CubeListBuilder.create()
            .texOffs(94, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(8, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 1.08F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto1_izq", CubeListBuilder.create()
            .texOffs(104, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(16, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(102, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 3.24F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto2_der", CubeListBuilder.create()
            .texOffs(24, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(0, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(92, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 5.76F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto3_der", CubeListBuilder.create()
            .texOffs(38, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F)
            .texOffs(78, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.09F))
            .texOffs(42, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0.7F, 9F, 0F, 0F, 0F, -0.628F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(3.5F, -10.5F, 0F, 0F, 0F, 0.3F));
        brazo_izq.addOrReplaceChild("hombro_izq", CubeListBuilder.create()
            .texOffs(92, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(0, 30).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(5F, 2F, 0F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(8.8F, 4.5F, 0F, -0.16F, 0F, -0.3F));
        antebrazo_izq.addOrReplaceChild("canto2_izq", CubeListBuilder.create()
            .texOffs(38, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(12, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(106, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 1.44F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto3_izq", CubeListBuilder.create()
            .texOffs(56, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F)
            .texOffs(94, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.09F))
            .texOffs(60, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(-0.7F, 4.68F, 0F, 0F, 0F, 0.628F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_pequeno_zurdo() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-7F, -14.5F, -5F, 14F, 4F, 10F)
            .texOffs(0, 0).addBox(-6F, -14.5F, -6F, 12F, 4F, 12F, new CubeDeformation(0.03F))
            .texOffs(24, 93).addBox(-7.1F, -13.3F, -6.4F, 5F, 2F, 2F)
            .texOffs(0, 78).addBox(3.4F, -13.1F, -0.4F, 4F, 2F, 6F)
            .texOffs(74, 78).addBox(-7.6F, -13.9F, 0.5F, 4F, 2F, 5F)
            , PartPose.offset(0F, 13.2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 16).addBox(-5F, -2.6F, -4.7F, 10F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -14.5F, 0F, -0.13F, 0F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(18, 43).addBox(-6F, -3F, -10F, 12F, 3F, 9F)
            .texOffs(0, 16).addBox(-5F, -3F, -11F, 10F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(52, 93).addBox(2.4F, -2.5F, -11.3F, 4F, 2F, 2F)
            .texOffs(20, 78).addBox(-6.5F, -2.3F, -7.5F, 3F, 2F, 6F)
            .texOffs(38, 93).addBox(-5.1F, -2.4F, -1.5F, 5F, 2F, 2F)
            .texOffs(114, 93).addBox(1F, -4F, -1F, 5F, 1F, 1F)
            .texOffs(52, 86).addBox(5F, -4F, -5F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 0F, 5.5F, -0.24F, 0F, -0.1F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(64, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(112, 86).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(3.5F, -3.5F, -2.5F));
        tapa.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, -3.1F, -5.5F, -1.571F, 0F, 0F));
        torso.addOrReplaceChild("tronco", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-3F, 0F, -1.5F, 6F, 10F, 3F)
            .texOffs(48, 0).addBox(-2F, 0F, -2.5F, 4F, 10F, 5F)
            , PartPose.offset(0F, -10.5F, 0F));
        torso.addOrReplaceChild("cadera", CubeListBuilder.create()
            .texOffs(20, 67).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 67).addBox(-2.5F, -3F, -2.5F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            .texOffs(52, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 13.2F, 0F, 0F, 0F, 0.5F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 5.8F, 0F, 0F, 0F, -0.2F));
        pierna_der.addOrReplaceChild("rodilla_der", CubeListBuilder.create()
            .texOffs(74, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(120, 86).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(-1.5F, 5.8F, 0F));
        pierna_der.addOrReplaceChild("muslo_der", CubeListBuilder.create()
            .texOffs(74, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(84, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-1.5F, 2.9F, 0F, 0F, -0.7F, 0F));
        espinilla_der.addOrReplaceChild("pie_der", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(32, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 3.1F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 13.2F, 0F, 0F, 0F, -0.5F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 5.8F, 0F, 0F, 0F, 0.2F));
        pierna_izq.addOrReplaceChild("rodilla_izq", CubeListBuilder.create()
            .texOffs(84, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(0, 93).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(82, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(1.5F, 5.8F, 0F));
        pierna_izq.addOrReplaceChild("muslo_izq", CubeListBuilder.create()
            .texOffs(26, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(58, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(1.5F, 2.9F, 0F));
        espinilla_izq.addOrReplaceChild("pie_izq", CubeListBuilder.create()
            .texOffs(96, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(106, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.1F, 0F, 0F, 1.571F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-3.5F, -10.5F, 0F, 0F, 0F, -0.3F));
        brazo_der.addOrReplaceChild("hombro_der", CubeListBuilder.create()
            .texOffs(60, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(80, 16).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-5F, 2F, 0F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-8.8F, 4.5F, 0F, -0.16F, 0F, 0.3F));
        antebrazo_der.addOrReplaceChild("canto2_der", CubeListBuilder.create()
            .texOffs(24, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(0, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(92, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 1.44F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto3_der", CubeListBuilder.create()
            .texOffs(38, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F)
            .texOffs(78, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.09F))
            .texOffs(42, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0.7F, 4.68F, 0F, 0F, 0F, -0.628F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(3.5F, -10.5F, 0F, 0F, 0F, 0.3F));
        brazo_izq.addOrReplaceChild("hombro_izq", CubeListBuilder.create()
            .texOffs(92, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(0, 30).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(5F, 2F, 0F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(8.8F, 4.5F, 0F, -0.16F, 0F, -0.3F));
        antebrazo_izq.addOrReplaceChild("canto1_der", CubeListBuilder.create()
            .texOffs(94, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(8, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 1.08F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto1_izq", CubeListBuilder.create()
            .texOffs(104, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(16, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(102, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 3.24F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto2_izq", CubeListBuilder.create()
            .texOffs(38, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(12, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(106, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 5.76F, 0F, 0F, 0F, 0.628F));
        antebrazo_izq.addOrReplaceChild("canto3_izq", CubeListBuilder.create()
            .texOffs(56, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F)
            .texOffs(94, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.09F))
            .texOffs(60, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(-0.7F, 9F, 0F, 0F, 0F, 0.628F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_pequeno_manco() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-7F, -14.5F, -5F, 14F, 4F, 10F)
            .texOffs(0, 0).addBox(-6F, -14.5F, -6F, 12F, 4F, 12F, new CubeDeformation(0.03F))
            .texOffs(24, 93).addBox(-7.1F, -13.3F, -6.4F, 5F, 2F, 2F)
            .texOffs(0, 78).addBox(3.4F, -13.1F, -0.4F, 4F, 2F, 6F)
            .texOffs(74, 78).addBox(-7.6F, -13.9F, 0.5F, 4F, 2F, 5F)
            , PartPose.offset(0F, 13.2F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 16).addBox(-5F, -2.6F, -4.7F, 10F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -14.5F, 0F, -0.13F, 0F, 0F));
        PartDefinition tapa = cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(18, 43).addBox(-6F, -3F, -10F, 12F, 3F, 9F)
            .texOffs(0, 16).addBox(-5F, -3F, -11F, 10F, 3F, 11F, new CubeDeformation(0.03F))
            .texOffs(52, 93).addBox(2.4F, -2.5F, -11.3F, 4F, 2F, 2F)
            .texOffs(20, 78).addBox(-6.5F, -2.3F, -7.5F, 3F, 2F, 6F)
            .texOffs(38, 93).addBox(-5.1F, -2.4F, -1.5F, 5F, 2F, 2F)
            .texOffs(114, 93).addBox(1F, -4F, -1F, 5F, 1F, 1F)
            .texOffs(52, 86).addBox(5F, -4F, -5F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 0F, 5.5F, -0.24F, 0F, -0.1F));
        tapa.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(64, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(112, 86).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(3.5F, -3.5F, -2.5F));
        tapa.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offsetAndRotation(0F, -3.1F, -5.5F, -1.571F, 0F, 0F));
        torso.addOrReplaceChild("tronco", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-3F, 0F, -1.5F, 6F, 10F, 3F)
            .texOffs(48, 0).addBox(-2F, 0F, -2.5F, 4F, 10F, 5F)
            , PartPose.offset(0F, -10.5F, 0F));
        torso.addOrReplaceChild("cadera", CubeListBuilder.create()
            .texOffs(20, 67).addBox(-3F, -2.5F, -2.5F, 6F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(0, 67).addBox(-2.5F, -3F, -2.5F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            .texOffs(52, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 0F, -0.6F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 13.2F, 0F, 0F, 0F, 0.5F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-1.5F, 5.8F, 0F, 0F, 0F, -0.2F));
        pierna_der.addOrReplaceChild("rodilla_der", CubeListBuilder.create()
            .texOffs(74, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(120, 86).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F)
            , PartPose.offset(-1.5F, 5.8F, 0F));
        pierna_der.addOrReplaceChild("muslo_der", CubeListBuilder.create()
            .texOffs(74, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(84, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-1.5F, 2.9F, 0F));
        espinilla_der.addOrReplaceChild("pie_der", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(32, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.1F, 0F, 0F, -0.7F, 0F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 13.2F, 0F, 0F, 0F, -0.5F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(1.5F, 5.8F, 0F, 0F, 0F, 0.2F));
        pierna_izq.addOrReplaceChild("rodilla_izq", CubeListBuilder.create()
            .texOffs(84, 93).addBox(-1.5F, -1F, -4.4F, 3F, 2F, 2F)
            .texOffs(0, 93).addBox(-1F, -1.5F, -4.4F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(82, 86).addBox(-1F, -1F, -4.9F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offset(1.5F, 5.8F, 0F));
        pierna_izq.addOrReplaceChild("muslo_izq", CubeListBuilder.create()
            .texOffs(26, 56).addBox(-3.5F, -2.5F, -3F, 7F, 5F, 6F)
            .texOffs(58, 30).addBox(-2.5F, -2.5F, -4F, 5F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(1.5F, 2.9F, 0F, 0F, 1.571F, 0F));
        espinilla_izq.addOrReplaceChild("pie_izq", CubeListBuilder.create()
            .texOffs(96, 56).addBox(-2.5F, -2.5F, -3F, 5F, 5F, 6F)
            .texOffs(106, 30).addBox(-1.5F, -2.5F, -4F, 3F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.1F, 0F, 0F, 1.571F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-3.5F, -10.5F, 0F, 0F, 0F, -0.3F));
        brazo_der.addOrReplaceChild("hombro_der", CubeListBuilder.create()
            .texOffs(60, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(80, 16).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(-5F, 2F, 0F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            , PartPose.offsetAndRotation(-8.8F, 4.5F, 0F, -0.16F, 0F, 0.3F));
        antebrazo_der.addOrReplaceChild("canto1_der", CubeListBuilder.create()
            .texOffs(94, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(8, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(92, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 1.08F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto1_izq", CubeListBuilder.create()
            .texOffs(104, 93).addBox(-1.5F, -1F, -1F, 3F, 2F, 2F)
            .texOffs(16, 93).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(102, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 3.24F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto2_der", CubeListBuilder.create()
            .texOffs(24, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(0, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(92, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(-0.7F, 5.76F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto2_izq", CubeListBuilder.create()
            .texOffs(38, 86).addBox(-2F, -1.5F, -1.5F, 4F, 3F, 3F)
            .texOffs(12, 86).addBox(-1.5F, -2F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0.03F))
            .texOffs(106, 78).addBox(-1.5F, -1.5F, -2F, 3F, 3F, 4F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 8.64F, 0F, 0F, 0F, -0.628F));
        antebrazo_der.addOrReplaceChild("canto3_der", CubeListBuilder.create()
            .texOffs(38, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F, new CubeDeformation(0.03F))
            .texOffs(78, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(42, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.7F, 11.88F, 0F, 0F, 0F, -0.628F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(3.5F, -10.5F, 0F, 0F, 0F, 0.3F));
        brazo_izq.addOrReplaceChild("hombro_izq", CubeListBuilder.create()
            .texOffs(92, 43).addBox(-5F, -2.5F, -3F, 10F, 5F, 6F)
            .texOffs(0, 30).addBox(-4F, -2.5F, -4F, 8F, 5F, 8F, new CubeDeformation(0.03F))
            , PartPose.offset(5F, 2F, 0F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            , PartPose.offsetAndRotation(8.8F, 4.5F, 0F, -0.16F, 0F, -0.3F));
        antebrazo_izq.addOrReplaceChild("canto3_izq", CubeListBuilder.create()
            .texOffs(56, 78).addBox(-2.5F, -2F, -2F, 5F, 4F, 4F)
            .texOffs(94, 67).addBox(-2F, -2.5F, -2F, 4F, 5F, 4F, new CubeDeformation(0.03F))
            .texOffs(60, 67).addBox(-2F, -2F, -2.5F, 4F, 4F, 5F, new CubeDeformation(0.06F))
            , PartPose.offsetAndRotation(0.7F, 1.8F, 0F, 0F, 0F, 0.628F));
        return LayerDefinition.create(malla, 128, 128);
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

    static LayerDefinition tinta() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        raiz.addOrReplaceChild("tinta", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, 0F, -2F, 4F, 4F, 4F)
            , PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(malla, 32, 32);
    }
}
