package silbertinte.golem;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import org.joml.Vector3f;

record Hilo(Nudo de, Nudo hasta, float grosor, float largo) { // tinta entre dos piezas; el largo es el de reposo
    private static final float MINIMO = .4F;

    float cintura(float estirado) { return Math.clamp((float) Math.sqrt(largo / estirado), MINIMO, 1); } // al estirarse adelgaza

    record Nudo(List<String> cadena, float x, float y, float z) { // un punto de una pieza, con las que la sujetan
        Vector3f en(GolemModelo m) {
            PoseStack pose = new PoseStack();
            m.root().translateAndRotate(pose);
            for (String pieza : cadena) m.pieza(pieza).translateAndRotate(pose);
            return pose.last().pose().transformPosition(x / 16, y / 16, z / 16, new Vector3f());
        }
    }
}
