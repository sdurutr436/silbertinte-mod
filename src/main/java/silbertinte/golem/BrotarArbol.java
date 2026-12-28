package silbertinte.golem;

import static silbertinte.golem.Savia.tramo;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

record BrotarArbol(float piernas, float copaBaja) implements Brotar { // el tronco se abre y se levanta sobre las raices; la copa y la hoja no cambian
    private static final float SUELO = 24, CAIDA = 1.45F;

    @Override public void mover(GolemModelo m, float x) {
        float cuaja = tramo(x, .34F, .62F), sube = Mth.smoothstep(tramo(x, .48F, .8F)), agachado = piernas * (1 - sube);
        Savia.charco(m, tramo(x, 0, .15F), cuaja);
        tronco(m, x);
        Savia.cuajar(m, m.pieza("bola"), cuaja, tramo(x, .8F, .87F), tramo(x, .86F, 1));
        Savia.inflar(m.pieza("madera"), Savia.rebote(cuaja));
        Savia.brazos(m, tramo(x, .54F, .7F), tramo(x, .76F, .96F));
        for (String b : new String[] {"bracito_der", "bracito_izq"}) Savia.inflar(m.pieza(b), Savia.rebote(tramo(x, .84F, .96F)));
        m.torso.y += agachado;
        m.cabeza.y -= agachado - copaBaja * (1 - sube);
        pierna(m.piernaDer, agachado, cuaja);
        pierna(m.piernaIzq, agachado, cuaja);
    }

    @Override public void morir(GolemModelo m, float x) { // se derrite la savia, queda el arbol, se seca y cae
        float savia = Savia.derretir(m, x), cierra = tramo(x, .2F, .5F), cae = tramo(x, .62F, .82F);
        mover(m, 1 - cierra);
        Savia.inflar(m.pieza("bola"), (1 - savia) * (1 - cierra));
        m.brazoDer.xRot += .5F * savia;
        m.brazoIzq.xRot += .5F * savia;
        float seca = Mth.smoothstep(tramo(x, .5F, .7F)), va = 1 - Mth.smoothstep(tramo(x, .86F, 1));
        Savia.inflar(m.pieza("fronda"), 1 - .3F * seca);
        m.pieza("hoja").zRot += .6F * seca;
        tumbar(m.torso, CAIDA * cae * cae);
        m.pieza("planta").zRot += CAIDA * cae * cae; // el charco se queda en el suelo
        for (ModelPart p : new ModelPart[] {m.torso, m.pieza("suelo")}) p.xScale = p.yScale = p.zScale = va;
    }

    private static void tronco(GolemModelo m, float x) {
        ModelPart planta = m.pieza("planta"), savia = m.pieza("savia_tallo");
        float queda = 1 - tramo(x, .5F, .72F);
        planta.xScale = planta.zScale = queda;
        planta.visible = queda > 0;
        savia.yScale = tramo(x, .08F, .36F);
        savia.xScale = savia.zScale = queda;
        savia.visible = savia.yScale > 0 && queda > 0;
    }

    private void pierna(ModelPart p, float agachado, float sale) { // el pie no se mueve del suelo
        p.visible = sale > 0;
        p.y += agachado;
        p.yScale = Math.max(.05F, 1 - agachado / piernas);
        p.xScale = p.zScale = sale;
    }

    private static void tumbar(ModelPart p, float giro) { // alrededor de la raiz
        float x = p.x, y = p.y - SUELO, c = Mth.cos(giro), s = Mth.sin(giro);
        p.x = x * c - y * s;
        p.y = SUELO + x * s + y * c;
        p.zRot += giro;
    }
}
