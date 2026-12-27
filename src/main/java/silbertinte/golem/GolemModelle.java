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
    static LayerDefinition crear(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> lehmling_diminuto();
            case "lehmling_pequeno" -> lehmling_pequeno();
            case "lehmling_ancho" -> lehmling_ancho();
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
            case "tracht" -> tracht();
            default -> throw new IllegalArgumentException(cuerpo);
        };
    }

    /** Postura de apagado: lo que se suma a cada pieza. */
    static void apagar(String cuerpo, Function<String, ModelPart> pieza) {
        switch (cuerpo) {
            case "lehmling_diminuto" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("dentro"), 0F, 1.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), 0F, 1.7F, 0F, 0.06F, 0F, -0.1F);
                suma(pieza.apply("torso"), 0F, 0.233F, 0F, 0.22F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "lehmling_pequeno" -> {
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
            case "lehmling_ancho" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.534F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.534F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("dentro"), 0F, 2.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), 0F, 2.7F, 0F, 0.06F, 0F, -0.1F);
                suma(pieza.apply("torso"), 0F, 0.534F, 0F, 0.22F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "lehmling_grande" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.467F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.467F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.45F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.45F, 0F, 0F);
                suma(pieza.apply("dentro"), 0F, 2.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), 0F, 2.7F, 0F, 0.06F, 0F, -0.1F);
                suma(pieza.apply("torso"), 0F, 0.467F, 0F, 0.22F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "lehmling_coloso" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.951F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.951F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("dentro"), 0F, 3.5F, 0F, 0F, 0F, 0F);
                suma(pieza.apply("tapa"), 0F, 3.7F, 0F, 0.06F, 0F, -0.1F);
                suma(pieza.apply("torso"), 0F, 0.951F, 0F, 0.22F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "silberling_diminuto" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.523F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.523F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("cana_der"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("cana_izq"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("capa"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.523F, 0F, 0.34F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.5F, 0F, 0.05F);
            }
            case "silberling_pequeno" -> {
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
            case "silberling_ancho" -> {
                suma(pieza.apply("pierna_der"), 0F, 1.183F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 1.183F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("cana_der"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("cana_izq"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("capa"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 1.183F, 0F, 0.34F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.5F, 0F, 0.05F);
            }
            case "silberling_grande" -> {
                suma(pieza.apply("pierna_der"), 0F, 1.047F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 1.047F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("cana_der"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("cana_izq"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("capa"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 1.047F, 0F, 0.34F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.5F, 0F, 0.05F);
            }
            case "silberling_coloso" -> {
                suma(pieza.apply("pierna_der"), 0F, 2.103F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 2.103F, 0F, -0.36F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.52F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("cana_der"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("cana_izq"), 0F, 0F, 0F, -0.16F, 0F, 0F);
                suma(pieza.apply("capa"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 2.103F, 0F, 0.34F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.5F, 0F, 0.05F);
            }
            case "steinriese_diminuto" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.233F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
                suma(pieza.apply("guijarro_0"), 0.479F, 11.07F, -5.951F, 0F, 0F, 0F);
            }
            case "steinriese_pequeno" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.661F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.661F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.661F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
                suma(pieza.apply("guijarro_0"), 0.683F, 23.303F, -7.623F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_1"), -0.085F, 26.576F, -6.8F, 0F, 0F, 0F);
            }
            case "steinriese_ancho" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.531F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.531F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.531F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
                suma(pieza.apply("guijarro_0"), 0.924F, 24.287F, -7.214F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_1"), -0.438F, 27.93F, -6.466F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_2"), 1.041F, 22.902F, -3.48F, 0F, 0F, 0F);
            }
            case "steinriese_grande" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.465F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.3F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.465F, 0F, 0.2F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
                suma(pieza.apply("guijarro_0"), 0.92F, 26.661F, -10.456F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_1"), -0.491F, 30.336F, -9.714F, 0F, 0F, 0F);
                suma(pieza.apply("guijarro_2"), 1.038F, 25.277F, -6.722F, 0F, 0F, 0F);
            }
            case "steinriese_coloso" -> {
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
            case "eichenriese_diminuto" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.248F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.248F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("barba"), 0F, 0F, 0F, -0.4F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.248F, 0F, 0.24F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "eichenriese_pequeno" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.676F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.676F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("barba"), 0F, 0F, 0F, -0.4F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.676F, 0F, 0.24F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "eichenriese_ancho" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.553F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.553F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("barba"), 0F, 0F, 0F, -0.4F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.553F, 0F, 0.24F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "eichenriese_grande" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.494F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.494F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("barba"), 0F, 0F, 0F, -0.4F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.494F, 0F, 0.24F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.32F, 0F, 0.05F);
            }
            case "eichenriese_coloso" -> {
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
            case "minero_diminuto" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.233F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.65F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.65F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.233F, 0F, 0.26F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "minero_pequeno" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.662F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.662F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.25F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.25F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.662F, 0F, 0.26F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "minero_ancho" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.534F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.534F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.534F, 0F, 0.26F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "minero_grande" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.467F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.467F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.55F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.55F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.467F, 0F, 0.26F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            case "minero_coloso" -> {
                suma(pieza.apply("pierna_der"), 0F, 0.951F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("pierna_izq"), 0F, 0.951F, 0F, -0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_der"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("espinilla_izq"), 0F, 0F, 0F, 0.5F, 0F, 0F);
                suma(pieza.apply("brazo_der"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("brazo_izq"), 0F, 0F, 0F, -0.35F, 0F, 0F);
                suma(pieza.apply("torso"), 0F, 0.951F, 0F, 0.26F, 0F, 0.03F);
                suma(pieza.apply("cabeza"), 0F, 0F, 0F, 0.4F, 0F, 0.05F);
            }
            default -> throw new IllegalArgumentException(cuerpo);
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

    /** Medio lado del sello en bloques, pixeles de su trazo y fila de siegel.png. */
    static float[] sello(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> new float[] {0.094F, 5, 0};
            case "lehmling_pequeno" -> new float[] {0.094F, 5, 0};
            case "lehmling_ancho" -> new float[] {0.125F, 5, 0};
            case "lehmling_grande" -> new float[] {0.125F, 5, 0};
            case "lehmling_coloso" -> new float[] {0.125F, 5, 0};
            case "silberling_diminuto" -> new float[] {0.094F, 5, 0};
            case "silberling_pequeno" -> new float[] {0.094F, 5, 0};
            case "silberling_ancho" -> new float[] {0.125F, 5, 0};
            case "silberling_grande" -> new float[] {0.125F, 5, 0};
            case "silberling_coloso" -> new float[] {0.125F, 5, 0};
            case "steinriese_diminuto" -> new float[] {0.094F, 5, 0};
            case "steinriese_pequeno" -> new float[] {0.094F, 5, 0};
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
            default -> throw new IllegalArgumentException(cuerpo);
        };
    }

    /** x, y, z desde el pivote de la pieza, y escala: sombrero (cabeza), mochila y bufanda (torso). */
    static float[][] ropa(String cuerpo) {
        return switch (cuerpo) {
            case "lehmling_diminuto" -> new float[][] {{-1F, -2F, -1F, 1F}, {0F, -5.5F, 5F, 0.62F}, {0F, -6.7F, 0F, 1.069F}};
            case "lehmling_pequeno" -> new float[][] {{-1F, -2F, -1F, 1F}, {0F, -10.5F, 6.5F, 0.9F}, {0F, -13.4F, 0F, 1.15F}};
            case "lehmling_ancho" -> new float[][] {{-1F, -2F, -1F, 1F}, {0F, -10.5F, 5F, 1.182F}, {0F, -13.2F, -0.4F, 1.188F}};
            case "lehmling_grande" -> new float[][] {{-1F, -2F, -1F, 1.222F}, {0F, -13.5F, 9.5F, 1.455F}, {0F, -16.2F, -2.4F, 1.438F}};
            case "lehmling_coloso" -> new float[][] {{-1F, -2F, -1F, 1.444F}, {0F, -17.5F, 10.5F, 1.818F}, {0F, -20.2F, -2.8F, 1.688F}};
            case "silberling_diminuto" -> new float[][] {{0F, -8F, 0F, 0.744F}, {0F, -3.5F, 3.2F, 0.62F}, {0F, -3.9F, 0F, 0.675F}};
            case "silberling_pequeno" -> new float[][] {{0F, -6.4F, -1F, 0.8F}, {0F, -11F, 3.4F, 0.8F}, {0F, -13.6F, 0.75F, 0.6F}};
            case "silberling_ancho" -> new float[][] {{0F, -10F, 0F, 0.875F}, {0F, -11.5F, 3.7F, 1.182F}, {0F, -14.4F, -0.4F, 1F}};
            case "silberling_grande" -> new float[][] {{0F, -10F, 0F, 1.125F}, {0F, -14.5F, 6.2F, 1.455F}, {0F, -17.4F, -2.4F, 1.25F}};
            case "silberling_coloso" -> new float[][] {{0F, -12F, 0F, 1.125F}, {0F, -18.5F, 6.7F, 1.818F}, {0F, -21.4F, -2.8F, 1.375F}};
            case "steinriese_diminuto" -> new float[][] {{0F, -7.2F, -1.5F, 1.328F}, {0F, -3.5F, 4.1F, 0.62F}, {0F, -4.5F, 0F, 1.294F}};
            case "steinriese_pequeno" -> new float[][] {{0F, -7.2F, -1.5F, 1.312F}, {0F, -9F, 4.6F, 1F}, {0F, -11F, 0F, 1.188F}};
            case "steinriese_ancho" -> new float[][] {{0F, -5.2F, -1.5F, 1.312F}, {0F, -11F, 4.6F, 1.182F}, {0F, -12.5F, -0.6F, 1.188F}};
            case "steinriese_grande" -> new float[][] {{0F, -4.2F, -1.5F, 1.562F}, {0F, -14F, 8.1F, 1.455F}, {0F, -15.5F, -3.6F, 1.438F}};
            case "steinriese_coloso" -> new float[][] {{0F, -7.2F, -4.5F, 1.35F}, {0F, -16F, 7.4F, 1.8F}, {0F, -15.5F, -5F, 1.9F}};
            case "eichenriese_diminuto" -> new float[][] {{0F, -10.7F, 0F, 1.275F}, {0F, -3.5F, 4.1F, 0.62F}, {0F, -4F, 0F, 1.181F}};
            case "eichenriese_pequeno" -> new float[][] {{0F, -12.7F, 0F, 1.375F}, {0F, -8.5F, 3.6F, 0.8F}, {0F, -10.5F, 0F, 1.188F}};
            case "eichenriese_ancho" -> new float[][] {{0F, -12.7F, 0F, 1.375F}, {0F, -10.5F, 4.6F, 1.182F}, {0F, -12.5F, -1F, 1.188F}};
            case "eichenriese_grande" -> new float[][] {{0F, -5.6F, 0F, 1.375F}, {0F, -13.5F, 8.1F, 1.455F}, {0F, -13.5F, -4.2F, 1.438F}};
            case "eichenriese_coloso" -> new float[][] {{0F, -8.4F, -7.3F, 1.15F}, {0F, -9F, 7F, 1.7F}, {0F, -17F, -5F, 1.7F}};
            case "minero_diminuto" -> new float[][] {{0F, -5.7F, 0F, 1.116F}, {0F, -3.5F, 4.1F, 0.62F}, {0F, -4.8F, 0F, 1.181F}};
            case "minero_pequeno" -> new float[][] {{0F, -6.7F, 0F, 1.188F}, {0F, -9.5F, 4.1F, 0.9F}, {0F, -11.3F, 0F, 1.188F}};
            case "minero_ancho" -> new float[][] {{0F, -5.7F, 0F, 1.188F}, {0F, -11.5F, 4.6F, 1.182F}, {0F, -13.3F, -0.8F, 1.188F}};
            case "minero_grande" -> new float[][] {{0F, -3.7F, 0F, 1.312F}, {0F, -14.5F, 8.1F, 1.455F}, {0F, -13.3F, -4.8F, 1.312F}};
            case "minero_coloso" -> new float[][] {{0F, -4.7F, 0F, 1.562F}, {0F, -18.5F, 9.1F, 1.818F}, {0F, -17.3F, -5.6F, 1.562F}};
            default -> throw new IllegalArgumentException(cuerpo);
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
            .texOffs(22, 30).addBox(-4F, -2F, 3F, 8F, 2F, 1F)
            .texOffs(66, 14).addBox(-4F, -2F, -3F, 1F, 2F, 6F)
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

    static LayerDefinition lehmling_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 63).addBox(-7.5F, -13.5F, -2.5F, 15F, 2F, 5F)
            .texOffs(0, 0).addBox(-9.5F, -12F, -4F, 19F, 10F, 8F)
            .texOffs(80, 54).addBox(-8F, -2.25F, -2.5F, 16F, 2F, 5F)
            .texOffs(54, 0).addBox(-8F, -10.5F, -5F, 16F, 7F, 10F)
            .texOffs(0, 32).addBox(-10.5F, -10F, -2.5F, 21F, 6F, 5F)
            .texOffs(34, 70).addBox(-6.68F, -9.26F, -5.75F, 5F, 5F, 1F)
            .texOffs(32, 77).addBox(2.68F, -9.333F, -5.5F, 3F, 1F, 1F)
            .texOffs(40, 77).addBox(3.18F, -7F, -5.5F, 3F, 1F, 1F)
            .texOffs(48, 77).addBox(2.68F, -4.667F, -5.5F, 3F, 1F, 1F)
            .texOffs(0, 77).addBox(-9.75F, -14.5F, -1.4F, 6F, 1F, 2F)
            .texOffs(46, 70).addBox(-9.75F, -14.25F, -1.4F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(16, 77).addBox(3.75F, -14.5F, -1.4F, 6F, 1F, 2F)
            .texOffs(52, 70).addBox(8.75F, -14.25F, -1.4F, 1F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 15.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(86, 70).addBox(-4F, -2F, -2.9F, 8F, 2F, 1F)
            .texOffs(104, 70).addBox(-4F, -2F, 3.1F, 8F, 2F, 1F)
            .texOffs(108, 63).addBox(-4F, -2F, -1.9F, 1F, 2F, 5F)
            .texOffs(0, 70).addBox(3F, -2F, -1.9F, 1F, 2F, 5F)
            , PartPose.offset(0F, -13F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(52, 32).addBox(-3.5F, -1.5F, -3.5F, 7F, 4F, 7F)
            .texOffs(52, 18).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(-12.25F, -12F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(108, 32).addBox(-2F, -0.5F, -2F, 4F, 7F, 4F)
            .texOffs(0, 18).addBox(-3.5F, 2.8F, -4F, 7F, 7F, 7F)
            .texOffs(80, 63).addBox(-2.97F, 9.3F, -3F, 3F, 3F, 4F)
            .texOffs(94, 63).addBox(-0.03F, 9.3F, -3F, 3F, 3F, 4F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(16, 43).addBox(-2F, -1F, -2F, 4F, 6F, 4F)
            , PartPose.offsetAndRotation(-6F, 15.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(40, 63).addBox(-2.5F, -1F, -2.5F, 5F, 2F, 5F)
            .texOffs(48, 54).addBox(-2F, 0F, -2F, 4F, 4F, 4F)
            .texOffs(82, 43).addBox(-3F, 2.5F, -4.5F, 6F, 2F, 7F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(80, 32).addBox(-3.5F, -1.5F, -3.5F, 7F, 4F, 7F)
            .texOffs(72, 18).addBox(-2.5F, 0F, -2.5F, 5F, 7F, 5F)
            , PartPose.offsetAndRotation(12.25F, -12F, 0F, 0F, 0F, -0.12F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-2F, -0.5F, -2F, 4F, 7F, 4F)
            .texOffs(28, 18).addBox(-3F, 3.4F, -3.5F, 6F, 6F, 6F)
            .texOffs(58, 70).addBox(-2.26F, 8.9F, -2.5F, 2F, 2F, 3F)
            .texOffs(68, 70).addBox(0.26F, 8.9F, -2.5F, 2F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(32, 43).addBox(-2F, -1F, -2F, 4F, 6F, 4F)
            , PartPose.offsetAndRotation(6F, 15.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(60, 63).addBox(-2.5F, -1F, -2.5F, 5F, 2F, 5F)
            .texOffs(64, 54).addBox(-2F, 0F, -2F, 4F, 4F, 4F)
            .texOffs(0, 54).addBox(-3F, 2.5F, -4.5F, 6F, 2F, 7F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-4.18F, -6.76F, -5.85F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(26, 54).addBox(-3F, -3F, -2.5F, 6F, 4F, 5F)
            , PartPose.offset(0F, -2F, 0.6F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(48, 43).addBox(-5.5F, -1F, -5F, 9F, 1F, 8F)
            .texOffs(12, 70).addBox(-4F, -2F, -3.5F, 6F, 1F, 5F)
            .texOffs(78, 70).addBox(-2F, -4F, -2F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1F, -4.5F, 1.6F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition lehmling_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(178, 28).addBox(-7F, -16.5F, -6F, 14F, 2F, 12F)
            .texOffs(0, 0).addBox(-9F, -15F, -7.5F, 18F, 13F, 15F)
            .texOffs(124, 28).addBox(-7.5F, -2.25F, -6F, 15F, 2F, 12F)
            .texOffs(66, 0).addBox(-7.5F, -13.5F, -8.5F, 15F, 10F, 17F)
            .texOffs(190, 0).addBox(-10F, -13F, -6F, 20F, 9F, 12F)
            .texOffs(130, 0).addBox(-5.5F, -12F, -9.5F, 11F, 7F, 19F)
            .texOffs(0, 71).addBox(-6.46F, -10.82F, -10.25F, 5F, 5F, 2F)
            .texOffs(148, 71).addBox(1.96F, -12.25F, -10F, 4F, 1F, 1F)
            .texOffs(158, 71).addBox(2.46F, -9.75F, -10F, 4F, 1F, 1F)
            .texOffs(168, 71).addBox(1.96F, -7.25F, -10F, 4F, 1F, 1F)
            .texOffs(178, 71).addBox(2.46F, -4.75F, -10F, 4F, 1F, 1F)
            .texOffs(72, 71).addBox(-8.75F, -17.5F, -3.4F, 4F, 2F, 2F)
            .texOffs(56, 71).addBox(-8.75F, -17.25F, -3.4F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(84, 71).addBox(4.75F, -17.5F, -3.4F, 4F, 2F, 2F)
            .texOffs(64, 71).addBox(6.75F, -17.25F, -3.4F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(104, 71).addBox(-5F, -2F, -0.9F, 10F, 2F, 1F)
            .texOffs(126, 71).addBox(-5F, -2F, 7.1F, 10F, 2F, 1F)
            .texOffs(152, 60).addBox(-5F, -2F, 0.1F, 1F, 2F, 7F)
            .texOffs(168, 60).addBox(4F, -2F, 0.1F, 1F, 2F, 7F)
            , PartPose.offset(0F, -16F, -6F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(24, 46).addBox(-4.5F, -1.5F, -4.5F, 9F, 4F, 9F)
            .texOffs(68, 28).addBox(-3.5F, 0F, -3.5F, 7F, 8F, 7F)
            , PartPose.offsetAndRotation(-12.75F, -15F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(230, 28).addBox(-3F, -0.5F, -3F, 6F, 8F, 6F)
            .texOffs(0, 28).addBox(-4.5F, 2.6F, -5F, 9F, 9F, 9F)
            .texOffs(214, 60).addBox(-5.28F, 11.1F, -3F, 3F, 4F, 4F)
            .texOffs(228, 60).addBox(-1.5F, 11.1F, -3F, 3F, 4F, 4F)
            .texOffs(242, 60).addBox(2.28F, 11.1F, -3F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 60).addBox(-3F, -1F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(-6F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(48, 60).addBox(-3.5F, -1F, -3.5F, 7F, 2F, 7F)
            .texOffs(104, 60).addBox(-3F, 0F, -3F, 6F, 3F, 6F)
            .texOffs(138, 46).addBox(-4F, 2F, -5.5F, 8F, 2F, 9F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(60, 46).addBox(-4.5F, -1.5F, -4.5F, 9F, 4F, 9F)
            .texOffs(96, 28).addBox(-3.5F, 0F, -3.5F, 7F, 8F, 7F)
            , PartPose.offsetAndRotation(12.75F, -15F, 0F, 0F, 0F, -0.12F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 46).addBox(-3F, -0.5F, -3F, 6F, 8F, 6F)
            .texOffs(36, 28).addBox(-4F, 3.2F, -4.5F, 8F, 8F, 8F)
            .texOffs(14, 71).addBox(-4.86F, 10.7F, -3F, 3F, 3F, 4F)
            .texOffs(28, 71).addBox(-1.5F, 10.7F, -3F, 3F, 3F, 4F)
            .texOffs(42, 71).addBox(1.86F, 10.7F, -3F, 3F, 3F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(24, 60).addBox(-3F, -1F, -3F, 6F, 5F, 6F)
            , PartPose.offsetAndRotation(6F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(76, 60).addBox(-3.5F, -1F, -3.5F, 7F, 2F, 7F)
            .texOffs(128, 60).addBox(-3F, 0F, -3F, 6F, 3F, 6F)
            .texOffs(172, 46).addBox(-4F, 2F, -5.5F, 8F, 2F, 9F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-3.96F, -8.32F, -10.35F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(206, 46).addBox(-4F, -3F, -3.5F, 8F, 4F, 7F)
            , PartPose.offset(0F, -2F, 3.6F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(96, 46).addBox(-6.5F, -1F, -6F, 11F, 1F, 10F)
            .texOffs(184, 60).addBox(-5F, -2F, -4.5F, 8F, 1F, 7F)
            .texOffs(96, 71).addBox(-2F, -4F, -2F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1F, -4.5F, 4.6F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition lehmling_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 81).addBox(-11F, -20.5F, -7F, 22F, 2F, 14F)
            .texOffs(0, 0).addBox(-13F, -19F, -8.5F, 26F, 17F, 17F)
            .texOffs(136, 61).addBox(-11.5F, -2.25F, -7F, 23F, 2F, 14F)
            .texOffs(86, 0).addBox(-11.5F, -17.5F, -9.5F, 23F, 14F, 19F)
            .texOffs(0, 34).addBox(-14F, -17F, -7F, 28F, 13F, 14F)
            .texOffs(170, 0).addBox(-9.5F, -16F, -10.5F, 19F, 11F, 21F)
            .texOffs(192, 111).addBox(-8.22F, -12.9F, -11.25F, 5F, 5F, 2F)
            .texOffs(92, 123).addBox(3.72F, -16.1F, -11F, 4F, 1F, 1F)
            .texOffs(102, 123).addBox(4.22F, -13.3F, -11F, 4F, 1F, 1F)
            .texOffs(112, 123).addBox(3.72F, -10.5F, -11F, 4F, 1F, 1F)
            .texOffs(122, 123).addBox(4.22F, -7.7F, -11F, 4F, 1F, 1F)
            .texOffs(132, 123).addBox(3.72F, -4.9F, -11F, 4F, 1F, 1F)
            .texOffs(52, 123).addBox(-13.75F, -22.5F, -3.8F, 8F, 2F, 2F)
            .texOffs(218, 111).addBox(-13.75F, -22.25F, -3.8F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            .texOffs(72, 123).addBox(5.75F, -22.5F, -3.8F, 8F, 2F, 2F)
            .texOffs(226, 111).addBox(11.75F, -22.25F, -3.8F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 8.006F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 123).addBox(-6F, -3F, -1.3F, 12F, 3F, 1F)
            .texOffs(26, 123).addBox(-6F, -3F, 8.7F, 12F, 3F, 1F)
            .texOffs(0, 111).addBox(-6F, -3F, -0.3F, 1F, 3F, 9F)
            .texOffs(20, 111).addBox(5F, -3F, -0.3F, 1F, 3F, 9F)
            , PartPose.offset(0F, -20F, -7F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(72, 81).addBox(-5.5F, -1.5F, -5.5F, 11F, 5F, 11F)
            .texOffs(0, 61).addBox(-4.5F, 0F, -4.5F, 9F, 11F, 9F)
            , PartPose.offsetAndRotation(-18F, -19F, 0F, 0F, 0F, 0.12F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(128, 34).addBox(-4F, -0.5F, -4F, 8F, 13F, 8F)
            .texOffs(84, 34).addBox(-5.5F, 6.4F, -6F, 11F, 11F, 11F)
            .texOffs(78, 111).addBox(-6.62F, 16.9F, -4F, 4F, 4F, 6F)
            .texOffs(98, 111).addBox(-2F, 16.9F, -4F, 4F, 4F, 6F)
            .texOffs(118, 111).addBox(2.62F, 16.9F, -4F, 4F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, -0.096F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(72, 61).addBox(-4F, -1F, -4F, 8F, 9F, 8F)
            , PartPose.offsetAndRotation(-7.5F, 8.006F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(172, 97).addBox(-4.5F, -1F, -4.5F, 9F, 3F, 9F)
            .texOffs(160, 81).addBox(-4F, 0F, -4F, 8F, 7F, 8F)
            .texOffs(50, 97).addBox(-5F, 5F, -6.5F, 10F, 3F, 11F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(116, 81).addBox(-5.5F, -1.5F, -5.5F, 11F, 5F, 11F)
            .texOffs(36, 61).addBox(-4.5F, 0F, -4.5F, 9F, 11F, 9F)
            , PartPose.offsetAndRotation(18F, -19F, 0F, 0F, 0F, -0.12F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(160, 34).addBox(-4F, -0.5F, -4F, 8F, 13F, 8F)
            .texOffs(192, 34).addBox(-5F, 7F, -5.5F, 10F, 10F, 10F)
            .texOffs(138, 111).addBox(-6.2F, 16.5F, -3.5F, 4F, 4F, 5F)
            .texOffs(156, 111).addBox(-2F, 16.5F, -3.5F, 4F, 4F, 5F)
            .texOffs(174, 111).addBox(2.2F, 16.5F, -3.5F, 4F, 4F, 5F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, 0.096F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(104, 61).addBox(-4F, -1F, -4F, 8F, 9F, 8F)
            , PartPose.offsetAndRotation(7.5F, 8.006F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(208, 97).addBox(-4.5F, -1F, -4.5F, 9F, 3F, 9F)
            .texOffs(192, 81).addBox(-4F, 0F, -4F, 8F, 7F, 8F)
            .texOffs(92, 97).addBox(-5F, 5F, -6.5F, 10F, 3F, 11F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-5.72F, -10.4F, -11.35F));
        cabeza.addOrReplaceChild("dentro", CubeListBuilder.create()
            .texOffs(134, 97).addBox(-5F, -4F, -4.5F, 10F, 5F, 9F)
            , PartPose.offset(0F, -3F, 4.2F));
        cabeza.addOrReplaceChild("tapa", CubeListBuilder.create()
            .texOffs(0, 97).addBox(-7.5F, -1F, -7F, 13F, 2F, 12F)
            .texOffs(40, 111).addBox(-6F, -2F, -5.5F, 10F, 1F, 9F)
            .texOffs(206, 111).addBox(-2.5F, -5F, -2.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(1F, -6.5F, 5.2F, -0.08F, 0.2F, 0.13F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition silberling_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(18, 0).addBox(-3.5F, -5F, -3F, 7F, 5F, 6F)
            .texOffs(90, 0).addBox(-3F, -1.5F, -2.5F, 6F, 1F, 5F)
            .texOffs(12, 12).addBox(-2F, -3.5F, -4.2F, 4F, 4F, 1F)
            , PartPose.offset(0F, 19.922F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -7F, -1.5F, 4F, 7F, 5F)
            , PartPose.offset(0F, -5F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(96, 12).addBox(-0.5F, -1F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-4.75F, -4F, 0F, 0F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(42, 12).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(67, 17).addBox(-0.5F, 1F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.112F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(112, 0).addBox(-1.5F, -0.143F, -1.586F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 19.922F, 0F, -0.45F, 0F, 0.05F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(46, 17).addBox(-1F, -0.214F, -0.943F, 2F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, 1.714F, -0.143F, 1F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(100, 12).addBox(-0.5F, -1F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(4.75F, -4F, 0F, 0F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(50, 12).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(71, 17).addBox(-0.5F, 1F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.112F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(0, 12).addBox(-1.5F, -0.143F, -1.586F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(2.5F, 19.922F, 0F, -0.45F, 0F, -0.05F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(54, 17).addBox(-1F, -0.214F, -0.943F, 2F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, 1.714F, -0.143F, 1F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -1.5F, -4.3F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-3F, -7F, -1F, 6F, 6F, 2F)
            .texOffs(14, 17).addBox(-2F, -8F, -1F, 4F, 1F, 2F)
            .texOffs(30, 12).addBox(-2F, -1F, -1F, 4F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(26, 17).addBox(-3.5F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.5F, -5F, 1F, 0F, -0.3F, -0.28F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(22, 12).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-2F, -7F, 1F, -0.12F, 0F, -0.5F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(75, 17).addBox(-0.5F, -1.7F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, 0.1F, 0F, 0.45F));
        cuerna_der.addOrReplaceChild("cuerna_der_d1", CubeListBuilder.create()
            .texOffs(79, 17).addBox(-0.5F, -2.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0.8F, 0F, -0.5F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(36, 17).addBox(-0.5F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(2.5F, -5F, 1F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(26, 12).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(2F, -7F, 1F, -0.12F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(104, 12).addBox(-0.5F, -2.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, 0.1F, 0F, -0.45F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d1", CubeListBuilder.create()
            .texOffs(83, 17).addBox(-0.5F, -2.4F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -2.4F, 0F, 0.8F, 0F, 0.5F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(90, 12).addBox(-2F, -0.5F, 0.5F, 6F, 4F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -5F, 3.5F, 0.16F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(87, 17).addBox(-1F, 0F, 0.1F, 4F, 3F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 2.8F, 0.7F, 0.1F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-2.5F, -1F, -2.5F, 5F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, -0.5F, 0F, 0F, 0F, 0.25F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -0.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(107, 17).addBox(-2.5F, 0F, 0F, 5F, 2F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -2.7F, -0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(62, 17).addBox(-2.5F, 0F, 0F, 5F, 3F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 2.7F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(80, 0).addBox(0F, 0F, -2.5F, 0F, 2F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-2.5F, 0F, 0F, 0F, 0F, 0.4F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(85, 0).addBox(0F, 0F, -2.5F, 0F, 2F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(2.5F, 0F, 0F, 0F, 0F, -0.4F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(108, 12).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(-2.375F, -5F, 0F, 0F, 0F, -0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(91, 17).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 2.5F, 0F, -0.15F, 0F, 0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(95, 17).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, 2.5F, 0F, -0.15F, 0F, -0.1F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(112, 17).addBox(-0.5F, -0.143F, -0.5F, 1F, 1F, 1F)
            .texOffs(58, 12).addBox(-1.1F, 0.643F, -2F, 1F, 1F, 3F)
            .texOffs(66, 12).addBox(0.1F, 0.643F, -2F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 1.143F, 0.143F, -0.6F, 0F, -0.05F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(0, 17).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(2.375F, -5F, 0F, 0F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(99, 17).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 2.5F, 0F, -0.15F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(103, 17).addBox(-0.5F, 0F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0.5F, 2.5F, 0F, -0.15F, 0F, -0.1F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(116, 17).addBox(-0.5F, -0.143F, -0.5F, 1F, 1F, 1F)
            .texOffs(74, 12).addBox(-1.1F, 0.643F, -2F, 1F, 1F, 3F)
            .texOffs(82, 12).addBox(0.1F, 0.643F, -2F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 1.143F, 0.143F, -0.6F, 0F, 0.05F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(18, 18).addBox(-2F, -1.5F, -1.5F, 4F, 2F, 3F)
            .texOffs(96, 11).addBox(-1F, -4.5F, 0.5F, 2F, 4F, 2F)
            .texOffs(0, 18).addBox(-2.5F, -2.5F, -2F, 5F, 1F, 4F)
            .texOffs(46, 18).addBox(-2F, -4F, -3F, 4F, 4F, 1F)
            .texOffs(104, 11).addBox(-1F, -15F, -0.25F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 10F, 0F, 0.05F, 0F, 0F));
        torso.addOrReplaceChild("costillar", CubeListBuilder.create()
            .texOffs(56, 0).addBox(-0.5F, -2F, 0F, 1F, 9F, 1F)
            .texOffs(10, 0).addBox(-4F, -2F, -4.25F, 8F, 5F, 5F, new CubeDeformation(0.03F))
            .texOffs(90, 0).addBox(-3F, 3F, -4F, 6F, 3F, 4F)
            .texOffs(32, 18).addBox(-2F, 6F, -3.5F, 4F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, -10F, 2F, 0.16F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2F, -3.1F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(50, 23).addBox(-5F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -12.5F, 0.5F, 0F, 0F, 0.22F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(64, 23).addBox(0F, -0.5F, -1F, 5F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, -12.5F, 0.5F, 0F, 0F, -0.22F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-1.5F, -6F, -1.5F, 3F, 5F, 4F)
            .texOffs(56, 18).addBox(-1F, -2F, -1F, 2F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -14F, 0.5F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(20, 11).addBox(-2.5F, -6F, -0.5F, 5F, 5F, 2F)
            .texOffs(78, 23).addBox(-1.5F, -7F, -0.25F, 3F, 1F, 2F)
            .texOffs(16, 23).addBox(-1.5F, -1F, -0.25F, 3F, 2F, 2F)
            .texOffs(108, 23).addBox(-0.5F, 1F, 0F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -2.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(88, 23).addBox(-4F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-1.5F, -4.5F, 0.5F, 0F, -0.3F, -0.28F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(98, 23).addBox(0F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(1.5F, -4.5F, 0.5F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(112, 11).addBox(-0.5F, -4F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(1.25F, -6F, 0.5F, -0.15F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(26, 23).addBox(-0.5F, -3F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -2.5F, 0F, 0.95F, 0F, -0.3F));
        PartDefinition cuerna_izq_b = cuerna_izq.addOrReplaceChild("cuerna_izq_b", CubeListBuilder.create()
            .texOffs(116, 11).addBox(-0.45F, -5F, -0.45F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(0F, -3.5F, 0F, 0.1F, 0F, -0.4F));
        cuerna_izq_b.addOrReplaceChild("cuerna_izq_b_d0", CubeListBuilder.create()
            .texOffs(30, 23).addBox(-0.5F, -2.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.1F, -0.5F, 0.1F, 0F, 0F, 0.9F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(120, 18).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.25F, -6F, 0.5F, -0.1F, 0F, -0.65F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(124, 18).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-0.05F, -2.5F, -0.05F, 0.3F, 0F, 0.75F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(34, 11).addBox(-3F, -0.5F, 0.3F, 9F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -12F, 3F, 0.2F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(59, 11).addBox(-1F, 0F, 0.3F, 7F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 4F, 0.4F, 0.12F, 0F, 0F));
        capa.addOrReplaceChild("capa_d0", CubeListBuilder.create()
            .texOffs(0, 11).addBox(-2.5F, -1F, -2.5F, 5F, 2F, 5F)
            , PartPose.offsetAndRotation(4F, -1F, -2F, 0F, 0F, 0.3F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -1.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(114, 18).addBox(-3F, 0F, 0F, 6F, 5F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -2F, -0.42F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(66, 11).addBox(-3F, 0F, 0F, 6F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 2F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, 0F, -2.5F, 0F, 6F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-2.5F, 0F, 0F, 0F, 0F, 0.42F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(5, 0).addBox(0F, 0F, -2.5F, 0F, 6F, 5F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(2.5F, 0F, 0F, 0F, 0F, -0.42F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-5F, -12.5F, 0.5F, 0F, 0F, 0.16F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(72, 11).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(66, 18).addBox(-1F, 2F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.35F, 0F, -0.12F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1F, 1F, 1F, -0.35F, 0F, -0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(34, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.75F, 4.5F, -0.5F, -0.15F, 0F, -0.22F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(4, 23).addBox(-0.5F, 0F, 0F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4.5F, -0.5F, -0.15F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(38, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.75F, 4.5F, -0.5F, -0.15F, 0F, 0.22F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(36, 0).addBox(-1.25F, -0.5F, -1.75F, 2F, 7F, 3F)
            , PartPose.offsetAndRotation(-1.75F, 10F, 0F, -0.45F, 0F, 0.06F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(43, 11).addBox(-1.25F, -0.75F, -0.75F, 2F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, -0.5F, 1F, 0F, 0F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(120, 11).addBox(-0.75F, -0.5F, -0.5F, 1F, 5F, 1F)
            .texOffs(74, 18).addBox(-0.15F, 3.65F, -2F, 1F, 2F, 3F)
            .texOffs(82, 18).addBox(-1.35F, 3.65F, -2F, 1F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4F, 0.5F, -0.6F, 0F, -0.06F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(82, 0).addBox(-1F, -1F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(5F, -12.5F, 0.5F, 0F, 0F, -0.16F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(84, 11).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(90, 18).addBox(-1F, 2F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.35F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(8, 23).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1F, 1F, 1F, -0.35F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(42, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-0.75F, 4.5F, -0.5F, -0.15F, 0F, 0.22F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(12, 23).addBox(-0.5F, 0F, 0F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4.5F, -0.5F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(46, 23).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.75F, 4.5F, -0.5F, -0.15F, 0F, -0.22F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(46, 0).addBox(-0.75F, -0.5F, -1.75F, 2F, 7F, 3F)
            , PartPose.offsetAndRotation(1.75F, 10F, 0F, -0.45F, 0F, -0.06F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(51, 11).addBox(-0.75F, -0.75F, -0.75F, 2F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6F, -0.5F, 1F, 0F, 0F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(124, 11).addBox(-0.25F, -0.5F, -0.5F, 1F, 5F, 1F)
            .texOffs(98, 18).addBox(-0.85F, 3.65F, -2F, 1F, 2F, 3F)
            .texOffs(106, 18).addBox(0.35F, 3.65F, -2F, 1F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4F, 0.5F, -0.6F, 0F, 0.06F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.5F, -13F, -3.5F, 17F, 6F, 7F)
            .texOffs(0, 13).addBox(-7F, -7F, -3F, 14F, 4F, 6F)
            .texOffs(94, 13).addBox(-5.5F, -3F, -2.5F, 11F, 3F, 5F)
            .texOffs(88, 23).addBox(-6F, -1.5F, -3F, 12F, 1F, 6F)
            .texOffs(24, 31).addBox(-2.5F, -5F, -4.7F, 5F, 5F, 1F)
            .texOffs(44, 38).addBox(-1F, -15F, -1F, 2F, 2F, 2F)
            , PartPose.offset(0F, 14.499F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(48, 0).addBox(-2F, -9F, -1.5F, 4F, 7F, 5F)
            , PartPose.offset(0F, -13F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-1.5F, -1F, -1.5F, 3F, 8F, 3F)
            , PartPose.offsetAndRotation(-11.25F, -12F, 0F, 0F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(0, 31).addBox(-1.5F, 3F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.112F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(48, 23).addBox(-1.5F, -0.321F, -2.193F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(-4.5F, 14.499F, 0F, -0.45F, 0F, 0.05F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(36, 31).addBox(-1.5F, -0.482F, -1.371F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.857F, -0.321F, 1F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(78, 0).addBox(-1.5F, -1F, -1.5F, 3F, 8F, 3F)
            , PartPose.offsetAndRotation(11.25F, -12F, 0F, 0F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(16, 23).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(12, 31).addBox(-1.5F, 3F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.112F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(62, 23).addBox(-1.5F, -0.321F, -2.193F, 3F, 4F, 4F)
            , PartPose.offsetAndRotation(4.5F, 14.499F, 0F, -0.45F, 0F, -0.05F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(48, 31).addBox(-1.5F, -0.482F, -1.371F, 3F, 3F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.857F, -0.321F, 1F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2.5F, -4.8F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(32, 23).addBox(-3F, -7F, -1F, 6F, 6F, 2F)
            .texOffs(26, 43).addBox(-2F, -8F, -1F, 4F, 1F, 2F)
            .texOffs(20, 38).addBox(-2F, -1F, -1F, 4F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, -2F, -2.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(38, 43).addBox(-3.5F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(-2.5F, -7F, 1F, 0F, -0.3F, -0.28F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(100, 31).addBox(-0.5F, -5F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(-2F, -9F, 1F, -0.12F, 0F, -0.5F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(58, 43).addBox(-0.5F, -2.3F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -4.5F, 0F, 0.1F, 0F, 0.45F));
        cuerna_der.addOrReplaceChild("cuerna_der_d1", CubeListBuilder.create()
            .texOffs(52, 38).addBox(-0.5F, -3F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -3F, 0F, 0.8F, 0F, -0.5F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(48, 43).addBox(-0.5F, -1F, -0.5F, 4F, 2F, 1F)
            , PartPose.offsetAndRotation(2.5F, -7F, 1F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(104, 31).addBox(-0.5F, -5F, -0.5F, 1F, 5F, 1F)
            , PartPose.offsetAndRotation(2F, -9F, 1F, -0.12F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(8, 38).addBox(-0.5F, -3.5F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, -4.5F, 0F, 0.1F, 0F, -0.45F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d1", CubeListBuilder.create()
            .texOffs(56, 38).addBox(-0.5F, -3F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -3F, 0F, 0.8F, 0F, 0.5F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(40, 13).addBox(-6F, -0.5F, 0.5F, 14F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -13F, 4F, 0.16F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(76, 23).addBox(-5F, 0F, 0.1F, 12F, 8F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 7F, 0.7F, 0.1F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(66, 13).addBox(-3.5F, -1F, -3.5F, 7F, 2F, 7F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -0.5F, 0F, 0F, 0F, 0.25F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -0.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(32, 38).addBox(-6F, 0F, 0F, 12F, 4F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -3.2F, -0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(108, 31).addBox(-6F, 0F, 0F, 12F, 5F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 3.2F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(54, 13).addBox(0F, 0F, -3F, 0F, 4F, 6F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-6F, 0F, 0F, 0F, 0F, 0.4F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(60, 13).addBox(0F, 0F, -3F, 0F, 4F, 6F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(6F, 0F, 0F, 0F, 0F, -0.4F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(84, 38).addBox(-5.5F, -0.5F, -1F, 11F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-5.625F, -13F, 0F, 0F, 0F, -0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(12, 38).addBox(-0.5F, -4F, -0.2F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-1.6F, 1F, 2F, -0.35F, 0F, -0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(60, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-1.44F, 6.5F, 0F, -0.15F, 0F, 0.288F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(64, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(68, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1.44F, 6.5F, 0F, -0.15F, 0F, -0.288F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(120, 31).addBox(-1F, -0.321F, -1F, 2F, 3F, 2F)
            .texOffs(60, 31).addBox(-1.1F, 2.071F, -2.5F, 1F, 2F, 4F)
            .texOffs(70, 31).addBox(0.1F, 2.071F, -2.5F, 1F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 2.571F, 0.321F, -0.6F, 0F, -0.05F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-5.5F, -0.5F, -1F, 11F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(5.625F, -13F, 0F, 0F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(16, 38).addBox(-0.5F, -4F, -0.2F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.6F, 1F, 2F, -0.35F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(72, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-1.44F, 6.5F, 0F, -0.15F, 0F, 0.288F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(76, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(80, 38).addBox(-0.5F, 0F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1.44F, 6.5F, 0F, -0.15F, 0F, -0.288F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(0, 38).addBox(-1F, -0.321F, -1F, 2F, 3F, 2F)
            .texOffs(80, 31).addBox(-1.1F, 2.071F, -2.5F, 1F, 2F, 4F)
            .texOffs(90, 31).addBox(0.1F, 2.071F, -2.5F, 1F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 2.571F, 0.321F, -0.6F, 0F, 0.05F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8F, -16F, -6F, 16F, 7F, 12F)
            .texOffs(56, 0).addBox(-6.5F, -9F, -5.5F, 13F, 5F, 11F)
            .texOffs(0, 19).addBox(-5.5F, -4F, -5F, 11F, 4F, 10F)
            .texOffs(68, 19).addBox(-6F, -1.5F, -5.5F, 12F, 2F, 11F)
            .texOffs(32, 55).addBox(-2.5F, -5F, -7.2F, 5F, 5F, 2F)
            .texOffs(28, 68).addBox(-1.5F, -18F, -1.5F, 3F, 2F, 3F)
            , PartPose.offset(0F, 15.346F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 19).addBox(-3F, -9F, -2.5F, 6F, 7F, 7F)
            , PartPose.offset(0F, -16F, -6F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 33).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(-11.25F, -15F, 0F, 0F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(104, 33).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(76, 46).addBox(-2F, 3.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, -0.112F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(20, 46).addBox(-2F, -0.286F, -2.671F, 4F, 4F, 5F)
            , PartPose.offsetAndRotation(-6F, 15.346F, 0F, -0.45F, 0F, 0.05F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(0, 55).addBox(-2F, -0.429F, -1.886F, 4F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.429F, -0.286F, 1F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(16, 33).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            , PartPose.offsetAndRotation(11.25F, -15F, 0F, 0F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 46).addBox(-2.5F, -0.5F, -2.5F, 5F, 4F, 5F)
            .texOffs(92, 46).addBox(-2F, 3.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, 0.112F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(38, 46).addBox(-2F, -0.286F, -2.671F, 4F, 4F, 5F)
            , PartPose.offsetAndRotation(6F, 15.346F, 0F, -0.45F, 0F, -0.05F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(16, 55).addBox(-2F, -0.429F, -1.886F, 4F, 3F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 3.429F, -0.286F, 1F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2.5F, -7.3F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(56, 46).addBox(-4F, -7F, -1F, 8F, 6F, 2F)
            .texOffs(0, 73).addBox(-3F, -8F, -1F, 6F, 1F, 2F)
            .texOffs(59, 68).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, -2F, -3.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(75, 68).addBox(-4F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(-3.5F, -7F, 1F, 0F, -0.3F, -0.28F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(108, 46).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-3F, -9F, 1F, -0.12F, 0F, -0.5F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(51, 68).addBox(-1F, -2.9F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, -5.5F, 0F, 0.1F, 0F, 0.45F));
        cuerna_der.addOrReplaceChild("cuerna_der_d1", CubeListBuilder.create()
            .texOffs(12, 62).addBox(-1F, -3.6F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, -3.6F, 0F, 0.8F, 0F, -0.5F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(89, 68).addBox(-1F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(3.5F, -7F, 1F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(116, 46).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(3F, -9F, 1F, -0.12F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(102, 55).addBox(-1F, -4.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -5.5F, 0F, 0.1F, 0F, -0.45F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d1", CubeListBuilder.create()
            .texOffs(20, 62).addBox(-1F, -3.6F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, -3.6F, 0F, 0.8F, 0F, 0.5F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(32, 33).addBox(-5.5F, -0.5F, 0.5F, 13F, 12F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -16F, 6.5F, 0.16F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(77, 33).addBox(-4.5F, 0F, 0.1F, 11F, 10F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 8.4F, 0.7F, 0.1F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(45, 33).addBox(-4F, -1F, -4F, 8F, 2F, 8F)
            , PartPose.offsetAndRotation(0F, -0.5F, 0F, 0F, 0F, 0.25F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -0.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(103, 68).addBox(-5.5F, 0F, 0F, 11F, 4F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -5.7F, -0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(40, 68).addBox(-5.5F, 0F, 0F, 11F, 5F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 5.7F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(104, 0).addBox(0F, 0F, -5.5F, 0F, 4F, 11F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-5.5F, 0F, 0F, 0F, 0F, 0.4F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(115, 0).addBox(0F, 0F, -5.5F, 0F, 4F, 11F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(5.5F, 0F, 0F, 0F, 0F, -0.4F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(76, 62).addBox(-5.5F, -1F, -1.5F, 11F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-5.625F, -15.5F, 0F, 0F, 0F, -0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(88, 33).addBox(-1F, -7F, -0.7F, 2F, 8F, 2F)
            , PartPose.offsetAndRotation(-2F, 1F, 2.5F, -0.35F, 0F, -0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(28, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-1.8F, 7.5F, 0F, -0.15F, 0F, 0.18F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(36, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(44, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(1.8F, 7.5F, 0F, -0.15F, 0F, -0.18F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(110, 55).addBox(-1.5F, -0.286F, -1.5F, 3F, 3F, 3F)
            .texOffs(46, 55).addBox(-2.1F, 1.786F, -3F, 2F, 2F, 5F)
            .texOffs(60, 55).addBox(0.1F, 1.786F, -3F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 2.286F, 0.286F, -0.6F, 0F, -0.05F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(0, 68).addBox(-5.5F, -1F, -1.5F, 11F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(5.625F, -15.5F, 0F, 0F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(96, 33).addBox(-1F, -7F, -0.7F, 2F, 8F, 2F)
            , PartPose.offsetAndRotation(2F, 1F, 2.5F, -0.35F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(52, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-1.8F, 7.5F, 0F, -0.15F, 0F, 0.18F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(60, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 7.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(68, 62).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(1.8F, 7.5F, 0F, -0.15F, 0F, -0.18F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(0, 62).addBox(-1.5F, -0.286F, -1.5F, 3F, 3F, 3F)
            .texOffs(74, 55).addBox(-2.1F, 1.786F, -3F, 2F, 2F, 5F)
            .texOffs(88, 55).addBox(0.1F, 1.786F, -3F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 2.286F, 0.286F, -0.6F, 0F, 0.05F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition silberling_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10F, -20F, -6.5F, 20F, 9F, 13F)
            .texOffs(0, 22).addBox(-8.5F, -11F, -6F, 17F, 6F, 12F)
            .texOffs(0, 40).addBox(-6.5F, -5F, -5.5F, 13F, 5F, 11F)
            .texOffs(64, 40).addBox(-7F, -1.5F, -6F, 14F, 2F, 12F)
            .texOffs(30, 92).addBox(-2.5F, -5F, -7.7F, 5F, 5F, 2F)
            .texOffs(76, 101).addBox(-1.5F, -22F, -1.5F, 3F, 2F, 3F)
            , PartPose.offset(0F, 7.283F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(58, 22).addBox(-3F, -11F, -3.5F, 6F, 9F, 9F)
            , PartPose.offset(0F, -20F, -7F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(88, 22).addBox(-2.5F, -1F, -2.5F, 5F, 12F, 5F)
            , PartPose.offsetAndRotation(-14F, -19F, 0F, 0F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(80, 56).addBox(-3F, -0.5F, -3F, 6F, 6F, 6F)
            .texOffs(14, 70).addBox(-2.5F, 6F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, -0.112F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-2.5F, -0.571F, -3.343F, 5F, 8F, 6F)
            , PartPose.offsetAndRotation(-6F, 7.283F, 0F, -0.45F, 0F, 0.05F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(34, 70).addBox(-2.5F, -0.857F, -2.271F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6.857F, -0.571F, 1F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(108, 22).addBox(-2.5F, -1F, -2.5F, 5F, 12F, 5F)
            , PartPose.offsetAndRotation(14F, -19F, 0F, 0F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(104, 56).addBox(-3F, -0.5F, -3F, 6F, 6F, 6F)
            .texOffs(54, 70).addBox(-2.5F, 6F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, 0.112F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(22, 56).addBox(-2.5F, -0.571F, -3.343F, 5F, 8F, 6F)
            , PartPose.offsetAndRotation(6F, 7.283F, 0F, -0.45F, 0F, -0.05F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(74, 70).addBox(-2.5F, -0.857F, -2.271F, 5F, 6F, 5F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6.857F, -0.571F, 1F, 0F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2.5F, -7.8F));
        cabeza.addOrReplaceChild("mascara", CubeListBuilder.create()
            .texOffs(0, 82).addBox(-4F, -9F, -1F, 8F, 8F, 2F)
            .texOffs(14, 107).addBox(-3F, -10F, -1F, 6F, 1F, 2F)
            .texOffs(88, 101).addBox(-3F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, -2F, -4.5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(104, 101).addBox(-4F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(-3.5F, -9F, 1F, 0F, -0.3F, -0.28F));
        PartDefinition cuerna_der = cabeza.addOrReplaceChild("cuerna_der", CubeListBuilder.create()
            .texOffs(94, 70).addBox(-1F, -9F, -1F, 2F, 9F, 2F)
            , PartPose.offsetAndRotation(-3F, -11F, 1F, -0.12F, 0F, -0.5F));
        cuerna_der.addOrReplaceChild("cuerna_der_d0", CubeListBuilder.create()
            .texOffs(58, 92).addBox(-1F, -4.7F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -8.5F, 0F, 0.1F, 0F, 0.45F));
        cuerna_der.addOrReplaceChild("cuerna_der_d1", CubeListBuilder.create()
            .texOffs(66, 92).addBox(-1F, -5.4F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -5.4F, 0F, 0.8F, 0F, -0.5F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(0, 107).addBox(-1F, -1F, -1F, 5F, 2F, 2F)
            , PartPose.offsetAndRotation(3.5F, -9F, 1F, 0F, 0.3F, 0.28F));
        PartDefinition cuerna_izq = cabeza.addOrReplaceChild("cuerna_izq", CubeListBuilder.create()
            .texOffs(102, 70).addBox(-1F, -9F, -1F, 2F, 9F, 2F)
            , PartPose.offsetAndRotation(3F, -11F, 1F, -0.12F, 0F, 0.5F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d0", CubeListBuilder.create()
            .texOffs(20, 82).addBox(-1F, -7.5F, -1F, 2F, 8F, 2F)
            , PartPose.offsetAndRotation(0F, -8.5F, 0F, 0.1F, 0F, -0.45F));
        cuerna_izq.addOrReplaceChild("cuerna_izq_d1", CubeListBuilder.create()
            .texOffs(74, 92).addBox(-1F, -5.4F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -5.4F, 0F, 0.8F, 0F, 0.5F));
        PartDefinition capa = torso.addOrReplaceChild("capa", CubeListBuilder.create()
            .texOffs(48, 40).addBox(-7F, -0.5F, 0.5F, 16F, 15F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -20F, 7F, 0.16F, 0F, 0F));
        capa.addOrReplaceChild("capa2", CubeListBuilder.create()
            .texOffs(0, 70).addBox(-6F, 0F, 0.1F, 14F, 12F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 10.5F, 0.7F, 0.1F, 0F, 0F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(44, 56).addBox(-4.5F, -1.5F, -4.5F, 9F, 3F, 9F)
            , PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.25F));
        PartDefinition faldon = torso.addOrReplaceChild("faldon", CubeListBuilder.create()
            , PartPose.offset(0F, -0.5F, 0F));
        faldon.addOrReplaceChild("faldon_d0", CubeListBuilder.create()
            .texOffs(44, 92).addBox(-7F, 0F, 0F, 14F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, -6.2F, -0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d1", CubeListBuilder.create()
            .texOffs(16, 92).addBox(-7F, 0F, 0F, 14F, 8F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, 0F, 6.2F, 0.4F, 0F, 0F));
        faldon.addOrReplaceChild("faldon_d2", CubeListBuilder.create()
            .texOffs(66, 0).addBox(0F, 0F, -6F, 0F, 7F, 12F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(-7F, 0F, 0F, 0F, 0F, 0.4F));
        faldon.addOrReplaceChild("faldon_d3", CubeListBuilder.create()
            .texOffs(78, 0).addBox(0F, 0F, -6F, 0F, 7F, 12F, Set.of(Direction.WEST))
            , PartPose.offsetAndRotation(7F, 0F, 0F, 0F, 0F, -0.4F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(8, 101).addBox(-7F, -1F, -1.5F, 14F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-7F, -19.5F, 0F, 0F, 0F, -0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(28, 82).addBox(-1F, -7F, -0.7F, 2F, 8F, 2F)
            , PartPose.offsetAndRotation(-2.4F, 1F, 3F, -0.35F, 0F, -0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(82, 92).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-2.16F, 12.5F, 0F, -0.15F, 0F, 0.216F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(90, 92).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 12.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d3", CubeListBuilder.create()
            .texOffs(98, 92).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(2.16F, 12.5F, 0F, -0.15F, 0F, -0.216F));
        espinilla_der.addOrReplaceChild("cana_der", CubeListBuilder.create()
            .texOffs(44, 82).addBox(-2F, -0.571F, -2F, 4F, 5F, 4F)
            .texOffs(60, 82).addBox(-2.1F, 4.071F, -3.5F, 2F, 3F, 6F)
            .texOffs(76, 82).addBox(0.1F, 4.071F, -3.5F, 2F, 3F, 6F)
            , PartPose.offsetAndRotation(0F, 4.571F, 0.571F, -0.6F, 0F, -0.05F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(42, 101).addBox(-7F, -1F, -1.5F, 14F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(7F, -19.5F, 0F, 0F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(36, 82).addBox(-1F, -7F, -0.7F, 2F, 8F, 2F)
            , PartPose.offsetAndRotation(2.4F, 1F, 3F, -0.35F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(106, 92).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-2.16F, 12.5F, 0F, -0.15F, 0F, 0.216F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(114, 92).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 12.5F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d3", CubeListBuilder.create()
            .texOffs(0, 101).addBox(-1F, 0F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(2.16F, 12.5F, 0F, -0.15F, 0F, -0.216F));
        espinilla_izq.addOrReplaceChild("cana_izq", CubeListBuilder.create()
            .texOffs(92, 82).addBox(-2F, -0.571F, -2F, 4F, 5F, 4F)
            .texOffs(108, 82).addBox(-2.1F, 4.071F, -3.5F, 2F, 3F, 6F)
            .texOffs(0, 92).addBox(0.1F, 4.071F, -3.5F, 2F, 3F, 6F)
            , PartPose.offsetAndRotation(0F, 4.571F, 0.571F, -0.6F, 0F, 0.05F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(70, 14).addBox(-2.5F, -4.5F, -2F, 5F, 4F, 4F)
            .texOffs(82, 0).addBox(-4.5F, -4F, -3.5F, 9F, 4F, 7F)
            .texOffs(12, 23).addBox(-2F, -4F, -4.1F, 4F, 4F, 1F)
            , PartPose.offset(0F, 20.002F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5F, -6F, -5.5F, 10F, 5F, 9F)
            .texOffs(0, 14).addBox(-4F, -1.5F, -4F, 8F, 2F, 7F)
            , PartPose.offset(0F, -5F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(104, 14).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-5.75F, -4F, 0F, 0F, 0F, 0.05F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(62, 23).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(88, 14).addBox(-2F, 0.5F, -2.5F, 4F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.04F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(116, 14).addBox(-1.5F, 0F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 20.002F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(22, 23).addBox(-1.5F, 0.25F, -1.5F, 3F, 1F, 3F)
            .texOffs(30, 14).addBox(-2F, 0F, -4F, 4F, 2F, 6F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(46, 23).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(5.75F, -4F, 0F, 0F, 0F, -0.05F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(66, 23).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(54, 23).addBox(-1F, 0.5F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.04F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-1.5F, 0F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(2.5F, 20.002F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(34, 23).addBox(-1.5F, 0.25F, -1.5F, 3F, 1F, 3F)
            .texOffs(50, 14).addBox(-2F, 0F, -4F, 4F, 2F, 6F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2F, -4.2F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(38, 0).addBox(-6F, -1F, -5F, 12F, 2F, 10F)
            , PartPose.offsetAndRotation(0F, -6.5F, -1.5F, 0.1F, 0F, 0.05F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(70, 23).addBox(-0.5F, -0.5F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(7.75F, -9.5F, -1F, 0.3F, 0.5F, -0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3F, -10.5F, -2.5F, 6F, 10F, 5F)
            .texOffs(0, 15).addBox(-4F, -3F, -3.5F, 9F, 3F, 7F)
            .texOffs(22, 0).addBox(-5.4F, -8F, -4F, 10F, 4F, 8F)
            .texOffs(92, 15).addBox(-3.7F, -11F, -3.2F, 8F, 2F, 7F)
            .texOffs(64, 34).addBox(-2.4F, -8F, -4.6F, 4F, 4F, 1F)
            , PartPose.offset(0F, 13.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(58, 0).addBox(-4F, -6F, -4.5F, 8F, 5F, 7F)
            .texOffs(100, 25).addBox(-3F, -1.5F, -3F, 6F, 2F, 5F)
            , PartPose.offset(0F, -11F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(84, 25).addBox(-2F, -1F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(-6.25F, -10F, 0F, 0F, 0F, 0.05F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(90, 34).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(24, 25).addBox(-2.5F, 0.5F, -3F, 5F, 4F, 5F)
            .texOffs(0, 25).addBox(-3F, 3.5F, -3.5F, 6F, 3F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, -0.04F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(48, 34).addBox(-1F, 0F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 13.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(98, 34).addBox(-0.5F, -1.25F, -0.5F, 1F, 2F, 1F)
            .texOffs(0, 34).addBox(-1.5F, 0.25F, -1.5F, 3F, 4F, 3F)
            .texOffs(44, 25).addBox(-2F, 3.5F, -4F, 4F, 2F, 6F)
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(12, 34).addBox(-1.5F, -1F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(6.25F, -10F, 0F, 0F, 0F, -0.05F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(94, 34).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            .texOffs(24, 34).addBox(-1.5F, 0.5F, -1.5F, 3F, 4F, 3F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, 0.04F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(56, 34).addBox(-1F, 0F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(2.5F, 13.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(102, 34).addBox(-0.5F, -1.25F, -0.5F, 1F, 2F, 1F)
            .texOffs(36, 34).addBox(-1.5F, 0.25F, -1.5F, 3F, 4F, 3F)
            .texOffs(64, 25).addBox(-2F, 3.5F, -4F, 4F, 2F, 6F)
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.4F, -6F, -4.7F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-5F, -1F, -4F, 10F, 2F, 8F)
            , PartPose.offsetAndRotation(0F, -6.5F, -1.5F, 0.1F, 0F, 0.05F));
        torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(32, 15).addBox(-8F, -2F, -4.5F, 8F, 2F, 8F)
            , PartPose.offsetAndRotation(-3F, -11F, 0F, 0.04F, 0.05F, 0.196F));
        torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(64, 15).addBox(0F, -2F, -4.5F, 6F, 2F, 8F)
            , PartPose.offsetAndRotation(3F, -11F, 0F, -0.04F, -0.05F, -0.238F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(74, 34).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(8.25F, -16F, -1F, 0.3F, 0.5F, -0F));
        torso.addOrReplaceChild("guijarro_1", CubeListBuilder.create()
            .texOffs(82, 34).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-7.25F, -18F, 2F, 0.5F, 0.5F, -0.2F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(24, 31).addBox(-9.5F, -4F, -3.5F, 19F, 4F, 7F)
            .texOffs(76, 0).addBox(-9.25F, -13.5F, -4.5F, 4F, 6F, 9F)
            .texOffs(96, 17).addBox(-9.105F, -7.5F, -4F, 4F, 4F, 8F)
            .texOffs(102, 0).addBox(5.25F, -13.5F, -4.5F, 4F, 6F, 9F)
            .texOffs(0, 31).addBox(5.105F, -7.5F, -4F, 4F, 4F, 8F)
            .texOffs(0, 0).addBox(-7.5F, -13F, -1.8F, 15F, 11F, 6F)
            .texOffs(42, 0).addBox(-6F, -14.5F, -2.5F, 12F, 11F, 5F)
            .texOffs(0, 74).addBox(-3F, -11.5F, -4.5F, 5F, 5F, 3F)
            .texOffs(24, 82).addBox(-6F, -14.5F, -3.75F, 8F, 2F, 3F)
            .texOffs(20, 43).addBox(3F, -14.5F, -4F, 3F, 8F, 3F, new CubeDeformation(0.03F))
            .texOffs(0, 82).addBox(-3F, -5.5F, -4F, 9F, 2F, 3F, new CubeDeformation(0.03F))
            .texOffs(32, 43).addBox(-6F, -11.5F, -3.75F, 2F, 8F, 3F, new CubeDeformation(0.03F))
            .texOffs(78, 64).addBox(-8F, -14.5F, -0.9F, 16F, 3F, 5F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, 15.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(76, 31).addBox(-4F, -4F, -4.5F, 8F, 4F, 7F)
            .texOffs(48, 74).addBox(-3F, -0.5F, -3F, 6F, 2F, 5F)
            , PartPose.offset(0F, -13F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(32, 17).addBox(-3.5F, -1F, -3.5F, 7F, 6F, 7F)
            , PartPose.offsetAndRotation(-12.25F, -12F, 0F, 0F, 0F, 0.05F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(70, 74).addBox(-2F, -1.5F, -2F, 4F, 3F, 4F)
            .texOffs(0, 17).addBox(-4F, 0.5F, -4.5F, 8F, 6F, 8F)
            .texOffs(60, 17).addBox(-4.5F, 5.5F, -5F, 9F, 3F, 9F)
            .texOffs(86, 74).addBox(-3.94F, 8.2F, -3.6F, 2F, 3F, 3F)
            .texOffs(96, 74).addBox(-1F, 8.2F, -3.6F, 2F, 3F, 3F)
            .texOffs(106, 74).addBox(1.94F, 8.2F, -3.6F, 2F, 3F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.04F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(16, 74).addBox(-2F, 0F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(-6F, 15.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(70, 82).addBox(-1F, -1.25F, -1F, 2F, 2F, 2F)
            .texOffs(30, 64).addBox(-3F, 0.25F, -3F, 6F, 4F, 6F)
            .texOffs(78, 54).addBox(-3.5F, 2.5F, -5F, 7F, 2F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(106, 31).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(12.25F, -12F, 0F, 0F, 0F, -0.05F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(46, 82).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F)
            .texOffs(0, 43).addBox(-2.5F, 0.5F, -2.5F, 5F, 6F, 5F)
            .texOffs(54, 82).addBox(-2.05F, 6F, -2.5F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            .texOffs(62, 82).addBox(0.05F, 6F, -2.5F, 2F, 3F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.04F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(32, 74).addBox(-2F, 0F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(6F, 15.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(78, 82).addBox(-1F, -1.25F, -1F, 2F, 2F, 2F)
            .texOffs(54, 64).addBox(-3F, 0.25F, -3F, 6F, 4F, 6F)
            .texOffs(0, 64).addBox(-3.5F, 2.5F, -5F, 7F, 2F, 8F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.5F, -9F, -4.6F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(42, 54).addBox(-5F, -1F, -4F, 10F, 2F, 8F)
            , PartPose.offsetAndRotation(0F, -4.5F, -1.5F, 0.1F, 0F, 0.05F));
        torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(42, 43).addBox(-17F, -2F, -4.5F, 17F, 2F, 8F)
            , PartPose.offsetAndRotation(-3F, -13F, 0F, 0.04F, 0.05F, 0.28F));
        torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(0, 54).addBox(0F, -2F, -4.5F, 13F, 2F, 8F)
            , PartPose.offsetAndRotation(3F, -13F, 0F, -0.04F, -0.05F, -0.34F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(86, 82).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(14.25F, -19F, -1F, 0.3F, 0.5F, -0F));
        torso.addOrReplaceChild("guijarro_1", CubeListBuilder.create()
            .texOffs(94, 82).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-13.25F, -21F, 2F, 0.5F, 0.5F, -0.2F));
        torso.addOrReplaceChild("guijarro_2", CubeListBuilder.create()
            .texOffs(102, 82).addBox(-0.5F, -0.5F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(16.25F, -15.5F, 3F, 0.7F, 0.5F, -0.4F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition steinriese_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(128, 0).addBox(-9F, -5F, -7F, 18F, 5F, 14F)
            .texOffs(48, 0).addBox(-9F, -16.5F, -8F, 4F, 8F, 16F)
            .texOffs(192, 0).addBox(-8.86F, -8.5F, -7.5F, 4F, 4F, 15F)
            .texOffs(88, 0).addBox(5F, -16.5F, -8F, 4F, 8F, 16F)
            .texOffs(0, 24).addBox(4.86F, -8.5F, -7.5F, 4F, 4F, 15F)
            .texOffs(0, 0).addBox(-7F, -16F, -2.75F, 14F, 14F, 10F)
            .texOffs(0, 43).addBox(-6F, -15.5F, -6F, 12F, 11F, 5F)
            .texOffs(54, 71).addBox(-3F, -12.5F, -8F, 5F, 5F, 3F)
            .texOffs(204, 71).addBox(-6F, -15.5F, -7.25F, 8F, 2F, 3F)
            .texOffs(184, 59).addBox(3F, -15.5F, -7.5F, 3F, 8F, 3F, new CubeDeformation(0.03F))
            .texOffs(180, 71).addBox(-3F, -6.5F, -7.5F, 9F, 2F, 3F, new CubeDeformation(0.03F))
            .texOffs(196, 59).addBox(-6F, -12.5F, -7.25F, 2F, 8F, 3F, new CubeDeformation(0.03F))
            .texOffs(172, 43).addBox(-7.5F, -17.5F, -1.5F, 15F, 3F, 9F)
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(106, 43).addBox(-5F, -3F, -5.5F, 10F, 5F, 9F)
            .texOffs(0, 71).addBox(-4F, 1.5F, -4F, 8F, 2F, 7F)
            , PartPose.offset(0F, -16F, -6F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(198, 24).addBox(-4.5F, -1F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(-12.75F, -15F, 0F, 0F, 0F, 0.05F));
        brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(30, 71).addBox(-3F, -1.5F, -3F, 6F, 3F, 6F)
            .texOffs(158, 24).addBox(-5F, 0.5F, -5.5F, 10F, 7F, 10F)
            .texOffs(34, 43).addBox(-5.5F, 6.5F, -6F, 11F, 4F, 11F)
            .texOffs(86, 71).addBox(-5.28F, 9.8F, -4.7F, 3F, 3F, 4F)
            .texOffs(100, 71).addBox(-1.5F, 9.8F, -4.7F, 3F, 3F, 4F)
            .texOffs(114, 71).addBox(2.28F, 9.8F, -4.7F, 3F, 3F, 4F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, -0.04F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(206, 59).addBox(-3F, 0F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(-6F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(128, 71).addBox(-2F, -1.25F, -2F, 4F, 2F, 4F)
            .texOffs(120, 59).addBox(-4F, 0.25F, -4F, 8F, 3F, 8F)
            .texOffs(44, 59).addBox(-4.5F, 2F, -6F, 9F, 2F, 10F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(78, 43).addBox(-3.5F, -1F, -3.5F, 7F, 8F, 7F)
            , PartPose.offsetAndRotation(12.75F, -15F, 0F, 0F, 0F, -0.05F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(70, 71).addBox(-2F, -1.5F, -2F, 4F, 3F, 4F)
            .texOffs(144, 43).addBox(-3.5F, 0.5F, -3.5F, 7F, 7F, 7F)
            .texOffs(160, 71).addBox(-2.47F, 7F, -3.6F, 2F, 3F, 3F)
            .texOffs(170, 71).addBox(0.47F, 7F, -3.6F, 2F, 3F, 3F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, 0.04F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(230, 59).addBox(-3F, 0F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(6F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(144, 71).addBox(-2F, -1.25F, -2F, 4F, 2F, 4F)
            .texOffs(152, 59).addBox(-4F, 0.25F, -4F, 8F, 3F, 8F)
            .texOffs(82, 59).addBox(-4.5F, 2F, -6F, 9F, 2F, 10F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.5F, -10F, -8.1F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(0, 59).addBox(-6F, -1F, -5F, 12F, 2F, 10F)
            , PartPose.offsetAndRotation(0F, -3.5F, -1.5F, 0.1F, 0F, 0.05F));
        torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(38, 24).addBox(-18F, -3F, -7.5F, 18F, 3F, 14F)
            , PartPose.offsetAndRotation(-4F, -16F, 0F, 0.04F, 0.05F, 0.28F));
        torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(102, 24).addBox(0F, -3F, -7.5F, 14F, 3F, 14F)
            , PartPose.offsetAndRotation(4F, -16F, 0F, -0.04F, -0.05F, -0.34F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(226, 71).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(14.75F, -23F, -1F, 0.3F, 0.5F, -0F));
        torso.addOrReplaceChild("guijarro_1", CubeListBuilder.create()
            .texOffs(234, 71).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-13.75F, -25F, 2F, 0.5F, 0.5F, -0.2F));
        torso.addOrReplaceChild("guijarro_2", CubeListBuilder.create()
            .texOffs(242, 71).addBox(-0.5F, -0.5F, -0.5F, 1F, 1F, 1F)
            , PartPose.offsetAndRotation(16.75F, -19.5F, 3F, 0.7F, 0.5F, -0.4F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition steinriese_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(94, 62).addBox(-9F, -3F, -6F, 18F, 5F, 12F)
            .texOffs(0, 43).addBox(-13F, -9F, -7F, 6F, 6F, 13F)
            .texOffs(38, 43).addBox(-12.5F, -16F, -6F, 6F, 7F, 12F)
            .texOffs(42, 23).addBox(7F, -10F, -6.5F, 6F, 7F, 13F)
            .texOffs(74, 43).addBox(6.5F, -16F, -6F, 6F, 6F, 12F)
            .texOffs(0, 23).addBox(-8F, -17F, 1F, 16F, 15F, 5F, new CubeDeformation(0.03F))
            .texOffs(132, 80).addBox(-7F, -14F, -4.75F, 14F, 11F, 5F)
            .texOffs(116, 111).addBox(-3F, -11F, -6.75F, 5F, 5F, 3F)
            .texOffs(182, 111).addBox(-7F, -14F, -6F, 9F, 2F, 3F, new CubeDeformation(0.03F))
            .texOffs(200, 97).addBox(3F, -14F, -6.25F, 4F, 8F, 3F, new CubeDeformation(0.03F))
            .texOffs(156, 111).addBox(-3F, -5F, -6.25F, 10F, 2F, 3F)
            .texOffs(214, 97).addBox(-7F, -11F, -6F, 3F, 8F, 3F, new CubeDeformation(0.03F))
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
            , PartPose.offset(-0.5F, -8.5F, -6.85F));
        torso.addOrReplaceChild("losa_der", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-18F, -4F, -9F, 19F, 5F, 18F)
            .texOffs(170, 80).addBox(-10F, -6F, -6F, 9F, 2F, 13F)
            , PartPose.offsetAndRotation(-5F, -18F, 0F, 0.05F, 0.06F, 0.3F));
        torso.addOrReplaceChild("losa_izq", CubeListBuilder.create()
            .texOffs(80, 23).addBox(0F, -4F, -7F, 15F, 5F, 14F)
            , PartPose.offsetAndRotation(5F, -17F, 0F, -0.04F, -0.08F, -0.38F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(214, 80).addBox(-4.5F, -5F, -7F, 9F, 6F, 9F)
            .texOffs(0, 111).addBox(-3.5F, 0.5F, -6.5F, 7F, 2F, 7F, new CubeDeformation(0.12F))
            , PartPose.offsetAndRotation(0F, -17F, -5F, 0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(134, 97).addBox(-5.5F, -1.5F, -4F, 11F, 3F, 8F)
            , PartPose.offsetAndRotation(0F, -5.5F, -4.5F, 0.12F, 0F, 0.05F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-5.5F, -3F, -5.5F, 10F, 10F, 11F)
            .texOffs(162, 0).addBox(-4.5F, -2F, -6.5F, 8F, 8F, 13F)
            , PartPose.offsetAndRotation(-18F, -16F, 0F, 0F, 0F, 0.03F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(226, 97).addBox(-3F, -1.5F, -3F, 6F, 4F, 6F)
            .texOffs(204, 0).addBox(-5.5F, 1.5F, -6F, 11F, 8F, 12F)
            .texOffs(74, 0).addBox(-4.5F, 2F, -7F, 9F, 7F, 14F)
            .texOffs(138, 23).addBox(-6F, 9F, -7F, 12F, 6F, 13F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-0.5F, 7.5F, 0F, -0.12F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(28, 111).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(-4F, 16F, -5F, 0.12F, 0F, 0.05F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(44, 111).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(0F, 16F, -5F, 0.12F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(60, 111).addBox(-1.5F, -2F, -2.5F, 3F, 4F, 5F)
            , PartPose.offsetAndRotation(4F, 16F, -5F, 0.12F, 0F, -0.05F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(0, 97).addBox(-3F, -3F, -3.5F, 6F, 7F, 7F)
            , PartPose.offsetAndRotation(16.5F, -14F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(132, 111).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(106, 97).addBox(-3.5F, 1.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(172, 97).addBox(-3F, 7.5F, -4F, 6F, 3F, 8F)
            .texOffs(218, 111).addBox(-3F, 10.5F, -4.5F, 2F, 2F, 3F)
            .texOffs(228, 111).addBox(0F, 10.5F, -4.25F, 2F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.16F, 0F, 0F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(182, 43).addBox(-4F, 0F, -4.5F, 8F, 9F, 9F)
            , PartPose.offsetAndRotation(-6.5F, 5F, 0F, 0F, 0F, 0.07F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(76, 111).addBox(-2.5F, -1F, -2.5F, 5F, 3F, 5F)
            .texOffs(52, 80).addBox(-5F, 1.5F, -5F, 10F, 6F, 10F)
            .texOffs(154, 62).addBox(-6.5F, 7F, -8F, 12F, 3F, 14F)
            .texOffs(26, 97).addBox(-4.5F, 5F, -7F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0.08F, -0.07F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(216, 43).addBox(-4F, 0F, -4.5F, 8F, 9F, 9F)
            , PartPose.offsetAndRotation(6.5F, 5F, 0F, 0F, 0F, -0.07F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(96, 111).addBox(-2.5F, -1F, -2.5F, 5F, 3F, 5F)
            .texOffs(92, 80).addBox(-5F, 1.5F, -5F, 10F, 6F, 10F)
            .texOffs(0, 80).addBox(-5.5F, 7F, -8F, 12F, 3F, 14F)
            .texOffs(66, 97).addBox(-4.5F, 5F, -7F, 9F, 2F, 11F)
            , PartPose.offsetAndRotation(0F, 9F, 0F, 0F, -0.08F, 0.07F));
        torso.addOrReplaceChild("guijarro_0", CubeListBuilder.create()
            .texOffs(144, 111).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(21.5F, -25.5F, -1.5F, 0.4F, 0.5F, 0.2F));
        torso.addOrReplaceChild("guijarro_1", CubeListBuilder.create()
            .texOffs(238, 111).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(23F, -20F, 5F, 0.2F, 0.9F, 0.5F));
        torso.addOrReplaceChild("guijarro_2", CubeListBuilder.create()
            .texOffs(206, 111).addBox(-1.5F, -1F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-18.5F, -30F, 4.5F, 0.2F, 0.3F, -0.3F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition eichenriese_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-2F, -4.5F, -4.6F, 4F, 4F, 1F)
            , PartPose.offset(0F, 20.129F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(46, 0).addBox(-4.5F, -6F, -4F, 9F, 6F, 8F)
            , PartPose.offset(0F, -5F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(30, 26).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(-5.75F, -4F, 0F, 0F, 0F, 0.13F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(46, 26).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(8, 31).addBox(-1F, 1.3F, -1F, 2F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.104F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(104, 15).addBox(-1.5F, -1F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 20.129F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(54, 26).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(38, 26).addBox(-1F, -1.5F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(5.75F, -4F, 0F, 0F, 0F, -0.13F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(62, 26).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(16, 31).addBox(-1F, 1.3F, -1F, 2F, 1F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.104F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(116, 15).addBox(-1.5F, -1F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(2.5F, 20.129F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(70, 26).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(80, 0).addBox(-4.5F, -3F, -4F, 9F, 6F, 8F)
            , PartPose.offsetAndRotation(0F, -2.5F, 0F, 0F, 0.1F, 0F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2.5F, -4.7F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(28, 15).addBox(-2.5F, -1F, -4F, 5F, 2F, 8F)
            , PartPose.offsetAndRotation(-2.63F, -6.5F, -0.5F, 0F, 0F, 0.14F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(54, 15).addBox(-2.5F, -1F, -4F, 5F, 2F, 8F)
            , PartPose.offsetAndRotation(2.63F, -6.5F, -0.5F, 0F, 0F, -0.14F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(78, 26).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -2.2F, -5F, 0.3F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(118, 26).addBox(-0.5F, -3F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-3.6F, -6F, 0F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(24, 31).addBox(-0.5F, -2F, -0.5F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(3.6F, -6F, 0F, 0F, 0F, 0.45F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(36, 31).addBox(-4F, 0F, -0.4F, 8F, 2F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(0F, -1.5F, -4F, 0.04F, 0F, 0F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6F, -3F, -5F, 12F, 4F, 11F)
            .texOffs(0, 15).addBox(-4F, -6F, -2.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, -7F, 0F, -0.08F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(80, 15).addBox(-4.5F, -2F, -1.5F, 9F, 4F, 3F)
            , PartPose.offsetAndRotation(0.5F, 1F, 5F, 0.12F, 0F, 0F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(122, 26).addBox(-0.5F, -1.5F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1.5F, -6.5F, 1F, -0.2F, 0F, 0.35F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(28, 31).addBox(-0.5F, 0F, -0.8F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 2F, 0F, -0.15F, 0F, 0.1F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(0, 31).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.5F, 2F, 0F, -0.15F, 0F, -0.1F));
        espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(10, 26).addBox(-0.5F, -0.3F, -4.75F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, 0.35F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(86, 26).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, -0.5F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(94, 26).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, 2.2F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(32, 31).addBox(-0.5F, 0F, -0.8F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(-0.5F, 2F, 0F, -0.15F, 0F, 0.1F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(4, 31).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0.5F, 2F, 0F, -0.15F, 0F, -0.1F));
        espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(20, 26).addBox(-0.5F, -0.3F, -4.75F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, -0.35F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(102, 26).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, 0.5F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(110, 26).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -0.2F, 0F, 0.3F, -2.2F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(24, 36).addBox(-2.5F, -7.5F, -5.2F, 4F, 4F, 1F)
            .texOffs(105, 27).addBox(-6.5F, -3.85F, -2F, 4F, 1F, 4F)
            .texOffs(8, 41).addBox(-5F, -2.85F, -1F, 2F, 1F, 2F)
            , PartPose.offset(0F, 13.132F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(42, 0).addBox(-4F, -7F, -3.5F, 8F, 7F, 7F)
            , PartPose.offset(0F, -11F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(106, 15).addBox(-1.5F, -1.5F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-6.25F, -10F, 0F, 0F, 0F, 0.13F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(78, 27).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(0, 36).addBox(-1.5F, 2.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, -0.104F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 27).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 13.132F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(58, 27).addBox(-1F, -0.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(12, 27).addBox(-1.5F, -1.5F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(6.25F, -10F, 0F, 0F, 0F, -0.13F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(90, 27).addBox(-1.5F, -0.5F, -1.5F, 3F, 3F, 3F)
            .texOffs(12, 36).addBox(-1.5F, 2.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, 0.104F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(24, 27).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(2.5F, 13.132F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(66, 27).addBox(-1F, -0.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-4.5F, -3F, -3.5F, 9F, 6F, 7F)
            , PartPose.offsetAndRotation(0F, -8.5F, 0F, 0F, 0.1F, 0F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(0, 15).addBox(-3.5F, -3F, -3F, 7F, 6F, 6F)
            , PartPose.offsetAndRotation(0F, -3F, 0F, 0F, -0.12F, 0F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(26, 15).addBox(-1F, -5F, -1F, 2F, 10F, 2F)
            , PartPose.offsetAndRotation(0.5F, -5F, -3.3F, 0F, 0F, 0.5F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.5F, -5.5F, -5.3F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(62, 15).addBox(-2F, -1F, -3.5F, 4F, 2F, 7F)
            , PartPose.offsetAndRotation(-2.36F, -7.5F, -0.5F, 0F, 0F, 0.14F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(84, 15).addBox(-2F, -1F, -3.5F, 4F, 2F, 7F)
            , PartPose.offsetAndRotation(2.36F, -7.5F, -0.5F, 0F, 0F, -0.14F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(74, 36).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, -2.65F, -4.5F, 0.3F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(54, 36).addBox(-0.5F, -4F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(-3.2F, -7F, 0F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(114, 36).addBox(-0.5F, -2.7F, -0.5F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(3.2F, -7F, 0F, 0F, 0F, 0.45F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(16, 41).addBox(-3.5F, 0F, -0.4F, 7F, 3F, 0F, Set.of(Direction.NORTH))
            .texOffs(74, 27).addBox(-4.8F, -0.5F, -0.2F, 1F, 6F, 1F)
            .texOffs(58, 36).addBox(3.8F, -0.5F, -0.2F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, -1.5F, -3.5F, 0.04F, 0F, 0F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5.5F, -4F, -4.5F, 11F, 5F, 10F)
            .texOffs(34, 15).addBox(-4F, -7F, -2.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, -8F, 0F, -0.08F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(36, 27).addBox(-4F, -2.5F, -1.5F, 8F, 5F, 3F)
            , PartPose.offsetAndRotation(0.5F, 1.5F, 4.5F, 0.12F, 0F, 0F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(62, 36).addBox(-0.5F, -2F, -0.5F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(1.5F, -7.6F, 1F, -0.2F, 0F, 0.35F));
        copa.addOrReplaceChild("liana_0", CubeListBuilder.create()
            .texOffs(102, 27).addBox(-1.5F, 0F, 0F, 3F, 6F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-4.4F, 0F, 4.5F, 0F, -0.6F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(118, 36).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-1.2F, 4F, 0F, -0.15F, 0F, 0.24F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(66, 36).addBox(-0.5F, 0F, -0.8F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(122, 36).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1.2F, 4F, 0F, -0.15F, 0F, -0.24F));
        espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(34, 36).addBox(-0.5F, -0.3F, -4.75F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, 0.35F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(82, 36).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, -0.5F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(90, 36).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, 2.2F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(0, 41).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(-1.2F, 4F, 0F, -0.15F, 0F, 0.24F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(70, 36).addBox(-0.5F, 0F, -0.8F, 1F, 4F, 1F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(4, 41).addBox(-0.5F, 0F, -0.8F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(1.2F, 4F, 0F, -0.15F, 0F, -0.24F));
        espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(44, 36).addBox(-0.5F, -0.3F, -4.75F, 1F, 1F, 4F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, -0.35F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(98, 36).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, 0.5F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(106, 36).addBox(-0.5F, -0.3F, -3.75F, 1F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 3.3F, 0F, 0.3F, -2.2F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(96, 18).addBox(-6.5F, -12F, -5.5F, 13F, 11F, 3F)
            .texOffs(37, 79).addBox(-3F, -8.35F, -6.9F, 5F, 5F, 1F)
            .texOffs(19, 79).addBox(-11.5F, -4.55F, -2.5F, 4F, 1F, 5F)
            .texOffs(58, 86).addBox(-10.5F, -3.55F, -1.5F, 3F, 1F, 3F)
            .texOffs(16, 86).addBox(-11.3F, -1.55F, -1F, 4F, 1F, 4F)
            , PartPose.offset(0F, 14.733F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 34).addBox(-4F, -7F, -3.5F, 8F, 7F, 7F)
            , PartPose.offset(0F, -13F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(98, 34).addBox(-2.5F, -1.5F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(-12.25F, -12F, 0F, 0F, 0F, 0.13F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(90, 48).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            .texOffs(105, 61).addBox(-2.5F, 3.7F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.104F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(50, 48).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(-6F, 14.733F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(20, 71).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(0, 48).addBox(-2.5F, -1.5F, -2.5F, 5F, 8F, 5F)
            , PartPose.offsetAndRotation(12.25F, -12F, 0F, 0F, 0F, -0.13F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 61).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            .texOffs(0, 71).addBox(-2.5F, 3.7F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.104F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(70, 48).addBox(-2.5F, -1F, -2.5F, 5F, 6F, 5F)
            , PartPose.offsetAndRotation(6F, 14.733F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(36, 71).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(24, 0).addBox(-9.5F, -4F, -4.5F, 19F, 8F, 9F)
            , PartPose.offsetAndRotation(0F, -9.5F, 0F, 0F, 0.04F, 0F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-8.5F, -4F, -4F, 17F, 8F, 8F)
            , PartPose.offsetAndRotation(0F, -3F, 0F, 0F, -0.048F, 0F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, -7.5F, -1.5F, 3F, 15F, 3F)
            , PartPose.offsetAndRotation(-0.5F, -6.5F, -5F, 0F, 0F, 0.7F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -7.5F, -1.5F, 3F, 15F, 3F)
            , PartPose.offsetAndRotation(-0.5F, -6.5F, -4.5F, 0F, 0F, -0.62F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.5F, -5.85F, -7F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(50, 61).addBox(-2F, -1F, -3.5F, 4F, 2F, 7F)
            , PartPose.offsetAndRotation(-2.36F, -7.5F, -0.5F, 0F, 0F, 0.14F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(72, 61).addBox(-2F, -1F, -3.5F, 4F, 2F, 7F)
            , PartPose.offsetAndRotation(2.36F, -7.5F, -0.5F, 0F, 0F, -0.14F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(32, 86).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, -2.15F, -4.5F, 0.3F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(108, 71).addBox(-1F, -5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-3.2F, -7F, 0F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(42, 86).addBox(-1F, -3.4F, -1F, 2F, 3F, 2F)
            , PartPose.offsetAndRotation(3.2F, -7F, 0F, 0F, 0F, 0.45F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(95, 86).addBox(-3.5F, 0F, -0.4F, 7F, 3F, 0F, Set.of(Direction.NORTH))
            .texOffs(94, 61).addBox(-5.3F, -0.5F, -0.7F, 2F, 7F, 2F)
            .texOffs(116, 71).addBox(3.3F, -0.5F, -0.7F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, -1.5F, -3.5F, 0.04F, 0F, 0F));
        PartDefinition copa = cabeza.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(50, 18).addBox(-6.5F, -4F, -4.5F, 13F, 5F, 10F)
            .texOffs(20, 48).addBox(-4.5F, -7F, -2.5F, 8F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, -8F, 0F, -0.08F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(24, 61).addBox(-5F, -3F, -1.5F, 10F, 6F, 3F)
            , PartPose.offsetAndRotation(0.5F, 2F, 4.5F, 0.12F, 0F, 0F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(97, 79).addBox(-1F, -2F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(1.5F, -8.2F, 1F, -0.2F, 0F, 0.35F));
        brazo_der.addOrReplaceChild("brazo_der_d0", CubeListBuilder.create()
            .texOffs(30, 34).addBox(-4F, -2F, -4.5F, 8F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -1F, 0F, 0F, -0.1F, -0.08F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(64, 34).addBox(-4F, -2F, -4.5F, 8F, 4F, 9F)
            , PartPose.offsetAndRotation(0F, -1F, 0F, 0F, 0.1F, 0.08F));
        copa.addOrReplaceChild("liana_0", CubeListBuilder.create()
            .texOffs(16, 79).addBox(-1.5F, 0F, 0F, 3F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-5.2F, 0F, 4.5F, 0F, -0.6F, 0F));
        copa.addOrReplaceChild("liana_1", CubeListBuilder.create()
            .texOffs(102, 61).addBox(-1.5F, 0F, 0F, 3F, 9F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(5.46F, 0F, 4F, 0F, -0.2F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(105, 79).addBox(-1F, 0F, -1.3F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-2F, 6F, 0F, -0.15F, 0F, 0.2F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(0, 79).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(113, 79).addBox(-1F, 0F, -1.3F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(2F, 6F, 0F, -0.15F, 0F, -0.2F));
        espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(52, 71).addBox(-1F, -0.3F, -6.25F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, 0.35F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(49, 79).addBox(-1F, -0.3F, -5.25F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, -0.5F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(61, 79).addBox(-1F, -0.3F, -5.25F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, 2.2F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_3", CubeListBuilder.create()
            .texOffs(66, 71).addBox(-1F, -0.3F, -6.25F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, 1.45F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(0, 86).addBox(-1F, 0F, -1.3F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(-2F, 6F, 0F, -0.15F, 0F, 0.2F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(8, 79).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(8, 86).addBox(-1F, 0F, -1.3F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(2F, 6F, 0F, -0.15F, 0F, -0.2F));
        brazo_izq.addOrReplaceChild("brazo_izq_d1", CubeListBuilder.create()
            .texOffs(70, 86).addBox(-0.5F, -1F, -1F, 4F, 2F, 2F)
            , PartPose.offsetAndRotation(2.5F, 2F, 0F, 0F, 0F, -0.35F));
        brazo_izq.addOrReplaceChild("bellota", CubeListBuilder.create()
            .texOffs(94, 86).addBox(0F, 0F, -0.5F, 0F, 3F, 1F, Set.of(Direction.WEST))
            .texOffs(82, 86).addBox(-1.5F, 3F, -1.5F, 3F, 1F, 3F)
            .texOffs(50, 86).addBox(-1F, 4F, -1F, 2F, 3F, 2F)
            , PartPose.offset(5.5F, 1F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(80, 71).addBox(-1F, -0.3F, -6.25F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, -0.35F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(73, 79).addBox(-1F, -0.3F, -5.25F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, 0.5F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(85, 79).addBox(-1F, -0.3F, -5.25F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, -2.2F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_3", CubeListBuilder.create()
            .texOffs(94, 71).addBox(-1F, -0.3F, -6.25F, 2F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 1.3F, 0F, 0.3F, -1.45F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition eichenriese_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(172, 25).addBox(-6.5F, -15F, -9F, 13F, 14F, 3F)
            .texOffs(238, 75).addBox(-3F, -9.7F, -11.4F, 5F, 5F, 2F)
            .texOffs(218, 75).addBox(-11.5F, -5.6F, -3F, 4F, 1F, 6F)
            .texOffs(66, 85).addBox(-10.5F, -4.6F, -2F, 3F, 1F, 4F)
            .texOffs(40, 85).addBox(-11.3F, -2.6F, -1.5F, 4F, 1F, 5F)
            , PartPose.offset(0F, 14.038F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(56, 46).addBox(-5F, -4F, -4.5F, 10F, 7F, 9F)
            .texOffs(32, 62).addBox(-3.5F, -3F, 1.9F, 7F, 6F, 7F)
            , PartPose.offset(0F, -16F, -6F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(94, 46).addBox(-3.5F, -1.5F, -3.5F, 7F, 9F, 7F)
            , PartPose.offsetAndRotation(-12.75F, -15F, 0F, 0F, 0F, 0.13F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(196, 46).addBox(-4F, -0.5F, -4F, 8F, 5F, 8F)
            .texOffs(182, 62).addBox(-3.5F, 4.3F, -3.5F, 7F, 3F, 7F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, -0.104F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(60, 62).addBox(-3.5F, -1F, -3.5F, 7F, 5F, 7F)
            , PartPose.offsetAndRotation(-6F, 14.038F, 0F, 0F, 0F, 0.04F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(0, 75).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(122, 46).addBox(-3.5F, -1.5F, -3.5F, 7F, 9F, 7F)
            , PartPose.offsetAndRotation(12.75F, -15F, 0F, 0F, 0F, -0.13F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(0, 62).addBox(-4F, -0.5F, -4F, 8F, 5F, 8F)
            .texOffs(210, 62).addBox(-3.5F, 4.3F, -3.5F, 7F, 3F, 7F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, 0.104F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(88, 62).addBox(-3.5F, -1F, -3.5F, 7F, 5F, 7F)
            , PartPose.offsetAndRotation(6F, 14.038F, 0F, 0F, 0F, -0.04F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(24, 75).addBox(-3F, -0.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-9.5F, -3F, -8F, 19F, 6F, 16F)
            , PartPose.offsetAndRotation(0F, -13.5F, 0F, 0F, 0.1F, 0F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(158, 0).addBox(-9F, -3F, -7.5F, 18F, 6F, 15F)
            , PartPose.offsetAndRotation(0F, -8.167F, 0F, 0F, -0.12F, 0F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-8.5F, -3F, -7.5F, 17F, 6F, 15F)
            , PartPose.offsetAndRotation(0F, -2.833F, 0F, 0F, 0.1F, 0F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(64, 25).addBox(-1.5F, -9F, -1.5F, 3F, 18F, 3F)
            , PartPose.offsetAndRotation(-0.5F, -8F, -8.5F, 0F, 0F, 0.7F));
        torso.addOrReplaceChild("torso_d4", CubeListBuilder.create()
            .texOffs(76, 25).addBox(-1.5F, -9F, -1.5F, 3F, 18F, 3F)
            , PartPose.offsetAndRotation(-0.5F, -8F, -8F, 0F, 0F, -0.62F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-0.5F, -7.2F, -11.5F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(116, 62).addBox(-3F, -1F, -4.5F, 6F, 2F, 9F)
            , PartPose.offsetAndRotation(-2.9F, -4.5F, -0.5F, 0F, 0F, 0.14F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(146, 62).addBox(-3F, -1F, -4.5F, 6F, 2F, 9F)
            , PartPose.offsetAndRotation(2.9F, -4.5F, -0.5F, 0F, 0F, -0.14F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(80, 85).addBox(-1F, -1F, -1.5F, 2F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 0.85F, -5.5F, 0.3F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(186, 75).addBox(-1F, -6F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-4F, -4F, 0F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(58, 85).addBox(-1F, -4.1F, -1F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(4F, -4F, 0F, 0F, 0F, 0.45F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(123, 85).addBox(-4.5F, 0F, -0.4F, 9F, 3F, 0F, Set.of(Direction.NORTH))
            .texOffs(84, 75).addBox(-6.3F, -0.5F, -0.7F, 2F, 8F, 2F)
            .texOffs(194, 75).addBox(4.3F, -0.5F, -0.7F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(0F, 1.5F, -4.5F, 0.04F, 0F, 0F));
        PartDefinition copa = torso.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-13F, -7F, -8.5F, 26F, 7F, 18F)
            .texOffs(0, 46).addBox(-8.5F, -9F, -5F, 16F, 4F, 12F)
            , PartPose.offsetAndRotation(0F, -15F, 3.75F, -0.08F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(88, 25).addBox(-4F, -3F, -6.5F, 8F, 6F, 13F)
            , PartPose.offsetAndRotation(-13.52F, -1.9F, 0F, 0F, 0.15F, 0.1F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(130, 25).addBox(-4F, -3F, -6.5F, 8F, 6F, 13F)
            , PartPose.offsetAndRotation(13.52F, -1.9F, 0F, 0F, -0.15F, -0.1F));
        copa.addOrReplaceChild("copa_d2", CubeListBuilder.create()
            .texOffs(150, 46).addBox(-9F, -4F, -2.5F, 18F, 8F, 5F)
            , PartPose.offsetAndRotation(0F, 1.2F, 9F, 0.15F, 0F, 0F));
        copa.addOrReplaceChild("copa_d3", CubeListBuilder.create()
            .texOffs(0, 85).addBox(-1F, -2.5F, -1F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(1.5F, -10.3F, 1F, -0.2F, 0F, 0.35F));
        copa.addOrReplaceChild("liana_0", CubeListBuilder.create()
            .texOffs(124, 75).addBox(-1.5F, 0F, 0F, 3F, 9F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-10.4F, 0F, 8.1F, 0F, -0.6F, 0F));
        copa.addOrReplaceChild("liana_1", CubeListBuilder.create()
            .texOffs(176, 62).addBox(-1.5F, 0F, 0F, 3F, 11F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(10.92F, 0F, 7.2F, 0F, -0.2F, 0F));
        copa.addOrReplaceChild("liana_2", CubeListBuilder.create()
            .texOffs(127, 75).addBox(-1.5F, 0F, 0F, 3F, 9F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-13F, 0F, 0F, 0F, 0.2F, 0F));
        copa.addOrReplaceChild("liana_3", CubeListBuilder.create()
            .texOffs(179, 62).addBox(-1.5F, 0F, 0F, 3F, 11F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(7.8F, 0F, 9F, 0F, 0.6F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(8, 85).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-2.8F, 7F, 0F, -0.15F, 0F, 0.28F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(202, 75).addBox(-1F, 0F, -1.3F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.15F, 0F, -0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(16, 85).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(2.8F, 7F, 0F, -0.15F, 0F, -0.28F));
        espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(48, 75).addBox(-1F, -0.3F, -8.75F, 2F, 3F, 7F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, 0.35F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(130, 75).addBox(-1F, -0.3F, -6.75F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, -0.5F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(144, 75).addBox(-1F, -0.3F, -6.75F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, 2.2F, 0F));
        espinilla_der.addOrReplaceChild("raiz_der_3", CubeListBuilder.create()
            .texOffs(92, 75).addBox(-1F, -0.3F, -7.75F, 2F, 3F, 6F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, 1.45F, 0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(24, 85).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(-2.8F, 7F, 0F, -0.15F, 0F, 0.28F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(210, 75).addBox(-1F, 0F, -1.3F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(32, 85).addBox(-1F, 0F, -1.3F, 2F, 5F, 2F)
            , PartPose.offsetAndRotation(2.8F, 7F, 0F, -0.15F, 0F, -0.28F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(98, 85).addBox(-0.5F, -1F, -1F, 4F, 2F, 2F)
            , PartPose.offsetAndRotation(3.5F, 2F, 0F, 0F, 0F, -0.35F));
        brazo_izq.addOrReplaceChild("bellota", CubeListBuilder.create()
            .texOffs(122, 85).addBox(0F, 0F, -0.5F, 0F, 3F, 1F, Set.of(Direction.WEST))
            .texOffs(110, 85).addBox(-1.5F, 3F, -1.5F, 3F, 1F, 3F)
            .texOffs(90, 85).addBox(-1F, 4F, -1F, 2F, 3F, 2F)
            , PartPose.offset(6.5F, 1F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(66, 75).addBox(-1F, -0.3F, -8.75F, 2F, 3F, 7F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, -0.35F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(158, 75).addBox(-1F, -0.3F, -6.75F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, 0.5F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(172, 75).addBox(-1F, -0.3F, -6.75F, 2F, 3F, 5F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, -2.2F, 0F));
        espinilla_izq.addOrReplaceChild("raiz_izq_3", CubeListBuilder.create()
            .texOffs(108, 75).addBox(-1F, -0.3F, -7.75F, 2F, 3F, 6F)
            , PartPose.offsetAndRotation(0F, 0.8F, 0F, 0.3F, -1.45F, 0F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition eichenriese_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 52).addBox(-7F, -17F, -8F, 14F, 15F, 4F)
            .texOffs(171, 86).addBox(-3.5F, -11F, -11F, 5F, 5F, 3F)
            .texOffs(38, 96).addBox(-13F, -10F, -3F, 5F, 1F, 6F)
            .texOffs(215, 96).addBox(-11.5F, -9F, -2F, 3F, 1F, 4F)
            .texOffs(63, 96).addBox(-12F, -6F, -1F, 4F, 1F, 5F)
            .texOffs(0, 103).addBox(-11F, -5F, 0F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, 0.16F, 0F, 0F));
        torso.addOrReplaceChild("torso_d0", CubeListBuilder.create()
            .texOffs(192, 31).addBox(-8F, -3.5F, -6F, 16F, 7F, 12F)
            , PartPose.offsetAndRotation(0F, -1.5F, 0.5F, 0F, 0.22F, 0F));
        torso.addOrReplaceChild("torso_d1", CubeListBuilder.create()
            .texOffs(138, 31).addBox(-7.5F, -4F, -6F, 15F, 8F, 12F)
            , PartPose.offsetAndRotation(0F, -8F, 0.5F, 0F, -0.12F, 0F));
        torso.addOrReplaceChild("torso_d2", CubeListBuilder.create()
            .texOffs(190, 0).addBox(-8.5F, -4F, -6.5F, 17F, 8F, 13F)
            , PartPose.offsetAndRotation(0F, -15F, 0.5F, 0F, 0.12F, 0F));
        torso.addOrReplaceChild("torso_d3", CubeListBuilder.create()
            .texOffs(14, 31).addBox(-9.5F, -3F, -7F, 19F, 6F, 14F)
            , PartPose.offsetAndRotation(0F, -21F, 1F, 0.12F, -0.1F, 0F));
        torso.addOrReplaceChild("torso_d4", CubeListBuilder.create()
            .texOffs(176, 0).addBox(-1.5F, -9F, -2F, 3F, 18F, 4F)
            , PartPose.offsetAndRotation(0F, -9F, -8.25F, 0F, 0F, 0.72F));
        torso.addOrReplaceChild("torso_d5", CubeListBuilder.create()
            .texOffs(0, 31).addBox(-1.5F, -8.5F, -2F, 3F, 17F, 4F)
            , PartPose.offsetAndRotation(0F, -8.5F, -7.75F, 0F, 0F, -0.66F));
        torso.addOrReplaceChild("torso_d6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-7.5F, -1.5F, -2F, 15F, 3F, 4F)
            , PartPose.offsetAndRotation(-0.5F, -2.5F, -7.5F, 0F, 0F, 0.07F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(-1F, -8.5F, -11.1F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 71).addBox(-3.5F, -4F, -3F, 7F, 7F, 8F)
            .texOffs(150, 52).addBox(-4.5F, -6F, -10F, 9F, 8F, 8F)
            , PartPose.offsetAndRotation(0F, -18F, -5F, -0.06F, 0F, 0F));
        cabeza.addOrReplaceChild("cabeza_d0", CubeListBuilder.create()
            .texOffs(232, 71).addBox(-2.5F, -1.5F, -3.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(-3F, -6.5F, -7.5F, 0F, 0F, 0.16F));
        cabeza.addOrReplaceChild("cabeza_d1", CubeListBuilder.create()
            .texOffs(0, 86).addBox(-2.5F, -1.5F, -3.5F, 5F, 3F, 7F)
            , PartPose.offsetAndRotation(3F, -6.5F, -7.5F, 0F, 0F, -0.16F));
        cabeza.addOrReplaceChild("cabeza_d2", CubeListBuilder.create()
            .texOffs(99, 96).addBox(-1F, -1F, -2F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, -2F, -11F, 0.35F, 0.1F, 0F));
        cabeza.addOrReplaceChild("cabeza_d3", CubeListBuilder.create()
            .texOffs(187, 86).addBox(-1F, -3F, -1F, 2F, 6F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(-6F, -8F, -5F, 0F, 0F, -0.45F));
        cabeza.addOrReplaceChild("cabeza_d4", CubeListBuilder.create()
            .texOffs(207, 96).addBox(-1F, -2F, -1F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(6F, -8F, -5F, 0F, 0F, 0.5F));
        cabeza.addOrReplaceChild("barba", CubeListBuilder.create()
            .texOffs(36, 103).addBox(-4.5F, 0F, -0.5F, 9F, 3F, 0F, Set.of(Direction.NORTH))
            .texOffs(181, 71).addBox(-6.5F, -1F, -1F, 2F, 10F, 2F)
            .texOffs(144, 86).addBox(4.5F, -1F, -0.5F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 1F, -9F, 0.04F, 0F, 0F));
        PartDefinition copa = torso.addOrReplaceChild("copa", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-12F, -11F, -11F, 24F, 11F, 20F)
            .texOffs(80, 31).addBox(-8F, -14F, -8F, 15F, 6F, 14F)
            , PartPose.offsetAndRotation(0F, -20F, 5F, -0.14F, 0F, 0F));
        copa.addOrReplaceChild("copa_d0", CubeListBuilder.create()
            .texOffs(88, 0).addBox(-4F, -4.5F, -7F, 8F, 9F, 14F)
            , PartPose.offsetAndRotation(-14F, -3.5F, -3F, 0F, 0.15F, 0.1F));
        copa.addOrReplaceChild("copa_d1", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-4.5F, -4.5F, -6.5F, 9F, 9F, 13F)
            , PartPose.offsetAndRotation(13.5F, -4.5F, -2.5F, 0F, -0.2F, -0.1F));
        copa.addOrReplaceChild("copa_d2", CubeListBuilder.create()
            .texOffs(36, 52).addBox(-8.5F, -6F, -3F, 17F, 12F, 6F)
            , PartPose.offsetAndRotation(-0.5F, 1F, 9F, 0.15F, 0F, 0F));
        copa.addOrReplaceChild("copa_d3", CubeListBuilder.create()
            .texOffs(195, 86).addBox(-1F, -3F, -1F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(4F, -15F, 2F, -0.25F, 0F, 0.4F));
        copa.addOrReplaceChild("liana_0", CubeListBuilder.create()
            .texOffs(189, 71).addBox(-1.5F, 0F, 0F, 3F, 12F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-14F, 0F, 1F, 0F, -0.6F, 0F));
        copa.addOrReplaceChild("liana_1", CubeListBuilder.create()
            .texOffs(30, 71).addBox(-1.5F, 0F, 0F, 3F, 15F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(13F, -1F, 2F, 0F, -0.2F, 0F));
        copa.addOrReplaceChild("liana_2", CubeListBuilder.create()
            .texOffs(168, 86).addBox(-1.5F, 0F, 0F, 3F, 9F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(-5F, 6F, 10F, 0F, 0.2F, 0F));
        copa.addOrReplaceChild("liana_3", CubeListBuilder.create()
            .texOffs(60, 96).addBox(-1.5F, 0F, 0F, 3F, 7F, 0F, Set.of(Direction.NORTH))
            , PartPose.offsetAndRotation(6F, 6F, 9F, 0F, 0.6F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(184, 52).addBox(-3F, -3F, -3F, 6F, 10F, 6F)
            , PartPose.offsetAndRotation(-12F, -18F, -2F, -0.16F, 0F, 0.14F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(81, 71).addBox(-3.5F, -0.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(24, 86).addBox(-3F, 5.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.3F, 0F, -0.12F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d0", CubeListBuilder.create()
            .texOffs(203, 86).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(2.5F, 8.5F, -1F, -0.15F, 0F, -0.22F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d1", CubeListBuilder.create()
            .texOffs(152, 86).addBox(-1F, 0F, 0F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 8.5F, -1F, -0.15F, 0F, 0F));
        antebrazo_der.addOrReplaceChild("antebrazo_der_d2", CubeListBuilder.create()
            .texOffs(211, 86).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 8.5F, -1F, -0.15F, 0F, 0.22F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(82, 52).addBox(-4F, -2F, -4.5F, 8F, 8F, 9F)
            , PartPose.offsetAndRotation(-6.5F, 7F, 0F, 0F, 0F, 0.08F));
        PartDefinition espinilla_der = pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(33, 71).addBox(-3F, -1F, -3.5F, 6F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, -0.06F));
        PartDefinition raiz_der_0 = espinilla_der.addOrReplaceChild("raiz_der_0", CubeListBuilder.create()
            .texOffs(137, 71).addBox(-1.5F, -1.5F, -8F, 3F, 4F, 8F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 0.35F, 0F));
        raiz_der_0.addOrReplaceChild("raiz_der_0_d0", CubeListBuilder.create()
            .texOffs(111, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -8F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_1 = espinilla_der.addOrReplaceChild("raiz_der_1", CubeListBuilder.create()
            .texOffs(72, 86).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -0.45F, 0F));
        raiz_der_1.addOrReplaceChild("raiz_der_1_d0", CubeListBuilder.create()
            .texOffs(123, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_2 = espinilla_der.addOrReplaceChild("raiz_der_2", CubeListBuilder.create()
            .texOffs(90, 86).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 2.2F, 0F));
        raiz_der_2.addOrReplaceChild("raiz_der_2_d0", CubeListBuilder.create()
            .texOffs(135, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_der_3 = espinilla_der.addOrReplaceChild("raiz_der_3", CubeListBuilder.create()
            .texOffs(192, 71).addBox(-1.5F, -1.5F, -7F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 1.45F, 0F));
        raiz_der_3.addOrReplaceChild("raiz_der_3_d0", CubeListBuilder.create()
            .texOffs(147, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -7F, -0.34F, 0F, 0F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(208, 52).addBox(-3F, -3F, -3F, 6F, 10F, 6F)
            , PartPose.offsetAndRotation(12F, -18F, -2F, -0.16F, 0F, -0.14F));
        PartDefinition antebrazo_izq = brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(109, 71).addBox(-3.5F, -0.5F, -3.5F, 7F, 6F, 7F)
            .texOffs(48, 86).addBox(-3F, 5.5F, -3F, 6F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 6.5F, 0F, -0.3F, 0F, 0.12F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d0", CubeListBuilder.create()
            .texOffs(219, 86).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(-2.5F, 8.5F, -1F, -0.15F, 0F, 0.22F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d1", CubeListBuilder.create()
            .texOffs(160, 86).addBox(-1F, 0F, 0F, 2F, 7F, 2F)
            , PartPose.offsetAndRotation(0F, 8.5F, -1F, -0.15F, 0F, -0F));
        antebrazo_izq.addOrReplaceChild("antebrazo_izq_d2", CubeListBuilder.create()
            .texOffs(227, 86).addBox(-1F, 0F, -2F, 2F, 6F, 2F)
            , PartPose.offsetAndRotation(2.5F, 8.5F, -1F, -0.15F, 0F, -0.22F));
        brazo_izq.addOrReplaceChild("brazo_izq_d0", CubeListBuilder.create()
            .texOffs(238, 96).addBox(0F, -1F, -1F, 6F, 2F, 2F)
            , PartPose.offsetAndRotation(2F, 2F, 1F, 0F, 0F, -0.35F));
        brazo_izq.addOrReplaceChild("bellota", CubeListBuilder.create()
            .texOffs(237, 96).addBox(0F, -0.5F, -0.5F, 0F, 4F, 1F, Set.of(Direction.WEST))
            .texOffs(12, 103).addBox(-1.5F, 3.5F, -1.5F, 3F, 1F, 3F)
            .texOffs(229, 96).addBox(-1F, 4.5F, -1F, 2F, 3F, 2F)
            , PartPose.offset(6.5F, 0.5F, 1F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(116, 52).addBox(-4F, -2F, -4.5F, 8F, 8F, 9F)
            .texOffs(81, 96).addBox(3F, 2F, -3F, 4F, 1F, 5F)
            .texOffs(24, 103).addBox(3F, 3F, -2F, 3F, 1F, 3F)
            , PartPose.offsetAndRotation(6.5F, 7F, 0F, 0F, 0F, -0.08F));
        PartDefinition espinilla_izq = pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(57, 71).addBox(-3F, -1F, -3.5F, 6F, 8F, 6F)
            , PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, 0.06F));
        PartDefinition raiz_izq_0 = espinilla_izq.addOrReplaceChild("raiz_izq_0", CubeListBuilder.create()
            .texOffs(159, 71).addBox(-1.5F, -1.5F, -8F, 3F, 4F, 8F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -0.35F, 0F));
        raiz_izq_0.addOrReplaceChild("raiz_izq_0_d0", CubeListBuilder.create()
            .texOffs(159, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -8F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_1 = espinilla_izq.addOrReplaceChild("raiz_izq_1", CubeListBuilder.create()
            .texOffs(108, 86).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, 0.45F, 0F));
        raiz_izq_1.addOrReplaceChild("raiz_izq_1_d0", CubeListBuilder.create()
            .texOffs(171, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_2 = espinilla_izq.addOrReplaceChild("raiz_izq_2", CubeListBuilder.create()
            .texOffs(126, 86).addBox(-1.5F, -1.5F, -6F, 3F, 4F, 6F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -2.2F, 0F));
        raiz_izq_2.addOrReplaceChild("raiz_izq_2_d0", CubeListBuilder.create()
            .texOffs(183, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -6F, -0.34F, 0F, 0F));
        PartDefinition raiz_izq_3 = espinilla_izq.addOrReplaceChild("raiz_izq_3", CubeListBuilder.create()
            .texOffs(212, 71).addBox(-1.5F, -1.5F, -7F, 3F, 4F, 7F)
            , PartPose.offsetAndRotation(0F, 5F, -0.5F, 0.42F, -1.45F, 0F));
        raiz_izq_3.addOrReplaceChild("raiz_izq_3_d0", CubeListBuilder.create()
            .texOffs(195, 96).addBox(-1F, -1F, -3F, 2F, 2F, 4F)
            , PartPose.offsetAndRotation(0F, 1.5F, -7F, -0.34F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition minero_diminuto() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(80, 0).addBox(-4.5F, -5F, -3.5F, 9F, 5F, 7F)
            .texOffs(38, 14).addBox(-4F, -1.5F, -3.5F, 8F, 2F, 7F, new CubeDeformation(0.03F))
            .texOffs(24, 32).addBox(-2F, -4.25F, -4.3F, 4F, 4F, 1F)
            , PartPose.offset(0F, 20.002F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.5F, -6F, -4F, 9F, 6F, 8F)
            .texOffs(106, 25).addBox(-3.5F, -2.52F, -5.2F, 7F, 3F, 2F)
            , PartPose.offset(0F, -5F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(44, 32).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-5.75F, -4F, 0F, 0F, 0F, 0.08F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(116, 32).addBox(-1F, -0.5F, -1F, 2F, 1F, 2F)
            .texOffs(0, 37).addBox(-1F, 0.7F, -1F, 2F, 1F, 2F)
            .texOffs(52, 32).addBox(-1F, 1.9F, -1.25F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, -0.064F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(0, 32).addBox(-1.5F, -0.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 20.002F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(18, 25).addBox(-2F, 0F, -2F, 4F, 2F, 4F)
            .texOffs(92, 32).addBox(-2F, 1F, -3.5F, 4F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(60, 32).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(5.75F, -4F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(8, 37).addBox(-1F, -0.5F, -1F, 2F, 1F, 2F)
            .texOffs(16, 37).addBox(-1F, 0.7F, -1F, 2F, 1F, 2F)
            .texOffs(68, 32).addBox(-1F, 1.9F, -1.25F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(0F, 2F, 0F, -0.16F, 0F, 0.064F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(12, 32).addBox(-1.5F, -0.5F, -1.5F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(2.5F, 20.002F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(34, 25).addBox(-2F, 0F, -2F, 4F, 2F, 4F)
            .texOffs(104, 32).addBox(-2F, 1F, -3.5F, 4F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -2.25F, -4.4F));
        cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(34, 0).addBox(-6F, -0.5F, -6F, 12F, 1F, 11F)
            .texOffs(0, 14).addBox(-5F, -2.5F, -4.5F, 10F, 2F, 9F)
            .texOffs(100, 14).addBox(-3.5F, -3.5F, -3F, 7F, 1F, 6F)
            .texOffs(68, 14).addBox(-0.5F, -4.25F, -3F, 1F, 1F, 7F)
            .texOffs(34, 32).addBox(-1.5F, -2.75F, -6F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -6F, 0F, -0.05F, 0F, 0F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-3F, 0.5F, 0F, 6F, 4F, 3F)
            .texOffs(62, 25).addBox(-3.5F, 1.3F, -0.5F, 7F, 1F, 4F)
            .texOffs(84, 25).addBox(-3.5F, 3.5F, -0.5F, 7F, 1F, 4F, new CubeDeformation(0.03F))
            , PartPose.offset(0F, -5F, 3.8F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(76, 32).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-1.68F, 0.4F, 1.5F, 0F, 0.5F, 0F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(50, 25).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(0.3F, 0.35F, 1.5F, 0.2F, 0.1F, 0.25F));
        PartDefinition pico = antebrazo_der.addOrReplaceChild("pico", CubeListBuilder.create()
            .texOffs(84, 14).addBox(-0.5F, -0.5F, -6F, 1F, 1F, 7F)
            .texOffs(84, 32).addBox(-1F, -1F, -6F, 2F, 2F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 2.9F, 0F, 0.12F, 0F, 0F));
        pico.addOrReplaceChild("pico_d0", CubeListBuilder.create()
            .texOffs(24, 37).addBox(-0.5F, -3F, -0.3F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -5F, 0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d1", CubeListBuilder.create()
            .texOffs(28, 37).addBox(-0.5F, -2.4F, 0.3F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -2F, -5F, 0.4F, 0F, 0F));
        pico.addOrReplaceChild("pico_d2", CubeListBuilder.create()
            .texOffs(32, 37).addBox(-0.5F, 1F, -0.3F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 0F, -5F, -0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d3", CubeListBuilder.create()
            .texOffs(36, 37).addBox(-0.5F, 1F, 0.3F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2F, -5F, -0.4F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition minero_pequeno() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-5F, -11F, -3.5F, 9F, 4F, 7F)
            .texOffs(0, 25).addBox(-5F, -7.5F, -4F, 10F, 1F, 8F, new CubeDeformation(0.03F))
            .texOffs(0, 14).addBox(-4F, -7F, -3.5F, 9F, 4F, 7F, new CubeDeformation(0.06F))
            .texOffs(36, 25).addBox(-5F, -3.5F, -4F, 10F, 1F, 8F, new CubeDeformation(0.09F))
            .texOffs(102, 25).addBox(-3.5F, -3F, -3F, 7F, 3F, 6F)
            .texOffs(72, 25).addBox(-4F, -1.5F, -3.5F, 8F, 2F, 7F)
            .texOffs(86, 14).addBox(-3.88F, -11.25F, -4.1F, 2F, 9F, 1F, new CubeDeformation(0.03F))
            .texOffs(92, 14).addBox(1.88F, -11.25F, -4.1F, 2F, 9F, 1F, new CubeDeformation(0.03F))
            .texOffs(56, 50).addBox(-2F, -7.83F, -4.6F, 4F, 4F, 1F)
            , PartPose.offset(0F, 13.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4F, -7F, -3.5F, 8F, 7F, 7F)
            .texOffs(16, 50).addBox(-3F, -2.94F, -4.7F, 6F, 3F, 2F)
            , PartPose.offset(0F, -11F, 0F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(0, 34).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            .texOffs(48, 34).addBox(-3F, -2F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(-6.25F, -10F, 0F, 0F, 0F, 0.08F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(112, 50).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(84, 43).addBox(-2F, 1.5F, -2F, 4F, 2F, 4F)
            .texOffs(32, 50).addBox(-1.5F, 3.5F, -1.75F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, -0.064F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(12, 34).addBox(-1.5F, -0.5F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(-2.5F, 13.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(0, 50).addBox(-1F, -0.5F, -1F, 2F, 4F, 2F)
            .texOffs(88, 34).addBox(-2F, 2.5F, -2F, 4F, 3F, 4F)
            .texOffs(88, 50).addBox(-2F, 3.5F, -3.5F, 4F, 2F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(24, 34).addBox(-1.5F, -1F, -1.5F, 3F, 6F, 3F)
            .texOffs(68, 34).addBox(-2F, -2F, -2.5F, 5F, 3F, 5F)
            , PartPose.offsetAndRotation(6.25F, -10F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(120, 50).addBox(-1F, -0.5F, -1F, 2F, 2F, 2F)
            .texOffs(100, 43).addBox(-2F, 1.5F, -2F, 4F, 2F, 4F)
            .texOffs(44, 50).addBox(-1.5F, 3.5F, -1.75F, 3F, 2F, 3F)
            , PartPose.offsetAndRotation(0F, 5F, 0F, -0.16F, 0F, 0.064F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(36, 34).addBox(-1.5F, -0.5F, -1.5F, 3F, 6F, 3F)
            , PartPose.offsetAndRotation(2.5F, 13.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(8, 50).addBox(-1F, -0.5F, -1F, 2F, 4F, 2F)
            .texOffs(104, 34).addBox(-2F, 2.5F, -2F, 4F, 3F, 4F)
            .texOffs(100, 50).addBox(-2F, 3.5F, -3.5F, 4F, 2F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 5.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -5.83F, -4.7F));
        cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(50, 0).addBox(-5.5F, -0.5F, -5.5F, 11F, 1F, 10F)
            .texOffs(32, 14).addBox(-4.5F, -2.5F, -4F, 9F, 2F, 8F)
            .texOffs(62, 43).addBox(-3F, -3.5F, -2.5F, 6F, 1F, 5F)
            .texOffs(0, 43).addBox(-0.5F, -4.25F, -2.5F, 1F, 1F, 6F)
            .texOffs(66, 50).addBox(-1.5F, -2.75F, -5.5F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -7F, 0F, -0.05F, 0F, 0F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(30, 0).addBox(-3F, 1.1F, 0F, 6F, 8F, 4F)
            .texOffs(14, 43).addBox(-3.5F, 2.7F, -0.5F, 7F, 1F, 5F)
            .texOffs(38, 43).addBox(-3.5F, 7.1F, -0.5F, 7F, 1F, 5F)
            , PartPose.offset(0F, -11F, 3.8F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-1.68F, 1F, 2F, 0F, 0.5F, 0F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(116, 43).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(0.3F, 0.95F, 2F, 0.2F, 0.1F, 0.25F));
        cesta.addOrReplaceChild("cesta_d2", CubeListBuilder.create()
            .texOffs(8, 56).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(1.98F, 1F, 2F, 0.4F, -0.3F, 0.5F));
        cesta.addOrReplaceChild("cesta_d3", CubeListBuilder.create()
            .texOffs(16, 56).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-0.3F, 0F, 2F, 0.6F, -0.7F, 0.75F));
        PartDefinition pico = antebrazo_der.addOrReplaceChild("pico", CubeListBuilder.create()
            .texOffs(66, 14).addBox(-0.5F, -0.5F, -7.5F, 1F, 1F, 9F)
            .texOffs(24, 56).addBox(-1F, -1F, -7.5F, 2F, 2F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0.12F, 0F, 0F));
        pico.addOrReplaceChild("pico_d0", CubeListBuilder.create()
            .texOffs(76, 50).addBox(-0.5F, -3.8F, -0.8F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 0F, -6.5F, 0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d1", CubeListBuilder.create()
            .texOffs(32, 56).addBox(-0.5F, -2.96F, 0.38F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, -2.8F, -6.5F, 0.4F, 0F, 0F));
        pico.addOrReplaceChild("pico_d2", CubeListBuilder.create()
            .texOffs(82, 50).addBox(-0.5F, 1F, -0.8F, 1F, 3F, 2F)
            , PartPose.offsetAndRotation(0F, 0F, -6.5F, -0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d3", CubeListBuilder.create()
            .texOffs(36, 56).addBox(-0.5F, 1F, 0.38F, 1F, 2F, 1F)
            , PartPose.offsetAndRotation(0F, 2.8F, -6.5F, -0.4F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition minero_ancho() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(38, 0).addBox(-10F, -13F, -4F, 19F, 5F, 8F)
            .texOffs(0, 38).addBox(-10F, -8.5F, -4.5F, 20F, 1F, 9F, new CubeDeformation(0.03F))
            .texOffs(66, 14).addBox(-9F, -8F, -4F, 19F, 4F, 8F, new CubeDeformation(0.06F))
            .texOffs(58, 38).addBox(-10F, -4.5F, -4.5F, 20F, 1F, 9F, new CubeDeformation(0.09F))
            .texOffs(0, 27).addBox(-8.5F, -4F, -3.5F, 17F, 4F, 7F)
            .texOffs(0, 48).addBox(-9F, -1.5F, -4F, 18F, 2F, 8F)
            .texOffs(90, 27).addBox(-7.08F, -13.25F, -4.6F, 2F, 10F, 1F, new CubeDeformation(0.03F))
            .texOffs(96, 27).addBox(5.08F, -13.25F, -4.6F, 2F, 10F, 1F, new CubeDeformation(0.03F))
            .texOffs(22, 83).addBox(-2.5F, -9.39F, -5.1F, 5F, 5F, 1F)
            , PartPose.offset(0F, 15.004F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-4F, -6F, -3.5F, 8F, 6F, 7F)
            .texOffs(58, 83).addBox(-3F, -2.52F, -4.7F, 6F, 3F, 2F)
            , PartPose.offset(0F, -13F, -1F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(26, 14).addBox(-2.5F, -1F, -2.5F, 5F, 8F, 5F)
            .texOffs(86, 48).addBox(-4F, -2F, -3.5F, 7F, 3F, 7F)
            , PartPose.offsetAndRotation(-12.25F, -12F, 0F, 0F, 0F, 0.08F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(82, 76).addBox(-2F, -0.5F, -2F, 4F, 3F, 4F)
            .texOffs(68, 58).addBox(-3F, 2.3F, -3F, 6F, 3F, 6F)
            .texOffs(42, 76).addBox(-2.5F, 5.1F, -2.75F, 5F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, -0.064F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(28, 58).addBox(-2.5F, -0.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(-6F, 15.004F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(48, 68).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(0, 68).addBox(-3F, 2.5F, -3F, 6F, 2F, 6F)
            .texOffs(0, 89).addBox(-3F, 3.5F, -4.5F, 6F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(46, 14).addBox(-2.5F, -1F, -2.5F, 5F, 8F, 5F)
            .texOffs(0, 58).addBox(-3F, -2F, -3.5F, 7F, 3F, 7F)
            , PartPose.offsetAndRotation(12.25F, -12F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(98, 76).addBox(-2F, -0.5F, -2F, 4F, 3F, 4F)
            .texOffs(92, 58).addBox(-3F, 2.3F, -3F, 6F, 3F, 6F)
            .texOffs(62, 76).addBox(-2.5F, 5.1F, -2.75F, 5F, 2F, 5F)
            , PartPose.offsetAndRotation(0F, 7F, 0F, -0.16F, 0F, 0.064F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(48, 58).addBox(-2.5F, -0.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(6F, 15.004F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(64, 68).addBox(-2F, -0.5F, -2F, 4F, 4F, 4F)
            .texOffs(24, 68).addBox(-3F, 2.5F, -3F, 6F, 2F, 6F)
            .texOffs(16, 89).addBox(-3F, 3.5F, -4.5F, 6F, 1F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.5F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -6.89F, -5.2F));
        cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(48, 27).addBox(-5.5F, -0.5F, -5.5F, 11F, 1F, 10F)
            .texOffs(52, 48).addBox(-4.5F, -2.5F, -4F, 9F, 2F, 8F)
            .texOffs(0, 83).addBox(-3F, -3.5F, -2.5F, 6F, 1F, 5F)
            .texOffs(114, 76).addBox(-0.5F, -4.25F, -2.5F, 1F, 1F, 6F)
            .texOffs(74, 83).addBox(-1.5F, -2.75F, -5.5F, 3F, 3F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -6F, 0F, -0.05F, 0F, 0F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-7F, 1.3F, 0F, 14F, 9F, 5F)
            .texOffs(80, 68).addBox(-7.5F, 3.1F, -0.5F, 15F, 1F, 6F)
            .texOffs(0, 76).addBox(-7.5F, 8.05F, -0.5F, 15F, 1F, 6F)
            , PartPose.offset(0F, -13F, 4.3F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(84, 83).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-3.92F, 1.2F, 2.5F, 0F, 0.5F, 0F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(34, 83).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(0.7F, 1.15F, 2.5F, 0.2F, 0.1F, 0.25F));
        cesta.addOrReplaceChild("cesta_d2", CubeListBuilder.create()
            .texOffs(92, 83).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(4.62F, 1.2F, 2.5F, 0.4F, -0.3F, 0.5F));
        cesta.addOrReplaceChild("cesta_d3", CubeListBuilder.create()
            .texOffs(100, 83).addBox(-1F, -1F, -1F, 2F, 2F, 2F)
            , PartPose.offsetAndRotation(-0.7F, 0.2F, 2.5F, 0.6F, -0.7F, 0.75F));
        PartDefinition pico = antebrazo_der.addOrReplaceChild("pico", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-0.5F, -0.275F, -9.5F, 1F, 1F, 12F)
            .texOffs(108, 83).addBox(-1F, -0.775F, -9.5F, 2F, 2F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6.1F, 0F, 0.12F, 0F, 0F));
        pico.addOrReplaceChild("pico_d0", CubeListBuilder.create()
            .texOffs(46, 83).addBox(-0.5F, -4.6F, -0.8F, 1F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 0.225F, -8.5F, 0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d1", CubeListBuilder.create()
            .texOffs(116, 83).addBox(-0.5F, -3.52F, 0.46F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, -3.375F, -8.5F, 0.4F, 0F, 0F));
        pico.addOrReplaceChild("pico_d2", CubeListBuilder.create()
            .texOffs(52, 83).addBox(-0.5F, 1F, -0.8F, 1F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, 0.225F, -8.5F, -0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d3", CubeListBuilder.create()
            .texOffs(120, 83).addBox(-0.5F, 1F, 0.46F, 1F, 3F, 1F)
            , PartPose.offsetAndRotation(0F, 3.825F, -8.5F, -0.4F, 0F, 0F));
        return LayerDefinition.create(malla, 128, 128);
    }

    static LayerDefinition minero_grande() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10F, -16F, -7.5F, 18F, 6F, 15F)
            .texOffs(0, 21).addBox(-9.5F, -11F, -8F, 19F, 2F, 16F)
            .texOffs(66, 0).addBox(-8F, -10F, -7.5F, 18F, 5F, 15F)
            .texOffs(70, 21).addBox(-9.5F, -6F, -8F, 19F, 2F, 16F)
            .texOffs(132, 0).addBox(-8F, -5F, -7F, 16F, 5F, 14F)
            .texOffs(140, 21).addBox(-8.5F, -3F, -7.5F, 17F, 3F, 15F, new CubeDeformation(0.03F))
            .texOffs(126, 39).addBox(-7.26F, -16.25F, -8.1F, 3F, 13F, 1F)
            .texOffs(134, 39).addBox(4.26F, -16.25F, -8.1F, 3F, 13F, 1F)
            .texOffs(120, 80).addBox(-2.5F, -10.98F, -8.6F, 5F, 5F, 2F, new CubeDeformation(0.06F))
            , PartPose.offset(0F, 16.003F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(34, 39).addBox(-4.5F, -4F, -4.5F, 9F, 7F, 9F)
            .texOffs(198, 80).addBox(-3.5F, 0.06F, -5.7F, 7F, 3F, 2F)
            , PartPose.offset(0F, -16F, -6F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(70, 39).addBox(-3.5F, -1F, -3.5F, 7F, 8F, 7F)
            .texOffs(190, 39).addBox(-5F, -3F, -4.5F, 9F, 4F, 9F)
            , PartPose.offsetAndRotation(-12.75F, -15F, 0F, 0F, 0F, 0.08F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(176, 69).addBox(-3F, -0.5F, -3F, 6F, 3F, 6F)
            .texOffs(76, 56).addBox(-4F, 2.7F, -4F, 8F, 3F, 8F)
            .texOffs(108, 56).addBox(-4F, 5.9F, -4.25F, 8F, 3F, 8F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, -0.064F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(204, 56).addBox(-3.5F, -0.5F, -3.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(-6F, 16.003F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(200, 69).addBox(-3F, -0.5F, -3F, 6F, 3F, 6F)
            .texOffs(28, 69).addBox(-4F, 2F, -4F, 8F, 2F, 8F)
            .texOffs(216, 80).addBox(-4F, 3F, -6F, 8F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(98, 39).addBox(-3.5F, -1F, -3.5F, 7F, 8F, 7F)
            .texOffs(0, 56).addBox(-4F, -3F, -4.5F, 9F, 4F, 9F)
            , PartPose.offsetAndRotation(12.75F, -15F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(224, 69).addBox(-3F, -0.5F, -3F, 6F, 3F, 6F)
            .texOffs(140, 56).addBox(-4F, 2.7F, -4F, 8F, 3F, 8F)
            .texOffs(172, 56).addBox(-4F, 5.9F, -4.25F, 8F, 3F, 8F)
            , PartPose.offsetAndRotation(0F, 8F, 0F, -0.16F, 0F, 0.064F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(0, 69).addBox(-3.5F, -0.5F, -3.5F, 7F, 4F, 7F)
            , PartPose.offsetAndRotation(6F, 16.003F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(0, 80).addBox(-3F, -0.5F, -3F, 6F, 3F, 6F)
            .texOffs(60, 69).addBox(-4F, 2F, -4F, 8F, 2F, 8F)
            .texOffs(0, 89).addBox(-4F, 3F, -6F, 8F, 1F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -8.48F, -8.7F));
        cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(142, 39).addBox(-6F, -0.5F, -6.5F, 12F, 1F, 12F)
            .texOffs(36, 56).addBox(-5F, -2.5F, -5F, 10F, 2F, 10F)
            .texOffs(42, 80).addBox(-3.5F, -3.5F, -3.5F, 7F, 1F, 7F)
            .texOffs(24, 80).addBox(-0.5F, -4.25F, -3.5F, 1F, 1F, 8F)
            .texOffs(134, 80).addBox(-2F, -3.75F, -6.5F, 4F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -4F, 0F, -0.05F, 0F, 0F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(204, 21).addBox(-6.5F, 1.6F, 0F, 13F, 12F, 6F)
            .texOffs(92, 69).addBox(-7F, 4F, -0.5F, 14F, 2F, 7F)
            .texOffs(134, 69).addBox(-7F, 10.6F, -0.5F, 14F, 2F, 7F)
            , PartPose.offset(0F, -16F, 7.8F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(146, 80).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-3.64F, 1.45F, 3F, 0F, 0.5F, 0F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(70, 80).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(0.65F, 1.4F, 3F, 0.2F, 0.1F, 0.25F));
        cesta.addOrReplaceChild("cesta_d2", CubeListBuilder.create()
            .texOffs(158, 80).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(4.29F, 1.45F, 3F, 0.4F, -0.3F, 0.5F));
        cesta.addOrReplaceChild("cesta_d3", CubeListBuilder.create()
            .texOffs(170, 80).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F)
            , PartPose.offsetAndRotation(-0.65F, -0.05F, 3F, 0.6F, -0.7F, 0.75F));
        PartDefinition pico = antebrazo_der.addOrReplaceChild("pico", CubeListBuilder.create()
            .texOffs(0, 39).addBox(-1F, -0.6F, -11.5F, 2F, 2F, 15F)
            .texOffs(86, 80).addBox(-1.5F, -1.6F, -11.5F, 3F, 4F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6.9F, 0F, 0.12F, 0F, 0F));
        pico.addOrReplaceChild("pico_d0", CubeListBuilder.create()
            .texOffs(100, 80).addBox(-1F, -6.4F, -1.3F, 2F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 0.4F, -9.5F, 0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d1", CubeListBuilder.create()
            .texOffs(182, 80).addBox(-1F, -5.08F, 0.04F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -4F, -9.5F, 0.4F, 0F, 0F));
        pico.addOrReplaceChild("pico_d2", CubeListBuilder.create()
            .texOffs(110, 80).addBox(-1F, 2F, -1.3F, 2F, 5F, 3F)
            , PartPose.offsetAndRotation(0F, 0.4F, -9.5F, -0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d3", CubeListBuilder.create()
            .texOffs(190, 80).addBox(-1F, 2F, 0.04F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 4.8F, -9.5F, -0.4F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 128);
    }

    static LayerDefinition minero_coloso() {
        MeshDefinition malla = new MeshDefinition();
        PartDefinition raiz = malla.getRoot();
        PartDefinition torso = raiz.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-14F, -20F, -8.5F, 26F, 7F, 17F)
            .texOffs(124, 24).addBox(-13.5F, -14F, -9F, 27F, 2F, 18F)
            .texOffs(86, 0).addBox(-12F, -13F, -8.5F, 26F, 7F, 17F)
            .texOffs(0, 45).addBox(-13.5F, -7F, -9F, 27F, 2F, 18F)
            .texOffs(172, 0).addBox(-12F, -6F, -8F, 24F, 6F, 16F)
            .texOffs(90, 45).addBox(-12.5F, -3F, -8.5F, 25F, 3F, 17F, new CubeDeformation(0.03F))
            .texOffs(116, 65).addBox(-9.82F, -20.25F, -9.1F, 3F, 16F, 1F)
            .texOffs(124, 65).addBox(6.82F, -20.25F, -9.1F, 3F, 16F, 1F)
            .texOffs(30, 125).addBox(-2.5F, -13.1F, -9.6F, 5F, 5F, 2F)
            , PartPose.offset(0F, 8.006F, 0F));
        PartDefinition cabeza = torso.addOrReplaceChild("cabeza", CubeListBuilder.create()
            .texOffs(0, 65).addBox(-5.5F, -5F, -5.5F, 11F, 8F, 11F)
            .texOffs(58, 125).addBox(-4.5F, -0.36F, -6.7F, 9F, 4F, 2F)
            , PartPose.offset(0F, -20F, -7F));
        PartDefinition brazo_der = torso.addOrReplaceChild("brazo_der", CubeListBuilder.create()
            .texOffs(52, 24).addBox(-4.5F, -1F, -4.5F, 9F, 12F, 9F)
            .texOffs(132, 65).addBox(-6F, -3F, -5.5F, 11F, 5F, 11F)
            , PartPose.offsetAndRotation(-18F, -19F, 0F, 0F, 0F, 0.08F));
        PartDefinition antebrazo_der = brazo_der.addOrReplaceChild("antebrazo_der", CubeListBuilder.create()
            .texOffs(184, 99).addBox(-4F, -0.5F, -4F, 8F, 5F, 8F)
            .texOffs(104, 84).addBox(-5F, 4.7F, -5F, 10F, 5F, 10F)
            .texOffs(144, 84).addBox(-5F, 9.9F, -5.25F, 10F, 5F, 10F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, -0.064F));
        PartDefinition pierna_der = raiz.addOrReplaceChild("pierna_der", CubeListBuilder.create()
            .texOffs(44, 65).addBox(-4.5F, -0.5F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(-7.5F, 8.006F, 0F, 0F, 0F, 0.04F));
        pierna_der.addOrReplaceChild("espinilla_der", CubeListBuilder.create()
            .texOffs(40, 99).addBox(-4F, -0.5F, -4F, 8F, 7F, 8F)
            .texOffs(104, 99).addBox(-5F, 4F, -5F, 10F, 4F, 10F)
            .texOffs(96, 125).addBox(-5F, 6F, -7F, 10F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, -0.04F));
        PartDefinition brazo_izq = torso.addOrReplaceChild("brazo_izq", CubeListBuilder.create()
            .texOffs(88, 24).addBox(-4.5F, -1F, -4.5F, 9F, 12F, 9F)
            .texOffs(176, 65).addBox(-5F, -3F, -5.5F, 11F, 5F, 11F)
            , PartPose.offsetAndRotation(18F, -19F, 0F, 0F, 0F, -0.08F));
        brazo_izq.addOrReplaceChild("antebrazo_izq", CubeListBuilder.create()
            .texOffs(216, 99).addBox(-4F, -0.5F, -4F, 8F, 5F, 8F)
            .texOffs(184, 84).addBox(-5F, 4.7F, -5F, 10F, 5F, 10F)
            .texOffs(0, 99).addBox(-5F, 9.9F, -5.25F, 10F, 5F, 10F)
            , PartPose.offsetAndRotation(0F, 11F, 0F, -0.16F, 0F, 0.064F));
        PartDefinition pierna_izq = raiz.addOrReplaceChild("pierna_izq", CubeListBuilder.create()
            .texOffs(80, 65).addBox(-4.5F, -0.5F, -4.5F, 9F, 8F, 9F)
            , PartPose.offsetAndRotation(7.5F, 8.006F, 0F, 0F, 0F, -0.04F));
        pierna_izq.addOrReplaceChild("espinilla_izq", CubeListBuilder.create()
            .texOffs(72, 99).addBox(-4F, -0.5F, -4F, 8F, 7F, 8F)
            .texOffs(144, 99).addBox(-5F, 4F, -5F, 10F, 4F, 10F)
            .texOffs(122, 125).addBox(-5F, 6F, -7F, 10F, 2F, 3F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, 0.04F));
        torso.addOrReplaceChild("sello", CubeListBuilder.create()
            , PartPose.offset(0F, -10.6F, -9.7F));
        cabeza.addOrReplaceChild("casco", CubeListBuilder.create()
            .texOffs(0, 84).addBox(-7F, -0.5F, -7.5F, 14F, 1F, 14F)
            .texOffs(56, 84).addBox(-6F, -3.5F, -6F, 12F, 3F, 12F)
            .texOffs(136, 114).addBox(-4.5F, -4.5F, -4.5F, 9F, 1F, 9F)
            .texOffs(0, 114).addBox(-1F, -5.25F, -4.5F, 2F, 1F, 10F)
            .texOffs(44, 125).addBox(-2.5F, -4.75F, -7.5F, 5F, 5F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, -5F, 0F, -0.05F, 0F, 0F));
        PartDefinition cesta = torso.addOrReplaceChild("cesta", CubeListBuilder.create()
            .texOffs(0, 24).addBox(-9.5F, 2F, 0F, 19F, 14F, 7F)
            .texOffs(24, 114).addBox(-10F, 4.8F, -0.5F, 20F, 2F, 8F)
            .texOffs(80, 114).addBox(-10F, 12.5F, -0.5F, 20F, 2F, 8F)
            , PartPose.offset(0F, -20F, 8.8F));
        cesta.addOrReplaceChild("cesta_d0", CubeListBuilder.create()
            .texOffs(212, 114).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(-5.32F, 1.8F, 3.5F, 0F, 0.5F, 0F));
        cesta.addOrReplaceChild("cesta_d1", CubeListBuilder.create()
            .texOffs(172, 114).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F)
            , PartPose.offsetAndRotation(0.95F, 1.75F, 3.5F, 0.2F, 0.1F, 0.25F));
        cesta.addOrReplaceChild("cesta_d2", CubeListBuilder.create()
            .texOffs(228, 114).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(6.27F, 1.8F, 3.5F, 0.4F, -0.3F, 0.5F));
        cesta.addOrReplaceChild("cesta_d3", CubeListBuilder.create()
            .texOffs(0, 125).addBox(-2F, -2F, -2F, 4F, 4F, 4F)
            , PartPose.offsetAndRotation(-0.95F, -0.2F, 3.5F, 0.6F, -0.7F, 0.75F));
        PartDefinition pico = antebrazo_der.addOrReplaceChild("pico", CubeListBuilder.create()
            .texOffs(174, 45).addBox(-1F, 0.275F, -13.5F, 2F, 2F, 18F)
            .texOffs(16, 125).addBox(-1.5F, -0.725F, -13.5F, 3F, 4F, 4F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 10.9F, 0F, 0.12F, 0F, 0F));
        pico.addOrReplaceChild("pico_d0", CubeListBuilder.create()
            .texOffs(192, 114).addBox(-1F, -7.2F, -1.3F, 2F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, 1.275F, -11.5F, 0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d1", CubeListBuilder.create()
            .texOffs(80, 125).addBox(-1F, -5.64F, 0.12F, 2F, 4F, 2F)
            , PartPose.offsetAndRotation(0F, -3.925F, -11.5F, 0.4F, 0F, 0F));
        pico.addOrReplaceChild("pico_d2", CubeListBuilder.create()
            .texOffs(202, 114).addBox(-1F, 2F, -1.3F, 2F, 6F, 3F)
            , PartPose.offsetAndRotation(0F, 1.275F, -11.5F, -0.22F, 0F, 0F));
        pico.addOrReplaceChild("pico_d3", CubeListBuilder.create()
            .texOffs(88, 125).addBox(-1F, 2F, 0.12F, 2F, 4F, 2F, new CubeDeformation(0.03F))
            , PartPose.offsetAndRotation(0F, 6.475F, -11.5F, -0.4F, 0F, 0F));
        return LayerDefinition.create(malla, 256, 256);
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
