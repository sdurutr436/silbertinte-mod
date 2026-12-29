package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class AnimacionDespertarBivalvo { // se le cae el guijarro de arriba, escupe otro, se lo coloca y recoge la cara
    private static final float ABRE = .36F, CAE = .42F, SUELO = .54F, ESCUPE = .64F, COLOCA = .84F; // a la par que CaracterBivalvo
    private static final float ATRAS = 7, ABAJO = 13, SALTO = 14, ASOMO = 1.6F; // en pixeles
    private static final float BOCA_X = -3.8F, BOCA_Y = 4, BOCA_Z = -10.6F; // desde el sitio del guijarro

    static void mover(GolemModelo m, float x) { // x: de 0 a 1
        AnimacionBivalvo.abrir(m, .45F * bulto(x, ABRE, .58F) + .55F * bulto(x, ESCUPE - .01F, .78F) - .1F * bulto(x, COLOCA, .95F));
        AnimacionBivalvo.cerrar(m, bulto(x, .55F, ESCUPE)); // aprieta antes de escupir
        m.cabeza.z -= ASOMO * bulto(x, ESCUPE, 1);
        ModelPart guijarro = m.pieza("casco");
        if (x < SUELO) caer(guijarro, tramo(x, CAE, SUELO));
        else if (x < ESCUPE) guijarro.visible = false;
        else volar(guijarro, tramo(x, ESCUPE, COLOCA));
    }

    private static void caer(ModelPart g, float x) { // rueda por la losa y se va por detras
        g.z += ATRAS * x;
        g.y += ABAJO * x * x;
        g.xRot -= ATRAS / AnimacionBivalvo.RADIO * x;
    }

    private static void volar(ModelPart g, float x) { // de la boca a su sitio
        float falta = 1 - x;
        g.x += BOCA_X * falta;
        g.y += BOCA_Y * falta - SALTO * Mth.sin(Mth.PI * x);
        g.z += BOCA_Z * falta;
        g.xRot -= Mth.TWO_PI * falta;
    }

    private static float bulto(float x, float de, float a) { return Mth.sin(Mth.PI * tramo(x, de, a)); } // sube y vuelve a cero

    private AnimacionDespertarBivalvo() {}
}
